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
import org.telegram.tgnet.TLRPC;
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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public class qx8 extends lc9 {
    public String E;
    public TLRPC.WebPage F;
    public boolean G;
    public px8[] c;
    public final e e;
    public final int f;
    public final Context h;
    public boolean x;
    public ns8 y;
    public final ArrayList d = new ArrayList();
    public ArrayList n = new ArrayList();
    public ArrayList r = new ArrayList();
    public ArrayList s = new ArrayList();
    public final ArrayList w = new ArrayList();

    public qx8(e eVar, Context context) {
        this.e = eVar;
        this.f = eVar.getCurrentAccount();
        this.h = context;
        this.c = I(eVar);
        K();
    }

    public static boolean F(int i, int i2) {
        if (!ah7.s1(i).N3() || ygc.h(i).p()) {
            return i2 == -1 || ah7.s1(i).G0.get(i2, -1) != -1;
        }
        return false;
    }

    public static boolean G(int i, int i2) {
        if (i2 < 1000 || i2 > 1009) {
            return true;
        }
        if (DictationAsr.F(i)) {
            return i2 != 1006 || DictationAsr.l();
        }
        return false;
    }

    public static px8[] I(final e eVar) {
        px8 px8Var;
        px8 px8Var2;
        px8 px8Var3;
        px8 px8Var4;
        px8 px8Var5;
        px8 px8Var6;
        px8 px8Var7;
        px8 px8Var8;
        px8 px8Var9;
        px8 px8Var10;
        px8 px8Var11;
        px8 px8Var12;
        final byte b;
        px8 px8Var13;
        px8 px8Var14;
        px8 px8Var15;
        px8 px8Var16;
        px8 px8Var17;
        px8 px8Var18;
        final byte b2;
        px8 px8Var19;
        px8 px8Var20;
        px8 px8Var21;
        final int currentAccount = eVar.getCurrentAccount();
        px8 px8Var22 = new px8(500, qf6.L0(2131751221), 0, new ns8(eVar, eVar.getResourceProvider(), (byte) 18));
        final byte b3 = 19;
        px8 px8Var23 = new px8(501, qf6.L0(2131752510), 0, new Runnable() { // from class: lx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b4 = b3;
                int i = 0;
                e eVar2 = eVar;
                switch (b4) {
                    case 0:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.b0(360928);
                        pc6Var.a0(32768);
                        break;
                    case 1:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.a0(1024);
                        break;
                    case 4:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(2048);
                        break;
                    case 5:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        while (true) {
                            ArrayList arrayList = pc6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((jc6) arrayList.get(i)).f) {
                                pc6Var5.b.j1(new eh(pc6Var5, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        break;
                    case 11:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131743877, null));
                        break;
                    case 12:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131746497, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 18:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(3);
                        pc6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new u8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
                        break;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                }
            }
        });
        px8Var23.h = "tg://settings/edit/change-number";
        final byte b4 = 1;
        px8 px8Var24 = new px8(502, qf6.L0(2131754461), 0, new Runnable() { // from class: nx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b4;
                int i = 0;
                e eVar2 = eVar;
                switch (b5) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (ygc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new tl6(i));
                }
            }
        });
        px8Var24.h = "tg://settings/edit/add-account";
        final byte b5 = 12;
        px8 px8Var25 = new px8(1, qf6.L0(2131747636), R.drawable.msg_notifications, new Runnable() { // from class: nx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b5;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (ygc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new tl6(i));
                }
            }
        });
        px8Var25.h = "tg://settings/notifications";
        final byte b6 = 24;
        px8 px8Var26 = new px8(2, qf6.L0(2131747592), qf6.L0(2131747636), R.drawable.msg_notifications, new Runnable() { // from class: nx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b6;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (ygc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new tl6(i));
                }
            }
        });
        px8Var26.h = "tg://settings/notifications/private-chats";
        px8 px8Var27 = new px8(3, qf6.L0(2131747621), qf6.L0(2131747636), R.drawable.msg_notifications, new bx1(eVar, (byte) 10));
        px8Var27.h = "tg://settings/notifications/groups";
        px8 px8Var28 = new px8(4, qf6.L0(2131747635), qf6.L0(2131747636), R.drawable.msg_notifications, new bx1(eVar, (byte) 22));
        px8Var28.h = "tg://settings/notifications/channels";
        final byte b7 = 4;
        px8 px8Var29 = new px8(5, qf6.L0(2131742915), "callsSectionRow", qf6.L0(2131747636), R.drawable.msg_notifications, new Runnable() { // from class: jx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b8 = b7;
                e eVar2 = eVar;
                switch (b8) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        ep9.n(0, eVar2);
                        break;
                    case 2:
                        ep9.n(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new oua());
                        break;
                    case 14:
                        eVar2.presentFragment(new oua());
                        break;
                    case 15:
                        eVar2.presentFragment(new oua());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        oua ouaVar = new oua();
                        ouaVar.s = (byte) 6;
                        ouaVar.g0();
                        eVar2.presentFragment(ouaVar);
                        break;
                    case 18:
                        oua ouaVar2 = new oua();
                        ouaVar2.s = (byte) 2;
                        ouaVar2.g0();
                        eVar2.presentFragment(ouaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        oua ouaVar3 = new oua();
                        ouaVar3.s = (byte) 1;
                        ouaVar3.g0();
                        eVar2.presentFragment(ouaVar3);
                        break;
                    case 21:
                        oua ouaVar4 = new oua();
                        ouaVar4.s = (byte) 4;
                        ouaVar4.g0();
                        eVar2.presentFragment(ouaVar4);
                        break;
                    case 22:
                        oua ouaVar5 = new oua();
                        ouaVar5.s = (byte) 3;
                        ouaVar5.g0();
                        eVar2.presentFragment(ouaVar5);
                        break;
                    case 23:
                        oua ouaVar6 = new oua();
                        ouaVar6.s = (byte) 10;
                        ouaVar6.g0();
                        eVar2.presentFragment(ouaVar6);
                        break;
                    case 24:
                        oua ouaVar7 = new oua();
                        ouaVar7.s = (byte) 11;
                        ouaVar7.g0();
                        eVar2.presentFragment(ouaVar7);
                        break;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        dq8 dq8Var = new dq8(eVar2, 0, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                }
            }
        });
        final byte b8 = 16;
        px8 px8Var30 = new px8(6, qf6.L0(2131753718), "badgeNumberSection", qf6.L0(2131747636), R.drawable.msg_notifications, new Runnable() { // from class: jx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b82 = b8;
                e eVar2 = eVar;
                switch (b82) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        ep9.n(0, eVar2);
                        break;
                    case 2:
                        ep9.n(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new oua());
                        break;
                    case 14:
                        eVar2.presentFragment(new oua());
                        break;
                    case 15:
                        eVar2.presentFragment(new oua());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        oua ouaVar = new oua();
                        ouaVar.s = (byte) 6;
                        ouaVar.g0();
                        eVar2.presentFragment(ouaVar);
                        break;
                    case 18:
                        oua ouaVar2 = new oua();
                        ouaVar2.s = (byte) 2;
                        ouaVar2.g0();
                        eVar2.presentFragment(ouaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        oua ouaVar3 = new oua();
                        ouaVar3.s = (byte) 1;
                        ouaVar3.g0();
                        eVar2.presentFragment(ouaVar3);
                        break;
                    case 21:
                        oua ouaVar4 = new oua();
                        ouaVar4.s = (byte) 4;
                        ouaVar4.g0();
                        eVar2.presentFragment(ouaVar4);
                        break;
                    case 22:
                        oua ouaVar5 = new oua();
                        ouaVar5.s = (byte) 3;
                        ouaVar5.g0();
                        eVar2.presentFragment(ouaVar5);
                        break;
                    case 23:
                        oua ouaVar6 = new oua();
                        ouaVar6.s = (byte) 10;
                        ouaVar6.g0();
                        eVar2.presentFragment(ouaVar6);
                        break;
                    case 24:
                        oua ouaVar7 = new oua();
                        ouaVar7.s = (byte) 11;
                        ouaVar7.g0();
                        eVar2.presentFragment(ouaVar7);
                        break;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        dq8 dq8Var = new dq8(eVar2, 0, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                }
            }
        });
        final byte b9 = 28;
        px8 px8Var31 = new px8(7, qf6.L0(2131748965), "inappSectionRow", qf6.L0(2131747636), R.drawable.msg_notifications, new Runnable() { // from class: jx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b82 = b9;
                e eVar2 = eVar;
                switch (b82) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        ep9.n(0, eVar2);
                        break;
                    case 2:
                        ep9.n(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new oua());
                        break;
                    case 14:
                        eVar2.presentFragment(new oua());
                        break;
                    case 15:
                        eVar2.presentFragment(new oua());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        oua ouaVar = new oua();
                        ouaVar.s = (byte) 6;
                        ouaVar.g0();
                        eVar2.presentFragment(ouaVar);
                        break;
                    case 18:
                        oua ouaVar2 = new oua();
                        ouaVar2.s = (byte) 2;
                        ouaVar2.g0();
                        eVar2.presentFragment(ouaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        oua ouaVar3 = new oua();
                        ouaVar3.s = (byte) 1;
                        ouaVar3.g0();
                        eVar2.presentFragment(ouaVar3);
                        break;
                    case 21:
                        oua ouaVar4 = new oua();
                        ouaVar4.s = (byte) 4;
                        ouaVar4.g0();
                        eVar2.presentFragment(ouaVar4);
                        break;
                    case 22:
                        oua ouaVar5 = new oua();
                        ouaVar5.s = (byte) 3;
                        ouaVar5.g0();
                        eVar2.presentFragment(ouaVar5);
                        break;
                    case 23:
                        oua ouaVar6 = new oua();
                        ouaVar6.s = (byte) 10;
                        ouaVar6.g0();
                        eVar2.presentFragment(ouaVar6);
                        break;
                    case 24:
                        oua ouaVar7 = new oua();
                        ouaVar7.s = (byte) 11;
                        ouaVar7.g0();
                        eVar2.presentFragment(ouaVar7);
                        break;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        dq8 dq8Var = new dq8(eVar2, 0, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                }
            }
        });
        px8 px8Var32 = new px8(8, qf6.L0(2131751747), "contactJoinedRow", qf6.L0(2131747636), R.drawable.msg_notifications, new bx1(eVar, (byte) 27));
        px8Var32.h = "tg://settings/notifications/new-contacts";
        final byte b10 = 8;
        px8 px8Var33 = new px8(9, qf6.L0(2131746942), "pinnedMessageRow", qf6.L0(2131747636), R.drawable.msg_notifications, new Runnable() { // from class: kx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b11 = b10;
                e eVar2 = eVar;
                switch (b11) {
                    case 0:
                        dq8 dq8Var = new dq8(eVar2, 11, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                    case 1:
                        dq8 dq8Var2 = new dq8(eVar2, 1, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
                        break;
                    case 2:
                        dq8 dq8Var3 = new dq8(eVar2, 2, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        break;
                    case 3:
                        dq8 dq8Var4 = new dq8(eVar2, 8, false);
                        dq8Var4.A0();
                        eVar2.showDialog(dq8Var4);
                        break;
                    case 4:
                        dq8 dq8Var5 = new dq8(eVar2, 3, false);
                        dq8Var5.A0();
                        eVar2.showDialog(dq8Var5);
                        break;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 6:
                        dq8 dq8Var6 = new dq8(eVar2, 4, false);
                        dq8Var6.A0();
                        eVar2.showDialog(dq8Var6);
                        break;
                    case 7:
                        dq8 dq8Var7 = new dq8(eVar2, 5, false);
                        dq8Var7.A0();
                        eVar2.showDialog(dq8Var7);
                        break;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        dq8 dq8Var8 = new dq8(eVar2, 9, false);
                        dq8Var8.A0();
                        eVar2.showDialog(dq8Var8);
                        break;
                    case 10:
                        dq8 dq8Var9 = new dq8(eVar2, 6, false);
                        dq8Var9.A0();
                        eVar2.showDialog(dq8Var9);
                        break;
                    case 11:
                        dq8 dq8Var10 = new dq8(eVar2, 7, false);
                        dq8Var10.A0();
                        eVar2.showDialog(dq8Var10);
                        break;
                    case 12:
                        dq8 dq8Var11 = new dq8(eVar2, 10, false);
                        dq8Var11.A0();
                        eVar2.showDialog(dq8Var11);
                        break;
                    case 13:
                        dq8 dq8Var12 = new dq8(eVar2, 12, false);
                        dq8Var12.A0();
                        eVar2.showDialog(dq8Var12);
                        break;
                    case 14:
                        eVar2.presentFragment(new pc6());
                        break;
                    case 15:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.a0(3);
                        break;
                    case 16:
                        eVar2.presentFragment(new us(0));
                        break;
                    case 17:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.b0(3);
                        pc6Var2.a0(1);
                        break;
                    case 18:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.b0(3);
                        pc6Var3.a0(2);
                        break;
                    case 19:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(28700);
                        break;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 21:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        pc6Var5.b0(28700);
                        pc6Var5.a0(16388);
                        break;
                    case 22:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(28700);
                        pc6Var6.a0(8200);
                        break;
                    case 23:
                        pc6 pc6Var7 = new pc6();
                        eVar2.presentFragment(pc6Var7);
                        pc6Var7.b0(28700);
                        pc6Var7.a0(4112);
                        break;
                    case 24:
                        pc6 pc6Var8 = new pc6();
                        eVar2.presentFragment(pc6Var8);
                        pc6Var8.a0(360928);
                        break;
                    case 25:
                        pc6 pc6Var9 = new pc6();
                        eVar2.presentFragment(pc6Var9);
                        pc6Var9.b0(360928);
                        pc6Var9.a0(32);
                        break;
                    case 26:
                        pc6 pc6Var10 = new pc6();
                        eVar2.presentFragment(pc6Var10);
                        pc6Var10.b0(360928);
                        pc6Var10.a0(64);
                        break;
                    case 27:
                        eVar2.presentFragment(new us(1));
                        break;
                    case 28:
                        pc6 pc6Var11 = new pc6();
                        eVar2.presentFragment(pc6Var11);
                        pc6Var11.b0(360928);
                        pc6Var11.a0(128);
                        break;
                    default:
                        pc6 pc6Var12 = new pc6();
                        eVar2.presentFragment(pc6Var12);
                        pc6Var12.b0(360928);
                        pc6Var12.a0(256);
                        break;
                }
            }
        });
        px8Var33.h = "tg://settings/notifications/pinned-messages";
        final byte b11 = 20;
        px8 px8Var34 = new px8(10, qf6.L0(2131745824), "resetNotificationsRow", qf6.L0(2131747636), R.drawable.msg_notifications, new Runnable() { // from class: kx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b11;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        dq8 dq8Var = new dq8(eVar2, 11, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                    case 1:
                        dq8 dq8Var2 = new dq8(eVar2, 1, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
                        break;
                    case 2:
                        dq8 dq8Var3 = new dq8(eVar2, 2, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        break;
                    case 3:
                        dq8 dq8Var4 = new dq8(eVar2, 8, false);
                        dq8Var4.A0();
                        eVar2.showDialog(dq8Var4);
                        break;
                    case 4:
                        dq8 dq8Var5 = new dq8(eVar2, 3, false);
                        dq8Var5.A0();
                        eVar2.showDialog(dq8Var5);
                        break;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 6:
                        dq8 dq8Var6 = new dq8(eVar2, 4, false);
                        dq8Var6.A0();
                        eVar2.showDialog(dq8Var6);
                        break;
                    case 7:
                        dq8 dq8Var7 = new dq8(eVar2, 5, false);
                        dq8Var7.A0();
                        eVar2.showDialog(dq8Var7);
                        break;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        dq8 dq8Var8 = new dq8(eVar2, 9, false);
                        dq8Var8.A0();
                        eVar2.showDialog(dq8Var8);
                        break;
                    case 10:
                        dq8 dq8Var9 = new dq8(eVar2, 6, false);
                        dq8Var9.A0();
                        eVar2.showDialog(dq8Var9);
                        break;
                    case 11:
                        dq8 dq8Var10 = new dq8(eVar2, 7, false);
                        dq8Var10.A0();
                        eVar2.showDialog(dq8Var10);
                        break;
                    case 12:
                        dq8 dq8Var11 = new dq8(eVar2, 10, false);
                        dq8Var11.A0();
                        eVar2.showDialog(dq8Var11);
                        break;
                    case 13:
                        dq8 dq8Var12 = new dq8(eVar2, 12, false);
                        dq8Var12.A0();
                        eVar2.showDialog(dq8Var12);
                        break;
                    case 14:
                        eVar2.presentFragment(new pc6());
                        break;
                    case 15:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.a0(3);
                        break;
                    case 16:
                        eVar2.presentFragment(new us(0));
                        break;
                    case 17:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.b0(3);
                        pc6Var2.a0(1);
                        break;
                    case 18:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.b0(3);
                        pc6Var3.a0(2);
                        break;
                    case 19:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(28700);
                        break;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 21:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        pc6Var5.b0(28700);
                        pc6Var5.a0(16388);
                        break;
                    case 22:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(28700);
                        pc6Var6.a0(8200);
                        break;
                    case 23:
                        pc6 pc6Var7 = new pc6();
                        eVar2.presentFragment(pc6Var7);
                        pc6Var7.b0(28700);
                        pc6Var7.a0(4112);
                        break;
                    case 24:
                        pc6 pc6Var8 = new pc6();
                        eVar2.presentFragment(pc6Var8);
                        pc6Var8.a0(360928);
                        break;
                    case 25:
                        pc6 pc6Var9 = new pc6();
                        eVar2.presentFragment(pc6Var9);
                        pc6Var9.b0(360928);
                        pc6Var9.a0(32);
                        break;
                    case 26:
                        pc6 pc6Var10 = new pc6();
                        eVar2.presentFragment(pc6Var10);
                        pc6Var10.b0(360928);
                        pc6Var10.a0(64);
                        break;
                    case 27:
                        eVar2.presentFragment(new us(1));
                        break;
                    case 28:
                        pc6 pc6Var11 = new pc6();
                        eVar2.presentFragment(pc6Var11);
                        pc6Var11.b0(360928);
                        pc6Var11.a0(128);
                        break;
                    default:
                        pc6 pc6Var12 = new pc6();
                        eVar2.presentFragment(pc6Var12);
                        pc6Var12.b0(360928);
                        pc6Var12.a0(256);
                        break;
                }
            }
        });
        px8Var34.h = "tg://settings/notifications/reset";
        final byte b12 = 2;
        px8 px8Var35 = new px8(11, qf6.L0(2131747590), "notificationsServiceRow", qf6.L0(2131747636), R.drawable.msg_notifications, new Runnable() { // from class: lx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b12;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.b0(360928);
                        pc6Var.a0(32768);
                        break;
                    case 1:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.a0(1024);
                        break;
                    case 4:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(2048);
                        break;
                    case 5:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        while (true) {
                            ArrayList arrayList = pc6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((jc6) arrayList.get(i)).f) {
                                pc6Var5.b.j1(new eh(pc6Var5, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        break;
                    case 11:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131743877, null));
                        break;
                    case 12:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131746497, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 18:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(3);
                        pc6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new u8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
                        break;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                }
            }
        });
        final byte b13 = 13;
        px8 px8Var36 = new px8(12, qf6.L0(2131747589), "notificationsServiceConnectionRow", qf6.L0(2131747636), R.drawable.msg_notifications, new Runnable() { // from class: lx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b13;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.b0(360928);
                        pc6Var.a0(32768);
                        break;
                    case 1:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.a0(1024);
                        break;
                    case 4:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(2048);
                        break;
                    case 5:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        while (true) {
                            ArrayList arrayList = pc6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((jc6) arrayList.get(i)).f) {
                                pc6Var5.b.j1(new eh(pc6Var5, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        break;
                    case 11:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131743877, null));
                        break;
                    case 12:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131746497, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 18:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(3);
                        pc6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new u8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
                        break;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                }
            }
        });
        final byte b14 = 14;
        px8 px8Var37 = new px8(13, qf6.L0(2131745987), "repeatRow", qf6.L0(2131747636), R.drawable.msg_notifications, new Runnable() { // from class: lx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b14;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.b0(360928);
                        pc6Var.a0(32768);
                        break;
                    case 1:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.a0(1024);
                        break;
                    case 4:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(2048);
                        break;
                    case 5:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        while (true) {
                            ArrayList arrayList = pc6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((jc6) arrayList.get(i)).f) {
                                pc6Var5.b.j1(new eh(pc6Var5, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        break;
                    case 11:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131743877, null));
                        break;
                    case 12:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131746497, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 18:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(3);
                        pc6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new u8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
                        break;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                }
            }
        });
        final byte b15 = 15;
        px8 px8Var38 = new px8(100, qf6.L0(2131746487), R.drawable.msg_secret, new Runnable() { // from class: lx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b15;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.b0(360928);
                        pc6Var.a0(32768);
                        break;
                    case 1:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.a0(1024);
                        break;
                    case 4:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(2048);
                        break;
                    case 5:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        while (true) {
                            ArrayList arrayList = pc6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((jc6) arrayList.get(i)).f) {
                                pc6Var5.b.j1(new eh(pc6Var5, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        break;
                    case 11:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131743877, null));
                        break;
                    case 12:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131746497, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 18:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(3);
                        pc6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new u8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
                        break;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                }
            }
        });
        px8Var38.h = "tg://settings/privacy";
        final byte b16 = 16;
        px8 px8Var39 = new px8(es7.t1, qf6.L0(2131743577), qf6.L0(2131746487), R.drawable.msg2_secret, new Runnable() { // from class: lx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b16;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.b0(360928);
                        pc6Var.a0(32768);
                        break;
                    case 1:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.a0(1024);
                        break;
                    case 4:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(2048);
                        break;
                    case 5:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        while (true) {
                            ArrayList arrayList = pc6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((jc6) arrayList.get(i)).f) {
                                pc6Var5.b.j1(new eh(pc6Var5, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        break;
                    case 11:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131743877, null));
                        break;
                    case 12:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131746497, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 18:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(3);
                        pc6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new u8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
                        break;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                }
            }
        });
        px8Var39.h = "tg://settings/privacy/2sv";
        final byte b17 = 0;
        px8 px8Var40 = new px8(es7.H1, qf6.L0(2131753835), qf6.L0(2131746487), R.drawable.msg2_secret, new Runnable() { // from class: mx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b18 = b17;
                e eVar2 = eVar;
                int i = currentAccount;
                switch (b18) {
                    case 0:
                        if (ygc.h(i).q0 >= 0) {
                            eVar2.presentFragment(new u70());
                            break;
                        }
                        break;
                    default:
                        if (!ygc.h(i).p()) {
                            c41 b0 = c41.b0(eVar2);
                            b0.getClass();
                            b31 b31Var = new b31(b0.X(), null);
                            byte b19 = 0;
                            b31Var.h(R.raw.voip_muted, new String[0]);
                            String M0 = qf6.M0(2131746471, null);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                            int indexOf = M0.indexOf(42);
                            int lastIndexOf = M0.lastIndexOf(42);
                            if (indexOf >= 0) {
                                spannableStringBuilder.replace(indexOf, lastIndexOf + 1, (CharSequence) M0.substring(indexOf + 1, lastIndexOf));
                                spannableStringBuilder.setSpan(new z31(b0, b19), indexOf, lastIndexOf - 1, 33);
                            }
                            b31Var.b.setText(spannableStringBuilder);
                            b31Var.b.setSingleLine(false);
                            b31Var.b.setMaxLines(2);
                            b0.b(b31Var, 2750).j();
                            break;
                        } else {
                            eVar2.presentFragment(new PrivacyControlActivity(8, true));
                            break;
                        }
                }
            }
        });
        px8Var40.h = "tg://settings/privacy/auto-delete";
        final byte b18 = 17;
        px8 px8Var41 = new px8(es7.s1, qf6.L0(2131747371), qf6.L0(2131746487), R.drawable.msg2_secret, new Runnable() { // from class: lx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b18;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.b0(360928);
                        pc6Var.a0(32768);
                        break;
                    case 1:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.a0(1024);
                        break;
                    case 4:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(2048);
                        break;
                    case 5:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        while (true) {
                            ArrayList arrayList = pc6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((jc6) arrayList.get(i)).f) {
                                pc6Var5.b.j1(new eh(pc6Var5, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        break;
                    case 11:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131743877, null));
                        break;
                    case 12:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131746497, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 18:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(3);
                        pc6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new u8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
                        break;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                }
            }
        });
        px8Var41.h = "tg://settings/privacy/passcode";
        px8 px8Var42 = null;
        if (mka.h1) {
            px8Var = px8Var39;
            final byte b19 = 20;
            px8Var2 = new px8(es7.I1, qf6.L0(2131751159), "emailLoginRow", qf6.L0(2131746487), R.drawable.msg2_secret, new Runnable() { // from class: lx8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b42 = b19;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b42) {
                        case 0:
                            pc6 pc6Var = new pc6();
                            eVar2.presentFragment(pc6Var);
                            pc6Var.b0(360928);
                            pc6Var.a0(32768);
                            break;
                        case 1:
                            pc6 pc6Var2 = new pc6();
                            eVar2.presentFragment(pc6Var2);
                            pc6Var2.a0(512);
                            break;
                        case 2:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 3:
                            pc6 pc6Var3 = new pc6();
                            eVar2.presentFragment(pc6Var3);
                            pc6Var3.a0(1024);
                            break;
                        case 4:
                            pc6 pc6Var4 = new pc6();
                            eVar2.presentFragment(pc6Var4);
                            pc6Var4.a0(2048);
                            break;
                        case 5:
                            pc6 pc6Var5 = new pc6();
                            eVar2.presentFragment(pc6Var5);
                            while (true) {
                                ArrayList arrayList = pc6Var5.s;
                                if (i >= arrayList.size()) {
                                    break;
                                } else if (((jc6) arrayList.get(i)).f) {
                                    pc6Var5.b.j1(new eh(pc6Var5, i, (byte) 11));
                                    break;
                                } else {
                                    i++;
                                }
                            }
                        case 6:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            break;
                        case 7:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            break;
                        case 8:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 9:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            break;
                        case 10:
                            eVar2.showDialog(rj.R(eVar2, null));
                            break;
                        case 11:
                            l11.u(eVar2.getParentActivity(), qf6.M0(2131743877, null));
                            break;
                        case 12:
                            l11.u(eVar2.getParentActivity(), qf6.M0(2131746497, null));
                            break;
                        case 13:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 14:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 15:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            break;
                        case 16:
                            eVar2.presentFragment(new TwoStepVerificationActivity());
                            break;
                        case 17:
                            eVar2.presentFragment(PasscodeActivity.n0());
                            break;
                        case 18:
                            pc6 pc6Var6 = new pc6();
                            eVar2.presentFragment(pc6Var6);
                            pc6Var6.b0(3);
                            pc6Var6.a0(2);
                            break;
                        case 19:
                            eVar2.presentFragment(new u8(3));
                            break;
                        case 20:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            break;
                        case 21:
                            dt8 dt8Var = new dt8();
                            dt8Var.getMessagesController().F0(true);
                            eVar2.presentFragment(dt8Var);
                            break;
                        case 22:
                            eVar2.presentFragment(new SessionsActivity(0));
                            break;
                        case 23:
                            eVar2.presentFragment(new PrivacyControlActivity(6, true));
                            break;
                        case 24:
                            eVar2.presentFragment(new PrivacyControlActivity(0, true));
                            break;
                        case 25:
                            eVar2.presentFragment(new PrivacyControlActivity(4, true));
                            break;
                        case 26:
                            eVar2.presentFragment(new PrivacyControlActivity(5, true));
                            break;
                        case 27:
                            eVar2.presentFragment(new PrivacyControlActivity(3, true));
                            break;
                        case 28:
                            eVar2.presentFragment(new PrivacyControlActivity(2, true));
                            break;
                        default:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            break;
                    }
                }
            });
            px8Var2.h = "tg://settings/privacy/login-email";
        } else {
            px8Var = px8Var39;
            px8Var2 = null;
        }
        final byte b20 = 21;
        px8 px8Var43 = new px8(101, qf6.L0(2131753666), qf6.L0(2131746487), R.drawable.msg_secret, new Runnable() { // from class: lx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b20;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.b0(360928);
                        pc6Var.a0(32768);
                        break;
                    case 1:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.a0(1024);
                        break;
                    case 4:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(2048);
                        break;
                    case 5:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        while (true) {
                            ArrayList arrayList = pc6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((jc6) arrayList.get(i)).f) {
                                pc6Var5.b.j1(new eh(pc6Var5, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        break;
                    case 11:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131743877, null));
                        break;
                    case 12:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131746497, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 18:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(3);
                        pc6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new u8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
                        break;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                }
            }
        });
        px8Var43.h = "tg://settings/privacy/blocked";
        final byte b21 = 22;
        px8 px8Var44 = new px8(es7.u1, qf6.L0(2131745264), R.drawable.msg2_secret, new Runnable() { // from class: lx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b21;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.b0(360928);
                        pc6Var.a0(32768);
                        break;
                    case 1:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.a0(1024);
                        break;
                    case 4:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(2048);
                        break;
                    case 5:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        while (true) {
                            ArrayList arrayList = pc6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((jc6) arrayList.get(i)).f) {
                                pc6Var5.b.j1(new eh(pc6Var5, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        break;
                    case 11:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131743877, null));
                        break;
                    case 12:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131746497, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 18:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(3);
                        pc6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new u8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
                        break;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                }
            }
        });
        px8Var44.h = "tg://settings/devices";
        final byte b22 = 23;
        px8 px8Var45 = new px8(es7.p1, qf6.L0(2131746506), qf6.L0(2131746487), R.drawable.msg_secret, new Runnable() { // from class: lx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b22;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.b0(360928);
                        pc6Var.a0(32768);
                        break;
                    case 1:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.a0(1024);
                        break;
                    case 4:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(2048);
                        break;
                    case 5:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        while (true) {
                            ArrayList arrayList = pc6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((jc6) arrayList.get(i)).f) {
                                pc6Var5.b.j1(new eh(pc6Var5, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        break;
                    case 11:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131743877, null));
                        break;
                    case 12:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131746497, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 18:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(3);
                        pc6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new u8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
                        break;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                }
            }
        });
        px8Var45.h = "tg://settings/privacy/phone-number/";
        final byte b23 = 24;
        px8 px8Var46 = new px8(es7.m1, qf6.L0(2131746531), qf6.L0(2131746487), R.drawable.msg_secret, new Runnable() { // from class: lx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b23;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.b0(360928);
                        pc6Var.a0(32768);
                        break;
                    case 1:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.a0(1024);
                        break;
                    case 4:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(2048);
                        break;
                    case 5:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        while (true) {
                            ArrayList arrayList = pc6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((jc6) arrayList.get(i)).f) {
                                pc6Var5.b.j1(new eh(pc6Var5, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        break;
                    case 11:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131743877, null));
                        break;
                    case 12:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131746497, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 18:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(3);
                        pc6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new u8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
                        break;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                }
            }
        });
        px8Var46.h = "tg://settings/privacy/last-seen";
        final byte b24 = 25;
        px8 px8Var47 = new px8(es7.n1, qf6.L0(2131746493), qf6.L0(2131746487), R.drawable.msg_secret, new Runnable() { // from class: lx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b24;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.b0(360928);
                        pc6Var.a0(32768);
                        break;
                    case 1:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.a0(1024);
                        break;
                    case 4:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(2048);
                        break;
                    case 5:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        while (true) {
                            ArrayList arrayList = pc6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((jc6) arrayList.get(i)).f) {
                                pc6Var5.b.j1(new eh(pc6Var5, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        break;
                    case 11:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131743877, null));
                        break;
                    case 12:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131746497, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 18:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(3);
                        pc6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new u8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
                        break;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                }
            }
        });
        px8Var47.h = "tg://settings/privacy/profile-photos";
        final byte b25 = 26;
        px8 px8Var48 = new px8(es7.o1, qf6.L0(2131746553), qf6.L0(2131746487), R.drawable.msg_secret, new Runnable() { // from class: lx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b25;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.b0(360928);
                        pc6Var.a0(32768);
                        break;
                    case 1:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.a0(1024);
                        break;
                    case 4:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(2048);
                        break;
                    case 5:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        while (true) {
                            ArrayList arrayList = pc6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((jc6) arrayList.get(i)).f) {
                                pc6Var5.b.j1(new eh(pc6Var5, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        break;
                    case 11:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131743877, null));
                        break;
                    case 12:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131746497, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 18:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(3);
                        pc6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new u8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
                        break;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                }
            }
        });
        px8Var48.h = "tg://settings/privacy/forwards";
        final byte b26 = 27;
        px8 px8Var49 = new px8(es7.F1, qf6.L0(2131746516), qf6.L0(2131746487), R.drawable.msg_secret, new Runnable() { // from class: lx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b26;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.b0(360928);
                        pc6Var.a0(32768);
                        break;
                    case 1:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.a0(1024);
                        break;
                    case 4:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(2048);
                        break;
                    case 5:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        while (true) {
                            ArrayList arrayList = pc6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((jc6) arrayList.get(i)).f) {
                                pc6Var5.b.j1(new eh(pc6Var5, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        break;
                    case 11:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131743877, null));
                        break;
                    case 12:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131746497, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 18:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(3);
                        pc6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new u8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
                        break;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                }
            }
        });
        px8Var49.h = "tg://settings/privacy/calls/p2p";
        final byte b27 = 28;
        px8 px8Var50 = new px8(es7.q1, qf6.L0(2131752569), qf6.L0(2131746487), R.drawable.msg_secret, new Runnable() { // from class: lx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b27;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.b0(360928);
                        pc6Var.a0(32768);
                        break;
                    case 1:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.a0(1024);
                        break;
                    case 4:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(2048);
                        break;
                    case 5:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        while (true) {
                            ArrayList arrayList = pc6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((jc6) arrayList.get(i)).f) {
                                pc6Var5.b.j1(new eh(pc6Var5, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        break;
                    case 11:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131743877, null));
                        break;
                    case 12:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131746497, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 18:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(3);
                        pc6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new u8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
                        break;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                }
            }
        });
        px8Var50.h = "tg://settings/privacy/calls";
        final byte b28 = 0;
        px8 px8Var51 = new px8(es7.r1, qf6.L0(2131746533), qf6.L0(2131746487), R.drawable.msg_secret, new Runnable() { // from class: nx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b28;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (ygc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new tl6(i));
                }
            }
        });
        px8Var51.h = "tg://settings/privacy/invites";
        final byte b29 = 1;
        px8 px8Var52 = new px8(es7.G1, qf6.L0(2131746474), qf6.L0(2131746487), R.drawable.msg_secret, new Runnable() { // from class: mx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b182 = b29;
                e eVar2 = eVar;
                int i = currentAccount;
                switch (b182) {
                    case 0:
                        if (ygc.h(i).q0 >= 0) {
                            eVar2.presentFragment(new u70());
                            break;
                        }
                        break;
                    default:
                        if (!ygc.h(i).p()) {
                            c41 b0 = c41.b0(eVar2);
                            b0.getClass();
                            b31 b31Var = new b31(b0.X(), null);
                            byte b192 = 0;
                            b31Var.h(R.raw.voip_muted, new String[0]);
                            String M0 = qf6.M0(2131746471, null);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                            int indexOf = M0.indexOf(42);
                            int lastIndexOf = M0.lastIndexOf(42);
                            if (indexOf >= 0) {
                                spannableStringBuilder.replace(indexOf, lastIndexOf + 1, (CharSequence) M0.substring(indexOf + 1, lastIndexOf));
                                spannableStringBuilder.setSpan(new z31(b0, b192), indexOf, lastIndexOf - 1, 33);
                            }
                            b31Var.b.setText(spannableStringBuilder);
                            b31Var.b.setSingleLine(false);
                            b31Var.b.setMaxLines(2);
                            b0.b(b31Var, 2750).j();
                            break;
                        } else {
                            eVar2.presentFragment(new PrivacyControlActivity(8, true));
                            break;
                        }
                }
            }
        });
        px8Var52.h = "tg://settings/privacy/voice";
        if (ah7.s1(currentAccount).n4.V0.f()) {
            px8Var3 = px8Var52;
            final byte b30 = 2;
            px8Var4 = new px8(121, qf6.L0(2131754156), "newChatsRow", qf6.L0(2131746487), R.drawable.msg2_secret, new Runnable() { // from class: nx8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b52 = b30;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b52) {
                        case 0:
                            eVar2.presentFragment(new PrivacyControlActivity(1, true));
                            return;
                        case 1:
                            break;
                        case 2:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 3:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 4:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 5:
                            eVar2.presentFragment(new SessionsActivity(1));
                            return;
                        case 6:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 7:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 8:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 9:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            return;
                        case 10:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 11:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 12:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 13:
                            eVar2.presentFragment(new SessionsActivity(0));
                            return;
                        case 14:
                            eVar2.presentFragment(new SessionsActivity(0));
                            return;
                        case 15:
                            SessionsActivity sessionsActivity = new SessionsActivity(0);
                            sessionsActivity.W = true;
                            eVar2.presentFragment(sessionsActivity);
                            return;
                        case 16:
                            eVar2.presentFragment(new DataSettingsActivity());
                            return;
                        case 17:
                            eVar2.presentFragment(new DataSettingsActivity());
                            return;
                        case 18:
                            eVar2.presentFragment(new y71());
                            return;
                        case 19:
                            eVar2.presentFragment(new y71());
                            return;
                        case 20:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            return;
                        case 21:
                            eVar2.presentFragment(new y71());
                            return;
                        case 22:
                            eVar2.presentFragment(new y71());
                            return;
                        case 23:
                            eVar2.presentFragment(new ab3());
                            return;
                        case 24:
                            eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                            return;
                        case 25:
                            eVar2.presentFragment(new DataSettingsActivity());
                            return;
                        case 26:
                            eVar2.presentFragment(new DataAutoDownloadActivity(0));
                            return;
                        case 27:
                            eVar2.presentFragment(new DataAutoDownloadActivity(1));
                            return;
                        case 28:
                            eVar2.presentFragment(new DataAutoDownloadActivity(2));
                            return;
                        default:
                            eVar2.presentFragment(new DataSettingsActivity());
                            return;
                    }
                    while (true) {
                        if (i >= 4) {
                            i = -1;
                        } else if (ygc.h(i).o()) {
                            i++;
                        }
                    }
                    if (i >= 0) {
                        eVar2.presentFragment(new tl6(i));
                    }
                }
            });
            px8Var4.h = "tg://settings/privacy/archive-and-mute";
        } else {
            px8Var3 = px8Var52;
            px8Var4 = null;
        }
        final byte b31 = 3;
        px8 px8Var53 = new px8(es7.w1, qf6.L0(2131751553), "deleteAccountRow", qf6.L0(2131746487), R.drawable.msg2_secret, new Runnable() { // from class: nx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b31;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (ygc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new tl6(i));
                }
            }
        });
        px8Var53.h = "tg://settings/privacy/self-destruct";
        final byte b32 = 4;
        px8 px8Var54 = new px8(es7.x1, qf6.L0(2131746513), "paymentsClearRow", qf6.L0(2131746487), R.drawable.msg2_secret, new Runnable() { // from class: nx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b32;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (ygc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new tl6(i));
                }
            }
        });
        px8Var54.h = "tg://settings/privacy/data-settings/clear-payment-info";
        final byte b33 = 5;
        px8 px8Var55 = new px8(es7.y1, qf6.L0(2131742453), qf6.L0(2131746487), R.drawable.msg2_secret, new Runnable() { // from class: nx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b33;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (ygc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new tl6(i));
                }
            }
        });
        px8Var55.h = "tg://settings/privacy/active-websites";
        final byte b34 = 6;
        px8 px8Var56 = new px8(es7.z1, qf6.L0(2131743933), "contactsDeleteRow", qf6.L0(2131746487), R.drawable.msg2_secret, new Runnable() { // from class: nx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b34;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (ygc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new tl6(i));
                }
            }
        });
        px8Var56.h = "tg://settings/privacy/data-settings/delete-synced";
        final byte b35 = 7;
        px8 px8Var57 = new px8(es7.A1, qf6.L0(2131743935), "contactsSyncRow", qf6.L0(2131746487), R.drawable.msg2_secret, new Runnable() { // from class: nx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b35;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (ygc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new tl6(i));
                }
            }
        });
        px8Var57.h = "tg://settings/privacy/data-settings/sync-contacts";
        final byte b36 = 8;
        px8 px8Var58 = new px8(es7.B1, qf6.L0(2131744049), "contactsSuggestRow", qf6.L0(2131746487), R.drawable.msg2_secret, new Runnable() { // from class: nx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b36;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (ygc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new tl6(i));
                }
            }
        });
        px8Var58.h = "tg://settings/privacy/data-settings/suggest-contacts";
        final byte b37 = 10;
        px8 px8Var59 = new px8(es7.C1, qf6.L0(2131748432), "secretMapRow", qf6.L0(2131746487), R.drawable.msg2_secret, new Runnable() { // from class: nx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b37;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (ygc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new tl6(i));
                }
            }
        });
        px8Var59.h = "tg://settings/privacy/data-settings/map-provider";
        final byte b38 = 11;
        px8 px8Var60 = new px8(es7.D1, qf6.L0(2131745397), "secretWebpageRow", qf6.L0(2131746487), R.drawable.msg2_secret, new Runnable() { // from class: nx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b38;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (ygc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new tl6(i));
                }
            }
        });
        px8Var60.h = "tg://settings/privacy/data-settings/link-previews";
        final byte b39 = 13;
        px8 px8Var61 = new px8(es7.E1, qf6.L0(2131751412), R.drawable.msg2_devices, new Runnable() { // from class: nx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b39;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (ygc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new tl6(i));
                }
            }
        });
        px8Var61.h = "tg://settings/devices";
        final byte b40 = 14;
        px8 px8Var62 = new px8(121, qf6.L0(2131743845), "terminateAllSessionsRow", qf6.L0(2131751412), R.drawable.msg2_devices, new Runnable() { // from class: nx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b40;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (ygc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new tl6(i));
                }
            }
        });
        px8Var62.h = "tg://settings/devices/terminate-sessions";
        final byte b41 = 15;
        px8 px8Var63 = new px8(es7.F1, qf6.L0(2131748660), qf6.L0(2131751412), R.drawable.msg2_devices, new Runnable() { // from class: nx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b41;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (ygc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new tl6(i));
                }
            }
        });
        px8Var63.h = "tg://settings/devices/link-desktop";
        final byte b42 = 16;
        px8 px8Var64 = new px8(es7.d3, qf6.L0(2131751634), R.drawable.msg2_data, new Runnable() { // from class: nx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b42;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (ygc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new tl6(i));
                }
            }
        });
        px8Var64.h = "tg://settings/privacy/data-settings";
        final byte b43 = 17;
        px8 px8Var65 = new px8(es7.e3, qf6.L0(2131751633), "usageSectionRow", qf6.L0(2131751634), R.drawable.msg2_data, new Runnable() { // from class: nx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b43;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (ygc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new tl6(i));
                }
            }
        });
        final byte b44 = 18;
        px8 px8Var66 = new px8(es7.f3, qf6.L0(2131744457), qf6.L0(2131751634), R.drawable.msg2_data, new Runnable() { // from class: nx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b44;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (ygc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new tl6(i));
                }
            }
        });
        px8Var66.h = "tg://settings/data/storage";
        final byte b45 = 19;
        px8 px8Var67 = new px8(203, qf6.L0(2131748806), "keepMediaRow", qf6.L0(2131751634), qf6.L0(2131744457), R.drawable.msg2_data, new Runnable() { // from class: nx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b45;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (ygc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new tl6(i));
                }
            }
        });
        final byte b46 = 21;
        px8 px8Var68 = new px8(es7.h3, qf6.L0(2131752032), "cacheRow", qf6.L0(2131751634), qf6.L0(2131744457), R.drawable.msg2_data, new Runnable() { // from class: nx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b46;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (ygc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new tl6(i));
                }
            }
        });
        final byte b47 = 22;
        px8 px8Var69 = new px8(es7.i3, qf6.L0(2131748517), "databaseRow", qf6.L0(2131751634), qf6.L0(2131744457), R.drawable.msg2_data, new Runnable() { // from class: nx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b47;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (ygc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new tl6(i));
                }
            }
        });
        final byte b48 = 23;
        px8 px8Var70 = new px8(es7.j3, qf6.L0(2131748041), qf6.L0(2131751634), R.drawable.msg2_data, new Runnable() { // from class: nx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b48;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (ygc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new tl6(i));
                }
            }
        });
        px8Var70.h = "tg://settings/data/usage";
        final byte b49 = 25;
        px8 px8Var71 = new px8(es7.k3, qf6.L0(2131753752), "mediaDownloadSectionRow", qf6.L0(2131751634), R.drawable.msg2_data, new Runnable() { // from class: nx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b49;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (ygc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new tl6(i));
                }
            }
        });
        final byte b50 = 26;
        px8 px8Var72 = new px8(es7.l3, qf6.L0(2131742426), qf6.L0(2131751634), R.drawable.msg2_data, new Runnable() { // from class: nx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b50;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (ygc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new tl6(i));
                }
            }
        });
        final byte b51 = 27;
        px8 px8Var73 = new px8(es7.m3, qf6.L0(2131742428), qf6.L0(2131751634), R.drawable.msg2_data, new Runnable() { // from class: nx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b51;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (ygc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new tl6(i));
                }
            }
        });
        final byte b52 = 28;
        px8 px8Var74 = new px8(210, qf6.L0(2131742427), qf6.L0(2131751634), R.drawable.msg2_data, new Runnable() { // from class: nx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b52;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (ygc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new tl6(i));
                }
            }
        });
        final byte b53 = 29;
        px8 px8Var75 = new px8(es7.n3, qf6.L0(2131745823), "resetDownloadRow", qf6.L0(2131751634), R.drawable.msg2_data, new Runnable() { // from class: nx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b53;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (ygc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new tl6(i));
                }
            }
        });
        px8Var75.h = "tg://settings/data/auto-download/reset";
        px8 px8Var76 = new px8(es7.r3, qf6.L0(2131744075), "streamSectionRow", qf6.L0(2131751634), R.drawable.msg2_data, new ox8(eVar, (byte) 0));
        px8 px8Var77 = new px8(es7.s3, qf6.L0(2131751101), "enableStreamRow", qf6.L0(2131751634), R.drawable.msg2_data, new bx1(eVar, (byte) 6));
        px8 px8Var78 = new px8(es7.t3, qf6.L0(2131752569), "callsSectionRow", qf6.L0(2131751634), R.drawable.msg2_data, new bx1(eVar, (byte) 7));
        px8 px8Var79 = new px8(es7.u3, qf6.L0(2131742865), "useLessDataForCallsRow", qf6.L0(2131751634), R.drawable.msg2_data, new bx1(eVar, (byte) 8));
        px8Var79.h = "tg://settings/data/use-less-data";
        px8 px8Var80 = new px8(es7.v3, qf6.L0(2131742894), "quickRepliesRow", qf6.L0(2131751634), R.drawable.msg2_data, new bx1(eVar, (byte) 9));
        px8 px8Var81 = new px8(es7.w3, qf6.L0(2131746315), qf6.L0(2131751634), R.drawable.msg2_data, new bx1(eVar, (byte) 11));
        px8Var81.h = "tg://settings/data/proxy";
        px8 px8Var82 = new px8(es7.v1, qf6.L0(2131746557), "clearDraftsRow", qf6.L0(2131751634), R.drawable.msg2_data, new bx1(eVar, (byte) 12));
        px8Var82.h = "tg://settings/privacy/data-settings/delete-cloud-drafts";
        px8 px8Var83 = new px8(es7.y3, qf6.L0(2131745642), "saveToGallerySectionRow", qf6.L0(2131751634), R.drawable.msg2_data, new bx1(eVar, (byte) 13));
        px8 px8Var84 = new px8(es7.z3, qf6.L0(2131745632), "saveToGalleryPeerRow", qf6.L0(2131751634), qf6.L0(2131745642), R.drawable.msg2_data, new bx1(eVar, (byte) 14));
        px8Var84.h = "tg://settings/data/save-to-photos/chats";
        px8 px8Var85 = new px8(es7.A3, qf6.L0(2131745639), "saveToGalleryGroupsRow", qf6.L0(2131751634), qf6.L0(2131745642), R.drawable.msg2_data, new bx1(eVar, (byte) 15));
        px8Var85.h = "tg://settings/data/save-to-photos/groups";
        px8 px8Var86 = new px8(es7.B3, qf6.L0(2131745641), "saveToGalleryChannelsRow", qf6.L0(2131751634), qf6.L0(2131745642), R.drawable.msg2_data, new bx1(eVar, (byte) 17));
        px8Var86.h = "tg://settings/data/save-to-photos/channels";
        px8 px8Var87 = new px8(es7.W4, qf6.L0(2131752167), R.drawable.msg2_discussion, new bx1(eVar, (byte) 18));
        px8Var87.h = "tg://settings/appearance/themes";
        px8 px8Var88 = new px8(es7.X4, qf6.L0(2131743828), "textSizeHeaderRow", qf6.L0(2131752167), R.drawable.msg2_discussion, new bx1(eVar, (byte) 19));
        px8Var88.h = "tg://settings/appearance/text-size";
        px8 px8Var89 = new px8(es7.Y4, qf6.L0(2131752523), qf6.L0(2131752167), R.drawable.msg2_discussion, new bx1(eVar, (byte) 20));
        px8Var89.h = "tg://settings/appearance/wallpapers";
        px8 px8Var90 = new px8(es7.Z4, qf6.L0(2131745251), null, qf6.L0(2131752167), qf6.L0(2131752201), R.drawable.msg2_discussion, new bx1(eVar, (byte) 21));
        px8 px8Var91 = new px8(es7.a5, qf6.L0(2131745820), "resetRow", qf6.L0(2131752167), qf6.L0(2131752201), R.drawable.msg2_discussion, new bx1(eVar, (byte) 23));
        px8 px8Var92 = new px8(es7.c5, qf6.L0(2131751968), "themeHeaderRow", qf6.L0(2131752167), R.drawable.msg2_discussion, new bx1(eVar, (byte) 24));
        px8 px8Var93 = new px8(es7.p5, qf6.L0(2131752851), null, qf6.L0(2131752167), R.drawable.msg2_discussion, new bx1(eVar, (byte) 25));
        px8 px8Var94 = new px8(es7.q5, qf6.L0(2131751669), "createNewThemeRow", qf6.L0(2131752167), qf6.L0(2131752851), R.drawable.msg2_discussion, new bx1(eVar, (byte) 26));
        px8Var94.h = "tg://settings/appearance/themes/create";
        px8 px8Var95 = new px8(es7.r5, qf6.L0(2131752813), "bubbleRadiusHeaderRow", qf6.L0(2131752167), R.drawable.msg2_discussion, new bx1(eVar, (byte) 28));
        px8Var95.h = "tg://settings/appearance/message-corners";
        px8 px8Var96 = new px8(es7.s5, qf6.L0(2131752182), "chatListHeaderRow", qf6.L0(2131752167), R.drawable.msg2_discussion, new bx1(eVar, (byte) 29));
        final byte b54 = 0;
        px8 px8Var97 = new px8(es7.t5, qf6.L0(2131752179), "swipeGestureHeaderRow", qf6.L0(2131752167), R.drawable.msg2_discussion, new Runnable() { // from class: jx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b82 = b54;
                e eVar2 = eVar;
                switch (b82) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        ep9.n(0, eVar2);
                        break;
                    case 2:
                        ep9.n(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new oua());
                        break;
                    case 14:
                        eVar2.presentFragment(new oua());
                        break;
                    case 15:
                        eVar2.presentFragment(new oua());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        oua ouaVar = new oua();
                        ouaVar.s = (byte) 6;
                        ouaVar.g0();
                        eVar2.presentFragment(ouaVar);
                        break;
                    case 18:
                        oua ouaVar2 = new oua();
                        ouaVar2.s = (byte) 2;
                        ouaVar2.g0();
                        eVar2.presentFragment(ouaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        oua ouaVar3 = new oua();
                        ouaVar3.s = (byte) 1;
                        ouaVar3.g0();
                        eVar2.presentFragment(ouaVar3);
                        break;
                    case 21:
                        oua ouaVar4 = new oua();
                        ouaVar4.s = (byte) 4;
                        ouaVar4.g0();
                        eVar2.presentFragment(ouaVar4);
                        break;
                    case 22:
                        oua ouaVar5 = new oua();
                        ouaVar5.s = (byte) 3;
                        ouaVar5.g0();
                        eVar2.presentFragment(ouaVar5);
                        break;
                    case 23:
                        oua ouaVar6 = new oua();
                        ouaVar6.s = (byte) 10;
                        ouaVar6.g0();
                        eVar2.presentFragment(ouaVar6);
                        break;
                    case 24:
                        oua ouaVar7 = new oua();
                        ouaVar7.s = (byte) 11;
                        ouaVar7.g0();
                        eVar2.presentFragment(ouaVar7);
                        break;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        dq8 dq8Var = new dq8(eVar2, 0, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                }
            }
        });
        final byte b55 = 1;
        px8 px8Var98 = new px8(es7.u5, qf6.L0(2131754225), "appIconHeaderRow", qf6.L0(2131752167), R.drawable.msg2_discussion, new Runnable() { // from class: jx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b82 = b55;
                e eVar2 = eVar;
                switch (b82) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        ep9.n(0, eVar2);
                        break;
                    case 2:
                        ep9.n(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new oua());
                        break;
                    case 14:
                        eVar2.presentFragment(new oua());
                        break;
                    case 15:
                        eVar2.presentFragment(new oua());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        oua ouaVar = new oua();
                        ouaVar.s = (byte) 6;
                        ouaVar.g0();
                        eVar2.presentFragment(ouaVar);
                        break;
                    case 18:
                        oua ouaVar2 = new oua();
                        ouaVar2.s = (byte) 2;
                        ouaVar2.g0();
                        eVar2.presentFragment(ouaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        oua ouaVar3 = new oua();
                        ouaVar3.s = (byte) 1;
                        ouaVar3.g0();
                        eVar2.presentFragment(ouaVar3);
                        break;
                    case 21:
                        oua ouaVar4 = new oua();
                        ouaVar4.s = (byte) 4;
                        ouaVar4.g0();
                        eVar2.presentFragment(ouaVar4);
                        break;
                    case 22:
                        oua ouaVar5 = new oua();
                        ouaVar5.s = (byte) 3;
                        ouaVar5.g0();
                        eVar2.presentFragment(ouaVar5);
                        break;
                    case 23:
                        oua ouaVar6 = new oua();
                        ouaVar6.s = (byte) 10;
                        ouaVar6.g0();
                        eVar2.presentFragment(ouaVar6);
                        break;
                    case 24:
                        oua ouaVar7 = new oua();
                        ouaVar7.s = (byte) 11;
                        ouaVar7.g0();
                        eVar2.presentFragment(ouaVar7);
                        break;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        dq8 dq8Var = new dq8(eVar2, 0, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                }
            }
        });
        px8Var98.h = "tg://settings/appearance/app-icon";
        final byte b56 = 2;
        px8 px8Var99 = new px8(es7.b5, qf6.L0(2131753769), qf6.L0(2131752167), R.drawable.msg2_discussion, new Runnable() { // from class: jx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b82 = b56;
                e eVar2 = eVar;
                switch (b82) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        ep9.n(0, eVar2);
                        break;
                    case 2:
                        ep9.n(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new oua());
                        break;
                    case 14:
                        eVar2.presentFragment(new oua());
                        break;
                    case 15:
                        eVar2.presentFragment(new oua());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        oua ouaVar = new oua();
                        ouaVar.s = (byte) 6;
                        ouaVar.g0();
                        eVar2.presentFragment(ouaVar);
                        break;
                    case 18:
                        oua ouaVar2 = new oua();
                        ouaVar2.s = (byte) 2;
                        ouaVar2.g0();
                        eVar2.presentFragment(ouaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        oua ouaVar3 = new oua();
                        ouaVar3.s = (byte) 1;
                        ouaVar3.g0();
                        eVar2.presentFragment(ouaVar3);
                        break;
                    case 21:
                        oua ouaVar4 = new oua();
                        ouaVar4.s = (byte) 4;
                        ouaVar4.g0();
                        eVar2.presentFragment(ouaVar4);
                        break;
                    case 22:
                        oua ouaVar5 = new oua();
                        ouaVar5.s = (byte) 3;
                        ouaVar5.g0();
                        eVar2.presentFragment(ouaVar5);
                        break;
                    case 23:
                        oua ouaVar6 = new oua();
                        ouaVar6.s = (byte) 10;
                        ouaVar6.g0();
                        eVar2.presentFragment(ouaVar6);
                        break;
                    case 24:
                        oua ouaVar7 = new oua();
                        ouaVar7.s = (byte) 11;
                        ouaVar7.g0();
                        eVar2.presentFragment(ouaVar7);
                        break;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        dq8 dq8Var = new dq8(eVar2, 0, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                }
            }
        });
        final byte b57 = 3;
        px8 px8Var100 = new px8(es7.y5, qf6.L0(2131747967), "nextMediaTapRow", qf6.L0(2131752167), R.drawable.msg2_discussion, new Runnable() { // from class: jx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b82 = b57;
                e eVar2 = eVar;
                switch (b82) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        ep9.n(0, eVar2);
                        break;
                    case 2:
                        ep9.n(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new oua());
                        break;
                    case 14:
                        eVar2.presentFragment(new oua());
                        break;
                    case 15:
                        eVar2.presentFragment(new oua());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        oua ouaVar = new oua();
                        ouaVar.s = (byte) 6;
                        ouaVar.g0();
                        eVar2.presentFragment(ouaVar);
                        break;
                    case 18:
                        oua ouaVar2 = new oua();
                        ouaVar2.s = (byte) 2;
                        ouaVar2.g0();
                        eVar2.presentFragment(ouaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        oua ouaVar3 = new oua();
                        ouaVar3.s = (byte) 1;
                        ouaVar3.g0();
                        eVar2.presentFragment(ouaVar3);
                        break;
                    case 21:
                        oua ouaVar4 = new oua();
                        ouaVar4.s = (byte) 4;
                        ouaVar4.g0();
                        eVar2.presentFragment(ouaVar4);
                        break;
                    case 22:
                        oua ouaVar5 = new oua();
                        ouaVar5.s = (byte) 3;
                        ouaVar5.g0();
                        eVar2.presentFragment(ouaVar5);
                        break;
                    case 23:
                        oua ouaVar6 = new oua();
                        ouaVar6.s = (byte) 10;
                        ouaVar6.g0();
                        eVar2.presentFragment(ouaVar6);
                        break;
                    case 24:
                        oua ouaVar7 = new oua();
                        ouaVar7.s = (byte) 11;
                        ouaVar7.g0();
                        eVar2.presentFragment(ouaVar7);
                        break;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        dq8 dq8Var = new dq8(eVar2, 0, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                }
            }
        });
        px8Var100.h = "tg://settings/appearance/tap-for-next-media";
        final byte b58 = 5;
        px8 px8Var101 = new px8(es7.x5, qf6.L0(2131746141), "raiseToListenRow", qf6.L0(2131752167), R.drawable.msg2_discussion, new Runnable() { // from class: jx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b82 = b58;
                e eVar2 = eVar;
                switch (b82) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        ep9.n(0, eVar2);
                        break;
                    case 2:
                        ep9.n(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new oua());
                        break;
                    case 14:
                        eVar2.presentFragment(new oua());
                        break;
                    case 15:
                        eVar2.presentFragment(new oua());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        oua ouaVar = new oua();
                        ouaVar.s = (byte) 6;
                        ouaVar.g0();
                        eVar2.presentFragment(ouaVar);
                        break;
                    case 18:
                        oua ouaVar2 = new oua();
                        ouaVar2.s = (byte) 2;
                        ouaVar2.g0();
                        eVar2.presentFragment(ouaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        oua ouaVar3 = new oua();
                        ouaVar3.s = (byte) 1;
                        ouaVar3.g0();
                        eVar2.presentFragment(ouaVar3);
                        break;
                    case 21:
                        oua ouaVar4 = new oua();
                        ouaVar4.s = (byte) 4;
                        ouaVar4.g0();
                        eVar2.presentFragment(ouaVar4);
                        break;
                    case 22:
                        oua ouaVar5 = new oua();
                        ouaVar5.s = (byte) 3;
                        ouaVar5.g0();
                        eVar2.presentFragment(ouaVar5);
                        break;
                    case 23:
                        oua ouaVar6 = new oua();
                        ouaVar6.s = (byte) 10;
                        ouaVar6.g0();
                        eVar2.presentFragment(ouaVar6);
                        break;
                    case 24:
                        oua ouaVar7 = new oua();
                        ouaVar7.s = (byte) 11;
                        ouaVar7.g0();
                        eVar2.presentFragment(ouaVar7);
                        break;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        dq8 dq8Var = new dq8(eVar2, 0, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                }
            }
        });
        px8Var101.h = "tg://settings/data/raise-to-listen";
        final byte b59 = 6;
        px8 px8Var102 = new px8(es7.g5, qf6.L0(2131746139), "raiseToSpeakRow", qf6.L0(2131752167), R.drawable.msg2_discussion, new Runnable() { // from class: jx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b82 = b59;
                e eVar2 = eVar;
                switch (b82) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        ep9.n(0, eVar2);
                        break;
                    case 2:
                        ep9.n(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new oua());
                        break;
                    case 14:
                        eVar2.presentFragment(new oua());
                        break;
                    case 15:
                        eVar2.presentFragment(new oua());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        oua ouaVar = new oua();
                        ouaVar.s = (byte) 6;
                        ouaVar.g0();
                        eVar2.presentFragment(ouaVar);
                        break;
                    case 18:
                        oua ouaVar2 = new oua();
                        ouaVar2.s = (byte) 2;
                        ouaVar2.g0();
                        eVar2.presentFragment(ouaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        oua ouaVar3 = new oua();
                        ouaVar3.s = (byte) 1;
                        ouaVar3.g0();
                        eVar2.presentFragment(ouaVar3);
                        break;
                    case 21:
                        oua ouaVar4 = new oua();
                        ouaVar4.s = (byte) 4;
                        ouaVar4.g0();
                        eVar2.presentFragment(ouaVar4);
                        break;
                    case 22:
                        oua ouaVar5 = new oua();
                        ouaVar5.s = (byte) 3;
                        ouaVar5.g0();
                        eVar2.presentFragment(ouaVar5);
                        break;
                    case 23:
                        oua ouaVar6 = new oua();
                        ouaVar6.s = (byte) 10;
                        ouaVar6.g0();
                        eVar2.presentFragment(ouaVar6);
                        break;
                    case 24:
                        oua ouaVar7 = new oua();
                        ouaVar7.s = (byte) 11;
                        ouaVar7.g0();
                        eVar2.presentFragment(ouaVar7);
                        break;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        dq8 dq8Var = new dq8(eVar2, 0, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                }
            }
        });
        px8Var102.h = "tg://settings/data/raise-to-speak";
        final byte b60 = 7;
        px8 px8Var103 = new px8(es7.w5, qf6.L0(2131747146), "pauseOnMediaRow", qf6.L0(2131752167), R.drawable.msg2_discussion, new Runnable() { // from class: jx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b82 = b60;
                e eVar2 = eVar;
                switch (b82) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        ep9.n(0, eVar2);
                        break;
                    case 2:
                        ep9.n(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new oua());
                        break;
                    case 14:
                        eVar2.presentFragment(new oua());
                        break;
                    case 15:
                        eVar2.presentFragment(new oua());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        oua ouaVar = new oua();
                        ouaVar.s = (byte) 6;
                        ouaVar.g0();
                        eVar2.presentFragment(ouaVar);
                        break;
                    case 18:
                        oua ouaVar2 = new oua();
                        ouaVar2.s = (byte) 2;
                        ouaVar2.g0();
                        eVar2.presentFragment(ouaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        oua ouaVar3 = new oua();
                        ouaVar3.s = (byte) 1;
                        ouaVar3.g0();
                        eVar2.presentFragment(ouaVar3);
                        break;
                    case 21:
                        oua ouaVar4 = new oua();
                        ouaVar4.s = (byte) 4;
                        ouaVar4.g0();
                        eVar2.presentFragment(ouaVar4);
                        break;
                    case 22:
                        oua ouaVar5 = new oua();
                        ouaVar5.s = (byte) 3;
                        ouaVar5.g0();
                        eVar2.presentFragment(ouaVar5);
                        break;
                    case 23:
                        oua ouaVar6 = new oua();
                        ouaVar6.s = (byte) 10;
                        ouaVar6.g0();
                        eVar2.presentFragment(ouaVar6);
                        break;
                    case 24:
                        oua ouaVar7 = new oua();
                        ouaVar7.s = (byte) 11;
                        ouaVar7.g0();
                        eVar2.presentFragment(ouaVar7);
                        break;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        dq8 dq8Var = new dq8(eVar2, 0, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                }
            }
        });
        px8Var103.h = "tg://settings/data/pause-music";
        final byte b61 = 9;
        px8 px8Var104 = new px8(es7.v5, qf6.L0(2131748182), "bluetoothScoRow", qf6.L0(2131752167), R.drawable.msg2_discussion, new Runnable() { // from class: jx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b82 = b61;
                e eVar2 = eVar;
                switch (b82) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        ep9.n(0, eVar2);
                        break;
                    case 2:
                        ep9.n(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new oua());
                        break;
                    case 14:
                        eVar2.presentFragment(new oua());
                        break;
                    case 15:
                        eVar2.presentFragment(new oua());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        oua ouaVar = new oua();
                        ouaVar.s = (byte) 6;
                        ouaVar.g0();
                        eVar2.presentFragment(ouaVar);
                        break;
                    case 18:
                        oua ouaVar2 = new oua();
                        ouaVar2.s = (byte) 2;
                        ouaVar2.g0();
                        eVar2.presentFragment(ouaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        oua ouaVar3 = new oua();
                        ouaVar3.s = (byte) 1;
                        ouaVar3.g0();
                        eVar2.presentFragment(ouaVar3);
                        break;
                    case 21:
                        oua ouaVar4 = new oua();
                        ouaVar4.s = (byte) 4;
                        ouaVar4.g0();
                        eVar2.presentFragment(ouaVar4);
                        break;
                    case 22:
                        oua ouaVar5 = new oua();
                        ouaVar5.s = (byte) 3;
                        ouaVar5.g0();
                        eVar2.presentFragment(ouaVar5);
                        break;
                    case 23:
                        oua ouaVar6 = new oua();
                        ouaVar6.s = (byte) 10;
                        ouaVar6.g0();
                        eVar2.presentFragment(ouaVar6);
                        break;
                    case 24:
                        oua ouaVar7 = new oua();
                        ouaVar7.s = (byte) 11;
                        ouaVar7.g0();
                        eVar2.presentFragment(ouaVar7);
                        break;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        dq8 dq8Var = new dq8(eVar2, 0, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                }
            }
        });
        final byte b62 = 10;
        px8 px8Var105 = new px8(es7.e5, qf6.L0(2131751395), "directShareRow", qf6.L0(2131752167), R.drawable.msg2_discussion, new Runnable() { // from class: jx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b82 = b62;
                e eVar2 = eVar;
                switch (b82) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        ep9.n(0, eVar2);
                        break;
                    case 2:
                        ep9.n(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new oua());
                        break;
                    case 14:
                        eVar2.presentFragment(new oua());
                        break;
                    case 15:
                        eVar2.presentFragment(new oua());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        oua ouaVar = new oua();
                        ouaVar.s = (byte) 6;
                        ouaVar.g0();
                        eVar2.presentFragment(ouaVar);
                        break;
                    case 18:
                        oua ouaVar2 = new oua();
                        ouaVar2.s = (byte) 2;
                        ouaVar2.g0();
                        eVar2.presentFragment(ouaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        oua ouaVar3 = new oua();
                        ouaVar3.s = (byte) 1;
                        ouaVar3.g0();
                        eVar2.presentFragment(ouaVar3);
                        break;
                    case 21:
                        oua ouaVar4 = new oua();
                        ouaVar4.s = (byte) 4;
                        ouaVar4.g0();
                        eVar2.presentFragment(ouaVar4);
                        break;
                    case 22:
                        oua ouaVar5 = new oua();
                        ouaVar5.s = (byte) 3;
                        ouaVar5.g0();
                        eVar2.presentFragment(ouaVar5);
                        break;
                    case 23:
                        oua ouaVar6 = new oua();
                        ouaVar6.s = (byte) 10;
                        ouaVar6.g0();
                        eVar2.presentFragment(ouaVar6);
                        break;
                    case 24:
                        oua ouaVar7 = new oua();
                        ouaVar7.s = (byte) 11;
                        ouaVar7.g0();
                        eVar2.presentFragment(ouaVar7);
                        break;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        dq8 dq8Var = new dq8(eVar2, 0, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                }
            }
        });
        final byte b63 = 11;
        px8 px8Var106 = new px8(es7.h5, qf6.L0(2131745345), "sendByEnterRow", qf6.L0(2131752167), R.drawable.msg2_discussion, new Runnable() { // from class: jx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b82 = b63;
                e eVar2 = eVar;
                switch (b82) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        ep9.n(0, eVar2);
                        break;
                    case 2:
                        ep9.n(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new oua());
                        break;
                    case 14:
                        eVar2.presentFragment(new oua());
                        break;
                    case 15:
                        eVar2.presentFragment(new oua());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        oua ouaVar = new oua();
                        ouaVar.s = (byte) 6;
                        ouaVar.g0();
                        eVar2.presentFragment(ouaVar);
                        break;
                    case 18:
                        oua ouaVar2 = new oua();
                        ouaVar2.s = (byte) 2;
                        ouaVar2.g0();
                        eVar2.presentFragment(ouaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        oua ouaVar3 = new oua();
                        ouaVar3.s = (byte) 1;
                        ouaVar3.g0();
                        eVar2.presentFragment(ouaVar3);
                        break;
                    case 21:
                        oua ouaVar4 = new oua();
                        ouaVar4.s = (byte) 4;
                        ouaVar4.g0();
                        eVar2.presentFragment(ouaVar4);
                        break;
                    case 22:
                        oua ouaVar5 = new oua();
                        ouaVar5.s = (byte) 3;
                        ouaVar5.g0();
                        eVar2.presentFragment(ouaVar5);
                        break;
                    case 23:
                        oua ouaVar6 = new oua();
                        ouaVar6.s = (byte) 10;
                        ouaVar6.g0();
                        eVar2.presentFragment(ouaVar6);
                        break;
                    case 24:
                        oua ouaVar7 = new oua();
                        ouaVar7.s = (byte) 11;
                        ouaVar7.g0();
                        eVar2.presentFragment(ouaVar7);
                        break;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        dq8 dq8Var = new dq8(eVar2, 0, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                }
            }
        });
        final byte b64 = 12;
        px8 px8Var107 = new px8(es7.o5, qf6.L0(2131751324), "distanceRow", qf6.L0(2131752167), R.drawable.msg2_discussion, new Runnable() { // from class: jx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b82 = b64;
                e eVar2 = eVar;
                switch (b82) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        ep9.n(0, eVar2);
                        break;
                    case 2:
                        ep9.n(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new oua());
                        break;
                    case 14:
                        eVar2.presentFragment(new oua());
                        break;
                    case 15:
                        eVar2.presentFragment(new oua());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        oua ouaVar = new oua();
                        ouaVar.s = (byte) 6;
                        ouaVar.g0();
                        eVar2.presentFragment(ouaVar);
                        break;
                    case 18:
                        oua ouaVar2 = new oua();
                        ouaVar2.s = (byte) 2;
                        ouaVar2.g0();
                        eVar2.presentFragment(ouaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        oua ouaVar3 = new oua();
                        ouaVar3.s = (byte) 1;
                        ouaVar3.g0();
                        eVar2.presentFragment(ouaVar3);
                        break;
                    case 21:
                        oua ouaVar4 = new oua();
                        ouaVar4.s = (byte) 4;
                        ouaVar4.g0();
                        eVar2.presentFragment(ouaVar4);
                        break;
                    case 22:
                        oua ouaVar5 = new oua();
                        ouaVar5.s = (byte) 3;
                        ouaVar5.g0();
                        eVar2.presentFragment(ouaVar5);
                        break;
                    case 23:
                        oua ouaVar6 = new oua();
                        ouaVar6.s = (byte) 10;
                        ouaVar6.g0();
                        eVar2.presentFragment(ouaVar6);
                        break;
                    case 24:
                        oua ouaVar7 = new oua();
                        ouaVar7.s = (byte) 11;
                        ouaVar7.g0();
                        eVar2.presentFragment(ouaVar7);
                        break;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        dq8 dq8Var = new dq8(eVar2, 0, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                }
            }
        });
        final byte b65 = 13;
        px8 px8Var108 = new px8(1000, qf6.L0(2131744943), qf6.L0(2131752167), R.drawable.msg2_speech, new Runnable() { // from class: jx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b82 = b65;
                e eVar2 = eVar;
                switch (b82) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        ep9.n(0, eVar2);
                        break;
                    case 2:
                        ep9.n(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new oua());
                        break;
                    case 14:
                        eVar2.presentFragment(new oua());
                        break;
                    case 15:
                        eVar2.presentFragment(new oua());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        oua ouaVar = new oua();
                        ouaVar.s = (byte) 6;
                        ouaVar.g0();
                        eVar2.presentFragment(ouaVar);
                        break;
                    case 18:
                        oua ouaVar2 = new oua();
                        ouaVar2.s = (byte) 2;
                        ouaVar2.g0();
                        eVar2.presentFragment(ouaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        oua ouaVar3 = new oua();
                        ouaVar3.s = (byte) 1;
                        ouaVar3.g0();
                        eVar2.presentFragment(ouaVar3);
                        break;
                    case 21:
                        oua ouaVar4 = new oua();
                        ouaVar4.s = (byte) 4;
                        ouaVar4.g0();
                        eVar2.presentFragment(ouaVar4);
                        break;
                    case 22:
                        oua ouaVar5 = new oua();
                        ouaVar5.s = (byte) 3;
                        ouaVar5.g0();
                        eVar2.presentFragment(ouaVar5);
                        break;
                    case 23:
                        oua ouaVar6 = new oua();
                        ouaVar6.s = (byte) 10;
                        ouaVar6.g0();
                        eVar2.presentFragment(ouaVar6);
                        break;
                    case 24:
                        oua ouaVar7 = new oua();
                        ouaVar7.s = (byte) 11;
                        ouaVar7.g0();
                        eVar2.presentFragment(ouaVar7);
                        break;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        dq8 dq8Var = new dq8(eVar2, 0, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                }
            }
        });
        final byte b66 = 14;
        px8 px8Var109 = new px8(1001, qf6.L0(2131744942), null, qf6.L0(2131752167), qf6.L0(2131744943), R.drawable.msg2_speech, new Runnable() { // from class: jx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b82 = b66;
                e eVar2 = eVar;
                switch (b82) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        ep9.n(0, eVar2);
                        break;
                    case 2:
                        ep9.n(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new oua());
                        break;
                    case 14:
                        eVar2.presentFragment(new oua());
                        break;
                    case 15:
                        eVar2.presentFragment(new oua());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        oua ouaVar = new oua();
                        ouaVar.s = (byte) 6;
                        ouaVar.g0();
                        eVar2.presentFragment(ouaVar);
                        break;
                    case 18:
                        oua ouaVar2 = new oua();
                        ouaVar2.s = (byte) 2;
                        ouaVar2.g0();
                        eVar2.presentFragment(ouaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        oua ouaVar3 = new oua();
                        ouaVar3.s = (byte) 1;
                        ouaVar3.g0();
                        eVar2.presentFragment(ouaVar3);
                        break;
                    case 21:
                        oua ouaVar4 = new oua();
                        ouaVar4.s = (byte) 4;
                        ouaVar4.g0();
                        eVar2.presentFragment(ouaVar4);
                        break;
                    case 22:
                        oua ouaVar5 = new oua();
                        ouaVar5.s = (byte) 3;
                        ouaVar5.g0();
                        eVar2.presentFragment(ouaVar5);
                        break;
                    case 23:
                        oua ouaVar6 = new oua();
                        ouaVar6.s = (byte) 10;
                        ouaVar6.g0();
                        eVar2.presentFragment(ouaVar6);
                        break;
                    case 24:
                        oua ouaVar7 = new oua();
                        ouaVar7.s = (byte) 11;
                        ouaVar7.g0();
                        eVar2.presentFragment(ouaVar7);
                        break;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        dq8 dq8Var = new dq8(eVar2, 0, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                }
            }
        });
        final byte b67 = 15;
        px8 px8Var110 = new px8(1002, qf6.L0(2131744974), null, qf6.L0(2131752167), qf6.L0(2131744943), R.drawable.msg2_speech, new Runnable() { // from class: jx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b82 = b67;
                e eVar2 = eVar;
                switch (b82) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        ep9.n(0, eVar2);
                        break;
                    case 2:
                        ep9.n(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new oua());
                        break;
                    case 14:
                        eVar2.presentFragment(new oua());
                        break;
                    case 15:
                        eVar2.presentFragment(new oua());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        oua ouaVar = new oua();
                        ouaVar.s = (byte) 6;
                        ouaVar.g0();
                        eVar2.presentFragment(ouaVar);
                        break;
                    case 18:
                        oua ouaVar2 = new oua();
                        ouaVar2.s = (byte) 2;
                        ouaVar2.g0();
                        eVar2.presentFragment(ouaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        oua ouaVar3 = new oua();
                        ouaVar3.s = (byte) 1;
                        ouaVar3.g0();
                        eVar2.presentFragment(ouaVar3);
                        break;
                    case 21:
                        oua ouaVar4 = new oua();
                        ouaVar4.s = (byte) 4;
                        ouaVar4.g0();
                        eVar2.presentFragment(ouaVar4);
                        break;
                    case 22:
                        oua ouaVar5 = new oua();
                        ouaVar5.s = (byte) 3;
                        ouaVar5.g0();
                        eVar2.presentFragment(ouaVar5);
                        break;
                    case 23:
                        oua ouaVar6 = new oua();
                        ouaVar6.s = (byte) 10;
                        ouaVar6.g0();
                        eVar2.presentFragment(ouaVar6);
                        break;
                    case 24:
                        oua ouaVar7 = new oua();
                        ouaVar7.s = (byte) 11;
                        ouaVar7.g0();
                        eVar2.presentFragment(ouaVar7);
                        break;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        dq8 dq8Var = new dq8(eVar2, 0, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                }
            }
        });
        final byte b68 = 17;
        px8 px8Var111 = new px8(1003, qf6.L0(2131744948), null, qf6.L0(2131752167), qf6.L0(2131744943), R.drawable.msg2_speech, new Runnable() { // from class: jx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b82 = b68;
                e eVar2 = eVar;
                switch (b82) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        ep9.n(0, eVar2);
                        break;
                    case 2:
                        ep9.n(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new oua());
                        break;
                    case 14:
                        eVar2.presentFragment(new oua());
                        break;
                    case 15:
                        eVar2.presentFragment(new oua());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        oua ouaVar = new oua();
                        ouaVar.s = (byte) 6;
                        ouaVar.g0();
                        eVar2.presentFragment(ouaVar);
                        break;
                    case 18:
                        oua ouaVar2 = new oua();
                        ouaVar2.s = (byte) 2;
                        ouaVar2.g0();
                        eVar2.presentFragment(ouaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        oua ouaVar3 = new oua();
                        ouaVar3.s = (byte) 1;
                        ouaVar3.g0();
                        eVar2.presentFragment(ouaVar3);
                        break;
                    case 21:
                        oua ouaVar4 = new oua();
                        ouaVar4.s = (byte) 4;
                        ouaVar4.g0();
                        eVar2.presentFragment(ouaVar4);
                        break;
                    case 22:
                        oua ouaVar5 = new oua();
                        ouaVar5.s = (byte) 3;
                        ouaVar5.g0();
                        eVar2.presentFragment(ouaVar5);
                        break;
                    case 23:
                        oua ouaVar6 = new oua();
                        ouaVar6.s = (byte) 10;
                        ouaVar6.g0();
                        eVar2.presentFragment(ouaVar6);
                        break;
                    case 24:
                        oua ouaVar7 = new oua();
                        ouaVar7.s = (byte) 11;
                        ouaVar7.g0();
                        eVar2.presentFragment(ouaVar7);
                        break;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        dq8 dq8Var = new dq8(eVar2, 0, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                }
            }
        });
        final byte b69 = 18;
        px8 px8Var112 = new px8(1004, qf6.L0(2131744956), null, qf6.L0(2131752167), qf6.L0(2131744943), R.drawable.msg2_speech, new Runnable() { // from class: jx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b82 = b69;
                e eVar2 = eVar;
                switch (b82) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        ep9.n(0, eVar2);
                        break;
                    case 2:
                        ep9.n(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new oua());
                        break;
                    case 14:
                        eVar2.presentFragment(new oua());
                        break;
                    case 15:
                        eVar2.presentFragment(new oua());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        oua ouaVar = new oua();
                        ouaVar.s = (byte) 6;
                        ouaVar.g0();
                        eVar2.presentFragment(ouaVar);
                        break;
                    case 18:
                        oua ouaVar2 = new oua();
                        ouaVar2.s = (byte) 2;
                        ouaVar2.g0();
                        eVar2.presentFragment(ouaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        oua ouaVar3 = new oua();
                        ouaVar3.s = (byte) 1;
                        ouaVar3.g0();
                        eVar2.presentFragment(ouaVar3);
                        break;
                    case 21:
                        oua ouaVar4 = new oua();
                        ouaVar4.s = (byte) 4;
                        ouaVar4.g0();
                        eVar2.presentFragment(ouaVar4);
                        break;
                    case 22:
                        oua ouaVar5 = new oua();
                        ouaVar5.s = (byte) 3;
                        ouaVar5.g0();
                        eVar2.presentFragment(ouaVar5);
                        break;
                    case 23:
                        oua ouaVar6 = new oua();
                        ouaVar6.s = (byte) 10;
                        ouaVar6.g0();
                        eVar2.presentFragment(ouaVar6);
                        break;
                    case 24:
                        oua ouaVar7 = new oua();
                        ouaVar7.s = (byte) 11;
                        ouaVar7.g0();
                        eVar2.presentFragment(ouaVar7);
                        break;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        dq8 dq8Var = new dq8(eVar2, 0, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                }
            }
        });
        final byte b70 = 20;
        px8 px8Var113 = new px8(1005, qf6.L0(2131744975), null, qf6.L0(2131752167), qf6.L0(2131744943), R.drawable.msg2_speech, new Runnable() { // from class: jx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b82 = b70;
                e eVar2 = eVar;
                switch (b82) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        ep9.n(0, eVar2);
                        break;
                    case 2:
                        ep9.n(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new oua());
                        break;
                    case 14:
                        eVar2.presentFragment(new oua());
                        break;
                    case 15:
                        eVar2.presentFragment(new oua());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        oua ouaVar = new oua();
                        ouaVar.s = (byte) 6;
                        ouaVar.g0();
                        eVar2.presentFragment(ouaVar);
                        break;
                    case 18:
                        oua ouaVar2 = new oua();
                        ouaVar2.s = (byte) 2;
                        ouaVar2.g0();
                        eVar2.presentFragment(ouaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        oua ouaVar3 = new oua();
                        ouaVar3.s = (byte) 1;
                        ouaVar3.g0();
                        eVar2.presentFragment(ouaVar3);
                        break;
                    case 21:
                        oua ouaVar4 = new oua();
                        ouaVar4.s = (byte) 4;
                        ouaVar4.g0();
                        eVar2.presentFragment(ouaVar4);
                        break;
                    case 22:
                        oua ouaVar5 = new oua();
                        ouaVar5.s = (byte) 3;
                        ouaVar5.g0();
                        eVar2.presentFragment(ouaVar5);
                        break;
                    case 23:
                        oua ouaVar6 = new oua();
                        ouaVar6.s = (byte) 10;
                        ouaVar6.g0();
                        eVar2.presentFragment(ouaVar6);
                        break;
                    case 24:
                        oua ouaVar7 = new oua();
                        ouaVar7.s = (byte) 11;
                        ouaVar7.g0();
                        eVar2.presentFragment(ouaVar7);
                        break;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        dq8 dq8Var = new dq8(eVar2, 0, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                }
            }
        });
        final byte b71 = 21;
        px8 px8Var114 = new px8(1006, qf6.L0(2131744973), null, qf6.L0(2131752167), qf6.L0(2131744943), R.drawable.msg2_speech, new Runnable() { // from class: jx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b82 = b71;
                e eVar2 = eVar;
                switch (b82) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        ep9.n(0, eVar2);
                        break;
                    case 2:
                        ep9.n(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new oua());
                        break;
                    case 14:
                        eVar2.presentFragment(new oua());
                        break;
                    case 15:
                        eVar2.presentFragment(new oua());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        oua ouaVar = new oua();
                        ouaVar.s = (byte) 6;
                        ouaVar.g0();
                        eVar2.presentFragment(ouaVar);
                        break;
                    case 18:
                        oua ouaVar2 = new oua();
                        ouaVar2.s = (byte) 2;
                        ouaVar2.g0();
                        eVar2.presentFragment(ouaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        oua ouaVar3 = new oua();
                        ouaVar3.s = (byte) 1;
                        ouaVar3.g0();
                        eVar2.presentFragment(ouaVar3);
                        break;
                    case 21:
                        oua ouaVar4 = new oua();
                        ouaVar4.s = (byte) 4;
                        ouaVar4.g0();
                        eVar2.presentFragment(ouaVar4);
                        break;
                    case 22:
                        oua ouaVar5 = new oua();
                        ouaVar5.s = (byte) 3;
                        ouaVar5.g0();
                        eVar2.presentFragment(ouaVar5);
                        break;
                    case 23:
                        oua ouaVar6 = new oua();
                        ouaVar6.s = (byte) 10;
                        ouaVar6.g0();
                        eVar2.presentFragment(ouaVar6);
                        break;
                    case 24:
                        oua ouaVar7 = new oua();
                        ouaVar7.s = (byte) 11;
                        ouaVar7.g0();
                        eVar2.presentFragment(ouaVar7);
                        break;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        dq8 dq8Var = new dq8(eVar2, 0, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                }
            }
        });
        final byte b72 = 22;
        px8 px8Var115 = new px8(1007, qf6.L0(2131744919), null, qf6.L0(2131752167), qf6.L0(2131744943), R.drawable.msg2_speech, new Runnable() { // from class: jx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b82 = b72;
                e eVar2 = eVar;
                switch (b82) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        ep9.n(0, eVar2);
                        break;
                    case 2:
                        ep9.n(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new oua());
                        break;
                    case 14:
                        eVar2.presentFragment(new oua());
                        break;
                    case 15:
                        eVar2.presentFragment(new oua());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        oua ouaVar = new oua();
                        ouaVar.s = (byte) 6;
                        ouaVar.g0();
                        eVar2.presentFragment(ouaVar);
                        break;
                    case 18:
                        oua ouaVar2 = new oua();
                        ouaVar2.s = (byte) 2;
                        ouaVar2.g0();
                        eVar2.presentFragment(ouaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        oua ouaVar3 = new oua();
                        ouaVar3.s = (byte) 1;
                        ouaVar3.g0();
                        eVar2.presentFragment(ouaVar3);
                        break;
                    case 21:
                        oua ouaVar4 = new oua();
                        ouaVar4.s = (byte) 4;
                        ouaVar4.g0();
                        eVar2.presentFragment(ouaVar4);
                        break;
                    case 22:
                        oua ouaVar5 = new oua();
                        ouaVar5.s = (byte) 3;
                        ouaVar5.g0();
                        eVar2.presentFragment(ouaVar5);
                        break;
                    case 23:
                        oua ouaVar6 = new oua();
                        ouaVar6.s = (byte) 10;
                        ouaVar6.g0();
                        eVar2.presentFragment(ouaVar6);
                        break;
                    case 24:
                        oua ouaVar7 = new oua();
                        ouaVar7.s = (byte) 11;
                        ouaVar7.g0();
                        eVar2.presentFragment(ouaVar7);
                        break;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        dq8 dq8Var = new dq8(eVar2, 0, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                }
            }
        });
        final byte b73 = 23;
        px8 px8Var116 = new px8(1008, qf6.L0(2131744917), null, qf6.L0(2131752167), qf6.L0(2131744943), R.drawable.msg2_speech, new Runnable() { // from class: jx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b82 = b73;
                e eVar2 = eVar;
                switch (b82) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        ep9.n(0, eVar2);
                        break;
                    case 2:
                        ep9.n(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new oua());
                        break;
                    case 14:
                        eVar2.presentFragment(new oua());
                        break;
                    case 15:
                        eVar2.presentFragment(new oua());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        oua ouaVar = new oua();
                        ouaVar.s = (byte) 6;
                        ouaVar.g0();
                        eVar2.presentFragment(ouaVar);
                        break;
                    case 18:
                        oua ouaVar2 = new oua();
                        ouaVar2.s = (byte) 2;
                        ouaVar2.g0();
                        eVar2.presentFragment(ouaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        oua ouaVar3 = new oua();
                        ouaVar3.s = (byte) 1;
                        ouaVar3.g0();
                        eVar2.presentFragment(ouaVar3);
                        break;
                    case 21:
                        oua ouaVar4 = new oua();
                        ouaVar4.s = (byte) 4;
                        ouaVar4.g0();
                        eVar2.presentFragment(ouaVar4);
                        break;
                    case 22:
                        oua ouaVar5 = new oua();
                        ouaVar5.s = (byte) 3;
                        ouaVar5.g0();
                        eVar2.presentFragment(ouaVar5);
                        break;
                    case 23:
                        oua ouaVar6 = new oua();
                        ouaVar6.s = (byte) 10;
                        ouaVar6.g0();
                        eVar2.presentFragment(ouaVar6);
                        break;
                    case 24:
                        oua ouaVar7 = new oua();
                        ouaVar7.s = (byte) 11;
                        ouaVar7.g0();
                        eVar2.presentFragment(ouaVar7);
                        break;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        dq8 dq8Var = new dq8(eVar2, 0, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                }
            }
        });
        final byte b74 = 24;
        px8 px8Var117 = new px8(1009, qf6.L0(2131744921), null, qf6.L0(2131752167), qf6.L0(2131744943), R.drawable.msg2_speech, new Runnable() { // from class: jx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b82 = b74;
                e eVar2 = eVar;
                switch (b82) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        ep9.n(0, eVar2);
                        break;
                    case 2:
                        ep9.n(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new oua());
                        break;
                    case 14:
                        eVar2.presentFragment(new oua());
                        break;
                    case 15:
                        eVar2.presentFragment(new oua());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        oua ouaVar = new oua();
                        ouaVar.s = (byte) 6;
                        ouaVar.g0();
                        eVar2.presentFragment(ouaVar);
                        break;
                    case 18:
                        oua ouaVar2 = new oua();
                        ouaVar2.s = (byte) 2;
                        ouaVar2.g0();
                        eVar2.presentFragment(ouaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        oua ouaVar3 = new oua();
                        ouaVar3.s = (byte) 1;
                        ouaVar3.g0();
                        eVar2.presentFragment(ouaVar3);
                        break;
                    case 21:
                        oua ouaVar4 = new oua();
                        ouaVar4.s = (byte) 4;
                        ouaVar4.g0();
                        eVar2.presentFragment(ouaVar4);
                        break;
                    case 22:
                        oua ouaVar5 = new oua();
                        ouaVar5.s = (byte) 3;
                        ouaVar5.g0();
                        eVar2.presentFragment(ouaVar5);
                        break;
                    case 23:
                        oua ouaVar6 = new oua();
                        ouaVar6.s = (byte) 10;
                        ouaVar6.g0();
                        eVar2.presentFragment(ouaVar6);
                        break;
                    case 24:
                        oua ouaVar7 = new oua();
                        ouaVar7.s = (byte) 11;
                        ouaVar7.g0();
                        eVar2.presentFragment(ouaVar7);
                        break;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        dq8 dq8Var = new dq8(eVar2, 0, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                }
            }
        });
        final byte b75 = 25;
        px8 px8Var118 = new px8(600, qf6.L0(2131744498), R.drawable.msg2_sticker, new Runnable() { // from class: jx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b82 = b75;
                e eVar2 = eVar;
                switch (b82) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        ep9.n(0, eVar2);
                        break;
                    case 2:
                        ep9.n(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new oua());
                        break;
                    case 14:
                        eVar2.presentFragment(new oua());
                        break;
                    case 15:
                        eVar2.presentFragment(new oua());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        oua ouaVar = new oua();
                        ouaVar.s = (byte) 6;
                        ouaVar.g0();
                        eVar2.presentFragment(ouaVar);
                        break;
                    case 18:
                        oua ouaVar2 = new oua();
                        ouaVar2.s = (byte) 2;
                        ouaVar2.g0();
                        eVar2.presentFragment(ouaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        oua ouaVar3 = new oua();
                        ouaVar3.s = (byte) 1;
                        ouaVar3.g0();
                        eVar2.presentFragment(ouaVar3);
                        break;
                    case 21:
                        oua ouaVar4 = new oua();
                        ouaVar4.s = (byte) 4;
                        ouaVar4.g0();
                        eVar2.presentFragment(ouaVar4);
                        break;
                    case 22:
                        oua ouaVar5 = new oua();
                        ouaVar5.s = (byte) 3;
                        ouaVar5.g0();
                        eVar2.presentFragment(ouaVar5);
                        break;
                    case 23:
                        oua ouaVar6 = new oua();
                        ouaVar6.s = (byte) 10;
                        ouaVar6.g0();
                        eVar2.presentFragment(ouaVar6);
                        break;
                    case 24:
                        oua ouaVar7 = new oua();
                        ouaVar7.s = (byte) 11;
                        ouaVar7.g0();
                        eVar2.presentFragment(ouaVar7);
                        break;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        dq8 dq8Var = new dq8(eVar2, 0, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                }
            }
        });
        px8Var118.h = "tg://settings/appearance/stickers-and-emoji";
        final byte b76 = 26;
        px8 px8Var119 = new px8(601, qf6.L0(2131744039), "suggestRow", qf6.L0(2131744498), R.drawable.msg2_sticker, new Runnable() { // from class: jx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b82 = b76;
                e eVar2 = eVar;
                switch (b82) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        ep9.n(0, eVar2);
                        break;
                    case 2:
                        ep9.n(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new oua());
                        break;
                    case 14:
                        eVar2.presentFragment(new oua());
                        break;
                    case 15:
                        eVar2.presentFragment(new oua());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        oua ouaVar = new oua();
                        ouaVar.s = (byte) 6;
                        ouaVar.g0();
                        eVar2.presentFragment(ouaVar);
                        break;
                    case 18:
                        oua ouaVar2 = new oua();
                        ouaVar2.s = (byte) 2;
                        ouaVar2.g0();
                        eVar2.presentFragment(ouaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        oua ouaVar3 = new oua();
                        ouaVar3.s = (byte) 1;
                        ouaVar3.g0();
                        eVar2.presentFragment(ouaVar3);
                        break;
                    case 21:
                        oua ouaVar4 = new oua();
                        ouaVar4.s = (byte) 4;
                        ouaVar4.g0();
                        eVar2.presentFragment(ouaVar4);
                        break;
                    case 22:
                        oua ouaVar5 = new oua();
                        ouaVar5.s = (byte) 3;
                        ouaVar5.g0();
                        eVar2.presentFragment(ouaVar5);
                        break;
                    case 23:
                        oua ouaVar6 = new oua();
                        ouaVar6.s = (byte) 10;
                        ouaVar6.g0();
                        eVar2.presentFragment(ouaVar6);
                        break;
                    case 24:
                        oua ouaVar7 = new oua();
                        ouaVar7.s = (byte) 11;
                        ouaVar7.g0();
                        eVar2.presentFragment(ouaVar7);
                        break;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        dq8 dq8Var = new dq8(eVar2, 0, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                }
            }
        });
        final byte b77 = 27;
        px8 px8Var120 = new px8(602, qf6.L0(2131750790), "featuredStickersHeaderRow", qf6.L0(2131744498), R.drawable.msg2_sticker, new Runnable() { // from class: jx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b82 = b77;
                e eVar2 = eVar;
                switch (b82) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        ep9.n(0, eVar2);
                        break;
                    case 2:
                        ep9.n(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new oua());
                        break;
                    case 14:
                        eVar2.presentFragment(new oua());
                        break;
                    case 15:
                        eVar2.presentFragment(new oua());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        oua ouaVar = new oua();
                        ouaVar.s = (byte) 6;
                        ouaVar.g0();
                        eVar2.presentFragment(ouaVar);
                        break;
                    case 18:
                        oua ouaVar2 = new oua();
                        ouaVar2.s = (byte) 2;
                        ouaVar2.g0();
                        eVar2.presentFragment(ouaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        oua ouaVar3 = new oua();
                        ouaVar3.s = (byte) 1;
                        ouaVar3.g0();
                        eVar2.presentFragment(ouaVar3);
                        break;
                    case 21:
                        oua ouaVar4 = new oua();
                        ouaVar4.s = (byte) 4;
                        ouaVar4.g0();
                        eVar2.presentFragment(ouaVar4);
                        break;
                    case 22:
                        oua ouaVar5 = new oua();
                        ouaVar5.s = (byte) 3;
                        ouaVar5.g0();
                        eVar2.presentFragment(ouaVar5);
                        break;
                    case 23:
                        oua ouaVar6 = new oua();
                        ouaVar6.s = (byte) 10;
                        ouaVar6.g0();
                        eVar2.presentFragment(ouaVar6);
                        break;
                    case 24:
                        oua ouaVar7 = new oua();
                        ouaVar7.s = (byte) 11;
                        ouaVar7.g0();
                        eVar2.presentFragment(ouaVar7);
                        break;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        dq8 dq8Var = new dq8(eVar2, 0, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                }
            }
        });
        final byte b78 = 5;
        px8 px8Var121 = new px8(603, qf6.L0(2131748422), null, qf6.L0(2131744498), R.drawable.msg2_sticker, new Runnable() { // from class: kx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b78;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        dq8 dq8Var = new dq8(eVar2, 11, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                    case 1:
                        dq8 dq8Var2 = new dq8(eVar2, 1, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
                        break;
                    case 2:
                        dq8 dq8Var3 = new dq8(eVar2, 2, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        break;
                    case 3:
                        dq8 dq8Var4 = new dq8(eVar2, 8, false);
                        dq8Var4.A0();
                        eVar2.showDialog(dq8Var4);
                        break;
                    case 4:
                        dq8 dq8Var5 = new dq8(eVar2, 3, false);
                        dq8Var5.A0();
                        eVar2.showDialog(dq8Var5);
                        break;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 6:
                        dq8 dq8Var6 = new dq8(eVar2, 4, false);
                        dq8Var6.A0();
                        eVar2.showDialog(dq8Var6);
                        break;
                    case 7:
                        dq8 dq8Var7 = new dq8(eVar2, 5, false);
                        dq8Var7.A0();
                        eVar2.showDialog(dq8Var7);
                        break;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        dq8 dq8Var8 = new dq8(eVar2, 9, false);
                        dq8Var8.A0();
                        eVar2.showDialog(dq8Var8);
                        break;
                    case 10:
                        dq8 dq8Var9 = new dq8(eVar2, 6, false);
                        dq8Var9.A0();
                        eVar2.showDialog(dq8Var9);
                        break;
                    case 11:
                        dq8 dq8Var10 = new dq8(eVar2, 7, false);
                        dq8Var10.A0();
                        eVar2.showDialog(dq8Var10);
                        break;
                    case 12:
                        dq8 dq8Var11 = new dq8(eVar2, 10, false);
                        dq8Var11.A0();
                        eVar2.showDialog(dq8Var11);
                        break;
                    case 13:
                        dq8 dq8Var12 = new dq8(eVar2, 12, false);
                        dq8Var12.A0();
                        eVar2.showDialog(dq8Var12);
                        break;
                    case 14:
                        eVar2.presentFragment(new pc6());
                        break;
                    case 15:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.a0(3);
                        break;
                    case 16:
                        eVar2.presentFragment(new us(0));
                        break;
                    case 17:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.b0(3);
                        pc6Var2.a0(1);
                        break;
                    case 18:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.b0(3);
                        pc6Var3.a0(2);
                        break;
                    case 19:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(28700);
                        break;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 21:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        pc6Var5.b0(28700);
                        pc6Var5.a0(16388);
                        break;
                    case 22:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(28700);
                        pc6Var6.a0(8200);
                        break;
                    case 23:
                        pc6 pc6Var7 = new pc6();
                        eVar2.presentFragment(pc6Var7);
                        pc6Var7.b0(28700);
                        pc6Var7.a0(4112);
                        break;
                    case 24:
                        pc6 pc6Var8 = new pc6();
                        eVar2.presentFragment(pc6Var8);
                        pc6Var8.a0(360928);
                        break;
                    case 25:
                        pc6 pc6Var9 = new pc6();
                        eVar2.presentFragment(pc6Var9);
                        pc6Var9.b0(360928);
                        pc6Var9.a0(32);
                        break;
                    case 26:
                        pc6 pc6Var10 = new pc6();
                        eVar2.presentFragment(pc6Var10);
                        pc6Var10.b0(360928);
                        pc6Var10.a0(64);
                        break;
                    case 27:
                        eVar2.presentFragment(new us(1));
                        break;
                    case 28:
                        pc6 pc6Var11 = new pc6();
                        eVar2.presentFragment(pc6Var11);
                        pc6Var11.b0(360928);
                        pc6Var11.a0(128);
                        break;
                    default:
                        pc6 pc6Var12 = new pc6();
                        eVar2.presentFragment(pc6Var12);
                        pc6Var12.b0(360928);
                        pc6Var12.a0(256);
                        break;
                }
            }
        });
        final byte b79 = 16;
        px8 px8Var122 = new px8(604, qf6.L0(2131754113), null, qf6.L0(2131744498), R.drawable.msg2_sticker, new Runnable() { // from class: kx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b79;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        dq8 dq8Var = new dq8(eVar2, 11, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                    case 1:
                        dq8 dq8Var2 = new dq8(eVar2, 1, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
                        break;
                    case 2:
                        dq8 dq8Var3 = new dq8(eVar2, 2, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        break;
                    case 3:
                        dq8 dq8Var4 = new dq8(eVar2, 8, false);
                        dq8Var4.A0();
                        eVar2.showDialog(dq8Var4);
                        break;
                    case 4:
                        dq8 dq8Var5 = new dq8(eVar2, 3, false);
                        dq8Var5.A0();
                        eVar2.showDialog(dq8Var5);
                        break;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 6:
                        dq8 dq8Var6 = new dq8(eVar2, 4, false);
                        dq8Var6.A0();
                        eVar2.showDialog(dq8Var6);
                        break;
                    case 7:
                        dq8 dq8Var7 = new dq8(eVar2, 5, false);
                        dq8Var7.A0();
                        eVar2.showDialog(dq8Var7);
                        break;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        dq8 dq8Var8 = new dq8(eVar2, 9, false);
                        dq8Var8.A0();
                        eVar2.showDialog(dq8Var8);
                        break;
                    case 10:
                        dq8 dq8Var9 = new dq8(eVar2, 6, false);
                        dq8Var9.A0();
                        eVar2.showDialog(dq8Var9);
                        break;
                    case 11:
                        dq8 dq8Var10 = new dq8(eVar2, 7, false);
                        dq8Var10.A0();
                        eVar2.showDialog(dq8Var10);
                        break;
                    case 12:
                        dq8 dq8Var11 = new dq8(eVar2, 10, false);
                        dq8Var11.A0();
                        eVar2.showDialog(dq8Var11);
                        break;
                    case 13:
                        dq8 dq8Var12 = new dq8(eVar2, 12, false);
                        dq8Var12.A0();
                        eVar2.showDialog(dq8Var12);
                        break;
                    case 14:
                        eVar2.presentFragment(new pc6());
                        break;
                    case 15:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.a0(3);
                        break;
                    case 16:
                        eVar2.presentFragment(new us(0));
                        break;
                    case 17:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.b0(3);
                        pc6Var2.a0(1);
                        break;
                    case 18:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.b0(3);
                        pc6Var3.a0(2);
                        break;
                    case 19:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(28700);
                        break;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 21:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        pc6Var5.b0(28700);
                        pc6Var5.a0(16388);
                        break;
                    case 22:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(28700);
                        pc6Var6.a0(8200);
                        break;
                    case 23:
                        pc6 pc6Var7 = new pc6();
                        eVar2.presentFragment(pc6Var7);
                        pc6Var7.b0(28700);
                        pc6Var7.a0(4112);
                        break;
                    case 24:
                        pc6 pc6Var8 = new pc6();
                        eVar2.presentFragment(pc6Var8);
                        pc6Var8.a0(360928);
                        break;
                    case 25:
                        pc6 pc6Var9 = new pc6();
                        eVar2.presentFragment(pc6Var9);
                        pc6Var9.b0(360928);
                        pc6Var9.a0(32);
                        break;
                    case 26:
                        pc6 pc6Var10 = new pc6();
                        eVar2.presentFragment(pc6Var10);
                        pc6Var10.b0(360928);
                        pc6Var10.a0(64);
                        break;
                    case 27:
                        eVar2.presentFragment(new us(1));
                        break;
                    case 28:
                        pc6 pc6Var11 = new pc6();
                        eVar2.presentFragment(pc6Var11);
                        pc6Var11.b0(360928);
                        pc6Var11.a0(128);
                        break;
                    default:
                        pc6 pc6Var12 = new pc6();
                        eVar2.presentFragment(pc6Var12);
                        pc6Var12.b0(360928);
                        pc6Var12.a0(256);
                        break;
                }
            }
        });
        px8Var122.h = "tg://settings/appearance/stickers-and-emoji/archived";
        final byte b80 = 27;
        px8 px8Var123 = new px8(605, qf6.L0(2131754118), null, qf6.L0(2131744498), R.drawable.msg2_sticker, new Runnable() { // from class: kx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b80;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        dq8 dq8Var = new dq8(eVar2, 11, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                    case 1:
                        dq8 dq8Var2 = new dq8(eVar2, 1, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
                        break;
                    case 2:
                        dq8 dq8Var3 = new dq8(eVar2, 2, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        break;
                    case 3:
                        dq8 dq8Var4 = new dq8(eVar2, 8, false);
                        dq8Var4.A0();
                        eVar2.showDialog(dq8Var4);
                        break;
                    case 4:
                        dq8 dq8Var5 = new dq8(eVar2, 3, false);
                        dq8Var5.A0();
                        eVar2.showDialog(dq8Var5);
                        break;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 6:
                        dq8 dq8Var6 = new dq8(eVar2, 4, false);
                        dq8Var6.A0();
                        eVar2.showDialog(dq8Var6);
                        break;
                    case 7:
                        dq8 dq8Var7 = new dq8(eVar2, 5, false);
                        dq8Var7.A0();
                        eVar2.showDialog(dq8Var7);
                        break;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        dq8 dq8Var8 = new dq8(eVar2, 9, false);
                        dq8Var8.A0();
                        eVar2.showDialog(dq8Var8);
                        break;
                    case 10:
                        dq8 dq8Var9 = new dq8(eVar2, 6, false);
                        dq8Var9.A0();
                        eVar2.showDialog(dq8Var9);
                        break;
                    case 11:
                        dq8 dq8Var10 = new dq8(eVar2, 7, false);
                        dq8Var10.A0();
                        eVar2.showDialog(dq8Var10);
                        break;
                    case 12:
                        dq8 dq8Var11 = new dq8(eVar2, 10, false);
                        dq8Var11.A0();
                        eVar2.showDialog(dq8Var11);
                        break;
                    case 13:
                        dq8 dq8Var12 = new dq8(eVar2, 12, false);
                        dq8Var12.A0();
                        eVar2.showDialog(dq8Var12);
                        break;
                    case 14:
                        eVar2.presentFragment(new pc6());
                        break;
                    case 15:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.a0(3);
                        break;
                    case 16:
                        eVar2.presentFragment(new us(0));
                        break;
                    case 17:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.b0(3);
                        pc6Var2.a0(1);
                        break;
                    case 18:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.b0(3);
                        pc6Var3.a0(2);
                        break;
                    case 19:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(28700);
                        break;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 21:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        pc6Var5.b0(28700);
                        pc6Var5.a0(16388);
                        break;
                    case 22:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(28700);
                        pc6Var6.a0(8200);
                        break;
                    case 23:
                        pc6 pc6Var7 = new pc6();
                        eVar2.presentFragment(pc6Var7);
                        pc6Var7.b0(28700);
                        pc6Var7.a0(4112);
                        break;
                    case 24:
                        pc6 pc6Var8 = new pc6();
                        eVar2.presentFragment(pc6Var8);
                        pc6Var8.a0(360928);
                        break;
                    case 25:
                        pc6 pc6Var9 = new pc6();
                        eVar2.presentFragment(pc6Var9);
                        pc6Var9.b0(360928);
                        pc6Var9.a0(32);
                        break;
                    case 26:
                        pc6 pc6Var10 = new pc6();
                        eVar2.presentFragment(pc6Var10);
                        pc6Var10.b0(360928);
                        pc6Var10.a0(64);
                        break;
                    case 27:
                        eVar2.presentFragment(new us(1));
                        break;
                    case 28:
                        pc6 pc6Var11 = new pc6();
                        eVar2.presentFragment(pc6Var11);
                        pc6Var11.b0(360928);
                        pc6Var11.a0(128);
                        break;
                    default:
                        pc6 pc6Var12 = new pc6();
                        eVar2.presentFragment(pc6Var12);
                        pc6Var12.b0(360928);
                        pc6Var12.a0(256);
                        break;
                }
            }
        });
        final byte b81 = 8;
        px8 px8Var124 = new px8(606, qf6.L0(2131748777), "largeEmojiRow", qf6.L0(2131744498), R.drawable.msg2_sticker, new Runnable() { // from class: lx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b422 = b81;
                int i = 0;
                e eVar2 = eVar;
                switch (b422) {
                    case 0:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.b0(360928);
                        pc6Var.a0(32768);
                        break;
                    case 1:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.a0(1024);
                        break;
                    case 4:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(2048);
                        break;
                    case 5:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        while (true) {
                            ArrayList arrayList = pc6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((jc6) arrayList.get(i)).f) {
                                pc6Var5.b.j1(new eh(pc6Var5, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        break;
                    case 11:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131743877, null));
                        break;
                    case 12:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131746497, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 18:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(3);
                        pc6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new u8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
                        break;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                }
            }
        });
        px8Var124.h = "tg://settings/appearance/stickers-and-emoji/emoji/large";
        final byte b82 = 18;
        px8 px8Var125 = new px8(607, qf6.L0(2131748465), null, qf6.L0(2131746782), qf6.L0(2131748593), R.drawable.msg2_battery, new Runnable() { // from class: lx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b422 = b82;
                int i = 0;
                e eVar2 = eVar;
                switch (b422) {
                    case 0:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.b0(360928);
                        pc6Var.a0(32768);
                        break;
                    case 1:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.a0(1024);
                        break;
                    case 4:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(2048);
                        break;
                    case 5:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        while (true) {
                            ArrayList arrayList = pc6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((jc6) arrayList.get(i)).f) {
                                pc6Var5.b.j1(new eh(pc6Var5, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        break;
                    case 11:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131743877, null));
                        break;
                    case 12:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131746497, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 18:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(3);
                        pc6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new u8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
                        break;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                }
            }
        });
        final byte b83 = 29;
        px8 px8Var126 = new px8(608, qf6.L0(2131751153), null, qf6.L0(2131744498), R.drawable.input_smile, new Runnable() { // from class: lx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b422 = b83;
                int i = 0;
                e eVar2 = eVar;
                switch (b422) {
                    case 0:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.b0(360928);
                        pc6Var.a0(32768);
                        break;
                    case 1:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.a0(1024);
                        break;
                    case 4:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(2048);
                        break;
                    case 5:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        while (true) {
                            ArrayList arrayList = pc6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((jc6) arrayList.get(i)).f) {
                                pc6Var5.b.j1(new eh(pc6Var5, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        break;
                    case 11:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131743877, null));
                        break;
                    case 12:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131746497, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 18:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(3);
                        pc6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new u8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
                        break;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                }
            }
        });
        px8Var126.h = "tg://settings/appearance/stickers-and-emoji/emoji";
        final byte b84 = 9;
        px8 px8Var127 = new px8(609, qf6.L0(2131744053), "suggestAnimatedEmojiRow", qf6.L0(2131744498), qf6.L0(2131751153), R.drawable.input_smile, new Runnable() { // from class: nx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b84;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (ygc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new tl6(i));
                }
            }
        });
        px8Var127.h = "tg://settings/appearance/stickers-and-emoji/emoji/suggest";
        final byte b85 = 20;
        px8 px8Var128 = new px8(610, qf6.L0(2131750792), "featuredStickersHeaderRow", qf6.L0(2131744498), qf6.L0(2131751153), R.drawable.input_smile, new Runnable() { // from class: nx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b85;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new ab3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (ygc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new tl6(i));
                }
            }
        });
        px8 px8Var129 = new px8(611, qf6.L0(2131751307), null, qf6.L0(2131744498), R.drawable.msg2_sticker, new ox8(eVar, (byte) 1));
        px8Var129.h = "tg://settings/appearance/stickers-and-emoji/emoji/quick-reaction";
        px8 px8Var130 = new px8(700, qf6.L0(2131750648), null, R.drawable.msg2_folder, new bx1(eVar, (byte) 16));
        px8Var130.h = "tg://settings/folders";
        final byte b86 = 8;
        px8 px8Var131 = new px8(701, qf6.L0(2131751673), "createFilterRow", qf6.L0(2131750648), R.drawable.msg2_folder, new Runnable() { // from class: jx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b822 = b86;
                e eVar2 = eVar;
                switch (b822) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        ep9.n(0, eVar2);
                        break;
                    case 2:
                        ep9.n(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new oua());
                        break;
                    case 14:
                        eVar2.presentFragment(new oua());
                        break;
                    case 15:
                        eVar2.presentFragment(new oua());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        oua ouaVar = new oua();
                        ouaVar.s = (byte) 6;
                        ouaVar.g0();
                        eVar2.presentFragment(ouaVar);
                        break;
                    case 18:
                        oua ouaVar2 = new oua();
                        ouaVar2.s = (byte) 2;
                        ouaVar2.g0();
                        eVar2.presentFragment(ouaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        oua ouaVar3 = new oua();
                        ouaVar3.s = (byte) 1;
                        ouaVar3.g0();
                        eVar2.presentFragment(ouaVar3);
                        break;
                    case 21:
                        oua ouaVar4 = new oua();
                        ouaVar4.s = (byte) 4;
                        ouaVar4.g0();
                        eVar2.presentFragment(ouaVar4);
                        break;
                    case 22:
                        oua ouaVar5 = new oua();
                        ouaVar5.s = (byte) 3;
                        ouaVar5.g0();
                        eVar2.presentFragment(ouaVar5);
                        break;
                    case 23:
                        oua ouaVar6 = new oua();
                        ouaVar6.s = (byte) 10;
                        ouaVar6.g0();
                        eVar2.presentFragment(ouaVar6);
                        break;
                    case 24:
                        oua ouaVar7 = new oua();
                        ouaVar7.s = (byte) 11;
                        ouaVar7.g0();
                        eVar2.presentFragment(ouaVar7);
                        break;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        dq8 dq8Var = new dq8(eVar2, 0, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                }
            }
        });
        px8Var131.h = "tg://settings/folders/create";
        if (F(currentAccount, -1)) {
            px8Var5 = px8Var131;
            px8Var6 = px8Var122;
            px8Var7 = px8Var124;
            final byte b87 = 19;
            px8Var8 = px8Var126;
            px8Var9 = new px8(800, qf6.L0(2131743868), R.drawable.msg_settings_premium, new Runnable() { // from class: jx8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b822 = b87;
                    e eVar2 = eVar;
                    switch (b822) {
                        case 0:
                        case 1:
                        case 3:
                        case 5:
                        case 6:
                        case 7:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                            ep9.n(0, eVar2);
                            break;
                        case 2:
                            ep9.n(1, eVar2);
                            break;
                        case 4:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 8:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 13:
                            eVar2.presentFragment(new oua());
                            break;
                        case 14:
                            eVar2.presentFragment(new oua());
                            break;
                        case 15:
                            eVar2.presentFragment(new oua());
                            break;
                        case 16:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 17:
                            oua ouaVar = new oua();
                            ouaVar.s = (byte) 6;
                            ouaVar.g0();
                            eVar2.presentFragment(ouaVar);
                            break;
                        case 18:
                            oua ouaVar2 = new oua();
                            ouaVar2.s = (byte) 2;
                            ouaVar2.g0();
                            eVar2.presentFragment(ouaVar2);
                            break;
                        case 19:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            break;
                        case 20:
                            oua ouaVar3 = new oua();
                            ouaVar3.s = (byte) 1;
                            ouaVar3.g0();
                            eVar2.presentFragment(ouaVar3);
                            break;
                        case 21:
                            oua ouaVar4 = new oua();
                            ouaVar4.s = (byte) 4;
                            ouaVar4.g0();
                            eVar2.presentFragment(ouaVar4);
                            break;
                        case 22:
                            oua ouaVar5 = new oua();
                            ouaVar5.s = (byte) 3;
                            ouaVar5.g0();
                            eVar2.presentFragment(ouaVar5);
                            break;
                        case 23:
                            oua ouaVar6 = new oua();
                            ouaVar6.s = (byte) 10;
                            ouaVar6.g0();
                            eVar2.presentFragment(ouaVar6);
                            break;
                        case 24:
                            oua ouaVar7 = new oua();
                            ouaVar7.s = (byte) 11;
                            ouaVar7.g0();
                            eVar2.presentFragment(ouaVar7);
                            break;
                        case 25:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 26:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 27:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 28:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        default:
                            dq8 dq8Var = new dq8(eVar2, 0, false);
                            dq8Var.A0();
                            eVar2.showDialog(dq8Var);
                            break;
                    }
                }
            });
        } else {
            px8Var5 = px8Var131;
            px8Var6 = px8Var122;
            px8Var7 = px8Var124;
            px8Var8 = px8Var126;
            px8Var9 = null;
        }
        if (F(currentAccount, 0)) {
            final byte b88 = 29;
            px8Var10 = new px8(801, qf6.L0(2131746714), qf6.L0(2131743868), R.drawable.msg_settings_premium, new Runnable() { // from class: jx8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b822 = b88;
                    e eVar2 = eVar;
                    switch (b822) {
                        case 0:
                        case 1:
                        case 3:
                        case 5:
                        case 6:
                        case 7:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                            ep9.n(0, eVar2);
                            break;
                        case 2:
                            ep9.n(1, eVar2);
                            break;
                        case 4:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 8:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 13:
                            eVar2.presentFragment(new oua());
                            break;
                        case 14:
                            eVar2.presentFragment(new oua());
                            break;
                        case 15:
                            eVar2.presentFragment(new oua());
                            break;
                        case 16:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 17:
                            oua ouaVar = new oua();
                            ouaVar.s = (byte) 6;
                            ouaVar.g0();
                            eVar2.presentFragment(ouaVar);
                            break;
                        case 18:
                            oua ouaVar2 = new oua();
                            ouaVar2.s = (byte) 2;
                            ouaVar2.g0();
                            eVar2.presentFragment(ouaVar2);
                            break;
                        case 19:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            break;
                        case 20:
                            oua ouaVar3 = new oua();
                            ouaVar3.s = (byte) 1;
                            ouaVar3.g0();
                            eVar2.presentFragment(ouaVar3);
                            break;
                        case 21:
                            oua ouaVar4 = new oua();
                            ouaVar4.s = (byte) 4;
                            ouaVar4.g0();
                            eVar2.presentFragment(ouaVar4);
                            break;
                        case 22:
                            oua ouaVar5 = new oua();
                            ouaVar5.s = (byte) 3;
                            ouaVar5.g0();
                            eVar2.presentFragment(ouaVar5);
                            break;
                        case 23:
                            oua ouaVar6 = new oua();
                            ouaVar6.s = (byte) 10;
                            ouaVar6.g0();
                            eVar2.presentFragment(ouaVar6);
                            break;
                        case 24:
                            oua ouaVar7 = new oua();
                            ouaVar7.s = (byte) 11;
                            ouaVar7.g0();
                            eVar2.presentFragment(ouaVar7);
                            break;
                        case 25:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 26:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 27:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 28:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        default:
                            dq8 dq8Var = new dq8(eVar2, 0, false);
                            dq8Var.A0();
                            eVar2.showDialog(dq8Var);
                            break;
                    }
                }
            });
        } else {
            px8Var10 = null;
        }
        if (F(currentAccount, 11)) {
            final byte b89 = 0;
            px8Var11 = new px8(802, qf6.L0(2131746723), qf6.L0(2131743868), R.drawable.msg_settings_premium, new Runnable() { // from class: kx8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b89;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            dq8 dq8Var = new dq8(eVar2, 11, false);
                            dq8Var.A0();
                            eVar2.showDialog(dq8Var);
                            break;
                        case 1:
                            dq8 dq8Var2 = new dq8(eVar2, 1, false);
                            dq8Var2.A0();
                            eVar2.showDialog(dq8Var2);
                            break;
                        case 2:
                            dq8 dq8Var3 = new dq8(eVar2, 2, false);
                            dq8Var3.A0();
                            eVar2.showDialog(dq8Var3);
                            break;
                        case 3:
                            dq8 dq8Var4 = new dq8(eVar2, 8, false);
                            dq8Var4.A0();
                            eVar2.showDialog(dq8Var4);
                            break;
                        case 4:
                            dq8 dq8Var5 = new dq8(eVar2, 3, false);
                            dq8Var5.A0();
                            eVar2.showDialog(dq8Var5);
                            break;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 6:
                            dq8 dq8Var6 = new dq8(eVar2, 4, false);
                            dq8Var6.A0();
                            eVar2.showDialog(dq8Var6);
                            break;
                        case 7:
                            dq8 dq8Var7 = new dq8(eVar2, 5, false);
                            dq8Var7.A0();
                            eVar2.showDialog(dq8Var7);
                            break;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 9:
                            dq8 dq8Var8 = new dq8(eVar2, 9, false);
                            dq8Var8.A0();
                            eVar2.showDialog(dq8Var8);
                            break;
                        case 10:
                            dq8 dq8Var9 = new dq8(eVar2, 6, false);
                            dq8Var9.A0();
                            eVar2.showDialog(dq8Var9);
                            break;
                        case 11:
                            dq8 dq8Var10 = new dq8(eVar2, 7, false);
                            dq8Var10.A0();
                            eVar2.showDialog(dq8Var10);
                            break;
                        case 12:
                            dq8 dq8Var11 = new dq8(eVar2, 10, false);
                            dq8Var11.A0();
                            eVar2.showDialog(dq8Var11);
                            break;
                        case 13:
                            dq8 dq8Var12 = new dq8(eVar2, 12, false);
                            dq8Var12.A0();
                            eVar2.showDialog(dq8Var12);
                            break;
                        case 14:
                            eVar2.presentFragment(new pc6());
                            break;
                        case 15:
                            pc6 pc6Var = new pc6();
                            eVar2.presentFragment(pc6Var);
                            pc6Var.a0(3);
                            break;
                        case 16:
                            eVar2.presentFragment(new us(0));
                            break;
                        case 17:
                            pc6 pc6Var2 = new pc6();
                            eVar2.presentFragment(pc6Var2);
                            pc6Var2.b0(3);
                            pc6Var2.a0(1);
                            break;
                        case 18:
                            pc6 pc6Var3 = new pc6();
                            eVar2.presentFragment(pc6Var3);
                            pc6Var3.b0(3);
                            pc6Var3.a0(2);
                            break;
                        case 19:
                            pc6 pc6Var4 = new pc6();
                            eVar2.presentFragment(pc6Var4);
                            pc6Var4.a0(28700);
                            break;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 21:
                            pc6 pc6Var5 = new pc6();
                            eVar2.presentFragment(pc6Var5);
                            pc6Var5.b0(28700);
                            pc6Var5.a0(16388);
                            break;
                        case 22:
                            pc6 pc6Var6 = new pc6();
                            eVar2.presentFragment(pc6Var6);
                            pc6Var6.b0(28700);
                            pc6Var6.a0(8200);
                            break;
                        case 23:
                            pc6 pc6Var7 = new pc6();
                            eVar2.presentFragment(pc6Var7);
                            pc6Var7.b0(28700);
                            pc6Var7.a0(4112);
                            break;
                        case 24:
                            pc6 pc6Var8 = new pc6();
                            eVar2.presentFragment(pc6Var8);
                            pc6Var8.a0(360928);
                            break;
                        case 25:
                            pc6 pc6Var9 = new pc6();
                            eVar2.presentFragment(pc6Var9);
                            pc6Var9.b0(360928);
                            pc6Var9.a0(32);
                            break;
                        case 26:
                            pc6 pc6Var10 = new pc6();
                            eVar2.presentFragment(pc6Var10);
                            pc6Var10.b0(360928);
                            pc6Var10.a0(64);
                            break;
                        case 27:
                            eVar2.presentFragment(new us(1));
                            break;
                        case 28:
                            pc6 pc6Var11 = new pc6();
                            eVar2.presentFragment(pc6Var11);
                            pc6Var11.b0(360928);
                            pc6Var11.a0(128);
                            break;
                        default:
                            pc6 pc6Var12 = new pc6();
                            eVar2.presentFragment(pc6Var12);
                            pc6Var12.b0(360928);
                            pc6Var12.a0(256);
                            break;
                    }
                }
            });
        } else {
            px8Var11 = null;
        }
        final byte b90 = 1;
        px8 px8Var132 = F(currentAccount, 1) ? new px8(803, qf6.L0(2131746680), qf6.L0(2131743868), R.drawable.msg_settings_premium, new Runnable() { // from class: kx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b90;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        dq8 dq8Var = new dq8(eVar2, 11, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                    case 1:
                        dq8 dq8Var2 = new dq8(eVar2, 1, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
                        break;
                    case 2:
                        dq8 dq8Var3 = new dq8(eVar2, 2, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        break;
                    case 3:
                        dq8 dq8Var4 = new dq8(eVar2, 8, false);
                        dq8Var4.A0();
                        eVar2.showDialog(dq8Var4);
                        break;
                    case 4:
                        dq8 dq8Var5 = new dq8(eVar2, 3, false);
                        dq8Var5.A0();
                        eVar2.showDialog(dq8Var5);
                        break;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 6:
                        dq8 dq8Var6 = new dq8(eVar2, 4, false);
                        dq8Var6.A0();
                        eVar2.showDialog(dq8Var6);
                        break;
                    case 7:
                        dq8 dq8Var7 = new dq8(eVar2, 5, false);
                        dq8Var7.A0();
                        eVar2.showDialog(dq8Var7);
                        break;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        dq8 dq8Var8 = new dq8(eVar2, 9, false);
                        dq8Var8.A0();
                        eVar2.showDialog(dq8Var8);
                        break;
                    case 10:
                        dq8 dq8Var9 = new dq8(eVar2, 6, false);
                        dq8Var9.A0();
                        eVar2.showDialog(dq8Var9);
                        break;
                    case 11:
                        dq8 dq8Var10 = new dq8(eVar2, 7, false);
                        dq8Var10.A0();
                        eVar2.showDialog(dq8Var10);
                        break;
                    case 12:
                        dq8 dq8Var11 = new dq8(eVar2, 10, false);
                        dq8Var11.A0();
                        eVar2.showDialog(dq8Var11);
                        break;
                    case 13:
                        dq8 dq8Var12 = new dq8(eVar2, 12, false);
                        dq8Var12.A0();
                        eVar2.showDialog(dq8Var12);
                        break;
                    case 14:
                        eVar2.presentFragment(new pc6());
                        break;
                    case 15:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.a0(3);
                        break;
                    case 16:
                        eVar2.presentFragment(new us(0));
                        break;
                    case 17:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.b0(3);
                        pc6Var2.a0(1);
                        break;
                    case 18:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.b0(3);
                        pc6Var3.a0(2);
                        break;
                    case 19:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(28700);
                        break;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 21:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        pc6Var5.b0(28700);
                        pc6Var5.a0(16388);
                        break;
                    case 22:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(28700);
                        pc6Var6.a0(8200);
                        break;
                    case 23:
                        pc6 pc6Var7 = new pc6();
                        eVar2.presentFragment(pc6Var7);
                        pc6Var7.b0(28700);
                        pc6Var7.a0(4112);
                        break;
                    case 24:
                        pc6 pc6Var8 = new pc6();
                        eVar2.presentFragment(pc6Var8);
                        pc6Var8.a0(360928);
                        break;
                    case 25:
                        pc6 pc6Var9 = new pc6();
                        eVar2.presentFragment(pc6Var9);
                        pc6Var9.b0(360928);
                        pc6Var9.a0(32);
                        break;
                    case 26:
                        pc6 pc6Var10 = new pc6();
                        eVar2.presentFragment(pc6Var10);
                        pc6Var10.b0(360928);
                        pc6Var10.a0(64);
                        break;
                    case 27:
                        eVar2.presentFragment(new us(1));
                        break;
                    case 28:
                        pc6 pc6Var11 = new pc6();
                        eVar2.presentFragment(pc6Var11);
                        pc6Var11.b0(360928);
                        pc6Var11.a0(128);
                        break;
                    default:
                        pc6 pc6Var12 = new pc6();
                        eVar2.presentFragment(pc6Var12);
                        pc6Var12.b0(360928);
                        pc6Var12.a0(256);
                        break;
                }
            }
        }) : null;
        final byte b91 = 2;
        px8 px8Var133 = F(currentAccount, 2) ? new px8(804, qf6.L0(2131746728), qf6.L0(2131743868), R.drawable.msg_settings_premium, new Runnable() { // from class: kx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b91;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        dq8 dq8Var = new dq8(eVar2, 11, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                    case 1:
                        dq8 dq8Var2 = new dq8(eVar2, 1, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
                        break;
                    case 2:
                        dq8 dq8Var3 = new dq8(eVar2, 2, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        break;
                    case 3:
                        dq8 dq8Var4 = new dq8(eVar2, 8, false);
                        dq8Var4.A0();
                        eVar2.showDialog(dq8Var4);
                        break;
                    case 4:
                        dq8 dq8Var5 = new dq8(eVar2, 3, false);
                        dq8Var5.A0();
                        eVar2.showDialog(dq8Var5);
                        break;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 6:
                        dq8 dq8Var6 = new dq8(eVar2, 4, false);
                        dq8Var6.A0();
                        eVar2.showDialog(dq8Var6);
                        break;
                    case 7:
                        dq8 dq8Var7 = new dq8(eVar2, 5, false);
                        dq8Var7.A0();
                        eVar2.showDialog(dq8Var7);
                        break;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        dq8 dq8Var8 = new dq8(eVar2, 9, false);
                        dq8Var8.A0();
                        eVar2.showDialog(dq8Var8);
                        break;
                    case 10:
                        dq8 dq8Var9 = new dq8(eVar2, 6, false);
                        dq8Var9.A0();
                        eVar2.showDialog(dq8Var9);
                        break;
                    case 11:
                        dq8 dq8Var10 = new dq8(eVar2, 7, false);
                        dq8Var10.A0();
                        eVar2.showDialog(dq8Var10);
                        break;
                    case 12:
                        dq8 dq8Var11 = new dq8(eVar2, 10, false);
                        dq8Var11.A0();
                        eVar2.showDialog(dq8Var11);
                        break;
                    case 13:
                        dq8 dq8Var12 = new dq8(eVar2, 12, false);
                        dq8Var12.A0();
                        eVar2.showDialog(dq8Var12);
                        break;
                    case 14:
                        eVar2.presentFragment(new pc6());
                        break;
                    case 15:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.a0(3);
                        break;
                    case 16:
                        eVar2.presentFragment(new us(0));
                        break;
                    case 17:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.b0(3);
                        pc6Var2.a0(1);
                        break;
                    case 18:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.b0(3);
                        pc6Var3.a0(2);
                        break;
                    case 19:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(28700);
                        break;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 21:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        pc6Var5.b0(28700);
                        pc6Var5.a0(16388);
                        break;
                    case 22:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(28700);
                        pc6Var6.a0(8200);
                        break;
                    case 23:
                        pc6 pc6Var7 = new pc6();
                        eVar2.presentFragment(pc6Var7);
                        pc6Var7.b0(28700);
                        pc6Var7.a0(4112);
                        break;
                    case 24:
                        pc6 pc6Var8 = new pc6();
                        eVar2.presentFragment(pc6Var8);
                        pc6Var8.a0(360928);
                        break;
                    case 25:
                        pc6 pc6Var9 = new pc6();
                        eVar2.presentFragment(pc6Var9);
                        pc6Var9.b0(360928);
                        pc6Var9.a0(32);
                        break;
                    case 26:
                        pc6 pc6Var10 = new pc6();
                        eVar2.presentFragment(pc6Var10);
                        pc6Var10.b0(360928);
                        pc6Var10.a0(64);
                        break;
                    case 27:
                        eVar2.presentFragment(new us(1));
                        break;
                    case 28:
                        pc6 pc6Var11 = new pc6();
                        eVar2.presentFragment(pc6Var11);
                        pc6Var11.b0(360928);
                        pc6Var11.a0(128);
                        break;
                    default:
                        pc6 pc6Var12 = new pc6();
                        eVar2.presentFragment(pc6Var12);
                        pc6Var12.b0(360928);
                        pc6Var12.a0(256);
                        break;
                }
            }
        }) : null;
        if (F(currentAccount, 8)) {
            final byte b92 = 3;
            px8Var12 = new px8(805, qf6.L0(2131746678), qf6.L0(2131743868), R.drawable.msg_settings_premium, new Runnable() { // from class: kx8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b92;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            dq8 dq8Var = new dq8(eVar2, 11, false);
                            dq8Var.A0();
                            eVar2.showDialog(dq8Var);
                            break;
                        case 1:
                            dq8 dq8Var2 = new dq8(eVar2, 1, false);
                            dq8Var2.A0();
                            eVar2.showDialog(dq8Var2);
                            break;
                        case 2:
                            dq8 dq8Var3 = new dq8(eVar2, 2, false);
                            dq8Var3.A0();
                            eVar2.showDialog(dq8Var3);
                            break;
                        case 3:
                            dq8 dq8Var4 = new dq8(eVar2, 8, false);
                            dq8Var4.A0();
                            eVar2.showDialog(dq8Var4);
                            break;
                        case 4:
                            dq8 dq8Var5 = new dq8(eVar2, 3, false);
                            dq8Var5.A0();
                            eVar2.showDialog(dq8Var5);
                            break;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 6:
                            dq8 dq8Var6 = new dq8(eVar2, 4, false);
                            dq8Var6.A0();
                            eVar2.showDialog(dq8Var6);
                            break;
                        case 7:
                            dq8 dq8Var7 = new dq8(eVar2, 5, false);
                            dq8Var7.A0();
                            eVar2.showDialog(dq8Var7);
                            break;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 9:
                            dq8 dq8Var8 = new dq8(eVar2, 9, false);
                            dq8Var8.A0();
                            eVar2.showDialog(dq8Var8);
                            break;
                        case 10:
                            dq8 dq8Var9 = new dq8(eVar2, 6, false);
                            dq8Var9.A0();
                            eVar2.showDialog(dq8Var9);
                            break;
                        case 11:
                            dq8 dq8Var10 = new dq8(eVar2, 7, false);
                            dq8Var10.A0();
                            eVar2.showDialog(dq8Var10);
                            break;
                        case 12:
                            dq8 dq8Var11 = new dq8(eVar2, 10, false);
                            dq8Var11.A0();
                            eVar2.showDialog(dq8Var11);
                            break;
                        case 13:
                            dq8 dq8Var12 = new dq8(eVar2, 12, false);
                            dq8Var12.A0();
                            eVar2.showDialog(dq8Var12);
                            break;
                        case 14:
                            eVar2.presentFragment(new pc6());
                            break;
                        case 15:
                            pc6 pc6Var = new pc6();
                            eVar2.presentFragment(pc6Var);
                            pc6Var.a0(3);
                            break;
                        case 16:
                            eVar2.presentFragment(new us(0));
                            break;
                        case 17:
                            pc6 pc6Var2 = new pc6();
                            eVar2.presentFragment(pc6Var2);
                            pc6Var2.b0(3);
                            pc6Var2.a0(1);
                            break;
                        case 18:
                            pc6 pc6Var3 = new pc6();
                            eVar2.presentFragment(pc6Var3);
                            pc6Var3.b0(3);
                            pc6Var3.a0(2);
                            break;
                        case 19:
                            pc6 pc6Var4 = new pc6();
                            eVar2.presentFragment(pc6Var4);
                            pc6Var4.a0(28700);
                            break;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 21:
                            pc6 pc6Var5 = new pc6();
                            eVar2.presentFragment(pc6Var5);
                            pc6Var5.b0(28700);
                            pc6Var5.a0(16388);
                            break;
                        case 22:
                            pc6 pc6Var6 = new pc6();
                            eVar2.presentFragment(pc6Var6);
                            pc6Var6.b0(28700);
                            pc6Var6.a0(8200);
                            break;
                        case 23:
                            pc6 pc6Var7 = new pc6();
                            eVar2.presentFragment(pc6Var7);
                            pc6Var7.b0(28700);
                            pc6Var7.a0(4112);
                            break;
                        case 24:
                            pc6 pc6Var8 = new pc6();
                            eVar2.presentFragment(pc6Var8);
                            pc6Var8.a0(360928);
                            break;
                        case 25:
                            pc6 pc6Var9 = new pc6();
                            eVar2.presentFragment(pc6Var9);
                            pc6Var9.b0(360928);
                            pc6Var9.a0(32);
                            break;
                        case 26:
                            pc6 pc6Var10 = new pc6();
                            eVar2.presentFragment(pc6Var10);
                            pc6Var10.b0(360928);
                            pc6Var10.a0(64);
                            break;
                        case 27:
                            eVar2.presentFragment(new us(1));
                            break;
                        case 28:
                            pc6 pc6Var11 = new pc6();
                            eVar2.presentFragment(pc6Var11);
                            pc6Var11.b0(360928);
                            pc6Var11.a0(128);
                            break;
                        default:
                            pc6 pc6Var12 = new pc6();
                            eVar2.presentFragment(pc6Var12);
                            pc6Var12.b0(360928);
                            pc6Var12.a0(256);
                            break;
                    }
                }
            });
        } else {
            px8Var12 = null;
        }
        if (F(currentAccount, 3)) {
            b = 4;
            px8Var13 = new px8(806, qf6.L0(2131746708), qf6.L0(2131743868), R.drawable.msg_settings_premium, new Runnable() { // from class: kx8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            dq8 dq8Var = new dq8(eVar2, 11, false);
                            dq8Var.A0();
                            eVar2.showDialog(dq8Var);
                            break;
                        case 1:
                            dq8 dq8Var2 = new dq8(eVar2, 1, false);
                            dq8Var2.A0();
                            eVar2.showDialog(dq8Var2);
                            break;
                        case 2:
                            dq8 dq8Var3 = new dq8(eVar2, 2, false);
                            dq8Var3.A0();
                            eVar2.showDialog(dq8Var3);
                            break;
                        case 3:
                            dq8 dq8Var4 = new dq8(eVar2, 8, false);
                            dq8Var4.A0();
                            eVar2.showDialog(dq8Var4);
                            break;
                        case 4:
                            dq8 dq8Var5 = new dq8(eVar2, 3, false);
                            dq8Var5.A0();
                            eVar2.showDialog(dq8Var5);
                            break;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 6:
                            dq8 dq8Var6 = new dq8(eVar2, 4, false);
                            dq8Var6.A0();
                            eVar2.showDialog(dq8Var6);
                            break;
                        case 7:
                            dq8 dq8Var7 = new dq8(eVar2, 5, false);
                            dq8Var7.A0();
                            eVar2.showDialog(dq8Var7);
                            break;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 9:
                            dq8 dq8Var8 = new dq8(eVar2, 9, false);
                            dq8Var8.A0();
                            eVar2.showDialog(dq8Var8);
                            break;
                        case 10:
                            dq8 dq8Var9 = new dq8(eVar2, 6, false);
                            dq8Var9.A0();
                            eVar2.showDialog(dq8Var9);
                            break;
                        case 11:
                            dq8 dq8Var10 = new dq8(eVar2, 7, false);
                            dq8Var10.A0();
                            eVar2.showDialog(dq8Var10);
                            break;
                        case 12:
                            dq8 dq8Var11 = new dq8(eVar2, 10, false);
                            dq8Var11.A0();
                            eVar2.showDialog(dq8Var11);
                            break;
                        case 13:
                            dq8 dq8Var12 = new dq8(eVar2, 12, false);
                            dq8Var12.A0();
                            eVar2.showDialog(dq8Var12);
                            break;
                        case 14:
                            eVar2.presentFragment(new pc6());
                            break;
                        case 15:
                            pc6 pc6Var = new pc6();
                            eVar2.presentFragment(pc6Var);
                            pc6Var.a0(3);
                            break;
                        case 16:
                            eVar2.presentFragment(new us(0));
                            break;
                        case 17:
                            pc6 pc6Var2 = new pc6();
                            eVar2.presentFragment(pc6Var2);
                            pc6Var2.b0(3);
                            pc6Var2.a0(1);
                            break;
                        case 18:
                            pc6 pc6Var3 = new pc6();
                            eVar2.presentFragment(pc6Var3);
                            pc6Var3.b0(3);
                            pc6Var3.a0(2);
                            break;
                        case 19:
                            pc6 pc6Var4 = new pc6();
                            eVar2.presentFragment(pc6Var4);
                            pc6Var4.a0(28700);
                            break;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 21:
                            pc6 pc6Var5 = new pc6();
                            eVar2.presentFragment(pc6Var5);
                            pc6Var5.b0(28700);
                            pc6Var5.a0(16388);
                            break;
                        case 22:
                            pc6 pc6Var6 = new pc6();
                            eVar2.presentFragment(pc6Var6);
                            pc6Var6.b0(28700);
                            pc6Var6.a0(8200);
                            break;
                        case 23:
                            pc6 pc6Var7 = new pc6();
                            eVar2.presentFragment(pc6Var7);
                            pc6Var7.b0(28700);
                            pc6Var7.a0(4112);
                            break;
                        case 24:
                            pc6 pc6Var8 = new pc6();
                            eVar2.presentFragment(pc6Var8);
                            pc6Var8.a0(360928);
                            break;
                        case 25:
                            pc6 pc6Var9 = new pc6();
                            eVar2.presentFragment(pc6Var9);
                            pc6Var9.b0(360928);
                            pc6Var9.a0(32);
                            break;
                        case 26:
                            pc6 pc6Var10 = new pc6();
                            eVar2.presentFragment(pc6Var10);
                            pc6Var10.b0(360928);
                            pc6Var10.a0(64);
                            break;
                        case 27:
                            eVar2.presentFragment(new us(1));
                            break;
                        case 28:
                            pc6 pc6Var11 = new pc6();
                            eVar2.presentFragment(pc6Var11);
                            pc6Var11.b0(360928);
                            pc6Var11.a0(128);
                            break;
                        default:
                            pc6 pc6Var12 = new pc6();
                            eVar2.presentFragment(pc6Var12);
                            pc6Var12.b0(360928);
                            pc6Var12.a0(256);
                            break;
                    }
                }
            });
        } else {
            b = 4;
            px8Var13 = null;
        }
        if (F(currentAccount, b)) {
            final byte b93 = 6;
            px8Var14 = new px8(807, qf6.L0(2131746699), qf6.L0(2131743868), R.drawable.msg_settings_premium, new Runnable() { // from class: kx8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b93;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            dq8 dq8Var = new dq8(eVar2, 11, false);
                            dq8Var.A0();
                            eVar2.showDialog(dq8Var);
                            break;
                        case 1:
                            dq8 dq8Var2 = new dq8(eVar2, 1, false);
                            dq8Var2.A0();
                            eVar2.showDialog(dq8Var2);
                            break;
                        case 2:
                            dq8 dq8Var3 = new dq8(eVar2, 2, false);
                            dq8Var3.A0();
                            eVar2.showDialog(dq8Var3);
                            break;
                        case 3:
                            dq8 dq8Var4 = new dq8(eVar2, 8, false);
                            dq8Var4.A0();
                            eVar2.showDialog(dq8Var4);
                            break;
                        case 4:
                            dq8 dq8Var5 = new dq8(eVar2, 3, false);
                            dq8Var5.A0();
                            eVar2.showDialog(dq8Var5);
                            break;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 6:
                            dq8 dq8Var6 = new dq8(eVar2, 4, false);
                            dq8Var6.A0();
                            eVar2.showDialog(dq8Var6);
                            break;
                        case 7:
                            dq8 dq8Var7 = new dq8(eVar2, 5, false);
                            dq8Var7.A0();
                            eVar2.showDialog(dq8Var7);
                            break;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 9:
                            dq8 dq8Var8 = new dq8(eVar2, 9, false);
                            dq8Var8.A0();
                            eVar2.showDialog(dq8Var8);
                            break;
                        case 10:
                            dq8 dq8Var9 = new dq8(eVar2, 6, false);
                            dq8Var9.A0();
                            eVar2.showDialog(dq8Var9);
                            break;
                        case 11:
                            dq8 dq8Var10 = new dq8(eVar2, 7, false);
                            dq8Var10.A0();
                            eVar2.showDialog(dq8Var10);
                            break;
                        case 12:
                            dq8 dq8Var11 = new dq8(eVar2, 10, false);
                            dq8Var11.A0();
                            eVar2.showDialog(dq8Var11);
                            break;
                        case 13:
                            dq8 dq8Var12 = new dq8(eVar2, 12, false);
                            dq8Var12.A0();
                            eVar2.showDialog(dq8Var12);
                            break;
                        case 14:
                            eVar2.presentFragment(new pc6());
                            break;
                        case 15:
                            pc6 pc6Var = new pc6();
                            eVar2.presentFragment(pc6Var);
                            pc6Var.a0(3);
                            break;
                        case 16:
                            eVar2.presentFragment(new us(0));
                            break;
                        case 17:
                            pc6 pc6Var2 = new pc6();
                            eVar2.presentFragment(pc6Var2);
                            pc6Var2.b0(3);
                            pc6Var2.a0(1);
                            break;
                        case 18:
                            pc6 pc6Var3 = new pc6();
                            eVar2.presentFragment(pc6Var3);
                            pc6Var3.b0(3);
                            pc6Var3.a0(2);
                            break;
                        case 19:
                            pc6 pc6Var4 = new pc6();
                            eVar2.presentFragment(pc6Var4);
                            pc6Var4.a0(28700);
                            break;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 21:
                            pc6 pc6Var5 = new pc6();
                            eVar2.presentFragment(pc6Var5);
                            pc6Var5.b0(28700);
                            pc6Var5.a0(16388);
                            break;
                        case 22:
                            pc6 pc6Var6 = new pc6();
                            eVar2.presentFragment(pc6Var6);
                            pc6Var6.b0(28700);
                            pc6Var6.a0(8200);
                            break;
                        case 23:
                            pc6 pc6Var7 = new pc6();
                            eVar2.presentFragment(pc6Var7);
                            pc6Var7.b0(28700);
                            pc6Var7.a0(4112);
                            break;
                        case 24:
                            pc6 pc6Var8 = new pc6();
                            eVar2.presentFragment(pc6Var8);
                            pc6Var8.a0(360928);
                            break;
                        case 25:
                            pc6 pc6Var9 = new pc6();
                            eVar2.presentFragment(pc6Var9);
                            pc6Var9.b0(360928);
                            pc6Var9.a0(32);
                            break;
                        case 26:
                            pc6 pc6Var10 = new pc6();
                            eVar2.presentFragment(pc6Var10);
                            pc6Var10.b0(360928);
                            pc6Var10.a0(64);
                            break;
                        case 27:
                            eVar2.presentFragment(new us(1));
                            break;
                        case 28:
                            pc6 pc6Var11 = new pc6();
                            eVar2.presentFragment(pc6Var11);
                            pc6Var11.b0(360928);
                            pc6Var11.a0(128);
                            break;
                        default:
                            pc6 pc6Var12 = new pc6();
                            eVar2.presentFragment(pc6Var12);
                            pc6Var12.b0(360928);
                            pc6Var12.a0(256);
                            break;
                    }
                }
            });
        } else {
            px8Var14 = null;
        }
        if (F(currentAccount, 5)) {
            final byte b94 = 7;
            px8Var15 = new px8(808, qf6.L0(2131746692), qf6.L0(2131743868), R.drawable.msg_settings_premium, new Runnable() { // from class: kx8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b94;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            dq8 dq8Var = new dq8(eVar2, 11, false);
                            dq8Var.A0();
                            eVar2.showDialog(dq8Var);
                            break;
                        case 1:
                            dq8 dq8Var2 = new dq8(eVar2, 1, false);
                            dq8Var2.A0();
                            eVar2.showDialog(dq8Var2);
                            break;
                        case 2:
                            dq8 dq8Var3 = new dq8(eVar2, 2, false);
                            dq8Var3.A0();
                            eVar2.showDialog(dq8Var3);
                            break;
                        case 3:
                            dq8 dq8Var4 = new dq8(eVar2, 8, false);
                            dq8Var4.A0();
                            eVar2.showDialog(dq8Var4);
                            break;
                        case 4:
                            dq8 dq8Var5 = new dq8(eVar2, 3, false);
                            dq8Var5.A0();
                            eVar2.showDialog(dq8Var5);
                            break;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 6:
                            dq8 dq8Var6 = new dq8(eVar2, 4, false);
                            dq8Var6.A0();
                            eVar2.showDialog(dq8Var6);
                            break;
                        case 7:
                            dq8 dq8Var7 = new dq8(eVar2, 5, false);
                            dq8Var7.A0();
                            eVar2.showDialog(dq8Var7);
                            break;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 9:
                            dq8 dq8Var8 = new dq8(eVar2, 9, false);
                            dq8Var8.A0();
                            eVar2.showDialog(dq8Var8);
                            break;
                        case 10:
                            dq8 dq8Var9 = new dq8(eVar2, 6, false);
                            dq8Var9.A0();
                            eVar2.showDialog(dq8Var9);
                            break;
                        case 11:
                            dq8 dq8Var10 = new dq8(eVar2, 7, false);
                            dq8Var10.A0();
                            eVar2.showDialog(dq8Var10);
                            break;
                        case 12:
                            dq8 dq8Var11 = new dq8(eVar2, 10, false);
                            dq8Var11.A0();
                            eVar2.showDialog(dq8Var11);
                            break;
                        case 13:
                            dq8 dq8Var12 = new dq8(eVar2, 12, false);
                            dq8Var12.A0();
                            eVar2.showDialog(dq8Var12);
                            break;
                        case 14:
                            eVar2.presentFragment(new pc6());
                            break;
                        case 15:
                            pc6 pc6Var = new pc6();
                            eVar2.presentFragment(pc6Var);
                            pc6Var.a0(3);
                            break;
                        case 16:
                            eVar2.presentFragment(new us(0));
                            break;
                        case 17:
                            pc6 pc6Var2 = new pc6();
                            eVar2.presentFragment(pc6Var2);
                            pc6Var2.b0(3);
                            pc6Var2.a0(1);
                            break;
                        case 18:
                            pc6 pc6Var3 = new pc6();
                            eVar2.presentFragment(pc6Var3);
                            pc6Var3.b0(3);
                            pc6Var3.a0(2);
                            break;
                        case 19:
                            pc6 pc6Var4 = new pc6();
                            eVar2.presentFragment(pc6Var4);
                            pc6Var4.a0(28700);
                            break;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 21:
                            pc6 pc6Var5 = new pc6();
                            eVar2.presentFragment(pc6Var5);
                            pc6Var5.b0(28700);
                            pc6Var5.a0(16388);
                            break;
                        case 22:
                            pc6 pc6Var6 = new pc6();
                            eVar2.presentFragment(pc6Var6);
                            pc6Var6.b0(28700);
                            pc6Var6.a0(8200);
                            break;
                        case 23:
                            pc6 pc6Var7 = new pc6();
                            eVar2.presentFragment(pc6Var7);
                            pc6Var7.b0(28700);
                            pc6Var7.a0(4112);
                            break;
                        case 24:
                            pc6 pc6Var8 = new pc6();
                            eVar2.presentFragment(pc6Var8);
                            pc6Var8.a0(360928);
                            break;
                        case 25:
                            pc6 pc6Var9 = new pc6();
                            eVar2.presentFragment(pc6Var9);
                            pc6Var9.b0(360928);
                            pc6Var9.a0(32);
                            break;
                        case 26:
                            pc6 pc6Var10 = new pc6();
                            eVar2.presentFragment(pc6Var10);
                            pc6Var10.b0(360928);
                            pc6Var10.a0(64);
                            break;
                        case 27:
                            eVar2.presentFragment(new us(1));
                            break;
                        case 28:
                            pc6 pc6Var11 = new pc6();
                            eVar2.presentFragment(pc6Var11);
                            pc6Var11.b0(360928);
                            pc6Var11.a0(128);
                            break;
                        default:
                            pc6 pc6Var12 = new pc6();
                            eVar2.presentFragment(pc6Var12);
                            pc6Var12.b0(360928);
                            pc6Var12.a0(256);
                            break;
                    }
                }
            });
        } else {
            px8Var15 = null;
        }
        if (F(currentAccount, 9)) {
            final byte b95 = 9;
            px8Var16 = new px8(809, qf6.L0(2131746741), qf6.L0(2131743868), R.drawable.msg_settings_premium, new Runnable() { // from class: kx8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b95;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            dq8 dq8Var = new dq8(eVar2, 11, false);
                            dq8Var.A0();
                            eVar2.showDialog(dq8Var);
                            break;
                        case 1:
                            dq8 dq8Var2 = new dq8(eVar2, 1, false);
                            dq8Var2.A0();
                            eVar2.showDialog(dq8Var2);
                            break;
                        case 2:
                            dq8 dq8Var3 = new dq8(eVar2, 2, false);
                            dq8Var3.A0();
                            eVar2.showDialog(dq8Var3);
                            break;
                        case 3:
                            dq8 dq8Var4 = new dq8(eVar2, 8, false);
                            dq8Var4.A0();
                            eVar2.showDialog(dq8Var4);
                            break;
                        case 4:
                            dq8 dq8Var5 = new dq8(eVar2, 3, false);
                            dq8Var5.A0();
                            eVar2.showDialog(dq8Var5);
                            break;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 6:
                            dq8 dq8Var6 = new dq8(eVar2, 4, false);
                            dq8Var6.A0();
                            eVar2.showDialog(dq8Var6);
                            break;
                        case 7:
                            dq8 dq8Var7 = new dq8(eVar2, 5, false);
                            dq8Var7.A0();
                            eVar2.showDialog(dq8Var7);
                            break;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 9:
                            dq8 dq8Var8 = new dq8(eVar2, 9, false);
                            dq8Var8.A0();
                            eVar2.showDialog(dq8Var8);
                            break;
                        case 10:
                            dq8 dq8Var9 = new dq8(eVar2, 6, false);
                            dq8Var9.A0();
                            eVar2.showDialog(dq8Var9);
                            break;
                        case 11:
                            dq8 dq8Var10 = new dq8(eVar2, 7, false);
                            dq8Var10.A0();
                            eVar2.showDialog(dq8Var10);
                            break;
                        case 12:
                            dq8 dq8Var11 = new dq8(eVar2, 10, false);
                            dq8Var11.A0();
                            eVar2.showDialog(dq8Var11);
                            break;
                        case 13:
                            dq8 dq8Var12 = new dq8(eVar2, 12, false);
                            dq8Var12.A0();
                            eVar2.showDialog(dq8Var12);
                            break;
                        case 14:
                            eVar2.presentFragment(new pc6());
                            break;
                        case 15:
                            pc6 pc6Var = new pc6();
                            eVar2.presentFragment(pc6Var);
                            pc6Var.a0(3);
                            break;
                        case 16:
                            eVar2.presentFragment(new us(0));
                            break;
                        case 17:
                            pc6 pc6Var2 = new pc6();
                            eVar2.presentFragment(pc6Var2);
                            pc6Var2.b0(3);
                            pc6Var2.a0(1);
                            break;
                        case 18:
                            pc6 pc6Var3 = new pc6();
                            eVar2.presentFragment(pc6Var3);
                            pc6Var3.b0(3);
                            pc6Var3.a0(2);
                            break;
                        case 19:
                            pc6 pc6Var4 = new pc6();
                            eVar2.presentFragment(pc6Var4);
                            pc6Var4.a0(28700);
                            break;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 21:
                            pc6 pc6Var5 = new pc6();
                            eVar2.presentFragment(pc6Var5);
                            pc6Var5.b0(28700);
                            pc6Var5.a0(16388);
                            break;
                        case 22:
                            pc6 pc6Var6 = new pc6();
                            eVar2.presentFragment(pc6Var6);
                            pc6Var6.b0(28700);
                            pc6Var6.a0(8200);
                            break;
                        case 23:
                            pc6 pc6Var7 = new pc6();
                            eVar2.presentFragment(pc6Var7);
                            pc6Var7.b0(28700);
                            pc6Var7.a0(4112);
                            break;
                        case 24:
                            pc6 pc6Var8 = new pc6();
                            eVar2.presentFragment(pc6Var8);
                            pc6Var8.a0(360928);
                            break;
                        case 25:
                            pc6 pc6Var9 = new pc6();
                            eVar2.presentFragment(pc6Var9);
                            pc6Var9.b0(360928);
                            pc6Var9.a0(32);
                            break;
                        case 26:
                            pc6 pc6Var10 = new pc6();
                            eVar2.presentFragment(pc6Var10);
                            pc6Var10.b0(360928);
                            pc6Var10.a0(64);
                            break;
                        case 27:
                            eVar2.presentFragment(new us(1));
                            break;
                        case 28:
                            pc6 pc6Var11 = new pc6();
                            eVar2.presentFragment(pc6Var11);
                            pc6Var11.b0(360928);
                            pc6Var11.a0(128);
                            break;
                        default:
                            pc6 pc6Var12 = new pc6();
                            eVar2.presentFragment(pc6Var12);
                            pc6Var12.b0(360928);
                            pc6Var12.a0(256);
                            break;
                    }
                }
            });
        } else {
            px8Var16 = null;
        }
        if (F(currentAccount, 6)) {
            final byte b96 = 10;
            px8Var17 = new px8(810, qf6.L0(2131746703), qf6.L0(2131743868), R.drawable.msg_settings_premium, new Runnable() { // from class: kx8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b96;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            dq8 dq8Var = new dq8(eVar2, 11, false);
                            dq8Var.A0();
                            eVar2.showDialog(dq8Var);
                            break;
                        case 1:
                            dq8 dq8Var2 = new dq8(eVar2, 1, false);
                            dq8Var2.A0();
                            eVar2.showDialog(dq8Var2);
                            break;
                        case 2:
                            dq8 dq8Var3 = new dq8(eVar2, 2, false);
                            dq8Var3.A0();
                            eVar2.showDialog(dq8Var3);
                            break;
                        case 3:
                            dq8 dq8Var4 = new dq8(eVar2, 8, false);
                            dq8Var4.A0();
                            eVar2.showDialog(dq8Var4);
                            break;
                        case 4:
                            dq8 dq8Var5 = new dq8(eVar2, 3, false);
                            dq8Var5.A0();
                            eVar2.showDialog(dq8Var5);
                            break;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 6:
                            dq8 dq8Var6 = new dq8(eVar2, 4, false);
                            dq8Var6.A0();
                            eVar2.showDialog(dq8Var6);
                            break;
                        case 7:
                            dq8 dq8Var7 = new dq8(eVar2, 5, false);
                            dq8Var7.A0();
                            eVar2.showDialog(dq8Var7);
                            break;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 9:
                            dq8 dq8Var8 = new dq8(eVar2, 9, false);
                            dq8Var8.A0();
                            eVar2.showDialog(dq8Var8);
                            break;
                        case 10:
                            dq8 dq8Var9 = new dq8(eVar2, 6, false);
                            dq8Var9.A0();
                            eVar2.showDialog(dq8Var9);
                            break;
                        case 11:
                            dq8 dq8Var10 = new dq8(eVar2, 7, false);
                            dq8Var10.A0();
                            eVar2.showDialog(dq8Var10);
                            break;
                        case 12:
                            dq8 dq8Var11 = new dq8(eVar2, 10, false);
                            dq8Var11.A0();
                            eVar2.showDialog(dq8Var11);
                            break;
                        case 13:
                            dq8 dq8Var12 = new dq8(eVar2, 12, false);
                            dq8Var12.A0();
                            eVar2.showDialog(dq8Var12);
                            break;
                        case 14:
                            eVar2.presentFragment(new pc6());
                            break;
                        case 15:
                            pc6 pc6Var = new pc6();
                            eVar2.presentFragment(pc6Var);
                            pc6Var.a0(3);
                            break;
                        case 16:
                            eVar2.presentFragment(new us(0));
                            break;
                        case 17:
                            pc6 pc6Var2 = new pc6();
                            eVar2.presentFragment(pc6Var2);
                            pc6Var2.b0(3);
                            pc6Var2.a0(1);
                            break;
                        case 18:
                            pc6 pc6Var3 = new pc6();
                            eVar2.presentFragment(pc6Var3);
                            pc6Var3.b0(3);
                            pc6Var3.a0(2);
                            break;
                        case 19:
                            pc6 pc6Var4 = new pc6();
                            eVar2.presentFragment(pc6Var4);
                            pc6Var4.a0(28700);
                            break;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 21:
                            pc6 pc6Var5 = new pc6();
                            eVar2.presentFragment(pc6Var5);
                            pc6Var5.b0(28700);
                            pc6Var5.a0(16388);
                            break;
                        case 22:
                            pc6 pc6Var6 = new pc6();
                            eVar2.presentFragment(pc6Var6);
                            pc6Var6.b0(28700);
                            pc6Var6.a0(8200);
                            break;
                        case 23:
                            pc6 pc6Var7 = new pc6();
                            eVar2.presentFragment(pc6Var7);
                            pc6Var7.b0(28700);
                            pc6Var7.a0(4112);
                            break;
                        case 24:
                            pc6 pc6Var8 = new pc6();
                            eVar2.presentFragment(pc6Var8);
                            pc6Var8.a0(360928);
                            break;
                        case 25:
                            pc6 pc6Var9 = new pc6();
                            eVar2.presentFragment(pc6Var9);
                            pc6Var9.b0(360928);
                            pc6Var9.a0(32);
                            break;
                        case 26:
                            pc6 pc6Var10 = new pc6();
                            eVar2.presentFragment(pc6Var10);
                            pc6Var10.b0(360928);
                            pc6Var10.a0(64);
                            break;
                        case 27:
                            eVar2.presentFragment(new us(1));
                            break;
                        case 28:
                            pc6 pc6Var11 = new pc6();
                            eVar2.presentFragment(pc6Var11);
                            pc6Var11.b0(360928);
                            pc6Var11.a0(128);
                            break;
                        default:
                            pc6 pc6Var12 = new pc6();
                            eVar2.presentFragment(pc6Var12);
                            pc6Var12.b0(360928);
                            pc6Var12.a0(256);
                            break;
                    }
                }
            });
        } else {
            px8Var17 = null;
        }
        if (F(currentAccount, 7)) {
            final byte b97 = 11;
            px8Var18 = new px8(811, qf6.L0(2131746738), qf6.L0(2131743868), R.drawable.msg_settings_premium, new Runnable() { // from class: kx8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b97;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            dq8 dq8Var = new dq8(eVar2, 11, false);
                            dq8Var.A0();
                            eVar2.showDialog(dq8Var);
                            break;
                        case 1:
                            dq8 dq8Var2 = new dq8(eVar2, 1, false);
                            dq8Var2.A0();
                            eVar2.showDialog(dq8Var2);
                            break;
                        case 2:
                            dq8 dq8Var3 = new dq8(eVar2, 2, false);
                            dq8Var3.A0();
                            eVar2.showDialog(dq8Var3);
                            break;
                        case 3:
                            dq8 dq8Var4 = new dq8(eVar2, 8, false);
                            dq8Var4.A0();
                            eVar2.showDialog(dq8Var4);
                            break;
                        case 4:
                            dq8 dq8Var5 = new dq8(eVar2, 3, false);
                            dq8Var5.A0();
                            eVar2.showDialog(dq8Var5);
                            break;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 6:
                            dq8 dq8Var6 = new dq8(eVar2, 4, false);
                            dq8Var6.A0();
                            eVar2.showDialog(dq8Var6);
                            break;
                        case 7:
                            dq8 dq8Var7 = new dq8(eVar2, 5, false);
                            dq8Var7.A0();
                            eVar2.showDialog(dq8Var7);
                            break;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 9:
                            dq8 dq8Var8 = new dq8(eVar2, 9, false);
                            dq8Var8.A0();
                            eVar2.showDialog(dq8Var8);
                            break;
                        case 10:
                            dq8 dq8Var9 = new dq8(eVar2, 6, false);
                            dq8Var9.A0();
                            eVar2.showDialog(dq8Var9);
                            break;
                        case 11:
                            dq8 dq8Var10 = new dq8(eVar2, 7, false);
                            dq8Var10.A0();
                            eVar2.showDialog(dq8Var10);
                            break;
                        case 12:
                            dq8 dq8Var11 = new dq8(eVar2, 10, false);
                            dq8Var11.A0();
                            eVar2.showDialog(dq8Var11);
                            break;
                        case 13:
                            dq8 dq8Var12 = new dq8(eVar2, 12, false);
                            dq8Var12.A0();
                            eVar2.showDialog(dq8Var12);
                            break;
                        case 14:
                            eVar2.presentFragment(new pc6());
                            break;
                        case 15:
                            pc6 pc6Var = new pc6();
                            eVar2.presentFragment(pc6Var);
                            pc6Var.a0(3);
                            break;
                        case 16:
                            eVar2.presentFragment(new us(0));
                            break;
                        case 17:
                            pc6 pc6Var2 = new pc6();
                            eVar2.presentFragment(pc6Var2);
                            pc6Var2.b0(3);
                            pc6Var2.a0(1);
                            break;
                        case 18:
                            pc6 pc6Var3 = new pc6();
                            eVar2.presentFragment(pc6Var3);
                            pc6Var3.b0(3);
                            pc6Var3.a0(2);
                            break;
                        case 19:
                            pc6 pc6Var4 = new pc6();
                            eVar2.presentFragment(pc6Var4);
                            pc6Var4.a0(28700);
                            break;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 21:
                            pc6 pc6Var5 = new pc6();
                            eVar2.presentFragment(pc6Var5);
                            pc6Var5.b0(28700);
                            pc6Var5.a0(16388);
                            break;
                        case 22:
                            pc6 pc6Var6 = new pc6();
                            eVar2.presentFragment(pc6Var6);
                            pc6Var6.b0(28700);
                            pc6Var6.a0(8200);
                            break;
                        case 23:
                            pc6 pc6Var7 = new pc6();
                            eVar2.presentFragment(pc6Var7);
                            pc6Var7.b0(28700);
                            pc6Var7.a0(4112);
                            break;
                        case 24:
                            pc6 pc6Var8 = new pc6();
                            eVar2.presentFragment(pc6Var8);
                            pc6Var8.a0(360928);
                            break;
                        case 25:
                            pc6 pc6Var9 = new pc6();
                            eVar2.presentFragment(pc6Var9);
                            pc6Var9.b0(360928);
                            pc6Var9.a0(32);
                            break;
                        case 26:
                            pc6 pc6Var10 = new pc6();
                            eVar2.presentFragment(pc6Var10);
                            pc6Var10.b0(360928);
                            pc6Var10.a0(64);
                            break;
                        case 27:
                            eVar2.presentFragment(new us(1));
                            break;
                        case 28:
                            pc6 pc6Var11 = new pc6();
                            eVar2.presentFragment(pc6Var11);
                            pc6Var11.b0(360928);
                            pc6Var11.a0(128);
                            break;
                        default:
                            pc6 pc6Var12 = new pc6();
                            eVar2.presentFragment(pc6Var12);
                            pc6Var12.b0(360928);
                            pc6Var12.a0(256);
                            break;
                    }
                }
            });
        } else {
            px8Var18 = null;
        }
        if (F(currentAccount, 10)) {
            b2 = 12;
            px8Var19 = new px8(812, qf6.L0(2131746736), qf6.L0(2131743868), R.drawable.msg_settings_premium, new Runnable() { // from class: kx8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b2;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            dq8 dq8Var = new dq8(eVar2, 11, false);
                            dq8Var.A0();
                            eVar2.showDialog(dq8Var);
                            break;
                        case 1:
                            dq8 dq8Var2 = new dq8(eVar2, 1, false);
                            dq8Var2.A0();
                            eVar2.showDialog(dq8Var2);
                            break;
                        case 2:
                            dq8 dq8Var3 = new dq8(eVar2, 2, false);
                            dq8Var3.A0();
                            eVar2.showDialog(dq8Var3);
                            break;
                        case 3:
                            dq8 dq8Var4 = new dq8(eVar2, 8, false);
                            dq8Var4.A0();
                            eVar2.showDialog(dq8Var4);
                            break;
                        case 4:
                            dq8 dq8Var5 = new dq8(eVar2, 3, false);
                            dq8Var5.A0();
                            eVar2.showDialog(dq8Var5);
                            break;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 6:
                            dq8 dq8Var6 = new dq8(eVar2, 4, false);
                            dq8Var6.A0();
                            eVar2.showDialog(dq8Var6);
                            break;
                        case 7:
                            dq8 dq8Var7 = new dq8(eVar2, 5, false);
                            dq8Var7.A0();
                            eVar2.showDialog(dq8Var7);
                            break;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 9:
                            dq8 dq8Var8 = new dq8(eVar2, 9, false);
                            dq8Var8.A0();
                            eVar2.showDialog(dq8Var8);
                            break;
                        case 10:
                            dq8 dq8Var9 = new dq8(eVar2, 6, false);
                            dq8Var9.A0();
                            eVar2.showDialog(dq8Var9);
                            break;
                        case 11:
                            dq8 dq8Var10 = new dq8(eVar2, 7, false);
                            dq8Var10.A0();
                            eVar2.showDialog(dq8Var10);
                            break;
                        case 12:
                            dq8 dq8Var11 = new dq8(eVar2, 10, false);
                            dq8Var11.A0();
                            eVar2.showDialog(dq8Var11);
                            break;
                        case 13:
                            dq8 dq8Var12 = new dq8(eVar2, 12, false);
                            dq8Var12.A0();
                            eVar2.showDialog(dq8Var12);
                            break;
                        case 14:
                            eVar2.presentFragment(new pc6());
                            break;
                        case 15:
                            pc6 pc6Var = new pc6();
                            eVar2.presentFragment(pc6Var);
                            pc6Var.a0(3);
                            break;
                        case 16:
                            eVar2.presentFragment(new us(0));
                            break;
                        case 17:
                            pc6 pc6Var2 = new pc6();
                            eVar2.presentFragment(pc6Var2);
                            pc6Var2.b0(3);
                            pc6Var2.a0(1);
                            break;
                        case 18:
                            pc6 pc6Var3 = new pc6();
                            eVar2.presentFragment(pc6Var3);
                            pc6Var3.b0(3);
                            pc6Var3.a0(2);
                            break;
                        case 19:
                            pc6 pc6Var4 = new pc6();
                            eVar2.presentFragment(pc6Var4);
                            pc6Var4.a0(28700);
                            break;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 21:
                            pc6 pc6Var5 = new pc6();
                            eVar2.presentFragment(pc6Var5);
                            pc6Var5.b0(28700);
                            pc6Var5.a0(16388);
                            break;
                        case 22:
                            pc6 pc6Var6 = new pc6();
                            eVar2.presentFragment(pc6Var6);
                            pc6Var6.b0(28700);
                            pc6Var6.a0(8200);
                            break;
                        case 23:
                            pc6 pc6Var7 = new pc6();
                            eVar2.presentFragment(pc6Var7);
                            pc6Var7.b0(28700);
                            pc6Var7.a0(4112);
                            break;
                        case 24:
                            pc6 pc6Var8 = new pc6();
                            eVar2.presentFragment(pc6Var8);
                            pc6Var8.a0(360928);
                            break;
                        case 25:
                            pc6 pc6Var9 = new pc6();
                            eVar2.presentFragment(pc6Var9);
                            pc6Var9.b0(360928);
                            pc6Var9.a0(32);
                            break;
                        case 26:
                            pc6 pc6Var10 = new pc6();
                            eVar2.presentFragment(pc6Var10);
                            pc6Var10.b0(360928);
                            pc6Var10.a0(64);
                            break;
                        case 27:
                            eVar2.presentFragment(new us(1));
                            break;
                        case 28:
                            pc6 pc6Var11 = new pc6();
                            eVar2.presentFragment(pc6Var11);
                            pc6Var11.b0(360928);
                            pc6Var11.a0(128);
                            break;
                        default:
                            pc6 pc6Var12 = new pc6();
                            eVar2.presentFragment(pc6Var12);
                            pc6Var12.b0(360928);
                            pc6Var12.a0(256);
                            break;
                    }
                }
            });
        } else {
            b2 = 12;
            px8Var19 = null;
        }
        if (F(currentAccount, b2)) {
            final byte b98 = 13;
            px8Var20 = new px8(813, qf6.L0(2131746720), qf6.L0(2131743868), R.drawable.msg_settings_premium, new Runnable() { // from class: kx8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b98;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            dq8 dq8Var = new dq8(eVar2, 11, false);
                            dq8Var.A0();
                            eVar2.showDialog(dq8Var);
                            break;
                        case 1:
                            dq8 dq8Var2 = new dq8(eVar2, 1, false);
                            dq8Var2.A0();
                            eVar2.showDialog(dq8Var2);
                            break;
                        case 2:
                            dq8 dq8Var3 = new dq8(eVar2, 2, false);
                            dq8Var3.A0();
                            eVar2.showDialog(dq8Var3);
                            break;
                        case 3:
                            dq8 dq8Var4 = new dq8(eVar2, 8, false);
                            dq8Var4.A0();
                            eVar2.showDialog(dq8Var4);
                            break;
                        case 4:
                            dq8 dq8Var5 = new dq8(eVar2, 3, false);
                            dq8Var5.A0();
                            eVar2.showDialog(dq8Var5);
                            break;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 6:
                            dq8 dq8Var6 = new dq8(eVar2, 4, false);
                            dq8Var6.A0();
                            eVar2.showDialog(dq8Var6);
                            break;
                        case 7:
                            dq8 dq8Var7 = new dq8(eVar2, 5, false);
                            dq8Var7.A0();
                            eVar2.showDialog(dq8Var7);
                            break;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 9:
                            dq8 dq8Var8 = new dq8(eVar2, 9, false);
                            dq8Var8.A0();
                            eVar2.showDialog(dq8Var8);
                            break;
                        case 10:
                            dq8 dq8Var9 = new dq8(eVar2, 6, false);
                            dq8Var9.A0();
                            eVar2.showDialog(dq8Var9);
                            break;
                        case 11:
                            dq8 dq8Var10 = new dq8(eVar2, 7, false);
                            dq8Var10.A0();
                            eVar2.showDialog(dq8Var10);
                            break;
                        case 12:
                            dq8 dq8Var11 = new dq8(eVar2, 10, false);
                            dq8Var11.A0();
                            eVar2.showDialog(dq8Var11);
                            break;
                        case 13:
                            dq8 dq8Var12 = new dq8(eVar2, 12, false);
                            dq8Var12.A0();
                            eVar2.showDialog(dq8Var12);
                            break;
                        case 14:
                            eVar2.presentFragment(new pc6());
                            break;
                        case 15:
                            pc6 pc6Var = new pc6();
                            eVar2.presentFragment(pc6Var);
                            pc6Var.a0(3);
                            break;
                        case 16:
                            eVar2.presentFragment(new us(0));
                            break;
                        case 17:
                            pc6 pc6Var2 = new pc6();
                            eVar2.presentFragment(pc6Var2);
                            pc6Var2.b0(3);
                            pc6Var2.a0(1);
                            break;
                        case 18:
                            pc6 pc6Var3 = new pc6();
                            eVar2.presentFragment(pc6Var3);
                            pc6Var3.b0(3);
                            pc6Var3.a0(2);
                            break;
                        case 19:
                            pc6 pc6Var4 = new pc6();
                            eVar2.presentFragment(pc6Var4);
                            pc6Var4.a0(28700);
                            break;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 21:
                            pc6 pc6Var5 = new pc6();
                            eVar2.presentFragment(pc6Var5);
                            pc6Var5.b0(28700);
                            pc6Var5.a0(16388);
                            break;
                        case 22:
                            pc6 pc6Var6 = new pc6();
                            eVar2.presentFragment(pc6Var6);
                            pc6Var6.b0(28700);
                            pc6Var6.a0(8200);
                            break;
                        case 23:
                            pc6 pc6Var7 = new pc6();
                            eVar2.presentFragment(pc6Var7);
                            pc6Var7.b0(28700);
                            pc6Var7.a0(4112);
                            break;
                        case 24:
                            pc6 pc6Var8 = new pc6();
                            eVar2.presentFragment(pc6Var8);
                            pc6Var8.a0(360928);
                            break;
                        case 25:
                            pc6 pc6Var9 = new pc6();
                            eVar2.presentFragment(pc6Var9);
                            pc6Var9.b0(360928);
                            pc6Var9.a0(32);
                            break;
                        case 26:
                            pc6 pc6Var10 = new pc6();
                            eVar2.presentFragment(pc6Var10);
                            pc6Var10.b0(360928);
                            pc6Var10.a0(64);
                            break;
                        case 27:
                            eVar2.presentFragment(new us(1));
                            break;
                        case 28:
                            pc6 pc6Var11 = new pc6();
                            eVar2.presentFragment(pc6Var11);
                            pc6Var11.b0(360928);
                            pc6Var11.a0(128);
                            break;
                        default:
                            pc6 pc6Var12 = new pc6();
                            eVar2.presentFragment(pc6Var12);
                            pc6Var12.b0(360928);
                            pc6Var12.a0(256);
                            break;
                    }
                }
            });
        } else {
            px8Var20 = null;
        }
        final byte b99 = 14;
        px8 px8Var134 = new px8(900, qf6.L0(2131746782), null, R.drawable.msg2_battery, new Runnable() { // from class: kx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b99;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        dq8 dq8Var = new dq8(eVar2, 11, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                    case 1:
                        dq8 dq8Var2 = new dq8(eVar2, 1, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
                        break;
                    case 2:
                        dq8 dq8Var3 = new dq8(eVar2, 2, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        break;
                    case 3:
                        dq8 dq8Var4 = new dq8(eVar2, 8, false);
                        dq8Var4.A0();
                        eVar2.showDialog(dq8Var4);
                        break;
                    case 4:
                        dq8 dq8Var5 = new dq8(eVar2, 3, false);
                        dq8Var5.A0();
                        eVar2.showDialog(dq8Var5);
                        break;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 6:
                        dq8 dq8Var6 = new dq8(eVar2, 4, false);
                        dq8Var6.A0();
                        eVar2.showDialog(dq8Var6);
                        break;
                    case 7:
                        dq8 dq8Var7 = new dq8(eVar2, 5, false);
                        dq8Var7.A0();
                        eVar2.showDialog(dq8Var7);
                        break;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        dq8 dq8Var8 = new dq8(eVar2, 9, false);
                        dq8Var8.A0();
                        eVar2.showDialog(dq8Var8);
                        break;
                    case 10:
                        dq8 dq8Var9 = new dq8(eVar2, 6, false);
                        dq8Var9.A0();
                        eVar2.showDialog(dq8Var9);
                        break;
                    case 11:
                        dq8 dq8Var10 = new dq8(eVar2, 7, false);
                        dq8Var10.A0();
                        eVar2.showDialog(dq8Var10);
                        break;
                    case 12:
                        dq8 dq8Var11 = new dq8(eVar2, 10, false);
                        dq8Var11.A0();
                        eVar2.showDialog(dq8Var11);
                        break;
                    case 13:
                        dq8 dq8Var12 = new dq8(eVar2, 12, false);
                        dq8Var12.A0();
                        eVar2.showDialog(dq8Var12);
                        break;
                    case 14:
                        eVar2.presentFragment(new pc6());
                        break;
                    case 15:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.a0(3);
                        break;
                    case 16:
                        eVar2.presentFragment(new us(0));
                        break;
                    case 17:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.b0(3);
                        pc6Var2.a0(1);
                        break;
                    case 18:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.b0(3);
                        pc6Var3.a0(2);
                        break;
                    case 19:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(28700);
                        break;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 21:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        pc6Var5.b0(28700);
                        pc6Var5.a0(16388);
                        break;
                    case 22:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(28700);
                        pc6Var6.a0(8200);
                        break;
                    case 23:
                        pc6 pc6Var7 = new pc6();
                        eVar2.presentFragment(pc6Var7);
                        pc6Var7.b0(28700);
                        pc6Var7.a0(4112);
                        break;
                    case 24:
                        pc6 pc6Var8 = new pc6();
                        eVar2.presentFragment(pc6Var8);
                        pc6Var8.a0(360928);
                        break;
                    case 25:
                        pc6 pc6Var9 = new pc6();
                        eVar2.presentFragment(pc6Var9);
                        pc6Var9.b0(360928);
                        pc6Var9.a0(32);
                        break;
                    case 26:
                        pc6 pc6Var10 = new pc6();
                        eVar2.presentFragment(pc6Var10);
                        pc6Var10.b0(360928);
                        pc6Var10.a0(64);
                        break;
                    case 27:
                        eVar2.presentFragment(new us(1));
                        break;
                    case 28:
                        pc6 pc6Var11 = new pc6();
                        eVar2.presentFragment(pc6Var11);
                        pc6Var11.b0(360928);
                        pc6Var11.a0(128);
                        break;
                    default:
                        pc6 pc6Var12 = new pc6();
                        eVar2.presentFragment(pc6Var12);
                        pc6Var12.b0(360928);
                        pc6Var12.a0(256);
                        break;
                }
            }
        });
        px8Var134.h = "tg://settings/power-saving";
        final byte b100 = 15;
        px8 px8Var135 = new px8(901, qf6.L0(2131748593), qf6.L0(2131746782), R.drawable.msg2_battery, new Runnable() { // from class: kx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b100;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        dq8 dq8Var = new dq8(eVar2, 11, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                    case 1:
                        dq8 dq8Var2 = new dq8(eVar2, 1, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
                        break;
                    case 2:
                        dq8 dq8Var3 = new dq8(eVar2, 2, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        break;
                    case 3:
                        dq8 dq8Var4 = new dq8(eVar2, 8, false);
                        dq8Var4.A0();
                        eVar2.showDialog(dq8Var4);
                        break;
                    case 4:
                        dq8 dq8Var5 = new dq8(eVar2, 3, false);
                        dq8Var5.A0();
                        eVar2.showDialog(dq8Var5);
                        break;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 6:
                        dq8 dq8Var6 = new dq8(eVar2, 4, false);
                        dq8Var6.A0();
                        eVar2.showDialog(dq8Var6);
                        break;
                    case 7:
                        dq8 dq8Var7 = new dq8(eVar2, 5, false);
                        dq8Var7.A0();
                        eVar2.showDialog(dq8Var7);
                        break;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        dq8 dq8Var8 = new dq8(eVar2, 9, false);
                        dq8Var8.A0();
                        eVar2.showDialog(dq8Var8);
                        break;
                    case 10:
                        dq8 dq8Var9 = new dq8(eVar2, 6, false);
                        dq8Var9.A0();
                        eVar2.showDialog(dq8Var9);
                        break;
                    case 11:
                        dq8 dq8Var10 = new dq8(eVar2, 7, false);
                        dq8Var10.A0();
                        eVar2.showDialog(dq8Var10);
                        break;
                    case 12:
                        dq8 dq8Var11 = new dq8(eVar2, 10, false);
                        dq8Var11.A0();
                        eVar2.showDialog(dq8Var11);
                        break;
                    case 13:
                        dq8 dq8Var12 = new dq8(eVar2, 12, false);
                        dq8Var12.A0();
                        eVar2.showDialog(dq8Var12);
                        break;
                    case 14:
                        eVar2.presentFragment(new pc6());
                        break;
                    case 15:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.a0(3);
                        break;
                    case 16:
                        eVar2.presentFragment(new us(0));
                        break;
                    case 17:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.b0(3);
                        pc6Var2.a0(1);
                        break;
                    case 18:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.b0(3);
                        pc6Var3.a0(2);
                        break;
                    case 19:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(28700);
                        break;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 21:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        pc6Var5.b0(28700);
                        pc6Var5.a0(16388);
                        break;
                    case 22:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(28700);
                        pc6Var6.a0(8200);
                        break;
                    case 23:
                        pc6 pc6Var7 = new pc6();
                        eVar2.presentFragment(pc6Var7);
                        pc6Var7.b0(28700);
                        pc6Var7.a0(4112);
                        break;
                    case 24:
                        pc6 pc6Var8 = new pc6();
                        eVar2.presentFragment(pc6Var8);
                        pc6Var8.a0(360928);
                        break;
                    case 25:
                        pc6 pc6Var9 = new pc6();
                        eVar2.presentFragment(pc6Var9);
                        pc6Var9.b0(360928);
                        pc6Var9.a0(32);
                        break;
                    case 26:
                        pc6 pc6Var10 = new pc6();
                        eVar2.presentFragment(pc6Var10);
                        pc6Var10.b0(360928);
                        pc6Var10.a0(64);
                        break;
                    case 27:
                        eVar2.presentFragment(new us(1));
                        break;
                    case 28:
                        pc6 pc6Var11 = new pc6();
                        eVar2.presentFragment(pc6Var11);
                        pc6Var11.b0(360928);
                        pc6Var11.a0(128);
                        break;
                    default:
                        pc6 pc6Var12 = new pc6();
                        eVar2.presentFragment(pc6Var12);
                        pc6Var12.b0(360928);
                        pc6Var12.a0(256);
                        break;
                }
            }
        });
        px8Var135.h = "tg://settings/power-saving/stickers";
        final byte b101 = 17;
        px8 px8Var136 = new px8(902, qf6.L0(2131748605), null, qf6.L0(2131746782), qf6.L0(2131748593), R.drawable.msg2_battery, new Runnable() { // from class: kx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b101;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        dq8 dq8Var = new dq8(eVar2, 11, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                    case 1:
                        dq8 dq8Var2 = new dq8(eVar2, 1, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
                        break;
                    case 2:
                        dq8 dq8Var3 = new dq8(eVar2, 2, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        break;
                    case 3:
                        dq8 dq8Var4 = new dq8(eVar2, 8, false);
                        dq8Var4.A0();
                        eVar2.showDialog(dq8Var4);
                        break;
                    case 4:
                        dq8 dq8Var5 = new dq8(eVar2, 3, false);
                        dq8Var5.A0();
                        eVar2.showDialog(dq8Var5);
                        break;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 6:
                        dq8 dq8Var6 = new dq8(eVar2, 4, false);
                        dq8Var6.A0();
                        eVar2.showDialog(dq8Var6);
                        break;
                    case 7:
                        dq8 dq8Var7 = new dq8(eVar2, 5, false);
                        dq8Var7.A0();
                        eVar2.showDialog(dq8Var7);
                        break;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        dq8 dq8Var8 = new dq8(eVar2, 9, false);
                        dq8Var8.A0();
                        eVar2.showDialog(dq8Var8);
                        break;
                    case 10:
                        dq8 dq8Var9 = new dq8(eVar2, 6, false);
                        dq8Var9.A0();
                        eVar2.showDialog(dq8Var9);
                        break;
                    case 11:
                        dq8 dq8Var10 = new dq8(eVar2, 7, false);
                        dq8Var10.A0();
                        eVar2.showDialog(dq8Var10);
                        break;
                    case 12:
                        dq8 dq8Var11 = new dq8(eVar2, 10, false);
                        dq8Var11.A0();
                        eVar2.showDialog(dq8Var11);
                        break;
                    case 13:
                        dq8 dq8Var12 = new dq8(eVar2, 12, false);
                        dq8Var12.A0();
                        eVar2.showDialog(dq8Var12);
                        break;
                    case 14:
                        eVar2.presentFragment(new pc6());
                        break;
                    case 15:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.a0(3);
                        break;
                    case 16:
                        eVar2.presentFragment(new us(0));
                        break;
                    case 17:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.b0(3);
                        pc6Var2.a0(1);
                        break;
                    case 18:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.b0(3);
                        pc6Var3.a0(2);
                        break;
                    case 19:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(28700);
                        break;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 21:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        pc6Var5.b0(28700);
                        pc6Var5.a0(16388);
                        break;
                    case 22:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(28700);
                        pc6Var6.a0(8200);
                        break;
                    case 23:
                        pc6 pc6Var7 = new pc6();
                        eVar2.presentFragment(pc6Var7);
                        pc6Var7.b0(28700);
                        pc6Var7.a0(4112);
                        break;
                    case 24:
                        pc6 pc6Var8 = new pc6();
                        eVar2.presentFragment(pc6Var8);
                        pc6Var8.a0(360928);
                        break;
                    case 25:
                        pc6 pc6Var9 = new pc6();
                        eVar2.presentFragment(pc6Var9);
                        pc6Var9.b0(360928);
                        pc6Var9.a0(32);
                        break;
                    case 26:
                        pc6 pc6Var10 = new pc6();
                        eVar2.presentFragment(pc6Var10);
                        pc6Var10.b0(360928);
                        pc6Var10.a0(64);
                        break;
                    case 27:
                        eVar2.presentFragment(new us(1));
                        break;
                    case 28:
                        pc6 pc6Var11 = new pc6();
                        eVar2.presentFragment(pc6Var11);
                        pc6Var11.b0(360928);
                        pc6Var11.a0(128);
                        break;
                    default:
                        pc6 pc6Var12 = new pc6();
                        eVar2.presentFragment(pc6Var12);
                        pc6Var12.b0(360928);
                        pc6Var12.a0(256);
                        break;
                }
            }
        });
        final byte b102 = 18;
        px8 px8Var137 = new px8(903, qf6.L0(2131748607), null, qf6.L0(2131746782), qf6.L0(2131748593), R.drawable.msg2_battery, new Runnable() { // from class: kx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b102;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        dq8 dq8Var = new dq8(eVar2, 11, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                    case 1:
                        dq8 dq8Var2 = new dq8(eVar2, 1, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
                        break;
                    case 2:
                        dq8 dq8Var3 = new dq8(eVar2, 2, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        break;
                    case 3:
                        dq8 dq8Var4 = new dq8(eVar2, 8, false);
                        dq8Var4.A0();
                        eVar2.showDialog(dq8Var4);
                        break;
                    case 4:
                        dq8 dq8Var5 = new dq8(eVar2, 3, false);
                        dq8Var5.A0();
                        eVar2.showDialog(dq8Var5);
                        break;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 6:
                        dq8 dq8Var6 = new dq8(eVar2, 4, false);
                        dq8Var6.A0();
                        eVar2.showDialog(dq8Var6);
                        break;
                    case 7:
                        dq8 dq8Var7 = new dq8(eVar2, 5, false);
                        dq8Var7.A0();
                        eVar2.showDialog(dq8Var7);
                        break;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        dq8 dq8Var8 = new dq8(eVar2, 9, false);
                        dq8Var8.A0();
                        eVar2.showDialog(dq8Var8);
                        break;
                    case 10:
                        dq8 dq8Var9 = new dq8(eVar2, 6, false);
                        dq8Var9.A0();
                        eVar2.showDialog(dq8Var9);
                        break;
                    case 11:
                        dq8 dq8Var10 = new dq8(eVar2, 7, false);
                        dq8Var10.A0();
                        eVar2.showDialog(dq8Var10);
                        break;
                    case 12:
                        dq8 dq8Var11 = new dq8(eVar2, 10, false);
                        dq8Var11.A0();
                        eVar2.showDialog(dq8Var11);
                        break;
                    case 13:
                        dq8 dq8Var12 = new dq8(eVar2, 12, false);
                        dq8Var12.A0();
                        eVar2.showDialog(dq8Var12);
                        break;
                    case 14:
                        eVar2.presentFragment(new pc6());
                        break;
                    case 15:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.a0(3);
                        break;
                    case 16:
                        eVar2.presentFragment(new us(0));
                        break;
                    case 17:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.b0(3);
                        pc6Var2.a0(1);
                        break;
                    case 18:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.b0(3);
                        pc6Var3.a0(2);
                        break;
                    case 19:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(28700);
                        break;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 21:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        pc6Var5.b0(28700);
                        pc6Var5.a0(16388);
                        break;
                    case 22:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(28700);
                        pc6Var6.a0(8200);
                        break;
                    case 23:
                        pc6 pc6Var7 = new pc6();
                        eVar2.presentFragment(pc6Var7);
                        pc6Var7.b0(28700);
                        pc6Var7.a0(4112);
                        break;
                    case 24:
                        pc6 pc6Var8 = new pc6();
                        eVar2.presentFragment(pc6Var8);
                        pc6Var8.a0(360928);
                        break;
                    case 25:
                        pc6 pc6Var9 = new pc6();
                        eVar2.presentFragment(pc6Var9);
                        pc6Var9.b0(360928);
                        pc6Var9.a0(32);
                        break;
                    case 26:
                        pc6 pc6Var10 = new pc6();
                        eVar2.presentFragment(pc6Var10);
                        pc6Var10.b0(360928);
                        pc6Var10.a0(64);
                        break;
                    case 27:
                        eVar2.presentFragment(new us(1));
                        break;
                    case 28:
                        pc6 pc6Var11 = new pc6();
                        eVar2.presentFragment(pc6Var11);
                        pc6Var11.b0(360928);
                        pc6Var11.a0(128);
                        break;
                    default:
                        pc6 pc6Var12 = new pc6();
                        eVar2.presentFragment(pc6Var12);
                        pc6Var12.b0(360928);
                        pc6Var12.a0(256);
                        break;
                }
            }
        });
        final byte b103 = 19;
        px8 px8Var138 = new px8(904, qf6.L0(2131748598), qf6.L0(2131746782), R.drawable.msg2_battery, new Runnable() { // from class: kx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b103;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        dq8 dq8Var = new dq8(eVar2, 11, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                    case 1:
                        dq8 dq8Var2 = new dq8(eVar2, 1, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
                        break;
                    case 2:
                        dq8 dq8Var3 = new dq8(eVar2, 2, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        break;
                    case 3:
                        dq8 dq8Var4 = new dq8(eVar2, 8, false);
                        dq8Var4.A0();
                        eVar2.showDialog(dq8Var4);
                        break;
                    case 4:
                        dq8 dq8Var5 = new dq8(eVar2, 3, false);
                        dq8Var5.A0();
                        eVar2.showDialog(dq8Var5);
                        break;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 6:
                        dq8 dq8Var6 = new dq8(eVar2, 4, false);
                        dq8Var6.A0();
                        eVar2.showDialog(dq8Var6);
                        break;
                    case 7:
                        dq8 dq8Var7 = new dq8(eVar2, 5, false);
                        dq8Var7.A0();
                        eVar2.showDialog(dq8Var7);
                        break;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        dq8 dq8Var8 = new dq8(eVar2, 9, false);
                        dq8Var8.A0();
                        eVar2.showDialog(dq8Var8);
                        break;
                    case 10:
                        dq8 dq8Var9 = new dq8(eVar2, 6, false);
                        dq8Var9.A0();
                        eVar2.showDialog(dq8Var9);
                        break;
                    case 11:
                        dq8 dq8Var10 = new dq8(eVar2, 7, false);
                        dq8Var10.A0();
                        eVar2.showDialog(dq8Var10);
                        break;
                    case 12:
                        dq8 dq8Var11 = new dq8(eVar2, 10, false);
                        dq8Var11.A0();
                        eVar2.showDialog(dq8Var11);
                        break;
                    case 13:
                        dq8 dq8Var12 = new dq8(eVar2, 12, false);
                        dq8Var12.A0();
                        eVar2.showDialog(dq8Var12);
                        break;
                    case 14:
                        eVar2.presentFragment(new pc6());
                        break;
                    case 15:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.a0(3);
                        break;
                    case 16:
                        eVar2.presentFragment(new us(0));
                        break;
                    case 17:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.b0(3);
                        pc6Var2.a0(1);
                        break;
                    case 18:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.b0(3);
                        pc6Var3.a0(2);
                        break;
                    case 19:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(28700);
                        break;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 21:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        pc6Var5.b0(28700);
                        pc6Var5.a0(16388);
                        break;
                    case 22:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(28700);
                        pc6Var6.a0(8200);
                        break;
                    case 23:
                        pc6 pc6Var7 = new pc6();
                        eVar2.presentFragment(pc6Var7);
                        pc6Var7.b0(28700);
                        pc6Var7.a0(4112);
                        break;
                    case 24:
                        pc6 pc6Var8 = new pc6();
                        eVar2.presentFragment(pc6Var8);
                        pc6Var8.a0(360928);
                        break;
                    case 25:
                        pc6 pc6Var9 = new pc6();
                        eVar2.presentFragment(pc6Var9);
                        pc6Var9.b0(360928);
                        pc6Var9.a0(32);
                        break;
                    case 26:
                        pc6 pc6Var10 = new pc6();
                        eVar2.presentFragment(pc6Var10);
                        pc6Var10.b0(360928);
                        pc6Var10.a0(64);
                        break;
                    case 27:
                        eVar2.presentFragment(new us(1));
                        break;
                    case 28:
                        pc6 pc6Var11 = new pc6();
                        eVar2.presentFragment(pc6Var11);
                        pc6Var11.b0(360928);
                        pc6Var11.a0(128);
                        break;
                    default:
                        pc6 pc6Var12 = new pc6();
                        eVar2.presentFragment(pc6Var12);
                        pc6Var12.b0(360928);
                        pc6Var12.a0(256);
                        break;
                }
            }
        });
        px8Var138.h = "tg://settings/power-saving/emoji";
        final byte b104 = 21;
        px8 px8Var139 = new px8(905, qf6.L0(2131748605), null, qf6.L0(2131746782), qf6.L0(2131748598), R.drawable.msg2_battery, new Runnable() { // from class: kx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b104;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        dq8 dq8Var = new dq8(eVar2, 11, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                    case 1:
                        dq8 dq8Var2 = new dq8(eVar2, 1, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
                        break;
                    case 2:
                        dq8 dq8Var3 = new dq8(eVar2, 2, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        break;
                    case 3:
                        dq8 dq8Var4 = new dq8(eVar2, 8, false);
                        dq8Var4.A0();
                        eVar2.showDialog(dq8Var4);
                        break;
                    case 4:
                        dq8 dq8Var5 = new dq8(eVar2, 3, false);
                        dq8Var5.A0();
                        eVar2.showDialog(dq8Var5);
                        break;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 6:
                        dq8 dq8Var6 = new dq8(eVar2, 4, false);
                        dq8Var6.A0();
                        eVar2.showDialog(dq8Var6);
                        break;
                    case 7:
                        dq8 dq8Var7 = new dq8(eVar2, 5, false);
                        dq8Var7.A0();
                        eVar2.showDialog(dq8Var7);
                        break;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        dq8 dq8Var8 = new dq8(eVar2, 9, false);
                        dq8Var8.A0();
                        eVar2.showDialog(dq8Var8);
                        break;
                    case 10:
                        dq8 dq8Var9 = new dq8(eVar2, 6, false);
                        dq8Var9.A0();
                        eVar2.showDialog(dq8Var9);
                        break;
                    case 11:
                        dq8 dq8Var10 = new dq8(eVar2, 7, false);
                        dq8Var10.A0();
                        eVar2.showDialog(dq8Var10);
                        break;
                    case 12:
                        dq8 dq8Var11 = new dq8(eVar2, 10, false);
                        dq8Var11.A0();
                        eVar2.showDialog(dq8Var11);
                        break;
                    case 13:
                        dq8 dq8Var12 = new dq8(eVar2, 12, false);
                        dq8Var12.A0();
                        eVar2.showDialog(dq8Var12);
                        break;
                    case 14:
                        eVar2.presentFragment(new pc6());
                        break;
                    case 15:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.a0(3);
                        break;
                    case 16:
                        eVar2.presentFragment(new us(0));
                        break;
                    case 17:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.b0(3);
                        pc6Var2.a0(1);
                        break;
                    case 18:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.b0(3);
                        pc6Var3.a0(2);
                        break;
                    case 19:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(28700);
                        break;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 21:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        pc6Var5.b0(28700);
                        pc6Var5.a0(16388);
                        break;
                    case 22:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(28700);
                        pc6Var6.a0(8200);
                        break;
                    case 23:
                        pc6 pc6Var7 = new pc6();
                        eVar2.presentFragment(pc6Var7);
                        pc6Var7.b0(28700);
                        pc6Var7.a0(4112);
                        break;
                    case 24:
                        pc6 pc6Var8 = new pc6();
                        eVar2.presentFragment(pc6Var8);
                        pc6Var8.a0(360928);
                        break;
                    case 25:
                        pc6 pc6Var9 = new pc6();
                        eVar2.presentFragment(pc6Var9);
                        pc6Var9.b0(360928);
                        pc6Var9.a0(32);
                        break;
                    case 26:
                        pc6 pc6Var10 = new pc6();
                        eVar2.presentFragment(pc6Var10);
                        pc6Var10.b0(360928);
                        pc6Var10.a0(64);
                        break;
                    case 27:
                        eVar2.presentFragment(new us(1));
                        break;
                    case 28:
                        pc6 pc6Var11 = new pc6();
                        eVar2.presentFragment(pc6Var11);
                        pc6Var11.b0(360928);
                        pc6Var11.a0(128);
                        break;
                    default:
                        pc6 pc6Var12 = new pc6();
                        eVar2.presentFragment(pc6Var12);
                        pc6Var12.b0(360928);
                        pc6Var12.a0(256);
                        break;
                }
            }
        });
        final byte b105 = 22;
        px8 px8Var140 = new px8(906, qf6.L0(2131748604), null, qf6.L0(2131746782), qf6.L0(2131748598), R.drawable.msg2_battery, new Runnable() { // from class: kx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b105;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        dq8 dq8Var = new dq8(eVar2, 11, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                    case 1:
                        dq8 dq8Var2 = new dq8(eVar2, 1, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
                        break;
                    case 2:
                        dq8 dq8Var3 = new dq8(eVar2, 2, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        break;
                    case 3:
                        dq8 dq8Var4 = new dq8(eVar2, 8, false);
                        dq8Var4.A0();
                        eVar2.showDialog(dq8Var4);
                        break;
                    case 4:
                        dq8 dq8Var5 = new dq8(eVar2, 3, false);
                        dq8Var5.A0();
                        eVar2.showDialog(dq8Var5);
                        break;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 6:
                        dq8 dq8Var6 = new dq8(eVar2, 4, false);
                        dq8Var6.A0();
                        eVar2.showDialog(dq8Var6);
                        break;
                    case 7:
                        dq8 dq8Var7 = new dq8(eVar2, 5, false);
                        dq8Var7.A0();
                        eVar2.showDialog(dq8Var7);
                        break;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        dq8 dq8Var8 = new dq8(eVar2, 9, false);
                        dq8Var8.A0();
                        eVar2.showDialog(dq8Var8);
                        break;
                    case 10:
                        dq8 dq8Var9 = new dq8(eVar2, 6, false);
                        dq8Var9.A0();
                        eVar2.showDialog(dq8Var9);
                        break;
                    case 11:
                        dq8 dq8Var10 = new dq8(eVar2, 7, false);
                        dq8Var10.A0();
                        eVar2.showDialog(dq8Var10);
                        break;
                    case 12:
                        dq8 dq8Var11 = new dq8(eVar2, 10, false);
                        dq8Var11.A0();
                        eVar2.showDialog(dq8Var11);
                        break;
                    case 13:
                        dq8 dq8Var12 = new dq8(eVar2, 12, false);
                        dq8Var12.A0();
                        eVar2.showDialog(dq8Var12);
                        break;
                    case 14:
                        eVar2.presentFragment(new pc6());
                        break;
                    case 15:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.a0(3);
                        break;
                    case 16:
                        eVar2.presentFragment(new us(0));
                        break;
                    case 17:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.b0(3);
                        pc6Var2.a0(1);
                        break;
                    case 18:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.b0(3);
                        pc6Var3.a0(2);
                        break;
                    case 19:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(28700);
                        break;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 21:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        pc6Var5.b0(28700);
                        pc6Var5.a0(16388);
                        break;
                    case 22:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(28700);
                        pc6Var6.a0(8200);
                        break;
                    case 23:
                        pc6 pc6Var7 = new pc6();
                        eVar2.presentFragment(pc6Var7);
                        pc6Var7.b0(28700);
                        pc6Var7.a0(4112);
                        break;
                    case 24:
                        pc6 pc6Var8 = new pc6();
                        eVar2.presentFragment(pc6Var8);
                        pc6Var8.a0(360928);
                        break;
                    case 25:
                        pc6 pc6Var9 = new pc6();
                        eVar2.presentFragment(pc6Var9);
                        pc6Var9.b0(360928);
                        pc6Var9.a0(32);
                        break;
                    case 26:
                        pc6 pc6Var10 = new pc6();
                        eVar2.presentFragment(pc6Var10);
                        pc6Var10.b0(360928);
                        pc6Var10.a0(64);
                        break;
                    case 27:
                        eVar2.presentFragment(new us(1));
                        break;
                    case 28:
                        pc6 pc6Var11 = new pc6();
                        eVar2.presentFragment(pc6Var11);
                        pc6Var11.b0(360928);
                        pc6Var11.a0(128);
                        break;
                    default:
                        pc6 pc6Var12 = new pc6();
                        eVar2.presentFragment(pc6Var12);
                        pc6Var12.b0(360928);
                        pc6Var12.a0(256);
                        break;
                }
            }
        });
        final byte b106 = 23;
        px8 px8Var141 = new px8(907, qf6.L0(2131748607), null, qf6.L0(2131746782), qf6.L0(2131748598), R.drawable.msg2_battery, new Runnable() { // from class: kx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b106;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        dq8 dq8Var = new dq8(eVar2, 11, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                    case 1:
                        dq8 dq8Var2 = new dq8(eVar2, 1, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
                        break;
                    case 2:
                        dq8 dq8Var3 = new dq8(eVar2, 2, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        break;
                    case 3:
                        dq8 dq8Var4 = new dq8(eVar2, 8, false);
                        dq8Var4.A0();
                        eVar2.showDialog(dq8Var4);
                        break;
                    case 4:
                        dq8 dq8Var5 = new dq8(eVar2, 3, false);
                        dq8Var5.A0();
                        eVar2.showDialog(dq8Var5);
                        break;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 6:
                        dq8 dq8Var6 = new dq8(eVar2, 4, false);
                        dq8Var6.A0();
                        eVar2.showDialog(dq8Var6);
                        break;
                    case 7:
                        dq8 dq8Var7 = new dq8(eVar2, 5, false);
                        dq8Var7.A0();
                        eVar2.showDialog(dq8Var7);
                        break;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        dq8 dq8Var8 = new dq8(eVar2, 9, false);
                        dq8Var8.A0();
                        eVar2.showDialog(dq8Var8);
                        break;
                    case 10:
                        dq8 dq8Var9 = new dq8(eVar2, 6, false);
                        dq8Var9.A0();
                        eVar2.showDialog(dq8Var9);
                        break;
                    case 11:
                        dq8 dq8Var10 = new dq8(eVar2, 7, false);
                        dq8Var10.A0();
                        eVar2.showDialog(dq8Var10);
                        break;
                    case 12:
                        dq8 dq8Var11 = new dq8(eVar2, 10, false);
                        dq8Var11.A0();
                        eVar2.showDialog(dq8Var11);
                        break;
                    case 13:
                        dq8 dq8Var12 = new dq8(eVar2, 12, false);
                        dq8Var12.A0();
                        eVar2.showDialog(dq8Var12);
                        break;
                    case 14:
                        eVar2.presentFragment(new pc6());
                        break;
                    case 15:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.a0(3);
                        break;
                    case 16:
                        eVar2.presentFragment(new us(0));
                        break;
                    case 17:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.b0(3);
                        pc6Var2.a0(1);
                        break;
                    case 18:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.b0(3);
                        pc6Var3.a0(2);
                        break;
                    case 19:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(28700);
                        break;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 21:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        pc6Var5.b0(28700);
                        pc6Var5.a0(16388);
                        break;
                    case 22:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(28700);
                        pc6Var6.a0(8200);
                        break;
                    case 23:
                        pc6 pc6Var7 = new pc6();
                        eVar2.presentFragment(pc6Var7);
                        pc6Var7.b0(28700);
                        pc6Var7.a0(4112);
                        break;
                    case 24:
                        pc6 pc6Var8 = new pc6();
                        eVar2.presentFragment(pc6Var8);
                        pc6Var8.a0(360928);
                        break;
                    case 25:
                        pc6 pc6Var9 = new pc6();
                        eVar2.presentFragment(pc6Var9);
                        pc6Var9.b0(360928);
                        pc6Var9.a0(32);
                        break;
                    case 26:
                        pc6 pc6Var10 = new pc6();
                        eVar2.presentFragment(pc6Var10);
                        pc6Var10.b0(360928);
                        pc6Var10.a0(64);
                        break;
                    case 27:
                        eVar2.presentFragment(new us(1));
                        break;
                    case 28:
                        pc6 pc6Var11 = new pc6();
                        eVar2.presentFragment(pc6Var11);
                        pc6Var11.b0(360928);
                        pc6Var11.a0(128);
                        break;
                    default:
                        pc6 pc6Var12 = new pc6();
                        eVar2.presentFragment(pc6Var12);
                        pc6Var12.b0(360928);
                        pc6Var12.a0(256);
                        break;
                }
            }
        });
        final byte b107 = 24;
        px8 px8Var142 = new px8(908, qf6.L0(2131748599), qf6.L0(2131746782), R.drawable.msg2_battery, new Runnable() { // from class: kx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b107;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        dq8 dq8Var = new dq8(eVar2, 11, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                    case 1:
                        dq8 dq8Var2 = new dq8(eVar2, 1, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
                        break;
                    case 2:
                        dq8 dq8Var3 = new dq8(eVar2, 2, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        break;
                    case 3:
                        dq8 dq8Var4 = new dq8(eVar2, 8, false);
                        dq8Var4.A0();
                        eVar2.showDialog(dq8Var4);
                        break;
                    case 4:
                        dq8 dq8Var5 = new dq8(eVar2, 3, false);
                        dq8Var5.A0();
                        eVar2.showDialog(dq8Var5);
                        break;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 6:
                        dq8 dq8Var6 = new dq8(eVar2, 4, false);
                        dq8Var6.A0();
                        eVar2.showDialog(dq8Var6);
                        break;
                    case 7:
                        dq8 dq8Var7 = new dq8(eVar2, 5, false);
                        dq8Var7.A0();
                        eVar2.showDialog(dq8Var7);
                        break;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        dq8 dq8Var8 = new dq8(eVar2, 9, false);
                        dq8Var8.A0();
                        eVar2.showDialog(dq8Var8);
                        break;
                    case 10:
                        dq8 dq8Var9 = new dq8(eVar2, 6, false);
                        dq8Var9.A0();
                        eVar2.showDialog(dq8Var9);
                        break;
                    case 11:
                        dq8 dq8Var10 = new dq8(eVar2, 7, false);
                        dq8Var10.A0();
                        eVar2.showDialog(dq8Var10);
                        break;
                    case 12:
                        dq8 dq8Var11 = new dq8(eVar2, 10, false);
                        dq8Var11.A0();
                        eVar2.showDialog(dq8Var11);
                        break;
                    case 13:
                        dq8 dq8Var12 = new dq8(eVar2, 12, false);
                        dq8Var12.A0();
                        eVar2.showDialog(dq8Var12);
                        break;
                    case 14:
                        eVar2.presentFragment(new pc6());
                        break;
                    case 15:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.a0(3);
                        break;
                    case 16:
                        eVar2.presentFragment(new us(0));
                        break;
                    case 17:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.b0(3);
                        pc6Var2.a0(1);
                        break;
                    case 18:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.b0(3);
                        pc6Var3.a0(2);
                        break;
                    case 19:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(28700);
                        break;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 21:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        pc6Var5.b0(28700);
                        pc6Var5.a0(16388);
                        break;
                    case 22:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(28700);
                        pc6Var6.a0(8200);
                        break;
                    case 23:
                        pc6 pc6Var7 = new pc6();
                        eVar2.presentFragment(pc6Var7);
                        pc6Var7.b0(28700);
                        pc6Var7.a0(4112);
                        break;
                    case 24:
                        pc6 pc6Var8 = new pc6();
                        eVar2.presentFragment(pc6Var8);
                        pc6Var8.a0(360928);
                        break;
                    case 25:
                        pc6 pc6Var9 = new pc6();
                        eVar2.presentFragment(pc6Var9);
                        pc6Var9.b0(360928);
                        pc6Var9.a0(32);
                        break;
                    case 26:
                        pc6 pc6Var10 = new pc6();
                        eVar2.presentFragment(pc6Var10);
                        pc6Var10.b0(360928);
                        pc6Var10.a0(64);
                        break;
                    case 27:
                        eVar2.presentFragment(new us(1));
                        break;
                    case 28:
                        pc6 pc6Var11 = new pc6();
                        eVar2.presentFragment(pc6Var11);
                        pc6Var11.b0(360928);
                        pc6Var11.a0(128);
                        break;
                    default:
                        pc6 pc6Var12 = new pc6();
                        eVar2.presentFragment(pc6Var12);
                        pc6Var12.b0(360928);
                        pc6Var12.a0(256);
                        break;
                }
            }
        });
        px8Var142.h = "tg://settings/power-saving/effects";
        final byte b108 = 25;
        px8 px8Var143 = new px8(909, qf6.L0(2131748602), null, qf6.L0(2131746782), qf6.L0(2131748599), R.drawable.msg2_battery, new Runnable() { // from class: kx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b108;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        dq8 dq8Var = new dq8(eVar2, 11, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                    case 1:
                        dq8 dq8Var2 = new dq8(eVar2, 1, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
                        break;
                    case 2:
                        dq8 dq8Var3 = new dq8(eVar2, 2, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        break;
                    case 3:
                        dq8 dq8Var4 = new dq8(eVar2, 8, false);
                        dq8Var4.A0();
                        eVar2.showDialog(dq8Var4);
                        break;
                    case 4:
                        dq8 dq8Var5 = new dq8(eVar2, 3, false);
                        dq8Var5.A0();
                        eVar2.showDialog(dq8Var5);
                        break;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 6:
                        dq8 dq8Var6 = new dq8(eVar2, 4, false);
                        dq8Var6.A0();
                        eVar2.showDialog(dq8Var6);
                        break;
                    case 7:
                        dq8 dq8Var7 = new dq8(eVar2, 5, false);
                        dq8Var7.A0();
                        eVar2.showDialog(dq8Var7);
                        break;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        dq8 dq8Var8 = new dq8(eVar2, 9, false);
                        dq8Var8.A0();
                        eVar2.showDialog(dq8Var8);
                        break;
                    case 10:
                        dq8 dq8Var9 = new dq8(eVar2, 6, false);
                        dq8Var9.A0();
                        eVar2.showDialog(dq8Var9);
                        break;
                    case 11:
                        dq8 dq8Var10 = new dq8(eVar2, 7, false);
                        dq8Var10.A0();
                        eVar2.showDialog(dq8Var10);
                        break;
                    case 12:
                        dq8 dq8Var11 = new dq8(eVar2, 10, false);
                        dq8Var11.A0();
                        eVar2.showDialog(dq8Var11);
                        break;
                    case 13:
                        dq8 dq8Var12 = new dq8(eVar2, 12, false);
                        dq8Var12.A0();
                        eVar2.showDialog(dq8Var12);
                        break;
                    case 14:
                        eVar2.presentFragment(new pc6());
                        break;
                    case 15:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.a0(3);
                        break;
                    case 16:
                        eVar2.presentFragment(new us(0));
                        break;
                    case 17:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.b0(3);
                        pc6Var2.a0(1);
                        break;
                    case 18:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.b0(3);
                        pc6Var3.a0(2);
                        break;
                    case 19:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(28700);
                        break;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 21:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        pc6Var5.b0(28700);
                        pc6Var5.a0(16388);
                        break;
                    case 22:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(28700);
                        pc6Var6.a0(8200);
                        break;
                    case 23:
                        pc6 pc6Var7 = new pc6();
                        eVar2.presentFragment(pc6Var7);
                        pc6Var7.b0(28700);
                        pc6Var7.a0(4112);
                        break;
                    case 24:
                        pc6 pc6Var8 = new pc6();
                        eVar2.presentFragment(pc6Var8);
                        pc6Var8.a0(360928);
                        break;
                    case 25:
                        pc6 pc6Var9 = new pc6();
                        eVar2.presentFragment(pc6Var9);
                        pc6Var9.b0(360928);
                        pc6Var9.a0(32);
                        break;
                    case 26:
                        pc6 pc6Var10 = new pc6();
                        eVar2.presentFragment(pc6Var10);
                        pc6Var10.b0(360928);
                        pc6Var10.a0(64);
                        break;
                    case 27:
                        eVar2.presentFragment(new us(1));
                        break;
                    case 28:
                        pc6 pc6Var11 = new pc6();
                        eVar2.presentFragment(pc6Var11);
                        pc6Var11.b0(360928);
                        pc6Var11.a0(128);
                        break;
                    default:
                        pc6 pc6Var12 = new pc6();
                        eVar2.presentFragment(pc6Var12);
                        pc6Var12.b0(360928);
                        pc6Var12.a0(256);
                        break;
                }
            }
        });
        px8Var143.h = "tg://settings/power-saving/background";
        final byte b109 = 26;
        px8 px8Var144 = new px8(910, qf6.L0(2131748590), null, qf6.L0(2131746782), qf6.L0(2131748599), R.drawable.msg2_battery, new Runnable() { // from class: kx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b109;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        dq8 dq8Var = new dq8(eVar2, 11, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                    case 1:
                        dq8 dq8Var2 = new dq8(eVar2, 1, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
                        break;
                    case 2:
                        dq8 dq8Var3 = new dq8(eVar2, 2, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        break;
                    case 3:
                        dq8 dq8Var4 = new dq8(eVar2, 8, false);
                        dq8Var4.A0();
                        eVar2.showDialog(dq8Var4);
                        break;
                    case 4:
                        dq8 dq8Var5 = new dq8(eVar2, 3, false);
                        dq8Var5.A0();
                        eVar2.showDialog(dq8Var5);
                        break;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 6:
                        dq8 dq8Var6 = new dq8(eVar2, 4, false);
                        dq8Var6.A0();
                        eVar2.showDialog(dq8Var6);
                        break;
                    case 7:
                        dq8 dq8Var7 = new dq8(eVar2, 5, false);
                        dq8Var7.A0();
                        eVar2.showDialog(dq8Var7);
                        break;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        dq8 dq8Var8 = new dq8(eVar2, 9, false);
                        dq8Var8.A0();
                        eVar2.showDialog(dq8Var8);
                        break;
                    case 10:
                        dq8 dq8Var9 = new dq8(eVar2, 6, false);
                        dq8Var9.A0();
                        eVar2.showDialog(dq8Var9);
                        break;
                    case 11:
                        dq8 dq8Var10 = new dq8(eVar2, 7, false);
                        dq8Var10.A0();
                        eVar2.showDialog(dq8Var10);
                        break;
                    case 12:
                        dq8 dq8Var11 = new dq8(eVar2, 10, false);
                        dq8Var11.A0();
                        eVar2.showDialog(dq8Var11);
                        break;
                    case 13:
                        dq8 dq8Var12 = new dq8(eVar2, 12, false);
                        dq8Var12.A0();
                        eVar2.showDialog(dq8Var12);
                        break;
                    case 14:
                        eVar2.presentFragment(new pc6());
                        break;
                    case 15:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.a0(3);
                        break;
                    case 16:
                        eVar2.presentFragment(new us(0));
                        break;
                    case 17:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.b0(3);
                        pc6Var2.a0(1);
                        break;
                    case 18:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.b0(3);
                        pc6Var3.a0(2);
                        break;
                    case 19:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(28700);
                        break;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 21:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        pc6Var5.b0(28700);
                        pc6Var5.a0(16388);
                        break;
                    case 22:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(28700);
                        pc6Var6.a0(8200);
                        break;
                    case 23:
                        pc6 pc6Var7 = new pc6();
                        eVar2.presentFragment(pc6Var7);
                        pc6Var7.b0(28700);
                        pc6Var7.a0(4112);
                        break;
                    case 24:
                        pc6 pc6Var8 = new pc6();
                        eVar2.presentFragment(pc6Var8);
                        pc6Var8.a0(360928);
                        break;
                    case 25:
                        pc6 pc6Var9 = new pc6();
                        eVar2.presentFragment(pc6Var9);
                        pc6Var9.b0(360928);
                        pc6Var9.a0(32);
                        break;
                    case 26:
                        pc6 pc6Var10 = new pc6();
                        eVar2.presentFragment(pc6Var10);
                        pc6Var10.b0(360928);
                        pc6Var10.a0(64);
                        break;
                    case 27:
                        eVar2.presentFragment(new us(1));
                        break;
                    case 28:
                        pc6 pc6Var11 = new pc6();
                        eVar2.presentFragment(pc6Var11);
                        pc6Var11.b0(360928);
                        pc6Var11.a0(128);
                        break;
                    default:
                        pc6 pc6Var12 = new pc6();
                        eVar2.presentFragment(pc6Var12);
                        pc6Var12.b0(360928);
                        pc6Var12.a0(256);
                        break;
                }
            }
        });
        final byte b110 = 28;
        px8 px8Var145 = new px8(911, qf6.L0(2131748594), null, qf6.L0(2131746782), qf6.L0(2131748599), R.drawable.msg2_battery, new Runnable() { // from class: kx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b110;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        dq8 dq8Var = new dq8(eVar2, 11, false);
                        dq8Var.A0();
                        eVar2.showDialog(dq8Var);
                        break;
                    case 1:
                        dq8 dq8Var2 = new dq8(eVar2, 1, false);
                        dq8Var2.A0();
                        eVar2.showDialog(dq8Var2);
                        break;
                    case 2:
                        dq8 dq8Var3 = new dq8(eVar2, 2, false);
                        dq8Var3.A0();
                        eVar2.showDialog(dq8Var3);
                        break;
                    case 3:
                        dq8 dq8Var4 = new dq8(eVar2, 8, false);
                        dq8Var4.A0();
                        eVar2.showDialog(dq8Var4);
                        break;
                    case 4:
                        dq8 dq8Var5 = new dq8(eVar2, 3, false);
                        dq8Var5.A0();
                        eVar2.showDialog(dq8Var5);
                        break;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 6:
                        dq8 dq8Var6 = new dq8(eVar2, 4, false);
                        dq8Var6.A0();
                        eVar2.showDialog(dq8Var6);
                        break;
                    case 7:
                        dq8 dq8Var7 = new dq8(eVar2, 5, false);
                        dq8Var7.A0();
                        eVar2.showDialog(dq8Var7);
                        break;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        dq8 dq8Var8 = new dq8(eVar2, 9, false);
                        dq8Var8.A0();
                        eVar2.showDialog(dq8Var8);
                        break;
                    case 10:
                        dq8 dq8Var9 = new dq8(eVar2, 6, false);
                        dq8Var9.A0();
                        eVar2.showDialog(dq8Var9);
                        break;
                    case 11:
                        dq8 dq8Var10 = new dq8(eVar2, 7, false);
                        dq8Var10.A0();
                        eVar2.showDialog(dq8Var10);
                        break;
                    case 12:
                        dq8 dq8Var11 = new dq8(eVar2, 10, false);
                        dq8Var11.A0();
                        eVar2.showDialog(dq8Var11);
                        break;
                    case 13:
                        dq8 dq8Var12 = new dq8(eVar2, 12, false);
                        dq8Var12.A0();
                        eVar2.showDialog(dq8Var12);
                        break;
                    case 14:
                        eVar2.presentFragment(new pc6());
                        break;
                    case 15:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.a0(3);
                        break;
                    case 16:
                        eVar2.presentFragment(new us(0));
                        break;
                    case 17:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.b0(3);
                        pc6Var2.a0(1);
                        break;
                    case 18:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.b0(3);
                        pc6Var3.a0(2);
                        break;
                    case 19:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(28700);
                        break;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 21:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        pc6Var5.b0(28700);
                        pc6Var5.a0(16388);
                        break;
                    case 22:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(28700);
                        pc6Var6.a0(8200);
                        break;
                    case 23:
                        pc6 pc6Var7 = new pc6();
                        eVar2.presentFragment(pc6Var7);
                        pc6Var7.b0(28700);
                        pc6Var7.a0(4112);
                        break;
                    case 24:
                        pc6 pc6Var8 = new pc6();
                        eVar2.presentFragment(pc6Var8);
                        pc6Var8.a0(360928);
                        break;
                    case 25:
                        pc6 pc6Var9 = new pc6();
                        eVar2.presentFragment(pc6Var9);
                        pc6Var9.b0(360928);
                        pc6Var9.a0(32);
                        break;
                    case 26:
                        pc6 pc6Var10 = new pc6();
                        eVar2.presentFragment(pc6Var10);
                        pc6Var10.b0(360928);
                        pc6Var10.a0(64);
                        break;
                    case 27:
                        eVar2.presentFragment(new us(1));
                        break;
                    case 28:
                        pc6 pc6Var11 = new pc6();
                        eVar2.presentFragment(pc6Var11);
                        pc6Var11.b0(360928);
                        pc6Var11.a0(128);
                        break;
                    default:
                        pc6 pc6Var12 = new pc6();
                        eVar2.presentFragment(pc6Var12);
                        pc6Var12.b0(360928);
                        pc6Var12.a0(256);
                        break;
                }
            }
        });
        if (mka.o() >= 1) {
            final byte b111 = 29;
            px8Var21 = new px8(es7.w5, qf6.L0(2131748601), null, qf6.L0(2131746782), qf6.L0(2131748599), R.drawable.msg2_battery, new Runnable() { // from class: kx8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b111;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            dq8 dq8Var = new dq8(eVar2, 11, false);
                            dq8Var.A0();
                            eVar2.showDialog(dq8Var);
                            break;
                        case 1:
                            dq8 dq8Var2 = new dq8(eVar2, 1, false);
                            dq8Var2.A0();
                            eVar2.showDialog(dq8Var2);
                            break;
                        case 2:
                            dq8 dq8Var3 = new dq8(eVar2, 2, false);
                            dq8Var3.A0();
                            eVar2.showDialog(dq8Var3);
                            break;
                        case 3:
                            dq8 dq8Var4 = new dq8(eVar2, 8, false);
                            dq8Var4.A0();
                            eVar2.showDialog(dq8Var4);
                            break;
                        case 4:
                            dq8 dq8Var5 = new dq8(eVar2, 3, false);
                            dq8Var5.A0();
                            eVar2.showDialog(dq8Var5);
                            break;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 6:
                            dq8 dq8Var6 = new dq8(eVar2, 4, false);
                            dq8Var6.A0();
                            eVar2.showDialog(dq8Var6);
                            break;
                        case 7:
                            dq8 dq8Var7 = new dq8(eVar2, 5, false);
                            dq8Var7.A0();
                            eVar2.showDialog(dq8Var7);
                            break;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 9:
                            dq8 dq8Var8 = new dq8(eVar2, 9, false);
                            dq8Var8.A0();
                            eVar2.showDialog(dq8Var8);
                            break;
                        case 10:
                            dq8 dq8Var9 = new dq8(eVar2, 6, false);
                            dq8Var9.A0();
                            eVar2.showDialog(dq8Var9);
                            break;
                        case 11:
                            dq8 dq8Var10 = new dq8(eVar2, 7, false);
                            dq8Var10.A0();
                            eVar2.showDialog(dq8Var10);
                            break;
                        case 12:
                            dq8 dq8Var11 = new dq8(eVar2, 10, false);
                            dq8Var11.A0();
                            eVar2.showDialog(dq8Var11);
                            break;
                        case 13:
                            dq8 dq8Var12 = new dq8(eVar2, 12, false);
                            dq8Var12.A0();
                            eVar2.showDialog(dq8Var12);
                            break;
                        case 14:
                            eVar2.presentFragment(new pc6());
                            break;
                        case 15:
                            pc6 pc6Var = new pc6();
                            eVar2.presentFragment(pc6Var);
                            pc6Var.a0(3);
                            break;
                        case 16:
                            eVar2.presentFragment(new us(0));
                            break;
                        case 17:
                            pc6 pc6Var2 = new pc6();
                            eVar2.presentFragment(pc6Var2);
                            pc6Var2.b0(3);
                            pc6Var2.a0(1);
                            break;
                        case 18:
                            pc6 pc6Var3 = new pc6();
                            eVar2.presentFragment(pc6Var3);
                            pc6Var3.b0(3);
                            pc6Var3.a0(2);
                            break;
                        case 19:
                            pc6 pc6Var4 = new pc6();
                            eVar2.presentFragment(pc6Var4);
                            pc6Var4.a0(28700);
                            break;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 21:
                            pc6 pc6Var5 = new pc6();
                            eVar2.presentFragment(pc6Var5);
                            pc6Var5.b0(28700);
                            pc6Var5.a0(16388);
                            break;
                        case 22:
                            pc6 pc6Var6 = new pc6();
                            eVar2.presentFragment(pc6Var6);
                            pc6Var6.b0(28700);
                            pc6Var6.a0(8200);
                            break;
                        case 23:
                            pc6 pc6Var7 = new pc6();
                            eVar2.presentFragment(pc6Var7);
                            pc6Var7.b0(28700);
                            pc6Var7.a0(4112);
                            break;
                        case 24:
                            pc6 pc6Var8 = new pc6();
                            eVar2.presentFragment(pc6Var8);
                            pc6Var8.a0(360928);
                            break;
                        case 25:
                            pc6 pc6Var9 = new pc6();
                            eVar2.presentFragment(pc6Var9);
                            pc6Var9.b0(360928);
                            pc6Var9.a0(32);
                            break;
                        case 26:
                            pc6 pc6Var10 = new pc6();
                            eVar2.presentFragment(pc6Var10);
                            pc6Var10.b0(360928);
                            pc6Var10.a0(64);
                            break;
                        case 27:
                            eVar2.presentFragment(new us(1));
                            break;
                        case 28:
                            pc6 pc6Var11 = new pc6();
                            eVar2.presentFragment(pc6Var11);
                            pc6Var11.b0(360928);
                            pc6Var11.a0(128);
                            break;
                        default:
                            pc6 pc6Var12 = new pc6();
                            eVar2.presentFragment(pc6Var12);
                            pc6Var12.b0(360928);
                            pc6Var12.a0(256);
                            break;
                    }
                }
            });
        } else {
            px8Var21 = null;
        }
        final byte b112 = 0;
        px8 px8Var146 = new px8(912, qf6.L0(2131748595), null, qf6.L0(2131746782), qf6.L0(2131748599), R.drawable.msg2_battery, new Runnable() { // from class: lx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b422 = b112;
                int i = 0;
                e eVar2 = eVar;
                switch (b422) {
                    case 0:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.b0(360928);
                        pc6Var.a0(32768);
                        break;
                    case 1:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.a0(1024);
                        break;
                    case 4:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(2048);
                        break;
                    case 5:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        while (true) {
                            ArrayList arrayList = pc6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((jc6) arrayList.get(i)).f) {
                                pc6Var5.b.j1(new eh(pc6Var5, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        break;
                    case 11:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131743877, null));
                        break;
                    case 12:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131746497, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 18:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(3);
                        pc6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new u8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
                        break;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                }
            }
        });
        final byte b113 = 1;
        px8 px8Var147 = new px8(913, qf6.L0(2131748600), qf6.L0(2131746782), R.drawable.msg2_battery, new Runnable() { // from class: lx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b422 = b113;
                int i = 0;
                e eVar2 = eVar;
                switch (b422) {
                    case 0:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.b0(360928);
                        pc6Var.a0(32768);
                        break;
                    case 1:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.a0(1024);
                        break;
                    case 4:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(2048);
                        break;
                    case 5:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        while (true) {
                            ArrayList arrayList = pc6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((jc6) arrayList.get(i)).f) {
                                pc6Var5.b.j1(new eh(pc6Var5, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        break;
                    case 11:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131743877, null));
                        break;
                    case 12:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131746497, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 18:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(3);
                        pc6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new u8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
                        break;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                }
            }
        });
        px8Var147.h = "tg://settings/power-saving/call-animations";
        final byte b114 = 3;
        px8 px8Var148 = new px8(es7.q3, qf6.L0(2131748603), qf6.L0(2131746782), R.drawable.msg2_battery, new Runnable() { // from class: lx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b422 = b114;
                int i = 0;
                e eVar2 = eVar;
                switch (b422) {
                    case 0:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.b0(360928);
                        pc6Var.a0(32768);
                        break;
                    case 1:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.a0(1024);
                        break;
                    case 4:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(2048);
                        break;
                    case 5:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        while (true) {
                            ArrayList arrayList = pc6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((jc6) arrayList.get(i)).f) {
                                pc6Var5.b.j1(new eh(pc6Var5, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        break;
                    case 11:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131743877, null));
                        break;
                    case 12:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131746497, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 18:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(3);
                        pc6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new u8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
                        break;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                }
            }
        });
        px8Var148.h = "tg://settings/power-saving/videos";
        final byte b115 = 4;
        px8 px8Var149 = new px8(es7.p3, qf6.L0(2131748606), qf6.L0(2131746782), R.drawable.msg2_battery, new Runnable() { // from class: lx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b422 = b115;
                int i = 0;
                e eVar2 = eVar;
                switch (b422) {
                    case 0:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.b0(360928);
                        pc6Var.a0(32768);
                        break;
                    case 1:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.a0(1024);
                        break;
                    case 4:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(2048);
                        break;
                    case 5:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        while (true) {
                            ArrayList arrayList = pc6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((jc6) arrayList.get(i)).f) {
                                pc6Var5.b.j1(new eh(pc6Var5, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        break;
                    case 11:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131743877, null));
                        break;
                    case 12:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131746497, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 18:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(3);
                        pc6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new u8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
                        break;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                }
            }
        });
        px8Var149.h = "tg://settings/power-saving/gifs";
        final byte b116 = 5;
        px8 px8Var150 = new px8(914, qf6.L0(2131748589), qf6.L0(2131746782), R.drawable.msg2_battery, new Runnable() { // from class: lx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b422 = b116;
                int i = 0;
                e eVar2 = eVar;
                switch (b422) {
                    case 0:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.b0(360928);
                        pc6Var.a0(32768);
                        break;
                    case 1:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.a0(1024);
                        break;
                    case 4:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(2048);
                        break;
                    case 5:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        while (true) {
                            ArrayList arrayList = pc6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((jc6) arrayList.get(i)).f) {
                                pc6Var5.b.j1(new eh(pc6Var5, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        break;
                    case 11:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131743877, null));
                        break;
                    case 12:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131746497, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 18:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(3);
                        pc6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new u8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
                        break;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                }
            }
        });
        px8Var150.h = "tg://settings/power-saving/transitions";
        final byte b117 = 6;
        px8 px8Var151 = new px8(400, qf6.L0(2131748800), R.drawable.msg2_language, new Runnable() { // from class: lx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b422 = b117;
                int i = 0;
                e eVar2 = eVar;
                switch (b422) {
                    case 0:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.b0(360928);
                        pc6Var.a0(32768);
                        break;
                    case 1:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.a0(1024);
                        break;
                    case 4:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(2048);
                        break;
                    case 5:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        while (true) {
                            ArrayList arrayList = pc6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((jc6) arrayList.get(i)).f) {
                                pc6Var5.b.j1(new eh(pc6Var5, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        break;
                    case 11:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131743877, null));
                        break;
                    case 12:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131746497, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 18:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(3);
                        pc6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new u8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
                        break;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                }
            }
        });
        px8Var151.h = "tg://settings/language";
        final byte b118 = 7;
        px8 px8Var152 = new px8(405, qf6.L0(2131745040), qf6.L0(2131748800), R.drawable.msg2_language, new Runnable() { // from class: lx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b422 = b118;
                int i = 0;
                e eVar2 = eVar;
                switch (b422) {
                    case 0:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.b0(360928);
                        pc6Var.a0(32768);
                        break;
                    case 1:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.a0(1024);
                        break;
                    case 4:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(2048);
                        break;
                    case 5:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        while (true) {
                            ArrayList arrayList = pc6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((jc6) arrayList.get(i)).f) {
                                pc6Var5.b.j1(new eh(pc6Var5, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        break;
                    case 11:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131743877, null));
                        break;
                    case 12:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131746497, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 18:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(3);
                        pc6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new u8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
                        break;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                }
            }
        });
        px8Var152.h = "tg://settings/language/show-button";
        if (ah7.s1(currentAccount).l4.r()) {
            final byte b119 = 9;
            px8 px8Var153 = new px8(406, qf6.L0(2131751315), qf6.L0(2131748800), R.drawable.msg2_language, new Runnable() { // from class: lx8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b422 = b119;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b422) {
                        case 0:
                            pc6 pc6Var = new pc6();
                            eVar2.presentFragment(pc6Var);
                            pc6Var.b0(360928);
                            pc6Var.a0(32768);
                            break;
                        case 1:
                            pc6 pc6Var2 = new pc6();
                            eVar2.presentFragment(pc6Var2);
                            pc6Var2.a0(512);
                            break;
                        case 2:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 3:
                            pc6 pc6Var3 = new pc6();
                            eVar2.presentFragment(pc6Var3);
                            pc6Var3.a0(1024);
                            break;
                        case 4:
                            pc6 pc6Var4 = new pc6();
                            eVar2.presentFragment(pc6Var4);
                            pc6Var4.a0(2048);
                            break;
                        case 5:
                            pc6 pc6Var5 = new pc6();
                            eVar2.presentFragment(pc6Var5);
                            while (true) {
                                ArrayList arrayList = pc6Var5.s;
                                if (i >= arrayList.size()) {
                                    break;
                                } else if (((jc6) arrayList.get(i)).f) {
                                    pc6Var5.b.j1(new eh(pc6Var5, i, (byte) 11));
                                    break;
                                } else {
                                    i++;
                                }
                            }
                        case 6:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            break;
                        case 7:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            break;
                        case 8:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 9:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            break;
                        case 10:
                            eVar2.showDialog(rj.R(eVar2, null));
                            break;
                        case 11:
                            l11.u(eVar2.getParentActivity(), qf6.M0(2131743877, null));
                            break;
                        case 12:
                            l11.u(eVar2.getParentActivity(), qf6.M0(2131746497, null));
                            break;
                        case 13:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 14:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 15:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            break;
                        case 16:
                            eVar2.presentFragment(new TwoStepVerificationActivity());
                            break;
                        case 17:
                            eVar2.presentFragment(PasscodeActivity.n0());
                            break;
                        case 18:
                            pc6 pc6Var6 = new pc6();
                            eVar2.presentFragment(pc6Var6);
                            pc6Var6.b0(3);
                            pc6Var6.a0(2);
                            break;
                        case 19:
                            eVar2.presentFragment(new u8(3));
                            break;
                        case 20:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            break;
                        case 21:
                            dt8 dt8Var = new dt8();
                            dt8Var.getMessagesController().F0(true);
                            eVar2.presentFragment(dt8Var);
                            break;
                        case 22:
                            eVar2.presentFragment(new SessionsActivity(0));
                            break;
                        case 23:
                            eVar2.presentFragment(new PrivacyControlActivity(6, true));
                            break;
                        case 24:
                            eVar2.presentFragment(new PrivacyControlActivity(0, true));
                            break;
                        case 25:
                            eVar2.presentFragment(new PrivacyControlActivity(4, true));
                            break;
                        case 26:
                            eVar2.presentFragment(new PrivacyControlActivity(5, true));
                            break;
                        case 27:
                            eVar2.presentFragment(new PrivacyControlActivity(3, true));
                            break;
                        case 28:
                            eVar2.presentFragment(new PrivacyControlActivity(2, true));
                            break;
                        default:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            break;
                    }
                }
            });
            px8Var153.h = "tg://settings/language/do-not-translate";
            px8Var42 = px8Var153;
        }
        final byte b120 = 10;
        px8 px8Var154 = new px8(402, qf6.L0(2131753971), qf6.L0(2131745192), R.drawable.msg2_help, new Runnable() { // from class: lx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b422 = b120;
                int i = 0;
                e eVar2 = eVar;
                switch (b422) {
                    case 0:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.b0(360928);
                        pc6Var.a0(32768);
                        break;
                    case 1:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.a0(1024);
                        break;
                    case 4:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(2048);
                        break;
                    case 5:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        while (true) {
                            ArrayList arrayList = pc6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((jc6) arrayList.get(i)).f) {
                                pc6Var5.b.j1(new eh(pc6Var5, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        break;
                    case 11:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131743877, null));
                        break;
                    case 12:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131746497, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 18:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(3);
                        pc6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new u8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
                        break;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                }
            }
        });
        px8Var154.h = "tg://settings/ask-question";
        final byte b121 = 11;
        px8 px8Var155 = new px8(403, qf6.L0(2131743879), qf6.L0(2131745192), R.drawable.msg2_help, new Runnable() { // from class: lx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b422 = b121;
                int i = 0;
                e eVar2 = eVar;
                switch (b422) {
                    case 0:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.b0(360928);
                        pc6Var.a0(32768);
                        break;
                    case 1:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.a0(1024);
                        break;
                    case 4:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(2048);
                        break;
                    case 5:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        while (true) {
                            ArrayList arrayList = pc6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((jc6) arrayList.get(i)).f) {
                                pc6Var5.b.j1(new eh(pc6Var5, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        break;
                    case 11:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131743877, null));
                        break;
                    case 12:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131746497, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 18:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(3);
                        pc6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new u8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
                        break;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                }
            }
        });
        px8Var155.h = "tg://settings/faq";
        final byte b122 = 12;
        px8 px8Var156 = new px8(404, qf6.L0(2131746499), qf6.L0(2131745192), R.drawable.msg2_help, new Runnable() { // from class: lx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b422 = b122;
                int i = 0;
                e eVar2 = eVar;
                switch (b422) {
                    case 0:
                        pc6 pc6Var = new pc6();
                        eVar2.presentFragment(pc6Var);
                        pc6Var.b0(360928);
                        pc6Var.a0(32768);
                        break;
                    case 1:
                        pc6 pc6Var2 = new pc6();
                        eVar2.presentFragment(pc6Var2);
                        pc6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        pc6 pc6Var3 = new pc6();
                        eVar2.presentFragment(pc6Var3);
                        pc6Var3.a0(1024);
                        break;
                    case 4:
                        pc6 pc6Var4 = new pc6();
                        eVar2.presentFragment(pc6Var4);
                        pc6Var4.a0(2048);
                        break;
                    case 5:
                        pc6 pc6Var5 = new pc6();
                        eVar2.presentFragment(pc6Var5);
                        while (true) {
                            ArrayList arrayList = pc6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((jc6) arrayList.get(i)).f) {
                                pc6Var5.b.j1(new eh(pc6Var5, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        break;
                    case 11:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131743877, null));
                        break;
                    case 12:
                        l11.u(eVar2.getParentActivity(), qf6.M0(2131746497, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 18:
                        pc6 pc6Var6 = new pc6();
                        eVar2.presentFragment(pc6Var6);
                        pc6Var6.b0(3);
                        pc6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new u8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        dt8 dt8Var = new dt8();
                        dt8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(dt8Var);
                        break;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                }
            }
        });
        px8Var156.h = "tg://settings/privacy-policy";
        return new px8[]{px8Var22, px8Var23, px8Var24, px8Var25, px8Var26, px8Var27, px8Var28, px8Var29, px8Var30, px8Var31, px8Var32, px8Var33, px8Var34, px8Var35, px8Var36, px8Var37, px8Var38, px8Var, px8Var40, px8Var41, px8Var2, px8Var43, px8Var44, px8Var45, px8Var46, px8Var47, px8Var48, px8Var49, px8Var50, px8Var51, px8Var3, px8Var4, px8Var53, px8Var54, px8Var55, px8Var56, px8Var57, px8Var58, px8Var59, px8Var60, px8Var61, px8Var62, px8Var63, px8Var64, px8Var65, px8Var66, px8Var67, px8Var68, px8Var69, px8Var70, px8Var71, px8Var72, px8Var73, px8Var74, px8Var75, px8Var76, px8Var77, px8Var78, px8Var79, px8Var80, px8Var81, px8Var82, px8Var83, px8Var84, px8Var85, px8Var86, px8Var87, px8Var88, px8Var89, px8Var90, px8Var91, px8Var92, px8Var93, px8Var94, px8Var95, px8Var96, px8Var97, px8Var98, px8Var99, px8Var100, px8Var101, px8Var102, px8Var103, px8Var104, px8Var105, px8Var106, px8Var107, px8Var108, px8Var109, px8Var110, px8Var111, px8Var112, px8Var113, px8Var114, px8Var115, px8Var116, px8Var117, px8Var118, px8Var119, px8Var120, px8Var121, px8Var6, px8Var123, px8Var7, px8Var125, px8Var8, px8Var127, px8Var128, px8Var129, px8Var130, px8Var5, px8Var9, px8Var10, px8Var11, px8Var132, px8Var133, px8Var12, px8Var13, px8Var14, px8Var15, px8Var16, px8Var17, px8Var18, px8Var19, px8Var20, px8Var134, px8Var135, px8Var136, px8Var137, px8Var138, px8Var139, px8Var140, px8Var141, px8Var142, px8Var143, px8Var144, px8Var145, px8Var21, px8Var146, px8Var147, px8Var148, px8Var149, px8Var150, px8Var151, px8Var152, px8Var42, px8Var154, px8Var155, px8Var156};
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        return pd9Var.f == 0;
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
            en4.v(1, arrayList);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Object obj2 = arrayList.get(i);
            if (obj2 instanceof px8) {
                ((px8) obj2).g = i;
            } else if (obj2 instanceof ng7) {
                ((ng7) obj2).d = i;
            }
            linkedHashSet.add(obj2.toString());
        }
        ah7.e1().edit().putStringSet("settingsSearchRecent2", linkedHashSet).commit();
    }

    public final void H() {
        int i = this.f;
        TLRPC.WebPage webPage = ah7.s1(i).l2;
        this.F = webPage;
        if (webPage != null) {
            this.d.addAll(ah7.s1(i).k2);
        }
        if (this.F != null || this.G) {
            return;
        }
        this.G = true;
        TLRPC.TL_messages_getWebPage tL_messages_getWebPage = new TLRPC.TL_messages_getWebPage();
        tL_messages_getWebPage.url = qf6.M0(2131743877, null);
        tL_messages_getWebPage.hash = 0;
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_getWebPage, new h55(this, (byte) 22));
    }

    public final void J(String str) {
        this.E = str;
        if (this.y != null) {
            Utilities.g.a(this.y);
            this.y = null;
        }
        if (!TextUtils.isEmpty(str)) {
            vq3 vq3Var = Utilities.g;
            ns8 ns8Var = new ns8(this, str, (byte) 20);
            this.y = ns8Var;
            vq3Var.c(ns8Var, 300L);
            return;
        }
        this.x = false;
        this.r.clear();
        this.s.clear();
        this.n.clear();
        e eVar = this.e;
        if (eVar instanceof ProfileActivity) {
            try {
                ((ProfileActivity) eVar).P.b.getImageReceiver().w0(false);
                ((ProfileActivity) this.e).P.d.setText(qf6.M0(2131745190, null));
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
        f();
    }

    public final void K() {
        String[] strArr;
        px8 px8Var;
        HashMap hashMap = new HashMap();
        int i = 0;
        while (true) {
            px8[] px8VarArr = this.c;
            if (i >= px8VarArr.length) {
                break;
            }
            px8 px8Var2 = px8VarArr[i];
            if (px8Var2 != null) {
                hashMap.put(Integer.valueOf(px8Var2.f), this.c[i]);
            }
            i++;
        }
        Set<String> stringSet = ah7.e1().getStringSet("settingsSearchRecent2", null);
        ArrayList arrayList = this.w;
        if (stringSet != null) {
            Iterator<String> it = stringSet.iterator();
            while (it.hasNext()) {
                try {
                    SerializedData serializedData = new SerializedData(Utilities.v(it.next()));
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
                        ng7 ng7Var = new ng7(readString, strArr, serializedData.readString(false));
                        ng7Var.d = readInt32;
                        arrayList.add(ng7Var);
                    } else if (readInt322 == 1 && (px8Var = (px8) hashMap.get(Integer.valueOf(serializedData.readInt32(false)))) != null && G(this.f, px8Var.f)) {
                        px8Var.g = readInt32;
                        arrayList.add(px8Var);
                    }
                } catch (Exception unused) {
                }
            }
        }
        Collections.sort(arrayList, new pq7(this, (byte) 10));
    }

    @Override // sc9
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

    @Override // sc9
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

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        int i2 = pd9Var.f;
        View view = pd9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                ((i95) view).setText(qf6.M0(2131745195, null));
                return;
            } else {
                if (i2 == 2) {
                    ((hj5) view).setText(qf6.M0(2131745182, null));
                    return;
                }
                return;
            }
        }
        rha rhaVar = (rha) view;
        if (this.x) {
            int size = this.r.size();
            ArrayList arrayList = this.r;
            if (i >= size) {
                int j = zt2.j(1, i, arrayList);
                rhaVar.a((CharSequence) this.n.get(this.r.size() + j), ((ng7) this.s.get(j)).b, true, j < this.r.size() - 1);
                return;
            } else {
                px8 px8Var = (px8) arrayList.get(i);
                px8 px8Var2 = i > 0 ? (px8) this.r.get(i - 1) : null;
                rhaVar.b((CharSequence) this.n.get(i), px8Var.d, (px8Var2 == null || px8Var2.e != px8Var.e) ? px8Var.e : 0, i < this.r.size() - 1);
                return;
            }
        }
        ArrayList arrayList2 = this.w;
        if (!arrayList2.isEmpty()) {
            i--;
        }
        if (i >= arrayList2.size()) {
            int j2 = zt2.j(1, i, arrayList2);
            ng7 ng7Var = (ng7) this.d.get(j2);
            rhaVar.a(ng7Var.a, ng7Var.b, true, j2 < arrayList2.size() - 1);
            return;
        }
        Object obj = arrayList2.get(i);
        if (obj instanceof px8) {
            px8 px8Var3 = (px8) obj;
            rhaVar.a(px8Var3.a, px8Var3.d, false, i < arrayList2.size() - 1);
        } else if (obj instanceof ng7) {
            ng7 ng7Var2 = (ng7) obj;
            rhaVar.a(ng7Var2.a, ng7Var2.b, true, i < arrayList2.size() - 1);
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        Context context = this.h;
        View hj5Var = i != 0 ? i != 1 ? new hj5(context, 16) : new i95(context, null) : new rha(context);
        hj5Var.setLayoutParams(new bd9(-1, -2));
        return new wb9(hj5Var);
    }
}
