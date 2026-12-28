// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.DataAutoDownloadActivity;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.StickersActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class s09 extends jf9 {
    public String H;
    public j2d I;
    public boolean J;
    public r09[] c;
    public final e e;
    public final int f;
    public final Context h;
    public boolean x;
    public fw8 y;
    public final ArrayList d = new ArrayList();
    public ArrayList n = new ArrayList();
    public ArrayList r = new ArrayList();
    public ArrayList s = new ArrayList();
    public final ArrayList w = new ArrayList();

    public s09(e eVar, Context context) {
        this.e = eVar;
        this.f = eVar.getCurrentAccount();
        this.h = context;
        this.c = I(eVar);
        K();
    }

    public static boolean F(int i, int i2) {
        if (!gj7.w1(i).T3() || b6f.h(i).p()) {
            return i2 == -1 || gj7.w1(i).J0.get(i2, -1) != -1;
        }
        return false;
    }

    public static boolean G(int i, int i2) {
        if (i2 < 1000 || i2 > 1009) {
            return true;
        }
        if (DictationAsr.U(i)) {
            return i2 != 1006 || DictationAsr.s();
        }
        return false;
    }

    public static r09[] I(final e eVar) {
        r09 r09Var;
        r09 r09Var2;
        r09 r09Var3;
        r09 r09Var4;
        r09 r09Var5;
        r09 r09Var6;
        r09 r09Var7;
        r09 r09Var8;
        r09 r09Var9;
        final byte b;
        r09 r09Var10;
        final byte b2;
        r09 r09Var11;
        r09 r09Var12;
        r09 r09Var13;
        r09 r09Var14;
        r09 r09Var15;
        r09 r09Var16;
        r09 r09Var17;
        r09 r09Var18;
        r09 r09Var19;
        r09 r09Var20;
        r09 r09Var21;
        r09 r09Var22;
        final int currentAccount = eVar.getCurrentAccount();
        final byte b3 = 16;
        r09 r09Var23 = new r09(500, ki6.L0(2131751187), 0, new fw8(eVar, eVar.getResourceProvider(), b3));
        final byte b4 = 20;
        r09 r09Var24 = new r09(501, ki6.L0(2131752480), 0, new Runnable() { // from class: n09
            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b4;
                int i = 0;
                e eVar2 = eVar;
                switch (b5) {
                    case 0:
                        kf6 kf6Var = new kf6();
                        eVar2.presentFragment(kf6Var);
                        kf6Var.j0(360928);
                        kf6Var.i0(256);
                        break;
                    case 1:
                        kf6 kf6Var2 = new kf6();
                        eVar2.presentFragment(kf6Var2);
                        kf6Var2.j0(360928);
                        kf6Var2.i0(32768);
                        break;
                    case 2:
                        kf6 kf6Var3 = new kf6();
                        eVar2.presentFragment(kf6Var3);
                        kf6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        kf6 kf6Var4 = new kf6();
                        eVar2.presentFragment(kf6Var4);
                        kf6Var4.i0(1024);
                        break;
                    case 5:
                        kf6 kf6Var5 = new kf6();
                        eVar2.presentFragment(kf6Var5);
                        kf6Var5.i0(2048);
                        break;
                    case 6:
                        kf6 kf6Var6 = new kf6();
                        eVar2.presentFragment(kf6Var6);
                        while (true) {
                            ArrayList arrayList = kf6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ef6) arrayList.get(i)).f) {
                                kf6Var6.b.k1(new oi(kf6Var6, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 11:
                        eVar2.showDialog(qk.R(eVar2, null));
                        break;
                    case 12:
                        e21.u(eVar2.getParentActivity(), ki6.M0(2131743689, null));
                        break;
                    case 13:
                        e21.u(eVar2.getParentActivity(), ki6.M0(2131746347, null));
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 18:
                        eVar2.presentFragment(PasscodeActivity.v0());
                        break;
                    case 19:
                        kf6 kf6Var7 = new kf6();
                        eVar2.presentFragment(kf6Var7);
                        kf6Var7.j0(3);
                        kf6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        gw8 gw8Var = new gw8();
                        gw8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(gw8Var);
                        break;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    default:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                }
            }
        });
        r09Var24.h = "tg://settings/edit/change-number";
        final byte b5 = 2;
        r09 r09Var25 = new r09(502, ki6.L0(2131754461), 0, new Runnable() { // from class: p09
            @Override // java.lang.Runnable
            public final void run() {
                byte b6 = b5;
                int i = 0;
                e eVar2 = eVar;
                switch (b6) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.Z = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new s81());
                        return;
                    case 20:
                        eVar2.presentFragment(new s81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new s81());
                        return;
                    case 23:
                        eVar2.presentFragment(new s81());
                        return;
                    case 24:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (b6f.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new po6(i));
                }
            }
        });
        r09Var25.h = "tg://settings/edit/add-account";
        final byte b6 = 13;
        r09 r09Var26 = new r09(1, ki6.L0(2131747487), R.drawable.msg_notifications, new Runnable() { // from class: p09
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b6;
                int i = 0;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.Z = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new s81());
                        return;
                    case 20:
                        eVar2.presentFragment(new s81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new s81());
                        return;
                    case 23:
                        eVar2.presentFragment(new s81());
                        return;
                    case 24:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (b6f.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new po6(i));
                }
            }
        });
        r09Var26.h = "tg://settings/notifications";
        final byte b7 = 25;
        r09 r09Var27 = new r09(2, ki6.L0(2131747443), ki6.L0(2131747487), R.drawable.msg_notifications, new Runnable() { // from class: p09
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b7;
                int i = 0;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.Z = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new s81());
                        return;
                    case 20:
                        eVar2.presentFragment(new s81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new s81());
                        return;
                    case 23:
                        eVar2.presentFragment(new s81());
                        return;
                    case 24:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (b6f.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new po6(i));
                }
            }
        });
        r09Var27.h = "tg://settings/notifications/private-chats";
        r09 r09Var28 = new r09(3, ki6.L0(2131747472), ki6.L0(2131747487), R.drawable.msg_notifications, new xh0(eVar, (byte) 11));
        r09Var28.h = "tg://settings/notifications/groups";
        r09 r09Var29 = new r09(4, ki6.L0(2131747486), ki6.L0(2131747487), R.drawable.msg_notifications, new xh0(eVar, (byte) 23));
        r09Var29.h = "tg://settings/notifications/channels";
        final byte b8 = 5;
        r09 r09Var30 = new r09(5, ki6.L0(2131742724), "callsSectionRow", ki6.L0(2131747487), R.drawable.msg_notifications, new Runnable() { // from class: l09
            @Override // java.lang.Runnable
            public final void run() {
                byte b9 = b8;
                e eVar2 = eVar;
                switch (b9) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        emb.t(0, eVar2);
                        break;
                    case 3:
                        emb.t(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        xwa xwaVar = new xwa();
                        xwaVar.w = (byte) 6;
                        xwaVar.p0();
                        eVar2.presentFragment(xwaVar);
                        break;
                    case 19:
                        xwa xwaVar2 = new xwa();
                        xwaVar2.w = (byte) 2;
                        xwaVar2.p0();
                        eVar2.presentFragment(xwaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        xwa xwaVar3 = new xwa();
                        xwaVar3.w = (byte) 1;
                        xwaVar3.p0();
                        eVar2.presentFragment(xwaVar3);
                        break;
                    case 22:
                        xwa xwaVar4 = new xwa();
                        xwaVar4.w = (byte) 4;
                        xwaVar4.p0();
                        eVar2.presentFragment(xwaVar4);
                        break;
                    case 23:
                        xwa xwaVar5 = new xwa();
                        xwaVar5.w = (byte) 3;
                        xwaVar5.p0();
                        eVar2.presentFragment(xwaVar5);
                        break;
                    case 24:
                        xwa xwaVar6 = new xwa();
                        xwaVar6.w = (byte) 10;
                        xwaVar6.p0();
                        eVar2.presentFragment(xwaVar6);
                        break;
                    case 25:
                        xwa xwaVar7 = new xwa();
                        xwaVar7.w = (byte) 11;
                        xwaVar7.p0();
                        eVar2.presentFragment(xwaVar7);
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                }
            }
        });
        final byte b9 = 17;
        r09 r09Var31 = new r09(6, ki6.L0(2131753687), "badgeNumberSection", ki6.L0(2131747487), R.drawable.msg_notifications, new Runnable() { // from class: l09
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b9;
                e eVar2 = eVar;
                switch (b92) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        emb.t(0, eVar2);
                        break;
                    case 3:
                        emb.t(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        xwa xwaVar = new xwa();
                        xwaVar.w = (byte) 6;
                        xwaVar.p0();
                        eVar2.presentFragment(xwaVar);
                        break;
                    case 19:
                        xwa xwaVar2 = new xwa();
                        xwaVar2.w = (byte) 2;
                        xwaVar2.p0();
                        eVar2.presentFragment(xwaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        xwa xwaVar3 = new xwa();
                        xwaVar3.w = (byte) 1;
                        xwaVar3.p0();
                        eVar2.presentFragment(xwaVar3);
                        break;
                    case 22:
                        xwa xwaVar4 = new xwa();
                        xwaVar4.w = (byte) 4;
                        xwaVar4.p0();
                        eVar2.presentFragment(xwaVar4);
                        break;
                    case 23:
                        xwa xwaVar5 = new xwa();
                        xwaVar5.w = (byte) 3;
                        xwaVar5.p0();
                        eVar2.presentFragment(xwaVar5);
                        break;
                    case 24:
                        xwa xwaVar6 = new xwa();
                        xwaVar6.w = (byte) 10;
                        xwaVar6.p0();
                        eVar2.presentFragment(xwaVar6);
                        break;
                    case 25:
                        xwa xwaVar7 = new xwa();
                        xwaVar7.w = (byte) 11;
                        xwaVar7.p0();
                        eVar2.presentFragment(xwaVar7);
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                }
            }
        });
        final byte b10 = 29;
        r09 r09Var32 = new r09(7, ki6.L0(2131748861), "inappSectionRow", ki6.L0(2131747487), R.drawable.msg_notifications, new Runnable() { // from class: l09
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b10;
                e eVar2 = eVar;
                switch (b92) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        emb.t(0, eVar2);
                        break;
                    case 3:
                        emb.t(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        xwa xwaVar = new xwa();
                        xwaVar.w = (byte) 6;
                        xwaVar.p0();
                        eVar2.presentFragment(xwaVar);
                        break;
                    case 19:
                        xwa xwaVar2 = new xwa();
                        xwaVar2.w = (byte) 2;
                        xwaVar2.p0();
                        eVar2.presentFragment(xwaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        xwa xwaVar3 = new xwa();
                        xwaVar3.w = (byte) 1;
                        xwaVar3.p0();
                        eVar2.presentFragment(xwaVar3);
                        break;
                    case 22:
                        xwa xwaVar4 = new xwa();
                        xwaVar4.w = (byte) 4;
                        xwaVar4.p0();
                        eVar2.presentFragment(xwaVar4);
                        break;
                    case 23:
                        xwa xwaVar5 = new xwa();
                        xwaVar5.w = (byte) 3;
                        xwaVar5.p0();
                        eVar2.presentFragment(xwaVar5);
                        break;
                    case 24:
                        xwa xwaVar6 = new xwa();
                        xwaVar6.w = (byte) 10;
                        xwaVar6.p0();
                        eVar2.presentFragment(xwaVar6);
                        break;
                    case 25:
                        xwa xwaVar7 = new xwa();
                        xwaVar7.w = (byte) 11;
                        xwaVar7.p0();
                        eVar2.presentFragment(xwaVar7);
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                }
            }
        });
        r09 r09Var33 = new r09(8, ki6.L0(2131751713), "contactJoinedRow", ki6.L0(2131747487), R.drawable.msg_notifications, new xh0(eVar, (byte) 28));
        r09Var33.h = "tg://settings/notifications/new-contacts";
        final byte b11 = 9;
        r09 r09Var34 = new r09(9, ki6.L0(2131746792), "pinnedMessageRow", ki6.L0(2131747487), R.drawable.msg_notifications, new Runnable() { // from class: m09
            @Override // java.lang.Runnable
            public final void run() {
                byte b12 = b11;
                e eVar2 = eVar;
                switch (b12) {
                    case 0:
                        lt8 lt8Var = new lt8(eVar2, 0, false);
                        lt8Var.B0();
                        eVar2.showDialog(lt8Var);
                        break;
                    case 1:
                        lt8 lt8Var2 = new lt8(eVar2, 11, false);
                        lt8Var2.B0();
                        eVar2.showDialog(lt8Var2);
                        break;
                    case 2:
                        lt8 lt8Var3 = new lt8(eVar2, 1, false);
                        lt8Var3.B0();
                        eVar2.showDialog(lt8Var3);
                        break;
                    case 3:
                        lt8 lt8Var4 = new lt8(eVar2, 2, false);
                        lt8Var4.B0();
                        eVar2.showDialog(lt8Var4);
                        break;
                    case 4:
                        lt8 lt8Var5 = new lt8(eVar2, 8, false);
                        lt8Var5.B0();
                        eVar2.showDialog(lt8Var5);
                        break;
                    case 5:
                        lt8 lt8Var6 = new lt8(eVar2, 3, false);
                        lt8Var6.B0();
                        eVar2.showDialog(lt8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        lt8 lt8Var7 = new lt8(eVar2, 4, false);
                        lt8Var7.B0();
                        eVar2.showDialog(lt8Var7);
                        break;
                    case 8:
                        lt8 lt8Var8 = new lt8(eVar2, 5, false);
                        lt8Var8.B0();
                        eVar2.showDialog(lt8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        lt8 lt8Var9 = new lt8(eVar2, 9, false);
                        lt8Var9.B0();
                        eVar2.showDialog(lt8Var9);
                        break;
                    case 11:
                        lt8 lt8Var10 = new lt8(eVar2, 6, false);
                        lt8Var10.B0();
                        eVar2.showDialog(lt8Var10);
                        break;
                    case 12:
                        lt8 lt8Var11 = new lt8(eVar2, 7, false);
                        lt8Var11.B0();
                        eVar2.showDialog(lt8Var11);
                        break;
                    case 13:
                        lt8 lt8Var12 = new lt8(eVar2, 10, false);
                        lt8Var12.B0();
                        eVar2.showDialog(lt8Var12);
                        break;
                    case 14:
                        lt8 lt8Var13 = new lt8(eVar2, 12, false);
                        lt8Var13.B0();
                        eVar2.showDialog(lt8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new kf6());
                        break;
                    case 16:
                        kf6 kf6Var = new kf6();
                        eVar2.presentFragment(kf6Var);
                        kf6Var.i0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new st(0));
                        break;
                    case 18:
                        kf6 kf6Var2 = new kf6();
                        eVar2.presentFragment(kf6Var2);
                        kf6Var2.j0(3);
                        kf6Var2.i0(1);
                        break;
                    case 19:
                        kf6 kf6Var3 = new kf6();
                        eVar2.presentFragment(kf6Var3);
                        kf6Var3.j0(3);
                        kf6Var3.i0(2);
                        break;
                    case 20:
                        kf6 kf6Var4 = new kf6();
                        eVar2.presentFragment(kf6Var4);
                        kf6Var4.i0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        kf6 kf6Var5 = new kf6();
                        eVar2.presentFragment(kf6Var5);
                        kf6Var5.j0(28700);
                        kf6Var5.i0(16388);
                        break;
                    case 23:
                        kf6 kf6Var6 = new kf6();
                        eVar2.presentFragment(kf6Var6);
                        kf6Var6.j0(28700);
                        kf6Var6.i0(8200);
                        break;
                    case 24:
                        kf6 kf6Var7 = new kf6();
                        eVar2.presentFragment(kf6Var7);
                        kf6Var7.j0(28700);
                        kf6Var7.i0(4112);
                        break;
                    case 25:
                        kf6 kf6Var8 = new kf6();
                        eVar2.presentFragment(kf6Var8);
                        kf6Var8.i0(360928);
                        break;
                    case 26:
                        kf6 kf6Var9 = new kf6();
                        eVar2.presentFragment(kf6Var9);
                        kf6Var9.j0(360928);
                        kf6Var9.i0(32);
                        break;
                    case 27:
                        kf6 kf6Var10 = new kf6();
                        eVar2.presentFragment(kf6Var10);
                        kf6Var10.j0(360928);
                        kf6Var10.i0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new st(1));
                        break;
                    default:
                        kf6 kf6Var11 = new kf6();
                        eVar2.presentFragment(kf6Var11);
                        kf6Var11.j0(360928);
                        kf6Var11.i0(128);
                        break;
                }
            }
        });
        r09Var34.h = "tg://settings/notifications/pinned-messages";
        final byte b12 = 21;
        r09 r09Var35 = new r09(10, ki6.L0(2131745673), "resetNotificationsRow", ki6.L0(2131747487), R.drawable.msg_notifications, new Runnable() { // from class: m09
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b12;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        lt8 lt8Var = new lt8(eVar2, 0, false);
                        lt8Var.B0();
                        eVar2.showDialog(lt8Var);
                        break;
                    case 1:
                        lt8 lt8Var2 = new lt8(eVar2, 11, false);
                        lt8Var2.B0();
                        eVar2.showDialog(lt8Var2);
                        break;
                    case 2:
                        lt8 lt8Var3 = new lt8(eVar2, 1, false);
                        lt8Var3.B0();
                        eVar2.showDialog(lt8Var3);
                        break;
                    case 3:
                        lt8 lt8Var4 = new lt8(eVar2, 2, false);
                        lt8Var4.B0();
                        eVar2.showDialog(lt8Var4);
                        break;
                    case 4:
                        lt8 lt8Var5 = new lt8(eVar2, 8, false);
                        lt8Var5.B0();
                        eVar2.showDialog(lt8Var5);
                        break;
                    case 5:
                        lt8 lt8Var6 = new lt8(eVar2, 3, false);
                        lt8Var6.B0();
                        eVar2.showDialog(lt8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        lt8 lt8Var7 = new lt8(eVar2, 4, false);
                        lt8Var7.B0();
                        eVar2.showDialog(lt8Var7);
                        break;
                    case 8:
                        lt8 lt8Var8 = new lt8(eVar2, 5, false);
                        lt8Var8.B0();
                        eVar2.showDialog(lt8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        lt8 lt8Var9 = new lt8(eVar2, 9, false);
                        lt8Var9.B0();
                        eVar2.showDialog(lt8Var9);
                        break;
                    case 11:
                        lt8 lt8Var10 = new lt8(eVar2, 6, false);
                        lt8Var10.B0();
                        eVar2.showDialog(lt8Var10);
                        break;
                    case 12:
                        lt8 lt8Var11 = new lt8(eVar2, 7, false);
                        lt8Var11.B0();
                        eVar2.showDialog(lt8Var11);
                        break;
                    case 13:
                        lt8 lt8Var12 = new lt8(eVar2, 10, false);
                        lt8Var12.B0();
                        eVar2.showDialog(lt8Var12);
                        break;
                    case 14:
                        lt8 lt8Var13 = new lt8(eVar2, 12, false);
                        lt8Var13.B0();
                        eVar2.showDialog(lt8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new kf6());
                        break;
                    case 16:
                        kf6 kf6Var = new kf6();
                        eVar2.presentFragment(kf6Var);
                        kf6Var.i0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new st(0));
                        break;
                    case 18:
                        kf6 kf6Var2 = new kf6();
                        eVar2.presentFragment(kf6Var2);
                        kf6Var2.j0(3);
                        kf6Var2.i0(1);
                        break;
                    case 19:
                        kf6 kf6Var3 = new kf6();
                        eVar2.presentFragment(kf6Var3);
                        kf6Var3.j0(3);
                        kf6Var3.i0(2);
                        break;
                    case 20:
                        kf6 kf6Var4 = new kf6();
                        eVar2.presentFragment(kf6Var4);
                        kf6Var4.i0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        kf6 kf6Var5 = new kf6();
                        eVar2.presentFragment(kf6Var5);
                        kf6Var5.j0(28700);
                        kf6Var5.i0(16388);
                        break;
                    case 23:
                        kf6 kf6Var6 = new kf6();
                        eVar2.presentFragment(kf6Var6);
                        kf6Var6.j0(28700);
                        kf6Var6.i0(8200);
                        break;
                    case 24:
                        kf6 kf6Var7 = new kf6();
                        eVar2.presentFragment(kf6Var7);
                        kf6Var7.j0(28700);
                        kf6Var7.i0(4112);
                        break;
                    case 25:
                        kf6 kf6Var8 = new kf6();
                        eVar2.presentFragment(kf6Var8);
                        kf6Var8.i0(360928);
                        break;
                    case 26:
                        kf6 kf6Var9 = new kf6();
                        eVar2.presentFragment(kf6Var9);
                        kf6Var9.j0(360928);
                        kf6Var9.i0(32);
                        break;
                    case 27:
                        kf6 kf6Var10 = new kf6();
                        eVar2.presentFragment(kf6Var10);
                        kf6Var10.j0(360928);
                        kf6Var10.i0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new st(1));
                        break;
                    default:
                        kf6 kf6Var11 = new kf6();
                        eVar2.presentFragment(kf6Var11);
                        kf6Var11.j0(360928);
                        kf6Var11.i0(128);
                        break;
                }
            }
        });
        r09Var35.h = "tg://settings/notifications/reset";
        final byte b13 = 3;
        r09 r09Var36 = new r09(11, ki6.L0(2131747441), "notificationsServiceRow", ki6.L0(2131747487), R.drawable.msg_notifications, new Runnable() { // from class: n09
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b13;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        kf6 kf6Var = new kf6();
                        eVar2.presentFragment(kf6Var);
                        kf6Var.j0(360928);
                        kf6Var.i0(256);
                        break;
                    case 1:
                        kf6 kf6Var2 = new kf6();
                        eVar2.presentFragment(kf6Var2);
                        kf6Var2.j0(360928);
                        kf6Var2.i0(32768);
                        break;
                    case 2:
                        kf6 kf6Var3 = new kf6();
                        eVar2.presentFragment(kf6Var3);
                        kf6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        kf6 kf6Var4 = new kf6();
                        eVar2.presentFragment(kf6Var4);
                        kf6Var4.i0(1024);
                        break;
                    case 5:
                        kf6 kf6Var5 = new kf6();
                        eVar2.presentFragment(kf6Var5);
                        kf6Var5.i0(2048);
                        break;
                    case 6:
                        kf6 kf6Var6 = new kf6();
                        eVar2.presentFragment(kf6Var6);
                        while (true) {
                            ArrayList arrayList = kf6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ef6) arrayList.get(i)).f) {
                                kf6Var6.b.k1(new oi(kf6Var6, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 11:
                        eVar2.showDialog(qk.R(eVar2, null));
                        break;
                    case 12:
                        e21.u(eVar2.getParentActivity(), ki6.M0(2131743689, null));
                        break;
                    case 13:
                        e21.u(eVar2.getParentActivity(), ki6.M0(2131746347, null));
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 18:
                        eVar2.presentFragment(PasscodeActivity.v0());
                        break;
                    case 19:
                        kf6 kf6Var7 = new kf6();
                        eVar2.presentFragment(kf6Var7);
                        kf6Var7.j0(3);
                        kf6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        gw8 gw8Var = new gw8();
                        gw8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(gw8Var);
                        break;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    default:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                }
            }
        });
        final byte b14 = 14;
        r09 r09Var37 = new r09(12, ki6.L0(2131747440), "notificationsServiceConnectionRow", ki6.L0(2131747487), R.drawable.msg_notifications, new Runnable() { // from class: n09
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b14;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        kf6 kf6Var = new kf6();
                        eVar2.presentFragment(kf6Var);
                        kf6Var.j0(360928);
                        kf6Var.i0(256);
                        break;
                    case 1:
                        kf6 kf6Var2 = new kf6();
                        eVar2.presentFragment(kf6Var2);
                        kf6Var2.j0(360928);
                        kf6Var2.i0(32768);
                        break;
                    case 2:
                        kf6 kf6Var3 = new kf6();
                        eVar2.presentFragment(kf6Var3);
                        kf6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        kf6 kf6Var4 = new kf6();
                        eVar2.presentFragment(kf6Var4);
                        kf6Var4.i0(1024);
                        break;
                    case 5:
                        kf6 kf6Var5 = new kf6();
                        eVar2.presentFragment(kf6Var5);
                        kf6Var5.i0(2048);
                        break;
                    case 6:
                        kf6 kf6Var6 = new kf6();
                        eVar2.presentFragment(kf6Var6);
                        while (true) {
                            ArrayList arrayList = kf6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ef6) arrayList.get(i)).f) {
                                kf6Var6.b.k1(new oi(kf6Var6, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 11:
                        eVar2.showDialog(qk.R(eVar2, null));
                        break;
                    case 12:
                        e21.u(eVar2.getParentActivity(), ki6.M0(2131743689, null));
                        break;
                    case 13:
                        e21.u(eVar2.getParentActivity(), ki6.M0(2131746347, null));
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 18:
                        eVar2.presentFragment(PasscodeActivity.v0());
                        break;
                    case 19:
                        kf6 kf6Var7 = new kf6();
                        eVar2.presentFragment(kf6Var7);
                        kf6Var7.j0(3);
                        kf6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        gw8 gw8Var = new gw8();
                        gw8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(gw8Var);
                        break;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    default:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                }
            }
        });
        final byte b15 = 15;
        r09 r09Var38 = new r09(13, ki6.L0(2131745837), "repeatRow", ki6.L0(2131747487), R.drawable.msg_notifications, new Runnable() { // from class: n09
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b15;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        kf6 kf6Var = new kf6();
                        eVar2.presentFragment(kf6Var);
                        kf6Var.j0(360928);
                        kf6Var.i0(256);
                        break;
                    case 1:
                        kf6 kf6Var2 = new kf6();
                        eVar2.presentFragment(kf6Var2);
                        kf6Var2.j0(360928);
                        kf6Var2.i0(32768);
                        break;
                    case 2:
                        kf6 kf6Var3 = new kf6();
                        eVar2.presentFragment(kf6Var3);
                        kf6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        kf6 kf6Var4 = new kf6();
                        eVar2.presentFragment(kf6Var4);
                        kf6Var4.i0(1024);
                        break;
                    case 5:
                        kf6 kf6Var5 = new kf6();
                        eVar2.presentFragment(kf6Var5);
                        kf6Var5.i0(2048);
                        break;
                    case 6:
                        kf6 kf6Var6 = new kf6();
                        eVar2.presentFragment(kf6Var6);
                        while (true) {
                            ArrayList arrayList = kf6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ef6) arrayList.get(i)).f) {
                                kf6Var6.b.k1(new oi(kf6Var6, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 11:
                        eVar2.showDialog(qk.R(eVar2, null));
                        break;
                    case 12:
                        e21.u(eVar2.getParentActivity(), ki6.M0(2131743689, null));
                        break;
                    case 13:
                        e21.u(eVar2.getParentActivity(), ki6.M0(2131746347, null));
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 18:
                        eVar2.presentFragment(PasscodeActivity.v0());
                        break;
                    case 19:
                        kf6 kf6Var7 = new kf6();
                        eVar2.presentFragment(kf6Var7);
                        kf6Var7.j0(3);
                        kf6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        gw8 gw8Var = new gw8();
                        gw8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(gw8Var);
                        break;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    default:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                }
            }
        });
        r09 r09Var39 = new r09(100, ki6.L0(2131746337), R.drawable.msg_secret, new Runnable() { // from class: n09
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b3;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        kf6 kf6Var = new kf6();
                        eVar2.presentFragment(kf6Var);
                        kf6Var.j0(360928);
                        kf6Var.i0(256);
                        break;
                    case 1:
                        kf6 kf6Var2 = new kf6();
                        eVar2.presentFragment(kf6Var2);
                        kf6Var2.j0(360928);
                        kf6Var2.i0(32768);
                        break;
                    case 2:
                        kf6 kf6Var3 = new kf6();
                        eVar2.presentFragment(kf6Var3);
                        kf6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        kf6 kf6Var4 = new kf6();
                        eVar2.presentFragment(kf6Var4);
                        kf6Var4.i0(1024);
                        break;
                    case 5:
                        kf6 kf6Var5 = new kf6();
                        eVar2.presentFragment(kf6Var5);
                        kf6Var5.i0(2048);
                        break;
                    case 6:
                        kf6 kf6Var6 = new kf6();
                        eVar2.presentFragment(kf6Var6);
                        while (true) {
                            ArrayList arrayList = kf6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ef6) arrayList.get(i)).f) {
                                kf6Var6.b.k1(new oi(kf6Var6, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 11:
                        eVar2.showDialog(qk.R(eVar2, null));
                        break;
                    case 12:
                        e21.u(eVar2.getParentActivity(), ki6.M0(2131743689, null));
                        break;
                    case 13:
                        e21.u(eVar2.getParentActivity(), ki6.M0(2131746347, null));
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 18:
                        eVar2.presentFragment(PasscodeActivity.v0());
                        break;
                    case 19:
                        kf6 kf6Var7 = new kf6();
                        eVar2.presentFragment(kf6Var7);
                        kf6Var7.j0(3);
                        kf6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        gw8 gw8Var = new gw8();
                        gw8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(gw8Var);
                        break;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    default:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                }
            }
        });
        r09Var39.h = "tg://settings/privacy";
        final byte b16 = 17;
        r09 r09Var40 = new r09(yv7.t1, ki6.L0(2131743387), ki6.L0(2131746337), R.drawable.msg2_secret, new Runnable() { // from class: n09
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b16;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        kf6 kf6Var = new kf6();
                        eVar2.presentFragment(kf6Var);
                        kf6Var.j0(360928);
                        kf6Var.i0(256);
                        break;
                    case 1:
                        kf6 kf6Var2 = new kf6();
                        eVar2.presentFragment(kf6Var2);
                        kf6Var2.j0(360928);
                        kf6Var2.i0(32768);
                        break;
                    case 2:
                        kf6 kf6Var3 = new kf6();
                        eVar2.presentFragment(kf6Var3);
                        kf6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        kf6 kf6Var4 = new kf6();
                        eVar2.presentFragment(kf6Var4);
                        kf6Var4.i0(1024);
                        break;
                    case 5:
                        kf6 kf6Var5 = new kf6();
                        eVar2.presentFragment(kf6Var5);
                        kf6Var5.i0(2048);
                        break;
                    case 6:
                        kf6 kf6Var6 = new kf6();
                        eVar2.presentFragment(kf6Var6);
                        while (true) {
                            ArrayList arrayList = kf6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ef6) arrayList.get(i)).f) {
                                kf6Var6.b.k1(new oi(kf6Var6, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 11:
                        eVar2.showDialog(qk.R(eVar2, null));
                        break;
                    case 12:
                        e21.u(eVar2.getParentActivity(), ki6.M0(2131743689, null));
                        break;
                    case 13:
                        e21.u(eVar2.getParentActivity(), ki6.M0(2131746347, null));
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 18:
                        eVar2.presentFragment(PasscodeActivity.v0());
                        break;
                    case 19:
                        kf6 kf6Var7 = new kf6();
                        eVar2.presentFragment(kf6Var7);
                        kf6Var7.j0(3);
                        kf6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        gw8 gw8Var = new gw8();
                        gw8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(gw8Var);
                        break;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    default:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                }
            }
        });
        r09Var40.h = "tg://settings/privacy/2sv";
        final byte b17 = 0;
        r09 r09Var41 = new r09(yv7.H1, ki6.L0(2131753804), ki6.L0(2131746337), R.drawable.msg2_secret, new Runnable() { // from class: o09
            @Override // java.lang.Runnable
            public final void run() {
                byte b18 = b17;
                e eVar2 = eVar;
                int i = currentAccount;
                switch (b18) {
                    case 0:
                        if (b6f.h(i).t0 >= 0) {
                            eVar2.presentFragment(new y80());
                            break;
                        }
                        break;
                    default:
                        if (!b6f.h(i).p()) {
                            u41 b0 = u41.b0(eVar2);
                            b0.getClass();
                            u31 u31Var = new u31(b0.X(), null);
                            byte b19 = 0;
                            u31Var.h(R.raw.voip_muted, new String[0]);
                            String M0 = ki6.M0(2131746321, null);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                            int indexOf = M0.indexOf(42);
                            int lastIndexOf = M0.lastIndexOf(42);
                            if (indexOf >= 0) {
                                spannableStringBuilder.replace(indexOf, lastIndexOf + 1, (CharSequence) M0.substring(indexOf + 1, lastIndexOf));
                                spannableStringBuilder.setSpan(new r41(b0, b19), indexOf, lastIndexOf - 1, 33);
                            }
                            u31Var.b.setText(spannableStringBuilder);
                            u31Var.b.setSingleLine(false);
                            u31Var.b.setMaxLines(2);
                            b0.b(u31Var, 2750).j();
                            break;
                        } else {
                            eVar2.presentFragment(new PrivacyControlActivity(8, true));
                            break;
                        }
                }
            }
        });
        r09Var41.h = "tg://settings/privacy/auto-delete";
        final byte b18 = 18;
        r09 r09Var42 = new r09(yv7.s1, ki6.L0(2131747222), ki6.L0(2131746337), R.drawable.msg2_secret, new Runnable() { // from class: n09
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b18;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        kf6 kf6Var = new kf6();
                        eVar2.presentFragment(kf6Var);
                        kf6Var.j0(360928);
                        kf6Var.i0(256);
                        break;
                    case 1:
                        kf6 kf6Var2 = new kf6();
                        eVar2.presentFragment(kf6Var2);
                        kf6Var2.j0(360928);
                        kf6Var2.i0(32768);
                        break;
                    case 2:
                        kf6 kf6Var3 = new kf6();
                        eVar2.presentFragment(kf6Var3);
                        kf6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        kf6 kf6Var4 = new kf6();
                        eVar2.presentFragment(kf6Var4);
                        kf6Var4.i0(1024);
                        break;
                    case 5:
                        kf6 kf6Var5 = new kf6();
                        eVar2.presentFragment(kf6Var5);
                        kf6Var5.i0(2048);
                        break;
                    case 6:
                        kf6 kf6Var6 = new kf6();
                        eVar2.presentFragment(kf6Var6);
                        while (true) {
                            ArrayList arrayList = kf6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ef6) arrayList.get(i)).f) {
                                kf6Var6.b.k1(new oi(kf6Var6, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 11:
                        eVar2.showDialog(qk.R(eVar2, null));
                        break;
                    case 12:
                        e21.u(eVar2.getParentActivity(), ki6.M0(2131743689, null));
                        break;
                    case 13:
                        e21.u(eVar2.getParentActivity(), ki6.M0(2131746347, null));
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 18:
                        eVar2.presentFragment(PasscodeActivity.v0());
                        break;
                    case 19:
                        kf6 kf6Var7 = new kf6();
                        eVar2.presentFragment(kf6Var7);
                        kf6Var7.j0(3);
                        kf6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        gw8 gw8Var = new gw8();
                        gw8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(gw8Var);
                        break;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    default:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                }
            }
        });
        r09Var42.h = "tg://settings/privacy/passcode";
        r09 r09Var43 = null;
        if (fna.i1) {
            r09Var = r09Var40;
            final byte b19 = 21;
            r09Var2 = new r09(yv7.I1, ki6.L0(2131751125), "emailLoginRow", ki6.L0(2131746337), R.drawable.msg2_secret, new Runnable() { // from class: n09
                @Override // java.lang.Runnable
                public final void run() {
                    byte b52 = b19;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b52) {
                        case 0:
                            kf6 kf6Var = new kf6();
                            eVar2.presentFragment(kf6Var);
                            kf6Var.j0(360928);
                            kf6Var.i0(256);
                            break;
                        case 1:
                            kf6 kf6Var2 = new kf6();
                            eVar2.presentFragment(kf6Var2);
                            kf6Var2.j0(360928);
                            kf6Var2.i0(32768);
                            break;
                        case 2:
                            kf6 kf6Var3 = new kf6();
                            eVar2.presentFragment(kf6Var3);
                            kf6Var3.i0(512);
                            break;
                        case 3:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 4:
                            kf6 kf6Var4 = new kf6();
                            eVar2.presentFragment(kf6Var4);
                            kf6Var4.i0(1024);
                            break;
                        case 5:
                            kf6 kf6Var5 = new kf6();
                            eVar2.presentFragment(kf6Var5);
                            kf6Var5.i0(2048);
                            break;
                        case 6:
                            kf6 kf6Var6 = new kf6();
                            eVar2.presentFragment(kf6Var6);
                            while (true) {
                                ArrayList arrayList = kf6Var6.s;
                                if (i >= arrayList.size()) {
                                    break;
                                } else if (((ef6) arrayList.get(i)).f) {
                                    kf6Var6.b.k1(new oi(kf6Var6, i, (byte) 11));
                                    break;
                                } else {
                                    i++;
                                }
                            }
                        case 7:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            break;
                        case 8:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            break;
                        case 9:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 10:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            break;
                        case 11:
                            eVar2.showDialog(qk.R(eVar2, null));
                            break;
                        case 12:
                            e21.u(eVar2.getParentActivity(), ki6.M0(2131743689, null));
                            break;
                        case 13:
                            e21.u(eVar2.getParentActivity(), ki6.M0(2131746347, null));
                            break;
                        case 14:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 15:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 16:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            break;
                        case 17:
                            eVar2.presentFragment(new TwoStepVerificationActivity());
                            break;
                        case 18:
                            eVar2.presentFragment(PasscodeActivity.v0());
                            break;
                        case 19:
                            kf6 kf6Var7 = new kf6();
                            eVar2.presentFragment(kf6Var7);
                            kf6Var7.j0(3);
                            kf6Var7.i0(2);
                            break;
                        case 20:
                            eVar2.presentFragment(new v8(3));
                            break;
                        case 21:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            break;
                        case 22:
                            gw8 gw8Var = new gw8();
                            gw8Var.getMessagesController().H0(true);
                            eVar2.presentFragment(gw8Var);
                            break;
                        case 23:
                            eVar2.presentFragment(new SessionsActivity(0));
                            break;
                        case 24:
                            eVar2.presentFragment(new PrivacyControlActivity(6, true));
                            break;
                        case 25:
                            eVar2.presentFragment(new PrivacyControlActivity(0, true));
                            break;
                        case 26:
                            eVar2.presentFragment(new PrivacyControlActivity(4, true));
                            break;
                        case 27:
                            eVar2.presentFragment(new PrivacyControlActivity(5, true));
                            break;
                        case 28:
                            eVar2.presentFragment(new PrivacyControlActivity(3, true));
                            break;
                        default:
                            eVar2.presentFragment(new PrivacyControlActivity(2, true));
                            break;
                    }
                }
            });
            r09Var2.h = "tg://settings/privacy/login-email";
        } else {
            r09Var = r09Var40;
            r09Var2 = null;
        }
        final byte b20 = 22;
        r09 r09Var44 = new r09(101, ki6.L0(2131753635), ki6.L0(2131746337), R.drawable.msg_secret, new Runnable() { // from class: n09
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b20;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        kf6 kf6Var = new kf6();
                        eVar2.presentFragment(kf6Var);
                        kf6Var.j0(360928);
                        kf6Var.i0(256);
                        break;
                    case 1:
                        kf6 kf6Var2 = new kf6();
                        eVar2.presentFragment(kf6Var2);
                        kf6Var2.j0(360928);
                        kf6Var2.i0(32768);
                        break;
                    case 2:
                        kf6 kf6Var3 = new kf6();
                        eVar2.presentFragment(kf6Var3);
                        kf6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        kf6 kf6Var4 = new kf6();
                        eVar2.presentFragment(kf6Var4);
                        kf6Var4.i0(1024);
                        break;
                    case 5:
                        kf6 kf6Var5 = new kf6();
                        eVar2.presentFragment(kf6Var5);
                        kf6Var5.i0(2048);
                        break;
                    case 6:
                        kf6 kf6Var6 = new kf6();
                        eVar2.presentFragment(kf6Var6);
                        while (true) {
                            ArrayList arrayList = kf6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ef6) arrayList.get(i)).f) {
                                kf6Var6.b.k1(new oi(kf6Var6, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 11:
                        eVar2.showDialog(qk.R(eVar2, null));
                        break;
                    case 12:
                        e21.u(eVar2.getParentActivity(), ki6.M0(2131743689, null));
                        break;
                    case 13:
                        e21.u(eVar2.getParentActivity(), ki6.M0(2131746347, null));
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 18:
                        eVar2.presentFragment(PasscodeActivity.v0());
                        break;
                    case 19:
                        kf6 kf6Var7 = new kf6();
                        eVar2.presentFragment(kf6Var7);
                        kf6Var7.j0(3);
                        kf6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        gw8 gw8Var = new gw8();
                        gw8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(gw8Var);
                        break;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    default:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                }
            }
        });
        r09Var44.h = "tg://settings/privacy/blocked";
        final byte b21 = 23;
        r09 r09Var45 = new r09(yv7.u1, ki6.L0(2131745107), R.drawable.msg2_secret, new Runnable() { // from class: n09
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b21;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        kf6 kf6Var = new kf6();
                        eVar2.presentFragment(kf6Var);
                        kf6Var.j0(360928);
                        kf6Var.i0(256);
                        break;
                    case 1:
                        kf6 kf6Var2 = new kf6();
                        eVar2.presentFragment(kf6Var2);
                        kf6Var2.j0(360928);
                        kf6Var2.i0(32768);
                        break;
                    case 2:
                        kf6 kf6Var3 = new kf6();
                        eVar2.presentFragment(kf6Var3);
                        kf6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        kf6 kf6Var4 = new kf6();
                        eVar2.presentFragment(kf6Var4);
                        kf6Var4.i0(1024);
                        break;
                    case 5:
                        kf6 kf6Var5 = new kf6();
                        eVar2.presentFragment(kf6Var5);
                        kf6Var5.i0(2048);
                        break;
                    case 6:
                        kf6 kf6Var6 = new kf6();
                        eVar2.presentFragment(kf6Var6);
                        while (true) {
                            ArrayList arrayList = kf6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ef6) arrayList.get(i)).f) {
                                kf6Var6.b.k1(new oi(kf6Var6, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 11:
                        eVar2.showDialog(qk.R(eVar2, null));
                        break;
                    case 12:
                        e21.u(eVar2.getParentActivity(), ki6.M0(2131743689, null));
                        break;
                    case 13:
                        e21.u(eVar2.getParentActivity(), ki6.M0(2131746347, null));
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 18:
                        eVar2.presentFragment(PasscodeActivity.v0());
                        break;
                    case 19:
                        kf6 kf6Var7 = new kf6();
                        eVar2.presentFragment(kf6Var7);
                        kf6Var7.j0(3);
                        kf6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        gw8 gw8Var = new gw8();
                        gw8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(gw8Var);
                        break;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    default:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                }
            }
        });
        r09Var45.h = "tg://settings/devices";
        final byte b22 = 24;
        r09 r09Var46 = new r09(yv7.p1, ki6.L0(2131746356), ki6.L0(2131746337), R.drawable.msg_secret, new Runnable() { // from class: n09
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b22;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        kf6 kf6Var = new kf6();
                        eVar2.presentFragment(kf6Var);
                        kf6Var.j0(360928);
                        kf6Var.i0(256);
                        break;
                    case 1:
                        kf6 kf6Var2 = new kf6();
                        eVar2.presentFragment(kf6Var2);
                        kf6Var2.j0(360928);
                        kf6Var2.i0(32768);
                        break;
                    case 2:
                        kf6 kf6Var3 = new kf6();
                        eVar2.presentFragment(kf6Var3);
                        kf6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        kf6 kf6Var4 = new kf6();
                        eVar2.presentFragment(kf6Var4);
                        kf6Var4.i0(1024);
                        break;
                    case 5:
                        kf6 kf6Var5 = new kf6();
                        eVar2.presentFragment(kf6Var5);
                        kf6Var5.i0(2048);
                        break;
                    case 6:
                        kf6 kf6Var6 = new kf6();
                        eVar2.presentFragment(kf6Var6);
                        while (true) {
                            ArrayList arrayList = kf6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ef6) arrayList.get(i)).f) {
                                kf6Var6.b.k1(new oi(kf6Var6, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 11:
                        eVar2.showDialog(qk.R(eVar2, null));
                        break;
                    case 12:
                        e21.u(eVar2.getParentActivity(), ki6.M0(2131743689, null));
                        break;
                    case 13:
                        e21.u(eVar2.getParentActivity(), ki6.M0(2131746347, null));
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 18:
                        eVar2.presentFragment(PasscodeActivity.v0());
                        break;
                    case 19:
                        kf6 kf6Var7 = new kf6();
                        eVar2.presentFragment(kf6Var7);
                        kf6Var7.j0(3);
                        kf6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        gw8 gw8Var = new gw8();
                        gw8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(gw8Var);
                        break;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    default:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                }
            }
        });
        r09Var46.h = "tg://settings/privacy/phone-number/";
        final byte b23 = 25;
        r09 r09Var47 = new r09(yv7.m1, ki6.L0(2131746381), ki6.L0(2131746337), R.drawable.msg_secret, new Runnable() { // from class: n09
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b23;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        kf6 kf6Var = new kf6();
                        eVar2.presentFragment(kf6Var);
                        kf6Var.j0(360928);
                        kf6Var.i0(256);
                        break;
                    case 1:
                        kf6 kf6Var2 = new kf6();
                        eVar2.presentFragment(kf6Var2);
                        kf6Var2.j0(360928);
                        kf6Var2.i0(32768);
                        break;
                    case 2:
                        kf6 kf6Var3 = new kf6();
                        eVar2.presentFragment(kf6Var3);
                        kf6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        kf6 kf6Var4 = new kf6();
                        eVar2.presentFragment(kf6Var4);
                        kf6Var4.i0(1024);
                        break;
                    case 5:
                        kf6 kf6Var5 = new kf6();
                        eVar2.presentFragment(kf6Var5);
                        kf6Var5.i0(2048);
                        break;
                    case 6:
                        kf6 kf6Var6 = new kf6();
                        eVar2.presentFragment(kf6Var6);
                        while (true) {
                            ArrayList arrayList = kf6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ef6) arrayList.get(i)).f) {
                                kf6Var6.b.k1(new oi(kf6Var6, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 11:
                        eVar2.showDialog(qk.R(eVar2, null));
                        break;
                    case 12:
                        e21.u(eVar2.getParentActivity(), ki6.M0(2131743689, null));
                        break;
                    case 13:
                        e21.u(eVar2.getParentActivity(), ki6.M0(2131746347, null));
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 18:
                        eVar2.presentFragment(PasscodeActivity.v0());
                        break;
                    case 19:
                        kf6 kf6Var7 = new kf6();
                        eVar2.presentFragment(kf6Var7);
                        kf6Var7.j0(3);
                        kf6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        gw8 gw8Var = new gw8();
                        gw8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(gw8Var);
                        break;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    default:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                }
            }
        });
        r09Var47.h = "tg://settings/privacy/last-seen";
        final byte b24 = 26;
        r09 r09Var48 = new r09(yv7.n1, ki6.L0(2131746343), ki6.L0(2131746337), R.drawable.msg_secret, new Runnable() { // from class: n09
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b24;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        kf6 kf6Var = new kf6();
                        eVar2.presentFragment(kf6Var);
                        kf6Var.j0(360928);
                        kf6Var.i0(256);
                        break;
                    case 1:
                        kf6 kf6Var2 = new kf6();
                        eVar2.presentFragment(kf6Var2);
                        kf6Var2.j0(360928);
                        kf6Var2.i0(32768);
                        break;
                    case 2:
                        kf6 kf6Var3 = new kf6();
                        eVar2.presentFragment(kf6Var3);
                        kf6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        kf6 kf6Var4 = new kf6();
                        eVar2.presentFragment(kf6Var4);
                        kf6Var4.i0(1024);
                        break;
                    case 5:
                        kf6 kf6Var5 = new kf6();
                        eVar2.presentFragment(kf6Var5);
                        kf6Var5.i0(2048);
                        break;
                    case 6:
                        kf6 kf6Var6 = new kf6();
                        eVar2.presentFragment(kf6Var6);
                        while (true) {
                            ArrayList arrayList = kf6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ef6) arrayList.get(i)).f) {
                                kf6Var6.b.k1(new oi(kf6Var6, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 11:
                        eVar2.showDialog(qk.R(eVar2, null));
                        break;
                    case 12:
                        e21.u(eVar2.getParentActivity(), ki6.M0(2131743689, null));
                        break;
                    case 13:
                        e21.u(eVar2.getParentActivity(), ki6.M0(2131746347, null));
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 18:
                        eVar2.presentFragment(PasscodeActivity.v0());
                        break;
                    case 19:
                        kf6 kf6Var7 = new kf6();
                        eVar2.presentFragment(kf6Var7);
                        kf6Var7.j0(3);
                        kf6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        gw8 gw8Var = new gw8();
                        gw8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(gw8Var);
                        break;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    default:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                }
            }
        });
        r09Var48.h = "tg://settings/privacy/profile-photos";
        final byte b25 = 27;
        r09 r09Var49 = new r09(yv7.o1, ki6.L0(2131746403), ki6.L0(2131746337), R.drawable.msg_secret, new Runnable() { // from class: n09
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b25;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        kf6 kf6Var = new kf6();
                        eVar2.presentFragment(kf6Var);
                        kf6Var.j0(360928);
                        kf6Var.i0(256);
                        break;
                    case 1:
                        kf6 kf6Var2 = new kf6();
                        eVar2.presentFragment(kf6Var2);
                        kf6Var2.j0(360928);
                        kf6Var2.i0(32768);
                        break;
                    case 2:
                        kf6 kf6Var3 = new kf6();
                        eVar2.presentFragment(kf6Var3);
                        kf6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        kf6 kf6Var4 = new kf6();
                        eVar2.presentFragment(kf6Var4);
                        kf6Var4.i0(1024);
                        break;
                    case 5:
                        kf6 kf6Var5 = new kf6();
                        eVar2.presentFragment(kf6Var5);
                        kf6Var5.i0(2048);
                        break;
                    case 6:
                        kf6 kf6Var6 = new kf6();
                        eVar2.presentFragment(kf6Var6);
                        while (true) {
                            ArrayList arrayList = kf6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ef6) arrayList.get(i)).f) {
                                kf6Var6.b.k1(new oi(kf6Var6, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 11:
                        eVar2.showDialog(qk.R(eVar2, null));
                        break;
                    case 12:
                        e21.u(eVar2.getParentActivity(), ki6.M0(2131743689, null));
                        break;
                    case 13:
                        e21.u(eVar2.getParentActivity(), ki6.M0(2131746347, null));
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 18:
                        eVar2.presentFragment(PasscodeActivity.v0());
                        break;
                    case 19:
                        kf6 kf6Var7 = new kf6();
                        eVar2.presentFragment(kf6Var7);
                        kf6Var7.j0(3);
                        kf6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        gw8 gw8Var = new gw8();
                        gw8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(gw8Var);
                        break;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    default:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                }
            }
        });
        r09Var49.h = "tg://settings/privacy/forwards";
        final byte b26 = 28;
        r09 r09Var50 = new r09(yv7.G1, ki6.L0(2131746366), ki6.L0(2131746337), R.drawable.msg_secret, new Runnable() { // from class: n09
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b26;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        kf6 kf6Var = new kf6();
                        eVar2.presentFragment(kf6Var);
                        kf6Var.j0(360928);
                        kf6Var.i0(256);
                        break;
                    case 1:
                        kf6 kf6Var2 = new kf6();
                        eVar2.presentFragment(kf6Var2);
                        kf6Var2.j0(360928);
                        kf6Var2.i0(32768);
                        break;
                    case 2:
                        kf6 kf6Var3 = new kf6();
                        eVar2.presentFragment(kf6Var3);
                        kf6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        kf6 kf6Var4 = new kf6();
                        eVar2.presentFragment(kf6Var4);
                        kf6Var4.i0(1024);
                        break;
                    case 5:
                        kf6 kf6Var5 = new kf6();
                        eVar2.presentFragment(kf6Var5);
                        kf6Var5.i0(2048);
                        break;
                    case 6:
                        kf6 kf6Var6 = new kf6();
                        eVar2.presentFragment(kf6Var6);
                        while (true) {
                            ArrayList arrayList = kf6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ef6) arrayList.get(i)).f) {
                                kf6Var6.b.k1(new oi(kf6Var6, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 11:
                        eVar2.showDialog(qk.R(eVar2, null));
                        break;
                    case 12:
                        e21.u(eVar2.getParentActivity(), ki6.M0(2131743689, null));
                        break;
                    case 13:
                        e21.u(eVar2.getParentActivity(), ki6.M0(2131746347, null));
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 18:
                        eVar2.presentFragment(PasscodeActivity.v0());
                        break;
                    case 19:
                        kf6 kf6Var7 = new kf6();
                        eVar2.presentFragment(kf6Var7);
                        kf6Var7.j0(3);
                        kf6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        gw8 gw8Var = new gw8();
                        gw8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(gw8Var);
                        break;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    default:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                }
            }
        });
        r09Var50.h = "tg://settings/privacy/calls/p2p";
        final byte b27 = 29;
        r09 r09Var51 = new r09(yv7.q1, ki6.L0(2131752539), ki6.L0(2131746337), R.drawable.msg_secret, new Runnable() { // from class: n09
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b27;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        kf6 kf6Var = new kf6();
                        eVar2.presentFragment(kf6Var);
                        kf6Var.j0(360928);
                        kf6Var.i0(256);
                        break;
                    case 1:
                        kf6 kf6Var2 = new kf6();
                        eVar2.presentFragment(kf6Var2);
                        kf6Var2.j0(360928);
                        kf6Var2.i0(32768);
                        break;
                    case 2:
                        kf6 kf6Var3 = new kf6();
                        eVar2.presentFragment(kf6Var3);
                        kf6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        kf6 kf6Var4 = new kf6();
                        eVar2.presentFragment(kf6Var4);
                        kf6Var4.i0(1024);
                        break;
                    case 5:
                        kf6 kf6Var5 = new kf6();
                        eVar2.presentFragment(kf6Var5);
                        kf6Var5.i0(2048);
                        break;
                    case 6:
                        kf6 kf6Var6 = new kf6();
                        eVar2.presentFragment(kf6Var6);
                        while (true) {
                            ArrayList arrayList = kf6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ef6) arrayList.get(i)).f) {
                                kf6Var6.b.k1(new oi(kf6Var6, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 11:
                        eVar2.showDialog(qk.R(eVar2, null));
                        break;
                    case 12:
                        e21.u(eVar2.getParentActivity(), ki6.M0(2131743689, null));
                        break;
                    case 13:
                        e21.u(eVar2.getParentActivity(), ki6.M0(2131746347, null));
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 18:
                        eVar2.presentFragment(PasscodeActivity.v0());
                        break;
                    case 19:
                        kf6 kf6Var7 = new kf6();
                        eVar2.presentFragment(kf6Var7);
                        kf6Var7.j0(3);
                        kf6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        gw8 gw8Var = new gw8();
                        gw8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(gw8Var);
                        break;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    default:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                }
            }
        });
        r09Var51.h = "tg://settings/privacy/calls";
        final byte b28 = 1;
        r09 r09Var52 = new r09(yv7.r1, ki6.L0(2131746383), ki6.L0(2131746337), R.drawable.msg_secret, new Runnable() { // from class: p09
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b28;
                int i = 0;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.Z = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new s81());
                        return;
                    case 20:
                        eVar2.presentFragment(new s81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new s81());
                        return;
                    case 23:
                        eVar2.presentFragment(new s81());
                        return;
                    case 24:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (b6f.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new po6(i));
                }
            }
        });
        r09Var52.h = "tg://settings/privacy/invites";
        final byte b29 = 1;
        r09 r09Var53 = new r09(123, ki6.L0(2131746324), ki6.L0(2131746337), R.drawable.msg_secret, new Runnable() { // from class: o09
            @Override // java.lang.Runnable
            public final void run() {
                byte b182 = b29;
                e eVar2 = eVar;
                int i = currentAccount;
                switch (b182) {
                    case 0:
                        if (b6f.h(i).t0 >= 0) {
                            eVar2.presentFragment(new y80());
                            break;
                        }
                        break;
                    default:
                        if (!b6f.h(i).p()) {
                            u41 b0 = u41.b0(eVar2);
                            b0.getClass();
                            u31 u31Var = new u31(b0.X(), null);
                            byte b192 = 0;
                            u31Var.h(R.raw.voip_muted, new String[0]);
                            String M0 = ki6.M0(2131746321, null);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                            int indexOf = M0.indexOf(42);
                            int lastIndexOf = M0.lastIndexOf(42);
                            if (indexOf >= 0) {
                                spannableStringBuilder.replace(indexOf, lastIndexOf + 1, (CharSequence) M0.substring(indexOf + 1, lastIndexOf));
                                spannableStringBuilder.setSpan(new r41(b0, b192), indexOf, lastIndexOf - 1, 33);
                            }
                            u31Var.b.setText(spannableStringBuilder);
                            u31Var.b.setSingleLine(false);
                            u31Var.b.setMaxLines(2);
                            b0.b(u31Var, 2750).j();
                            break;
                        } else {
                            eVar2.presentFragment(new PrivacyControlActivity(8, true));
                            break;
                        }
                }
            }
        });
        r09Var53.h = "tg://settings/privacy/voice";
        if (gj7.w1(currentAccount).r4.b1.f()) {
            r09Var3 = r09Var53;
            final byte b30 = 3;
            r09Var4 = new r09(yv7.F1, ki6.L0(2131754124), "newChatsRow", ki6.L0(2131746337), R.drawable.msg2_secret, new Runnable() { // from class: p09
                @Override // java.lang.Runnable
                public final void run() {
                    byte b62 = b30;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b62) {
                        case 0:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            return;
                        case 1:
                            eVar2.presentFragment(new PrivacyControlActivity(1, true));
                            return;
                        case 2:
                            break;
                        case 3:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 4:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 5:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 6:
                            eVar2.presentFragment(new SessionsActivity(1));
                            return;
                        case 7:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 8:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 9:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 10:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            return;
                        case 11:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 12:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 13:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 14:
                            eVar2.presentFragment(new SessionsActivity(0));
                            return;
                        case 15:
                            eVar2.presentFragment(new SessionsActivity(0));
                            return;
                        case 16:
                            SessionsActivity sessionsActivity = new SessionsActivity(0);
                            sessionsActivity.Z = true;
                            eVar2.presentFragment(sessionsActivity);
                            return;
                        case 17:
                            eVar2.presentFragment(new DataSettingsActivity());
                            return;
                        case 18:
                            eVar2.presentFragment(new DataSettingsActivity());
                            return;
                        case 19:
                            eVar2.presentFragment(new s81());
                            return;
                        case 20:
                            eVar2.presentFragment(new s81());
                            return;
                        case 21:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            return;
                        case 22:
                            eVar2.presentFragment(new s81());
                            return;
                        case 23:
                            eVar2.presentFragment(new s81());
                            return;
                        case 24:
                            eVar2.presentFragment(new ab3());
                            return;
                        case 25:
                            eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                            return;
                        case 26:
                            eVar2.presentFragment(new DataSettingsActivity());
                            return;
                        case 27:
                            eVar2.presentFragment(new DataAutoDownloadActivity(0));
                            return;
                        case 28:
                            eVar2.presentFragment(new DataAutoDownloadActivity(1));
                            return;
                        default:
                            eVar2.presentFragment(new DataAutoDownloadActivity(2));
                            return;
                    }
                    while (true) {
                        if (i >= 4) {
                            i = -1;
                        } else if (b6f.h(i).o()) {
                            i++;
                        }
                    }
                    if (i >= 0) {
                        eVar2.presentFragment(new po6(i));
                    }
                }
            });
            r09Var4.h = "tg://settings/privacy/archive-and-mute";
        } else {
            r09Var3 = r09Var53;
            r09Var4 = null;
        }
        final byte b31 = 4;
        r09 r09Var54 = new r09(yv7.w1, ki6.L0(2131751519), "deleteAccountRow", ki6.L0(2131746337), R.drawable.msg2_secret, new Runnable() { // from class: p09
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b31;
                int i = 0;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.Z = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new s81());
                        return;
                    case 20:
                        eVar2.presentFragment(new s81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new s81());
                        return;
                    case 23:
                        eVar2.presentFragment(new s81());
                        return;
                    case 24:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (b6f.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new po6(i));
                }
            }
        });
        r09Var54.h = "tg://settings/privacy/self-destruct";
        final byte b32 = 5;
        r09 r09Var55 = new r09(yv7.x1, ki6.L0(2131746363), "paymentsClearRow", ki6.L0(2131746337), R.drawable.msg2_secret, new Runnable() { // from class: p09
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b32;
                int i = 0;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.Z = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new s81());
                        return;
                    case 20:
                        eVar2.presentFragment(new s81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new s81());
                        return;
                    case 23:
                        eVar2.presentFragment(new s81());
                        return;
                    case 24:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (b6f.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new po6(i));
                }
            }
        });
        r09Var55.h = "tg://settings/privacy/data-settings/clear-payment-info";
        final byte b33 = 6;
        r09 r09Var56 = new r09(yv7.y1, ki6.L0(2131742257), ki6.L0(2131746337), R.drawable.msg2_secret, new Runnable() { // from class: p09
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b33;
                int i = 0;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.Z = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new s81());
                        return;
                    case 20:
                        eVar2.presentFragment(new s81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new s81());
                        return;
                    case 23:
                        eVar2.presentFragment(new s81());
                        return;
                    case 24:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (b6f.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new po6(i));
                }
            }
        });
        r09Var56.h = "tg://settings/privacy/active-websites";
        final byte b34 = 7;
        r09 r09Var57 = new r09(yv7.z1, ki6.L0(2131743745), "contactsDeleteRow", ki6.L0(2131746337), R.drawable.msg2_secret, new Runnable() { // from class: p09
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b34;
                int i = 0;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.Z = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new s81());
                        return;
                    case 20:
                        eVar2.presentFragment(new s81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new s81());
                        return;
                    case 23:
                        eVar2.presentFragment(new s81());
                        return;
                    case 24:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (b6f.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new po6(i));
                }
            }
        });
        r09Var57.h = "tg://settings/privacy/data-settings/delete-synced";
        final byte b35 = 8;
        r09 r09Var58 = new r09(yv7.A1, ki6.L0(2131743747), "contactsSyncRow", ki6.L0(2131746337), R.drawable.msg2_secret, new Runnable() { // from class: p09
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b35;
                int i = 0;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.Z = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new s81());
                        return;
                    case 20:
                        eVar2.presentFragment(new s81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new s81());
                        return;
                    case 23:
                        eVar2.presentFragment(new s81());
                        return;
                    case 24:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (b6f.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new po6(i));
                }
            }
        });
        r09Var58.h = "tg://settings/privacy/data-settings/sync-contacts";
        final byte b36 = 9;
        r09 r09Var59 = new r09(yv7.B1, ki6.L0(2131743861), "contactsSuggestRow", ki6.L0(2131746337), R.drawable.msg2_secret, new Runnable() { // from class: p09
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b36;
                int i = 0;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.Z = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new s81());
                        return;
                    case 20:
                        eVar2.presentFragment(new s81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new s81());
                        return;
                    case 23:
                        eVar2.presentFragment(new s81());
                        return;
                    case 24:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (b6f.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new po6(i));
                }
            }
        });
        r09Var59.h = "tg://settings/privacy/data-settings/suggest-contacts";
        final byte b37 = 11;
        r09 r09Var60 = new r09(yv7.C1, ki6.L0(2131748328), "secretMapRow", ki6.L0(2131746337), R.drawable.msg2_secret, new Runnable() { // from class: p09
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b37;
                int i = 0;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.Z = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new s81());
                        return;
                    case 20:
                        eVar2.presentFragment(new s81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new s81());
                        return;
                    case 23:
                        eVar2.presentFragment(new s81());
                        return;
                    case 24:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (b6f.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new po6(i));
                }
            }
        });
        r09Var60.h = "tg://settings/privacy/data-settings/map-provider";
        final byte b38 = 12;
        r09 r09Var61 = new r09(yv7.D1, ki6.L0(2131745246), "secretWebpageRow", ki6.L0(2131746337), R.drawable.msg2_secret, new Runnable() { // from class: p09
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b38;
                int i = 0;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.Z = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new s81());
                        return;
                    case 20:
                        eVar2.presentFragment(new s81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new s81());
                        return;
                    case 23:
                        eVar2.presentFragment(new s81());
                        return;
                    case 24:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (b6f.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new po6(i));
                }
            }
        });
        r09Var61.h = "tg://settings/privacy/data-settings/link-previews";
        final byte b39 = 14;
        r09 r09Var62 = new r09(yv7.E1, ki6.L0(2131751378), R.drawable.msg2_devices, new Runnable() { // from class: p09
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b39;
                int i = 0;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.Z = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new s81());
                        return;
                    case 20:
                        eVar2.presentFragment(new s81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new s81());
                        return;
                    case 23:
                        eVar2.presentFragment(new s81());
                        return;
                    case 24:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (b6f.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new po6(i));
                }
            }
        });
        r09Var62.h = "tg://settings/devices";
        final byte b40 = 15;
        r09 r09Var63 = new r09(yv7.F1, ki6.L0(2131743657), "terminateAllSessionsRow", ki6.L0(2131751378), R.drawable.msg2_devices, new Runnable() { // from class: p09
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b40;
                int i = 0;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.Z = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new s81());
                        return;
                    case 20:
                        eVar2.presentFragment(new s81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new s81());
                        return;
                    case 23:
                        eVar2.presentFragment(new s81());
                        return;
                    case 24:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (b6f.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new po6(i));
                }
            }
        });
        r09Var63.h = "tg://settings/devices/terminate-sessions";
        final byte b41 = 16;
        r09 r09Var64 = new r09(yv7.G1, ki6.L0(2131748556), ki6.L0(2131751378), R.drawable.msg2_devices, new Runnable() { // from class: p09
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b41;
                int i = 0;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.Z = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new s81());
                        return;
                    case 20:
                        eVar2.presentFragment(new s81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new s81());
                        return;
                    case 23:
                        eVar2.presentFragment(new s81());
                        return;
                    case 24:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (b6f.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new po6(i));
                }
            }
        });
        r09Var64.h = "tg://settings/devices/link-desktop";
        final byte b42 = 17;
        r09 r09Var65 = new r09(yv7.d3, ki6.L0(2131751600), R.drawable.msg2_data, new Runnable() { // from class: p09
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b42;
                int i = 0;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.Z = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new s81());
                        return;
                    case 20:
                        eVar2.presentFragment(new s81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new s81());
                        return;
                    case 23:
                        eVar2.presentFragment(new s81());
                        return;
                    case 24:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (b6f.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new po6(i));
                }
            }
        });
        r09Var65.h = "tg://settings/privacy/data-settings";
        final byte b43 = 18;
        r09 r09Var66 = new r09(yv7.e3, ki6.L0(2131751599), "usageSectionRow", ki6.L0(2131751600), R.drawable.msg2_data, new Runnable() { // from class: p09
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b43;
                int i = 0;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.Z = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new s81());
                        return;
                    case 20:
                        eVar2.presentFragment(new s81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new s81());
                        return;
                    case 23:
                        eVar2.presentFragment(new s81());
                        return;
                    case 24:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (b6f.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new po6(i));
                }
            }
        });
        final byte b44 = 19;
        r09 r09Var67 = new r09(yv7.f3, ki6.L0(2131744269), ki6.L0(2131751600), R.drawable.msg2_data, new Runnable() { // from class: p09
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b44;
                int i = 0;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.Z = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new s81());
                        return;
                    case 20:
                        eVar2.presentFragment(new s81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new s81());
                        return;
                    case 23:
                        eVar2.presentFragment(new s81());
                        return;
                    case 24:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (b6f.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new po6(i));
                }
            }
        });
        r09Var67.h = "tg://settings/data/storage";
        final byte b45 = 20;
        r09 r09Var68 = new r09(203, ki6.L0(2131748702), "keepMediaRow", ki6.L0(2131751600), ki6.L0(2131744269), R.drawable.msg2_data, new Runnable() { // from class: p09
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b45;
                int i = 0;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.Z = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new s81());
                        return;
                    case 20:
                        eVar2.presentFragment(new s81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new s81());
                        return;
                    case 23:
                        eVar2.presentFragment(new s81());
                        return;
                    case 24:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (b6f.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new po6(i));
                }
            }
        });
        final byte b46 = 22;
        r09 r09Var69 = new r09(yv7.h3, ki6.L0(2131751998), "cacheRow", ki6.L0(2131751600), ki6.L0(2131744269), R.drawable.msg2_data, new Runnable() { // from class: p09
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b46;
                int i = 0;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.Z = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new s81());
                        return;
                    case 20:
                        eVar2.presentFragment(new s81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new s81());
                        return;
                    case 23:
                        eVar2.presentFragment(new s81());
                        return;
                    case 24:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (b6f.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new po6(i));
                }
            }
        });
        final byte b47 = 23;
        r09 r09Var70 = new r09(yv7.i3, ki6.L0(2131748413), "databaseRow", ki6.L0(2131751600), ki6.L0(2131744269), R.drawable.msg2_data, new Runnable() { // from class: p09
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b47;
                int i = 0;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.Z = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new s81());
                        return;
                    case 20:
                        eVar2.presentFragment(new s81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new s81());
                        return;
                    case 23:
                        eVar2.presentFragment(new s81());
                        return;
                    case 24:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (b6f.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new po6(i));
                }
            }
        });
        final byte b48 = 24;
        r09 r09Var71 = new r09(yv7.j3, ki6.L0(2131747932), ki6.L0(2131751600), R.drawable.msg2_data, new Runnable() { // from class: p09
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b48;
                int i = 0;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.Z = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new s81());
                        return;
                    case 20:
                        eVar2.presentFragment(new s81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new s81());
                        return;
                    case 23:
                        eVar2.presentFragment(new s81());
                        return;
                    case 24:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (b6f.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new po6(i));
                }
            }
        });
        r09Var71.h = "tg://settings/data/usage";
        final byte b49 = 26;
        r09 r09Var72 = new r09(yv7.k3, ki6.L0(2131753721), "mediaDownloadSectionRow", ki6.L0(2131751600), R.drawable.msg2_data, new Runnable() { // from class: p09
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b49;
                int i = 0;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.Z = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new s81());
                        return;
                    case 20:
                        eVar2.presentFragment(new s81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new s81());
                        return;
                    case 23:
                        eVar2.presentFragment(new s81());
                        return;
                    case 24:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (b6f.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new po6(i));
                }
            }
        });
        final byte b50 = 27;
        r09 r09Var73 = new r09(yv7.l3, ki6.L0(2131742230), ki6.L0(2131751600), R.drawable.msg2_data, new Runnable() { // from class: p09
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b50;
                int i = 0;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.Z = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new s81());
                        return;
                    case 20:
                        eVar2.presentFragment(new s81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new s81());
                        return;
                    case 23:
                        eVar2.presentFragment(new s81());
                        return;
                    case 24:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (b6f.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new po6(i));
                }
            }
        });
        final byte b51 = 28;
        r09 r09Var74 = new r09(yv7.m3, ki6.L0(2131742232), ki6.L0(2131751600), R.drawable.msg2_data, new Runnable() { // from class: p09
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b51;
                int i = 0;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.Z = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new s81());
                        return;
                    case 20:
                        eVar2.presentFragment(new s81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new s81());
                        return;
                    case 23:
                        eVar2.presentFragment(new s81());
                        return;
                    case 24:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (b6f.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new po6(i));
                }
            }
        });
        final byte b52 = 29;
        r09 r09Var75 = new r09(yv7.n3, ki6.L0(2131742231), ki6.L0(2131751600), R.drawable.msg2_data, new Runnable() { // from class: p09
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b52;
                int i = 0;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.Z = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new s81());
                        return;
                    case 20:
                        eVar2.presentFragment(new s81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new s81());
                        return;
                    case 23:
                        eVar2.presentFragment(new s81());
                        return;
                    case 24:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (b6f.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new po6(i));
                }
            }
        });
        r09 r09Var76 = new r09(yv7.o3, ki6.L0(2131745672), "resetDownloadRow", ki6.L0(2131751600), R.drawable.msg2_data, new q09(eVar, (byte) 0));
        r09Var76.h = "tg://settings/data/auto-download/reset";
        r09 r09Var77 = new r09(215, ki6.L0(2131743887), "streamSectionRow", ki6.L0(2131751600), R.drawable.msg2_data, new q09(eVar, (byte) 1));
        r09 r09Var78 = new r09(yv7.s3, ki6.L0(2131751067), "enableStreamRow", ki6.L0(2131751600), R.drawable.msg2_data, new xh0(eVar, (byte) 7));
        r09 r09Var79 = new r09(yv7.t3, ki6.L0(2131752539), "callsSectionRow", ki6.L0(2131751600), R.drawable.msg2_data, new xh0(eVar, (byte) 8));
        r09 r09Var80 = new r09(yv7.u3, ki6.L0(2131742674), "useLessDataForCallsRow", ki6.L0(2131751600), R.drawable.msg2_data, new xh0(eVar, (byte) 9));
        r09Var80.h = "tg://settings/data/use-less-data";
        r09 r09Var81 = new r09(yv7.v3, ki6.L0(2131742703), "quickRepliesRow", ki6.L0(2131751600), R.drawable.msg2_data, new xh0(eVar, (byte) 10));
        r09 r09Var82 = new r09(yv7.w3, ki6.L0(2131746165), ki6.L0(2131751600), R.drawable.msg2_data, new xh0(eVar, (byte) 12));
        r09Var82.h = "tg://settings/data/proxy";
        r09 r09Var83 = new r09(yv7.v1, ki6.L0(2131746407), "clearDraftsRow", ki6.L0(2131751600), R.drawable.msg2_data, new xh0(eVar, (byte) 13));
        r09Var83.h = "tg://settings/privacy/data-settings/delete-cloud-drafts";
        r09 r09Var84 = new r09(yv7.y3, ki6.L0(2131745491), "saveToGallerySectionRow", ki6.L0(2131751600), R.drawable.msg2_data, new xh0(eVar, (byte) 14));
        r09 r09Var85 = new r09(yv7.z3, ki6.L0(2131745481), "saveToGalleryPeerRow", ki6.L0(2131751600), ki6.L0(2131745491), R.drawable.msg2_data, new xh0(eVar, (byte) 15));
        r09Var85.h = "tg://settings/data/save-to-photos/chats";
        r09 r09Var86 = new r09(yv7.A3, ki6.L0(2131745488), "saveToGalleryGroupsRow", ki6.L0(2131751600), ki6.L0(2131745491), R.drawable.msg2_data, new xh0(eVar, (byte) 16));
        r09Var86.h = "tg://settings/data/save-to-photos/groups";
        r09 r09Var87 = new r09(yv7.B3, ki6.L0(2131745490), "saveToGalleryChannelsRow", ki6.L0(2131751600), ki6.L0(2131745491), R.drawable.msg2_data, new xh0(eVar, (byte) 18));
        r09Var87.h = "tg://settings/data/save-to-photos/channels";
        r09 r09Var88 = new r09(yv7.W4, ki6.L0(2131752134), R.drawable.msg2_discussion, new xh0(eVar, (byte) 19));
        r09Var88.h = "tg://settings/appearance/themes";
        r09 r09Var89 = new r09(yv7.X4, ki6.L0(2131743640), "textSizeHeaderRow", ki6.L0(2131752134), R.drawable.msg2_discussion, new xh0(eVar, (byte) 20));
        r09Var89.h = "tg://settings/appearance/text-size";
        r09 r09Var90 = new r09(yv7.Y4, ki6.L0(2131752493), ki6.L0(2131752134), R.drawable.msg2_discussion, new xh0(eVar, (byte) 21));
        r09Var90.h = "tg://settings/appearance/wallpapers";
        r09 r09Var91 = new r09(yv7.Z4, ki6.L0(2131745094), null, ki6.L0(2131752134), ki6.L0(2131752168), R.drawable.msg2_discussion, new xh0(eVar, (byte) 22));
        r09 r09Var92 = new r09(yv7.a5, ki6.L0(2131745669), "resetRow", ki6.L0(2131752134), ki6.L0(2131752168), R.drawable.msg2_discussion, new xh0(eVar, (byte) 24));
        r09 r09Var93 = new r09(yv7.c5, ki6.L0(2131751934), "themeHeaderRow", ki6.L0(2131752134), R.drawable.msg2_discussion, new xh0(eVar, (byte) 25));
        r09 r09Var94 = new r09(yv7.p5, ki6.L0(2131752821), null, ki6.L0(2131752134), R.drawable.msg2_discussion, new xh0(eVar, (byte) 26));
        r09 r09Var95 = new r09(yv7.q5, ki6.L0(2131751635), "createNewThemeRow", ki6.L0(2131752134), ki6.L0(2131752821), R.drawable.msg2_discussion, new xh0(eVar, (byte) 27));
        r09Var95.h = "tg://settings/appearance/themes/create";
        r09 r09Var96 = new r09(yv7.r5, ki6.L0(2131752783), "bubbleRadiusHeaderRow", ki6.L0(2131752134), R.drawable.msg2_discussion, new xh0(eVar, (byte) 29));
        r09Var96.h = "tg://settings/appearance/message-corners";
        final byte b53 = 0;
        r09 r09Var97 = new r09(yv7.s5, ki6.L0(2131752149), "chatListHeaderRow", ki6.L0(2131752134), R.drawable.msg2_discussion, new Runnable() { // from class: l09
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b53;
                e eVar2 = eVar;
                switch (b92) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        emb.t(0, eVar2);
                        break;
                    case 3:
                        emb.t(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        xwa xwaVar = new xwa();
                        xwaVar.w = (byte) 6;
                        xwaVar.p0();
                        eVar2.presentFragment(xwaVar);
                        break;
                    case 19:
                        xwa xwaVar2 = new xwa();
                        xwaVar2.w = (byte) 2;
                        xwaVar2.p0();
                        eVar2.presentFragment(xwaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        xwa xwaVar3 = new xwa();
                        xwaVar3.w = (byte) 1;
                        xwaVar3.p0();
                        eVar2.presentFragment(xwaVar3);
                        break;
                    case 22:
                        xwa xwaVar4 = new xwa();
                        xwaVar4.w = (byte) 4;
                        xwaVar4.p0();
                        eVar2.presentFragment(xwaVar4);
                        break;
                    case 23:
                        xwa xwaVar5 = new xwa();
                        xwaVar5.w = (byte) 3;
                        xwaVar5.p0();
                        eVar2.presentFragment(xwaVar5);
                        break;
                    case 24:
                        xwa xwaVar6 = new xwa();
                        xwaVar6.w = (byte) 10;
                        xwaVar6.p0();
                        eVar2.presentFragment(xwaVar6);
                        break;
                    case 25:
                        xwa xwaVar7 = new xwa();
                        xwaVar7.w = (byte) 11;
                        xwaVar7.p0();
                        eVar2.presentFragment(xwaVar7);
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                }
            }
        });
        final byte b54 = 1;
        r09 r09Var98 = new r09(yv7.t5, ki6.L0(2131752146), "swipeGestureHeaderRow", ki6.L0(2131752134), R.drawable.msg2_discussion, new Runnable() { // from class: l09
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b54;
                e eVar2 = eVar;
                switch (b92) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        emb.t(0, eVar2);
                        break;
                    case 3:
                        emb.t(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        xwa xwaVar = new xwa();
                        xwaVar.w = (byte) 6;
                        xwaVar.p0();
                        eVar2.presentFragment(xwaVar);
                        break;
                    case 19:
                        xwa xwaVar2 = new xwa();
                        xwaVar2.w = (byte) 2;
                        xwaVar2.p0();
                        eVar2.presentFragment(xwaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        xwa xwaVar3 = new xwa();
                        xwaVar3.w = (byte) 1;
                        xwaVar3.p0();
                        eVar2.presentFragment(xwaVar3);
                        break;
                    case 22:
                        xwa xwaVar4 = new xwa();
                        xwaVar4.w = (byte) 4;
                        xwaVar4.p0();
                        eVar2.presentFragment(xwaVar4);
                        break;
                    case 23:
                        xwa xwaVar5 = new xwa();
                        xwaVar5.w = (byte) 3;
                        xwaVar5.p0();
                        eVar2.presentFragment(xwaVar5);
                        break;
                    case 24:
                        xwa xwaVar6 = new xwa();
                        xwaVar6.w = (byte) 10;
                        xwaVar6.p0();
                        eVar2.presentFragment(xwaVar6);
                        break;
                    case 25:
                        xwa xwaVar7 = new xwa();
                        xwaVar7.w = (byte) 11;
                        xwaVar7.p0();
                        eVar2.presentFragment(xwaVar7);
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                }
            }
        });
        final byte b55 = 2;
        r09 r09Var99 = new r09(yv7.u5, ki6.L0(2131754193), "appIconHeaderRow", ki6.L0(2131752134), R.drawable.msg2_discussion, new Runnable() { // from class: l09
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b55;
                e eVar2 = eVar;
                switch (b92) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        emb.t(0, eVar2);
                        break;
                    case 3:
                        emb.t(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        xwa xwaVar = new xwa();
                        xwaVar.w = (byte) 6;
                        xwaVar.p0();
                        eVar2.presentFragment(xwaVar);
                        break;
                    case 19:
                        xwa xwaVar2 = new xwa();
                        xwaVar2.w = (byte) 2;
                        xwaVar2.p0();
                        eVar2.presentFragment(xwaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        xwa xwaVar3 = new xwa();
                        xwaVar3.w = (byte) 1;
                        xwaVar3.p0();
                        eVar2.presentFragment(xwaVar3);
                        break;
                    case 22:
                        xwa xwaVar4 = new xwa();
                        xwaVar4.w = (byte) 4;
                        xwaVar4.p0();
                        eVar2.presentFragment(xwaVar4);
                        break;
                    case 23:
                        xwa xwaVar5 = new xwa();
                        xwaVar5.w = (byte) 3;
                        xwaVar5.p0();
                        eVar2.presentFragment(xwaVar5);
                        break;
                    case 24:
                        xwa xwaVar6 = new xwa();
                        xwaVar6.w = (byte) 10;
                        xwaVar6.p0();
                        eVar2.presentFragment(xwaVar6);
                        break;
                    case 25:
                        xwa xwaVar7 = new xwa();
                        xwaVar7.w = (byte) 11;
                        xwaVar7.p0();
                        eVar2.presentFragment(xwaVar7);
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                }
            }
        });
        r09Var99.h = "tg://settings/appearance/app-icon";
        final byte b56 = 3;
        r09 r09Var100 = new r09(yv7.b5, ki6.L0(2131753738), ki6.L0(2131752134), R.drawable.msg2_discussion, new Runnable() { // from class: l09
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b56;
                e eVar2 = eVar;
                switch (b92) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        emb.t(0, eVar2);
                        break;
                    case 3:
                        emb.t(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        xwa xwaVar = new xwa();
                        xwaVar.w = (byte) 6;
                        xwaVar.p0();
                        eVar2.presentFragment(xwaVar);
                        break;
                    case 19:
                        xwa xwaVar2 = new xwa();
                        xwaVar2.w = (byte) 2;
                        xwaVar2.p0();
                        eVar2.presentFragment(xwaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        xwa xwaVar3 = new xwa();
                        xwaVar3.w = (byte) 1;
                        xwaVar3.p0();
                        eVar2.presentFragment(xwaVar3);
                        break;
                    case 22:
                        xwa xwaVar4 = new xwa();
                        xwaVar4.w = (byte) 4;
                        xwaVar4.p0();
                        eVar2.presentFragment(xwaVar4);
                        break;
                    case 23:
                        xwa xwaVar5 = new xwa();
                        xwaVar5.w = (byte) 3;
                        xwaVar5.p0();
                        eVar2.presentFragment(xwaVar5);
                        break;
                    case 24:
                        xwa xwaVar6 = new xwa();
                        xwaVar6.w = (byte) 10;
                        xwaVar6.p0();
                        eVar2.presentFragment(xwaVar6);
                        break;
                    case 25:
                        xwa xwaVar7 = new xwa();
                        xwaVar7.w = (byte) 11;
                        xwaVar7.p0();
                        eVar2.presentFragment(xwaVar7);
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                }
            }
        });
        final byte b57 = 4;
        r09 r09Var101 = new r09(yv7.y5, ki6.L0(2131747818), "nextMediaTapRow", ki6.L0(2131752134), R.drawable.msg2_discussion, new Runnable() { // from class: l09
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b57;
                e eVar2 = eVar;
                switch (b92) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        emb.t(0, eVar2);
                        break;
                    case 3:
                        emb.t(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        xwa xwaVar = new xwa();
                        xwaVar.w = (byte) 6;
                        xwaVar.p0();
                        eVar2.presentFragment(xwaVar);
                        break;
                    case 19:
                        xwa xwaVar2 = new xwa();
                        xwaVar2.w = (byte) 2;
                        xwaVar2.p0();
                        eVar2.presentFragment(xwaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        xwa xwaVar3 = new xwa();
                        xwaVar3.w = (byte) 1;
                        xwaVar3.p0();
                        eVar2.presentFragment(xwaVar3);
                        break;
                    case 22:
                        xwa xwaVar4 = new xwa();
                        xwaVar4.w = (byte) 4;
                        xwaVar4.p0();
                        eVar2.presentFragment(xwaVar4);
                        break;
                    case 23:
                        xwa xwaVar5 = new xwa();
                        xwaVar5.w = (byte) 3;
                        xwaVar5.p0();
                        eVar2.presentFragment(xwaVar5);
                        break;
                    case 24:
                        xwa xwaVar6 = new xwa();
                        xwaVar6.w = (byte) 10;
                        xwaVar6.p0();
                        eVar2.presentFragment(xwaVar6);
                        break;
                    case 25:
                        xwa xwaVar7 = new xwa();
                        xwaVar7.w = (byte) 11;
                        xwaVar7.p0();
                        eVar2.presentFragment(xwaVar7);
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                }
            }
        });
        r09Var101.h = "tg://settings/appearance/tap-for-next-media";
        final byte b58 = 6;
        r09 r09Var102 = new r09(yv7.x5, ki6.L0(2131745991), "raiseToListenRow", ki6.L0(2131752134), R.drawable.msg2_discussion, new Runnable() { // from class: l09
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b58;
                e eVar2 = eVar;
                switch (b92) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        emb.t(0, eVar2);
                        break;
                    case 3:
                        emb.t(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        xwa xwaVar = new xwa();
                        xwaVar.w = (byte) 6;
                        xwaVar.p0();
                        eVar2.presentFragment(xwaVar);
                        break;
                    case 19:
                        xwa xwaVar2 = new xwa();
                        xwaVar2.w = (byte) 2;
                        xwaVar2.p0();
                        eVar2.presentFragment(xwaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        xwa xwaVar3 = new xwa();
                        xwaVar3.w = (byte) 1;
                        xwaVar3.p0();
                        eVar2.presentFragment(xwaVar3);
                        break;
                    case 22:
                        xwa xwaVar4 = new xwa();
                        xwaVar4.w = (byte) 4;
                        xwaVar4.p0();
                        eVar2.presentFragment(xwaVar4);
                        break;
                    case 23:
                        xwa xwaVar5 = new xwa();
                        xwaVar5.w = (byte) 3;
                        xwaVar5.p0();
                        eVar2.presentFragment(xwaVar5);
                        break;
                    case 24:
                        xwa xwaVar6 = new xwa();
                        xwaVar6.w = (byte) 10;
                        xwaVar6.p0();
                        eVar2.presentFragment(xwaVar6);
                        break;
                    case 25:
                        xwa xwaVar7 = new xwa();
                        xwaVar7.w = (byte) 11;
                        xwaVar7.p0();
                        eVar2.presentFragment(xwaVar7);
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                }
            }
        });
        r09Var102.h = "tg://settings/data/raise-to-listen";
        final byte b59 = 7;
        r09 r09Var103 = new r09(yv7.g5, ki6.L0(2131745989), "raiseToSpeakRow", ki6.L0(2131752134), R.drawable.msg2_discussion, new Runnable() { // from class: l09
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b59;
                e eVar2 = eVar;
                switch (b92) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        emb.t(0, eVar2);
                        break;
                    case 3:
                        emb.t(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        xwa xwaVar = new xwa();
                        xwaVar.w = (byte) 6;
                        xwaVar.p0();
                        eVar2.presentFragment(xwaVar);
                        break;
                    case 19:
                        xwa xwaVar2 = new xwa();
                        xwaVar2.w = (byte) 2;
                        xwaVar2.p0();
                        eVar2.presentFragment(xwaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        xwa xwaVar3 = new xwa();
                        xwaVar3.w = (byte) 1;
                        xwaVar3.p0();
                        eVar2.presentFragment(xwaVar3);
                        break;
                    case 22:
                        xwa xwaVar4 = new xwa();
                        xwaVar4.w = (byte) 4;
                        xwaVar4.p0();
                        eVar2.presentFragment(xwaVar4);
                        break;
                    case 23:
                        xwa xwaVar5 = new xwa();
                        xwaVar5.w = (byte) 3;
                        xwaVar5.p0();
                        eVar2.presentFragment(xwaVar5);
                        break;
                    case 24:
                        xwa xwaVar6 = new xwa();
                        xwaVar6.w = (byte) 10;
                        xwaVar6.p0();
                        eVar2.presentFragment(xwaVar6);
                        break;
                    case 25:
                        xwa xwaVar7 = new xwa();
                        xwaVar7.w = (byte) 11;
                        xwaVar7.p0();
                        eVar2.presentFragment(xwaVar7);
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                }
            }
        });
        r09Var103.h = "tg://settings/data/raise-to-speak";
        final byte b60 = 8;
        r09 r09Var104 = new r09(yv7.w5, ki6.L0(2131746997), "pauseOnMediaRow", ki6.L0(2131752134), R.drawable.msg2_discussion, new Runnable() { // from class: l09
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b60;
                e eVar2 = eVar;
                switch (b92) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        emb.t(0, eVar2);
                        break;
                    case 3:
                        emb.t(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        xwa xwaVar = new xwa();
                        xwaVar.w = (byte) 6;
                        xwaVar.p0();
                        eVar2.presentFragment(xwaVar);
                        break;
                    case 19:
                        xwa xwaVar2 = new xwa();
                        xwaVar2.w = (byte) 2;
                        xwaVar2.p0();
                        eVar2.presentFragment(xwaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        xwa xwaVar3 = new xwa();
                        xwaVar3.w = (byte) 1;
                        xwaVar3.p0();
                        eVar2.presentFragment(xwaVar3);
                        break;
                    case 22:
                        xwa xwaVar4 = new xwa();
                        xwaVar4.w = (byte) 4;
                        xwaVar4.p0();
                        eVar2.presentFragment(xwaVar4);
                        break;
                    case 23:
                        xwa xwaVar5 = new xwa();
                        xwaVar5.w = (byte) 3;
                        xwaVar5.p0();
                        eVar2.presentFragment(xwaVar5);
                        break;
                    case 24:
                        xwa xwaVar6 = new xwa();
                        xwaVar6.w = (byte) 10;
                        xwaVar6.p0();
                        eVar2.presentFragment(xwaVar6);
                        break;
                    case 25:
                        xwa xwaVar7 = new xwa();
                        xwaVar7.w = (byte) 11;
                        xwaVar7.p0();
                        eVar2.presentFragment(xwaVar7);
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                }
            }
        });
        r09Var104.h = "tg://settings/data/pause-music";
        final byte b61 = 10;
        r09 r09Var105 = new r09(yv7.v5, ki6.L0(2131748073), "bluetoothScoRow", ki6.L0(2131752134), R.drawable.msg2_discussion, new Runnable() { // from class: l09
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b61;
                e eVar2 = eVar;
                switch (b92) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        emb.t(0, eVar2);
                        break;
                    case 3:
                        emb.t(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        xwa xwaVar = new xwa();
                        xwaVar.w = (byte) 6;
                        xwaVar.p0();
                        eVar2.presentFragment(xwaVar);
                        break;
                    case 19:
                        xwa xwaVar2 = new xwa();
                        xwaVar2.w = (byte) 2;
                        xwaVar2.p0();
                        eVar2.presentFragment(xwaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        xwa xwaVar3 = new xwa();
                        xwaVar3.w = (byte) 1;
                        xwaVar3.p0();
                        eVar2.presentFragment(xwaVar3);
                        break;
                    case 22:
                        xwa xwaVar4 = new xwa();
                        xwaVar4.w = (byte) 4;
                        xwaVar4.p0();
                        eVar2.presentFragment(xwaVar4);
                        break;
                    case 23:
                        xwa xwaVar5 = new xwa();
                        xwaVar5.w = (byte) 3;
                        xwaVar5.p0();
                        eVar2.presentFragment(xwaVar5);
                        break;
                    case 24:
                        xwa xwaVar6 = new xwa();
                        xwaVar6.w = (byte) 10;
                        xwaVar6.p0();
                        eVar2.presentFragment(xwaVar6);
                        break;
                    case 25:
                        xwa xwaVar7 = new xwa();
                        xwaVar7.w = (byte) 11;
                        xwaVar7.p0();
                        eVar2.presentFragment(xwaVar7);
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                }
            }
        });
        final byte b62 = 11;
        r09 r09Var106 = new r09(yv7.e5, ki6.L0(2131751361), "directShareRow", ki6.L0(2131752134), R.drawable.msg2_discussion, new Runnable() { // from class: l09
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b62;
                e eVar2 = eVar;
                switch (b92) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        emb.t(0, eVar2);
                        break;
                    case 3:
                        emb.t(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        xwa xwaVar = new xwa();
                        xwaVar.w = (byte) 6;
                        xwaVar.p0();
                        eVar2.presentFragment(xwaVar);
                        break;
                    case 19:
                        xwa xwaVar2 = new xwa();
                        xwaVar2.w = (byte) 2;
                        xwaVar2.p0();
                        eVar2.presentFragment(xwaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        xwa xwaVar3 = new xwa();
                        xwaVar3.w = (byte) 1;
                        xwaVar3.p0();
                        eVar2.presentFragment(xwaVar3);
                        break;
                    case 22:
                        xwa xwaVar4 = new xwa();
                        xwaVar4.w = (byte) 4;
                        xwaVar4.p0();
                        eVar2.presentFragment(xwaVar4);
                        break;
                    case 23:
                        xwa xwaVar5 = new xwa();
                        xwaVar5.w = (byte) 3;
                        xwaVar5.p0();
                        eVar2.presentFragment(xwaVar5);
                        break;
                    case 24:
                        xwa xwaVar6 = new xwa();
                        xwaVar6.w = (byte) 10;
                        xwaVar6.p0();
                        eVar2.presentFragment(xwaVar6);
                        break;
                    case 25:
                        xwa xwaVar7 = new xwa();
                        xwaVar7.w = (byte) 11;
                        xwaVar7.p0();
                        eVar2.presentFragment(xwaVar7);
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                }
            }
        });
        final byte b63 = 12;
        r09 r09Var107 = new r09(yv7.h5, ki6.L0(2131745188), "sendByEnterRow", ki6.L0(2131752134), R.drawable.msg2_discussion, new Runnable() { // from class: l09
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b63;
                e eVar2 = eVar;
                switch (b92) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        emb.t(0, eVar2);
                        break;
                    case 3:
                        emb.t(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        xwa xwaVar = new xwa();
                        xwaVar.w = (byte) 6;
                        xwaVar.p0();
                        eVar2.presentFragment(xwaVar);
                        break;
                    case 19:
                        xwa xwaVar2 = new xwa();
                        xwaVar2.w = (byte) 2;
                        xwaVar2.p0();
                        eVar2.presentFragment(xwaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        xwa xwaVar3 = new xwa();
                        xwaVar3.w = (byte) 1;
                        xwaVar3.p0();
                        eVar2.presentFragment(xwaVar3);
                        break;
                    case 22:
                        xwa xwaVar4 = new xwa();
                        xwaVar4.w = (byte) 4;
                        xwaVar4.p0();
                        eVar2.presentFragment(xwaVar4);
                        break;
                    case 23:
                        xwa xwaVar5 = new xwa();
                        xwaVar5.w = (byte) 3;
                        xwaVar5.p0();
                        eVar2.presentFragment(xwaVar5);
                        break;
                    case 24:
                        xwa xwaVar6 = new xwa();
                        xwaVar6.w = (byte) 10;
                        xwaVar6.p0();
                        eVar2.presentFragment(xwaVar6);
                        break;
                    case 25:
                        xwa xwaVar7 = new xwa();
                        xwaVar7.w = (byte) 11;
                        xwaVar7.p0();
                        eVar2.presentFragment(xwaVar7);
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                }
            }
        });
        final byte b64 = 13;
        r09 r09Var108 = new r09(yv7.o5, ki6.L0(2131751290), "distanceRow", ki6.L0(2131752134), R.drawable.msg2_discussion, new Runnable() { // from class: l09
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b64;
                e eVar2 = eVar;
                switch (b92) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        emb.t(0, eVar2);
                        break;
                    case 3:
                        emb.t(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        xwa xwaVar = new xwa();
                        xwaVar.w = (byte) 6;
                        xwaVar.p0();
                        eVar2.presentFragment(xwaVar);
                        break;
                    case 19:
                        xwa xwaVar2 = new xwa();
                        xwaVar2.w = (byte) 2;
                        xwaVar2.p0();
                        eVar2.presentFragment(xwaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        xwa xwaVar3 = new xwa();
                        xwaVar3.w = (byte) 1;
                        xwaVar3.p0();
                        eVar2.presentFragment(xwaVar3);
                        break;
                    case 22:
                        xwa xwaVar4 = new xwa();
                        xwaVar4.w = (byte) 4;
                        xwaVar4.p0();
                        eVar2.presentFragment(xwaVar4);
                        break;
                    case 23:
                        xwa xwaVar5 = new xwa();
                        xwaVar5.w = (byte) 3;
                        xwaVar5.p0();
                        eVar2.presentFragment(xwaVar5);
                        break;
                    case 24:
                        xwa xwaVar6 = new xwa();
                        xwaVar6.w = (byte) 10;
                        xwaVar6.p0();
                        eVar2.presentFragment(xwaVar6);
                        break;
                    case 25:
                        xwa xwaVar7 = new xwa();
                        xwaVar7.w = (byte) 11;
                        xwaVar7.p0();
                        eVar2.presentFragment(xwaVar7);
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                }
            }
        });
        final byte b65 = 14;
        r09 r09Var109 = new r09(1000, ki6.L0(2131744757), ki6.L0(2131752134), R.drawable.msg2_speech, new Runnable() { // from class: l09
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b65;
                e eVar2 = eVar;
                switch (b92) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        emb.t(0, eVar2);
                        break;
                    case 3:
                        emb.t(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        xwa xwaVar = new xwa();
                        xwaVar.w = (byte) 6;
                        xwaVar.p0();
                        eVar2.presentFragment(xwaVar);
                        break;
                    case 19:
                        xwa xwaVar2 = new xwa();
                        xwaVar2.w = (byte) 2;
                        xwaVar2.p0();
                        eVar2.presentFragment(xwaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        xwa xwaVar3 = new xwa();
                        xwaVar3.w = (byte) 1;
                        xwaVar3.p0();
                        eVar2.presentFragment(xwaVar3);
                        break;
                    case 22:
                        xwa xwaVar4 = new xwa();
                        xwaVar4.w = (byte) 4;
                        xwaVar4.p0();
                        eVar2.presentFragment(xwaVar4);
                        break;
                    case 23:
                        xwa xwaVar5 = new xwa();
                        xwaVar5.w = (byte) 3;
                        xwaVar5.p0();
                        eVar2.presentFragment(xwaVar5);
                        break;
                    case 24:
                        xwa xwaVar6 = new xwa();
                        xwaVar6.w = (byte) 10;
                        xwaVar6.p0();
                        eVar2.presentFragment(xwaVar6);
                        break;
                    case 25:
                        xwa xwaVar7 = new xwa();
                        xwaVar7.w = (byte) 11;
                        xwaVar7.p0();
                        eVar2.presentFragment(xwaVar7);
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                }
            }
        });
        final byte b66 = 15;
        r09 r09Var110 = new r09(1001, ki6.L0(2131744754), null, ki6.L0(2131752134), ki6.L0(2131744757), R.drawable.msg2_speech, new Runnable() { // from class: l09
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b66;
                e eVar2 = eVar;
                switch (b92) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        emb.t(0, eVar2);
                        break;
                    case 3:
                        emb.t(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        xwa xwaVar = new xwa();
                        xwaVar.w = (byte) 6;
                        xwaVar.p0();
                        eVar2.presentFragment(xwaVar);
                        break;
                    case 19:
                        xwa xwaVar2 = new xwa();
                        xwaVar2.w = (byte) 2;
                        xwaVar2.p0();
                        eVar2.presentFragment(xwaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        xwa xwaVar3 = new xwa();
                        xwaVar3.w = (byte) 1;
                        xwaVar3.p0();
                        eVar2.presentFragment(xwaVar3);
                        break;
                    case 22:
                        xwa xwaVar4 = new xwa();
                        xwaVar4.w = (byte) 4;
                        xwaVar4.p0();
                        eVar2.presentFragment(xwaVar4);
                        break;
                    case 23:
                        xwa xwaVar5 = new xwa();
                        xwaVar5.w = (byte) 3;
                        xwaVar5.p0();
                        eVar2.presentFragment(xwaVar5);
                        break;
                    case 24:
                        xwa xwaVar6 = new xwa();
                        xwaVar6.w = (byte) 10;
                        xwaVar6.p0();
                        eVar2.presentFragment(xwaVar6);
                        break;
                    case 25:
                        xwa xwaVar7 = new xwa();
                        xwaVar7.w = (byte) 11;
                        xwaVar7.p0();
                        eVar2.presentFragment(xwaVar7);
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                }
            }
        });
        final byte b67 = 16;
        r09 r09Var111 = new r09(1002, ki6.L0(2131744788), null, ki6.L0(2131752134), ki6.L0(2131744757), R.drawable.msg2_speech, new Runnable() { // from class: l09
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b67;
                e eVar2 = eVar;
                switch (b92) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        emb.t(0, eVar2);
                        break;
                    case 3:
                        emb.t(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        xwa xwaVar = new xwa();
                        xwaVar.w = (byte) 6;
                        xwaVar.p0();
                        eVar2.presentFragment(xwaVar);
                        break;
                    case 19:
                        xwa xwaVar2 = new xwa();
                        xwaVar2.w = (byte) 2;
                        xwaVar2.p0();
                        eVar2.presentFragment(xwaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        xwa xwaVar3 = new xwa();
                        xwaVar3.w = (byte) 1;
                        xwaVar3.p0();
                        eVar2.presentFragment(xwaVar3);
                        break;
                    case 22:
                        xwa xwaVar4 = new xwa();
                        xwaVar4.w = (byte) 4;
                        xwaVar4.p0();
                        eVar2.presentFragment(xwaVar4);
                        break;
                    case 23:
                        xwa xwaVar5 = new xwa();
                        xwaVar5.w = (byte) 3;
                        xwaVar5.p0();
                        eVar2.presentFragment(xwaVar5);
                        break;
                    case 24:
                        xwa xwaVar6 = new xwa();
                        xwaVar6.w = (byte) 10;
                        xwaVar6.p0();
                        eVar2.presentFragment(xwaVar6);
                        break;
                    case 25:
                        xwa xwaVar7 = new xwa();
                        xwaVar7.w = (byte) 11;
                        xwaVar7.p0();
                        eVar2.presentFragment(xwaVar7);
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                }
            }
        });
        final byte b68 = 18;
        r09 r09Var112 = new r09(1003, ki6.L0(2131744762), null, ki6.L0(2131752134), ki6.L0(2131744757), R.drawable.msg2_speech, new Runnable() { // from class: l09
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b68;
                e eVar2 = eVar;
                switch (b92) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        emb.t(0, eVar2);
                        break;
                    case 3:
                        emb.t(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        xwa xwaVar = new xwa();
                        xwaVar.w = (byte) 6;
                        xwaVar.p0();
                        eVar2.presentFragment(xwaVar);
                        break;
                    case 19:
                        xwa xwaVar2 = new xwa();
                        xwaVar2.w = (byte) 2;
                        xwaVar2.p0();
                        eVar2.presentFragment(xwaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        xwa xwaVar3 = new xwa();
                        xwaVar3.w = (byte) 1;
                        xwaVar3.p0();
                        eVar2.presentFragment(xwaVar3);
                        break;
                    case 22:
                        xwa xwaVar4 = new xwa();
                        xwaVar4.w = (byte) 4;
                        xwaVar4.p0();
                        eVar2.presentFragment(xwaVar4);
                        break;
                    case 23:
                        xwa xwaVar5 = new xwa();
                        xwaVar5.w = (byte) 3;
                        xwaVar5.p0();
                        eVar2.presentFragment(xwaVar5);
                        break;
                    case 24:
                        xwa xwaVar6 = new xwa();
                        xwaVar6.w = (byte) 10;
                        xwaVar6.p0();
                        eVar2.presentFragment(xwaVar6);
                        break;
                    case 25:
                        xwa xwaVar7 = new xwa();
                        xwaVar7.w = (byte) 11;
                        xwaVar7.p0();
                        eVar2.presentFragment(xwaVar7);
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                }
            }
        });
        final byte b69 = 19;
        r09 r09Var113 = new r09(1004, ki6.L0(2131744770), null, ki6.L0(2131752134), ki6.L0(2131744757), R.drawable.msg2_speech, new Runnable() { // from class: l09
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b69;
                e eVar2 = eVar;
                switch (b92) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        emb.t(0, eVar2);
                        break;
                    case 3:
                        emb.t(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        xwa xwaVar = new xwa();
                        xwaVar.w = (byte) 6;
                        xwaVar.p0();
                        eVar2.presentFragment(xwaVar);
                        break;
                    case 19:
                        xwa xwaVar2 = new xwa();
                        xwaVar2.w = (byte) 2;
                        xwaVar2.p0();
                        eVar2.presentFragment(xwaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        xwa xwaVar3 = new xwa();
                        xwaVar3.w = (byte) 1;
                        xwaVar3.p0();
                        eVar2.presentFragment(xwaVar3);
                        break;
                    case 22:
                        xwa xwaVar4 = new xwa();
                        xwaVar4.w = (byte) 4;
                        xwaVar4.p0();
                        eVar2.presentFragment(xwaVar4);
                        break;
                    case 23:
                        xwa xwaVar5 = new xwa();
                        xwaVar5.w = (byte) 3;
                        xwaVar5.p0();
                        eVar2.presentFragment(xwaVar5);
                        break;
                    case 24:
                        xwa xwaVar6 = new xwa();
                        xwaVar6.w = (byte) 10;
                        xwaVar6.p0();
                        eVar2.presentFragment(xwaVar6);
                        break;
                    case 25:
                        xwa xwaVar7 = new xwa();
                        xwaVar7.w = (byte) 11;
                        xwaVar7.p0();
                        eVar2.presentFragment(xwaVar7);
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                }
            }
        });
        final byte b70 = 21;
        r09 r09Var114 = new r09(1005, ki6.L0(2131744789), null, ki6.L0(2131752134), ki6.L0(2131744757), R.drawable.msg2_speech, new Runnable() { // from class: l09
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b70;
                e eVar2 = eVar;
                switch (b92) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        emb.t(0, eVar2);
                        break;
                    case 3:
                        emb.t(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        xwa xwaVar = new xwa();
                        xwaVar.w = (byte) 6;
                        xwaVar.p0();
                        eVar2.presentFragment(xwaVar);
                        break;
                    case 19:
                        xwa xwaVar2 = new xwa();
                        xwaVar2.w = (byte) 2;
                        xwaVar2.p0();
                        eVar2.presentFragment(xwaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        xwa xwaVar3 = new xwa();
                        xwaVar3.w = (byte) 1;
                        xwaVar3.p0();
                        eVar2.presentFragment(xwaVar3);
                        break;
                    case 22:
                        xwa xwaVar4 = new xwa();
                        xwaVar4.w = (byte) 4;
                        xwaVar4.p0();
                        eVar2.presentFragment(xwaVar4);
                        break;
                    case 23:
                        xwa xwaVar5 = new xwa();
                        xwaVar5.w = (byte) 3;
                        xwaVar5.p0();
                        eVar2.presentFragment(xwaVar5);
                        break;
                    case 24:
                        xwa xwaVar6 = new xwa();
                        xwaVar6.w = (byte) 10;
                        xwaVar6.p0();
                        eVar2.presentFragment(xwaVar6);
                        break;
                    case 25:
                        xwa xwaVar7 = new xwa();
                        xwaVar7.w = (byte) 11;
                        xwaVar7.p0();
                        eVar2.presentFragment(xwaVar7);
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                }
            }
        });
        final byte b71 = 22;
        r09 r09Var115 = new r09(1006, ki6.L0(2131744787), null, ki6.L0(2131752134), ki6.L0(2131744757), R.drawable.msg2_speech, new Runnable() { // from class: l09
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b71;
                e eVar2 = eVar;
                switch (b92) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        emb.t(0, eVar2);
                        break;
                    case 3:
                        emb.t(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        xwa xwaVar = new xwa();
                        xwaVar.w = (byte) 6;
                        xwaVar.p0();
                        eVar2.presentFragment(xwaVar);
                        break;
                    case 19:
                        xwa xwaVar2 = new xwa();
                        xwaVar2.w = (byte) 2;
                        xwaVar2.p0();
                        eVar2.presentFragment(xwaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        xwa xwaVar3 = new xwa();
                        xwaVar3.w = (byte) 1;
                        xwaVar3.p0();
                        eVar2.presentFragment(xwaVar3);
                        break;
                    case 22:
                        xwa xwaVar4 = new xwa();
                        xwaVar4.w = (byte) 4;
                        xwaVar4.p0();
                        eVar2.presentFragment(xwaVar4);
                        break;
                    case 23:
                        xwa xwaVar5 = new xwa();
                        xwaVar5.w = (byte) 3;
                        xwaVar5.p0();
                        eVar2.presentFragment(xwaVar5);
                        break;
                    case 24:
                        xwa xwaVar6 = new xwa();
                        xwaVar6.w = (byte) 10;
                        xwaVar6.p0();
                        eVar2.presentFragment(xwaVar6);
                        break;
                    case 25:
                        xwa xwaVar7 = new xwa();
                        xwaVar7.w = (byte) 11;
                        xwaVar7.p0();
                        eVar2.presentFragment(xwaVar7);
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                }
            }
        });
        final byte b72 = 23;
        r09 r09Var116 = new r09(1007, ki6.L0(2131744731), null, ki6.L0(2131752134), ki6.L0(2131744757), R.drawable.msg2_speech, new Runnable() { // from class: l09
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b72;
                e eVar2 = eVar;
                switch (b92) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        emb.t(0, eVar2);
                        break;
                    case 3:
                        emb.t(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        xwa xwaVar = new xwa();
                        xwaVar.w = (byte) 6;
                        xwaVar.p0();
                        eVar2.presentFragment(xwaVar);
                        break;
                    case 19:
                        xwa xwaVar2 = new xwa();
                        xwaVar2.w = (byte) 2;
                        xwaVar2.p0();
                        eVar2.presentFragment(xwaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        xwa xwaVar3 = new xwa();
                        xwaVar3.w = (byte) 1;
                        xwaVar3.p0();
                        eVar2.presentFragment(xwaVar3);
                        break;
                    case 22:
                        xwa xwaVar4 = new xwa();
                        xwaVar4.w = (byte) 4;
                        xwaVar4.p0();
                        eVar2.presentFragment(xwaVar4);
                        break;
                    case 23:
                        xwa xwaVar5 = new xwa();
                        xwaVar5.w = (byte) 3;
                        xwaVar5.p0();
                        eVar2.presentFragment(xwaVar5);
                        break;
                    case 24:
                        xwa xwaVar6 = new xwa();
                        xwaVar6.w = (byte) 10;
                        xwaVar6.p0();
                        eVar2.presentFragment(xwaVar6);
                        break;
                    case 25:
                        xwa xwaVar7 = new xwa();
                        xwaVar7.w = (byte) 11;
                        xwaVar7.p0();
                        eVar2.presentFragment(xwaVar7);
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                }
            }
        });
        final byte b73 = 24;
        r09 r09Var117 = new r09(1008, ki6.L0(2131744729), null, ki6.L0(2131752134), ki6.L0(2131744757), R.drawable.msg2_speech, new Runnable() { // from class: l09
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b73;
                e eVar2 = eVar;
                switch (b92) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        emb.t(0, eVar2);
                        break;
                    case 3:
                        emb.t(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        xwa xwaVar = new xwa();
                        xwaVar.w = (byte) 6;
                        xwaVar.p0();
                        eVar2.presentFragment(xwaVar);
                        break;
                    case 19:
                        xwa xwaVar2 = new xwa();
                        xwaVar2.w = (byte) 2;
                        xwaVar2.p0();
                        eVar2.presentFragment(xwaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        xwa xwaVar3 = new xwa();
                        xwaVar3.w = (byte) 1;
                        xwaVar3.p0();
                        eVar2.presentFragment(xwaVar3);
                        break;
                    case 22:
                        xwa xwaVar4 = new xwa();
                        xwaVar4.w = (byte) 4;
                        xwaVar4.p0();
                        eVar2.presentFragment(xwaVar4);
                        break;
                    case 23:
                        xwa xwaVar5 = new xwa();
                        xwaVar5.w = (byte) 3;
                        xwaVar5.p0();
                        eVar2.presentFragment(xwaVar5);
                        break;
                    case 24:
                        xwa xwaVar6 = new xwa();
                        xwaVar6.w = (byte) 10;
                        xwaVar6.p0();
                        eVar2.presentFragment(xwaVar6);
                        break;
                    case 25:
                        xwa xwaVar7 = new xwa();
                        xwaVar7.w = (byte) 11;
                        xwaVar7.p0();
                        eVar2.presentFragment(xwaVar7);
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                }
            }
        });
        final byte b74 = 25;
        r09 r09Var118 = new r09(1009, ki6.L0(2131744733), null, ki6.L0(2131752134), ki6.L0(2131744757), R.drawable.msg2_speech, new Runnable() { // from class: l09
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b74;
                e eVar2 = eVar;
                switch (b92) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        emb.t(0, eVar2);
                        break;
                    case 3:
                        emb.t(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        xwa xwaVar = new xwa();
                        xwaVar.w = (byte) 6;
                        xwaVar.p0();
                        eVar2.presentFragment(xwaVar);
                        break;
                    case 19:
                        xwa xwaVar2 = new xwa();
                        xwaVar2.w = (byte) 2;
                        xwaVar2.p0();
                        eVar2.presentFragment(xwaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        xwa xwaVar3 = new xwa();
                        xwaVar3.w = (byte) 1;
                        xwaVar3.p0();
                        eVar2.presentFragment(xwaVar3);
                        break;
                    case 22:
                        xwa xwaVar4 = new xwa();
                        xwaVar4.w = (byte) 4;
                        xwaVar4.p0();
                        eVar2.presentFragment(xwaVar4);
                        break;
                    case 23:
                        xwa xwaVar5 = new xwa();
                        xwaVar5.w = (byte) 3;
                        xwaVar5.p0();
                        eVar2.presentFragment(xwaVar5);
                        break;
                    case 24:
                        xwa xwaVar6 = new xwa();
                        xwaVar6.w = (byte) 10;
                        xwaVar6.p0();
                        eVar2.presentFragment(xwaVar6);
                        break;
                    case 25:
                        xwa xwaVar7 = new xwa();
                        xwaVar7.w = (byte) 11;
                        xwaVar7.p0();
                        eVar2.presentFragment(xwaVar7);
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                }
            }
        });
        final byte b75 = 26;
        r09 r09Var119 = new r09(600, ki6.L0(2131744310), R.drawable.msg2_sticker, new Runnable() { // from class: l09
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b75;
                e eVar2 = eVar;
                switch (b92) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        emb.t(0, eVar2);
                        break;
                    case 3:
                        emb.t(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        xwa xwaVar = new xwa();
                        xwaVar.w = (byte) 6;
                        xwaVar.p0();
                        eVar2.presentFragment(xwaVar);
                        break;
                    case 19:
                        xwa xwaVar2 = new xwa();
                        xwaVar2.w = (byte) 2;
                        xwaVar2.p0();
                        eVar2.presentFragment(xwaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        xwa xwaVar3 = new xwa();
                        xwaVar3.w = (byte) 1;
                        xwaVar3.p0();
                        eVar2.presentFragment(xwaVar3);
                        break;
                    case 22:
                        xwa xwaVar4 = new xwa();
                        xwaVar4.w = (byte) 4;
                        xwaVar4.p0();
                        eVar2.presentFragment(xwaVar4);
                        break;
                    case 23:
                        xwa xwaVar5 = new xwa();
                        xwaVar5.w = (byte) 3;
                        xwaVar5.p0();
                        eVar2.presentFragment(xwaVar5);
                        break;
                    case 24:
                        xwa xwaVar6 = new xwa();
                        xwaVar6.w = (byte) 10;
                        xwaVar6.p0();
                        eVar2.presentFragment(xwaVar6);
                        break;
                    case 25:
                        xwa xwaVar7 = new xwa();
                        xwaVar7.w = (byte) 11;
                        xwaVar7.p0();
                        eVar2.presentFragment(xwaVar7);
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                }
            }
        });
        r09Var119.h = "tg://settings/appearance/stickers-and-emoji";
        final byte b76 = 27;
        r09 r09Var120 = new r09(601, ki6.L0(2131743851), "suggestRow", ki6.L0(2131744310), R.drawable.msg2_sticker, new Runnable() { // from class: l09
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b76;
                e eVar2 = eVar;
                switch (b92) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        emb.t(0, eVar2);
                        break;
                    case 3:
                        emb.t(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        xwa xwaVar = new xwa();
                        xwaVar.w = (byte) 6;
                        xwaVar.p0();
                        eVar2.presentFragment(xwaVar);
                        break;
                    case 19:
                        xwa xwaVar2 = new xwa();
                        xwaVar2.w = (byte) 2;
                        xwaVar2.p0();
                        eVar2.presentFragment(xwaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        xwa xwaVar3 = new xwa();
                        xwaVar3.w = (byte) 1;
                        xwaVar3.p0();
                        eVar2.presentFragment(xwaVar3);
                        break;
                    case 22:
                        xwa xwaVar4 = new xwa();
                        xwaVar4.w = (byte) 4;
                        xwaVar4.p0();
                        eVar2.presentFragment(xwaVar4);
                        break;
                    case 23:
                        xwa xwaVar5 = new xwa();
                        xwaVar5.w = (byte) 3;
                        xwaVar5.p0();
                        eVar2.presentFragment(xwaVar5);
                        break;
                    case 24:
                        xwa xwaVar6 = new xwa();
                        xwaVar6.w = (byte) 10;
                        xwaVar6.p0();
                        eVar2.presentFragment(xwaVar6);
                        break;
                    case 25:
                        xwa xwaVar7 = new xwa();
                        xwaVar7.w = (byte) 11;
                        xwaVar7.p0();
                        eVar2.presentFragment(xwaVar7);
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                }
            }
        });
        final byte b77 = 28;
        r09 r09Var121 = new r09(602, ki6.L0(2131750756), "featuredStickersHeaderRow", ki6.L0(2131744310), R.drawable.msg2_sticker, new Runnable() { // from class: l09
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b77;
                e eVar2 = eVar;
                switch (b92) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        emb.t(0, eVar2);
                        break;
                    case 3:
                        emb.t(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        xwa xwaVar = new xwa();
                        xwaVar.w = (byte) 6;
                        xwaVar.p0();
                        eVar2.presentFragment(xwaVar);
                        break;
                    case 19:
                        xwa xwaVar2 = new xwa();
                        xwaVar2.w = (byte) 2;
                        xwaVar2.p0();
                        eVar2.presentFragment(xwaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        xwa xwaVar3 = new xwa();
                        xwaVar3.w = (byte) 1;
                        xwaVar3.p0();
                        eVar2.presentFragment(xwaVar3);
                        break;
                    case 22:
                        xwa xwaVar4 = new xwa();
                        xwaVar4.w = (byte) 4;
                        xwaVar4.p0();
                        eVar2.presentFragment(xwaVar4);
                        break;
                    case 23:
                        xwa xwaVar5 = new xwa();
                        xwaVar5.w = (byte) 3;
                        xwaVar5.p0();
                        eVar2.presentFragment(xwaVar5);
                        break;
                    case 24:
                        xwa xwaVar6 = new xwa();
                        xwaVar6.w = (byte) 10;
                        xwaVar6.p0();
                        eVar2.presentFragment(xwaVar6);
                        break;
                    case 25:
                        xwa xwaVar7 = new xwa();
                        xwaVar7.w = (byte) 11;
                        xwaVar7.p0();
                        eVar2.presentFragment(xwaVar7);
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                }
            }
        });
        final byte b78 = 6;
        r09 r09Var122 = new r09(603, ki6.L0(2131748318), null, ki6.L0(2131744310), R.drawable.msg2_sticker, new Runnable() { // from class: m09
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b78;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        lt8 lt8Var = new lt8(eVar2, 0, false);
                        lt8Var.B0();
                        eVar2.showDialog(lt8Var);
                        break;
                    case 1:
                        lt8 lt8Var2 = new lt8(eVar2, 11, false);
                        lt8Var2.B0();
                        eVar2.showDialog(lt8Var2);
                        break;
                    case 2:
                        lt8 lt8Var3 = new lt8(eVar2, 1, false);
                        lt8Var3.B0();
                        eVar2.showDialog(lt8Var3);
                        break;
                    case 3:
                        lt8 lt8Var4 = new lt8(eVar2, 2, false);
                        lt8Var4.B0();
                        eVar2.showDialog(lt8Var4);
                        break;
                    case 4:
                        lt8 lt8Var5 = new lt8(eVar2, 8, false);
                        lt8Var5.B0();
                        eVar2.showDialog(lt8Var5);
                        break;
                    case 5:
                        lt8 lt8Var6 = new lt8(eVar2, 3, false);
                        lt8Var6.B0();
                        eVar2.showDialog(lt8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        lt8 lt8Var7 = new lt8(eVar2, 4, false);
                        lt8Var7.B0();
                        eVar2.showDialog(lt8Var7);
                        break;
                    case 8:
                        lt8 lt8Var8 = new lt8(eVar2, 5, false);
                        lt8Var8.B0();
                        eVar2.showDialog(lt8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        lt8 lt8Var9 = new lt8(eVar2, 9, false);
                        lt8Var9.B0();
                        eVar2.showDialog(lt8Var9);
                        break;
                    case 11:
                        lt8 lt8Var10 = new lt8(eVar2, 6, false);
                        lt8Var10.B0();
                        eVar2.showDialog(lt8Var10);
                        break;
                    case 12:
                        lt8 lt8Var11 = new lt8(eVar2, 7, false);
                        lt8Var11.B0();
                        eVar2.showDialog(lt8Var11);
                        break;
                    case 13:
                        lt8 lt8Var12 = new lt8(eVar2, 10, false);
                        lt8Var12.B0();
                        eVar2.showDialog(lt8Var12);
                        break;
                    case 14:
                        lt8 lt8Var13 = new lt8(eVar2, 12, false);
                        lt8Var13.B0();
                        eVar2.showDialog(lt8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new kf6());
                        break;
                    case 16:
                        kf6 kf6Var = new kf6();
                        eVar2.presentFragment(kf6Var);
                        kf6Var.i0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new st(0));
                        break;
                    case 18:
                        kf6 kf6Var2 = new kf6();
                        eVar2.presentFragment(kf6Var2);
                        kf6Var2.j0(3);
                        kf6Var2.i0(1);
                        break;
                    case 19:
                        kf6 kf6Var3 = new kf6();
                        eVar2.presentFragment(kf6Var3);
                        kf6Var3.j0(3);
                        kf6Var3.i0(2);
                        break;
                    case 20:
                        kf6 kf6Var4 = new kf6();
                        eVar2.presentFragment(kf6Var4);
                        kf6Var4.i0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        kf6 kf6Var5 = new kf6();
                        eVar2.presentFragment(kf6Var5);
                        kf6Var5.j0(28700);
                        kf6Var5.i0(16388);
                        break;
                    case 23:
                        kf6 kf6Var6 = new kf6();
                        eVar2.presentFragment(kf6Var6);
                        kf6Var6.j0(28700);
                        kf6Var6.i0(8200);
                        break;
                    case 24:
                        kf6 kf6Var7 = new kf6();
                        eVar2.presentFragment(kf6Var7);
                        kf6Var7.j0(28700);
                        kf6Var7.i0(4112);
                        break;
                    case 25:
                        kf6 kf6Var8 = new kf6();
                        eVar2.presentFragment(kf6Var8);
                        kf6Var8.i0(360928);
                        break;
                    case 26:
                        kf6 kf6Var9 = new kf6();
                        eVar2.presentFragment(kf6Var9);
                        kf6Var9.j0(360928);
                        kf6Var9.i0(32);
                        break;
                    case 27:
                        kf6 kf6Var10 = new kf6();
                        eVar2.presentFragment(kf6Var10);
                        kf6Var10.j0(360928);
                        kf6Var10.i0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new st(1));
                        break;
                    default:
                        kf6 kf6Var11 = new kf6();
                        eVar2.presentFragment(kf6Var11);
                        kf6Var11.j0(360928);
                        kf6Var11.i0(128);
                        break;
                }
            }
        });
        final byte b79 = 17;
        r09 r09Var123 = new r09(604, ki6.L0(2131754081), null, ki6.L0(2131744310), R.drawable.msg2_sticker, new Runnable() { // from class: m09
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b79;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        lt8 lt8Var = new lt8(eVar2, 0, false);
                        lt8Var.B0();
                        eVar2.showDialog(lt8Var);
                        break;
                    case 1:
                        lt8 lt8Var2 = new lt8(eVar2, 11, false);
                        lt8Var2.B0();
                        eVar2.showDialog(lt8Var2);
                        break;
                    case 2:
                        lt8 lt8Var3 = new lt8(eVar2, 1, false);
                        lt8Var3.B0();
                        eVar2.showDialog(lt8Var3);
                        break;
                    case 3:
                        lt8 lt8Var4 = new lt8(eVar2, 2, false);
                        lt8Var4.B0();
                        eVar2.showDialog(lt8Var4);
                        break;
                    case 4:
                        lt8 lt8Var5 = new lt8(eVar2, 8, false);
                        lt8Var5.B0();
                        eVar2.showDialog(lt8Var5);
                        break;
                    case 5:
                        lt8 lt8Var6 = new lt8(eVar2, 3, false);
                        lt8Var6.B0();
                        eVar2.showDialog(lt8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        lt8 lt8Var7 = new lt8(eVar2, 4, false);
                        lt8Var7.B0();
                        eVar2.showDialog(lt8Var7);
                        break;
                    case 8:
                        lt8 lt8Var8 = new lt8(eVar2, 5, false);
                        lt8Var8.B0();
                        eVar2.showDialog(lt8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        lt8 lt8Var9 = new lt8(eVar2, 9, false);
                        lt8Var9.B0();
                        eVar2.showDialog(lt8Var9);
                        break;
                    case 11:
                        lt8 lt8Var10 = new lt8(eVar2, 6, false);
                        lt8Var10.B0();
                        eVar2.showDialog(lt8Var10);
                        break;
                    case 12:
                        lt8 lt8Var11 = new lt8(eVar2, 7, false);
                        lt8Var11.B0();
                        eVar2.showDialog(lt8Var11);
                        break;
                    case 13:
                        lt8 lt8Var12 = new lt8(eVar2, 10, false);
                        lt8Var12.B0();
                        eVar2.showDialog(lt8Var12);
                        break;
                    case 14:
                        lt8 lt8Var13 = new lt8(eVar2, 12, false);
                        lt8Var13.B0();
                        eVar2.showDialog(lt8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new kf6());
                        break;
                    case 16:
                        kf6 kf6Var = new kf6();
                        eVar2.presentFragment(kf6Var);
                        kf6Var.i0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new st(0));
                        break;
                    case 18:
                        kf6 kf6Var2 = new kf6();
                        eVar2.presentFragment(kf6Var2);
                        kf6Var2.j0(3);
                        kf6Var2.i0(1);
                        break;
                    case 19:
                        kf6 kf6Var3 = new kf6();
                        eVar2.presentFragment(kf6Var3);
                        kf6Var3.j0(3);
                        kf6Var3.i0(2);
                        break;
                    case 20:
                        kf6 kf6Var4 = new kf6();
                        eVar2.presentFragment(kf6Var4);
                        kf6Var4.i0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        kf6 kf6Var5 = new kf6();
                        eVar2.presentFragment(kf6Var5);
                        kf6Var5.j0(28700);
                        kf6Var5.i0(16388);
                        break;
                    case 23:
                        kf6 kf6Var6 = new kf6();
                        eVar2.presentFragment(kf6Var6);
                        kf6Var6.j0(28700);
                        kf6Var6.i0(8200);
                        break;
                    case 24:
                        kf6 kf6Var7 = new kf6();
                        eVar2.presentFragment(kf6Var7);
                        kf6Var7.j0(28700);
                        kf6Var7.i0(4112);
                        break;
                    case 25:
                        kf6 kf6Var8 = new kf6();
                        eVar2.presentFragment(kf6Var8);
                        kf6Var8.i0(360928);
                        break;
                    case 26:
                        kf6 kf6Var9 = new kf6();
                        eVar2.presentFragment(kf6Var9);
                        kf6Var9.j0(360928);
                        kf6Var9.i0(32);
                        break;
                    case 27:
                        kf6 kf6Var10 = new kf6();
                        eVar2.presentFragment(kf6Var10);
                        kf6Var10.j0(360928);
                        kf6Var10.i0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new st(1));
                        break;
                    default:
                        kf6 kf6Var11 = new kf6();
                        eVar2.presentFragment(kf6Var11);
                        kf6Var11.j0(360928);
                        kf6Var11.i0(128);
                        break;
                }
            }
        });
        r09Var123.h = "tg://settings/appearance/stickers-and-emoji/archived";
        final byte b80 = 28;
        r09 r09Var124 = new r09(605, ki6.L0(2131754086), null, ki6.L0(2131744310), R.drawable.msg2_sticker, new Runnable() { // from class: m09
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b80;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        lt8 lt8Var = new lt8(eVar2, 0, false);
                        lt8Var.B0();
                        eVar2.showDialog(lt8Var);
                        break;
                    case 1:
                        lt8 lt8Var2 = new lt8(eVar2, 11, false);
                        lt8Var2.B0();
                        eVar2.showDialog(lt8Var2);
                        break;
                    case 2:
                        lt8 lt8Var3 = new lt8(eVar2, 1, false);
                        lt8Var3.B0();
                        eVar2.showDialog(lt8Var3);
                        break;
                    case 3:
                        lt8 lt8Var4 = new lt8(eVar2, 2, false);
                        lt8Var4.B0();
                        eVar2.showDialog(lt8Var4);
                        break;
                    case 4:
                        lt8 lt8Var5 = new lt8(eVar2, 8, false);
                        lt8Var5.B0();
                        eVar2.showDialog(lt8Var5);
                        break;
                    case 5:
                        lt8 lt8Var6 = new lt8(eVar2, 3, false);
                        lt8Var6.B0();
                        eVar2.showDialog(lt8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        lt8 lt8Var7 = new lt8(eVar2, 4, false);
                        lt8Var7.B0();
                        eVar2.showDialog(lt8Var7);
                        break;
                    case 8:
                        lt8 lt8Var8 = new lt8(eVar2, 5, false);
                        lt8Var8.B0();
                        eVar2.showDialog(lt8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        lt8 lt8Var9 = new lt8(eVar2, 9, false);
                        lt8Var9.B0();
                        eVar2.showDialog(lt8Var9);
                        break;
                    case 11:
                        lt8 lt8Var10 = new lt8(eVar2, 6, false);
                        lt8Var10.B0();
                        eVar2.showDialog(lt8Var10);
                        break;
                    case 12:
                        lt8 lt8Var11 = new lt8(eVar2, 7, false);
                        lt8Var11.B0();
                        eVar2.showDialog(lt8Var11);
                        break;
                    case 13:
                        lt8 lt8Var12 = new lt8(eVar2, 10, false);
                        lt8Var12.B0();
                        eVar2.showDialog(lt8Var12);
                        break;
                    case 14:
                        lt8 lt8Var13 = new lt8(eVar2, 12, false);
                        lt8Var13.B0();
                        eVar2.showDialog(lt8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new kf6());
                        break;
                    case 16:
                        kf6 kf6Var = new kf6();
                        eVar2.presentFragment(kf6Var);
                        kf6Var.i0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new st(0));
                        break;
                    case 18:
                        kf6 kf6Var2 = new kf6();
                        eVar2.presentFragment(kf6Var2);
                        kf6Var2.j0(3);
                        kf6Var2.i0(1);
                        break;
                    case 19:
                        kf6 kf6Var3 = new kf6();
                        eVar2.presentFragment(kf6Var3);
                        kf6Var3.j0(3);
                        kf6Var3.i0(2);
                        break;
                    case 20:
                        kf6 kf6Var4 = new kf6();
                        eVar2.presentFragment(kf6Var4);
                        kf6Var4.i0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        kf6 kf6Var5 = new kf6();
                        eVar2.presentFragment(kf6Var5);
                        kf6Var5.j0(28700);
                        kf6Var5.i0(16388);
                        break;
                    case 23:
                        kf6 kf6Var6 = new kf6();
                        eVar2.presentFragment(kf6Var6);
                        kf6Var6.j0(28700);
                        kf6Var6.i0(8200);
                        break;
                    case 24:
                        kf6 kf6Var7 = new kf6();
                        eVar2.presentFragment(kf6Var7);
                        kf6Var7.j0(28700);
                        kf6Var7.i0(4112);
                        break;
                    case 25:
                        kf6 kf6Var8 = new kf6();
                        eVar2.presentFragment(kf6Var8);
                        kf6Var8.i0(360928);
                        break;
                    case 26:
                        kf6 kf6Var9 = new kf6();
                        eVar2.presentFragment(kf6Var9);
                        kf6Var9.j0(360928);
                        kf6Var9.i0(32);
                        break;
                    case 27:
                        kf6 kf6Var10 = new kf6();
                        eVar2.presentFragment(kf6Var10);
                        kf6Var10.j0(360928);
                        kf6Var10.i0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new st(1));
                        break;
                    default:
                        kf6 kf6Var11 = new kf6();
                        eVar2.presentFragment(kf6Var11);
                        kf6Var11.j0(360928);
                        kf6Var11.i0(128);
                        break;
                }
            }
        });
        final byte b81 = 9;
        r09 r09Var125 = new r09(606, ki6.L0(2131748673), "largeEmojiRow", ki6.L0(2131744310), R.drawable.msg2_sticker, new Runnable() { // from class: n09
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b81;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        kf6 kf6Var = new kf6();
                        eVar2.presentFragment(kf6Var);
                        kf6Var.j0(360928);
                        kf6Var.i0(256);
                        break;
                    case 1:
                        kf6 kf6Var2 = new kf6();
                        eVar2.presentFragment(kf6Var2);
                        kf6Var2.j0(360928);
                        kf6Var2.i0(32768);
                        break;
                    case 2:
                        kf6 kf6Var3 = new kf6();
                        eVar2.presentFragment(kf6Var3);
                        kf6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        kf6 kf6Var4 = new kf6();
                        eVar2.presentFragment(kf6Var4);
                        kf6Var4.i0(1024);
                        break;
                    case 5:
                        kf6 kf6Var5 = new kf6();
                        eVar2.presentFragment(kf6Var5);
                        kf6Var5.i0(2048);
                        break;
                    case 6:
                        kf6 kf6Var6 = new kf6();
                        eVar2.presentFragment(kf6Var6);
                        while (true) {
                            ArrayList arrayList = kf6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ef6) arrayList.get(i)).f) {
                                kf6Var6.b.k1(new oi(kf6Var6, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 11:
                        eVar2.showDialog(qk.R(eVar2, null));
                        break;
                    case 12:
                        e21.u(eVar2.getParentActivity(), ki6.M0(2131743689, null));
                        break;
                    case 13:
                        e21.u(eVar2.getParentActivity(), ki6.M0(2131746347, null));
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 18:
                        eVar2.presentFragment(PasscodeActivity.v0());
                        break;
                    case 19:
                        kf6 kf6Var7 = new kf6();
                        eVar2.presentFragment(kf6Var7);
                        kf6Var7.j0(3);
                        kf6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        gw8 gw8Var = new gw8();
                        gw8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(gw8Var);
                        break;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    default:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                }
            }
        });
        r09Var125.h = "tg://settings/appearance/stickers-and-emoji/emoji/large";
        final byte b82 = 19;
        r09 r09Var126 = new r09(607, ki6.L0(2131748361), null, ki6.L0(2131746632), ki6.L0(2131748489), R.drawable.msg2_battery, new Runnable() { // from class: n09
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b82;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        kf6 kf6Var = new kf6();
                        eVar2.presentFragment(kf6Var);
                        kf6Var.j0(360928);
                        kf6Var.i0(256);
                        break;
                    case 1:
                        kf6 kf6Var2 = new kf6();
                        eVar2.presentFragment(kf6Var2);
                        kf6Var2.j0(360928);
                        kf6Var2.i0(32768);
                        break;
                    case 2:
                        kf6 kf6Var3 = new kf6();
                        eVar2.presentFragment(kf6Var3);
                        kf6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        kf6 kf6Var4 = new kf6();
                        eVar2.presentFragment(kf6Var4);
                        kf6Var4.i0(1024);
                        break;
                    case 5:
                        kf6 kf6Var5 = new kf6();
                        eVar2.presentFragment(kf6Var5);
                        kf6Var5.i0(2048);
                        break;
                    case 6:
                        kf6 kf6Var6 = new kf6();
                        eVar2.presentFragment(kf6Var6);
                        while (true) {
                            ArrayList arrayList = kf6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ef6) arrayList.get(i)).f) {
                                kf6Var6.b.k1(new oi(kf6Var6, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 11:
                        eVar2.showDialog(qk.R(eVar2, null));
                        break;
                    case 12:
                        e21.u(eVar2.getParentActivity(), ki6.M0(2131743689, null));
                        break;
                    case 13:
                        e21.u(eVar2.getParentActivity(), ki6.M0(2131746347, null));
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 18:
                        eVar2.presentFragment(PasscodeActivity.v0());
                        break;
                    case 19:
                        kf6 kf6Var7 = new kf6();
                        eVar2.presentFragment(kf6Var7);
                        kf6Var7.j0(3);
                        kf6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        gw8 gw8Var = new gw8();
                        gw8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(gw8Var);
                        break;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    default:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                }
            }
        });
        final byte b83 = 0;
        r09 r09Var127 = new r09(608, ki6.L0(2131751119), null, ki6.L0(2131744310), R.drawable.input_smile, new Runnable() { // from class: p09
            @Override // java.lang.Runnable
            public final void run() {
                byte b622 = b83;
                int i = 0;
                e eVar2 = eVar;
                switch (b622) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.Z = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new s81());
                        return;
                    case 20:
                        eVar2.presentFragment(new s81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new s81());
                        return;
                    case 23:
                        eVar2.presentFragment(new s81());
                        return;
                    case 24:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (b6f.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new po6(i));
                }
            }
        });
        r09Var127.h = "tg://settings/appearance/stickers-and-emoji/emoji";
        final byte b84 = 10;
        r09 r09Var128 = new r09(609, ki6.L0(2131743865), "suggestAnimatedEmojiRow", ki6.L0(2131744310), ki6.L0(2131751119), R.drawable.input_smile, new Runnable() { // from class: p09
            @Override // java.lang.Runnable
            public final void run() {
                byte b622 = b84;
                int i = 0;
                e eVar2 = eVar;
                switch (b622) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.Z = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new s81());
                        return;
                    case 20:
                        eVar2.presentFragment(new s81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new s81());
                        return;
                    case 23:
                        eVar2.presentFragment(new s81());
                        return;
                    case 24:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (b6f.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new po6(i));
                }
            }
        });
        r09Var128.h = "tg://settings/appearance/stickers-and-emoji/emoji/suggest";
        final byte b85 = 21;
        r09 r09Var129 = new r09(610, ki6.L0(2131750758), "featuredStickersHeaderRow", ki6.L0(2131744310), ki6.L0(2131751119), R.drawable.input_smile, new Runnable() { // from class: p09
            @Override // java.lang.Runnable
            public final void run() {
                byte b622 = b85;
                int i = 0;
                e eVar2 = eVar;
                switch (b622) {
                    case 0:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 1:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 2:
                        break;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 6:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 16:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.Z = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new s81());
                        return;
                    case 20:
                        eVar2.presentFragment(new s81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new s81());
                        return;
                    case 23:
                        eVar2.presentFragment(new s81());
                        return;
                    case 24:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 25:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    default:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (b6f.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new po6(i));
                }
            }
        });
        r09 r09Var130 = new r09(611, ki6.L0(2131751273), null, ki6.L0(2131744310), R.drawable.msg2_sticker, new q09(eVar, (byte) 2));
        r09Var130.h = "tg://settings/appearance/stickers-and-emoji/emoji/quick-reaction";
        r09 r09Var131 = new r09(700, ki6.L0(2131750614), null, R.drawable.msg2_folder, new xh0(eVar, (byte) 17));
        r09Var131.h = "tg://settings/folders";
        final byte b86 = 9;
        r09 r09Var132 = new r09(701, ki6.L0(2131751639), "createFilterRow", ki6.L0(2131750614), R.drawable.msg2_folder, new Runnable() { // from class: l09
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b86;
                e eVar2 = eVar;
                switch (b92) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        emb.t(0, eVar2);
                        break;
                    case 3:
                        emb.t(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new xwa());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        xwa xwaVar = new xwa();
                        xwaVar.w = (byte) 6;
                        xwaVar.p0();
                        eVar2.presentFragment(xwaVar);
                        break;
                    case 19:
                        xwa xwaVar2 = new xwa();
                        xwaVar2.w = (byte) 2;
                        xwaVar2.p0();
                        eVar2.presentFragment(xwaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        xwa xwaVar3 = new xwa();
                        xwaVar3.w = (byte) 1;
                        xwaVar3.p0();
                        eVar2.presentFragment(xwaVar3);
                        break;
                    case 22:
                        xwa xwaVar4 = new xwa();
                        xwaVar4.w = (byte) 4;
                        xwaVar4.p0();
                        eVar2.presentFragment(xwaVar4);
                        break;
                    case 23:
                        xwa xwaVar5 = new xwa();
                        xwaVar5.w = (byte) 3;
                        xwaVar5.p0();
                        eVar2.presentFragment(xwaVar5);
                        break;
                    case 24:
                        xwa xwaVar6 = new xwa();
                        xwaVar6.w = (byte) 10;
                        xwaVar6.p0();
                        eVar2.presentFragment(xwaVar6);
                        break;
                    case 25:
                        xwa xwaVar7 = new xwa();
                        xwaVar7.w = (byte) 11;
                        xwaVar7.p0();
                        eVar2.presentFragment(xwaVar7);
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    default:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                }
            }
        });
        r09Var132.h = "tg://settings/folders/create";
        if (F(currentAccount, -1)) {
            r09Var5 = r09Var132;
            r09Var6 = r09Var123;
            r09Var7 = r09Var125;
            final byte b87 = 20;
            r09Var8 = r09Var127;
            r09Var9 = new r09(800, ki6.L0(2131743680), R.drawable.msg_settings_premium, new Runnable() { // from class: l09
                @Override // java.lang.Runnable
                public final void run() {
                    byte b92 = b87;
                    e eVar2 = eVar;
                    switch (b92) {
                        case 0:
                        case 1:
                        case 2:
                        case 4:
                        case 6:
                        case 7:
                        case 8:
                        case 10:
                        case 11:
                        case 12:
                        case 13:
                            emb.t(0, eVar2);
                            break;
                        case 3:
                            emb.t(1, eVar2);
                            break;
                        case 5:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 9:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 14:
                            eVar2.presentFragment(new xwa());
                            break;
                        case 15:
                            eVar2.presentFragment(new xwa());
                            break;
                        case 16:
                            eVar2.presentFragment(new xwa());
                            break;
                        case 17:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 18:
                            xwa xwaVar = new xwa();
                            xwaVar.w = (byte) 6;
                            xwaVar.p0();
                            eVar2.presentFragment(xwaVar);
                            break;
                        case 19:
                            xwa xwaVar2 = new xwa();
                            xwaVar2.w = (byte) 2;
                            xwaVar2.p0();
                            eVar2.presentFragment(xwaVar2);
                            break;
                        case 20:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            break;
                        case 21:
                            xwa xwaVar3 = new xwa();
                            xwaVar3.w = (byte) 1;
                            xwaVar3.p0();
                            eVar2.presentFragment(xwaVar3);
                            break;
                        case 22:
                            xwa xwaVar4 = new xwa();
                            xwaVar4.w = (byte) 4;
                            xwaVar4.p0();
                            eVar2.presentFragment(xwaVar4);
                            break;
                        case 23:
                            xwa xwaVar5 = new xwa();
                            xwaVar5.w = (byte) 3;
                            xwaVar5.p0();
                            eVar2.presentFragment(xwaVar5);
                            break;
                        case 24:
                            xwa xwaVar6 = new xwa();
                            xwaVar6.w = (byte) 10;
                            xwaVar6.p0();
                            eVar2.presentFragment(xwaVar6);
                            break;
                        case 25:
                            xwa xwaVar7 = new xwa();
                            xwaVar7.w = (byte) 11;
                            xwaVar7.p0();
                            eVar2.presentFragment(xwaVar7);
                            break;
                        case 26:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 27:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 28:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        default:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                    }
                }
            });
        } else {
            r09Var5 = r09Var132;
            r09Var6 = r09Var123;
            r09Var7 = r09Var125;
            r09Var8 = r09Var127;
            r09Var9 = null;
        }
        final byte b88 = 0;
        r09 r09Var133 = F(currentAccount, 0) ? new r09(801, ki6.L0(2131746564), ki6.L0(2131743680), R.drawable.msg_settings_premium, new Runnable() { // from class: m09
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b88;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        lt8 lt8Var = new lt8(eVar2, 0, false);
                        lt8Var.B0();
                        eVar2.showDialog(lt8Var);
                        break;
                    case 1:
                        lt8 lt8Var2 = new lt8(eVar2, 11, false);
                        lt8Var2.B0();
                        eVar2.showDialog(lt8Var2);
                        break;
                    case 2:
                        lt8 lt8Var3 = new lt8(eVar2, 1, false);
                        lt8Var3.B0();
                        eVar2.showDialog(lt8Var3);
                        break;
                    case 3:
                        lt8 lt8Var4 = new lt8(eVar2, 2, false);
                        lt8Var4.B0();
                        eVar2.showDialog(lt8Var4);
                        break;
                    case 4:
                        lt8 lt8Var5 = new lt8(eVar2, 8, false);
                        lt8Var5.B0();
                        eVar2.showDialog(lt8Var5);
                        break;
                    case 5:
                        lt8 lt8Var6 = new lt8(eVar2, 3, false);
                        lt8Var6.B0();
                        eVar2.showDialog(lt8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        lt8 lt8Var7 = new lt8(eVar2, 4, false);
                        lt8Var7.B0();
                        eVar2.showDialog(lt8Var7);
                        break;
                    case 8:
                        lt8 lt8Var8 = new lt8(eVar2, 5, false);
                        lt8Var8.B0();
                        eVar2.showDialog(lt8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        lt8 lt8Var9 = new lt8(eVar2, 9, false);
                        lt8Var9.B0();
                        eVar2.showDialog(lt8Var9);
                        break;
                    case 11:
                        lt8 lt8Var10 = new lt8(eVar2, 6, false);
                        lt8Var10.B0();
                        eVar2.showDialog(lt8Var10);
                        break;
                    case 12:
                        lt8 lt8Var11 = new lt8(eVar2, 7, false);
                        lt8Var11.B0();
                        eVar2.showDialog(lt8Var11);
                        break;
                    case 13:
                        lt8 lt8Var12 = new lt8(eVar2, 10, false);
                        lt8Var12.B0();
                        eVar2.showDialog(lt8Var12);
                        break;
                    case 14:
                        lt8 lt8Var13 = new lt8(eVar2, 12, false);
                        lt8Var13.B0();
                        eVar2.showDialog(lt8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new kf6());
                        break;
                    case 16:
                        kf6 kf6Var = new kf6();
                        eVar2.presentFragment(kf6Var);
                        kf6Var.i0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new st(0));
                        break;
                    case 18:
                        kf6 kf6Var2 = new kf6();
                        eVar2.presentFragment(kf6Var2);
                        kf6Var2.j0(3);
                        kf6Var2.i0(1);
                        break;
                    case 19:
                        kf6 kf6Var3 = new kf6();
                        eVar2.presentFragment(kf6Var3);
                        kf6Var3.j0(3);
                        kf6Var3.i0(2);
                        break;
                    case 20:
                        kf6 kf6Var4 = new kf6();
                        eVar2.presentFragment(kf6Var4);
                        kf6Var4.i0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        kf6 kf6Var5 = new kf6();
                        eVar2.presentFragment(kf6Var5);
                        kf6Var5.j0(28700);
                        kf6Var5.i0(16388);
                        break;
                    case 23:
                        kf6 kf6Var6 = new kf6();
                        eVar2.presentFragment(kf6Var6);
                        kf6Var6.j0(28700);
                        kf6Var6.i0(8200);
                        break;
                    case 24:
                        kf6 kf6Var7 = new kf6();
                        eVar2.presentFragment(kf6Var7);
                        kf6Var7.j0(28700);
                        kf6Var7.i0(4112);
                        break;
                    case 25:
                        kf6 kf6Var8 = new kf6();
                        eVar2.presentFragment(kf6Var8);
                        kf6Var8.i0(360928);
                        break;
                    case 26:
                        kf6 kf6Var9 = new kf6();
                        eVar2.presentFragment(kf6Var9);
                        kf6Var9.j0(360928);
                        kf6Var9.i0(32);
                        break;
                    case 27:
                        kf6 kf6Var10 = new kf6();
                        eVar2.presentFragment(kf6Var10);
                        kf6Var10.j0(360928);
                        kf6Var10.i0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new st(1));
                        break;
                    default:
                        kf6 kf6Var11 = new kf6();
                        eVar2.presentFragment(kf6Var11);
                        kf6Var11.j0(360928);
                        kf6Var11.i0(128);
                        break;
                }
            }
        }) : null;
        if (F(currentAccount, 11)) {
            b = 1;
            r09Var10 = new r09(802, ki6.L0(2131746573), ki6.L0(2131743680), R.drawable.msg_settings_premium, new Runnable() { // from class: m09
                @Override // java.lang.Runnable
                public final void run() {
                    byte b122 = b;
                    e eVar2 = eVar;
                    switch (b122) {
                        case 0:
                            lt8 lt8Var = new lt8(eVar2, 0, false);
                            lt8Var.B0();
                            eVar2.showDialog(lt8Var);
                            break;
                        case 1:
                            lt8 lt8Var2 = new lt8(eVar2, 11, false);
                            lt8Var2.B0();
                            eVar2.showDialog(lt8Var2);
                            break;
                        case 2:
                            lt8 lt8Var3 = new lt8(eVar2, 1, false);
                            lt8Var3.B0();
                            eVar2.showDialog(lt8Var3);
                            break;
                        case 3:
                            lt8 lt8Var4 = new lt8(eVar2, 2, false);
                            lt8Var4.B0();
                            eVar2.showDialog(lt8Var4);
                            break;
                        case 4:
                            lt8 lt8Var5 = new lt8(eVar2, 8, false);
                            lt8Var5.B0();
                            eVar2.showDialog(lt8Var5);
                            break;
                        case 5:
                            lt8 lt8Var6 = new lt8(eVar2, 3, false);
                            lt8Var6.B0();
                            eVar2.showDialog(lt8Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            lt8 lt8Var7 = new lt8(eVar2, 4, false);
                            lt8Var7.B0();
                            eVar2.showDialog(lt8Var7);
                            break;
                        case 8:
                            lt8 lt8Var8 = new lt8(eVar2, 5, false);
                            lt8Var8.B0();
                            eVar2.showDialog(lt8Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            lt8 lt8Var9 = new lt8(eVar2, 9, false);
                            lt8Var9.B0();
                            eVar2.showDialog(lt8Var9);
                            break;
                        case 11:
                            lt8 lt8Var10 = new lt8(eVar2, 6, false);
                            lt8Var10.B0();
                            eVar2.showDialog(lt8Var10);
                            break;
                        case 12:
                            lt8 lt8Var11 = new lt8(eVar2, 7, false);
                            lt8Var11.B0();
                            eVar2.showDialog(lt8Var11);
                            break;
                        case 13:
                            lt8 lt8Var12 = new lt8(eVar2, 10, false);
                            lt8Var12.B0();
                            eVar2.showDialog(lt8Var12);
                            break;
                        case 14:
                            lt8 lt8Var13 = new lt8(eVar2, 12, false);
                            lt8Var13.B0();
                            eVar2.showDialog(lt8Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new kf6());
                            break;
                        case 16:
                            kf6 kf6Var = new kf6();
                            eVar2.presentFragment(kf6Var);
                            kf6Var.i0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new st(0));
                            break;
                        case 18:
                            kf6 kf6Var2 = new kf6();
                            eVar2.presentFragment(kf6Var2);
                            kf6Var2.j0(3);
                            kf6Var2.i0(1);
                            break;
                        case 19:
                            kf6 kf6Var3 = new kf6();
                            eVar2.presentFragment(kf6Var3);
                            kf6Var3.j0(3);
                            kf6Var3.i0(2);
                            break;
                        case 20:
                            kf6 kf6Var4 = new kf6();
                            eVar2.presentFragment(kf6Var4);
                            kf6Var4.i0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            kf6 kf6Var5 = new kf6();
                            eVar2.presentFragment(kf6Var5);
                            kf6Var5.j0(28700);
                            kf6Var5.i0(16388);
                            break;
                        case 23:
                            kf6 kf6Var6 = new kf6();
                            eVar2.presentFragment(kf6Var6);
                            kf6Var6.j0(28700);
                            kf6Var6.i0(8200);
                            break;
                        case 24:
                            kf6 kf6Var7 = new kf6();
                            eVar2.presentFragment(kf6Var7);
                            kf6Var7.j0(28700);
                            kf6Var7.i0(4112);
                            break;
                        case 25:
                            kf6 kf6Var8 = new kf6();
                            eVar2.presentFragment(kf6Var8);
                            kf6Var8.i0(360928);
                            break;
                        case 26:
                            kf6 kf6Var9 = new kf6();
                            eVar2.presentFragment(kf6Var9);
                            kf6Var9.j0(360928);
                            kf6Var9.i0(32);
                            break;
                        case 27:
                            kf6 kf6Var10 = new kf6();
                            eVar2.presentFragment(kf6Var10);
                            kf6Var10.j0(360928);
                            kf6Var10.i0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new st(1));
                            break;
                        default:
                            kf6 kf6Var11 = new kf6();
                            eVar2.presentFragment(kf6Var11);
                            kf6Var11.j0(360928);
                            kf6Var11.i0(128);
                            break;
                    }
                }
            });
        } else {
            b = 1;
            r09Var10 = null;
        }
        if (F(currentAccount, b)) {
            b2 = 2;
            r09Var11 = new r09(803, ki6.L0(2131746530), ki6.L0(2131743680), R.drawable.msg_settings_premium, new Runnable() { // from class: m09
                @Override // java.lang.Runnable
                public final void run() {
                    byte b122 = b2;
                    e eVar2 = eVar;
                    switch (b122) {
                        case 0:
                            lt8 lt8Var = new lt8(eVar2, 0, false);
                            lt8Var.B0();
                            eVar2.showDialog(lt8Var);
                            break;
                        case 1:
                            lt8 lt8Var2 = new lt8(eVar2, 11, false);
                            lt8Var2.B0();
                            eVar2.showDialog(lt8Var2);
                            break;
                        case 2:
                            lt8 lt8Var3 = new lt8(eVar2, 1, false);
                            lt8Var3.B0();
                            eVar2.showDialog(lt8Var3);
                            break;
                        case 3:
                            lt8 lt8Var4 = new lt8(eVar2, 2, false);
                            lt8Var4.B0();
                            eVar2.showDialog(lt8Var4);
                            break;
                        case 4:
                            lt8 lt8Var5 = new lt8(eVar2, 8, false);
                            lt8Var5.B0();
                            eVar2.showDialog(lt8Var5);
                            break;
                        case 5:
                            lt8 lt8Var6 = new lt8(eVar2, 3, false);
                            lt8Var6.B0();
                            eVar2.showDialog(lt8Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            lt8 lt8Var7 = new lt8(eVar2, 4, false);
                            lt8Var7.B0();
                            eVar2.showDialog(lt8Var7);
                            break;
                        case 8:
                            lt8 lt8Var8 = new lt8(eVar2, 5, false);
                            lt8Var8.B0();
                            eVar2.showDialog(lt8Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            lt8 lt8Var9 = new lt8(eVar2, 9, false);
                            lt8Var9.B0();
                            eVar2.showDialog(lt8Var9);
                            break;
                        case 11:
                            lt8 lt8Var10 = new lt8(eVar2, 6, false);
                            lt8Var10.B0();
                            eVar2.showDialog(lt8Var10);
                            break;
                        case 12:
                            lt8 lt8Var11 = new lt8(eVar2, 7, false);
                            lt8Var11.B0();
                            eVar2.showDialog(lt8Var11);
                            break;
                        case 13:
                            lt8 lt8Var12 = new lt8(eVar2, 10, false);
                            lt8Var12.B0();
                            eVar2.showDialog(lt8Var12);
                            break;
                        case 14:
                            lt8 lt8Var13 = new lt8(eVar2, 12, false);
                            lt8Var13.B0();
                            eVar2.showDialog(lt8Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new kf6());
                            break;
                        case 16:
                            kf6 kf6Var = new kf6();
                            eVar2.presentFragment(kf6Var);
                            kf6Var.i0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new st(0));
                            break;
                        case 18:
                            kf6 kf6Var2 = new kf6();
                            eVar2.presentFragment(kf6Var2);
                            kf6Var2.j0(3);
                            kf6Var2.i0(1);
                            break;
                        case 19:
                            kf6 kf6Var3 = new kf6();
                            eVar2.presentFragment(kf6Var3);
                            kf6Var3.j0(3);
                            kf6Var3.i0(2);
                            break;
                        case 20:
                            kf6 kf6Var4 = new kf6();
                            eVar2.presentFragment(kf6Var4);
                            kf6Var4.i0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            kf6 kf6Var5 = new kf6();
                            eVar2.presentFragment(kf6Var5);
                            kf6Var5.j0(28700);
                            kf6Var5.i0(16388);
                            break;
                        case 23:
                            kf6 kf6Var6 = new kf6();
                            eVar2.presentFragment(kf6Var6);
                            kf6Var6.j0(28700);
                            kf6Var6.i0(8200);
                            break;
                        case 24:
                            kf6 kf6Var7 = new kf6();
                            eVar2.presentFragment(kf6Var7);
                            kf6Var7.j0(28700);
                            kf6Var7.i0(4112);
                            break;
                        case 25:
                            kf6 kf6Var8 = new kf6();
                            eVar2.presentFragment(kf6Var8);
                            kf6Var8.i0(360928);
                            break;
                        case 26:
                            kf6 kf6Var9 = new kf6();
                            eVar2.presentFragment(kf6Var9);
                            kf6Var9.j0(360928);
                            kf6Var9.i0(32);
                            break;
                        case 27:
                            kf6 kf6Var10 = new kf6();
                            eVar2.presentFragment(kf6Var10);
                            kf6Var10.j0(360928);
                            kf6Var10.i0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new st(1));
                            break;
                        default:
                            kf6 kf6Var11 = new kf6();
                            eVar2.presentFragment(kf6Var11);
                            kf6Var11.j0(360928);
                            kf6Var11.i0(128);
                            break;
                    }
                }
            });
        } else {
            b2 = 2;
            r09Var11 = null;
        }
        if (F(currentAccount, b2)) {
            final byte b89 = 3;
            r09Var12 = new r09(804, ki6.L0(2131746578), ki6.L0(2131743680), R.drawable.msg_settings_premium, new Runnable() { // from class: m09
                @Override // java.lang.Runnable
                public final void run() {
                    byte b122 = b89;
                    e eVar2 = eVar;
                    switch (b122) {
                        case 0:
                            lt8 lt8Var = new lt8(eVar2, 0, false);
                            lt8Var.B0();
                            eVar2.showDialog(lt8Var);
                            break;
                        case 1:
                            lt8 lt8Var2 = new lt8(eVar2, 11, false);
                            lt8Var2.B0();
                            eVar2.showDialog(lt8Var2);
                            break;
                        case 2:
                            lt8 lt8Var3 = new lt8(eVar2, 1, false);
                            lt8Var3.B0();
                            eVar2.showDialog(lt8Var3);
                            break;
                        case 3:
                            lt8 lt8Var4 = new lt8(eVar2, 2, false);
                            lt8Var4.B0();
                            eVar2.showDialog(lt8Var4);
                            break;
                        case 4:
                            lt8 lt8Var5 = new lt8(eVar2, 8, false);
                            lt8Var5.B0();
                            eVar2.showDialog(lt8Var5);
                            break;
                        case 5:
                            lt8 lt8Var6 = new lt8(eVar2, 3, false);
                            lt8Var6.B0();
                            eVar2.showDialog(lt8Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            lt8 lt8Var7 = new lt8(eVar2, 4, false);
                            lt8Var7.B0();
                            eVar2.showDialog(lt8Var7);
                            break;
                        case 8:
                            lt8 lt8Var8 = new lt8(eVar2, 5, false);
                            lt8Var8.B0();
                            eVar2.showDialog(lt8Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            lt8 lt8Var9 = new lt8(eVar2, 9, false);
                            lt8Var9.B0();
                            eVar2.showDialog(lt8Var9);
                            break;
                        case 11:
                            lt8 lt8Var10 = new lt8(eVar2, 6, false);
                            lt8Var10.B0();
                            eVar2.showDialog(lt8Var10);
                            break;
                        case 12:
                            lt8 lt8Var11 = new lt8(eVar2, 7, false);
                            lt8Var11.B0();
                            eVar2.showDialog(lt8Var11);
                            break;
                        case 13:
                            lt8 lt8Var12 = new lt8(eVar2, 10, false);
                            lt8Var12.B0();
                            eVar2.showDialog(lt8Var12);
                            break;
                        case 14:
                            lt8 lt8Var13 = new lt8(eVar2, 12, false);
                            lt8Var13.B0();
                            eVar2.showDialog(lt8Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new kf6());
                            break;
                        case 16:
                            kf6 kf6Var = new kf6();
                            eVar2.presentFragment(kf6Var);
                            kf6Var.i0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new st(0));
                            break;
                        case 18:
                            kf6 kf6Var2 = new kf6();
                            eVar2.presentFragment(kf6Var2);
                            kf6Var2.j0(3);
                            kf6Var2.i0(1);
                            break;
                        case 19:
                            kf6 kf6Var3 = new kf6();
                            eVar2.presentFragment(kf6Var3);
                            kf6Var3.j0(3);
                            kf6Var3.i0(2);
                            break;
                        case 20:
                            kf6 kf6Var4 = new kf6();
                            eVar2.presentFragment(kf6Var4);
                            kf6Var4.i0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            kf6 kf6Var5 = new kf6();
                            eVar2.presentFragment(kf6Var5);
                            kf6Var5.j0(28700);
                            kf6Var5.i0(16388);
                            break;
                        case 23:
                            kf6 kf6Var6 = new kf6();
                            eVar2.presentFragment(kf6Var6);
                            kf6Var6.j0(28700);
                            kf6Var6.i0(8200);
                            break;
                        case 24:
                            kf6 kf6Var7 = new kf6();
                            eVar2.presentFragment(kf6Var7);
                            kf6Var7.j0(28700);
                            kf6Var7.i0(4112);
                            break;
                        case 25:
                            kf6 kf6Var8 = new kf6();
                            eVar2.presentFragment(kf6Var8);
                            kf6Var8.i0(360928);
                            break;
                        case 26:
                            kf6 kf6Var9 = new kf6();
                            eVar2.presentFragment(kf6Var9);
                            kf6Var9.j0(360928);
                            kf6Var9.i0(32);
                            break;
                        case 27:
                            kf6 kf6Var10 = new kf6();
                            eVar2.presentFragment(kf6Var10);
                            kf6Var10.j0(360928);
                            kf6Var10.i0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new st(1));
                            break;
                        default:
                            kf6 kf6Var11 = new kf6();
                            eVar2.presentFragment(kf6Var11);
                            kf6Var11.j0(360928);
                            kf6Var11.i0(128);
                            break;
                    }
                }
            });
        } else {
            r09Var12 = null;
        }
        if (F(currentAccount, 8)) {
            final byte b90 = 4;
            r09Var13 = new r09(805, ki6.L0(2131746528), ki6.L0(2131743680), R.drawable.msg_settings_premium, new Runnable() { // from class: m09
                @Override // java.lang.Runnable
                public final void run() {
                    byte b122 = b90;
                    e eVar2 = eVar;
                    switch (b122) {
                        case 0:
                            lt8 lt8Var = new lt8(eVar2, 0, false);
                            lt8Var.B0();
                            eVar2.showDialog(lt8Var);
                            break;
                        case 1:
                            lt8 lt8Var2 = new lt8(eVar2, 11, false);
                            lt8Var2.B0();
                            eVar2.showDialog(lt8Var2);
                            break;
                        case 2:
                            lt8 lt8Var3 = new lt8(eVar2, 1, false);
                            lt8Var3.B0();
                            eVar2.showDialog(lt8Var3);
                            break;
                        case 3:
                            lt8 lt8Var4 = new lt8(eVar2, 2, false);
                            lt8Var4.B0();
                            eVar2.showDialog(lt8Var4);
                            break;
                        case 4:
                            lt8 lt8Var5 = new lt8(eVar2, 8, false);
                            lt8Var5.B0();
                            eVar2.showDialog(lt8Var5);
                            break;
                        case 5:
                            lt8 lt8Var6 = new lt8(eVar2, 3, false);
                            lt8Var6.B0();
                            eVar2.showDialog(lt8Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            lt8 lt8Var7 = new lt8(eVar2, 4, false);
                            lt8Var7.B0();
                            eVar2.showDialog(lt8Var7);
                            break;
                        case 8:
                            lt8 lt8Var8 = new lt8(eVar2, 5, false);
                            lt8Var8.B0();
                            eVar2.showDialog(lt8Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            lt8 lt8Var9 = new lt8(eVar2, 9, false);
                            lt8Var9.B0();
                            eVar2.showDialog(lt8Var9);
                            break;
                        case 11:
                            lt8 lt8Var10 = new lt8(eVar2, 6, false);
                            lt8Var10.B0();
                            eVar2.showDialog(lt8Var10);
                            break;
                        case 12:
                            lt8 lt8Var11 = new lt8(eVar2, 7, false);
                            lt8Var11.B0();
                            eVar2.showDialog(lt8Var11);
                            break;
                        case 13:
                            lt8 lt8Var12 = new lt8(eVar2, 10, false);
                            lt8Var12.B0();
                            eVar2.showDialog(lt8Var12);
                            break;
                        case 14:
                            lt8 lt8Var13 = new lt8(eVar2, 12, false);
                            lt8Var13.B0();
                            eVar2.showDialog(lt8Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new kf6());
                            break;
                        case 16:
                            kf6 kf6Var = new kf6();
                            eVar2.presentFragment(kf6Var);
                            kf6Var.i0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new st(0));
                            break;
                        case 18:
                            kf6 kf6Var2 = new kf6();
                            eVar2.presentFragment(kf6Var2);
                            kf6Var2.j0(3);
                            kf6Var2.i0(1);
                            break;
                        case 19:
                            kf6 kf6Var3 = new kf6();
                            eVar2.presentFragment(kf6Var3);
                            kf6Var3.j0(3);
                            kf6Var3.i0(2);
                            break;
                        case 20:
                            kf6 kf6Var4 = new kf6();
                            eVar2.presentFragment(kf6Var4);
                            kf6Var4.i0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            kf6 kf6Var5 = new kf6();
                            eVar2.presentFragment(kf6Var5);
                            kf6Var5.j0(28700);
                            kf6Var5.i0(16388);
                            break;
                        case 23:
                            kf6 kf6Var6 = new kf6();
                            eVar2.presentFragment(kf6Var6);
                            kf6Var6.j0(28700);
                            kf6Var6.i0(8200);
                            break;
                        case 24:
                            kf6 kf6Var7 = new kf6();
                            eVar2.presentFragment(kf6Var7);
                            kf6Var7.j0(28700);
                            kf6Var7.i0(4112);
                            break;
                        case 25:
                            kf6 kf6Var8 = new kf6();
                            eVar2.presentFragment(kf6Var8);
                            kf6Var8.i0(360928);
                            break;
                        case 26:
                            kf6 kf6Var9 = new kf6();
                            eVar2.presentFragment(kf6Var9);
                            kf6Var9.j0(360928);
                            kf6Var9.i0(32);
                            break;
                        case 27:
                            kf6 kf6Var10 = new kf6();
                            eVar2.presentFragment(kf6Var10);
                            kf6Var10.j0(360928);
                            kf6Var10.i0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new st(1));
                            break;
                        default:
                            kf6 kf6Var11 = new kf6();
                            eVar2.presentFragment(kf6Var11);
                            kf6Var11.j0(360928);
                            kf6Var11.i0(128);
                            break;
                    }
                }
            });
        } else {
            r09Var13 = null;
        }
        if (F(currentAccount, 3)) {
            final byte b91 = 5;
            r09Var14 = new r09(806, ki6.L0(2131746558), ki6.L0(2131743680), R.drawable.msg_settings_premium, new Runnable() { // from class: m09
                @Override // java.lang.Runnable
                public final void run() {
                    byte b122 = b91;
                    e eVar2 = eVar;
                    switch (b122) {
                        case 0:
                            lt8 lt8Var = new lt8(eVar2, 0, false);
                            lt8Var.B0();
                            eVar2.showDialog(lt8Var);
                            break;
                        case 1:
                            lt8 lt8Var2 = new lt8(eVar2, 11, false);
                            lt8Var2.B0();
                            eVar2.showDialog(lt8Var2);
                            break;
                        case 2:
                            lt8 lt8Var3 = new lt8(eVar2, 1, false);
                            lt8Var3.B0();
                            eVar2.showDialog(lt8Var3);
                            break;
                        case 3:
                            lt8 lt8Var4 = new lt8(eVar2, 2, false);
                            lt8Var4.B0();
                            eVar2.showDialog(lt8Var4);
                            break;
                        case 4:
                            lt8 lt8Var5 = new lt8(eVar2, 8, false);
                            lt8Var5.B0();
                            eVar2.showDialog(lt8Var5);
                            break;
                        case 5:
                            lt8 lt8Var6 = new lt8(eVar2, 3, false);
                            lt8Var6.B0();
                            eVar2.showDialog(lt8Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            lt8 lt8Var7 = new lt8(eVar2, 4, false);
                            lt8Var7.B0();
                            eVar2.showDialog(lt8Var7);
                            break;
                        case 8:
                            lt8 lt8Var8 = new lt8(eVar2, 5, false);
                            lt8Var8.B0();
                            eVar2.showDialog(lt8Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            lt8 lt8Var9 = new lt8(eVar2, 9, false);
                            lt8Var9.B0();
                            eVar2.showDialog(lt8Var9);
                            break;
                        case 11:
                            lt8 lt8Var10 = new lt8(eVar2, 6, false);
                            lt8Var10.B0();
                            eVar2.showDialog(lt8Var10);
                            break;
                        case 12:
                            lt8 lt8Var11 = new lt8(eVar2, 7, false);
                            lt8Var11.B0();
                            eVar2.showDialog(lt8Var11);
                            break;
                        case 13:
                            lt8 lt8Var12 = new lt8(eVar2, 10, false);
                            lt8Var12.B0();
                            eVar2.showDialog(lt8Var12);
                            break;
                        case 14:
                            lt8 lt8Var13 = new lt8(eVar2, 12, false);
                            lt8Var13.B0();
                            eVar2.showDialog(lt8Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new kf6());
                            break;
                        case 16:
                            kf6 kf6Var = new kf6();
                            eVar2.presentFragment(kf6Var);
                            kf6Var.i0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new st(0));
                            break;
                        case 18:
                            kf6 kf6Var2 = new kf6();
                            eVar2.presentFragment(kf6Var2);
                            kf6Var2.j0(3);
                            kf6Var2.i0(1);
                            break;
                        case 19:
                            kf6 kf6Var3 = new kf6();
                            eVar2.presentFragment(kf6Var3);
                            kf6Var3.j0(3);
                            kf6Var3.i0(2);
                            break;
                        case 20:
                            kf6 kf6Var4 = new kf6();
                            eVar2.presentFragment(kf6Var4);
                            kf6Var4.i0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            kf6 kf6Var5 = new kf6();
                            eVar2.presentFragment(kf6Var5);
                            kf6Var5.j0(28700);
                            kf6Var5.i0(16388);
                            break;
                        case 23:
                            kf6 kf6Var6 = new kf6();
                            eVar2.presentFragment(kf6Var6);
                            kf6Var6.j0(28700);
                            kf6Var6.i0(8200);
                            break;
                        case 24:
                            kf6 kf6Var7 = new kf6();
                            eVar2.presentFragment(kf6Var7);
                            kf6Var7.j0(28700);
                            kf6Var7.i0(4112);
                            break;
                        case 25:
                            kf6 kf6Var8 = new kf6();
                            eVar2.presentFragment(kf6Var8);
                            kf6Var8.i0(360928);
                            break;
                        case 26:
                            kf6 kf6Var9 = new kf6();
                            eVar2.presentFragment(kf6Var9);
                            kf6Var9.j0(360928);
                            kf6Var9.i0(32);
                            break;
                        case 27:
                            kf6 kf6Var10 = new kf6();
                            eVar2.presentFragment(kf6Var10);
                            kf6Var10.j0(360928);
                            kf6Var10.i0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new st(1));
                            break;
                        default:
                            kf6 kf6Var11 = new kf6();
                            eVar2.presentFragment(kf6Var11);
                            kf6Var11.j0(360928);
                            kf6Var11.i0(128);
                            break;
                    }
                }
            });
        } else {
            r09Var14 = null;
        }
        if (F(currentAccount, 4)) {
            final byte b92 = 7;
            r09Var15 = new r09(807, ki6.L0(2131746549), ki6.L0(2131743680), R.drawable.msg_settings_premium, new Runnable() { // from class: m09
                @Override // java.lang.Runnable
                public final void run() {
                    byte b122 = b92;
                    e eVar2 = eVar;
                    switch (b122) {
                        case 0:
                            lt8 lt8Var = new lt8(eVar2, 0, false);
                            lt8Var.B0();
                            eVar2.showDialog(lt8Var);
                            break;
                        case 1:
                            lt8 lt8Var2 = new lt8(eVar2, 11, false);
                            lt8Var2.B0();
                            eVar2.showDialog(lt8Var2);
                            break;
                        case 2:
                            lt8 lt8Var3 = new lt8(eVar2, 1, false);
                            lt8Var3.B0();
                            eVar2.showDialog(lt8Var3);
                            break;
                        case 3:
                            lt8 lt8Var4 = new lt8(eVar2, 2, false);
                            lt8Var4.B0();
                            eVar2.showDialog(lt8Var4);
                            break;
                        case 4:
                            lt8 lt8Var5 = new lt8(eVar2, 8, false);
                            lt8Var5.B0();
                            eVar2.showDialog(lt8Var5);
                            break;
                        case 5:
                            lt8 lt8Var6 = new lt8(eVar2, 3, false);
                            lt8Var6.B0();
                            eVar2.showDialog(lt8Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            lt8 lt8Var7 = new lt8(eVar2, 4, false);
                            lt8Var7.B0();
                            eVar2.showDialog(lt8Var7);
                            break;
                        case 8:
                            lt8 lt8Var8 = new lt8(eVar2, 5, false);
                            lt8Var8.B0();
                            eVar2.showDialog(lt8Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            lt8 lt8Var9 = new lt8(eVar2, 9, false);
                            lt8Var9.B0();
                            eVar2.showDialog(lt8Var9);
                            break;
                        case 11:
                            lt8 lt8Var10 = new lt8(eVar2, 6, false);
                            lt8Var10.B0();
                            eVar2.showDialog(lt8Var10);
                            break;
                        case 12:
                            lt8 lt8Var11 = new lt8(eVar2, 7, false);
                            lt8Var11.B0();
                            eVar2.showDialog(lt8Var11);
                            break;
                        case 13:
                            lt8 lt8Var12 = new lt8(eVar2, 10, false);
                            lt8Var12.B0();
                            eVar2.showDialog(lt8Var12);
                            break;
                        case 14:
                            lt8 lt8Var13 = new lt8(eVar2, 12, false);
                            lt8Var13.B0();
                            eVar2.showDialog(lt8Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new kf6());
                            break;
                        case 16:
                            kf6 kf6Var = new kf6();
                            eVar2.presentFragment(kf6Var);
                            kf6Var.i0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new st(0));
                            break;
                        case 18:
                            kf6 kf6Var2 = new kf6();
                            eVar2.presentFragment(kf6Var2);
                            kf6Var2.j0(3);
                            kf6Var2.i0(1);
                            break;
                        case 19:
                            kf6 kf6Var3 = new kf6();
                            eVar2.presentFragment(kf6Var3);
                            kf6Var3.j0(3);
                            kf6Var3.i0(2);
                            break;
                        case 20:
                            kf6 kf6Var4 = new kf6();
                            eVar2.presentFragment(kf6Var4);
                            kf6Var4.i0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            kf6 kf6Var5 = new kf6();
                            eVar2.presentFragment(kf6Var5);
                            kf6Var5.j0(28700);
                            kf6Var5.i0(16388);
                            break;
                        case 23:
                            kf6 kf6Var6 = new kf6();
                            eVar2.presentFragment(kf6Var6);
                            kf6Var6.j0(28700);
                            kf6Var6.i0(8200);
                            break;
                        case 24:
                            kf6 kf6Var7 = new kf6();
                            eVar2.presentFragment(kf6Var7);
                            kf6Var7.j0(28700);
                            kf6Var7.i0(4112);
                            break;
                        case 25:
                            kf6 kf6Var8 = new kf6();
                            eVar2.presentFragment(kf6Var8);
                            kf6Var8.i0(360928);
                            break;
                        case 26:
                            kf6 kf6Var9 = new kf6();
                            eVar2.presentFragment(kf6Var9);
                            kf6Var9.j0(360928);
                            kf6Var9.i0(32);
                            break;
                        case 27:
                            kf6 kf6Var10 = new kf6();
                            eVar2.presentFragment(kf6Var10);
                            kf6Var10.j0(360928);
                            kf6Var10.i0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new st(1));
                            break;
                        default:
                            kf6 kf6Var11 = new kf6();
                            eVar2.presentFragment(kf6Var11);
                            kf6Var11.j0(360928);
                            kf6Var11.i0(128);
                            break;
                    }
                }
            });
        } else {
            r09Var15 = null;
        }
        if (F(currentAccount, 5)) {
            final byte b93 = 8;
            r09Var16 = new r09(808, ki6.L0(2131746542), ki6.L0(2131743680), R.drawable.msg_settings_premium, new Runnable() { // from class: m09
                @Override // java.lang.Runnable
                public final void run() {
                    byte b122 = b93;
                    e eVar2 = eVar;
                    switch (b122) {
                        case 0:
                            lt8 lt8Var = new lt8(eVar2, 0, false);
                            lt8Var.B0();
                            eVar2.showDialog(lt8Var);
                            break;
                        case 1:
                            lt8 lt8Var2 = new lt8(eVar2, 11, false);
                            lt8Var2.B0();
                            eVar2.showDialog(lt8Var2);
                            break;
                        case 2:
                            lt8 lt8Var3 = new lt8(eVar2, 1, false);
                            lt8Var3.B0();
                            eVar2.showDialog(lt8Var3);
                            break;
                        case 3:
                            lt8 lt8Var4 = new lt8(eVar2, 2, false);
                            lt8Var4.B0();
                            eVar2.showDialog(lt8Var4);
                            break;
                        case 4:
                            lt8 lt8Var5 = new lt8(eVar2, 8, false);
                            lt8Var5.B0();
                            eVar2.showDialog(lt8Var5);
                            break;
                        case 5:
                            lt8 lt8Var6 = new lt8(eVar2, 3, false);
                            lt8Var6.B0();
                            eVar2.showDialog(lt8Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            lt8 lt8Var7 = new lt8(eVar2, 4, false);
                            lt8Var7.B0();
                            eVar2.showDialog(lt8Var7);
                            break;
                        case 8:
                            lt8 lt8Var8 = new lt8(eVar2, 5, false);
                            lt8Var8.B0();
                            eVar2.showDialog(lt8Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            lt8 lt8Var9 = new lt8(eVar2, 9, false);
                            lt8Var9.B0();
                            eVar2.showDialog(lt8Var9);
                            break;
                        case 11:
                            lt8 lt8Var10 = new lt8(eVar2, 6, false);
                            lt8Var10.B0();
                            eVar2.showDialog(lt8Var10);
                            break;
                        case 12:
                            lt8 lt8Var11 = new lt8(eVar2, 7, false);
                            lt8Var11.B0();
                            eVar2.showDialog(lt8Var11);
                            break;
                        case 13:
                            lt8 lt8Var12 = new lt8(eVar2, 10, false);
                            lt8Var12.B0();
                            eVar2.showDialog(lt8Var12);
                            break;
                        case 14:
                            lt8 lt8Var13 = new lt8(eVar2, 12, false);
                            lt8Var13.B0();
                            eVar2.showDialog(lt8Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new kf6());
                            break;
                        case 16:
                            kf6 kf6Var = new kf6();
                            eVar2.presentFragment(kf6Var);
                            kf6Var.i0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new st(0));
                            break;
                        case 18:
                            kf6 kf6Var2 = new kf6();
                            eVar2.presentFragment(kf6Var2);
                            kf6Var2.j0(3);
                            kf6Var2.i0(1);
                            break;
                        case 19:
                            kf6 kf6Var3 = new kf6();
                            eVar2.presentFragment(kf6Var3);
                            kf6Var3.j0(3);
                            kf6Var3.i0(2);
                            break;
                        case 20:
                            kf6 kf6Var4 = new kf6();
                            eVar2.presentFragment(kf6Var4);
                            kf6Var4.i0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            kf6 kf6Var5 = new kf6();
                            eVar2.presentFragment(kf6Var5);
                            kf6Var5.j0(28700);
                            kf6Var5.i0(16388);
                            break;
                        case 23:
                            kf6 kf6Var6 = new kf6();
                            eVar2.presentFragment(kf6Var6);
                            kf6Var6.j0(28700);
                            kf6Var6.i0(8200);
                            break;
                        case 24:
                            kf6 kf6Var7 = new kf6();
                            eVar2.presentFragment(kf6Var7);
                            kf6Var7.j0(28700);
                            kf6Var7.i0(4112);
                            break;
                        case 25:
                            kf6 kf6Var8 = new kf6();
                            eVar2.presentFragment(kf6Var8);
                            kf6Var8.i0(360928);
                            break;
                        case 26:
                            kf6 kf6Var9 = new kf6();
                            eVar2.presentFragment(kf6Var9);
                            kf6Var9.j0(360928);
                            kf6Var9.i0(32);
                            break;
                        case 27:
                            kf6 kf6Var10 = new kf6();
                            eVar2.presentFragment(kf6Var10);
                            kf6Var10.j0(360928);
                            kf6Var10.i0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new st(1));
                            break;
                        default:
                            kf6 kf6Var11 = new kf6();
                            eVar2.presentFragment(kf6Var11);
                            kf6Var11.j0(360928);
                            kf6Var11.i0(128);
                            break;
                    }
                }
            });
        } else {
            r09Var16 = null;
        }
        if (F(currentAccount, 9)) {
            final byte b94 = 10;
            r09Var17 = new r09(809, ki6.L0(2131746591), ki6.L0(2131743680), R.drawable.msg_settings_premium, new Runnable() { // from class: m09
                @Override // java.lang.Runnable
                public final void run() {
                    byte b122 = b94;
                    e eVar2 = eVar;
                    switch (b122) {
                        case 0:
                            lt8 lt8Var = new lt8(eVar2, 0, false);
                            lt8Var.B0();
                            eVar2.showDialog(lt8Var);
                            break;
                        case 1:
                            lt8 lt8Var2 = new lt8(eVar2, 11, false);
                            lt8Var2.B0();
                            eVar2.showDialog(lt8Var2);
                            break;
                        case 2:
                            lt8 lt8Var3 = new lt8(eVar2, 1, false);
                            lt8Var3.B0();
                            eVar2.showDialog(lt8Var3);
                            break;
                        case 3:
                            lt8 lt8Var4 = new lt8(eVar2, 2, false);
                            lt8Var4.B0();
                            eVar2.showDialog(lt8Var4);
                            break;
                        case 4:
                            lt8 lt8Var5 = new lt8(eVar2, 8, false);
                            lt8Var5.B0();
                            eVar2.showDialog(lt8Var5);
                            break;
                        case 5:
                            lt8 lt8Var6 = new lt8(eVar2, 3, false);
                            lt8Var6.B0();
                            eVar2.showDialog(lt8Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            lt8 lt8Var7 = new lt8(eVar2, 4, false);
                            lt8Var7.B0();
                            eVar2.showDialog(lt8Var7);
                            break;
                        case 8:
                            lt8 lt8Var8 = new lt8(eVar2, 5, false);
                            lt8Var8.B0();
                            eVar2.showDialog(lt8Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            lt8 lt8Var9 = new lt8(eVar2, 9, false);
                            lt8Var9.B0();
                            eVar2.showDialog(lt8Var9);
                            break;
                        case 11:
                            lt8 lt8Var10 = new lt8(eVar2, 6, false);
                            lt8Var10.B0();
                            eVar2.showDialog(lt8Var10);
                            break;
                        case 12:
                            lt8 lt8Var11 = new lt8(eVar2, 7, false);
                            lt8Var11.B0();
                            eVar2.showDialog(lt8Var11);
                            break;
                        case 13:
                            lt8 lt8Var12 = new lt8(eVar2, 10, false);
                            lt8Var12.B0();
                            eVar2.showDialog(lt8Var12);
                            break;
                        case 14:
                            lt8 lt8Var13 = new lt8(eVar2, 12, false);
                            lt8Var13.B0();
                            eVar2.showDialog(lt8Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new kf6());
                            break;
                        case 16:
                            kf6 kf6Var = new kf6();
                            eVar2.presentFragment(kf6Var);
                            kf6Var.i0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new st(0));
                            break;
                        case 18:
                            kf6 kf6Var2 = new kf6();
                            eVar2.presentFragment(kf6Var2);
                            kf6Var2.j0(3);
                            kf6Var2.i0(1);
                            break;
                        case 19:
                            kf6 kf6Var3 = new kf6();
                            eVar2.presentFragment(kf6Var3);
                            kf6Var3.j0(3);
                            kf6Var3.i0(2);
                            break;
                        case 20:
                            kf6 kf6Var4 = new kf6();
                            eVar2.presentFragment(kf6Var4);
                            kf6Var4.i0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            kf6 kf6Var5 = new kf6();
                            eVar2.presentFragment(kf6Var5);
                            kf6Var5.j0(28700);
                            kf6Var5.i0(16388);
                            break;
                        case 23:
                            kf6 kf6Var6 = new kf6();
                            eVar2.presentFragment(kf6Var6);
                            kf6Var6.j0(28700);
                            kf6Var6.i0(8200);
                            break;
                        case 24:
                            kf6 kf6Var7 = new kf6();
                            eVar2.presentFragment(kf6Var7);
                            kf6Var7.j0(28700);
                            kf6Var7.i0(4112);
                            break;
                        case 25:
                            kf6 kf6Var8 = new kf6();
                            eVar2.presentFragment(kf6Var8);
                            kf6Var8.i0(360928);
                            break;
                        case 26:
                            kf6 kf6Var9 = new kf6();
                            eVar2.presentFragment(kf6Var9);
                            kf6Var9.j0(360928);
                            kf6Var9.i0(32);
                            break;
                        case 27:
                            kf6 kf6Var10 = new kf6();
                            eVar2.presentFragment(kf6Var10);
                            kf6Var10.j0(360928);
                            kf6Var10.i0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new st(1));
                            break;
                        default:
                            kf6 kf6Var11 = new kf6();
                            eVar2.presentFragment(kf6Var11);
                            kf6Var11.j0(360928);
                            kf6Var11.i0(128);
                            break;
                    }
                }
            });
        } else {
            r09Var17 = null;
        }
        if (F(currentAccount, 6)) {
            final byte b95 = 11;
            r09Var18 = new r09(810, ki6.L0(2131746553), ki6.L0(2131743680), R.drawable.msg_settings_premium, new Runnable() { // from class: m09
                @Override // java.lang.Runnable
                public final void run() {
                    byte b122 = b95;
                    e eVar2 = eVar;
                    switch (b122) {
                        case 0:
                            lt8 lt8Var = new lt8(eVar2, 0, false);
                            lt8Var.B0();
                            eVar2.showDialog(lt8Var);
                            break;
                        case 1:
                            lt8 lt8Var2 = new lt8(eVar2, 11, false);
                            lt8Var2.B0();
                            eVar2.showDialog(lt8Var2);
                            break;
                        case 2:
                            lt8 lt8Var3 = new lt8(eVar2, 1, false);
                            lt8Var3.B0();
                            eVar2.showDialog(lt8Var3);
                            break;
                        case 3:
                            lt8 lt8Var4 = new lt8(eVar2, 2, false);
                            lt8Var4.B0();
                            eVar2.showDialog(lt8Var4);
                            break;
                        case 4:
                            lt8 lt8Var5 = new lt8(eVar2, 8, false);
                            lt8Var5.B0();
                            eVar2.showDialog(lt8Var5);
                            break;
                        case 5:
                            lt8 lt8Var6 = new lt8(eVar2, 3, false);
                            lt8Var6.B0();
                            eVar2.showDialog(lt8Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            lt8 lt8Var7 = new lt8(eVar2, 4, false);
                            lt8Var7.B0();
                            eVar2.showDialog(lt8Var7);
                            break;
                        case 8:
                            lt8 lt8Var8 = new lt8(eVar2, 5, false);
                            lt8Var8.B0();
                            eVar2.showDialog(lt8Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            lt8 lt8Var9 = new lt8(eVar2, 9, false);
                            lt8Var9.B0();
                            eVar2.showDialog(lt8Var9);
                            break;
                        case 11:
                            lt8 lt8Var10 = new lt8(eVar2, 6, false);
                            lt8Var10.B0();
                            eVar2.showDialog(lt8Var10);
                            break;
                        case 12:
                            lt8 lt8Var11 = new lt8(eVar2, 7, false);
                            lt8Var11.B0();
                            eVar2.showDialog(lt8Var11);
                            break;
                        case 13:
                            lt8 lt8Var12 = new lt8(eVar2, 10, false);
                            lt8Var12.B0();
                            eVar2.showDialog(lt8Var12);
                            break;
                        case 14:
                            lt8 lt8Var13 = new lt8(eVar2, 12, false);
                            lt8Var13.B0();
                            eVar2.showDialog(lt8Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new kf6());
                            break;
                        case 16:
                            kf6 kf6Var = new kf6();
                            eVar2.presentFragment(kf6Var);
                            kf6Var.i0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new st(0));
                            break;
                        case 18:
                            kf6 kf6Var2 = new kf6();
                            eVar2.presentFragment(kf6Var2);
                            kf6Var2.j0(3);
                            kf6Var2.i0(1);
                            break;
                        case 19:
                            kf6 kf6Var3 = new kf6();
                            eVar2.presentFragment(kf6Var3);
                            kf6Var3.j0(3);
                            kf6Var3.i0(2);
                            break;
                        case 20:
                            kf6 kf6Var4 = new kf6();
                            eVar2.presentFragment(kf6Var4);
                            kf6Var4.i0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            kf6 kf6Var5 = new kf6();
                            eVar2.presentFragment(kf6Var5);
                            kf6Var5.j0(28700);
                            kf6Var5.i0(16388);
                            break;
                        case 23:
                            kf6 kf6Var6 = new kf6();
                            eVar2.presentFragment(kf6Var6);
                            kf6Var6.j0(28700);
                            kf6Var6.i0(8200);
                            break;
                        case 24:
                            kf6 kf6Var7 = new kf6();
                            eVar2.presentFragment(kf6Var7);
                            kf6Var7.j0(28700);
                            kf6Var7.i0(4112);
                            break;
                        case 25:
                            kf6 kf6Var8 = new kf6();
                            eVar2.presentFragment(kf6Var8);
                            kf6Var8.i0(360928);
                            break;
                        case 26:
                            kf6 kf6Var9 = new kf6();
                            eVar2.presentFragment(kf6Var9);
                            kf6Var9.j0(360928);
                            kf6Var9.i0(32);
                            break;
                        case 27:
                            kf6 kf6Var10 = new kf6();
                            eVar2.presentFragment(kf6Var10);
                            kf6Var10.j0(360928);
                            kf6Var10.i0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new st(1));
                            break;
                        default:
                            kf6 kf6Var11 = new kf6();
                            eVar2.presentFragment(kf6Var11);
                            kf6Var11.j0(360928);
                            kf6Var11.i0(128);
                            break;
                    }
                }
            });
        } else {
            r09Var18 = null;
        }
        if (F(currentAccount, 7)) {
            final byte b96 = 12;
            r09Var19 = new r09(811, ki6.L0(2131746588), ki6.L0(2131743680), R.drawable.msg_settings_premium, new Runnable() { // from class: m09
                @Override // java.lang.Runnable
                public final void run() {
                    byte b122 = b96;
                    e eVar2 = eVar;
                    switch (b122) {
                        case 0:
                            lt8 lt8Var = new lt8(eVar2, 0, false);
                            lt8Var.B0();
                            eVar2.showDialog(lt8Var);
                            break;
                        case 1:
                            lt8 lt8Var2 = new lt8(eVar2, 11, false);
                            lt8Var2.B0();
                            eVar2.showDialog(lt8Var2);
                            break;
                        case 2:
                            lt8 lt8Var3 = new lt8(eVar2, 1, false);
                            lt8Var3.B0();
                            eVar2.showDialog(lt8Var3);
                            break;
                        case 3:
                            lt8 lt8Var4 = new lt8(eVar2, 2, false);
                            lt8Var4.B0();
                            eVar2.showDialog(lt8Var4);
                            break;
                        case 4:
                            lt8 lt8Var5 = new lt8(eVar2, 8, false);
                            lt8Var5.B0();
                            eVar2.showDialog(lt8Var5);
                            break;
                        case 5:
                            lt8 lt8Var6 = new lt8(eVar2, 3, false);
                            lt8Var6.B0();
                            eVar2.showDialog(lt8Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            lt8 lt8Var7 = new lt8(eVar2, 4, false);
                            lt8Var7.B0();
                            eVar2.showDialog(lt8Var7);
                            break;
                        case 8:
                            lt8 lt8Var8 = new lt8(eVar2, 5, false);
                            lt8Var8.B0();
                            eVar2.showDialog(lt8Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            lt8 lt8Var9 = new lt8(eVar2, 9, false);
                            lt8Var9.B0();
                            eVar2.showDialog(lt8Var9);
                            break;
                        case 11:
                            lt8 lt8Var10 = new lt8(eVar2, 6, false);
                            lt8Var10.B0();
                            eVar2.showDialog(lt8Var10);
                            break;
                        case 12:
                            lt8 lt8Var11 = new lt8(eVar2, 7, false);
                            lt8Var11.B0();
                            eVar2.showDialog(lt8Var11);
                            break;
                        case 13:
                            lt8 lt8Var12 = new lt8(eVar2, 10, false);
                            lt8Var12.B0();
                            eVar2.showDialog(lt8Var12);
                            break;
                        case 14:
                            lt8 lt8Var13 = new lt8(eVar2, 12, false);
                            lt8Var13.B0();
                            eVar2.showDialog(lt8Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new kf6());
                            break;
                        case 16:
                            kf6 kf6Var = new kf6();
                            eVar2.presentFragment(kf6Var);
                            kf6Var.i0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new st(0));
                            break;
                        case 18:
                            kf6 kf6Var2 = new kf6();
                            eVar2.presentFragment(kf6Var2);
                            kf6Var2.j0(3);
                            kf6Var2.i0(1);
                            break;
                        case 19:
                            kf6 kf6Var3 = new kf6();
                            eVar2.presentFragment(kf6Var3);
                            kf6Var3.j0(3);
                            kf6Var3.i0(2);
                            break;
                        case 20:
                            kf6 kf6Var4 = new kf6();
                            eVar2.presentFragment(kf6Var4);
                            kf6Var4.i0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            kf6 kf6Var5 = new kf6();
                            eVar2.presentFragment(kf6Var5);
                            kf6Var5.j0(28700);
                            kf6Var5.i0(16388);
                            break;
                        case 23:
                            kf6 kf6Var6 = new kf6();
                            eVar2.presentFragment(kf6Var6);
                            kf6Var6.j0(28700);
                            kf6Var6.i0(8200);
                            break;
                        case 24:
                            kf6 kf6Var7 = new kf6();
                            eVar2.presentFragment(kf6Var7);
                            kf6Var7.j0(28700);
                            kf6Var7.i0(4112);
                            break;
                        case 25:
                            kf6 kf6Var8 = new kf6();
                            eVar2.presentFragment(kf6Var8);
                            kf6Var8.i0(360928);
                            break;
                        case 26:
                            kf6 kf6Var9 = new kf6();
                            eVar2.presentFragment(kf6Var9);
                            kf6Var9.j0(360928);
                            kf6Var9.i0(32);
                            break;
                        case 27:
                            kf6 kf6Var10 = new kf6();
                            eVar2.presentFragment(kf6Var10);
                            kf6Var10.j0(360928);
                            kf6Var10.i0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new st(1));
                            break;
                        default:
                            kf6 kf6Var11 = new kf6();
                            eVar2.presentFragment(kf6Var11);
                            kf6Var11.j0(360928);
                            kf6Var11.i0(128);
                            break;
                    }
                }
            });
        } else {
            r09Var19 = null;
        }
        if (F(currentAccount, 10)) {
            final byte b97 = 13;
            r09Var20 = new r09(812, ki6.L0(2131746586), ki6.L0(2131743680), R.drawable.msg_settings_premium, new Runnable() { // from class: m09
                @Override // java.lang.Runnable
                public final void run() {
                    byte b122 = b97;
                    e eVar2 = eVar;
                    switch (b122) {
                        case 0:
                            lt8 lt8Var = new lt8(eVar2, 0, false);
                            lt8Var.B0();
                            eVar2.showDialog(lt8Var);
                            break;
                        case 1:
                            lt8 lt8Var2 = new lt8(eVar2, 11, false);
                            lt8Var2.B0();
                            eVar2.showDialog(lt8Var2);
                            break;
                        case 2:
                            lt8 lt8Var3 = new lt8(eVar2, 1, false);
                            lt8Var3.B0();
                            eVar2.showDialog(lt8Var3);
                            break;
                        case 3:
                            lt8 lt8Var4 = new lt8(eVar2, 2, false);
                            lt8Var4.B0();
                            eVar2.showDialog(lt8Var4);
                            break;
                        case 4:
                            lt8 lt8Var5 = new lt8(eVar2, 8, false);
                            lt8Var5.B0();
                            eVar2.showDialog(lt8Var5);
                            break;
                        case 5:
                            lt8 lt8Var6 = new lt8(eVar2, 3, false);
                            lt8Var6.B0();
                            eVar2.showDialog(lt8Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            lt8 lt8Var7 = new lt8(eVar2, 4, false);
                            lt8Var7.B0();
                            eVar2.showDialog(lt8Var7);
                            break;
                        case 8:
                            lt8 lt8Var8 = new lt8(eVar2, 5, false);
                            lt8Var8.B0();
                            eVar2.showDialog(lt8Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            lt8 lt8Var9 = new lt8(eVar2, 9, false);
                            lt8Var9.B0();
                            eVar2.showDialog(lt8Var9);
                            break;
                        case 11:
                            lt8 lt8Var10 = new lt8(eVar2, 6, false);
                            lt8Var10.B0();
                            eVar2.showDialog(lt8Var10);
                            break;
                        case 12:
                            lt8 lt8Var11 = new lt8(eVar2, 7, false);
                            lt8Var11.B0();
                            eVar2.showDialog(lt8Var11);
                            break;
                        case 13:
                            lt8 lt8Var12 = new lt8(eVar2, 10, false);
                            lt8Var12.B0();
                            eVar2.showDialog(lt8Var12);
                            break;
                        case 14:
                            lt8 lt8Var13 = new lt8(eVar2, 12, false);
                            lt8Var13.B0();
                            eVar2.showDialog(lt8Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new kf6());
                            break;
                        case 16:
                            kf6 kf6Var = new kf6();
                            eVar2.presentFragment(kf6Var);
                            kf6Var.i0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new st(0));
                            break;
                        case 18:
                            kf6 kf6Var2 = new kf6();
                            eVar2.presentFragment(kf6Var2);
                            kf6Var2.j0(3);
                            kf6Var2.i0(1);
                            break;
                        case 19:
                            kf6 kf6Var3 = new kf6();
                            eVar2.presentFragment(kf6Var3);
                            kf6Var3.j0(3);
                            kf6Var3.i0(2);
                            break;
                        case 20:
                            kf6 kf6Var4 = new kf6();
                            eVar2.presentFragment(kf6Var4);
                            kf6Var4.i0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            kf6 kf6Var5 = new kf6();
                            eVar2.presentFragment(kf6Var5);
                            kf6Var5.j0(28700);
                            kf6Var5.i0(16388);
                            break;
                        case 23:
                            kf6 kf6Var6 = new kf6();
                            eVar2.presentFragment(kf6Var6);
                            kf6Var6.j0(28700);
                            kf6Var6.i0(8200);
                            break;
                        case 24:
                            kf6 kf6Var7 = new kf6();
                            eVar2.presentFragment(kf6Var7);
                            kf6Var7.j0(28700);
                            kf6Var7.i0(4112);
                            break;
                        case 25:
                            kf6 kf6Var8 = new kf6();
                            eVar2.presentFragment(kf6Var8);
                            kf6Var8.i0(360928);
                            break;
                        case 26:
                            kf6 kf6Var9 = new kf6();
                            eVar2.presentFragment(kf6Var9);
                            kf6Var9.j0(360928);
                            kf6Var9.i0(32);
                            break;
                        case 27:
                            kf6 kf6Var10 = new kf6();
                            eVar2.presentFragment(kf6Var10);
                            kf6Var10.j0(360928);
                            kf6Var10.i0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new st(1));
                            break;
                        default:
                            kf6 kf6Var11 = new kf6();
                            eVar2.presentFragment(kf6Var11);
                            kf6Var11.j0(360928);
                            kf6Var11.i0(128);
                            break;
                    }
                }
            });
        } else {
            r09Var20 = null;
        }
        if (F(currentAccount, 12)) {
            final byte b98 = 14;
            r09Var21 = new r09(813, ki6.L0(2131746570), ki6.L0(2131743680), R.drawable.msg_settings_premium, new Runnable() { // from class: m09
                @Override // java.lang.Runnable
                public final void run() {
                    byte b122 = b98;
                    e eVar2 = eVar;
                    switch (b122) {
                        case 0:
                            lt8 lt8Var = new lt8(eVar2, 0, false);
                            lt8Var.B0();
                            eVar2.showDialog(lt8Var);
                            break;
                        case 1:
                            lt8 lt8Var2 = new lt8(eVar2, 11, false);
                            lt8Var2.B0();
                            eVar2.showDialog(lt8Var2);
                            break;
                        case 2:
                            lt8 lt8Var3 = new lt8(eVar2, 1, false);
                            lt8Var3.B0();
                            eVar2.showDialog(lt8Var3);
                            break;
                        case 3:
                            lt8 lt8Var4 = new lt8(eVar2, 2, false);
                            lt8Var4.B0();
                            eVar2.showDialog(lt8Var4);
                            break;
                        case 4:
                            lt8 lt8Var5 = new lt8(eVar2, 8, false);
                            lt8Var5.B0();
                            eVar2.showDialog(lt8Var5);
                            break;
                        case 5:
                            lt8 lt8Var6 = new lt8(eVar2, 3, false);
                            lt8Var6.B0();
                            eVar2.showDialog(lt8Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            lt8 lt8Var7 = new lt8(eVar2, 4, false);
                            lt8Var7.B0();
                            eVar2.showDialog(lt8Var7);
                            break;
                        case 8:
                            lt8 lt8Var8 = new lt8(eVar2, 5, false);
                            lt8Var8.B0();
                            eVar2.showDialog(lt8Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            lt8 lt8Var9 = new lt8(eVar2, 9, false);
                            lt8Var9.B0();
                            eVar2.showDialog(lt8Var9);
                            break;
                        case 11:
                            lt8 lt8Var10 = new lt8(eVar2, 6, false);
                            lt8Var10.B0();
                            eVar2.showDialog(lt8Var10);
                            break;
                        case 12:
                            lt8 lt8Var11 = new lt8(eVar2, 7, false);
                            lt8Var11.B0();
                            eVar2.showDialog(lt8Var11);
                            break;
                        case 13:
                            lt8 lt8Var12 = new lt8(eVar2, 10, false);
                            lt8Var12.B0();
                            eVar2.showDialog(lt8Var12);
                            break;
                        case 14:
                            lt8 lt8Var13 = new lt8(eVar2, 12, false);
                            lt8Var13.B0();
                            eVar2.showDialog(lt8Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new kf6());
                            break;
                        case 16:
                            kf6 kf6Var = new kf6();
                            eVar2.presentFragment(kf6Var);
                            kf6Var.i0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new st(0));
                            break;
                        case 18:
                            kf6 kf6Var2 = new kf6();
                            eVar2.presentFragment(kf6Var2);
                            kf6Var2.j0(3);
                            kf6Var2.i0(1);
                            break;
                        case 19:
                            kf6 kf6Var3 = new kf6();
                            eVar2.presentFragment(kf6Var3);
                            kf6Var3.j0(3);
                            kf6Var3.i0(2);
                            break;
                        case 20:
                            kf6 kf6Var4 = new kf6();
                            eVar2.presentFragment(kf6Var4);
                            kf6Var4.i0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            kf6 kf6Var5 = new kf6();
                            eVar2.presentFragment(kf6Var5);
                            kf6Var5.j0(28700);
                            kf6Var5.i0(16388);
                            break;
                        case 23:
                            kf6 kf6Var6 = new kf6();
                            eVar2.presentFragment(kf6Var6);
                            kf6Var6.j0(28700);
                            kf6Var6.i0(8200);
                            break;
                        case 24:
                            kf6 kf6Var7 = new kf6();
                            eVar2.presentFragment(kf6Var7);
                            kf6Var7.j0(28700);
                            kf6Var7.i0(4112);
                            break;
                        case 25:
                            kf6 kf6Var8 = new kf6();
                            eVar2.presentFragment(kf6Var8);
                            kf6Var8.i0(360928);
                            break;
                        case 26:
                            kf6 kf6Var9 = new kf6();
                            eVar2.presentFragment(kf6Var9);
                            kf6Var9.j0(360928);
                            kf6Var9.i0(32);
                            break;
                        case 27:
                            kf6 kf6Var10 = new kf6();
                            eVar2.presentFragment(kf6Var10);
                            kf6Var10.j0(360928);
                            kf6Var10.i0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new st(1));
                            break;
                        default:
                            kf6 kf6Var11 = new kf6();
                            eVar2.presentFragment(kf6Var11);
                            kf6Var11.j0(360928);
                            kf6Var11.i0(128);
                            break;
                    }
                }
            });
        } else {
            r09Var21 = null;
        }
        final byte b99 = 15;
        r09 r09Var134 = new r09(900, ki6.L0(2131746632), null, R.drawable.msg2_battery, new Runnable() { // from class: m09
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b99;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        lt8 lt8Var = new lt8(eVar2, 0, false);
                        lt8Var.B0();
                        eVar2.showDialog(lt8Var);
                        break;
                    case 1:
                        lt8 lt8Var2 = new lt8(eVar2, 11, false);
                        lt8Var2.B0();
                        eVar2.showDialog(lt8Var2);
                        break;
                    case 2:
                        lt8 lt8Var3 = new lt8(eVar2, 1, false);
                        lt8Var3.B0();
                        eVar2.showDialog(lt8Var3);
                        break;
                    case 3:
                        lt8 lt8Var4 = new lt8(eVar2, 2, false);
                        lt8Var4.B0();
                        eVar2.showDialog(lt8Var4);
                        break;
                    case 4:
                        lt8 lt8Var5 = new lt8(eVar2, 8, false);
                        lt8Var5.B0();
                        eVar2.showDialog(lt8Var5);
                        break;
                    case 5:
                        lt8 lt8Var6 = new lt8(eVar2, 3, false);
                        lt8Var6.B0();
                        eVar2.showDialog(lt8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        lt8 lt8Var7 = new lt8(eVar2, 4, false);
                        lt8Var7.B0();
                        eVar2.showDialog(lt8Var7);
                        break;
                    case 8:
                        lt8 lt8Var8 = new lt8(eVar2, 5, false);
                        lt8Var8.B0();
                        eVar2.showDialog(lt8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        lt8 lt8Var9 = new lt8(eVar2, 9, false);
                        lt8Var9.B0();
                        eVar2.showDialog(lt8Var9);
                        break;
                    case 11:
                        lt8 lt8Var10 = new lt8(eVar2, 6, false);
                        lt8Var10.B0();
                        eVar2.showDialog(lt8Var10);
                        break;
                    case 12:
                        lt8 lt8Var11 = new lt8(eVar2, 7, false);
                        lt8Var11.B0();
                        eVar2.showDialog(lt8Var11);
                        break;
                    case 13:
                        lt8 lt8Var12 = new lt8(eVar2, 10, false);
                        lt8Var12.B0();
                        eVar2.showDialog(lt8Var12);
                        break;
                    case 14:
                        lt8 lt8Var13 = new lt8(eVar2, 12, false);
                        lt8Var13.B0();
                        eVar2.showDialog(lt8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new kf6());
                        break;
                    case 16:
                        kf6 kf6Var = new kf6();
                        eVar2.presentFragment(kf6Var);
                        kf6Var.i0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new st(0));
                        break;
                    case 18:
                        kf6 kf6Var2 = new kf6();
                        eVar2.presentFragment(kf6Var2);
                        kf6Var2.j0(3);
                        kf6Var2.i0(1);
                        break;
                    case 19:
                        kf6 kf6Var3 = new kf6();
                        eVar2.presentFragment(kf6Var3);
                        kf6Var3.j0(3);
                        kf6Var3.i0(2);
                        break;
                    case 20:
                        kf6 kf6Var4 = new kf6();
                        eVar2.presentFragment(kf6Var4);
                        kf6Var4.i0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        kf6 kf6Var5 = new kf6();
                        eVar2.presentFragment(kf6Var5);
                        kf6Var5.j0(28700);
                        kf6Var5.i0(16388);
                        break;
                    case 23:
                        kf6 kf6Var6 = new kf6();
                        eVar2.presentFragment(kf6Var6);
                        kf6Var6.j0(28700);
                        kf6Var6.i0(8200);
                        break;
                    case 24:
                        kf6 kf6Var7 = new kf6();
                        eVar2.presentFragment(kf6Var7);
                        kf6Var7.j0(28700);
                        kf6Var7.i0(4112);
                        break;
                    case 25:
                        kf6 kf6Var8 = new kf6();
                        eVar2.presentFragment(kf6Var8);
                        kf6Var8.i0(360928);
                        break;
                    case 26:
                        kf6 kf6Var9 = new kf6();
                        eVar2.presentFragment(kf6Var9);
                        kf6Var9.j0(360928);
                        kf6Var9.i0(32);
                        break;
                    case 27:
                        kf6 kf6Var10 = new kf6();
                        eVar2.presentFragment(kf6Var10);
                        kf6Var10.j0(360928);
                        kf6Var10.i0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new st(1));
                        break;
                    default:
                        kf6 kf6Var11 = new kf6();
                        eVar2.presentFragment(kf6Var11);
                        kf6Var11.j0(360928);
                        kf6Var11.i0(128);
                        break;
                }
            }
        });
        r09Var134.h = "tg://settings/power-saving";
        final byte b100 = 16;
        r09 r09Var135 = new r09(901, ki6.L0(2131748489), ki6.L0(2131746632), R.drawable.msg2_battery, new Runnable() { // from class: m09
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b100;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        lt8 lt8Var = new lt8(eVar2, 0, false);
                        lt8Var.B0();
                        eVar2.showDialog(lt8Var);
                        break;
                    case 1:
                        lt8 lt8Var2 = new lt8(eVar2, 11, false);
                        lt8Var2.B0();
                        eVar2.showDialog(lt8Var2);
                        break;
                    case 2:
                        lt8 lt8Var3 = new lt8(eVar2, 1, false);
                        lt8Var3.B0();
                        eVar2.showDialog(lt8Var3);
                        break;
                    case 3:
                        lt8 lt8Var4 = new lt8(eVar2, 2, false);
                        lt8Var4.B0();
                        eVar2.showDialog(lt8Var4);
                        break;
                    case 4:
                        lt8 lt8Var5 = new lt8(eVar2, 8, false);
                        lt8Var5.B0();
                        eVar2.showDialog(lt8Var5);
                        break;
                    case 5:
                        lt8 lt8Var6 = new lt8(eVar2, 3, false);
                        lt8Var6.B0();
                        eVar2.showDialog(lt8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        lt8 lt8Var7 = new lt8(eVar2, 4, false);
                        lt8Var7.B0();
                        eVar2.showDialog(lt8Var7);
                        break;
                    case 8:
                        lt8 lt8Var8 = new lt8(eVar2, 5, false);
                        lt8Var8.B0();
                        eVar2.showDialog(lt8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        lt8 lt8Var9 = new lt8(eVar2, 9, false);
                        lt8Var9.B0();
                        eVar2.showDialog(lt8Var9);
                        break;
                    case 11:
                        lt8 lt8Var10 = new lt8(eVar2, 6, false);
                        lt8Var10.B0();
                        eVar2.showDialog(lt8Var10);
                        break;
                    case 12:
                        lt8 lt8Var11 = new lt8(eVar2, 7, false);
                        lt8Var11.B0();
                        eVar2.showDialog(lt8Var11);
                        break;
                    case 13:
                        lt8 lt8Var12 = new lt8(eVar2, 10, false);
                        lt8Var12.B0();
                        eVar2.showDialog(lt8Var12);
                        break;
                    case 14:
                        lt8 lt8Var13 = new lt8(eVar2, 12, false);
                        lt8Var13.B0();
                        eVar2.showDialog(lt8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new kf6());
                        break;
                    case 16:
                        kf6 kf6Var = new kf6();
                        eVar2.presentFragment(kf6Var);
                        kf6Var.i0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new st(0));
                        break;
                    case 18:
                        kf6 kf6Var2 = new kf6();
                        eVar2.presentFragment(kf6Var2);
                        kf6Var2.j0(3);
                        kf6Var2.i0(1);
                        break;
                    case 19:
                        kf6 kf6Var3 = new kf6();
                        eVar2.presentFragment(kf6Var3);
                        kf6Var3.j0(3);
                        kf6Var3.i0(2);
                        break;
                    case 20:
                        kf6 kf6Var4 = new kf6();
                        eVar2.presentFragment(kf6Var4);
                        kf6Var4.i0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        kf6 kf6Var5 = new kf6();
                        eVar2.presentFragment(kf6Var5);
                        kf6Var5.j0(28700);
                        kf6Var5.i0(16388);
                        break;
                    case 23:
                        kf6 kf6Var6 = new kf6();
                        eVar2.presentFragment(kf6Var6);
                        kf6Var6.j0(28700);
                        kf6Var6.i0(8200);
                        break;
                    case 24:
                        kf6 kf6Var7 = new kf6();
                        eVar2.presentFragment(kf6Var7);
                        kf6Var7.j0(28700);
                        kf6Var7.i0(4112);
                        break;
                    case 25:
                        kf6 kf6Var8 = new kf6();
                        eVar2.presentFragment(kf6Var8);
                        kf6Var8.i0(360928);
                        break;
                    case 26:
                        kf6 kf6Var9 = new kf6();
                        eVar2.presentFragment(kf6Var9);
                        kf6Var9.j0(360928);
                        kf6Var9.i0(32);
                        break;
                    case 27:
                        kf6 kf6Var10 = new kf6();
                        eVar2.presentFragment(kf6Var10);
                        kf6Var10.j0(360928);
                        kf6Var10.i0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new st(1));
                        break;
                    default:
                        kf6 kf6Var11 = new kf6();
                        eVar2.presentFragment(kf6Var11);
                        kf6Var11.j0(360928);
                        kf6Var11.i0(128);
                        break;
                }
            }
        });
        r09Var135.h = "tg://settings/power-saving/stickers";
        final byte b101 = 18;
        r09 r09Var136 = new r09(902, ki6.L0(2131748501), null, ki6.L0(2131746632), ki6.L0(2131748489), R.drawable.msg2_battery, new Runnable() { // from class: m09
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b101;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        lt8 lt8Var = new lt8(eVar2, 0, false);
                        lt8Var.B0();
                        eVar2.showDialog(lt8Var);
                        break;
                    case 1:
                        lt8 lt8Var2 = new lt8(eVar2, 11, false);
                        lt8Var2.B0();
                        eVar2.showDialog(lt8Var2);
                        break;
                    case 2:
                        lt8 lt8Var3 = new lt8(eVar2, 1, false);
                        lt8Var3.B0();
                        eVar2.showDialog(lt8Var3);
                        break;
                    case 3:
                        lt8 lt8Var4 = new lt8(eVar2, 2, false);
                        lt8Var4.B0();
                        eVar2.showDialog(lt8Var4);
                        break;
                    case 4:
                        lt8 lt8Var5 = new lt8(eVar2, 8, false);
                        lt8Var5.B0();
                        eVar2.showDialog(lt8Var5);
                        break;
                    case 5:
                        lt8 lt8Var6 = new lt8(eVar2, 3, false);
                        lt8Var6.B0();
                        eVar2.showDialog(lt8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        lt8 lt8Var7 = new lt8(eVar2, 4, false);
                        lt8Var7.B0();
                        eVar2.showDialog(lt8Var7);
                        break;
                    case 8:
                        lt8 lt8Var8 = new lt8(eVar2, 5, false);
                        lt8Var8.B0();
                        eVar2.showDialog(lt8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        lt8 lt8Var9 = new lt8(eVar2, 9, false);
                        lt8Var9.B0();
                        eVar2.showDialog(lt8Var9);
                        break;
                    case 11:
                        lt8 lt8Var10 = new lt8(eVar2, 6, false);
                        lt8Var10.B0();
                        eVar2.showDialog(lt8Var10);
                        break;
                    case 12:
                        lt8 lt8Var11 = new lt8(eVar2, 7, false);
                        lt8Var11.B0();
                        eVar2.showDialog(lt8Var11);
                        break;
                    case 13:
                        lt8 lt8Var12 = new lt8(eVar2, 10, false);
                        lt8Var12.B0();
                        eVar2.showDialog(lt8Var12);
                        break;
                    case 14:
                        lt8 lt8Var13 = new lt8(eVar2, 12, false);
                        lt8Var13.B0();
                        eVar2.showDialog(lt8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new kf6());
                        break;
                    case 16:
                        kf6 kf6Var = new kf6();
                        eVar2.presentFragment(kf6Var);
                        kf6Var.i0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new st(0));
                        break;
                    case 18:
                        kf6 kf6Var2 = new kf6();
                        eVar2.presentFragment(kf6Var2);
                        kf6Var2.j0(3);
                        kf6Var2.i0(1);
                        break;
                    case 19:
                        kf6 kf6Var3 = new kf6();
                        eVar2.presentFragment(kf6Var3);
                        kf6Var3.j0(3);
                        kf6Var3.i0(2);
                        break;
                    case 20:
                        kf6 kf6Var4 = new kf6();
                        eVar2.presentFragment(kf6Var4);
                        kf6Var4.i0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        kf6 kf6Var5 = new kf6();
                        eVar2.presentFragment(kf6Var5);
                        kf6Var5.j0(28700);
                        kf6Var5.i0(16388);
                        break;
                    case 23:
                        kf6 kf6Var6 = new kf6();
                        eVar2.presentFragment(kf6Var6);
                        kf6Var6.j0(28700);
                        kf6Var6.i0(8200);
                        break;
                    case 24:
                        kf6 kf6Var7 = new kf6();
                        eVar2.presentFragment(kf6Var7);
                        kf6Var7.j0(28700);
                        kf6Var7.i0(4112);
                        break;
                    case 25:
                        kf6 kf6Var8 = new kf6();
                        eVar2.presentFragment(kf6Var8);
                        kf6Var8.i0(360928);
                        break;
                    case 26:
                        kf6 kf6Var9 = new kf6();
                        eVar2.presentFragment(kf6Var9);
                        kf6Var9.j0(360928);
                        kf6Var9.i0(32);
                        break;
                    case 27:
                        kf6 kf6Var10 = new kf6();
                        eVar2.presentFragment(kf6Var10);
                        kf6Var10.j0(360928);
                        kf6Var10.i0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new st(1));
                        break;
                    default:
                        kf6 kf6Var11 = new kf6();
                        eVar2.presentFragment(kf6Var11);
                        kf6Var11.j0(360928);
                        kf6Var11.i0(128);
                        break;
                }
            }
        });
        final byte b102 = 19;
        r09 r09Var137 = new r09(903, ki6.L0(2131748503), null, ki6.L0(2131746632), ki6.L0(2131748489), R.drawable.msg2_battery, new Runnable() { // from class: m09
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b102;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        lt8 lt8Var = new lt8(eVar2, 0, false);
                        lt8Var.B0();
                        eVar2.showDialog(lt8Var);
                        break;
                    case 1:
                        lt8 lt8Var2 = new lt8(eVar2, 11, false);
                        lt8Var2.B0();
                        eVar2.showDialog(lt8Var2);
                        break;
                    case 2:
                        lt8 lt8Var3 = new lt8(eVar2, 1, false);
                        lt8Var3.B0();
                        eVar2.showDialog(lt8Var3);
                        break;
                    case 3:
                        lt8 lt8Var4 = new lt8(eVar2, 2, false);
                        lt8Var4.B0();
                        eVar2.showDialog(lt8Var4);
                        break;
                    case 4:
                        lt8 lt8Var5 = new lt8(eVar2, 8, false);
                        lt8Var5.B0();
                        eVar2.showDialog(lt8Var5);
                        break;
                    case 5:
                        lt8 lt8Var6 = new lt8(eVar2, 3, false);
                        lt8Var6.B0();
                        eVar2.showDialog(lt8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        lt8 lt8Var7 = new lt8(eVar2, 4, false);
                        lt8Var7.B0();
                        eVar2.showDialog(lt8Var7);
                        break;
                    case 8:
                        lt8 lt8Var8 = new lt8(eVar2, 5, false);
                        lt8Var8.B0();
                        eVar2.showDialog(lt8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        lt8 lt8Var9 = new lt8(eVar2, 9, false);
                        lt8Var9.B0();
                        eVar2.showDialog(lt8Var9);
                        break;
                    case 11:
                        lt8 lt8Var10 = new lt8(eVar2, 6, false);
                        lt8Var10.B0();
                        eVar2.showDialog(lt8Var10);
                        break;
                    case 12:
                        lt8 lt8Var11 = new lt8(eVar2, 7, false);
                        lt8Var11.B0();
                        eVar2.showDialog(lt8Var11);
                        break;
                    case 13:
                        lt8 lt8Var12 = new lt8(eVar2, 10, false);
                        lt8Var12.B0();
                        eVar2.showDialog(lt8Var12);
                        break;
                    case 14:
                        lt8 lt8Var13 = new lt8(eVar2, 12, false);
                        lt8Var13.B0();
                        eVar2.showDialog(lt8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new kf6());
                        break;
                    case 16:
                        kf6 kf6Var = new kf6();
                        eVar2.presentFragment(kf6Var);
                        kf6Var.i0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new st(0));
                        break;
                    case 18:
                        kf6 kf6Var2 = new kf6();
                        eVar2.presentFragment(kf6Var2);
                        kf6Var2.j0(3);
                        kf6Var2.i0(1);
                        break;
                    case 19:
                        kf6 kf6Var3 = new kf6();
                        eVar2.presentFragment(kf6Var3);
                        kf6Var3.j0(3);
                        kf6Var3.i0(2);
                        break;
                    case 20:
                        kf6 kf6Var4 = new kf6();
                        eVar2.presentFragment(kf6Var4);
                        kf6Var4.i0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        kf6 kf6Var5 = new kf6();
                        eVar2.presentFragment(kf6Var5);
                        kf6Var5.j0(28700);
                        kf6Var5.i0(16388);
                        break;
                    case 23:
                        kf6 kf6Var6 = new kf6();
                        eVar2.presentFragment(kf6Var6);
                        kf6Var6.j0(28700);
                        kf6Var6.i0(8200);
                        break;
                    case 24:
                        kf6 kf6Var7 = new kf6();
                        eVar2.presentFragment(kf6Var7);
                        kf6Var7.j0(28700);
                        kf6Var7.i0(4112);
                        break;
                    case 25:
                        kf6 kf6Var8 = new kf6();
                        eVar2.presentFragment(kf6Var8);
                        kf6Var8.i0(360928);
                        break;
                    case 26:
                        kf6 kf6Var9 = new kf6();
                        eVar2.presentFragment(kf6Var9);
                        kf6Var9.j0(360928);
                        kf6Var9.i0(32);
                        break;
                    case 27:
                        kf6 kf6Var10 = new kf6();
                        eVar2.presentFragment(kf6Var10);
                        kf6Var10.j0(360928);
                        kf6Var10.i0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new st(1));
                        break;
                    default:
                        kf6 kf6Var11 = new kf6();
                        eVar2.presentFragment(kf6Var11);
                        kf6Var11.j0(360928);
                        kf6Var11.i0(128);
                        break;
                }
            }
        });
        final byte b103 = 20;
        r09 r09Var138 = new r09(904, ki6.L0(2131748494), ki6.L0(2131746632), R.drawable.msg2_battery, new Runnable() { // from class: m09
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b103;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        lt8 lt8Var = new lt8(eVar2, 0, false);
                        lt8Var.B0();
                        eVar2.showDialog(lt8Var);
                        break;
                    case 1:
                        lt8 lt8Var2 = new lt8(eVar2, 11, false);
                        lt8Var2.B0();
                        eVar2.showDialog(lt8Var2);
                        break;
                    case 2:
                        lt8 lt8Var3 = new lt8(eVar2, 1, false);
                        lt8Var3.B0();
                        eVar2.showDialog(lt8Var3);
                        break;
                    case 3:
                        lt8 lt8Var4 = new lt8(eVar2, 2, false);
                        lt8Var4.B0();
                        eVar2.showDialog(lt8Var4);
                        break;
                    case 4:
                        lt8 lt8Var5 = new lt8(eVar2, 8, false);
                        lt8Var5.B0();
                        eVar2.showDialog(lt8Var5);
                        break;
                    case 5:
                        lt8 lt8Var6 = new lt8(eVar2, 3, false);
                        lt8Var6.B0();
                        eVar2.showDialog(lt8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        lt8 lt8Var7 = new lt8(eVar2, 4, false);
                        lt8Var7.B0();
                        eVar2.showDialog(lt8Var7);
                        break;
                    case 8:
                        lt8 lt8Var8 = new lt8(eVar2, 5, false);
                        lt8Var8.B0();
                        eVar2.showDialog(lt8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        lt8 lt8Var9 = new lt8(eVar2, 9, false);
                        lt8Var9.B0();
                        eVar2.showDialog(lt8Var9);
                        break;
                    case 11:
                        lt8 lt8Var10 = new lt8(eVar2, 6, false);
                        lt8Var10.B0();
                        eVar2.showDialog(lt8Var10);
                        break;
                    case 12:
                        lt8 lt8Var11 = new lt8(eVar2, 7, false);
                        lt8Var11.B0();
                        eVar2.showDialog(lt8Var11);
                        break;
                    case 13:
                        lt8 lt8Var12 = new lt8(eVar2, 10, false);
                        lt8Var12.B0();
                        eVar2.showDialog(lt8Var12);
                        break;
                    case 14:
                        lt8 lt8Var13 = new lt8(eVar2, 12, false);
                        lt8Var13.B0();
                        eVar2.showDialog(lt8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new kf6());
                        break;
                    case 16:
                        kf6 kf6Var = new kf6();
                        eVar2.presentFragment(kf6Var);
                        kf6Var.i0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new st(0));
                        break;
                    case 18:
                        kf6 kf6Var2 = new kf6();
                        eVar2.presentFragment(kf6Var2);
                        kf6Var2.j0(3);
                        kf6Var2.i0(1);
                        break;
                    case 19:
                        kf6 kf6Var3 = new kf6();
                        eVar2.presentFragment(kf6Var3);
                        kf6Var3.j0(3);
                        kf6Var3.i0(2);
                        break;
                    case 20:
                        kf6 kf6Var4 = new kf6();
                        eVar2.presentFragment(kf6Var4);
                        kf6Var4.i0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        kf6 kf6Var5 = new kf6();
                        eVar2.presentFragment(kf6Var5);
                        kf6Var5.j0(28700);
                        kf6Var5.i0(16388);
                        break;
                    case 23:
                        kf6 kf6Var6 = new kf6();
                        eVar2.presentFragment(kf6Var6);
                        kf6Var6.j0(28700);
                        kf6Var6.i0(8200);
                        break;
                    case 24:
                        kf6 kf6Var7 = new kf6();
                        eVar2.presentFragment(kf6Var7);
                        kf6Var7.j0(28700);
                        kf6Var7.i0(4112);
                        break;
                    case 25:
                        kf6 kf6Var8 = new kf6();
                        eVar2.presentFragment(kf6Var8);
                        kf6Var8.i0(360928);
                        break;
                    case 26:
                        kf6 kf6Var9 = new kf6();
                        eVar2.presentFragment(kf6Var9);
                        kf6Var9.j0(360928);
                        kf6Var9.i0(32);
                        break;
                    case 27:
                        kf6 kf6Var10 = new kf6();
                        eVar2.presentFragment(kf6Var10);
                        kf6Var10.j0(360928);
                        kf6Var10.i0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new st(1));
                        break;
                    default:
                        kf6 kf6Var11 = new kf6();
                        eVar2.presentFragment(kf6Var11);
                        kf6Var11.j0(360928);
                        kf6Var11.i0(128);
                        break;
                }
            }
        });
        r09Var138.h = "tg://settings/power-saving/emoji";
        final byte b104 = 22;
        r09 r09Var139 = new r09(905, ki6.L0(2131748501), null, ki6.L0(2131746632), ki6.L0(2131748494), R.drawable.msg2_battery, new Runnable() { // from class: m09
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b104;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        lt8 lt8Var = new lt8(eVar2, 0, false);
                        lt8Var.B0();
                        eVar2.showDialog(lt8Var);
                        break;
                    case 1:
                        lt8 lt8Var2 = new lt8(eVar2, 11, false);
                        lt8Var2.B0();
                        eVar2.showDialog(lt8Var2);
                        break;
                    case 2:
                        lt8 lt8Var3 = new lt8(eVar2, 1, false);
                        lt8Var3.B0();
                        eVar2.showDialog(lt8Var3);
                        break;
                    case 3:
                        lt8 lt8Var4 = new lt8(eVar2, 2, false);
                        lt8Var4.B0();
                        eVar2.showDialog(lt8Var4);
                        break;
                    case 4:
                        lt8 lt8Var5 = new lt8(eVar2, 8, false);
                        lt8Var5.B0();
                        eVar2.showDialog(lt8Var5);
                        break;
                    case 5:
                        lt8 lt8Var6 = new lt8(eVar2, 3, false);
                        lt8Var6.B0();
                        eVar2.showDialog(lt8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        lt8 lt8Var7 = new lt8(eVar2, 4, false);
                        lt8Var7.B0();
                        eVar2.showDialog(lt8Var7);
                        break;
                    case 8:
                        lt8 lt8Var8 = new lt8(eVar2, 5, false);
                        lt8Var8.B0();
                        eVar2.showDialog(lt8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        lt8 lt8Var9 = new lt8(eVar2, 9, false);
                        lt8Var9.B0();
                        eVar2.showDialog(lt8Var9);
                        break;
                    case 11:
                        lt8 lt8Var10 = new lt8(eVar2, 6, false);
                        lt8Var10.B0();
                        eVar2.showDialog(lt8Var10);
                        break;
                    case 12:
                        lt8 lt8Var11 = new lt8(eVar2, 7, false);
                        lt8Var11.B0();
                        eVar2.showDialog(lt8Var11);
                        break;
                    case 13:
                        lt8 lt8Var12 = new lt8(eVar2, 10, false);
                        lt8Var12.B0();
                        eVar2.showDialog(lt8Var12);
                        break;
                    case 14:
                        lt8 lt8Var13 = new lt8(eVar2, 12, false);
                        lt8Var13.B0();
                        eVar2.showDialog(lt8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new kf6());
                        break;
                    case 16:
                        kf6 kf6Var = new kf6();
                        eVar2.presentFragment(kf6Var);
                        kf6Var.i0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new st(0));
                        break;
                    case 18:
                        kf6 kf6Var2 = new kf6();
                        eVar2.presentFragment(kf6Var2);
                        kf6Var2.j0(3);
                        kf6Var2.i0(1);
                        break;
                    case 19:
                        kf6 kf6Var3 = new kf6();
                        eVar2.presentFragment(kf6Var3);
                        kf6Var3.j0(3);
                        kf6Var3.i0(2);
                        break;
                    case 20:
                        kf6 kf6Var4 = new kf6();
                        eVar2.presentFragment(kf6Var4);
                        kf6Var4.i0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        kf6 kf6Var5 = new kf6();
                        eVar2.presentFragment(kf6Var5);
                        kf6Var5.j0(28700);
                        kf6Var5.i0(16388);
                        break;
                    case 23:
                        kf6 kf6Var6 = new kf6();
                        eVar2.presentFragment(kf6Var6);
                        kf6Var6.j0(28700);
                        kf6Var6.i0(8200);
                        break;
                    case 24:
                        kf6 kf6Var7 = new kf6();
                        eVar2.presentFragment(kf6Var7);
                        kf6Var7.j0(28700);
                        kf6Var7.i0(4112);
                        break;
                    case 25:
                        kf6 kf6Var8 = new kf6();
                        eVar2.presentFragment(kf6Var8);
                        kf6Var8.i0(360928);
                        break;
                    case 26:
                        kf6 kf6Var9 = new kf6();
                        eVar2.presentFragment(kf6Var9);
                        kf6Var9.j0(360928);
                        kf6Var9.i0(32);
                        break;
                    case 27:
                        kf6 kf6Var10 = new kf6();
                        eVar2.presentFragment(kf6Var10);
                        kf6Var10.j0(360928);
                        kf6Var10.i0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new st(1));
                        break;
                    default:
                        kf6 kf6Var11 = new kf6();
                        eVar2.presentFragment(kf6Var11);
                        kf6Var11.j0(360928);
                        kf6Var11.i0(128);
                        break;
                }
            }
        });
        final byte b105 = 23;
        r09 r09Var140 = new r09(906, ki6.L0(2131748500), null, ki6.L0(2131746632), ki6.L0(2131748494), R.drawable.msg2_battery, new Runnable() { // from class: m09
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b105;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        lt8 lt8Var = new lt8(eVar2, 0, false);
                        lt8Var.B0();
                        eVar2.showDialog(lt8Var);
                        break;
                    case 1:
                        lt8 lt8Var2 = new lt8(eVar2, 11, false);
                        lt8Var2.B0();
                        eVar2.showDialog(lt8Var2);
                        break;
                    case 2:
                        lt8 lt8Var3 = new lt8(eVar2, 1, false);
                        lt8Var3.B0();
                        eVar2.showDialog(lt8Var3);
                        break;
                    case 3:
                        lt8 lt8Var4 = new lt8(eVar2, 2, false);
                        lt8Var4.B0();
                        eVar2.showDialog(lt8Var4);
                        break;
                    case 4:
                        lt8 lt8Var5 = new lt8(eVar2, 8, false);
                        lt8Var5.B0();
                        eVar2.showDialog(lt8Var5);
                        break;
                    case 5:
                        lt8 lt8Var6 = new lt8(eVar2, 3, false);
                        lt8Var6.B0();
                        eVar2.showDialog(lt8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        lt8 lt8Var7 = new lt8(eVar2, 4, false);
                        lt8Var7.B0();
                        eVar2.showDialog(lt8Var7);
                        break;
                    case 8:
                        lt8 lt8Var8 = new lt8(eVar2, 5, false);
                        lt8Var8.B0();
                        eVar2.showDialog(lt8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        lt8 lt8Var9 = new lt8(eVar2, 9, false);
                        lt8Var9.B0();
                        eVar2.showDialog(lt8Var9);
                        break;
                    case 11:
                        lt8 lt8Var10 = new lt8(eVar2, 6, false);
                        lt8Var10.B0();
                        eVar2.showDialog(lt8Var10);
                        break;
                    case 12:
                        lt8 lt8Var11 = new lt8(eVar2, 7, false);
                        lt8Var11.B0();
                        eVar2.showDialog(lt8Var11);
                        break;
                    case 13:
                        lt8 lt8Var12 = new lt8(eVar2, 10, false);
                        lt8Var12.B0();
                        eVar2.showDialog(lt8Var12);
                        break;
                    case 14:
                        lt8 lt8Var13 = new lt8(eVar2, 12, false);
                        lt8Var13.B0();
                        eVar2.showDialog(lt8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new kf6());
                        break;
                    case 16:
                        kf6 kf6Var = new kf6();
                        eVar2.presentFragment(kf6Var);
                        kf6Var.i0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new st(0));
                        break;
                    case 18:
                        kf6 kf6Var2 = new kf6();
                        eVar2.presentFragment(kf6Var2);
                        kf6Var2.j0(3);
                        kf6Var2.i0(1);
                        break;
                    case 19:
                        kf6 kf6Var3 = new kf6();
                        eVar2.presentFragment(kf6Var3);
                        kf6Var3.j0(3);
                        kf6Var3.i0(2);
                        break;
                    case 20:
                        kf6 kf6Var4 = new kf6();
                        eVar2.presentFragment(kf6Var4);
                        kf6Var4.i0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        kf6 kf6Var5 = new kf6();
                        eVar2.presentFragment(kf6Var5);
                        kf6Var5.j0(28700);
                        kf6Var5.i0(16388);
                        break;
                    case 23:
                        kf6 kf6Var6 = new kf6();
                        eVar2.presentFragment(kf6Var6);
                        kf6Var6.j0(28700);
                        kf6Var6.i0(8200);
                        break;
                    case 24:
                        kf6 kf6Var7 = new kf6();
                        eVar2.presentFragment(kf6Var7);
                        kf6Var7.j0(28700);
                        kf6Var7.i0(4112);
                        break;
                    case 25:
                        kf6 kf6Var8 = new kf6();
                        eVar2.presentFragment(kf6Var8);
                        kf6Var8.i0(360928);
                        break;
                    case 26:
                        kf6 kf6Var9 = new kf6();
                        eVar2.presentFragment(kf6Var9);
                        kf6Var9.j0(360928);
                        kf6Var9.i0(32);
                        break;
                    case 27:
                        kf6 kf6Var10 = new kf6();
                        eVar2.presentFragment(kf6Var10);
                        kf6Var10.j0(360928);
                        kf6Var10.i0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new st(1));
                        break;
                    default:
                        kf6 kf6Var11 = new kf6();
                        eVar2.presentFragment(kf6Var11);
                        kf6Var11.j0(360928);
                        kf6Var11.i0(128);
                        break;
                }
            }
        });
        final byte b106 = 24;
        r09 r09Var141 = new r09(907, ki6.L0(2131748503), null, ki6.L0(2131746632), ki6.L0(2131748494), R.drawable.msg2_battery, new Runnable() { // from class: m09
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b106;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        lt8 lt8Var = new lt8(eVar2, 0, false);
                        lt8Var.B0();
                        eVar2.showDialog(lt8Var);
                        break;
                    case 1:
                        lt8 lt8Var2 = new lt8(eVar2, 11, false);
                        lt8Var2.B0();
                        eVar2.showDialog(lt8Var2);
                        break;
                    case 2:
                        lt8 lt8Var3 = new lt8(eVar2, 1, false);
                        lt8Var3.B0();
                        eVar2.showDialog(lt8Var3);
                        break;
                    case 3:
                        lt8 lt8Var4 = new lt8(eVar2, 2, false);
                        lt8Var4.B0();
                        eVar2.showDialog(lt8Var4);
                        break;
                    case 4:
                        lt8 lt8Var5 = new lt8(eVar2, 8, false);
                        lt8Var5.B0();
                        eVar2.showDialog(lt8Var5);
                        break;
                    case 5:
                        lt8 lt8Var6 = new lt8(eVar2, 3, false);
                        lt8Var6.B0();
                        eVar2.showDialog(lt8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        lt8 lt8Var7 = new lt8(eVar2, 4, false);
                        lt8Var7.B0();
                        eVar2.showDialog(lt8Var7);
                        break;
                    case 8:
                        lt8 lt8Var8 = new lt8(eVar2, 5, false);
                        lt8Var8.B0();
                        eVar2.showDialog(lt8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        lt8 lt8Var9 = new lt8(eVar2, 9, false);
                        lt8Var9.B0();
                        eVar2.showDialog(lt8Var9);
                        break;
                    case 11:
                        lt8 lt8Var10 = new lt8(eVar2, 6, false);
                        lt8Var10.B0();
                        eVar2.showDialog(lt8Var10);
                        break;
                    case 12:
                        lt8 lt8Var11 = new lt8(eVar2, 7, false);
                        lt8Var11.B0();
                        eVar2.showDialog(lt8Var11);
                        break;
                    case 13:
                        lt8 lt8Var12 = new lt8(eVar2, 10, false);
                        lt8Var12.B0();
                        eVar2.showDialog(lt8Var12);
                        break;
                    case 14:
                        lt8 lt8Var13 = new lt8(eVar2, 12, false);
                        lt8Var13.B0();
                        eVar2.showDialog(lt8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new kf6());
                        break;
                    case 16:
                        kf6 kf6Var = new kf6();
                        eVar2.presentFragment(kf6Var);
                        kf6Var.i0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new st(0));
                        break;
                    case 18:
                        kf6 kf6Var2 = new kf6();
                        eVar2.presentFragment(kf6Var2);
                        kf6Var2.j0(3);
                        kf6Var2.i0(1);
                        break;
                    case 19:
                        kf6 kf6Var3 = new kf6();
                        eVar2.presentFragment(kf6Var3);
                        kf6Var3.j0(3);
                        kf6Var3.i0(2);
                        break;
                    case 20:
                        kf6 kf6Var4 = new kf6();
                        eVar2.presentFragment(kf6Var4);
                        kf6Var4.i0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        kf6 kf6Var5 = new kf6();
                        eVar2.presentFragment(kf6Var5);
                        kf6Var5.j0(28700);
                        kf6Var5.i0(16388);
                        break;
                    case 23:
                        kf6 kf6Var6 = new kf6();
                        eVar2.presentFragment(kf6Var6);
                        kf6Var6.j0(28700);
                        kf6Var6.i0(8200);
                        break;
                    case 24:
                        kf6 kf6Var7 = new kf6();
                        eVar2.presentFragment(kf6Var7);
                        kf6Var7.j0(28700);
                        kf6Var7.i0(4112);
                        break;
                    case 25:
                        kf6 kf6Var8 = new kf6();
                        eVar2.presentFragment(kf6Var8);
                        kf6Var8.i0(360928);
                        break;
                    case 26:
                        kf6 kf6Var9 = new kf6();
                        eVar2.presentFragment(kf6Var9);
                        kf6Var9.j0(360928);
                        kf6Var9.i0(32);
                        break;
                    case 27:
                        kf6 kf6Var10 = new kf6();
                        eVar2.presentFragment(kf6Var10);
                        kf6Var10.j0(360928);
                        kf6Var10.i0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new st(1));
                        break;
                    default:
                        kf6 kf6Var11 = new kf6();
                        eVar2.presentFragment(kf6Var11);
                        kf6Var11.j0(360928);
                        kf6Var11.i0(128);
                        break;
                }
            }
        });
        final byte b107 = 25;
        r09 r09Var142 = new r09(908, ki6.L0(2131748495), ki6.L0(2131746632), R.drawable.msg2_battery, new Runnable() { // from class: m09
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b107;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        lt8 lt8Var = new lt8(eVar2, 0, false);
                        lt8Var.B0();
                        eVar2.showDialog(lt8Var);
                        break;
                    case 1:
                        lt8 lt8Var2 = new lt8(eVar2, 11, false);
                        lt8Var2.B0();
                        eVar2.showDialog(lt8Var2);
                        break;
                    case 2:
                        lt8 lt8Var3 = new lt8(eVar2, 1, false);
                        lt8Var3.B0();
                        eVar2.showDialog(lt8Var3);
                        break;
                    case 3:
                        lt8 lt8Var4 = new lt8(eVar2, 2, false);
                        lt8Var4.B0();
                        eVar2.showDialog(lt8Var4);
                        break;
                    case 4:
                        lt8 lt8Var5 = new lt8(eVar2, 8, false);
                        lt8Var5.B0();
                        eVar2.showDialog(lt8Var5);
                        break;
                    case 5:
                        lt8 lt8Var6 = new lt8(eVar2, 3, false);
                        lt8Var6.B0();
                        eVar2.showDialog(lt8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        lt8 lt8Var7 = new lt8(eVar2, 4, false);
                        lt8Var7.B0();
                        eVar2.showDialog(lt8Var7);
                        break;
                    case 8:
                        lt8 lt8Var8 = new lt8(eVar2, 5, false);
                        lt8Var8.B0();
                        eVar2.showDialog(lt8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        lt8 lt8Var9 = new lt8(eVar2, 9, false);
                        lt8Var9.B0();
                        eVar2.showDialog(lt8Var9);
                        break;
                    case 11:
                        lt8 lt8Var10 = new lt8(eVar2, 6, false);
                        lt8Var10.B0();
                        eVar2.showDialog(lt8Var10);
                        break;
                    case 12:
                        lt8 lt8Var11 = new lt8(eVar2, 7, false);
                        lt8Var11.B0();
                        eVar2.showDialog(lt8Var11);
                        break;
                    case 13:
                        lt8 lt8Var12 = new lt8(eVar2, 10, false);
                        lt8Var12.B0();
                        eVar2.showDialog(lt8Var12);
                        break;
                    case 14:
                        lt8 lt8Var13 = new lt8(eVar2, 12, false);
                        lt8Var13.B0();
                        eVar2.showDialog(lt8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new kf6());
                        break;
                    case 16:
                        kf6 kf6Var = new kf6();
                        eVar2.presentFragment(kf6Var);
                        kf6Var.i0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new st(0));
                        break;
                    case 18:
                        kf6 kf6Var2 = new kf6();
                        eVar2.presentFragment(kf6Var2);
                        kf6Var2.j0(3);
                        kf6Var2.i0(1);
                        break;
                    case 19:
                        kf6 kf6Var3 = new kf6();
                        eVar2.presentFragment(kf6Var3);
                        kf6Var3.j0(3);
                        kf6Var3.i0(2);
                        break;
                    case 20:
                        kf6 kf6Var4 = new kf6();
                        eVar2.presentFragment(kf6Var4);
                        kf6Var4.i0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        kf6 kf6Var5 = new kf6();
                        eVar2.presentFragment(kf6Var5);
                        kf6Var5.j0(28700);
                        kf6Var5.i0(16388);
                        break;
                    case 23:
                        kf6 kf6Var6 = new kf6();
                        eVar2.presentFragment(kf6Var6);
                        kf6Var6.j0(28700);
                        kf6Var6.i0(8200);
                        break;
                    case 24:
                        kf6 kf6Var7 = new kf6();
                        eVar2.presentFragment(kf6Var7);
                        kf6Var7.j0(28700);
                        kf6Var7.i0(4112);
                        break;
                    case 25:
                        kf6 kf6Var8 = new kf6();
                        eVar2.presentFragment(kf6Var8);
                        kf6Var8.i0(360928);
                        break;
                    case 26:
                        kf6 kf6Var9 = new kf6();
                        eVar2.presentFragment(kf6Var9);
                        kf6Var9.j0(360928);
                        kf6Var9.i0(32);
                        break;
                    case 27:
                        kf6 kf6Var10 = new kf6();
                        eVar2.presentFragment(kf6Var10);
                        kf6Var10.j0(360928);
                        kf6Var10.i0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new st(1));
                        break;
                    default:
                        kf6 kf6Var11 = new kf6();
                        eVar2.presentFragment(kf6Var11);
                        kf6Var11.j0(360928);
                        kf6Var11.i0(128);
                        break;
                }
            }
        });
        r09Var142.h = "tg://settings/power-saving/effects";
        final byte b108 = 26;
        r09 r09Var143 = new r09(909, ki6.L0(2131748498), null, ki6.L0(2131746632), ki6.L0(2131748495), R.drawable.msg2_battery, new Runnable() { // from class: m09
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b108;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        lt8 lt8Var = new lt8(eVar2, 0, false);
                        lt8Var.B0();
                        eVar2.showDialog(lt8Var);
                        break;
                    case 1:
                        lt8 lt8Var2 = new lt8(eVar2, 11, false);
                        lt8Var2.B0();
                        eVar2.showDialog(lt8Var2);
                        break;
                    case 2:
                        lt8 lt8Var3 = new lt8(eVar2, 1, false);
                        lt8Var3.B0();
                        eVar2.showDialog(lt8Var3);
                        break;
                    case 3:
                        lt8 lt8Var4 = new lt8(eVar2, 2, false);
                        lt8Var4.B0();
                        eVar2.showDialog(lt8Var4);
                        break;
                    case 4:
                        lt8 lt8Var5 = new lt8(eVar2, 8, false);
                        lt8Var5.B0();
                        eVar2.showDialog(lt8Var5);
                        break;
                    case 5:
                        lt8 lt8Var6 = new lt8(eVar2, 3, false);
                        lt8Var6.B0();
                        eVar2.showDialog(lt8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        lt8 lt8Var7 = new lt8(eVar2, 4, false);
                        lt8Var7.B0();
                        eVar2.showDialog(lt8Var7);
                        break;
                    case 8:
                        lt8 lt8Var8 = new lt8(eVar2, 5, false);
                        lt8Var8.B0();
                        eVar2.showDialog(lt8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        lt8 lt8Var9 = new lt8(eVar2, 9, false);
                        lt8Var9.B0();
                        eVar2.showDialog(lt8Var9);
                        break;
                    case 11:
                        lt8 lt8Var10 = new lt8(eVar2, 6, false);
                        lt8Var10.B0();
                        eVar2.showDialog(lt8Var10);
                        break;
                    case 12:
                        lt8 lt8Var11 = new lt8(eVar2, 7, false);
                        lt8Var11.B0();
                        eVar2.showDialog(lt8Var11);
                        break;
                    case 13:
                        lt8 lt8Var12 = new lt8(eVar2, 10, false);
                        lt8Var12.B0();
                        eVar2.showDialog(lt8Var12);
                        break;
                    case 14:
                        lt8 lt8Var13 = new lt8(eVar2, 12, false);
                        lt8Var13.B0();
                        eVar2.showDialog(lt8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new kf6());
                        break;
                    case 16:
                        kf6 kf6Var = new kf6();
                        eVar2.presentFragment(kf6Var);
                        kf6Var.i0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new st(0));
                        break;
                    case 18:
                        kf6 kf6Var2 = new kf6();
                        eVar2.presentFragment(kf6Var2);
                        kf6Var2.j0(3);
                        kf6Var2.i0(1);
                        break;
                    case 19:
                        kf6 kf6Var3 = new kf6();
                        eVar2.presentFragment(kf6Var3);
                        kf6Var3.j0(3);
                        kf6Var3.i0(2);
                        break;
                    case 20:
                        kf6 kf6Var4 = new kf6();
                        eVar2.presentFragment(kf6Var4);
                        kf6Var4.i0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        kf6 kf6Var5 = new kf6();
                        eVar2.presentFragment(kf6Var5);
                        kf6Var5.j0(28700);
                        kf6Var5.i0(16388);
                        break;
                    case 23:
                        kf6 kf6Var6 = new kf6();
                        eVar2.presentFragment(kf6Var6);
                        kf6Var6.j0(28700);
                        kf6Var6.i0(8200);
                        break;
                    case 24:
                        kf6 kf6Var7 = new kf6();
                        eVar2.presentFragment(kf6Var7);
                        kf6Var7.j0(28700);
                        kf6Var7.i0(4112);
                        break;
                    case 25:
                        kf6 kf6Var8 = new kf6();
                        eVar2.presentFragment(kf6Var8);
                        kf6Var8.i0(360928);
                        break;
                    case 26:
                        kf6 kf6Var9 = new kf6();
                        eVar2.presentFragment(kf6Var9);
                        kf6Var9.j0(360928);
                        kf6Var9.i0(32);
                        break;
                    case 27:
                        kf6 kf6Var10 = new kf6();
                        eVar2.presentFragment(kf6Var10);
                        kf6Var10.j0(360928);
                        kf6Var10.i0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new st(1));
                        break;
                    default:
                        kf6 kf6Var11 = new kf6();
                        eVar2.presentFragment(kf6Var11);
                        kf6Var11.j0(360928);
                        kf6Var11.i0(128);
                        break;
                }
            }
        });
        r09Var143.h = "tg://settings/power-saving/background";
        final byte b109 = 27;
        r09 r09Var144 = new r09(910, ki6.L0(2131748486), null, ki6.L0(2131746632), ki6.L0(2131748495), R.drawable.msg2_battery, new Runnable() { // from class: m09
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b109;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        lt8 lt8Var = new lt8(eVar2, 0, false);
                        lt8Var.B0();
                        eVar2.showDialog(lt8Var);
                        break;
                    case 1:
                        lt8 lt8Var2 = new lt8(eVar2, 11, false);
                        lt8Var2.B0();
                        eVar2.showDialog(lt8Var2);
                        break;
                    case 2:
                        lt8 lt8Var3 = new lt8(eVar2, 1, false);
                        lt8Var3.B0();
                        eVar2.showDialog(lt8Var3);
                        break;
                    case 3:
                        lt8 lt8Var4 = new lt8(eVar2, 2, false);
                        lt8Var4.B0();
                        eVar2.showDialog(lt8Var4);
                        break;
                    case 4:
                        lt8 lt8Var5 = new lt8(eVar2, 8, false);
                        lt8Var5.B0();
                        eVar2.showDialog(lt8Var5);
                        break;
                    case 5:
                        lt8 lt8Var6 = new lt8(eVar2, 3, false);
                        lt8Var6.B0();
                        eVar2.showDialog(lt8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        lt8 lt8Var7 = new lt8(eVar2, 4, false);
                        lt8Var7.B0();
                        eVar2.showDialog(lt8Var7);
                        break;
                    case 8:
                        lt8 lt8Var8 = new lt8(eVar2, 5, false);
                        lt8Var8.B0();
                        eVar2.showDialog(lt8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        lt8 lt8Var9 = new lt8(eVar2, 9, false);
                        lt8Var9.B0();
                        eVar2.showDialog(lt8Var9);
                        break;
                    case 11:
                        lt8 lt8Var10 = new lt8(eVar2, 6, false);
                        lt8Var10.B0();
                        eVar2.showDialog(lt8Var10);
                        break;
                    case 12:
                        lt8 lt8Var11 = new lt8(eVar2, 7, false);
                        lt8Var11.B0();
                        eVar2.showDialog(lt8Var11);
                        break;
                    case 13:
                        lt8 lt8Var12 = new lt8(eVar2, 10, false);
                        lt8Var12.B0();
                        eVar2.showDialog(lt8Var12);
                        break;
                    case 14:
                        lt8 lt8Var13 = new lt8(eVar2, 12, false);
                        lt8Var13.B0();
                        eVar2.showDialog(lt8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new kf6());
                        break;
                    case 16:
                        kf6 kf6Var = new kf6();
                        eVar2.presentFragment(kf6Var);
                        kf6Var.i0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new st(0));
                        break;
                    case 18:
                        kf6 kf6Var2 = new kf6();
                        eVar2.presentFragment(kf6Var2);
                        kf6Var2.j0(3);
                        kf6Var2.i0(1);
                        break;
                    case 19:
                        kf6 kf6Var3 = new kf6();
                        eVar2.presentFragment(kf6Var3);
                        kf6Var3.j0(3);
                        kf6Var3.i0(2);
                        break;
                    case 20:
                        kf6 kf6Var4 = new kf6();
                        eVar2.presentFragment(kf6Var4);
                        kf6Var4.i0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        kf6 kf6Var5 = new kf6();
                        eVar2.presentFragment(kf6Var5);
                        kf6Var5.j0(28700);
                        kf6Var5.i0(16388);
                        break;
                    case 23:
                        kf6 kf6Var6 = new kf6();
                        eVar2.presentFragment(kf6Var6);
                        kf6Var6.j0(28700);
                        kf6Var6.i0(8200);
                        break;
                    case 24:
                        kf6 kf6Var7 = new kf6();
                        eVar2.presentFragment(kf6Var7);
                        kf6Var7.j0(28700);
                        kf6Var7.i0(4112);
                        break;
                    case 25:
                        kf6 kf6Var8 = new kf6();
                        eVar2.presentFragment(kf6Var8);
                        kf6Var8.i0(360928);
                        break;
                    case 26:
                        kf6 kf6Var9 = new kf6();
                        eVar2.presentFragment(kf6Var9);
                        kf6Var9.j0(360928);
                        kf6Var9.i0(32);
                        break;
                    case 27:
                        kf6 kf6Var10 = new kf6();
                        eVar2.presentFragment(kf6Var10);
                        kf6Var10.j0(360928);
                        kf6Var10.i0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new st(1));
                        break;
                    default:
                        kf6 kf6Var11 = new kf6();
                        eVar2.presentFragment(kf6Var11);
                        kf6Var11.j0(360928);
                        kf6Var11.i0(128);
                        break;
                }
            }
        });
        final byte b110 = 29;
        r09 r09Var145 = new r09(911, ki6.L0(2131748490), null, ki6.L0(2131746632), ki6.L0(2131748495), R.drawable.msg2_battery, new Runnable() { // from class: m09
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b110;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        lt8 lt8Var = new lt8(eVar2, 0, false);
                        lt8Var.B0();
                        eVar2.showDialog(lt8Var);
                        break;
                    case 1:
                        lt8 lt8Var2 = new lt8(eVar2, 11, false);
                        lt8Var2.B0();
                        eVar2.showDialog(lt8Var2);
                        break;
                    case 2:
                        lt8 lt8Var3 = new lt8(eVar2, 1, false);
                        lt8Var3.B0();
                        eVar2.showDialog(lt8Var3);
                        break;
                    case 3:
                        lt8 lt8Var4 = new lt8(eVar2, 2, false);
                        lt8Var4.B0();
                        eVar2.showDialog(lt8Var4);
                        break;
                    case 4:
                        lt8 lt8Var5 = new lt8(eVar2, 8, false);
                        lt8Var5.B0();
                        eVar2.showDialog(lt8Var5);
                        break;
                    case 5:
                        lt8 lt8Var6 = new lt8(eVar2, 3, false);
                        lt8Var6.B0();
                        eVar2.showDialog(lt8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        lt8 lt8Var7 = new lt8(eVar2, 4, false);
                        lt8Var7.B0();
                        eVar2.showDialog(lt8Var7);
                        break;
                    case 8:
                        lt8 lt8Var8 = new lt8(eVar2, 5, false);
                        lt8Var8.B0();
                        eVar2.showDialog(lt8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        lt8 lt8Var9 = new lt8(eVar2, 9, false);
                        lt8Var9.B0();
                        eVar2.showDialog(lt8Var9);
                        break;
                    case 11:
                        lt8 lt8Var10 = new lt8(eVar2, 6, false);
                        lt8Var10.B0();
                        eVar2.showDialog(lt8Var10);
                        break;
                    case 12:
                        lt8 lt8Var11 = new lt8(eVar2, 7, false);
                        lt8Var11.B0();
                        eVar2.showDialog(lt8Var11);
                        break;
                    case 13:
                        lt8 lt8Var12 = new lt8(eVar2, 10, false);
                        lt8Var12.B0();
                        eVar2.showDialog(lt8Var12);
                        break;
                    case 14:
                        lt8 lt8Var13 = new lt8(eVar2, 12, false);
                        lt8Var13.B0();
                        eVar2.showDialog(lt8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new kf6());
                        break;
                    case 16:
                        kf6 kf6Var = new kf6();
                        eVar2.presentFragment(kf6Var);
                        kf6Var.i0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new st(0));
                        break;
                    case 18:
                        kf6 kf6Var2 = new kf6();
                        eVar2.presentFragment(kf6Var2);
                        kf6Var2.j0(3);
                        kf6Var2.i0(1);
                        break;
                    case 19:
                        kf6 kf6Var3 = new kf6();
                        eVar2.presentFragment(kf6Var3);
                        kf6Var3.j0(3);
                        kf6Var3.i0(2);
                        break;
                    case 20:
                        kf6 kf6Var4 = new kf6();
                        eVar2.presentFragment(kf6Var4);
                        kf6Var4.i0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        kf6 kf6Var5 = new kf6();
                        eVar2.presentFragment(kf6Var5);
                        kf6Var5.j0(28700);
                        kf6Var5.i0(16388);
                        break;
                    case 23:
                        kf6 kf6Var6 = new kf6();
                        eVar2.presentFragment(kf6Var6);
                        kf6Var6.j0(28700);
                        kf6Var6.i0(8200);
                        break;
                    case 24:
                        kf6 kf6Var7 = new kf6();
                        eVar2.presentFragment(kf6Var7);
                        kf6Var7.j0(28700);
                        kf6Var7.i0(4112);
                        break;
                    case 25:
                        kf6 kf6Var8 = new kf6();
                        eVar2.presentFragment(kf6Var8);
                        kf6Var8.i0(360928);
                        break;
                    case 26:
                        kf6 kf6Var9 = new kf6();
                        eVar2.presentFragment(kf6Var9);
                        kf6Var9.j0(360928);
                        kf6Var9.i0(32);
                        break;
                    case 27:
                        kf6 kf6Var10 = new kf6();
                        eVar2.presentFragment(kf6Var10);
                        kf6Var10.j0(360928);
                        kf6Var10.i0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new st(1));
                        break;
                    default:
                        kf6 kf6Var11 = new kf6();
                        eVar2.presentFragment(kf6Var11);
                        kf6Var11.j0(360928);
                        kf6Var11.i0(128);
                        break;
                }
            }
        });
        if (fna.e()) {
            final byte b111 = 0;
            r09Var22 = new r09(yv7.w5, ki6.L0(2131748497), null, ki6.L0(2131746632), ki6.L0(2131748495), R.drawable.msg2_battery, new Runnable() { // from class: n09
                @Override // java.lang.Runnable
                public final void run() {
                    byte b522 = b111;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b522) {
                        case 0:
                            kf6 kf6Var = new kf6();
                            eVar2.presentFragment(kf6Var);
                            kf6Var.j0(360928);
                            kf6Var.i0(256);
                            break;
                        case 1:
                            kf6 kf6Var2 = new kf6();
                            eVar2.presentFragment(kf6Var2);
                            kf6Var2.j0(360928);
                            kf6Var2.i0(32768);
                            break;
                        case 2:
                            kf6 kf6Var3 = new kf6();
                            eVar2.presentFragment(kf6Var3);
                            kf6Var3.i0(512);
                            break;
                        case 3:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 4:
                            kf6 kf6Var4 = new kf6();
                            eVar2.presentFragment(kf6Var4);
                            kf6Var4.i0(1024);
                            break;
                        case 5:
                            kf6 kf6Var5 = new kf6();
                            eVar2.presentFragment(kf6Var5);
                            kf6Var5.i0(2048);
                            break;
                        case 6:
                            kf6 kf6Var6 = new kf6();
                            eVar2.presentFragment(kf6Var6);
                            while (true) {
                                ArrayList arrayList = kf6Var6.s;
                                if (i >= arrayList.size()) {
                                    break;
                                } else if (((ef6) arrayList.get(i)).f) {
                                    kf6Var6.b.k1(new oi(kf6Var6, i, (byte) 11));
                                    break;
                                } else {
                                    i++;
                                }
                            }
                        case 7:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            break;
                        case 8:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            break;
                        case 9:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 10:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            break;
                        case 11:
                            eVar2.showDialog(qk.R(eVar2, null));
                            break;
                        case 12:
                            e21.u(eVar2.getParentActivity(), ki6.M0(2131743689, null));
                            break;
                        case 13:
                            e21.u(eVar2.getParentActivity(), ki6.M0(2131746347, null));
                            break;
                        case 14:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 15:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 16:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            break;
                        case 17:
                            eVar2.presentFragment(new TwoStepVerificationActivity());
                            break;
                        case 18:
                            eVar2.presentFragment(PasscodeActivity.v0());
                            break;
                        case 19:
                            kf6 kf6Var7 = new kf6();
                            eVar2.presentFragment(kf6Var7);
                            kf6Var7.j0(3);
                            kf6Var7.i0(2);
                            break;
                        case 20:
                            eVar2.presentFragment(new v8(3));
                            break;
                        case 21:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            break;
                        case 22:
                            gw8 gw8Var = new gw8();
                            gw8Var.getMessagesController().H0(true);
                            eVar2.presentFragment(gw8Var);
                            break;
                        case 23:
                            eVar2.presentFragment(new SessionsActivity(0));
                            break;
                        case 24:
                            eVar2.presentFragment(new PrivacyControlActivity(6, true));
                            break;
                        case 25:
                            eVar2.presentFragment(new PrivacyControlActivity(0, true));
                            break;
                        case 26:
                            eVar2.presentFragment(new PrivacyControlActivity(4, true));
                            break;
                        case 27:
                            eVar2.presentFragment(new PrivacyControlActivity(5, true));
                            break;
                        case 28:
                            eVar2.presentFragment(new PrivacyControlActivity(3, true));
                            break;
                        default:
                            eVar2.presentFragment(new PrivacyControlActivity(2, true));
                            break;
                    }
                }
            });
        } else {
            r09Var22 = null;
        }
        final byte b112 = 1;
        r09 r09Var146 = new r09(912, ki6.L0(2131748491), null, ki6.L0(2131746632), ki6.L0(2131748495), R.drawable.msg2_battery, new Runnable() { // from class: n09
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b112;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        kf6 kf6Var = new kf6();
                        eVar2.presentFragment(kf6Var);
                        kf6Var.j0(360928);
                        kf6Var.i0(256);
                        break;
                    case 1:
                        kf6 kf6Var2 = new kf6();
                        eVar2.presentFragment(kf6Var2);
                        kf6Var2.j0(360928);
                        kf6Var2.i0(32768);
                        break;
                    case 2:
                        kf6 kf6Var3 = new kf6();
                        eVar2.presentFragment(kf6Var3);
                        kf6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        kf6 kf6Var4 = new kf6();
                        eVar2.presentFragment(kf6Var4);
                        kf6Var4.i0(1024);
                        break;
                    case 5:
                        kf6 kf6Var5 = new kf6();
                        eVar2.presentFragment(kf6Var5);
                        kf6Var5.i0(2048);
                        break;
                    case 6:
                        kf6 kf6Var6 = new kf6();
                        eVar2.presentFragment(kf6Var6);
                        while (true) {
                            ArrayList arrayList = kf6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ef6) arrayList.get(i)).f) {
                                kf6Var6.b.k1(new oi(kf6Var6, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 11:
                        eVar2.showDialog(qk.R(eVar2, null));
                        break;
                    case 12:
                        e21.u(eVar2.getParentActivity(), ki6.M0(2131743689, null));
                        break;
                    case 13:
                        e21.u(eVar2.getParentActivity(), ki6.M0(2131746347, null));
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 18:
                        eVar2.presentFragment(PasscodeActivity.v0());
                        break;
                    case 19:
                        kf6 kf6Var7 = new kf6();
                        eVar2.presentFragment(kf6Var7);
                        kf6Var7.j0(3);
                        kf6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        gw8 gw8Var = new gw8();
                        gw8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(gw8Var);
                        break;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    default:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                }
            }
        });
        final byte b113 = 2;
        r09 r09Var147 = new r09(913, ki6.L0(2131748496), ki6.L0(2131746632), R.drawable.msg2_battery, new Runnable() { // from class: n09
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b113;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        kf6 kf6Var = new kf6();
                        eVar2.presentFragment(kf6Var);
                        kf6Var.j0(360928);
                        kf6Var.i0(256);
                        break;
                    case 1:
                        kf6 kf6Var2 = new kf6();
                        eVar2.presentFragment(kf6Var2);
                        kf6Var2.j0(360928);
                        kf6Var2.i0(32768);
                        break;
                    case 2:
                        kf6 kf6Var3 = new kf6();
                        eVar2.presentFragment(kf6Var3);
                        kf6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        kf6 kf6Var4 = new kf6();
                        eVar2.presentFragment(kf6Var4);
                        kf6Var4.i0(1024);
                        break;
                    case 5:
                        kf6 kf6Var5 = new kf6();
                        eVar2.presentFragment(kf6Var5);
                        kf6Var5.i0(2048);
                        break;
                    case 6:
                        kf6 kf6Var6 = new kf6();
                        eVar2.presentFragment(kf6Var6);
                        while (true) {
                            ArrayList arrayList = kf6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ef6) arrayList.get(i)).f) {
                                kf6Var6.b.k1(new oi(kf6Var6, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 11:
                        eVar2.showDialog(qk.R(eVar2, null));
                        break;
                    case 12:
                        e21.u(eVar2.getParentActivity(), ki6.M0(2131743689, null));
                        break;
                    case 13:
                        e21.u(eVar2.getParentActivity(), ki6.M0(2131746347, null));
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 18:
                        eVar2.presentFragment(PasscodeActivity.v0());
                        break;
                    case 19:
                        kf6 kf6Var7 = new kf6();
                        eVar2.presentFragment(kf6Var7);
                        kf6Var7.j0(3);
                        kf6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        gw8 gw8Var = new gw8();
                        gw8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(gw8Var);
                        break;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    default:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                }
            }
        });
        r09Var147.h = "tg://settings/power-saving/call-animations";
        final byte b114 = 4;
        r09 r09Var148 = new r09(yv7.r3, ki6.L0(2131748499), ki6.L0(2131746632), R.drawable.msg2_battery, new Runnable() { // from class: n09
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b114;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        kf6 kf6Var = new kf6();
                        eVar2.presentFragment(kf6Var);
                        kf6Var.j0(360928);
                        kf6Var.i0(256);
                        break;
                    case 1:
                        kf6 kf6Var2 = new kf6();
                        eVar2.presentFragment(kf6Var2);
                        kf6Var2.j0(360928);
                        kf6Var2.i0(32768);
                        break;
                    case 2:
                        kf6 kf6Var3 = new kf6();
                        eVar2.presentFragment(kf6Var3);
                        kf6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        kf6 kf6Var4 = new kf6();
                        eVar2.presentFragment(kf6Var4);
                        kf6Var4.i0(1024);
                        break;
                    case 5:
                        kf6 kf6Var5 = new kf6();
                        eVar2.presentFragment(kf6Var5);
                        kf6Var5.i0(2048);
                        break;
                    case 6:
                        kf6 kf6Var6 = new kf6();
                        eVar2.presentFragment(kf6Var6);
                        while (true) {
                            ArrayList arrayList = kf6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ef6) arrayList.get(i)).f) {
                                kf6Var6.b.k1(new oi(kf6Var6, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 11:
                        eVar2.showDialog(qk.R(eVar2, null));
                        break;
                    case 12:
                        e21.u(eVar2.getParentActivity(), ki6.M0(2131743689, null));
                        break;
                    case 13:
                        e21.u(eVar2.getParentActivity(), ki6.M0(2131746347, null));
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 18:
                        eVar2.presentFragment(PasscodeActivity.v0());
                        break;
                    case 19:
                        kf6 kf6Var7 = new kf6();
                        eVar2.presentFragment(kf6Var7);
                        kf6Var7.j0(3);
                        kf6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        gw8 gw8Var = new gw8();
                        gw8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(gw8Var);
                        break;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    default:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                }
            }
        });
        r09Var148.h = "tg://settings/power-saving/videos";
        final byte b115 = 5;
        r09 r09Var149 = new r09(yv7.q3, ki6.L0(2131748502), ki6.L0(2131746632), R.drawable.msg2_battery, new Runnable() { // from class: n09
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b115;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        kf6 kf6Var = new kf6();
                        eVar2.presentFragment(kf6Var);
                        kf6Var.j0(360928);
                        kf6Var.i0(256);
                        break;
                    case 1:
                        kf6 kf6Var2 = new kf6();
                        eVar2.presentFragment(kf6Var2);
                        kf6Var2.j0(360928);
                        kf6Var2.i0(32768);
                        break;
                    case 2:
                        kf6 kf6Var3 = new kf6();
                        eVar2.presentFragment(kf6Var3);
                        kf6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        kf6 kf6Var4 = new kf6();
                        eVar2.presentFragment(kf6Var4);
                        kf6Var4.i0(1024);
                        break;
                    case 5:
                        kf6 kf6Var5 = new kf6();
                        eVar2.presentFragment(kf6Var5);
                        kf6Var5.i0(2048);
                        break;
                    case 6:
                        kf6 kf6Var6 = new kf6();
                        eVar2.presentFragment(kf6Var6);
                        while (true) {
                            ArrayList arrayList = kf6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ef6) arrayList.get(i)).f) {
                                kf6Var6.b.k1(new oi(kf6Var6, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 11:
                        eVar2.showDialog(qk.R(eVar2, null));
                        break;
                    case 12:
                        e21.u(eVar2.getParentActivity(), ki6.M0(2131743689, null));
                        break;
                    case 13:
                        e21.u(eVar2.getParentActivity(), ki6.M0(2131746347, null));
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 18:
                        eVar2.presentFragment(PasscodeActivity.v0());
                        break;
                    case 19:
                        kf6 kf6Var7 = new kf6();
                        eVar2.presentFragment(kf6Var7);
                        kf6Var7.j0(3);
                        kf6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        gw8 gw8Var = new gw8();
                        gw8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(gw8Var);
                        break;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    default:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                }
            }
        });
        r09Var149.h = "tg://settings/power-saving/gifs";
        final byte b116 = 6;
        r09 r09Var150 = new r09(914, ki6.L0(2131748485), ki6.L0(2131746632), R.drawable.msg2_battery, new Runnable() { // from class: n09
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b116;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        kf6 kf6Var = new kf6();
                        eVar2.presentFragment(kf6Var);
                        kf6Var.j0(360928);
                        kf6Var.i0(256);
                        break;
                    case 1:
                        kf6 kf6Var2 = new kf6();
                        eVar2.presentFragment(kf6Var2);
                        kf6Var2.j0(360928);
                        kf6Var2.i0(32768);
                        break;
                    case 2:
                        kf6 kf6Var3 = new kf6();
                        eVar2.presentFragment(kf6Var3);
                        kf6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        kf6 kf6Var4 = new kf6();
                        eVar2.presentFragment(kf6Var4);
                        kf6Var4.i0(1024);
                        break;
                    case 5:
                        kf6 kf6Var5 = new kf6();
                        eVar2.presentFragment(kf6Var5);
                        kf6Var5.i0(2048);
                        break;
                    case 6:
                        kf6 kf6Var6 = new kf6();
                        eVar2.presentFragment(kf6Var6);
                        while (true) {
                            ArrayList arrayList = kf6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ef6) arrayList.get(i)).f) {
                                kf6Var6.b.k1(new oi(kf6Var6, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 11:
                        eVar2.showDialog(qk.R(eVar2, null));
                        break;
                    case 12:
                        e21.u(eVar2.getParentActivity(), ki6.M0(2131743689, null));
                        break;
                    case 13:
                        e21.u(eVar2.getParentActivity(), ki6.M0(2131746347, null));
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 18:
                        eVar2.presentFragment(PasscodeActivity.v0());
                        break;
                    case 19:
                        kf6 kf6Var7 = new kf6();
                        eVar2.presentFragment(kf6Var7);
                        kf6Var7.j0(3);
                        kf6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        gw8 gw8Var = new gw8();
                        gw8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(gw8Var);
                        break;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    default:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                }
            }
        });
        r09Var150.h = "tg://settings/power-saving/transitions";
        final byte b117 = 7;
        r09 r09Var151 = new r09(400, ki6.L0(2131748696), R.drawable.msg2_language, new Runnable() { // from class: n09
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b117;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        kf6 kf6Var = new kf6();
                        eVar2.presentFragment(kf6Var);
                        kf6Var.j0(360928);
                        kf6Var.i0(256);
                        break;
                    case 1:
                        kf6 kf6Var2 = new kf6();
                        eVar2.presentFragment(kf6Var2);
                        kf6Var2.j0(360928);
                        kf6Var2.i0(32768);
                        break;
                    case 2:
                        kf6 kf6Var3 = new kf6();
                        eVar2.presentFragment(kf6Var3);
                        kf6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        kf6 kf6Var4 = new kf6();
                        eVar2.presentFragment(kf6Var4);
                        kf6Var4.i0(1024);
                        break;
                    case 5:
                        kf6 kf6Var5 = new kf6();
                        eVar2.presentFragment(kf6Var5);
                        kf6Var5.i0(2048);
                        break;
                    case 6:
                        kf6 kf6Var6 = new kf6();
                        eVar2.presentFragment(kf6Var6);
                        while (true) {
                            ArrayList arrayList = kf6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ef6) arrayList.get(i)).f) {
                                kf6Var6.b.k1(new oi(kf6Var6, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 11:
                        eVar2.showDialog(qk.R(eVar2, null));
                        break;
                    case 12:
                        e21.u(eVar2.getParentActivity(), ki6.M0(2131743689, null));
                        break;
                    case 13:
                        e21.u(eVar2.getParentActivity(), ki6.M0(2131746347, null));
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 18:
                        eVar2.presentFragment(PasscodeActivity.v0());
                        break;
                    case 19:
                        kf6 kf6Var7 = new kf6();
                        eVar2.presentFragment(kf6Var7);
                        kf6Var7.j0(3);
                        kf6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        gw8 gw8Var = new gw8();
                        gw8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(gw8Var);
                        break;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    default:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                }
            }
        });
        r09Var151.h = "tg://settings/language";
        final byte b118 = 8;
        r09 r09Var152 = new r09(405, ki6.L0(2131744883), ki6.L0(2131748696), R.drawable.msg2_language, new Runnable() { // from class: n09
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b118;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        kf6 kf6Var = new kf6();
                        eVar2.presentFragment(kf6Var);
                        kf6Var.j0(360928);
                        kf6Var.i0(256);
                        break;
                    case 1:
                        kf6 kf6Var2 = new kf6();
                        eVar2.presentFragment(kf6Var2);
                        kf6Var2.j0(360928);
                        kf6Var2.i0(32768);
                        break;
                    case 2:
                        kf6 kf6Var3 = new kf6();
                        eVar2.presentFragment(kf6Var3);
                        kf6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        kf6 kf6Var4 = new kf6();
                        eVar2.presentFragment(kf6Var4);
                        kf6Var4.i0(1024);
                        break;
                    case 5:
                        kf6 kf6Var5 = new kf6();
                        eVar2.presentFragment(kf6Var5);
                        kf6Var5.i0(2048);
                        break;
                    case 6:
                        kf6 kf6Var6 = new kf6();
                        eVar2.presentFragment(kf6Var6);
                        while (true) {
                            ArrayList arrayList = kf6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ef6) arrayList.get(i)).f) {
                                kf6Var6.b.k1(new oi(kf6Var6, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 11:
                        eVar2.showDialog(qk.R(eVar2, null));
                        break;
                    case 12:
                        e21.u(eVar2.getParentActivity(), ki6.M0(2131743689, null));
                        break;
                    case 13:
                        e21.u(eVar2.getParentActivity(), ki6.M0(2131746347, null));
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 18:
                        eVar2.presentFragment(PasscodeActivity.v0());
                        break;
                    case 19:
                        kf6 kf6Var7 = new kf6();
                        eVar2.presentFragment(kf6Var7);
                        kf6Var7.j0(3);
                        kf6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        gw8 gw8Var = new gw8();
                        gw8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(gw8Var);
                        break;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    default:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                }
            }
        });
        r09Var152.h = "tg://settings/language/show-button";
        if (gj7.w1(currentAccount).o4.t()) {
            final byte b119 = 10;
            r09 r09Var153 = new r09(406, ki6.L0(2131751281), ki6.L0(2131748696), R.drawable.msg2_language, new Runnable() { // from class: n09
                @Override // java.lang.Runnable
                public final void run() {
                    byte b522 = b119;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b522) {
                        case 0:
                            kf6 kf6Var = new kf6();
                            eVar2.presentFragment(kf6Var);
                            kf6Var.j0(360928);
                            kf6Var.i0(256);
                            break;
                        case 1:
                            kf6 kf6Var2 = new kf6();
                            eVar2.presentFragment(kf6Var2);
                            kf6Var2.j0(360928);
                            kf6Var2.i0(32768);
                            break;
                        case 2:
                            kf6 kf6Var3 = new kf6();
                            eVar2.presentFragment(kf6Var3);
                            kf6Var3.i0(512);
                            break;
                        case 3:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 4:
                            kf6 kf6Var4 = new kf6();
                            eVar2.presentFragment(kf6Var4);
                            kf6Var4.i0(1024);
                            break;
                        case 5:
                            kf6 kf6Var5 = new kf6();
                            eVar2.presentFragment(kf6Var5);
                            kf6Var5.i0(2048);
                            break;
                        case 6:
                            kf6 kf6Var6 = new kf6();
                            eVar2.presentFragment(kf6Var6);
                            while (true) {
                                ArrayList arrayList = kf6Var6.s;
                                if (i >= arrayList.size()) {
                                    break;
                                } else if (((ef6) arrayList.get(i)).f) {
                                    kf6Var6.b.k1(new oi(kf6Var6, i, (byte) 11));
                                    break;
                                } else {
                                    i++;
                                }
                            }
                        case 7:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            break;
                        case 8:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            break;
                        case 9:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 10:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            break;
                        case 11:
                            eVar2.showDialog(qk.R(eVar2, null));
                            break;
                        case 12:
                            e21.u(eVar2.getParentActivity(), ki6.M0(2131743689, null));
                            break;
                        case 13:
                            e21.u(eVar2.getParentActivity(), ki6.M0(2131746347, null));
                            break;
                        case 14:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 15:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 16:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            break;
                        case 17:
                            eVar2.presentFragment(new TwoStepVerificationActivity());
                            break;
                        case 18:
                            eVar2.presentFragment(PasscodeActivity.v0());
                            break;
                        case 19:
                            kf6 kf6Var7 = new kf6();
                            eVar2.presentFragment(kf6Var7);
                            kf6Var7.j0(3);
                            kf6Var7.i0(2);
                            break;
                        case 20:
                            eVar2.presentFragment(new v8(3));
                            break;
                        case 21:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            break;
                        case 22:
                            gw8 gw8Var = new gw8();
                            gw8Var.getMessagesController().H0(true);
                            eVar2.presentFragment(gw8Var);
                            break;
                        case 23:
                            eVar2.presentFragment(new SessionsActivity(0));
                            break;
                        case 24:
                            eVar2.presentFragment(new PrivacyControlActivity(6, true));
                            break;
                        case 25:
                            eVar2.presentFragment(new PrivacyControlActivity(0, true));
                            break;
                        case 26:
                            eVar2.presentFragment(new PrivacyControlActivity(4, true));
                            break;
                        case 27:
                            eVar2.presentFragment(new PrivacyControlActivity(5, true));
                            break;
                        case 28:
                            eVar2.presentFragment(new PrivacyControlActivity(3, true));
                            break;
                        default:
                            eVar2.presentFragment(new PrivacyControlActivity(2, true));
                            break;
                    }
                }
            });
            r09Var153.h = "tg://settings/language/do-not-translate";
            r09Var43 = r09Var153;
        }
        final byte b120 = 11;
        r09 r09Var154 = new r09(402, ki6.L0(2131753939), ki6.L0(2131745035), R.drawable.msg2_help, new Runnable() { // from class: n09
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b120;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        kf6 kf6Var = new kf6();
                        eVar2.presentFragment(kf6Var);
                        kf6Var.j0(360928);
                        kf6Var.i0(256);
                        break;
                    case 1:
                        kf6 kf6Var2 = new kf6();
                        eVar2.presentFragment(kf6Var2);
                        kf6Var2.j0(360928);
                        kf6Var2.i0(32768);
                        break;
                    case 2:
                        kf6 kf6Var3 = new kf6();
                        eVar2.presentFragment(kf6Var3);
                        kf6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        kf6 kf6Var4 = new kf6();
                        eVar2.presentFragment(kf6Var4);
                        kf6Var4.i0(1024);
                        break;
                    case 5:
                        kf6 kf6Var5 = new kf6();
                        eVar2.presentFragment(kf6Var5);
                        kf6Var5.i0(2048);
                        break;
                    case 6:
                        kf6 kf6Var6 = new kf6();
                        eVar2.presentFragment(kf6Var6);
                        while (true) {
                            ArrayList arrayList = kf6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ef6) arrayList.get(i)).f) {
                                kf6Var6.b.k1(new oi(kf6Var6, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 11:
                        eVar2.showDialog(qk.R(eVar2, null));
                        break;
                    case 12:
                        e21.u(eVar2.getParentActivity(), ki6.M0(2131743689, null));
                        break;
                    case 13:
                        e21.u(eVar2.getParentActivity(), ki6.M0(2131746347, null));
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 18:
                        eVar2.presentFragment(PasscodeActivity.v0());
                        break;
                    case 19:
                        kf6 kf6Var7 = new kf6();
                        eVar2.presentFragment(kf6Var7);
                        kf6Var7.j0(3);
                        kf6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        gw8 gw8Var = new gw8();
                        gw8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(gw8Var);
                        break;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    default:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                }
            }
        });
        r09Var154.h = "tg://settings/ask-question";
        final byte b121 = 12;
        r09 r09Var155 = new r09(403, ki6.L0(2131743691), ki6.L0(2131745035), R.drawable.msg2_help, new Runnable() { // from class: n09
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b121;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        kf6 kf6Var = new kf6();
                        eVar2.presentFragment(kf6Var);
                        kf6Var.j0(360928);
                        kf6Var.i0(256);
                        break;
                    case 1:
                        kf6 kf6Var2 = new kf6();
                        eVar2.presentFragment(kf6Var2);
                        kf6Var2.j0(360928);
                        kf6Var2.i0(32768);
                        break;
                    case 2:
                        kf6 kf6Var3 = new kf6();
                        eVar2.presentFragment(kf6Var3);
                        kf6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        kf6 kf6Var4 = new kf6();
                        eVar2.presentFragment(kf6Var4);
                        kf6Var4.i0(1024);
                        break;
                    case 5:
                        kf6 kf6Var5 = new kf6();
                        eVar2.presentFragment(kf6Var5);
                        kf6Var5.i0(2048);
                        break;
                    case 6:
                        kf6 kf6Var6 = new kf6();
                        eVar2.presentFragment(kf6Var6);
                        while (true) {
                            ArrayList arrayList = kf6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ef6) arrayList.get(i)).f) {
                                kf6Var6.b.k1(new oi(kf6Var6, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 11:
                        eVar2.showDialog(qk.R(eVar2, null));
                        break;
                    case 12:
                        e21.u(eVar2.getParentActivity(), ki6.M0(2131743689, null));
                        break;
                    case 13:
                        e21.u(eVar2.getParentActivity(), ki6.M0(2131746347, null));
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 18:
                        eVar2.presentFragment(PasscodeActivity.v0());
                        break;
                    case 19:
                        kf6 kf6Var7 = new kf6();
                        eVar2.presentFragment(kf6Var7);
                        kf6Var7.j0(3);
                        kf6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        gw8 gw8Var = new gw8();
                        gw8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(gw8Var);
                        break;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    default:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                }
            }
        });
        r09Var155.h = "tg://settings/faq";
        final byte b122 = 13;
        r09 r09Var156 = new r09(404, ki6.L0(2131746349), ki6.L0(2131745035), R.drawable.msg2_help, new Runnable() { // from class: n09
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b122;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        kf6 kf6Var = new kf6();
                        eVar2.presentFragment(kf6Var);
                        kf6Var.j0(360928);
                        kf6Var.i0(256);
                        break;
                    case 1:
                        kf6 kf6Var2 = new kf6();
                        eVar2.presentFragment(kf6Var2);
                        kf6Var2.j0(360928);
                        kf6Var2.i0(32768);
                        break;
                    case 2:
                        kf6 kf6Var3 = new kf6();
                        eVar2.presentFragment(kf6Var3);
                        kf6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        kf6 kf6Var4 = new kf6();
                        eVar2.presentFragment(kf6Var4);
                        kf6Var4.i0(1024);
                        break;
                    case 5:
                        kf6 kf6Var5 = new kf6();
                        eVar2.presentFragment(kf6Var5);
                        kf6Var5.i0(2048);
                        break;
                    case 6:
                        kf6 kf6Var6 = new kf6();
                        eVar2.presentFragment(kf6Var6);
                        while (true) {
                            ArrayList arrayList = kf6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ef6) arrayList.get(i)).f) {
                                kf6Var6.b.k1(new oi(kf6Var6, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 11:
                        eVar2.showDialog(qk.R(eVar2, null));
                        break;
                    case 12:
                        e21.u(eVar2.getParentActivity(), ki6.M0(2131743689, null));
                        break;
                    case 13:
                        e21.u(eVar2.getParentActivity(), ki6.M0(2131746347, null));
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 18:
                        eVar2.presentFragment(PasscodeActivity.v0());
                        break;
                    case 19:
                        kf6 kf6Var7 = new kf6();
                        eVar2.presentFragment(kf6Var7);
                        kf6Var7.j0(3);
                        kf6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        gw8 gw8Var = new gw8();
                        gw8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(gw8Var);
                        break;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    default:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                }
            }
        });
        r09Var156.h = "tg://settings/privacy-policy";
        return new r09[]{r09Var23, r09Var24, r09Var25, r09Var26, r09Var27, r09Var28, r09Var29, r09Var30, r09Var31, r09Var32, r09Var33, r09Var34, r09Var35, r09Var36, r09Var37, r09Var38, r09Var39, r09Var, r09Var41, r09Var42, r09Var2, r09Var44, r09Var45, r09Var46, r09Var47, r09Var48, r09Var49, r09Var50, r09Var51, r09Var52, r09Var3, r09Var4, r09Var54, r09Var55, r09Var56, r09Var57, r09Var58, r09Var59, r09Var60, r09Var61, r09Var62, r09Var63, r09Var64, r09Var65, r09Var66, r09Var67, r09Var68, r09Var69, r09Var70, r09Var71, r09Var72, r09Var73, r09Var74, r09Var75, r09Var76, r09Var77, r09Var78, r09Var79, r09Var80, r09Var81, r09Var82, r09Var83, r09Var84, r09Var85, r09Var86, r09Var87, r09Var88, r09Var89, r09Var90, r09Var91, r09Var92, r09Var93, r09Var94, r09Var95, r09Var96, r09Var97, r09Var98, r09Var99, r09Var100, r09Var101, r09Var102, r09Var103, r09Var104, r09Var105, r09Var106, r09Var107, r09Var108, r09Var109, r09Var110, r09Var111, r09Var112, r09Var113, r09Var114, r09Var115, r09Var116, r09Var117, r09Var118, r09Var119, r09Var120, r09Var121, r09Var122, r09Var6, r09Var124, r09Var7, r09Var126, r09Var8, r09Var128, r09Var129, r09Var130, r09Var131, r09Var5, r09Var9, r09Var133, r09Var10, r09Var11, r09Var12, r09Var13, r09Var14, r09Var15, r09Var16, r09Var17, r09Var18, r09Var19, r09Var20, r09Var21, r09Var134, r09Var135, r09Var136, r09Var137, r09Var138, r09Var139, r09Var140, r09Var141, r09Var142, r09Var143, r09Var144, r09Var145, r09Var22, r09Var146, r09Var147, r09Var148, r09Var149, r09Var150, r09Var151, r09Var152, r09Var43, r09Var154, r09Var155, r09Var156};
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        return kg9Var.f == 0;
    }

    public final void E(Object obj) {
        ArrayList arrayList = this.w;
        int indexOf = arrayList.indexOf(obj);
        if (indexOf >= 0) {
            arrayList.remove(indexOf);
        }
        arrayList.add(0, obj);
        if (!this.x) {
            f();
        }
        if (arrayList.size() > 20) {
            rh4.v(1, arrayList);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Object obj2 = arrayList.get(i);
            if (obj2 instanceof r09) {
                ((r09) obj2).g = i;
            } else if (obj2 instanceof ui7) {
                ((ui7) obj2).d = i;
            }
            linkedHashSet.add(obj2.toString());
        }
        gj7.g1().edit().putStringSet("settingsSearchRecent2", linkedHashSet).commit();
    }

    public final void H() {
        int i = this.f;
        j2d j2dVar = gj7.w1(i).o2;
        this.I = j2dVar;
        if (j2dVar != null) {
            this.d.addAll(gj7.w1(i).n2);
        }
        if (this.I != null || this.J) {
            return;
        }
        this.J = true;
        q0e q0eVar = new q0e();
        q0eVar.url = ki6.M0(2131743689, null);
        q0eVar.hash = 0;
        ConnectionsManager.getInstance(i).sendRequest(q0eVar, new wj5(this, (byte) 20));
    }

    public final void J(String str) {
        this.H = str;
        if (this.y != null) {
            Utilities.g.a(this.y);
            this.y = null;
        }
        if (!TextUtils.isEmpty(str)) {
            is3 is3Var = Utilities.g;
            fw8 fw8Var = new fw8(this, str, (byte) 18);
            this.y = fw8Var;
            is3Var.c(fw8Var, 300L);
            return;
        }
        this.x = false;
        this.r.clear();
        this.s.clear();
        this.n.clear();
        e eVar = this.e;
        if (eVar instanceof ProfileActivity) {
            try {
                ((ProfileActivity) eVar).S.b.getImageReceiver().u0(false);
                ((ProfileActivity) this.e).S.d.setText(ki6.M0(2131745033, null));
            } catch (Exception e) {
                tg4.g(e, true);
            }
        }
        f();
    }

    public final void K() {
        String[] strArr;
        r09 r09Var;
        HashMap hashMap = new HashMap();
        int i = 0;
        while (true) {
            r09[] r09VarArr = this.c;
            if (i >= r09VarArr.length) {
                break;
            }
            r09 r09Var2 = r09VarArr[i];
            if (r09Var2 != null) {
                hashMap.put(Integer.valueOf(r09Var2.f), this.c[i]);
            }
            i++;
        }
        Set<String> stringSet = gj7.g1().getStringSet("settingsSearchRecent2", null);
        ArrayList arrayList = this.w;
        if (stringSet != null) {
            Iterator<String> it = stringSet.iterator();
            while (it.hasNext()) {
                try {
                    SerializedData serializedData = new SerializedData(Utilities.w(it.next()));
                    int readInt32 = serializedData.readInt32(false);
                    int readInt322 = serializedData.readInt32(false);
                    if (readInt322 == 0) {
                        String readString = serializedData.readString(false);
                        int readInt323 = serializedData.readInt32(false);
                        if (readInt323 > 0) {
                            strArr = new String[readInt323];
                            for (int i2 = 0; i2 < readInt323; i2++) {
                                strArr[i2] = serializedData.readString(false);
                            }
                        } else {
                            strArr = null;
                        }
                        ui7 ui7Var = new ui7(readString, strArr, serializedData.readString(false));
                        ui7Var.d = readInt32;
                        arrayList.add(ui7Var);
                    } else if (readInt322 == 1 && (r09Var = (r09) hashMap.get(Integer.valueOf(serializedData.readInt32(false)))) != null && G(this.f, r09Var.f)) {
                        r09Var.g = readInt32;
                        arrayList.add(r09Var);
                    }
                } catch (Exception unused) {
                }
            }
        }
        Collections.sort(arrayList, new yk7(this, (byte) 13));
    }

    @Override // of9
    public final int b() {
        int size;
        int size2;
        int i = 0;
        if (this.x) {
            size = this.r.size();
            if (!this.s.isEmpty()) {
                size2 = this.s.size();
                i = size2 + 1;
            }
        } else {
            ArrayList arrayList = this.w;
            size = arrayList.isEmpty() ? 0 : arrayList.size() + 1;
            ArrayList arrayList2 = this.d;
            if (!arrayList2.isEmpty()) {
                size2 = arrayList2.size();
                i = size2 + 1;
            }
        }
        return size + i;
    }

    @Override // of9
    public final int d(int i) {
        if (!this.x) {
            ArrayList arrayList = this.w;
            if (i == 0) {
                if (!arrayList.isEmpty()) {
                    return 2;
                }
            } else if (arrayList.isEmpty() || i != arrayList.size() + 1) {
                return 0;
            }
        } else if (i < this.r.size() || i != this.r.size()) {
            return 0;
        }
        return 1;
    }

    @Override // of9
    public final void t(kg9 kg9Var, int i) {
        int i2 = kg9Var.f;
        View view = kg9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                ((id5) view).setText(ki6.M0(2131745038, null));
                return;
            } else {
                if (i2 == 2) {
                    ((zl5) view).setText(ki6.M0(2131745025, null));
                    return;
                }
                return;
            }
        }
        kka kkaVar = (kka) view;
        if (this.x) {
            int size = this.r.size();
            ArrayList arrayList = this.r;
            if (i >= size) {
                int l = du2.l(1, i, arrayList);
                kkaVar.a((CharSequence) this.n.get(this.r.size() + l), ((ui7) this.s.get(l)).b, true, l < this.r.size() - 1);
                return;
            } else {
                r09 r09Var = (r09) arrayList.get(i);
                r09 r09Var2 = i > 0 ? (r09) this.r.get(i - 1) : null;
                kkaVar.b((CharSequence) this.n.get(i), r09Var.d, (r09Var2 == null || r09Var2.e != r09Var.e) ? r09Var.e : 0, i < this.r.size() - 1);
                return;
            }
        }
        ArrayList arrayList2 = this.w;
        if (!arrayList2.isEmpty()) {
            i--;
        }
        if (i >= arrayList2.size()) {
            int l2 = du2.l(1, i, arrayList2);
            ui7 ui7Var = (ui7) this.d.get(l2);
            kkaVar.a(ui7Var.a, ui7Var.b, true, l2 < arrayList2.size() - 1);
            return;
        }
        Object obj = arrayList2.get(i);
        if (obj instanceof r09) {
            r09 r09Var3 = (r09) obj;
            kkaVar.a(r09Var3.a, r09Var3.d, false, i < arrayList2.size() - 1);
        } else if (obj instanceof ui7) {
            ui7 ui7Var2 = (ui7) obj;
            kkaVar.a(ui7Var2.a, ui7Var2.b, true, i < arrayList2.size() - 1);
        }
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        Context context = this.h;
        View zl5Var = i != 0 ? i != 1 ? new zl5(context, 16) : new id5(context, null) : new kka(context);
        zl5Var.setLayoutParams(new wf9(-1, -2));
        return new ue9(zl5Var);
    }
}
