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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public class j19 extends cg9 {
    public String E;
    public TLRPC.WebPage F;
    public boolean G;
    public i19[] c;
    public final e e;
    public final int f;
    public final Context h;
    public boolean x;
    public wz8 y;
    public final ArrayList d = new ArrayList();
    public ArrayList n = new ArrayList();
    public ArrayList r = new ArrayList();
    public ArrayList s = new ArrayList();
    public final ArrayList w = new ArrayList();

    public j19(e eVar, Context context) {
        this.e = eVar;
        this.f = eVar.getCurrentAccount();
        this.h = context;
        this.c = I(eVar);
        K();
    }

    public static boolean F(int i, int i2) {
        if (!lj7.s1(i).N3() || dlc.h(i).p()) {
            return i2 == -1 || lj7.s1(i).G0.get(i2, -1) != -1;
        }
        return false;
    }

    public static boolean G(int i, int i2) {
        if (i2 < 1000 || i2 > 1009) {
            return true;
        }
        if (DictationAsr.J(i)) {
            return i2 != 1006 || DictationAsr.m();
        }
        return false;
    }

    public static i19[] I(final e eVar) {
        i19 i19Var;
        i19 i19Var2;
        i19 i19Var3;
        i19 i19Var4;
        i19 i19Var5;
        i19 i19Var6;
        i19 i19Var7;
        i19 i19Var8;
        i19 i19Var9;
        final byte b;
        i19 i19Var10;
        final byte b2;
        i19 i19Var11;
        i19 i19Var12;
        i19 i19Var13;
        i19 i19Var14;
        i19 i19Var15;
        i19 i19Var16;
        i19 i19Var17;
        i19 i19Var18;
        i19 i19Var19;
        i19 i19Var20;
        i19 i19Var21;
        i19 i19Var22;
        final int currentAccount = eVar.getCurrentAccount();
        final byte b3 = 2;
        i19 i19Var23 = new i19(500, hi6.L0(2131751223), 0, new wz8(eVar, eVar.getResourceProvider(), b3));
        final byte b4 = 20;
        i19 i19Var24 = new i19(501, hi6.L0(2131752512), 0, new Runnable() { // from class: e19
            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b4;
                int i = 0;
                e eVar2 = eVar;
                switch (b5) {
                    case 0:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.c0(360928);
                        gf6Var.b0(256);
                        break;
                    case 1:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(360928);
                        gf6Var2.b0(32768);
                        break;
                    case 2:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.b0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(1024);
                        break;
                    case 5:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.b0(2048);
                        break;
                    case 6:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        while (true) {
                            ArrayList arrayList = gf6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((af6) arrayList.get(i)).f) {
                                gf6Var6.b.j1(new qh(gf6Var6, i, (byte) 10));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        break;
                    case 12:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131743796, null));
                        break;
                    case 13:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131746425, null));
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
                        eVar2.presentFragment(PasscodeActivity.o0());
                        break;
                    case 19:
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(3);
                        gf6Var7.b0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        qw8 qw8Var = new qw8();
                        qw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(qw8Var);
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
        i19Var24.h = "tg://settings/edit/change-number";
        i19 i19Var25 = new i19(502, hi6.L0(2131754461), 0, new Runnable() { // from class: g19
            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b3;
                int i = 0;
                e eVar2 = eVar;
                switch (b5) {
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
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new l81());
                        return;
                    case 20:
                        eVar2.presentFragment(new l81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new l81());
                        return;
                    case 23:
                        eVar2.presentFragment(new l81());
                        return;
                    case 24:
                        eVar2.presentFragment(new vb3());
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
                    } else if (dlc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ko6(i));
                }
            }
        });
        i19Var25.h = "tg://settings/edit/add-account";
        final byte b5 = 13;
        i19 i19Var26 = new i19(1, hi6.L0(2131747564), R.drawable.msg_notifications, new Runnable() { // from class: g19
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b5;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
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
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new l81());
                        return;
                    case 20:
                        eVar2.presentFragment(new l81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new l81());
                        return;
                    case 23:
                        eVar2.presentFragment(new l81());
                        return;
                    case 24:
                        eVar2.presentFragment(new vb3());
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
                    } else if (dlc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ko6(i));
                }
            }
        });
        i19Var26.h = "tg://settings/notifications";
        final byte b6 = 25;
        i19 i19Var27 = new i19(2, hi6.L0(2131747520), hi6.L0(2131747564), R.drawable.msg_notifications, new Runnable() { // from class: g19
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b6;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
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
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new l81());
                        return;
                    case 20:
                        eVar2.presentFragment(new l81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new l81());
                        return;
                    case 23:
                        eVar2.presentFragment(new l81());
                        return;
                    case 24:
                        eVar2.presentFragment(new vb3());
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
                    } else if (dlc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ko6(i));
                }
            }
        });
        i19Var27.h = "tg://settings/notifications/private-chats";
        i19 i19Var28 = new i19(3, hi6.L0(2131747549), hi6.L0(2131747564), R.drawable.msg_notifications, new hh0(eVar, (byte) 11));
        i19Var28.h = "tg://settings/notifications/groups";
        i19 i19Var29 = new i19(4, hi6.L0(2131747563), hi6.L0(2131747564), R.drawable.msg_notifications, new hh0(eVar, (byte) 23));
        i19Var29.h = "tg://settings/notifications/channels";
        final byte b7 = 5;
        i19 i19Var30 = new i19(5, hi6.L0(2131742833), "callsSectionRow", hi6.L0(2131747564), R.drawable.msg_notifications, new Runnable() { // from class: c19
            @Override // java.lang.Runnable
            public final void run() {
                byte b8 = b7;
                e eVar2 = eVar;
                switch (b8) {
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
                        ps9.n(0, eVar2);
                        break;
                    case 3:
                        ps9.n(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new lya());
                        break;
                    case 15:
                        eVar2.presentFragment(new lya());
                        break;
                    case 16:
                        eVar2.presentFragment(new lya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        lya lyaVar = new lya();
                        lyaVar.w = (byte) 6;
                        lyaVar.i0();
                        eVar2.presentFragment(lyaVar);
                        break;
                    case 19:
                        lya lyaVar2 = new lya();
                        lyaVar2.w = (byte) 2;
                        lyaVar2.i0();
                        eVar2.presentFragment(lyaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        lya lyaVar3 = new lya();
                        lyaVar3.w = (byte) 1;
                        lyaVar3.i0();
                        eVar2.presentFragment(lyaVar3);
                        break;
                    case 22:
                        lya lyaVar4 = new lya();
                        lyaVar4.w = (byte) 4;
                        lyaVar4.i0();
                        eVar2.presentFragment(lyaVar4);
                        break;
                    case 23:
                        lya lyaVar5 = new lya();
                        lyaVar5.w = (byte) 3;
                        lyaVar5.i0();
                        eVar2.presentFragment(lyaVar5);
                        break;
                    case 24:
                        lya lyaVar6 = new lya();
                        lyaVar6.w = (byte) 10;
                        lyaVar6.i0();
                        eVar2.presentFragment(lyaVar6);
                        break;
                    case 25:
                        lya lyaVar7 = new lya();
                        lyaVar7.w = (byte) 11;
                        lyaVar7.i0();
                        eVar2.presentFragment(lyaVar7);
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
        final byte b8 = 17;
        i19 i19Var31 = new i19(6, hi6.L0(2131753719), "badgeNumberSection", hi6.L0(2131747564), R.drawable.msg_notifications, new Runnable() { // from class: c19
            @Override // java.lang.Runnable
            public final void run() {
                byte b82 = b8;
                e eVar2 = eVar;
                switch (b82) {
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
                        ps9.n(0, eVar2);
                        break;
                    case 3:
                        ps9.n(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new lya());
                        break;
                    case 15:
                        eVar2.presentFragment(new lya());
                        break;
                    case 16:
                        eVar2.presentFragment(new lya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        lya lyaVar = new lya();
                        lyaVar.w = (byte) 6;
                        lyaVar.i0();
                        eVar2.presentFragment(lyaVar);
                        break;
                    case 19:
                        lya lyaVar2 = new lya();
                        lyaVar2.w = (byte) 2;
                        lyaVar2.i0();
                        eVar2.presentFragment(lyaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        lya lyaVar3 = new lya();
                        lyaVar3.w = (byte) 1;
                        lyaVar3.i0();
                        eVar2.presentFragment(lyaVar3);
                        break;
                    case 22:
                        lya lyaVar4 = new lya();
                        lyaVar4.w = (byte) 4;
                        lyaVar4.i0();
                        eVar2.presentFragment(lyaVar4);
                        break;
                    case 23:
                        lya lyaVar5 = new lya();
                        lyaVar5.w = (byte) 3;
                        lyaVar5.i0();
                        eVar2.presentFragment(lyaVar5);
                        break;
                    case 24:
                        lya lyaVar6 = new lya();
                        lyaVar6.w = (byte) 10;
                        lyaVar6.i0();
                        eVar2.presentFragment(lyaVar6);
                        break;
                    case 25:
                        lya lyaVar7 = new lya();
                        lyaVar7.w = (byte) 11;
                        lyaVar7.i0();
                        eVar2.presentFragment(lyaVar7);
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
        final byte b9 = 29;
        i19 i19Var32 = new i19(7, hi6.L0(2131748940), "inappSectionRow", hi6.L0(2131747564), R.drawable.msg_notifications, new Runnable() { // from class: c19
            @Override // java.lang.Runnable
            public final void run() {
                byte b82 = b9;
                e eVar2 = eVar;
                switch (b82) {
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
                        ps9.n(0, eVar2);
                        break;
                    case 3:
                        ps9.n(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new lya());
                        break;
                    case 15:
                        eVar2.presentFragment(new lya());
                        break;
                    case 16:
                        eVar2.presentFragment(new lya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        lya lyaVar = new lya();
                        lyaVar.w = (byte) 6;
                        lyaVar.i0();
                        eVar2.presentFragment(lyaVar);
                        break;
                    case 19:
                        lya lyaVar2 = new lya();
                        lyaVar2.w = (byte) 2;
                        lyaVar2.i0();
                        eVar2.presentFragment(lyaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        lya lyaVar3 = new lya();
                        lyaVar3.w = (byte) 1;
                        lyaVar3.i0();
                        eVar2.presentFragment(lyaVar3);
                        break;
                    case 22:
                        lya lyaVar4 = new lya();
                        lyaVar4.w = (byte) 4;
                        lyaVar4.i0();
                        eVar2.presentFragment(lyaVar4);
                        break;
                    case 23:
                        lya lyaVar5 = new lya();
                        lyaVar5.w = (byte) 3;
                        lyaVar5.i0();
                        eVar2.presentFragment(lyaVar5);
                        break;
                    case 24:
                        lya lyaVar6 = new lya();
                        lyaVar6.w = (byte) 10;
                        lyaVar6.i0();
                        eVar2.presentFragment(lyaVar6);
                        break;
                    case 25:
                        lya lyaVar7 = new lya();
                        lyaVar7.w = (byte) 11;
                        lyaVar7.i0();
                        eVar2.presentFragment(lyaVar7);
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
        i19 i19Var33 = new i19(8, hi6.L0(2131751749), "contactJoinedRow", hi6.L0(2131747564), R.drawable.msg_notifications, new hh0(eVar, (byte) 28));
        i19Var33.h = "tg://settings/notifications/new-contacts";
        final byte b10 = 9;
        i19 i19Var34 = new i19(9, hi6.L0(2131746870), "pinnedMessageRow", hi6.L0(2131747564), R.drawable.msg_notifications, new Runnable() { // from class: d19
            @Override // java.lang.Runnable
            public final void run() {
                byte b11 = b10;
                e eVar2 = eVar;
                switch (b11) {
                    case 0:
                        rt8 rt8Var = new rt8(eVar2, 0, false);
                        rt8Var.A0();
                        eVar2.showDialog(rt8Var);
                        break;
                    case 1:
                        rt8 rt8Var2 = new rt8(eVar2, 11, false);
                        rt8Var2.A0();
                        eVar2.showDialog(rt8Var2);
                        break;
                    case 2:
                        rt8 rt8Var3 = new rt8(eVar2, 1, false);
                        rt8Var3.A0();
                        eVar2.showDialog(rt8Var3);
                        break;
                    case 3:
                        rt8 rt8Var4 = new rt8(eVar2, 2, false);
                        rt8Var4.A0();
                        eVar2.showDialog(rt8Var4);
                        break;
                    case 4:
                        rt8 rt8Var5 = new rt8(eVar2, 8, false);
                        rt8Var5.A0();
                        eVar2.showDialog(rt8Var5);
                        break;
                    case 5:
                        rt8 rt8Var6 = new rt8(eVar2, 3, false);
                        rt8Var6.A0();
                        eVar2.showDialog(rt8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        rt8 rt8Var7 = new rt8(eVar2, 4, false);
                        rt8Var7.A0();
                        eVar2.showDialog(rt8Var7);
                        break;
                    case 8:
                        rt8 rt8Var8 = new rt8(eVar2, 5, false);
                        rt8Var8.A0();
                        eVar2.showDialog(rt8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        rt8 rt8Var9 = new rt8(eVar2, 9, false);
                        rt8Var9.A0();
                        eVar2.showDialog(rt8Var9);
                        break;
                    case 11:
                        rt8 rt8Var10 = new rt8(eVar2, 6, false);
                        rt8Var10.A0();
                        eVar2.showDialog(rt8Var10);
                        break;
                    case 12:
                        rt8 rt8Var11 = new rt8(eVar2, 7, false);
                        rt8Var11.A0();
                        eVar2.showDialog(rt8Var11);
                        break;
                    case 13:
                        rt8 rt8Var12 = new rt8(eVar2, 10, false);
                        rt8Var12.A0();
                        eVar2.showDialog(rt8Var12);
                        break;
                    case 14:
                        rt8 rt8Var13 = new rt8(eVar2, 12, false);
                        rt8Var13.A0();
                        eVar2.showDialog(rt8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new gf6());
                        break;
                    case 16:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.b0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        break;
                    case 18:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(3);
                        gf6Var2.b0(1);
                        break;
                    case 19:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.c0(3);
                        gf6Var3.b0(2);
                        break;
                    case 20:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.c0(28700);
                        gf6Var5.b0(16388);
                        break;
                    case 23:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        gf6Var6.c0(28700);
                        gf6Var6.b0(8200);
                        break;
                    case 24:
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(28700);
                        gf6Var7.b0(4112);
                        break;
                    case 25:
                        gf6 gf6Var8 = new gf6();
                        eVar2.presentFragment(gf6Var8);
                        gf6Var8.b0(360928);
                        break;
                    case 26:
                        gf6 gf6Var9 = new gf6();
                        eVar2.presentFragment(gf6Var9);
                        gf6Var9.c0(360928);
                        gf6Var9.b0(32);
                        break;
                    case 27:
                        gf6 gf6Var10 = new gf6();
                        eVar2.presentFragment(gf6Var10);
                        gf6Var10.c0(360928);
                        gf6Var10.b0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        break;
                    default:
                        gf6 gf6Var11 = new gf6();
                        eVar2.presentFragment(gf6Var11);
                        gf6Var11.c0(360928);
                        gf6Var11.b0(128);
                        break;
                }
            }
        });
        i19Var34.h = "tg://settings/notifications/pinned-messages";
        final byte b11 = 21;
        i19 i19Var35 = new i19(10, hi6.L0(2131745751), "resetNotificationsRow", hi6.L0(2131747564), R.drawable.msg_notifications, new Runnable() { // from class: d19
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b11;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        rt8 rt8Var = new rt8(eVar2, 0, false);
                        rt8Var.A0();
                        eVar2.showDialog(rt8Var);
                        break;
                    case 1:
                        rt8 rt8Var2 = new rt8(eVar2, 11, false);
                        rt8Var2.A0();
                        eVar2.showDialog(rt8Var2);
                        break;
                    case 2:
                        rt8 rt8Var3 = new rt8(eVar2, 1, false);
                        rt8Var3.A0();
                        eVar2.showDialog(rt8Var3);
                        break;
                    case 3:
                        rt8 rt8Var4 = new rt8(eVar2, 2, false);
                        rt8Var4.A0();
                        eVar2.showDialog(rt8Var4);
                        break;
                    case 4:
                        rt8 rt8Var5 = new rt8(eVar2, 8, false);
                        rt8Var5.A0();
                        eVar2.showDialog(rt8Var5);
                        break;
                    case 5:
                        rt8 rt8Var6 = new rt8(eVar2, 3, false);
                        rt8Var6.A0();
                        eVar2.showDialog(rt8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        rt8 rt8Var7 = new rt8(eVar2, 4, false);
                        rt8Var7.A0();
                        eVar2.showDialog(rt8Var7);
                        break;
                    case 8:
                        rt8 rt8Var8 = new rt8(eVar2, 5, false);
                        rt8Var8.A0();
                        eVar2.showDialog(rt8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        rt8 rt8Var9 = new rt8(eVar2, 9, false);
                        rt8Var9.A0();
                        eVar2.showDialog(rt8Var9);
                        break;
                    case 11:
                        rt8 rt8Var10 = new rt8(eVar2, 6, false);
                        rt8Var10.A0();
                        eVar2.showDialog(rt8Var10);
                        break;
                    case 12:
                        rt8 rt8Var11 = new rt8(eVar2, 7, false);
                        rt8Var11.A0();
                        eVar2.showDialog(rt8Var11);
                        break;
                    case 13:
                        rt8 rt8Var12 = new rt8(eVar2, 10, false);
                        rt8Var12.A0();
                        eVar2.showDialog(rt8Var12);
                        break;
                    case 14:
                        rt8 rt8Var13 = new rt8(eVar2, 12, false);
                        rt8Var13.A0();
                        eVar2.showDialog(rt8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new gf6());
                        break;
                    case 16:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.b0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        break;
                    case 18:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(3);
                        gf6Var2.b0(1);
                        break;
                    case 19:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.c0(3);
                        gf6Var3.b0(2);
                        break;
                    case 20:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.c0(28700);
                        gf6Var5.b0(16388);
                        break;
                    case 23:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        gf6Var6.c0(28700);
                        gf6Var6.b0(8200);
                        break;
                    case 24:
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(28700);
                        gf6Var7.b0(4112);
                        break;
                    case 25:
                        gf6 gf6Var8 = new gf6();
                        eVar2.presentFragment(gf6Var8);
                        gf6Var8.b0(360928);
                        break;
                    case 26:
                        gf6 gf6Var9 = new gf6();
                        eVar2.presentFragment(gf6Var9);
                        gf6Var9.c0(360928);
                        gf6Var9.b0(32);
                        break;
                    case 27:
                        gf6 gf6Var10 = new gf6();
                        eVar2.presentFragment(gf6Var10);
                        gf6Var10.c0(360928);
                        gf6Var10.b0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        break;
                    default:
                        gf6 gf6Var11 = new gf6();
                        eVar2.presentFragment(gf6Var11);
                        gf6Var11.c0(360928);
                        gf6Var11.b0(128);
                        break;
                }
            }
        });
        i19Var35.h = "tg://settings/notifications/reset";
        final byte b12 = 3;
        i19 i19Var36 = new i19(11, hi6.L0(2131747518), "notificationsServiceRow", hi6.L0(2131747564), R.drawable.msg_notifications, new Runnable() { // from class: e19
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b12;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.c0(360928);
                        gf6Var.b0(256);
                        break;
                    case 1:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(360928);
                        gf6Var2.b0(32768);
                        break;
                    case 2:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.b0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(1024);
                        break;
                    case 5:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.b0(2048);
                        break;
                    case 6:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        while (true) {
                            ArrayList arrayList = gf6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((af6) arrayList.get(i)).f) {
                                gf6Var6.b.j1(new qh(gf6Var6, i, (byte) 10));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        break;
                    case 12:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131743796, null));
                        break;
                    case 13:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131746425, null));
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
                        eVar2.presentFragment(PasscodeActivity.o0());
                        break;
                    case 19:
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(3);
                        gf6Var7.b0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        qw8 qw8Var = new qw8();
                        qw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(qw8Var);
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
        final byte b13 = 14;
        i19 i19Var37 = new i19(12, hi6.L0(2131747517), "notificationsServiceConnectionRow", hi6.L0(2131747564), R.drawable.msg_notifications, new Runnable() { // from class: e19
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b13;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.c0(360928);
                        gf6Var.b0(256);
                        break;
                    case 1:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(360928);
                        gf6Var2.b0(32768);
                        break;
                    case 2:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.b0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(1024);
                        break;
                    case 5:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.b0(2048);
                        break;
                    case 6:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        while (true) {
                            ArrayList arrayList = gf6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((af6) arrayList.get(i)).f) {
                                gf6Var6.b.j1(new qh(gf6Var6, i, (byte) 10));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        break;
                    case 12:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131743796, null));
                        break;
                    case 13:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131746425, null));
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
                        eVar2.presentFragment(PasscodeActivity.o0());
                        break;
                    case 19:
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(3);
                        gf6Var7.b0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        qw8 qw8Var = new qw8();
                        qw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(qw8Var);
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
        final byte b14 = 15;
        i19 i19Var38 = new i19(13, hi6.L0(2131745915), "repeatRow", hi6.L0(2131747564), R.drawable.msg_notifications, new Runnable() { // from class: e19
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b14;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.c0(360928);
                        gf6Var.b0(256);
                        break;
                    case 1:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(360928);
                        gf6Var2.b0(32768);
                        break;
                    case 2:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.b0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(1024);
                        break;
                    case 5:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.b0(2048);
                        break;
                    case 6:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        while (true) {
                            ArrayList arrayList = gf6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((af6) arrayList.get(i)).f) {
                                gf6Var6.b.j1(new qh(gf6Var6, i, (byte) 10));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        break;
                    case 12:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131743796, null));
                        break;
                    case 13:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131746425, null));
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
                        eVar2.presentFragment(PasscodeActivity.o0());
                        break;
                    case 19:
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(3);
                        gf6Var7.b0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        qw8 qw8Var = new qw8();
                        qw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(qw8Var);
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
        final byte b15 = 16;
        i19 i19Var39 = new i19(100, hi6.L0(2131746415), R.drawable.msg_secret, new Runnable() { // from class: e19
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b15;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.c0(360928);
                        gf6Var.b0(256);
                        break;
                    case 1:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(360928);
                        gf6Var2.b0(32768);
                        break;
                    case 2:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.b0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(1024);
                        break;
                    case 5:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.b0(2048);
                        break;
                    case 6:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        while (true) {
                            ArrayList arrayList = gf6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((af6) arrayList.get(i)).f) {
                                gf6Var6.b.j1(new qh(gf6Var6, i, (byte) 10));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        break;
                    case 12:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131743796, null));
                        break;
                    case 13:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131746425, null));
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
                        eVar2.presentFragment(PasscodeActivity.o0());
                        break;
                    case 19:
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(3);
                        gf6Var7.b0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        qw8 qw8Var = new qw8();
                        qw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(qw8Var);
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
        i19Var39.h = "tg://settings/privacy";
        final byte b16 = 17;
        i19 i19Var40 = new i19(rv7.t1, hi6.L0(2131743496), hi6.L0(2131746415), R.drawable.msg2_secret, new Runnable() { // from class: e19
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b16;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.c0(360928);
                        gf6Var.b0(256);
                        break;
                    case 1:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(360928);
                        gf6Var2.b0(32768);
                        break;
                    case 2:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.b0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(1024);
                        break;
                    case 5:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.b0(2048);
                        break;
                    case 6:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        while (true) {
                            ArrayList arrayList = gf6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((af6) arrayList.get(i)).f) {
                                gf6Var6.b.j1(new qh(gf6Var6, i, (byte) 10));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        break;
                    case 12:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131743796, null));
                        break;
                    case 13:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131746425, null));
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
                        eVar2.presentFragment(PasscodeActivity.o0());
                        break;
                    case 19:
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(3);
                        gf6Var7.b0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        qw8 qw8Var = new qw8();
                        qw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(qw8Var);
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
        i19Var40.h = "tg://settings/privacy/2sv";
        final byte b17 = 0;
        i19 i19Var41 = new i19(rv7.H1, hi6.L0(2131753836), hi6.L0(2131746415), R.drawable.msg2_secret, new Runnable() { // from class: f19
            @Override // java.lang.Runnable
            public final void run() {
                byte b18 = b17;
                e eVar2 = eVar;
                int i = currentAccount;
                switch (b18) {
                    case 0:
                        if (dlc.h(i).q0 >= 0) {
                            eVar2.presentFragment(new f80());
                            break;
                        }
                        break;
                    default:
                        if (!dlc.h(i).p()) {
                            m41 b0 = m41.b0(eVar2);
                            b0.getClass();
                            l31 l31Var = new l31(b0.X(), null);
                            byte b19 = 0;
                            l31Var.h(R.raw.voip_muted, new String[0]);
                            String M0 = hi6.M0(2131746399, null);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                            int indexOf = M0.indexOf(42);
                            int lastIndexOf = M0.lastIndexOf(42);
                            if (indexOf >= 0) {
                                spannableStringBuilder.replace(indexOf, lastIndexOf + 1, (CharSequence) M0.substring(indexOf + 1, lastIndexOf));
                                spannableStringBuilder.setSpan(new j41(b0, b19), indexOf, lastIndexOf - 1, 33);
                            }
                            l31Var.b.setText(spannableStringBuilder);
                            l31Var.b.setSingleLine(false);
                            l31Var.b.setMaxLines(2);
                            b0.b(l31Var, 2750).j();
                            break;
                        } else {
                            eVar2.presentFragment(new PrivacyControlActivity(8, true));
                            break;
                        }
                }
            }
        });
        i19Var41.h = "tg://settings/privacy/auto-delete";
        final byte b18 = 18;
        i19 i19Var42 = new i19(rv7.s1, hi6.L0(2131747299), hi6.L0(2131746415), R.drawable.msg2_secret, new Runnable() { // from class: e19
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b18;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.c0(360928);
                        gf6Var.b0(256);
                        break;
                    case 1:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(360928);
                        gf6Var2.b0(32768);
                        break;
                    case 2:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.b0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(1024);
                        break;
                    case 5:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.b0(2048);
                        break;
                    case 6:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        while (true) {
                            ArrayList arrayList = gf6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((af6) arrayList.get(i)).f) {
                                gf6Var6.b.j1(new qh(gf6Var6, i, (byte) 10));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        break;
                    case 12:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131743796, null));
                        break;
                    case 13:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131746425, null));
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
                        eVar2.presentFragment(PasscodeActivity.o0());
                        break;
                    case 19:
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(3);
                        gf6Var7.b0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        qw8 qw8Var = new qw8();
                        qw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(qw8Var);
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
        i19Var42.h = "tg://settings/privacy/passcode";
        i19 i19Var43 = null;
        if (goa.i1) {
            i19Var = i19Var40;
            final byte b19 = 21;
            i19Var2 = new i19(rv7.I1, hi6.L0(2131751161), "emailLoginRow", hi6.L0(2131746415), R.drawable.msg2_secret, new Runnable() { // from class: e19
                @Override // java.lang.Runnable
                public final void run() {
                    byte b52 = b19;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b52) {
                        case 0:
                            gf6 gf6Var = new gf6();
                            eVar2.presentFragment(gf6Var);
                            gf6Var.c0(360928);
                            gf6Var.b0(256);
                            break;
                        case 1:
                            gf6 gf6Var2 = new gf6();
                            eVar2.presentFragment(gf6Var2);
                            gf6Var2.c0(360928);
                            gf6Var2.b0(32768);
                            break;
                        case 2:
                            gf6 gf6Var3 = new gf6();
                            eVar2.presentFragment(gf6Var3);
                            gf6Var3.b0(512);
                            break;
                        case 3:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 4:
                            gf6 gf6Var4 = new gf6();
                            eVar2.presentFragment(gf6Var4);
                            gf6Var4.b0(1024);
                            break;
                        case 5:
                            gf6 gf6Var5 = new gf6();
                            eVar2.presentFragment(gf6Var5);
                            gf6Var5.b0(2048);
                            break;
                        case 6:
                            gf6 gf6Var6 = new gf6();
                            eVar2.presentFragment(gf6Var6);
                            while (true) {
                                ArrayList arrayList = gf6Var6.s;
                                if (i >= arrayList.size()) {
                                    break;
                                } else if (((af6) arrayList.get(i)).f) {
                                    gf6Var6.b.j1(new qh(gf6Var6, i, (byte) 10));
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
                            eVar2.showDialog(dk.R(eVar2, null));
                            break;
                        case 12:
                            v11.u(eVar2.getParentActivity(), hi6.M0(2131743796, null));
                            break;
                        case 13:
                            v11.u(eVar2.getParentActivity(), hi6.M0(2131746425, null));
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
                            eVar2.presentFragment(PasscodeActivity.o0());
                            break;
                        case 19:
                            gf6 gf6Var7 = new gf6();
                            eVar2.presentFragment(gf6Var7);
                            gf6Var7.c0(3);
                            gf6Var7.b0(2);
                            break;
                        case 20:
                            eVar2.presentFragment(new x8(3));
                            break;
                        case 21:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            break;
                        case 22:
                            qw8 qw8Var = new qw8();
                            qw8Var.getMessagesController().F0(true);
                            eVar2.presentFragment(qw8Var);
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
            i19Var2.h = "tg://settings/privacy/login-email";
        } else {
            i19Var = i19Var40;
            i19Var2 = null;
        }
        final byte b20 = 22;
        i19 i19Var44 = new i19(101, hi6.L0(2131753667), hi6.L0(2131746415), R.drawable.msg_secret, new Runnable() { // from class: e19
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b20;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.c0(360928);
                        gf6Var.b0(256);
                        break;
                    case 1:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(360928);
                        gf6Var2.b0(32768);
                        break;
                    case 2:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.b0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(1024);
                        break;
                    case 5:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.b0(2048);
                        break;
                    case 6:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        while (true) {
                            ArrayList arrayList = gf6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((af6) arrayList.get(i)).f) {
                                gf6Var6.b.j1(new qh(gf6Var6, i, (byte) 10));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        break;
                    case 12:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131743796, null));
                        break;
                    case 13:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131746425, null));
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
                        eVar2.presentFragment(PasscodeActivity.o0());
                        break;
                    case 19:
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(3);
                        gf6Var7.b0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        qw8 qw8Var = new qw8();
                        qw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(qw8Var);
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
        i19Var44.h = "tg://settings/privacy/blocked";
        final byte b21 = 23;
        i19 i19Var45 = new i19(rv7.u1, hi6.L0(2131745185), R.drawable.msg2_secret, new Runnable() { // from class: e19
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b21;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.c0(360928);
                        gf6Var.b0(256);
                        break;
                    case 1:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(360928);
                        gf6Var2.b0(32768);
                        break;
                    case 2:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.b0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(1024);
                        break;
                    case 5:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.b0(2048);
                        break;
                    case 6:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        while (true) {
                            ArrayList arrayList = gf6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((af6) arrayList.get(i)).f) {
                                gf6Var6.b.j1(new qh(gf6Var6, i, (byte) 10));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        break;
                    case 12:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131743796, null));
                        break;
                    case 13:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131746425, null));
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
                        eVar2.presentFragment(PasscodeActivity.o0());
                        break;
                    case 19:
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(3);
                        gf6Var7.b0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        qw8 qw8Var = new qw8();
                        qw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(qw8Var);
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
        i19Var45.h = "tg://settings/devices";
        final byte b22 = 24;
        i19 i19Var46 = new i19(rv7.p1, hi6.L0(2131746434), hi6.L0(2131746415), R.drawable.msg_secret, new Runnable() { // from class: e19
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b22;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.c0(360928);
                        gf6Var.b0(256);
                        break;
                    case 1:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(360928);
                        gf6Var2.b0(32768);
                        break;
                    case 2:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.b0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(1024);
                        break;
                    case 5:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.b0(2048);
                        break;
                    case 6:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        while (true) {
                            ArrayList arrayList = gf6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((af6) arrayList.get(i)).f) {
                                gf6Var6.b.j1(new qh(gf6Var6, i, (byte) 10));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        break;
                    case 12:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131743796, null));
                        break;
                    case 13:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131746425, null));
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
                        eVar2.presentFragment(PasscodeActivity.o0());
                        break;
                    case 19:
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(3);
                        gf6Var7.b0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        qw8 qw8Var = new qw8();
                        qw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(qw8Var);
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
        i19Var46.h = "tg://settings/privacy/phone-number/";
        final byte b23 = 25;
        i19 i19Var47 = new i19(rv7.m1, hi6.L0(2131746459), hi6.L0(2131746415), R.drawable.msg_secret, new Runnable() { // from class: e19
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b23;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.c0(360928);
                        gf6Var.b0(256);
                        break;
                    case 1:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(360928);
                        gf6Var2.b0(32768);
                        break;
                    case 2:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.b0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(1024);
                        break;
                    case 5:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.b0(2048);
                        break;
                    case 6:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        while (true) {
                            ArrayList arrayList = gf6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((af6) arrayList.get(i)).f) {
                                gf6Var6.b.j1(new qh(gf6Var6, i, (byte) 10));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        break;
                    case 12:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131743796, null));
                        break;
                    case 13:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131746425, null));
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
                        eVar2.presentFragment(PasscodeActivity.o0());
                        break;
                    case 19:
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(3);
                        gf6Var7.b0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        qw8 qw8Var = new qw8();
                        qw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(qw8Var);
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
        i19Var47.h = "tg://settings/privacy/last-seen";
        final byte b24 = 26;
        i19 i19Var48 = new i19(rv7.n1, hi6.L0(2131746421), hi6.L0(2131746415), R.drawable.msg_secret, new Runnable() { // from class: e19
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b24;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.c0(360928);
                        gf6Var.b0(256);
                        break;
                    case 1:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(360928);
                        gf6Var2.b0(32768);
                        break;
                    case 2:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.b0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(1024);
                        break;
                    case 5:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.b0(2048);
                        break;
                    case 6:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        while (true) {
                            ArrayList arrayList = gf6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((af6) arrayList.get(i)).f) {
                                gf6Var6.b.j1(new qh(gf6Var6, i, (byte) 10));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        break;
                    case 12:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131743796, null));
                        break;
                    case 13:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131746425, null));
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
                        eVar2.presentFragment(PasscodeActivity.o0());
                        break;
                    case 19:
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(3);
                        gf6Var7.b0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        qw8 qw8Var = new qw8();
                        qw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(qw8Var);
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
        i19Var48.h = "tg://settings/privacy/profile-photos";
        final byte b25 = 27;
        i19 i19Var49 = new i19(rv7.o1, hi6.L0(2131746481), hi6.L0(2131746415), R.drawable.msg_secret, new Runnable() { // from class: e19
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b25;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.c0(360928);
                        gf6Var.b0(256);
                        break;
                    case 1:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(360928);
                        gf6Var2.b0(32768);
                        break;
                    case 2:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.b0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(1024);
                        break;
                    case 5:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.b0(2048);
                        break;
                    case 6:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        while (true) {
                            ArrayList arrayList = gf6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((af6) arrayList.get(i)).f) {
                                gf6Var6.b.j1(new qh(gf6Var6, i, (byte) 10));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        break;
                    case 12:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131743796, null));
                        break;
                    case 13:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131746425, null));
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
                        eVar2.presentFragment(PasscodeActivity.o0());
                        break;
                    case 19:
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(3);
                        gf6Var7.b0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        qw8 qw8Var = new qw8();
                        qw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(qw8Var);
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
        i19Var49.h = "tg://settings/privacy/forwards";
        final byte b26 = 28;
        i19 i19Var50 = new i19(rv7.G1, hi6.L0(2131746444), hi6.L0(2131746415), R.drawable.msg_secret, new Runnable() { // from class: e19
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b26;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.c0(360928);
                        gf6Var.b0(256);
                        break;
                    case 1:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(360928);
                        gf6Var2.b0(32768);
                        break;
                    case 2:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.b0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(1024);
                        break;
                    case 5:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.b0(2048);
                        break;
                    case 6:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        while (true) {
                            ArrayList arrayList = gf6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((af6) arrayList.get(i)).f) {
                                gf6Var6.b.j1(new qh(gf6Var6, i, (byte) 10));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        break;
                    case 12:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131743796, null));
                        break;
                    case 13:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131746425, null));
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
                        eVar2.presentFragment(PasscodeActivity.o0());
                        break;
                    case 19:
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(3);
                        gf6Var7.b0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        qw8 qw8Var = new qw8();
                        qw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(qw8Var);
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
        i19Var50.h = "tg://settings/privacy/calls/p2p";
        final byte b27 = 29;
        i19 i19Var51 = new i19(rv7.q1, hi6.L0(2131752571), hi6.L0(2131746415), R.drawable.msg_secret, new Runnable() { // from class: e19
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b27;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.c0(360928);
                        gf6Var.b0(256);
                        break;
                    case 1:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(360928);
                        gf6Var2.b0(32768);
                        break;
                    case 2:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.b0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(1024);
                        break;
                    case 5:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.b0(2048);
                        break;
                    case 6:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        while (true) {
                            ArrayList arrayList = gf6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((af6) arrayList.get(i)).f) {
                                gf6Var6.b.j1(new qh(gf6Var6, i, (byte) 10));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        break;
                    case 12:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131743796, null));
                        break;
                    case 13:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131746425, null));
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
                        eVar2.presentFragment(PasscodeActivity.o0());
                        break;
                    case 19:
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(3);
                        gf6Var7.b0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        qw8 qw8Var = new qw8();
                        qw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(qw8Var);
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
        i19Var51.h = "tg://settings/privacy/calls";
        final byte b28 = 1;
        i19 i19Var52 = new i19(rv7.r1, hi6.L0(2131746461), hi6.L0(2131746415), R.drawable.msg_secret, new Runnable() { // from class: g19
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b28;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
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
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new l81());
                        return;
                    case 20:
                        eVar2.presentFragment(new l81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new l81());
                        return;
                    case 23:
                        eVar2.presentFragment(new l81());
                        return;
                    case 24:
                        eVar2.presentFragment(new vb3());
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
                    } else if (dlc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ko6(i));
                }
            }
        });
        i19Var52.h = "tg://settings/privacy/invites";
        final byte b29 = 1;
        i19 i19Var53 = new i19(123, hi6.L0(2131746402), hi6.L0(2131746415), R.drawable.msg_secret, new Runnable() { // from class: f19
            @Override // java.lang.Runnable
            public final void run() {
                byte b182 = b29;
                e eVar2 = eVar;
                int i = currentAccount;
                switch (b182) {
                    case 0:
                        if (dlc.h(i).q0 >= 0) {
                            eVar2.presentFragment(new f80());
                            break;
                        }
                        break;
                    default:
                        if (!dlc.h(i).p()) {
                            m41 b0 = m41.b0(eVar2);
                            b0.getClass();
                            l31 l31Var = new l31(b0.X(), null);
                            byte b192 = 0;
                            l31Var.h(R.raw.voip_muted, new String[0]);
                            String M0 = hi6.M0(2131746399, null);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                            int indexOf = M0.indexOf(42);
                            int lastIndexOf = M0.lastIndexOf(42);
                            if (indexOf >= 0) {
                                spannableStringBuilder.replace(indexOf, lastIndexOf + 1, (CharSequence) M0.substring(indexOf + 1, lastIndexOf));
                                spannableStringBuilder.setSpan(new j41(b0, b192), indexOf, lastIndexOf - 1, 33);
                            }
                            l31Var.b.setText(spannableStringBuilder);
                            l31Var.b.setSingleLine(false);
                            l31Var.b.setMaxLines(2);
                            b0.b(l31Var, 2750).j();
                            break;
                        } else {
                            eVar2.presentFragment(new PrivacyControlActivity(8, true));
                            break;
                        }
                }
            }
        });
        i19Var53.h = "tg://settings/privacy/voice";
        if (lj7.s1(currentAccount).n4.U0.f()) {
            i19Var3 = i19Var53;
            final byte b30 = 3;
            i19Var4 = new i19(rv7.F1, hi6.L0(2131754156), "newChatsRow", hi6.L0(2131746415), R.drawable.msg2_secret, new Runnable() { // from class: g19
                @Override // java.lang.Runnable
                public final void run() {
                    byte b52 = b30;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b52) {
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
                            sessionsActivity.W = true;
                            eVar2.presentFragment(sessionsActivity);
                            return;
                        case 17:
                            eVar2.presentFragment(new DataSettingsActivity());
                            return;
                        case 18:
                            eVar2.presentFragment(new DataSettingsActivity());
                            return;
                        case 19:
                            eVar2.presentFragment(new l81());
                            return;
                        case 20:
                            eVar2.presentFragment(new l81());
                            return;
                        case 21:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            return;
                        case 22:
                            eVar2.presentFragment(new l81());
                            return;
                        case 23:
                            eVar2.presentFragment(new l81());
                            return;
                        case 24:
                            eVar2.presentFragment(new vb3());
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
                        } else if (dlc.h(i).o()) {
                            i++;
                        }
                    }
                    if (i >= 0) {
                        eVar2.presentFragment(new ko6(i));
                    }
                }
            });
            i19Var4.h = "tg://settings/privacy/archive-and-mute";
        } else {
            i19Var3 = i19Var53;
            i19Var4 = null;
        }
        final byte b31 = 4;
        i19 i19Var54 = new i19(rv7.w1, hi6.L0(2131751555), "deleteAccountRow", hi6.L0(2131746415), R.drawable.msg2_secret, new Runnable() { // from class: g19
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b31;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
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
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new l81());
                        return;
                    case 20:
                        eVar2.presentFragment(new l81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new l81());
                        return;
                    case 23:
                        eVar2.presentFragment(new l81());
                        return;
                    case 24:
                        eVar2.presentFragment(new vb3());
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
                    } else if (dlc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ko6(i));
                }
            }
        });
        i19Var54.h = "tg://settings/privacy/self-destruct";
        final byte b32 = 5;
        i19 i19Var55 = new i19(rv7.x1, hi6.L0(2131746441), "paymentsClearRow", hi6.L0(2131746415), R.drawable.msg2_secret, new Runnable() { // from class: g19
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b32;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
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
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new l81());
                        return;
                    case 20:
                        eVar2.presentFragment(new l81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new l81());
                        return;
                    case 23:
                        eVar2.presentFragment(new l81());
                        return;
                    case 24:
                        eVar2.presentFragment(new vb3());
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
                    } else if (dlc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ko6(i));
                }
            }
        });
        i19Var55.h = "tg://settings/privacy/data-settings/clear-payment-info";
        final byte b33 = 6;
        i19 i19Var56 = new i19(rv7.y1, hi6.L0(2131742368), hi6.L0(2131746415), R.drawable.msg2_secret, new Runnable() { // from class: g19
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b33;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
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
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new l81());
                        return;
                    case 20:
                        eVar2.presentFragment(new l81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new l81());
                        return;
                    case 23:
                        eVar2.presentFragment(new l81());
                        return;
                    case 24:
                        eVar2.presentFragment(new vb3());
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
                    } else if (dlc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ko6(i));
                }
            }
        });
        i19Var56.h = "tg://settings/privacy/active-websites";
        final byte b34 = 7;
        i19 i19Var57 = new i19(rv7.z1, hi6.L0(2131743852), "contactsDeleteRow", hi6.L0(2131746415), R.drawable.msg2_secret, new Runnable() { // from class: g19
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b34;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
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
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new l81());
                        return;
                    case 20:
                        eVar2.presentFragment(new l81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new l81());
                        return;
                    case 23:
                        eVar2.presentFragment(new l81());
                        return;
                    case 24:
                        eVar2.presentFragment(new vb3());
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
                    } else if (dlc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ko6(i));
                }
            }
        });
        i19Var57.h = "tg://settings/privacy/data-settings/delete-synced";
        final byte b35 = 8;
        i19 i19Var58 = new i19(rv7.A1, hi6.L0(2131743854), "contactsSyncRow", hi6.L0(2131746415), R.drawable.msg2_secret, new Runnable() { // from class: g19
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b35;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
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
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new l81());
                        return;
                    case 20:
                        eVar2.presentFragment(new l81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new l81());
                        return;
                    case 23:
                        eVar2.presentFragment(new l81());
                        return;
                    case 24:
                        eVar2.presentFragment(new vb3());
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
                    } else if (dlc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ko6(i));
                }
            }
        });
        i19Var58.h = "tg://settings/privacy/data-settings/sync-contacts";
        final byte b36 = 9;
        i19 i19Var59 = new i19(rv7.B1, hi6.L0(2131743968), "contactsSuggestRow", hi6.L0(2131746415), R.drawable.msg2_secret, new Runnable() { // from class: g19
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b36;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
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
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new l81());
                        return;
                    case 20:
                        eVar2.presentFragment(new l81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new l81());
                        return;
                    case 23:
                        eVar2.presentFragment(new l81());
                        return;
                    case 24:
                        eVar2.presentFragment(new vb3());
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
                    } else if (dlc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ko6(i));
                }
            }
        });
        i19Var59.h = "tg://settings/privacy/data-settings/suggest-contacts";
        final byte b37 = 11;
        i19 i19Var60 = new i19(rv7.C1, hi6.L0(2131748407), "secretMapRow", hi6.L0(2131746415), R.drawable.msg2_secret, new Runnable() { // from class: g19
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b37;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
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
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new l81());
                        return;
                    case 20:
                        eVar2.presentFragment(new l81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new l81());
                        return;
                    case 23:
                        eVar2.presentFragment(new l81());
                        return;
                    case 24:
                        eVar2.presentFragment(new vb3());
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
                    } else if (dlc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ko6(i));
                }
            }
        });
        i19Var60.h = "tg://settings/privacy/data-settings/map-provider";
        final byte b38 = 12;
        i19 i19Var61 = new i19(rv7.D1, hi6.L0(2131745324), "secretWebpageRow", hi6.L0(2131746415), R.drawable.msg2_secret, new Runnable() { // from class: g19
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b38;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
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
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new l81());
                        return;
                    case 20:
                        eVar2.presentFragment(new l81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new l81());
                        return;
                    case 23:
                        eVar2.presentFragment(new l81());
                        return;
                    case 24:
                        eVar2.presentFragment(new vb3());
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
                    } else if (dlc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ko6(i));
                }
            }
        });
        i19Var61.h = "tg://settings/privacy/data-settings/link-previews";
        final byte b39 = 14;
        i19 i19Var62 = new i19(rv7.E1, hi6.L0(2131751414), R.drawable.msg2_devices, new Runnable() { // from class: g19
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b39;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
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
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new l81());
                        return;
                    case 20:
                        eVar2.presentFragment(new l81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new l81());
                        return;
                    case 23:
                        eVar2.presentFragment(new l81());
                        return;
                    case 24:
                        eVar2.presentFragment(new vb3());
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
                    } else if (dlc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ko6(i));
                }
            }
        });
        i19Var62.h = "tg://settings/devices";
        final byte b40 = 15;
        i19 i19Var63 = new i19(rv7.F1, hi6.L0(2131743764), "terminateAllSessionsRow", hi6.L0(2131751414), R.drawable.msg2_devices, new Runnable() { // from class: g19
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b40;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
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
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new l81());
                        return;
                    case 20:
                        eVar2.presentFragment(new l81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new l81());
                        return;
                    case 23:
                        eVar2.presentFragment(new l81());
                        return;
                    case 24:
                        eVar2.presentFragment(new vb3());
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
                    } else if (dlc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ko6(i));
                }
            }
        });
        i19Var63.h = "tg://settings/devices/terminate-sessions";
        final byte b41 = 16;
        i19 i19Var64 = new i19(rv7.G1, hi6.L0(2131748635), hi6.L0(2131751414), R.drawable.msg2_devices, new Runnable() { // from class: g19
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b41;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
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
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new l81());
                        return;
                    case 20:
                        eVar2.presentFragment(new l81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new l81());
                        return;
                    case 23:
                        eVar2.presentFragment(new l81());
                        return;
                    case 24:
                        eVar2.presentFragment(new vb3());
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
                    } else if (dlc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ko6(i));
                }
            }
        });
        i19Var64.h = "tg://settings/devices/link-desktop";
        final byte b42 = 17;
        i19 i19Var65 = new i19(rv7.d3, hi6.L0(2131751636), R.drawable.msg2_data, new Runnable() { // from class: g19
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b42;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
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
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new l81());
                        return;
                    case 20:
                        eVar2.presentFragment(new l81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new l81());
                        return;
                    case 23:
                        eVar2.presentFragment(new l81());
                        return;
                    case 24:
                        eVar2.presentFragment(new vb3());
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
                    } else if (dlc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ko6(i));
                }
            }
        });
        i19Var65.h = "tg://settings/privacy/data-settings";
        final byte b43 = 18;
        i19 i19Var66 = new i19(rv7.e3, hi6.L0(2131751635), "usageSectionRow", hi6.L0(2131751636), R.drawable.msg2_data, new Runnable() { // from class: g19
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b43;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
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
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new l81());
                        return;
                    case 20:
                        eVar2.presentFragment(new l81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new l81());
                        return;
                    case 23:
                        eVar2.presentFragment(new l81());
                        return;
                    case 24:
                        eVar2.presentFragment(new vb3());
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
                    } else if (dlc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ko6(i));
                }
            }
        });
        final byte b44 = 19;
        i19 i19Var67 = new i19(rv7.f3, hi6.L0(2131744376), hi6.L0(2131751636), R.drawable.msg2_data, new Runnable() { // from class: g19
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b44;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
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
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new l81());
                        return;
                    case 20:
                        eVar2.presentFragment(new l81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new l81());
                        return;
                    case 23:
                        eVar2.presentFragment(new l81());
                        return;
                    case 24:
                        eVar2.presentFragment(new vb3());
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
                    } else if (dlc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ko6(i));
                }
            }
        });
        i19Var67.h = "tg://settings/data/storage";
        final byte b45 = 20;
        i19 i19Var68 = new i19(203, hi6.L0(2131748781), "keepMediaRow", hi6.L0(2131751636), hi6.L0(2131744376), R.drawable.msg2_data, new Runnable() { // from class: g19
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b45;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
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
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new l81());
                        return;
                    case 20:
                        eVar2.presentFragment(new l81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new l81());
                        return;
                    case 23:
                        eVar2.presentFragment(new l81());
                        return;
                    case 24:
                        eVar2.presentFragment(new vb3());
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
                    } else if (dlc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ko6(i));
                }
            }
        });
        final byte b46 = 22;
        i19 i19Var69 = new i19(rv7.h3, hi6.L0(2131752034), "cacheRow", hi6.L0(2131751636), hi6.L0(2131744376), R.drawable.msg2_data, new Runnable() { // from class: g19
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b46;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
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
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new l81());
                        return;
                    case 20:
                        eVar2.presentFragment(new l81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new l81());
                        return;
                    case 23:
                        eVar2.presentFragment(new l81());
                        return;
                    case 24:
                        eVar2.presentFragment(new vb3());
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
                    } else if (dlc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ko6(i));
                }
            }
        });
        final byte b47 = 23;
        i19 i19Var70 = new i19(rv7.i3, hi6.L0(2131748492), "databaseRow", hi6.L0(2131751636), hi6.L0(2131744376), R.drawable.msg2_data, new Runnable() { // from class: g19
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b47;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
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
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new l81());
                        return;
                    case 20:
                        eVar2.presentFragment(new l81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new l81());
                        return;
                    case 23:
                        eVar2.presentFragment(new l81());
                        return;
                    case 24:
                        eVar2.presentFragment(new vb3());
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
                    } else if (dlc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ko6(i));
                }
            }
        });
        final byte b48 = 24;
        i19 i19Var71 = new i19(rv7.j3, hi6.L0(2131748009), hi6.L0(2131751636), R.drawable.msg2_data, new Runnable() { // from class: g19
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b48;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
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
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new l81());
                        return;
                    case 20:
                        eVar2.presentFragment(new l81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new l81());
                        return;
                    case 23:
                        eVar2.presentFragment(new l81());
                        return;
                    case 24:
                        eVar2.presentFragment(new vb3());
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
                    } else if (dlc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ko6(i));
                }
            }
        });
        i19Var71.h = "tg://settings/data/usage";
        final byte b49 = 26;
        i19 i19Var72 = new i19(rv7.k3, hi6.L0(2131753753), "mediaDownloadSectionRow", hi6.L0(2131751636), R.drawable.msg2_data, new Runnable() { // from class: g19
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b49;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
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
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new l81());
                        return;
                    case 20:
                        eVar2.presentFragment(new l81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new l81());
                        return;
                    case 23:
                        eVar2.presentFragment(new l81());
                        return;
                    case 24:
                        eVar2.presentFragment(new vb3());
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
                    } else if (dlc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ko6(i));
                }
            }
        });
        final byte b50 = 27;
        i19 i19Var73 = new i19(rv7.l3, hi6.L0(2131742341), hi6.L0(2131751636), R.drawable.msg2_data, new Runnable() { // from class: g19
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b50;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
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
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new l81());
                        return;
                    case 20:
                        eVar2.presentFragment(new l81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new l81());
                        return;
                    case 23:
                        eVar2.presentFragment(new l81());
                        return;
                    case 24:
                        eVar2.presentFragment(new vb3());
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
                    } else if (dlc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ko6(i));
                }
            }
        });
        final byte b51 = 28;
        i19 i19Var74 = new i19(rv7.m3, hi6.L0(2131742343), hi6.L0(2131751636), R.drawable.msg2_data, new Runnable() { // from class: g19
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b51;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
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
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new l81());
                        return;
                    case 20:
                        eVar2.presentFragment(new l81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new l81());
                        return;
                    case 23:
                        eVar2.presentFragment(new l81());
                        return;
                    case 24:
                        eVar2.presentFragment(new vb3());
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
                    } else if (dlc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ko6(i));
                }
            }
        });
        final byte b52 = 29;
        i19 i19Var75 = new i19(rv7.n3, hi6.L0(2131742342), hi6.L0(2131751636), R.drawable.msg2_data, new Runnable() { // from class: g19
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b52;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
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
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new l81());
                        return;
                    case 20:
                        eVar2.presentFragment(new l81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new l81());
                        return;
                    case 23:
                        eVar2.presentFragment(new l81());
                        return;
                    case 24:
                        eVar2.presentFragment(new vb3());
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
                    } else if (dlc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ko6(i));
                }
            }
        });
        i19 i19Var76 = new i19(rv7.o3, hi6.L0(2131745750), "resetDownloadRow", hi6.L0(2131751636), R.drawable.msg2_data, new h19(eVar, (byte) 0));
        i19Var76.h = "tg://settings/data/auto-download/reset";
        i19 i19Var77 = new i19(rv7.r3, hi6.L0(2131743994), "streamSectionRow", hi6.L0(2131751636), R.drawable.msg2_data, new h19(eVar, (byte) 1));
        i19 i19Var78 = new i19(rv7.s3, hi6.L0(2131751103), "enableStreamRow", hi6.L0(2131751636), R.drawable.msg2_data, new hh0(eVar, (byte) 7));
        i19 i19Var79 = new i19(rv7.t3, hi6.L0(2131752571), "callsSectionRow", hi6.L0(2131751636), R.drawable.msg2_data, new hh0(eVar, (byte) 8));
        i19 i19Var80 = new i19(rv7.u3, hi6.L0(2131742783), "useLessDataForCallsRow", hi6.L0(2131751636), R.drawable.msg2_data, new hh0(eVar, (byte) 9));
        i19Var80.h = "tg://settings/data/use-less-data";
        i19 i19Var81 = new i19(rv7.v3, hi6.L0(2131742812), "quickRepliesRow", hi6.L0(2131751636), R.drawable.msg2_data, new hh0(eVar, (byte) 10));
        i19 i19Var82 = new i19(rv7.w3, hi6.L0(2131746243), hi6.L0(2131751636), R.drawable.msg2_data, new hh0(eVar, (byte) 12));
        i19Var82.h = "tg://settings/data/proxy";
        i19 i19Var83 = new i19(rv7.v1, hi6.L0(2131746485), "clearDraftsRow", hi6.L0(2131751636), R.drawable.msg2_data, new hh0(eVar, (byte) 13));
        i19Var83.h = "tg://settings/privacy/data-settings/delete-cloud-drafts";
        i19 i19Var84 = new i19(rv7.y3, hi6.L0(2131745569), "saveToGallerySectionRow", hi6.L0(2131751636), R.drawable.msg2_data, new hh0(eVar, (byte) 14));
        i19 i19Var85 = new i19(rv7.z3, hi6.L0(2131745559), "saveToGalleryPeerRow", hi6.L0(2131751636), hi6.L0(2131745569), R.drawable.msg2_data, new hh0(eVar, (byte) 15));
        i19Var85.h = "tg://settings/data/save-to-photos/chats";
        i19 i19Var86 = new i19(rv7.A3, hi6.L0(2131745566), "saveToGalleryGroupsRow", hi6.L0(2131751636), hi6.L0(2131745569), R.drawable.msg2_data, new hh0(eVar, (byte) 16));
        i19Var86.h = "tg://settings/data/save-to-photos/groups";
        i19 i19Var87 = new i19(rv7.B3, hi6.L0(2131745568), "saveToGalleryChannelsRow", hi6.L0(2131751636), hi6.L0(2131745569), R.drawable.msg2_data, new hh0(eVar, (byte) 18));
        i19Var87.h = "tg://settings/data/save-to-photos/channels";
        i19 i19Var88 = new i19(rv7.W4, hi6.L0(2131752169), R.drawable.msg2_discussion, new hh0(eVar, (byte) 19));
        i19Var88.h = "tg://settings/appearance/themes";
        i19 i19Var89 = new i19(rv7.X4, hi6.L0(2131743747), "textSizeHeaderRow", hi6.L0(2131752169), R.drawable.msg2_discussion, new hh0(eVar, (byte) 20));
        i19Var89.h = "tg://settings/appearance/text-size";
        i19 i19Var90 = new i19(rv7.Y4, hi6.L0(2131752525), hi6.L0(2131752169), R.drawable.msg2_discussion, new hh0(eVar, (byte) 21));
        i19Var90.h = "tg://settings/appearance/wallpapers";
        i19 i19Var91 = new i19(rv7.Z4, hi6.L0(2131745172), null, hi6.L0(2131752169), hi6.L0(2131752203), R.drawable.msg2_discussion, new hh0(eVar, (byte) 22));
        i19 i19Var92 = new i19(rv7.a5, hi6.L0(2131745747), "resetRow", hi6.L0(2131752169), hi6.L0(2131752203), R.drawable.msg2_discussion, new hh0(eVar, (byte) 24));
        i19 i19Var93 = new i19(rv7.c5, hi6.L0(2131751970), "themeHeaderRow", hi6.L0(2131752169), R.drawable.msg2_discussion, new hh0(eVar, (byte) 25));
        i19 i19Var94 = new i19(rv7.p5, hi6.L0(2131752853), null, hi6.L0(2131752169), R.drawable.msg2_discussion, new hh0(eVar, (byte) 26));
        i19 i19Var95 = new i19(rv7.q5, hi6.L0(2131751671), "createNewThemeRow", hi6.L0(2131752169), hi6.L0(2131752853), R.drawable.msg2_discussion, new hh0(eVar, (byte) 27));
        i19Var95.h = "tg://settings/appearance/themes/create";
        i19 i19Var96 = new i19(rv7.r5, hi6.L0(2131752815), "bubbleRadiusHeaderRow", hi6.L0(2131752169), R.drawable.msg2_discussion, new hh0(eVar, (byte) 29));
        i19Var96.h = "tg://settings/appearance/message-corners";
        final byte b53 = 0;
        i19 i19Var97 = new i19(rv7.s5, hi6.L0(2131752184), "chatListHeaderRow", hi6.L0(2131752169), R.drawable.msg2_discussion, new Runnable() { // from class: c19
            @Override // java.lang.Runnable
            public final void run() {
                byte b82 = b53;
                e eVar2 = eVar;
                switch (b82) {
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
                        ps9.n(0, eVar2);
                        break;
                    case 3:
                        ps9.n(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new lya());
                        break;
                    case 15:
                        eVar2.presentFragment(new lya());
                        break;
                    case 16:
                        eVar2.presentFragment(new lya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        lya lyaVar = new lya();
                        lyaVar.w = (byte) 6;
                        lyaVar.i0();
                        eVar2.presentFragment(lyaVar);
                        break;
                    case 19:
                        lya lyaVar2 = new lya();
                        lyaVar2.w = (byte) 2;
                        lyaVar2.i0();
                        eVar2.presentFragment(lyaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        lya lyaVar3 = new lya();
                        lyaVar3.w = (byte) 1;
                        lyaVar3.i0();
                        eVar2.presentFragment(lyaVar3);
                        break;
                    case 22:
                        lya lyaVar4 = new lya();
                        lyaVar4.w = (byte) 4;
                        lyaVar4.i0();
                        eVar2.presentFragment(lyaVar4);
                        break;
                    case 23:
                        lya lyaVar5 = new lya();
                        lyaVar5.w = (byte) 3;
                        lyaVar5.i0();
                        eVar2.presentFragment(lyaVar5);
                        break;
                    case 24:
                        lya lyaVar6 = new lya();
                        lyaVar6.w = (byte) 10;
                        lyaVar6.i0();
                        eVar2.presentFragment(lyaVar6);
                        break;
                    case 25:
                        lya lyaVar7 = new lya();
                        lyaVar7.w = (byte) 11;
                        lyaVar7.i0();
                        eVar2.presentFragment(lyaVar7);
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
        i19 i19Var98 = new i19(rv7.t5, hi6.L0(2131752181), "swipeGestureHeaderRow", hi6.L0(2131752169), R.drawable.msg2_discussion, new Runnable() { // from class: c19
            @Override // java.lang.Runnable
            public final void run() {
                byte b82 = b54;
                e eVar2 = eVar;
                switch (b82) {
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
                        ps9.n(0, eVar2);
                        break;
                    case 3:
                        ps9.n(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new lya());
                        break;
                    case 15:
                        eVar2.presentFragment(new lya());
                        break;
                    case 16:
                        eVar2.presentFragment(new lya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        lya lyaVar = new lya();
                        lyaVar.w = (byte) 6;
                        lyaVar.i0();
                        eVar2.presentFragment(lyaVar);
                        break;
                    case 19:
                        lya lyaVar2 = new lya();
                        lyaVar2.w = (byte) 2;
                        lyaVar2.i0();
                        eVar2.presentFragment(lyaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        lya lyaVar3 = new lya();
                        lyaVar3.w = (byte) 1;
                        lyaVar3.i0();
                        eVar2.presentFragment(lyaVar3);
                        break;
                    case 22:
                        lya lyaVar4 = new lya();
                        lyaVar4.w = (byte) 4;
                        lyaVar4.i0();
                        eVar2.presentFragment(lyaVar4);
                        break;
                    case 23:
                        lya lyaVar5 = new lya();
                        lyaVar5.w = (byte) 3;
                        lyaVar5.i0();
                        eVar2.presentFragment(lyaVar5);
                        break;
                    case 24:
                        lya lyaVar6 = new lya();
                        lyaVar6.w = (byte) 10;
                        lyaVar6.i0();
                        eVar2.presentFragment(lyaVar6);
                        break;
                    case 25:
                        lya lyaVar7 = new lya();
                        lyaVar7.w = (byte) 11;
                        lyaVar7.i0();
                        eVar2.presentFragment(lyaVar7);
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
        i19 i19Var99 = new i19(rv7.u5, hi6.L0(2131754225), "appIconHeaderRow", hi6.L0(2131752169), R.drawable.msg2_discussion, new Runnable() { // from class: c19
            @Override // java.lang.Runnable
            public final void run() {
                byte b82 = b55;
                e eVar2 = eVar;
                switch (b82) {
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
                        ps9.n(0, eVar2);
                        break;
                    case 3:
                        ps9.n(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new lya());
                        break;
                    case 15:
                        eVar2.presentFragment(new lya());
                        break;
                    case 16:
                        eVar2.presentFragment(new lya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        lya lyaVar = new lya();
                        lyaVar.w = (byte) 6;
                        lyaVar.i0();
                        eVar2.presentFragment(lyaVar);
                        break;
                    case 19:
                        lya lyaVar2 = new lya();
                        lyaVar2.w = (byte) 2;
                        lyaVar2.i0();
                        eVar2.presentFragment(lyaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        lya lyaVar3 = new lya();
                        lyaVar3.w = (byte) 1;
                        lyaVar3.i0();
                        eVar2.presentFragment(lyaVar3);
                        break;
                    case 22:
                        lya lyaVar4 = new lya();
                        lyaVar4.w = (byte) 4;
                        lyaVar4.i0();
                        eVar2.presentFragment(lyaVar4);
                        break;
                    case 23:
                        lya lyaVar5 = new lya();
                        lyaVar5.w = (byte) 3;
                        lyaVar5.i0();
                        eVar2.presentFragment(lyaVar5);
                        break;
                    case 24:
                        lya lyaVar6 = new lya();
                        lyaVar6.w = (byte) 10;
                        lyaVar6.i0();
                        eVar2.presentFragment(lyaVar6);
                        break;
                    case 25:
                        lya lyaVar7 = new lya();
                        lyaVar7.w = (byte) 11;
                        lyaVar7.i0();
                        eVar2.presentFragment(lyaVar7);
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
        i19Var99.h = "tg://settings/appearance/app-icon";
        final byte b56 = 3;
        i19 i19Var100 = new i19(rv7.b5, hi6.L0(2131753770), hi6.L0(2131752169), R.drawable.msg2_discussion, new Runnable() { // from class: c19
            @Override // java.lang.Runnable
            public final void run() {
                byte b82 = b56;
                e eVar2 = eVar;
                switch (b82) {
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
                        ps9.n(0, eVar2);
                        break;
                    case 3:
                        ps9.n(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new lya());
                        break;
                    case 15:
                        eVar2.presentFragment(new lya());
                        break;
                    case 16:
                        eVar2.presentFragment(new lya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        lya lyaVar = new lya();
                        lyaVar.w = (byte) 6;
                        lyaVar.i0();
                        eVar2.presentFragment(lyaVar);
                        break;
                    case 19:
                        lya lyaVar2 = new lya();
                        lyaVar2.w = (byte) 2;
                        lyaVar2.i0();
                        eVar2.presentFragment(lyaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        lya lyaVar3 = new lya();
                        lyaVar3.w = (byte) 1;
                        lyaVar3.i0();
                        eVar2.presentFragment(lyaVar3);
                        break;
                    case 22:
                        lya lyaVar4 = new lya();
                        lyaVar4.w = (byte) 4;
                        lyaVar4.i0();
                        eVar2.presentFragment(lyaVar4);
                        break;
                    case 23:
                        lya lyaVar5 = new lya();
                        lyaVar5.w = (byte) 3;
                        lyaVar5.i0();
                        eVar2.presentFragment(lyaVar5);
                        break;
                    case 24:
                        lya lyaVar6 = new lya();
                        lyaVar6.w = (byte) 10;
                        lyaVar6.i0();
                        eVar2.presentFragment(lyaVar6);
                        break;
                    case 25:
                        lya lyaVar7 = new lya();
                        lyaVar7.w = (byte) 11;
                        lyaVar7.i0();
                        eVar2.presentFragment(lyaVar7);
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
        i19 i19Var101 = new i19(rv7.y5, hi6.L0(2131747895), "nextMediaTapRow", hi6.L0(2131752169), R.drawable.msg2_discussion, new Runnable() { // from class: c19
            @Override // java.lang.Runnable
            public final void run() {
                byte b82 = b57;
                e eVar2 = eVar;
                switch (b82) {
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
                        ps9.n(0, eVar2);
                        break;
                    case 3:
                        ps9.n(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new lya());
                        break;
                    case 15:
                        eVar2.presentFragment(new lya());
                        break;
                    case 16:
                        eVar2.presentFragment(new lya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        lya lyaVar = new lya();
                        lyaVar.w = (byte) 6;
                        lyaVar.i0();
                        eVar2.presentFragment(lyaVar);
                        break;
                    case 19:
                        lya lyaVar2 = new lya();
                        lyaVar2.w = (byte) 2;
                        lyaVar2.i0();
                        eVar2.presentFragment(lyaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        lya lyaVar3 = new lya();
                        lyaVar3.w = (byte) 1;
                        lyaVar3.i0();
                        eVar2.presentFragment(lyaVar3);
                        break;
                    case 22:
                        lya lyaVar4 = new lya();
                        lyaVar4.w = (byte) 4;
                        lyaVar4.i0();
                        eVar2.presentFragment(lyaVar4);
                        break;
                    case 23:
                        lya lyaVar5 = new lya();
                        lyaVar5.w = (byte) 3;
                        lyaVar5.i0();
                        eVar2.presentFragment(lyaVar5);
                        break;
                    case 24:
                        lya lyaVar6 = new lya();
                        lyaVar6.w = (byte) 10;
                        lyaVar6.i0();
                        eVar2.presentFragment(lyaVar6);
                        break;
                    case 25:
                        lya lyaVar7 = new lya();
                        lyaVar7.w = (byte) 11;
                        lyaVar7.i0();
                        eVar2.presentFragment(lyaVar7);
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
        i19Var101.h = "tg://settings/appearance/tap-for-next-media";
        final byte b58 = 6;
        i19 i19Var102 = new i19(rv7.x5, hi6.L0(2131746069), "raiseToListenRow", hi6.L0(2131752169), R.drawable.msg2_discussion, new Runnable() { // from class: c19
            @Override // java.lang.Runnable
            public final void run() {
                byte b82 = b58;
                e eVar2 = eVar;
                switch (b82) {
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
                        ps9.n(0, eVar2);
                        break;
                    case 3:
                        ps9.n(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new lya());
                        break;
                    case 15:
                        eVar2.presentFragment(new lya());
                        break;
                    case 16:
                        eVar2.presentFragment(new lya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        lya lyaVar = new lya();
                        lyaVar.w = (byte) 6;
                        lyaVar.i0();
                        eVar2.presentFragment(lyaVar);
                        break;
                    case 19:
                        lya lyaVar2 = new lya();
                        lyaVar2.w = (byte) 2;
                        lyaVar2.i0();
                        eVar2.presentFragment(lyaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        lya lyaVar3 = new lya();
                        lyaVar3.w = (byte) 1;
                        lyaVar3.i0();
                        eVar2.presentFragment(lyaVar3);
                        break;
                    case 22:
                        lya lyaVar4 = new lya();
                        lyaVar4.w = (byte) 4;
                        lyaVar4.i0();
                        eVar2.presentFragment(lyaVar4);
                        break;
                    case 23:
                        lya lyaVar5 = new lya();
                        lyaVar5.w = (byte) 3;
                        lyaVar5.i0();
                        eVar2.presentFragment(lyaVar5);
                        break;
                    case 24:
                        lya lyaVar6 = new lya();
                        lyaVar6.w = (byte) 10;
                        lyaVar6.i0();
                        eVar2.presentFragment(lyaVar6);
                        break;
                    case 25:
                        lya lyaVar7 = new lya();
                        lyaVar7.w = (byte) 11;
                        lyaVar7.i0();
                        eVar2.presentFragment(lyaVar7);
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
        i19Var102.h = "tg://settings/data/raise-to-listen";
        final byte b59 = 7;
        i19 i19Var103 = new i19(rv7.g5, hi6.L0(2131746067), "raiseToSpeakRow", hi6.L0(2131752169), R.drawable.msg2_discussion, new Runnable() { // from class: c19
            @Override // java.lang.Runnable
            public final void run() {
                byte b82 = b59;
                e eVar2 = eVar;
                switch (b82) {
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
                        ps9.n(0, eVar2);
                        break;
                    case 3:
                        ps9.n(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new lya());
                        break;
                    case 15:
                        eVar2.presentFragment(new lya());
                        break;
                    case 16:
                        eVar2.presentFragment(new lya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        lya lyaVar = new lya();
                        lyaVar.w = (byte) 6;
                        lyaVar.i0();
                        eVar2.presentFragment(lyaVar);
                        break;
                    case 19:
                        lya lyaVar2 = new lya();
                        lyaVar2.w = (byte) 2;
                        lyaVar2.i0();
                        eVar2.presentFragment(lyaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        lya lyaVar3 = new lya();
                        lyaVar3.w = (byte) 1;
                        lyaVar3.i0();
                        eVar2.presentFragment(lyaVar3);
                        break;
                    case 22:
                        lya lyaVar4 = new lya();
                        lyaVar4.w = (byte) 4;
                        lyaVar4.i0();
                        eVar2.presentFragment(lyaVar4);
                        break;
                    case 23:
                        lya lyaVar5 = new lya();
                        lyaVar5.w = (byte) 3;
                        lyaVar5.i0();
                        eVar2.presentFragment(lyaVar5);
                        break;
                    case 24:
                        lya lyaVar6 = new lya();
                        lyaVar6.w = (byte) 10;
                        lyaVar6.i0();
                        eVar2.presentFragment(lyaVar6);
                        break;
                    case 25:
                        lya lyaVar7 = new lya();
                        lyaVar7.w = (byte) 11;
                        lyaVar7.i0();
                        eVar2.presentFragment(lyaVar7);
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
        i19Var103.h = "tg://settings/data/raise-to-speak";
        final byte b60 = 8;
        i19 i19Var104 = new i19(rv7.w5, hi6.L0(2131747074), "pauseOnMediaRow", hi6.L0(2131752169), R.drawable.msg2_discussion, new Runnable() { // from class: c19
            @Override // java.lang.Runnable
            public final void run() {
                byte b82 = b60;
                e eVar2 = eVar;
                switch (b82) {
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
                        ps9.n(0, eVar2);
                        break;
                    case 3:
                        ps9.n(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new lya());
                        break;
                    case 15:
                        eVar2.presentFragment(new lya());
                        break;
                    case 16:
                        eVar2.presentFragment(new lya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        lya lyaVar = new lya();
                        lyaVar.w = (byte) 6;
                        lyaVar.i0();
                        eVar2.presentFragment(lyaVar);
                        break;
                    case 19:
                        lya lyaVar2 = new lya();
                        lyaVar2.w = (byte) 2;
                        lyaVar2.i0();
                        eVar2.presentFragment(lyaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        lya lyaVar3 = new lya();
                        lyaVar3.w = (byte) 1;
                        lyaVar3.i0();
                        eVar2.presentFragment(lyaVar3);
                        break;
                    case 22:
                        lya lyaVar4 = new lya();
                        lyaVar4.w = (byte) 4;
                        lyaVar4.i0();
                        eVar2.presentFragment(lyaVar4);
                        break;
                    case 23:
                        lya lyaVar5 = new lya();
                        lyaVar5.w = (byte) 3;
                        lyaVar5.i0();
                        eVar2.presentFragment(lyaVar5);
                        break;
                    case 24:
                        lya lyaVar6 = new lya();
                        lyaVar6.w = (byte) 10;
                        lyaVar6.i0();
                        eVar2.presentFragment(lyaVar6);
                        break;
                    case 25:
                        lya lyaVar7 = new lya();
                        lyaVar7.w = (byte) 11;
                        lyaVar7.i0();
                        eVar2.presentFragment(lyaVar7);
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
        i19Var104.h = "tg://settings/data/pause-music";
        final byte b61 = 10;
        i19 i19Var105 = new i19(rv7.v5, hi6.L0(2131748150), "bluetoothScoRow", hi6.L0(2131752169), R.drawable.msg2_discussion, new Runnable() { // from class: c19
            @Override // java.lang.Runnable
            public final void run() {
                byte b82 = b61;
                e eVar2 = eVar;
                switch (b82) {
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
                        ps9.n(0, eVar2);
                        break;
                    case 3:
                        ps9.n(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new lya());
                        break;
                    case 15:
                        eVar2.presentFragment(new lya());
                        break;
                    case 16:
                        eVar2.presentFragment(new lya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        lya lyaVar = new lya();
                        lyaVar.w = (byte) 6;
                        lyaVar.i0();
                        eVar2.presentFragment(lyaVar);
                        break;
                    case 19:
                        lya lyaVar2 = new lya();
                        lyaVar2.w = (byte) 2;
                        lyaVar2.i0();
                        eVar2.presentFragment(lyaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        lya lyaVar3 = new lya();
                        lyaVar3.w = (byte) 1;
                        lyaVar3.i0();
                        eVar2.presentFragment(lyaVar3);
                        break;
                    case 22:
                        lya lyaVar4 = new lya();
                        lyaVar4.w = (byte) 4;
                        lyaVar4.i0();
                        eVar2.presentFragment(lyaVar4);
                        break;
                    case 23:
                        lya lyaVar5 = new lya();
                        lyaVar5.w = (byte) 3;
                        lyaVar5.i0();
                        eVar2.presentFragment(lyaVar5);
                        break;
                    case 24:
                        lya lyaVar6 = new lya();
                        lyaVar6.w = (byte) 10;
                        lyaVar6.i0();
                        eVar2.presentFragment(lyaVar6);
                        break;
                    case 25:
                        lya lyaVar7 = new lya();
                        lyaVar7.w = (byte) 11;
                        lyaVar7.i0();
                        eVar2.presentFragment(lyaVar7);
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
        i19 i19Var106 = new i19(rv7.e5, hi6.L0(2131751397), "directShareRow", hi6.L0(2131752169), R.drawable.msg2_discussion, new Runnable() { // from class: c19
            @Override // java.lang.Runnable
            public final void run() {
                byte b82 = b62;
                e eVar2 = eVar;
                switch (b82) {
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
                        ps9.n(0, eVar2);
                        break;
                    case 3:
                        ps9.n(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new lya());
                        break;
                    case 15:
                        eVar2.presentFragment(new lya());
                        break;
                    case 16:
                        eVar2.presentFragment(new lya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        lya lyaVar = new lya();
                        lyaVar.w = (byte) 6;
                        lyaVar.i0();
                        eVar2.presentFragment(lyaVar);
                        break;
                    case 19:
                        lya lyaVar2 = new lya();
                        lyaVar2.w = (byte) 2;
                        lyaVar2.i0();
                        eVar2.presentFragment(lyaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        lya lyaVar3 = new lya();
                        lyaVar3.w = (byte) 1;
                        lyaVar3.i0();
                        eVar2.presentFragment(lyaVar3);
                        break;
                    case 22:
                        lya lyaVar4 = new lya();
                        lyaVar4.w = (byte) 4;
                        lyaVar4.i0();
                        eVar2.presentFragment(lyaVar4);
                        break;
                    case 23:
                        lya lyaVar5 = new lya();
                        lyaVar5.w = (byte) 3;
                        lyaVar5.i0();
                        eVar2.presentFragment(lyaVar5);
                        break;
                    case 24:
                        lya lyaVar6 = new lya();
                        lyaVar6.w = (byte) 10;
                        lyaVar6.i0();
                        eVar2.presentFragment(lyaVar6);
                        break;
                    case 25:
                        lya lyaVar7 = new lya();
                        lyaVar7.w = (byte) 11;
                        lyaVar7.i0();
                        eVar2.presentFragment(lyaVar7);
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
        i19 i19Var107 = new i19(rv7.h5, hi6.L0(2131745266), "sendByEnterRow", hi6.L0(2131752169), R.drawable.msg2_discussion, new Runnable() { // from class: c19
            @Override // java.lang.Runnable
            public final void run() {
                byte b82 = b63;
                e eVar2 = eVar;
                switch (b82) {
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
                        ps9.n(0, eVar2);
                        break;
                    case 3:
                        ps9.n(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new lya());
                        break;
                    case 15:
                        eVar2.presentFragment(new lya());
                        break;
                    case 16:
                        eVar2.presentFragment(new lya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        lya lyaVar = new lya();
                        lyaVar.w = (byte) 6;
                        lyaVar.i0();
                        eVar2.presentFragment(lyaVar);
                        break;
                    case 19:
                        lya lyaVar2 = new lya();
                        lyaVar2.w = (byte) 2;
                        lyaVar2.i0();
                        eVar2.presentFragment(lyaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        lya lyaVar3 = new lya();
                        lyaVar3.w = (byte) 1;
                        lyaVar3.i0();
                        eVar2.presentFragment(lyaVar3);
                        break;
                    case 22:
                        lya lyaVar4 = new lya();
                        lyaVar4.w = (byte) 4;
                        lyaVar4.i0();
                        eVar2.presentFragment(lyaVar4);
                        break;
                    case 23:
                        lya lyaVar5 = new lya();
                        lyaVar5.w = (byte) 3;
                        lyaVar5.i0();
                        eVar2.presentFragment(lyaVar5);
                        break;
                    case 24:
                        lya lyaVar6 = new lya();
                        lyaVar6.w = (byte) 10;
                        lyaVar6.i0();
                        eVar2.presentFragment(lyaVar6);
                        break;
                    case 25:
                        lya lyaVar7 = new lya();
                        lyaVar7.w = (byte) 11;
                        lyaVar7.i0();
                        eVar2.presentFragment(lyaVar7);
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
        i19 i19Var108 = new i19(rv7.o5, hi6.L0(2131751326), "distanceRow", hi6.L0(2131752169), R.drawable.msg2_discussion, new Runnable() { // from class: c19
            @Override // java.lang.Runnable
            public final void run() {
                byte b82 = b64;
                e eVar2 = eVar;
                switch (b82) {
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
                        ps9.n(0, eVar2);
                        break;
                    case 3:
                        ps9.n(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new lya());
                        break;
                    case 15:
                        eVar2.presentFragment(new lya());
                        break;
                    case 16:
                        eVar2.presentFragment(new lya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        lya lyaVar = new lya();
                        lyaVar.w = (byte) 6;
                        lyaVar.i0();
                        eVar2.presentFragment(lyaVar);
                        break;
                    case 19:
                        lya lyaVar2 = new lya();
                        lyaVar2.w = (byte) 2;
                        lyaVar2.i0();
                        eVar2.presentFragment(lyaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        lya lyaVar3 = new lya();
                        lyaVar3.w = (byte) 1;
                        lyaVar3.i0();
                        eVar2.presentFragment(lyaVar3);
                        break;
                    case 22:
                        lya lyaVar4 = new lya();
                        lyaVar4.w = (byte) 4;
                        lyaVar4.i0();
                        eVar2.presentFragment(lyaVar4);
                        break;
                    case 23:
                        lya lyaVar5 = new lya();
                        lyaVar5.w = (byte) 3;
                        lyaVar5.i0();
                        eVar2.presentFragment(lyaVar5);
                        break;
                    case 24:
                        lya lyaVar6 = new lya();
                        lyaVar6.w = (byte) 10;
                        lyaVar6.i0();
                        eVar2.presentFragment(lyaVar6);
                        break;
                    case 25:
                        lya lyaVar7 = new lya();
                        lyaVar7.w = (byte) 11;
                        lyaVar7.i0();
                        eVar2.presentFragment(lyaVar7);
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
        i19 i19Var109 = new i19(1000, hi6.L0(2131744864), hi6.L0(2131752169), R.drawable.msg2_speech, new Runnable() { // from class: c19
            @Override // java.lang.Runnable
            public final void run() {
                byte b82 = b65;
                e eVar2 = eVar;
                switch (b82) {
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
                        ps9.n(0, eVar2);
                        break;
                    case 3:
                        ps9.n(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new lya());
                        break;
                    case 15:
                        eVar2.presentFragment(new lya());
                        break;
                    case 16:
                        eVar2.presentFragment(new lya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        lya lyaVar = new lya();
                        lyaVar.w = (byte) 6;
                        lyaVar.i0();
                        eVar2.presentFragment(lyaVar);
                        break;
                    case 19:
                        lya lyaVar2 = new lya();
                        lyaVar2.w = (byte) 2;
                        lyaVar2.i0();
                        eVar2.presentFragment(lyaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        lya lyaVar3 = new lya();
                        lyaVar3.w = (byte) 1;
                        lyaVar3.i0();
                        eVar2.presentFragment(lyaVar3);
                        break;
                    case 22:
                        lya lyaVar4 = new lya();
                        lyaVar4.w = (byte) 4;
                        lyaVar4.i0();
                        eVar2.presentFragment(lyaVar4);
                        break;
                    case 23:
                        lya lyaVar5 = new lya();
                        lyaVar5.w = (byte) 3;
                        lyaVar5.i0();
                        eVar2.presentFragment(lyaVar5);
                        break;
                    case 24:
                        lya lyaVar6 = new lya();
                        lyaVar6.w = (byte) 10;
                        lyaVar6.i0();
                        eVar2.presentFragment(lyaVar6);
                        break;
                    case 25:
                        lya lyaVar7 = new lya();
                        lyaVar7.w = (byte) 11;
                        lyaVar7.i0();
                        eVar2.presentFragment(lyaVar7);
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
        i19 i19Var110 = new i19(1001, hi6.L0(2131744861), null, hi6.L0(2131752169), hi6.L0(2131744864), R.drawable.msg2_speech, new Runnable() { // from class: c19
            @Override // java.lang.Runnable
            public final void run() {
                byte b82 = b66;
                e eVar2 = eVar;
                switch (b82) {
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
                        ps9.n(0, eVar2);
                        break;
                    case 3:
                        ps9.n(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new lya());
                        break;
                    case 15:
                        eVar2.presentFragment(new lya());
                        break;
                    case 16:
                        eVar2.presentFragment(new lya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        lya lyaVar = new lya();
                        lyaVar.w = (byte) 6;
                        lyaVar.i0();
                        eVar2.presentFragment(lyaVar);
                        break;
                    case 19:
                        lya lyaVar2 = new lya();
                        lyaVar2.w = (byte) 2;
                        lyaVar2.i0();
                        eVar2.presentFragment(lyaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        lya lyaVar3 = new lya();
                        lyaVar3.w = (byte) 1;
                        lyaVar3.i0();
                        eVar2.presentFragment(lyaVar3);
                        break;
                    case 22:
                        lya lyaVar4 = new lya();
                        lyaVar4.w = (byte) 4;
                        lyaVar4.i0();
                        eVar2.presentFragment(lyaVar4);
                        break;
                    case 23:
                        lya lyaVar5 = new lya();
                        lyaVar5.w = (byte) 3;
                        lyaVar5.i0();
                        eVar2.presentFragment(lyaVar5);
                        break;
                    case 24:
                        lya lyaVar6 = new lya();
                        lyaVar6.w = (byte) 10;
                        lyaVar6.i0();
                        eVar2.presentFragment(lyaVar6);
                        break;
                    case 25:
                        lya lyaVar7 = new lya();
                        lyaVar7.w = (byte) 11;
                        lyaVar7.i0();
                        eVar2.presentFragment(lyaVar7);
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
        i19 i19Var111 = new i19(1002, hi6.L0(2131744895), null, hi6.L0(2131752169), hi6.L0(2131744864), R.drawable.msg2_speech, new Runnable() { // from class: c19
            @Override // java.lang.Runnable
            public final void run() {
                byte b82 = b67;
                e eVar2 = eVar;
                switch (b82) {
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
                        ps9.n(0, eVar2);
                        break;
                    case 3:
                        ps9.n(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new lya());
                        break;
                    case 15:
                        eVar2.presentFragment(new lya());
                        break;
                    case 16:
                        eVar2.presentFragment(new lya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        lya lyaVar = new lya();
                        lyaVar.w = (byte) 6;
                        lyaVar.i0();
                        eVar2.presentFragment(lyaVar);
                        break;
                    case 19:
                        lya lyaVar2 = new lya();
                        lyaVar2.w = (byte) 2;
                        lyaVar2.i0();
                        eVar2.presentFragment(lyaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        lya lyaVar3 = new lya();
                        lyaVar3.w = (byte) 1;
                        lyaVar3.i0();
                        eVar2.presentFragment(lyaVar3);
                        break;
                    case 22:
                        lya lyaVar4 = new lya();
                        lyaVar4.w = (byte) 4;
                        lyaVar4.i0();
                        eVar2.presentFragment(lyaVar4);
                        break;
                    case 23:
                        lya lyaVar5 = new lya();
                        lyaVar5.w = (byte) 3;
                        lyaVar5.i0();
                        eVar2.presentFragment(lyaVar5);
                        break;
                    case 24:
                        lya lyaVar6 = new lya();
                        lyaVar6.w = (byte) 10;
                        lyaVar6.i0();
                        eVar2.presentFragment(lyaVar6);
                        break;
                    case 25:
                        lya lyaVar7 = new lya();
                        lyaVar7.w = (byte) 11;
                        lyaVar7.i0();
                        eVar2.presentFragment(lyaVar7);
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
        i19 i19Var112 = new i19(1003, hi6.L0(2131744869), null, hi6.L0(2131752169), hi6.L0(2131744864), R.drawable.msg2_speech, new Runnable() { // from class: c19
            @Override // java.lang.Runnable
            public final void run() {
                byte b82 = b68;
                e eVar2 = eVar;
                switch (b82) {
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
                        ps9.n(0, eVar2);
                        break;
                    case 3:
                        ps9.n(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new lya());
                        break;
                    case 15:
                        eVar2.presentFragment(new lya());
                        break;
                    case 16:
                        eVar2.presentFragment(new lya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        lya lyaVar = new lya();
                        lyaVar.w = (byte) 6;
                        lyaVar.i0();
                        eVar2.presentFragment(lyaVar);
                        break;
                    case 19:
                        lya lyaVar2 = new lya();
                        lyaVar2.w = (byte) 2;
                        lyaVar2.i0();
                        eVar2.presentFragment(lyaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        lya lyaVar3 = new lya();
                        lyaVar3.w = (byte) 1;
                        lyaVar3.i0();
                        eVar2.presentFragment(lyaVar3);
                        break;
                    case 22:
                        lya lyaVar4 = new lya();
                        lyaVar4.w = (byte) 4;
                        lyaVar4.i0();
                        eVar2.presentFragment(lyaVar4);
                        break;
                    case 23:
                        lya lyaVar5 = new lya();
                        lyaVar5.w = (byte) 3;
                        lyaVar5.i0();
                        eVar2.presentFragment(lyaVar5);
                        break;
                    case 24:
                        lya lyaVar6 = new lya();
                        lyaVar6.w = (byte) 10;
                        lyaVar6.i0();
                        eVar2.presentFragment(lyaVar6);
                        break;
                    case 25:
                        lya lyaVar7 = new lya();
                        lyaVar7.w = (byte) 11;
                        lyaVar7.i0();
                        eVar2.presentFragment(lyaVar7);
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
        i19 i19Var113 = new i19(1004, hi6.L0(2131744877), null, hi6.L0(2131752169), hi6.L0(2131744864), R.drawable.msg2_speech, new Runnable() { // from class: c19
            @Override // java.lang.Runnable
            public final void run() {
                byte b82 = b69;
                e eVar2 = eVar;
                switch (b82) {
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
                        ps9.n(0, eVar2);
                        break;
                    case 3:
                        ps9.n(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new lya());
                        break;
                    case 15:
                        eVar2.presentFragment(new lya());
                        break;
                    case 16:
                        eVar2.presentFragment(new lya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        lya lyaVar = new lya();
                        lyaVar.w = (byte) 6;
                        lyaVar.i0();
                        eVar2.presentFragment(lyaVar);
                        break;
                    case 19:
                        lya lyaVar2 = new lya();
                        lyaVar2.w = (byte) 2;
                        lyaVar2.i0();
                        eVar2.presentFragment(lyaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        lya lyaVar3 = new lya();
                        lyaVar3.w = (byte) 1;
                        lyaVar3.i0();
                        eVar2.presentFragment(lyaVar3);
                        break;
                    case 22:
                        lya lyaVar4 = new lya();
                        lyaVar4.w = (byte) 4;
                        lyaVar4.i0();
                        eVar2.presentFragment(lyaVar4);
                        break;
                    case 23:
                        lya lyaVar5 = new lya();
                        lyaVar5.w = (byte) 3;
                        lyaVar5.i0();
                        eVar2.presentFragment(lyaVar5);
                        break;
                    case 24:
                        lya lyaVar6 = new lya();
                        lyaVar6.w = (byte) 10;
                        lyaVar6.i0();
                        eVar2.presentFragment(lyaVar6);
                        break;
                    case 25:
                        lya lyaVar7 = new lya();
                        lyaVar7.w = (byte) 11;
                        lyaVar7.i0();
                        eVar2.presentFragment(lyaVar7);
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
        i19 i19Var114 = new i19(1005, hi6.L0(2131744896), null, hi6.L0(2131752169), hi6.L0(2131744864), R.drawable.msg2_speech, new Runnable() { // from class: c19
            @Override // java.lang.Runnable
            public final void run() {
                byte b82 = b70;
                e eVar2 = eVar;
                switch (b82) {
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
                        ps9.n(0, eVar2);
                        break;
                    case 3:
                        ps9.n(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new lya());
                        break;
                    case 15:
                        eVar2.presentFragment(new lya());
                        break;
                    case 16:
                        eVar2.presentFragment(new lya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        lya lyaVar = new lya();
                        lyaVar.w = (byte) 6;
                        lyaVar.i0();
                        eVar2.presentFragment(lyaVar);
                        break;
                    case 19:
                        lya lyaVar2 = new lya();
                        lyaVar2.w = (byte) 2;
                        lyaVar2.i0();
                        eVar2.presentFragment(lyaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        lya lyaVar3 = new lya();
                        lyaVar3.w = (byte) 1;
                        lyaVar3.i0();
                        eVar2.presentFragment(lyaVar3);
                        break;
                    case 22:
                        lya lyaVar4 = new lya();
                        lyaVar4.w = (byte) 4;
                        lyaVar4.i0();
                        eVar2.presentFragment(lyaVar4);
                        break;
                    case 23:
                        lya lyaVar5 = new lya();
                        lyaVar5.w = (byte) 3;
                        lyaVar5.i0();
                        eVar2.presentFragment(lyaVar5);
                        break;
                    case 24:
                        lya lyaVar6 = new lya();
                        lyaVar6.w = (byte) 10;
                        lyaVar6.i0();
                        eVar2.presentFragment(lyaVar6);
                        break;
                    case 25:
                        lya lyaVar7 = new lya();
                        lyaVar7.w = (byte) 11;
                        lyaVar7.i0();
                        eVar2.presentFragment(lyaVar7);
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
        i19 i19Var115 = new i19(1006, hi6.L0(2131744894), null, hi6.L0(2131752169), hi6.L0(2131744864), R.drawable.msg2_speech, new Runnable() { // from class: c19
            @Override // java.lang.Runnable
            public final void run() {
                byte b82 = b71;
                e eVar2 = eVar;
                switch (b82) {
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
                        ps9.n(0, eVar2);
                        break;
                    case 3:
                        ps9.n(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new lya());
                        break;
                    case 15:
                        eVar2.presentFragment(new lya());
                        break;
                    case 16:
                        eVar2.presentFragment(new lya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        lya lyaVar = new lya();
                        lyaVar.w = (byte) 6;
                        lyaVar.i0();
                        eVar2.presentFragment(lyaVar);
                        break;
                    case 19:
                        lya lyaVar2 = new lya();
                        lyaVar2.w = (byte) 2;
                        lyaVar2.i0();
                        eVar2.presentFragment(lyaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        lya lyaVar3 = new lya();
                        lyaVar3.w = (byte) 1;
                        lyaVar3.i0();
                        eVar2.presentFragment(lyaVar3);
                        break;
                    case 22:
                        lya lyaVar4 = new lya();
                        lyaVar4.w = (byte) 4;
                        lyaVar4.i0();
                        eVar2.presentFragment(lyaVar4);
                        break;
                    case 23:
                        lya lyaVar5 = new lya();
                        lyaVar5.w = (byte) 3;
                        lyaVar5.i0();
                        eVar2.presentFragment(lyaVar5);
                        break;
                    case 24:
                        lya lyaVar6 = new lya();
                        lyaVar6.w = (byte) 10;
                        lyaVar6.i0();
                        eVar2.presentFragment(lyaVar6);
                        break;
                    case 25:
                        lya lyaVar7 = new lya();
                        lyaVar7.w = (byte) 11;
                        lyaVar7.i0();
                        eVar2.presentFragment(lyaVar7);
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
        i19 i19Var116 = new i19(1007, hi6.L0(2131744838), null, hi6.L0(2131752169), hi6.L0(2131744864), R.drawable.msg2_speech, new Runnable() { // from class: c19
            @Override // java.lang.Runnable
            public final void run() {
                byte b82 = b72;
                e eVar2 = eVar;
                switch (b82) {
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
                        ps9.n(0, eVar2);
                        break;
                    case 3:
                        ps9.n(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new lya());
                        break;
                    case 15:
                        eVar2.presentFragment(new lya());
                        break;
                    case 16:
                        eVar2.presentFragment(new lya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        lya lyaVar = new lya();
                        lyaVar.w = (byte) 6;
                        lyaVar.i0();
                        eVar2.presentFragment(lyaVar);
                        break;
                    case 19:
                        lya lyaVar2 = new lya();
                        lyaVar2.w = (byte) 2;
                        lyaVar2.i0();
                        eVar2.presentFragment(lyaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        lya lyaVar3 = new lya();
                        lyaVar3.w = (byte) 1;
                        lyaVar3.i0();
                        eVar2.presentFragment(lyaVar3);
                        break;
                    case 22:
                        lya lyaVar4 = new lya();
                        lyaVar4.w = (byte) 4;
                        lyaVar4.i0();
                        eVar2.presentFragment(lyaVar4);
                        break;
                    case 23:
                        lya lyaVar5 = new lya();
                        lyaVar5.w = (byte) 3;
                        lyaVar5.i0();
                        eVar2.presentFragment(lyaVar5);
                        break;
                    case 24:
                        lya lyaVar6 = new lya();
                        lyaVar6.w = (byte) 10;
                        lyaVar6.i0();
                        eVar2.presentFragment(lyaVar6);
                        break;
                    case 25:
                        lya lyaVar7 = new lya();
                        lyaVar7.w = (byte) 11;
                        lyaVar7.i0();
                        eVar2.presentFragment(lyaVar7);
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
        i19 i19Var117 = new i19(1008, hi6.L0(2131744836), null, hi6.L0(2131752169), hi6.L0(2131744864), R.drawable.msg2_speech, new Runnable() { // from class: c19
            @Override // java.lang.Runnable
            public final void run() {
                byte b82 = b73;
                e eVar2 = eVar;
                switch (b82) {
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
                        ps9.n(0, eVar2);
                        break;
                    case 3:
                        ps9.n(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new lya());
                        break;
                    case 15:
                        eVar2.presentFragment(new lya());
                        break;
                    case 16:
                        eVar2.presentFragment(new lya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        lya lyaVar = new lya();
                        lyaVar.w = (byte) 6;
                        lyaVar.i0();
                        eVar2.presentFragment(lyaVar);
                        break;
                    case 19:
                        lya lyaVar2 = new lya();
                        lyaVar2.w = (byte) 2;
                        lyaVar2.i0();
                        eVar2.presentFragment(lyaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        lya lyaVar3 = new lya();
                        lyaVar3.w = (byte) 1;
                        lyaVar3.i0();
                        eVar2.presentFragment(lyaVar3);
                        break;
                    case 22:
                        lya lyaVar4 = new lya();
                        lyaVar4.w = (byte) 4;
                        lyaVar4.i0();
                        eVar2.presentFragment(lyaVar4);
                        break;
                    case 23:
                        lya lyaVar5 = new lya();
                        lyaVar5.w = (byte) 3;
                        lyaVar5.i0();
                        eVar2.presentFragment(lyaVar5);
                        break;
                    case 24:
                        lya lyaVar6 = new lya();
                        lyaVar6.w = (byte) 10;
                        lyaVar6.i0();
                        eVar2.presentFragment(lyaVar6);
                        break;
                    case 25:
                        lya lyaVar7 = new lya();
                        lyaVar7.w = (byte) 11;
                        lyaVar7.i0();
                        eVar2.presentFragment(lyaVar7);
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
        i19 i19Var118 = new i19(1009, hi6.L0(2131744840), null, hi6.L0(2131752169), hi6.L0(2131744864), R.drawable.msg2_speech, new Runnable() { // from class: c19
            @Override // java.lang.Runnable
            public final void run() {
                byte b82 = b74;
                e eVar2 = eVar;
                switch (b82) {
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
                        ps9.n(0, eVar2);
                        break;
                    case 3:
                        ps9.n(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new lya());
                        break;
                    case 15:
                        eVar2.presentFragment(new lya());
                        break;
                    case 16:
                        eVar2.presentFragment(new lya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        lya lyaVar = new lya();
                        lyaVar.w = (byte) 6;
                        lyaVar.i0();
                        eVar2.presentFragment(lyaVar);
                        break;
                    case 19:
                        lya lyaVar2 = new lya();
                        lyaVar2.w = (byte) 2;
                        lyaVar2.i0();
                        eVar2.presentFragment(lyaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        lya lyaVar3 = new lya();
                        lyaVar3.w = (byte) 1;
                        lyaVar3.i0();
                        eVar2.presentFragment(lyaVar3);
                        break;
                    case 22:
                        lya lyaVar4 = new lya();
                        lyaVar4.w = (byte) 4;
                        lyaVar4.i0();
                        eVar2.presentFragment(lyaVar4);
                        break;
                    case 23:
                        lya lyaVar5 = new lya();
                        lyaVar5.w = (byte) 3;
                        lyaVar5.i0();
                        eVar2.presentFragment(lyaVar5);
                        break;
                    case 24:
                        lya lyaVar6 = new lya();
                        lyaVar6.w = (byte) 10;
                        lyaVar6.i0();
                        eVar2.presentFragment(lyaVar6);
                        break;
                    case 25:
                        lya lyaVar7 = new lya();
                        lyaVar7.w = (byte) 11;
                        lyaVar7.i0();
                        eVar2.presentFragment(lyaVar7);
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
        i19 i19Var119 = new i19(600, hi6.L0(2131744417), R.drawable.msg2_sticker, new Runnable() { // from class: c19
            @Override // java.lang.Runnable
            public final void run() {
                byte b82 = b75;
                e eVar2 = eVar;
                switch (b82) {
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
                        ps9.n(0, eVar2);
                        break;
                    case 3:
                        ps9.n(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new lya());
                        break;
                    case 15:
                        eVar2.presentFragment(new lya());
                        break;
                    case 16:
                        eVar2.presentFragment(new lya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        lya lyaVar = new lya();
                        lyaVar.w = (byte) 6;
                        lyaVar.i0();
                        eVar2.presentFragment(lyaVar);
                        break;
                    case 19:
                        lya lyaVar2 = new lya();
                        lyaVar2.w = (byte) 2;
                        lyaVar2.i0();
                        eVar2.presentFragment(lyaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        lya lyaVar3 = new lya();
                        lyaVar3.w = (byte) 1;
                        lyaVar3.i0();
                        eVar2.presentFragment(lyaVar3);
                        break;
                    case 22:
                        lya lyaVar4 = new lya();
                        lyaVar4.w = (byte) 4;
                        lyaVar4.i0();
                        eVar2.presentFragment(lyaVar4);
                        break;
                    case 23:
                        lya lyaVar5 = new lya();
                        lyaVar5.w = (byte) 3;
                        lyaVar5.i0();
                        eVar2.presentFragment(lyaVar5);
                        break;
                    case 24:
                        lya lyaVar6 = new lya();
                        lyaVar6.w = (byte) 10;
                        lyaVar6.i0();
                        eVar2.presentFragment(lyaVar6);
                        break;
                    case 25:
                        lya lyaVar7 = new lya();
                        lyaVar7.w = (byte) 11;
                        lyaVar7.i0();
                        eVar2.presentFragment(lyaVar7);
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
        i19Var119.h = "tg://settings/appearance/stickers-and-emoji";
        final byte b76 = 27;
        i19 i19Var120 = new i19(601, hi6.L0(2131743958), "suggestRow", hi6.L0(2131744417), R.drawable.msg2_sticker, new Runnable() { // from class: c19
            @Override // java.lang.Runnable
            public final void run() {
                byte b82 = b76;
                e eVar2 = eVar;
                switch (b82) {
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
                        ps9.n(0, eVar2);
                        break;
                    case 3:
                        ps9.n(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new lya());
                        break;
                    case 15:
                        eVar2.presentFragment(new lya());
                        break;
                    case 16:
                        eVar2.presentFragment(new lya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        lya lyaVar = new lya();
                        lyaVar.w = (byte) 6;
                        lyaVar.i0();
                        eVar2.presentFragment(lyaVar);
                        break;
                    case 19:
                        lya lyaVar2 = new lya();
                        lyaVar2.w = (byte) 2;
                        lyaVar2.i0();
                        eVar2.presentFragment(lyaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        lya lyaVar3 = new lya();
                        lyaVar3.w = (byte) 1;
                        lyaVar3.i0();
                        eVar2.presentFragment(lyaVar3);
                        break;
                    case 22:
                        lya lyaVar4 = new lya();
                        lyaVar4.w = (byte) 4;
                        lyaVar4.i0();
                        eVar2.presentFragment(lyaVar4);
                        break;
                    case 23:
                        lya lyaVar5 = new lya();
                        lyaVar5.w = (byte) 3;
                        lyaVar5.i0();
                        eVar2.presentFragment(lyaVar5);
                        break;
                    case 24:
                        lya lyaVar6 = new lya();
                        lyaVar6.w = (byte) 10;
                        lyaVar6.i0();
                        eVar2.presentFragment(lyaVar6);
                        break;
                    case 25:
                        lya lyaVar7 = new lya();
                        lyaVar7.w = (byte) 11;
                        lyaVar7.i0();
                        eVar2.presentFragment(lyaVar7);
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
        i19 i19Var121 = new i19(602, hi6.L0(2131750792), "featuredStickersHeaderRow", hi6.L0(2131744417), R.drawable.msg2_sticker, new Runnable() { // from class: c19
            @Override // java.lang.Runnable
            public final void run() {
                byte b82 = b77;
                e eVar2 = eVar;
                switch (b82) {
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
                        ps9.n(0, eVar2);
                        break;
                    case 3:
                        ps9.n(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new lya());
                        break;
                    case 15:
                        eVar2.presentFragment(new lya());
                        break;
                    case 16:
                        eVar2.presentFragment(new lya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        lya lyaVar = new lya();
                        lyaVar.w = (byte) 6;
                        lyaVar.i0();
                        eVar2.presentFragment(lyaVar);
                        break;
                    case 19:
                        lya lyaVar2 = new lya();
                        lyaVar2.w = (byte) 2;
                        lyaVar2.i0();
                        eVar2.presentFragment(lyaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        lya lyaVar3 = new lya();
                        lyaVar3.w = (byte) 1;
                        lyaVar3.i0();
                        eVar2.presentFragment(lyaVar3);
                        break;
                    case 22:
                        lya lyaVar4 = new lya();
                        lyaVar4.w = (byte) 4;
                        lyaVar4.i0();
                        eVar2.presentFragment(lyaVar4);
                        break;
                    case 23:
                        lya lyaVar5 = new lya();
                        lyaVar5.w = (byte) 3;
                        lyaVar5.i0();
                        eVar2.presentFragment(lyaVar5);
                        break;
                    case 24:
                        lya lyaVar6 = new lya();
                        lyaVar6.w = (byte) 10;
                        lyaVar6.i0();
                        eVar2.presentFragment(lyaVar6);
                        break;
                    case 25:
                        lya lyaVar7 = new lya();
                        lyaVar7.w = (byte) 11;
                        lyaVar7.i0();
                        eVar2.presentFragment(lyaVar7);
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
        i19 i19Var122 = new i19(603, hi6.L0(2131748397), null, hi6.L0(2131744417), R.drawable.msg2_sticker, new Runnable() { // from class: d19
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b78;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        rt8 rt8Var = new rt8(eVar2, 0, false);
                        rt8Var.A0();
                        eVar2.showDialog(rt8Var);
                        break;
                    case 1:
                        rt8 rt8Var2 = new rt8(eVar2, 11, false);
                        rt8Var2.A0();
                        eVar2.showDialog(rt8Var2);
                        break;
                    case 2:
                        rt8 rt8Var3 = new rt8(eVar2, 1, false);
                        rt8Var3.A0();
                        eVar2.showDialog(rt8Var3);
                        break;
                    case 3:
                        rt8 rt8Var4 = new rt8(eVar2, 2, false);
                        rt8Var4.A0();
                        eVar2.showDialog(rt8Var4);
                        break;
                    case 4:
                        rt8 rt8Var5 = new rt8(eVar2, 8, false);
                        rt8Var5.A0();
                        eVar2.showDialog(rt8Var5);
                        break;
                    case 5:
                        rt8 rt8Var6 = new rt8(eVar2, 3, false);
                        rt8Var6.A0();
                        eVar2.showDialog(rt8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        rt8 rt8Var7 = new rt8(eVar2, 4, false);
                        rt8Var7.A0();
                        eVar2.showDialog(rt8Var7);
                        break;
                    case 8:
                        rt8 rt8Var8 = new rt8(eVar2, 5, false);
                        rt8Var8.A0();
                        eVar2.showDialog(rt8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        rt8 rt8Var9 = new rt8(eVar2, 9, false);
                        rt8Var9.A0();
                        eVar2.showDialog(rt8Var9);
                        break;
                    case 11:
                        rt8 rt8Var10 = new rt8(eVar2, 6, false);
                        rt8Var10.A0();
                        eVar2.showDialog(rt8Var10);
                        break;
                    case 12:
                        rt8 rt8Var11 = new rt8(eVar2, 7, false);
                        rt8Var11.A0();
                        eVar2.showDialog(rt8Var11);
                        break;
                    case 13:
                        rt8 rt8Var12 = new rt8(eVar2, 10, false);
                        rt8Var12.A0();
                        eVar2.showDialog(rt8Var12);
                        break;
                    case 14:
                        rt8 rt8Var13 = new rt8(eVar2, 12, false);
                        rt8Var13.A0();
                        eVar2.showDialog(rt8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new gf6());
                        break;
                    case 16:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.b0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        break;
                    case 18:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(3);
                        gf6Var2.b0(1);
                        break;
                    case 19:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.c0(3);
                        gf6Var3.b0(2);
                        break;
                    case 20:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.c0(28700);
                        gf6Var5.b0(16388);
                        break;
                    case 23:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        gf6Var6.c0(28700);
                        gf6Var6.b0(8200);
                        break;
                    case 24:
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(28700);
                        gf6Var7.b0(4112);
                        break;
                    case 25:
                        gf6 gf6Var8 = new gf6();
                        eVar2.presentFragment(gf6Var8);
                        gf6Var8.b0(360928);
                        break;
                    case 26:
                        gf6 gf6Var9 = new gf6();
                        eVar2.presentFragment(gf6Var9);
                        gf6Var9.c0(360928);
                        gf6Var9.b0(32);
                        break;
                    case 27:
                        gf6 gf6Var10 = new gf6();
                        eVar2.presentFragment(gf6Var10);
                        gf6Var10.c0(360928);
                        gf6Var10.b0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        break;
                    default:
                        gf6 gf6Var11 = new gf6();
                        eVar2.presentFragment(gf6Var11);
                        gf6Var11.c0(360928);
                        gf6Var11.b0(128);
                        break;
                }
            }
        });
        final byte b79 = 17;
        i19 i19Var123 = new i19(604, hi6.L0(2131754113), null, hi6.L0(2131744417), R.drawable.msg2_sticker, new Runnable() { // from class: d19
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b79;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        rt8 rt8Var = new rt8(eVar2, 0, false);
                        rt8Var.A0();
                        eVar2.showDialog(rt8Var);
                        break;
                    case 1:
                        rt8 rt8Var2 = new rt8(eVar2, 11, false);
                        rt8Var2.A0();
                        eVar2.showDialog(rt8Var2);
                        break;
                    case 2:
                        rt8 rt8Var3 = new rt8(eVar2, 1, false);
                        rt8Var3.A0();
                        eVar2.showDialog(rt8Var3);
                        break;
                    case 3:
                        rt8 rt8Var4 = new rt8(eVar2, 2, false);
                        rt8Var4.A0();
                        eVar2.showDialog(rt8Var4);
                        break;
                    case 4:
                        rt8 rt8Var5 = new rt8(eVar2, 8, false);
                        rt8Var5.A0();
                        eVar2.showDialog(rt8Var5);
                        break;
                    case 5:
                        rt8 rt8Var6 = new rt8(eVar2, 3, false);
                        rt8Var6.A0();
                        eVar2.showDialog(rt8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        rt8 rt8Var7 = new rt8(eVar2, 4, false);
                        rt8Var7.A0();
                        eVar2.showDialog(rt8Var7);
                        break;
                    case 8:
                        rt8 rt8Var8 = new rt8(eVar2, 5, false);
                        rt8Var8.A0();
                        eVar2.showDialog(rt8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        rt8 rt8Var9 = new rt8(eVar2, 9, false);
                        rt8Var9.A0();
                        eVar2.showDialog(rt8Var9);
                        break;
                    case 11:
                        rt8 rt8Var10 = new rt8(eVar2, 6, false);
                        rt8Var10.A0();
                        eVar2.showDialog(rt8Var10);
                        break;
                    case 12:
                        rt8 rt8Var11 = new rt8(eVar2, 7, false);
                        rt8Var11.A0();
                        eVar2.showDialog(rt8Var11);
                        break;
                    case 13:
                        rt8 rt8Var12 = new rt8(eVar2, 10, false);
                        rt8Var12.A0();
                        eVar2.showDialog(rt8Var12);
                        break;
                    case 14:
                        rt8 rt8Var13 = new rt8(eVar2, 12, false);
                        rt8Var13.A0();
                        eVar2.showDialog(rt8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new gf6());
                        break;
                    case 16:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.b0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        break;
                    case 18:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(3);
                        gf6Var2.b0(1);
                        break;
                    case 19:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.c0(3);
                        gf6Var3.b0(2);
                        break;
                    case 20:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.c0(28700);
                        gf6Var5.b0(16388);
                        break;
                    case 23:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        gf6Var6.c0(28700);
                        gf6Var6.b0(8200);
                        break;
                    case 24:
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(28700);
                        gf6Var7.b0(4112);
                        break;
                    case 25:
                        gf6 gf6Var8 = new gf6();
                        eVar2.presentFragment(gf6Var8);
                        gf6Var8.b0(360928);
                        break;
                    case 26:
                        gf6 gf6Var9 = new gf6();
                        eVar2.presentFragment(gf6Var9);
                        gf6Var9.c0(360928);
                        gf6Var9.b0(32);
                        break;
                    case 27:
                        gf6 gf6Var10 = new gf6();
                        eVar2.presentFragment(gf6Var10);
                        gf6Var10.c0(360928);
                        gf6Var10.b0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        break;
                    default:
                        gf6 gf6Var11 = new gf6();
                        eVar2.presentFragment(gf6Var11);
                        gf6Var11.c0(360928);
                        gf6Var11.b0(128);
                        break;
                }
            }
        });
        i19Var123.h = "tg://settings/appearance/stickers-and-emoji/archived";
        final byte b80 = 28;
        i19 i19Var124 = new i19(605, hi6.L0(2131754118), null, hi6.L0(2131744417), R.drawable.msg2_sticker, new Runnable() { // from class: d19
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b80;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        rt8 rt8Var = new rt8(eVar2, 0, false);
                        rt8Var.A0();
                        eVar2.showDialog(rt8Var);
                        break;
                    case 1:
                        rt8 rt8Var2 = new rt8(eVar2, 11, false);
                        rt8Var2.A0();
                        eVar2.showDialog(rt8Var2);
                        break;
                    case 2:
                        rt8 rt8Var3 = new rt8(eVar2, 1, false);
                        rt8Var3.A0();
                        eVar2.showDialog(rt8Var3);
                        break;
                    case 3:
                        rt8 rt8Var4 = new rt8(eVar2, 2, false);
                        rt8Var4.A0();
                        eVar2.showDialog(rt8Var4);
                        break;
                    case 4:
                        rt8 rt8Var5 = new rt8(eVar2, 8, false);
                        rt8Var5.A0();
                        eVar2.showDialog(rt8Var5);
                        break;
                    case 5:
                        rt8 rt8Var6 = new rt8(eVar2, 3, false);
                        rt8Var6.A0();
                        eVar2.showDialog(rt8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        rt8 rt8Var7 = new rt8(eVar2, 4, false);
                        rt8Var7.A0();
                        eVar2.showDialog(rt8Var7);
                        break;
                    case 8:
                        rt8 rt8Var8 = new rt8(eVar2, 5, false);
                        rt8Var8.A0();
                        eVar2.showDialog(rt8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        rt8 rt8Var9 = new rt8(eVar2, 9, false);
                        rt8Var9.A0();
                        eVar2.showDialog(rt8Var9);
                        break;
                    case 11:
                        rt8 rt8Var10 = new rt8(eVar2, 6, false);
                        rt8Var10.A0();
                        eVar2.showDialog(rt8Var10);
                        break;
                    case 12:
                        rt8 rt8Var11 = new rt8(eVar2, 7, false);
                        rt8Var11.A0();
                        eVar2.showDialog(rt8Var11);
                        break;
                    case 13:
                        rt8 rt8Var12 = new rt8(eVar2, 10, false);
                        rt8Var12.A0();
                        eVar2.showDialog(rt8Var12);
                        break;
                    case 14:
                        rt8 rt8Var13 = new rt8(eVar2, 12, false);
                        rt8Var13.A0();
                        eVar2.showDialog(rt8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new gf6());
                        break;
                    case 16:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.b0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        break;
                    case 18:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(3);
                        gf6Var2.b0(1);
                        break;
                    case 19:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.c0(3);
                        gf6Var3.b0(2);
                        break;
                    case 20:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.c0(28700);
                        gf6Var5.b0(16388);
                        break;
                    case 23:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        gf6Var6.c0(28700);
                        gf6Var6.b0(8200);
                        break;
                    case 24:
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(28700);
                        gf6Var7.b0(4112);
                        break;
                    case 25:
                        gf6 gf6Var8 = new gf6();
                        eVar2.presentFragment(gf6Var8);
                        gf6Var8.b0(360928);
                        break;
                    case 26:
                        gf6 gf6Var9 = new gf6();
                        eVar2.presentFragment(gf6Var9);
                        gf6Var9.c0(360928);
                        gf6Var9.b0(32);
                        break;
                    case 27:
                        gf6 gf6Var10 = new gf6();
                        eVar2.presentFragment(gf6Var10);
                        gf6Var10.c0(360928);
                        gf6Var10.b0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        break;
                    default:
                        gf6 gf6Var11 = new gf6();
                        eVar2.presentFragment(gf6Var11);
                        gf6Var11.c0(360928);
                        gf6Var11.b0(128);
                        break;
                }
            }
        });
        final byte b81 = 9;
        i19 i19Var125 = new i19(606, hi6.L0(2131748752), "largeEmojiRow", hi6.L0(2131744417), R.drawable.msg2_sticker, new Runnable() { // from class: e19
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b81;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.c0(360928);
                        gf6Var.b0(256);
                        break;
                    case 1:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(360928);
                        gf6Var2.b0(32768);
                        break;
                    case 2:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.b0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(1024);
                        break;
                    case 5:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.b0(2048);
                        break;
                    case 6:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        while (true) {
                            ArrayList arrayList = gf6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((af6) arrayList.get(i)).f) {
                                gf6Var6.b.j1(new qh(gf6Var6, i, (byte) 10));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        break;
                    case 12:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131743796, null));
                        break;
                    case 13:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131746425, null));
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
                        eVar2.presentFragment(PasscodeActivity.o0());
                        break;
                    case 19:
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(3);
                        gf6Var7.b0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        qw8 qw8Var = new qw8();
                        qw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(qw8Var);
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
        i19Var125.h = "tg://settings/appearance/stickers-and-emoji/emoji/large";
        final byte b82 = 19;
        i19 i19Var126 = new i19(607, hi6.L0(2131748440), null, hi6.L0(2131746710), hi6.L0(2131748568), R.drawable.msg2_battery, new Runnable() { // from class: e19
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b82;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.c0(360928);
                        gf6Var.b0(256);
                        break;
                    case 1:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(360928);
                        gf6Var2.b0(32768);
                        break;
                    case 2:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.b0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(1024);
                        break;
                    case 5:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.b0(2048);
                        break;
                    case 6:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        while (true) {
                            ArrayList arrayList = gf6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((af6) arrayList.get(i)).f) {
                                gf6Var6.b.j1(new qh(gf6Var6, i, (byte) 10));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        break;
                    case 12:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131743796, null));
                        break;
                    case 13:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131746425, null));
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
                        eVar2.presentFragment(PasscodeActivity.o0());
                        break;
                    case 19:
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(3);
                        gf6Var7.b0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        qw8 qw8Var = new qw8();
                        qw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(qw8Var);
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
        i19 i19Var127 = new i19(608, hi6.L0(2131751155), null, hi6.L0(2131744417), R.drawable.input_smile, new Runnable() { // from class: g19
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b83;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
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
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new l81());
                        return;
                    case 20:
                        eVar2.presentFragment(new l81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new l81());
                        return;
                    case 23:
                        eVar2.presentFragment(new l81());
                        return;
                    case 24:
                        eVar2.presentFragment(new vb3());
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
                    } else if (dlc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ko6(i));
                }
            }
        });
        i19Var127.h = "tg://settings/appearance/stickers-and-emoji/emoji";
        final byte b84 = 10;
        i19 i19Var128 = new i19(609, hi6.L0(2131743972), "suggestAnimatedEmojiRow", hi6.L0(2131744417), hi6.L0(2131751155), R.drawable.input_smile, new Runnable() { // from class: g19
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b84;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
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
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new l81());
                        return;
                    case 20:
                        eVar2.presentFragment(new l81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new l81());
                        return;
                    case 23:
                        eVar2.presentFragment(new l81());
                        return;
                    case 24:
                        eVar2.presentFragment(new vb3());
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
                    } else if (dlc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ko6(i));
                }
            }
        });
        i19Var128.h = "tg://settings/appearance/stickers-and-emoji/emoji/suggest";
        final byte b85 = 21;
        i19 i19Var129 = new i19(610, hi6.L0(2131750794), "featuredStickersHeaderRow", hi6.L0(2131744417), hi6.L0(2131751155), R.drawable.input_smile, new Runnable() { // from class: g19
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b85;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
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
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 19:
                        eVar2.presentFragment(new l81());
                        return;
                    case 20:
                        eVar2.presentFragment(new l81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new l81());
                        return;
                    case 23:
                        eVar2.presentFragment(new l81());
                        return;
                    case 24:
                        eVar2.presentFragment(new vb3());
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
                    } else if (dlc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ko6(i));
                }
            }
        });
        i19 i19Var130 = new i19(611, hi6.L0(2131751309), null, hi6.L0(2131744417), R.drawable.msg2_sticker, new h19(eVar, (byte) 2));
        i19Var130.h = "tg://settings/appearance/stickers-and-emoji/emoji/quick-reaction";
        i19 i19Var131 = new i19(700, hi6.L0(2131750650), null, R.drawable.msg2_folder, new hh0(eVar, (byte) 17));
        i19Var131.h = "tg://settings/folders";
        final byte b86 = 9;
        i19 i19Var132 = new i19(701, hi6.L0(2131751675), "createFilterRow", hi6.L0(2131750650), R.drawable.msg2_folder, new Runnable() { // from class: c19
            @Override // java.lang.Runnable
            public final void run() {
                byte b822 = b86;
                e eVar2 = eVar;
                switch (b822) {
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
                        ps9.n(0, eVar2);
                        break;
                    case 3:
                        ps9.n(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new lya());
                        break;
                    case 15:
                        eVar2.presentFragment(new lya());
                        break;
                    case 16:
                        eVar2.presentFragment(new lya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        lya lyaVar = new lya();
                        lyaVar.w = (byte) 6;
                        lyaVar.i0();
                        eVar2.presentFragment(lyaVar);
                        break;
                    case 19:
                        lya lyaVar2 = new lya();
                        lyaVar2.w = (byte) 2;
                        lyaVar2.i0();
                        eVar2.presentFragment(lyaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        lya lyaVar3 = new lya();
                        lyaVar3.w = (byte) 1;
                        lyaVar3.i0();
                        eVar2.presentFragment(lyaVar3);
                        break;
                    case 22:
                        lya lyaVar4 = new lya();
                        lyaVar4.w = (byte) 4;
                        lyaVar4.i0();
                        eVar2.presentFragment(lyaVar4);
                        break;
                    case 23:
                        lya lyaVar5 = new lya();
                        lyaVar5.w = (byte) 3;
                        lyaVar5.i0();
                        eVar2.presentFragment(lyaVar5);
                        break;
                    case 24:
                        lya lyaVar6 = new lya();
                        lyaVar6.w = (byte) 10;
                        lyaVar6.i0();
                        eVar2.presentFragment(lyaVar6);
                        break;
                    case 25:
                        lya lyaVar7 = new lya();
                        lyaVar7.w = (byte) 11;
                        lyaVar7.i0();
                        eVar2.presentFragment(lyaVar7);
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
        i19Var132.h = "tg://settings/folders/create";
        if (F(currentAccount, -1)) {
            i19Var5 = i19Var132;
            i19Var6 = i19Var123;
            i19Var7 = i19Var125;
            final byte b87 = 20;
            i19Var8 = i19Var127;
            i19Var9 = new i19(800, hi6.L0(2131743787), R.drawable.msg_settings_premium, new Runnable() { // from class: c19
                @Override // java.lang.Runnable
                public final void run() {
                    byte b822 = b87;
                    e eVar2 = eVar;
                    switch (b822) {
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
                            ps9.n(0, eVar2);
                            break;
                        case 3:
                            ps9.n(1, eVar2);
                            break;
                        case 5:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 9:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 14:
                            eVar2.presentFragment(new lya());
                            break;
                        case 15:
                            eVar2.presentFragment(new lya());
                            break;
                        case 16:
                            eVar2.presentFragment(new lya());
                            break;
                        case 17:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 18:
                            lya lyaVar = new lya();
                            lyaVar.w = (byte) 6;
                            lyaVar.i0();
                            eVar2.presentFragment(lyaVar);
                            break;
                        case 19:
                            lya lyaVar2 = new lya();
                            lyaVar2.w = (byte) 2;
                            lyaVar2.i0();
                            eVar2.presentFragment(lyaVar2);
                            break;
                        case 20:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            break;
                        case 21:
                            lya lyaVar3 = new lya();
                            lyaVar3.w = (byte) 1;
                            lyaVar3.i0();
                            eVar2.presentFragment(lyaVar3);
                            break;
                        case 22:
                            lya lyaVar4 = new lya();
                            lyaVar4.w = (byte) 4;
                            lyaVar4.i0();
                            eVar2.presentFragment(lyaVar4);
                            break;
                        case 23:
                            lya lyaVar5 = new lya();
                            lyaVar5.w = (byte) 3;
                            lyaVar5.i0();
                            eVar2.presentFragment(lyaVar5);
                            break;
                        case 24:
                            lya lyaVar6 = new lya();
                            lyaVar6.w = (byte) 10;
                            lyaVar6.i0();
                            eVar2.presentFragment(lyaVar6);
                            break;
                        case 25:
                            lya lyaVar7 = new lya();
                            lyaVar7.w = (byte) 11;
                            lyaVar7.i0();
                            eVar2.presentFragment(lyaVar7);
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
            i19Var5 = i19Var132;
            i19Var6 = i19Var123;
            i19Var7 = i19Var125;
            i19Var8 = i19Var127;
            i19Var9 = null;
        }
        final byte b88 = 0;
        i19 i19Var133 = F(currentAccount, 0) ? new i19(801, hi6.L0(2131746642), hi6.L0(2131743787), R.drawable.msg_settings_premium, new Runnable() { // from class: d19
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b88;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        rt8 rt8Var = new rt8(eVar2, 0, false);
                        rt8Var.A0();
                        eVar2.showDialog(rt8Var);
                        break;
                    case 1:
                        rt8 rt8Var2 = new rt8(eVar2, 11, false);
                        rt8Var2.A0();
                        eVar2.showDialog(rt8Var2);
                        break;
                    case 2:
                        rt8 rt8Var3 = new rt8(eVar2, 1, false);
                        rt8Var3.A0();
                        eVar2.showDialog(rt8Var3);
                        break;
                    case 3:
                        rt8 rt8Var4 = new rt8(eVar2, 2, false);
                        rt8Var4.A0();
                        eVar2.showDialog(rt8Var4);
                        break;
                    case 4:
                        rt8 rt8Var5 = new rt8(eVar2, 8, false);
                        rt8Var5.A0();
                        eVar2.showDialog(rt8Var5);
                        break;
                    case 5:
                        rt8 rt8Var6 = new rt8(eVar2, 3, false);
                        rt8Var6.A0();
                        eVar2.showDialog(rt8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        rt8 rt8Var7 = new rt8(eVar2, 4, false);
                        rt8Var7.A0();
                        eVar2.showDialog(rt8Var7);
                        break;
                    case 8:
                        rt8 rt8Var8 = new rt8(eVar2, 5, false);
                        rt8Var8.A0();
                        eVar2.showDialog(rt8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        rt8 rt8Var9 = new rt8(eVar2, 9, false);
                        rt8Var9.A0();
                        eVar2.showDialog(rt8Var9);
                        break;
                    case 11:
                        rt8 rt8Var10 = new rt8(eVar2, 6, false);
                        rt8Var10.A0();
                        eVar2.showDialog(rt8Var10);
                        break;
                    case 12:
                        rt8 rt8Var11 = new rt8(eVar2, 7, false);
                        rt8Var11.A0();
                        eVar2.showDialog(rt8Var11);
                        break;
                    case 13:
                        rt8 rt8Var12 = new rt8(eVar2, 10, false);
                        rt8Var12.A0();
                        eVar2.showDialog(rt8Var12);
                        break;
                    case 14:
                        rt8 rt8Var13 = new rt8(eVar2, 12, false);
                        rt8Var13.A0();
                        eVar2.showDialog(rt8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new gf6());
                        break;
                    case 16:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.b0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        break;
                    case 18:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(3);
                        gf6Var2.b0(1);
                        break;
                    case 19:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.c0(3);
                        gf6Var3.b0(2);
                        break;
                    case 20:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.c0(28700);
                        gf6Var5.b0(16388);
                        break;
                    case 23:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        gf6Var6.c0(28700);
                        gf6Var6.b0(8200);
                        break;
                    case 24:
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(28700);
                        gf6Var7.b0(4112);
                        break;
                    case 25:
                        gf6 gf6Var8 = new gf6();
                        eVar2.presentFragment(gf6Var8);
                        gf6Var8.b0(360928);
                        break;
                    case 26:
                        gf6 gf6Var9 = new gf6();
                        eVar2.presentFragment(gf6Var9);
                        gf6Var9.c0(360928);
                        gf6Var9.b0(32);
                        break;
                    case 27:
                        gf6 gf6Var10 = new gf6();
                        eVar2.presentFragment(gf6Var10);
                        gf6Var10.c0(360928);
                        gf6Var10.b0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        break;
                    default:
                        gf6 gf6Var11 = new gf6();
                        eVar2.presentFragment(gf6Var11);
                        gf6Var11.c0(360928);
                        gf6Var11.b0(128);
                        break;
                }
            }
        }) : null;
        if (F(currentAccount, 11)) {
            b = 1;
            i19Var10 = new i19(802, hi6.L0(2131746651), hi6.L0(2131743787), R.drawable.msg_settings_premium, new Runnable() { // from class: d19
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            rt8 rt8Var = new rt8(eVar2, 0, false);
                            rt8Var.A0();
                            eVar2.showDialog(rt8Var);
                            break;
                        case 1:
                            rt8 rt8Var2 = new rt8(eVar2, 11, false);
                            rt8Var2.A0();
                            eVar2.showDialog(rt8Var2);
                            break;
                        case 2:
                            rt8 rt8Var3 = new rt8(eVar2, 1, false);
                            rt8Var3.A0();
                            eVar2.showDialog(rt8Var3);
                            break;
                        case 3:
                            rt8 rt8Var4 = new rt8(eVar2, 2, false);
                            rt8Var4.A0();
                            eVar2.showDialog(rt8Var4);
                            break;
                        case 4:
                            rt8 rt8Var5 = new rt8(eVar2, 8, false);
                            rt8Var5.A0();
                            eVar2.showDialog(rt8Var5);
                            break;
                        case 5:
                            rt8 rt8Var6 = new rt8(eVar2, 3, false);
                            rt8Var6.A0();
                            eVar2.showDialog(rt8Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            rt8 rt8Var7 = new rt8(eVar2, 4, false);
                            rt8Var7.A0();
                            eVar2.showDialog(rt8Var7);
                            break;
                        case 8:
                            rt8 rt8Var8 = new rt8(eVar2, 5, false);
                            rt8Var8.A0();
                            eVar2.showDialog(rt8Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            rt8 rt8Var9 = new rt8(eVar2, 9, false);
                            rt8Var9.A0();
                            eVar2.showDialog(rt8Var9);
                            break;
                        case 11:
                            rt8 rt8Var10 = new rt8(eVar2, 6, false);
                            rt8Var10.A0();
                            eVar2.showDialog(rt8Var10);
                            break;
                        case 12:
                            rt8 rt8Var11 = new rt8(eVar2, 7, false);
                            rt8Var11.A0();
                            eVar2.showDialog(rt8Var11);
                            break;
                        case 13:
                            rt8 rt8Var12 = new rt8(eVar2, 10, false);
                            rt8Var12.A0();
                            eVar2.showDialog(rt8Var12);
                            break;
                        case 14:
                            rt8 rt8Var13 = new rt8(eVar2, 12, false);
                            rt8Var13.A0();
                            eVar2.showDialog(rt8Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new gf6());
                            break;
                        case 16:
                            gf6 gf6Var = new gf6();
                            eVar2.presentFragment(gf6Var);
                            gf6Var.b0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            break;
                        case 18:
                            gf6 gf6Var2 = new gf6();
                            eVar2.presentFragment(gf6Var2);
                            gf6Var2.c0(3);
                            gf6Var2.b0(1);
                            break;
                        case 19:
                            gf6 gf6Var3 = new gf6();
                            eVar2.presentFragment(gf6Var3);
                            gf6Var3.c0(3);
                            gf6Var3.b0(2);
                            break;
                        case 20:
                            gf6 gf6Var4 = new gf6();
                            eVar2.presentFragment(gf6Var4);
                            gf6Var4.b0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            gf6 gf6Var5 = new gf6();
                            eVar2.presentFragment(gf6Var5);
                            gf6Var5.c0(28700);
                            gf6Var5.b0(16388);
                            break;
                        case 23:
                            gf6 gf6Var6 = new gf6();
                            eVar2.presentFragment(gf6Var6);
                            gf6Var6.c0(28700);
                            gf6Var6.b0(8200);
                            break;
                        case 24:
                            gf6 gf6Var7 = new gf6();
                            eVar2.presentFragment(gf6Var7);
                            gf6Var7.c0(28700);
                            gf6Var7.b0(4112);
                            break;
                        case 25:
                            gf6 gf6Var8 = new gf6();
                            eVar2.presentFragment(gf6Var8);
                            gf6Var8.b0(360928);
                            break;
                        case 26:
                            gf6 gf6Var9 = new gf6();
                            eVar2.presentFragment(gf6Var9);
                            gf6Var9.c0(360928);
                            gf6Var9.b0(32);
                            break;
                        case 27:
                            gf6 gf6Var10 = new gf6();
                            eVar2.presentFragment(gf6Var10);
                            gf6Var10.c0(360928);
                            gf6Var10.b0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            break;
                        default:
                            gf6 gf6Var11 = new gf6();
                            eVar2.presentFragment(gf6Var11);
                            gf6Var11.c0(360928);
                            gf6Var11.b0(128);
                            break;
                    }
                }
            });
        } else {
            b = 1;
            i19Var10 = null;
        }
        if (F(currentAccount, b)) {
            b2 = 2;
            i19Var11 = new i19(803, hi6.L0(2131746608), hi6.L0(2131743787), R.drawable.msg_settings_premium, new Runnable() { // from class: d19
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b2;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            rt8 rt8Var = new rt8(eVar2, 0, false);
                            rt8Var.A0();
                            eVar2.showDialog(rt8Var);
                            break;
                        case 1:
                            rt8 rt8Var2 = new rt8(eVar2, 11, false);
                            rt8Var2.A0();
                            eVar2.showDialog(rt8Var2);
                            break;
                        case 2:
                            rt8 rt8Var3 = new rt8(eVar2, 1, false);
                            rt8Var3.A0();
                            eVar2.showDialog(rt8Var3);
                            break;
                        case 3:
                            rt8 rt8Var4 = new rt8(eVar2, 2, false);
                            rt8Var4.A0();
                            eVar2.showDialog(rt8Var4);
                            break;
                        case 4:
                            rt8 rt8Var5 = new rt8(eVar2, 8, false);
                            rt8Var5.A0();
                            eVar2.showDialog(rt8Var5);
                            break;
                        case 5:
                            rt8 rt8Var6 = new rt8(eVar2, 3, false);
                            rt8Var6.A0();
                            eVar2.showDialog(rt8Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            rt8 rt8Var7 = new rt8(eVar2, 4, false);
                            rt8Var7.A0();
                            eVar2.showDialog(rt8Var7);
                            break;
                        case 8:
                            rt8 rt8Var8 = new rt8(eVar2, 5, false);
                            rt8Var8.A0();
                            eVar2.showDialog(rt8Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            rt8 rt8Var9 = new rt8(eVar2, 9, false);
                            rt8Var9.A0();
                            eVar2.showDialog(rt8Var9);
                            break;
                        case 11:
                            rt8 rt8Var10 = new rt8(eVar2, 6, false);
                            rt8Var10.A0();
                            eVar2.showDialog(rt8Var10);
                            break;
                        case 12:
                            rt8 rt8Var11 = new rt8(eVar2, 7, false);
                            rt8Var11.A0();
                            eVar2.showDialog(rt8Var11);
                            break;
                        case 13:
                            rt8 rt8Var12 = new rt8(eVar2, 10, false);
                            rt8Var12.A0();
                            eVar2.showDialog(rt8Var12);
                            break;
                        case 14:
                            rt8 rt8Var13 = new rt8(eVar2, 12, false);
                            rt8Var13.A0();
                            eVar2.showDialog(rt8Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new gf6());
                            break;
                        case 16:
                            gf6 gf6Var = new gf6();
                            eVar2.presentFragment(gf6Var);
                            gf6Var.b0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            break;
                        case 18:
                            gf6 gf6Var2 = new gf6();
                            eVar2.presentFragment(gf6Var2);
                            gf6Var2.c0(3);
                            gf6Var2.b0(1);
                            break;
                        case 19:
                            gf6 gf6Var3 = new gf6();
                            eVar2.presentFragment(gf6Var3);
                            gf6Var3.c0(3);
                            gf6Var3.b0(2);
                            break;
                        case 20:
                            gf6 gf6Var4 = new gf6();
                            eVar2.presentFragment(gf6Var4);
                            gf6Var4.b0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            gf6 gf6Var5 = new gf6();
                            eVar2.presentFragment(gf6Var5);
                            gf6Var5.c0(28700);
                            gf6Var5.b0(16388);
                            break;
                        case 23:
                            gf6 gf6Var6 = new gf6();
                            eVar2.presentFragment(gf6Var6);
                            gf6Var6.c0(28700);
                            gf6Var6.b0(8200);
                            break;
                        case 24:
                            gf6 gf6Var7 = new gf6();
                            eVar2.presentFragment(gf6Var7);
                            gf6Var7.c0(28700);
                            gf6Var7.b0(4112);
                            break;
                        case 25:
                            gf6 gf6Var8 = new gf6();
                            eVar2.presentFragment(gf6Var8);
                            gf6Var8.b0(360928);
                            break;
                        case 26:
                            gf6 gf6Var9 = new gf6();
                            eVar2.presentFragment(gf6Var9);
                            gf6Var9.c0(360928);
                            gf6Var9.b0(32);
                            break;
                        case 27:
                            gf6 gf6Var10 = new gf6();
                            eVar2.presentFragment(gf6Var10);
                            gf6Var10.c0(360928);
                            gf6Var10.b0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            break;
                        default:
                            gf6 gf6Var11 = new gf6();
                            eVar2.presentFragment(gf6Var11);
                            gf6Var11.c0(360928);
                            gf6Var11.b0(128);
                            break;
                    }
                }
            });
        } else {
            b2 = 2;
            i19Var11 = null;
        }
        if (F(currentAccount, b2)) {
            final byte b89 = 3;
            i19Var12 = new i19(804, hi6.L0(2131746656), hi6.L0(2131743787), R.drawable.msg_settings_premium, new Runnable() { // from class: d19
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b89;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            rt8 rt8Var = new rt8(eVar2, 0, false);
                            rt8Var.A0();
                            eVar2.showDialog(rt8Var);
                            break;
                        case 1:
                            rt8 rt8Var2 = new rt8(eVar2, 11, false);
                            rt8Var2.A0();
                            eVar2.showDialog(rt8Var2);
                            break;
                        case 2:
                            rt8 rt8Var3 = new rt8(eVar2, 1, false);
                            rt8Var3.A0();
                            eVar2.showDialog(rt8Var3);
                            break;
                        case 3:
                            rt8 rt8Var4 = new rt8(eVar2, 2, false);
                            rt8Var4.A0();
                            eVar2.showDialog(rt8Var4);
                            break;
                        case 4:
                            rt8 rt8Var5 = new rt8(eVar2, 8, false);
                            rt8Var5.A0();
                            eVar2.showDialog(rt8Var5);
                            break;
                        case 5:
                            rt8 rt8Var6 = new rt8(eVar2, 3, false);
                            rt8Var6.A0();
                            eVar2.showDialog(rt8Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            rt8 rt8Var7 = new rt8(eVar2, 4, false);
                            rt8Var7.A0();
                            eVar2.showDialog(rt8Var7);
                            break;
                        case 8:
                            rt8 rt8Var8 = new rt8(eVar2, 5, false);
                            rt8Var8.A0();
                            eVar2.showDialog(rt8Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            rt8 rt8Var9 = new rt8(eVar2, 9, false);
                            rt8Var9.A0();
                            eVar2.showDialog(rt8Var9);
                            break;
                        case 11:
                            rt8 rt8Var10 = new rt8(eVar2, 6, false);
                            rt8Var10.A0();
                            eVar2.showDialog(rt8Var10);
                            break;
                        case 12:
                            rt8 rt8Var11 = new rt8(eVar2, 7, false);
                            rt8Var11.A0();
                            eVar2.showDialog(rt8Var11);
                            break;
                        case 13:
                            rt8 rt8Var12 = new rt8(eVar2, 10, false);
                            rt8Var12.A0();
                            eVar2.showDialog(rt8Var12);
                            break;
                        case 14:
                            rt8 rt8Var13 = new rt8(eVar2, 12, false);
                            rt8Var13.A0();
                            eVar2.showDialog(rt8Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new gf6());
                            break;
                        case 16:
                            gf6 gf6Var = new gf6();
                            eVar2.presentFragment(gf6Var);
                            gf6Var.b0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            break;
                        case 18:
                            gf6 gf6Var2 = new gf6();
                            eVar2.presentFragment(gf6Var2);
                            gf6Var2.c0(3);
                            gf6Var2.b0(1);
                            break;
                        case 19:
                            gf6 gf6Var3 = new gf6();
                            eVar2.presentFragment(gf6Var3);
                            gf6Var3.c0(3);
                            gf6Var3.b0(2);
                            break;
                        case 20:
                            gf6 gf6Var4 = new gf6();
                            eVar2.presentFragment(gf6Var4);
                            gf6Var4.b0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            gf6 gf6Var5 = new gf6();
                            eVar2.presentFragment(gf6Var5);
                            gf6Var5.c0(28700);
                            gf6Var5.b0(16388);
                            break;
                        case 23:
                            gf6 gf6Var6 = new gf6();
                            eVar2.presentFragment(gf6Var6);
                            gf6Var6.c0(28700);
                            gf6Var6.b0(8200);
                            break;
                        case 24:
                            gf6 gf6Var7 = new gf6();
                            eVar2.presentFragment(gf6Var7);
                            gf6Var7.c0(28700);
                            gf6Var7.b0(4112);
                            break;
                        case 25:
                            gf6 gf6Var8 = new gf6();
                            eVar2.presentFragment(gf6Var8);
                            gf6Var8.b0(360928);
                            break;
                        case 26:
                            gf6 gf6Var9 = new gf6();
                            eVar2.presentFragment(gf6Var9);
                            gf6Var9.c0(360928);
                            gf6Var9.b0(32);
                            break;
                        case 27:
                            gf6 gf6Var10 = new gf6();
                            eVar2.presentFragment(gf6Var10);
                            gf6Var10.c0(360928);
                            gf6Var10.b0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            break;
                        default:
                            gf6 gf6Var11 = new gf6();
                            eVar2.presentFragment(gf6Var11);
                            gf6Var11.c0(360928);
                            gf6Var11.b0(128);
                            break;
                    }
                }
            });
        } else {
            i19Var12 = null;
        }
        if (F(currentAccount, 8)) {
            final byte b90 = 4;
            i19Var13 = new i19(805, hi6.L0(2131746606), hi6.L0(2131743787), R.drawable.msg_settings_premium, new Runnable() { // from class: d19
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b90;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            rt8 rt8Var = new rt8(eVar2, 0, false);
                            rt8Var.A0();
                            eVar2.showDialog(rt8Var);
                            break;
                        case 1:
                            rt8 rt8Var2 = new rt8(eVar2, 11, false);
                            rt8Var2.A0();
                            eVar2.showDialog(rt8Var2);
                            break;
                        case 2:
                            rt8 rt8Var3 = new rt8(eVar2, 1, false);
                            rt8Var3.A0();
                            eVar2.showDialog(rt8Var3);
                            break;
                        case 3:
                            rt8 rt8Var4 = new rt8(eVar2, 2, false);
                            rt8Var4.A0();
                            eVar2.showDialog(rt8Var4);
                            break;
                        case 4:
                            rt8 rt8Var5 = new rt8(eVar2, 8, false);
                            rt8Var5.A0();
                            eVar2.showDialog(rt8Var5);
                            break;
                        case 5:
                            rt8 rt8Var6 = new rt8(eVar2, 3, false);
                            rt8Var6.A0();
                            eVar2.showDialog(rt8Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            rt8 rt8Var7 = new rt8(eVar2, 4, false);
                            rt8Var7.A0();
                            eVar2.showDialog(rt8Var7);
                            break;
                        case 8:
                            rt8 rt8Var8 = new rt8(eVar2, 5, false);
                            rt8Var8.A0();
                            eVar2.showDialog(rt8Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            rt8 rt8Var9 = new rt8(eVar2, 9, false);
                            rt8Var9.A0();
                            eVar2.showDialog(rt8Var9);
                            break;
                        case 11:
                            rt8 rt8Var10 = new rt8(eVar2, 6, false);
                            rt8Var10.A0();
                            eVar2.showDialog(rt8Var10);
                            break;
                        case 12:
                            rt8 rt8Var11 = new rt8(eVar2, 7, false);
                            rt8Var11.A0();
                            eVar2.showDialog(rt8Var11);
                            break;
                        case 13:
                            rt8 rt8Var12 = new rt8(eVar2, 10, false);
                            rt8Var12.A0();
                            eVar2.showDialog(rt8Var12);
                            break;
                        case 14:
                            rt8 rt8Var13 = new rt8(eVar2, 12, false);
                            rt8Var13.A0();
                            eVar2.showDialog(rt8Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new gf6());
                            break;
                        case 16:
                            gf6 gf6Var = new gf6();
                            eVar2.presentFragment(gf6Var);
                            gf6Var.b0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            break;
                        case 18:
                            gf6 gf6Var2 = new gf6();
                            eVar2.presentFragment(gf6Var2);
                            gf6Var2.c0(3);
                            gf6Var2.b0(1);
                            break;
                        case 19:
                            gf6 gf6Var3 = new gf6();
                            eVar2.presentFragment(gf6Var3);
                            gf6Var3.c0(3);
                            gf6Var3.b0(2);
                            break;
                        case 20:
                            gf6 gf6Var4 = new gf6();
                            eVar2.presentFragment(gf6Var4);
                            gf6Var4.b0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            gf6 gf6Var5 = new gf6();
                            eVar2.presentFragment(gf6Var5);
                            gf6Var5.c0(28700);
                            gf6Var5.b0(16388);
                            break;
                        case 23:
                            gf6 gf6Var6 = new gf6();
                            eVar2.presentFragment(gf6Var6);
                            gf6Var6.c0(28700);
                            gf6Var6.b0(8200);
                            break;
                        case 24:
                            gf6 gf6Var7 = new gf6();
                            eVar2.presentFragment(gf6Var7);
                            gf6Var7.c0(28700);
                            gf6Var7.b0(4112);
                            break;
                        case 25:
                            gf6 gf6Var8 = new gf6();
                            eVar2.presentFragment(gf6Var8);
                            gf6Var8.b0(360928);
                            break;
                        case 26:
                            gf6 gf6Var9 = new gf6();
                            eVar2.presentFragment(gf6Var9);
                            gf6Var9.c0(360928);
                            gf6Var9.b0(32);
                            break;
                        case 27:
                            gf6 gf6Var10 = new gf6();
                            eVar2.presentFragment(gf6Var10);
                            gf6Var10.c0(360928);
                            gf6Var10.b0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            break;
                        default:
                            gf6 gf6Var11 = new gf6();
                            eVar2.presentFragment(gf6Var11);
                            gf6Var11.c0(360928);
                            gf6Var11.b0(128);
                            break;
                    }
                }
            });
        } else {
            i19Var13 = null;
        }
        if (F(currentAccount, 3)) {
            final byte b91 = 5;
            i19Var14 = new i19(806, hi6.L0(2131746636), hi6.L0(2131743787), R.drawable.msg_settings_premium, new Runnable() { // from class: d19
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b91;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            rt8 rt8Var = new rt8(eVar2, 0, false);
                            rt8Var.A0();
                            eVar2.showDialog(rt8Var);
                            break;
                        case 1:
                            rt8 rt8Var2 = new rt8(eVar2, 11, false);
                            rt8Var2.A0();
                            eVar2.showDialog(rt8Var2);
                            break;
                        case 2:
                            rt8 rt8Var3 = new rt8(eVar2, 1, false);
                            rt8Var3.A0();
                            eVar2.showDialog(rt8Var3);
                            break;
                        case 3:
                            rt8 rt8Var4 = new rt8(eVar2, 2, false);
                            rt8Var4.A0();
                            eVar2.showDialog(rt8Var4);
                            break;
                        case 4:
                            rt8 rt8Var5 = new rt8(eVar2, 8, false);
                            rt8Var5.A0();
                            eVar2.showDialog(rt8Var5);
                            break;
                        case 5:
                            rt8 rt8Var6 = new rt8(eVar2, 3, false);
                            rt8Var6.A0();
                            eVar2.showDialog(rt8Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            rt8 rt8Var7 = new rt8(eVar2, 4, false);
                            rt8Var7.A0();
                            eVar2.showDialog(rt8Var7);
                            break;
                        case 8:
                            rt8 rt8Var8 = new rt8(eVar2, 5, false);
                            rt8Var8.A0();
                            eVar2.showDialog(rt8Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            rt8 rt8Var9 = new rt8(eVar2, 9, false);
                            rt8Var9.A0();
                            eVar2.showDialog(rt8Var9);
                            break;
                        case 11:
                            rt8 rt8Var10 = new rt8(eVar2, 6, false);
                            rt8Var10.A0();
                            eVar2.showDialog(rt8Var10);
                            break;
                        case 12:
                            rt8 rt8Var11 = new rt8(eVar2, 7, false);
                            rt8Var11.A0();
                            eVar2.showDialog(rt8Var11);
                            break;
                        case 13:
                            rt8 rt8Var12 = new rt8(eVar2, 10, false);
                            rt8Var12.A0();
                            eVar2.showDialog(rt8Var12);
                            break;
                        case 14:
                            rt8 rt8Var13 = new rt8(eVar2, 12, false);
                            rt8Var13.A0();
                            eVar2.showDialog(rt8Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new gf6());
                            break;
                        case 16:
                            gf6 gf6Var = new gf6();
                            eVar2.presentFragment(gf6Var);
                            gf6Var.b0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            break;
                        case 18:
                            gf6 gf6Var2 = new gf6();
                            eVar2.presentFragment(gf6Var2);
                            gf6Var2.c0(3);
                            gf6Var2.b0(1);
                            break;
                        case 19:
                            gf6 gf6Var3 = new gf6();
                            eVar2.presentFragment(gf6Var3);
                            gf6Var3.c0(3);
                            gf6Var3.b0(2);
                            break;
                        case 20:
                            gf6 gf6Var4 = new gf6();
                            eVar2.presentFragment(gf6Var4);
                            gf6Var4.b0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            gf6 gf6Var5 = new gf6();
                            eVar2.presentFragment(gf6Var5);
                            gf6Var5.c0(28700);
                            gf6Var5.b0(16388);
                            break;
                        case 23:
                            gf6 gf6Var6 = new gf6();
                            eVar2.presentFragment(gf6Var6);
                            gf6Var6.c0(28700);
                            gf6Var6.b0(8200);
                            break;
                        case 24:
                            gf6 gf6Var7 = new gf6();
                            eVar2.presentFragment(gf6Var7);
                            gf6Var7.c0(28700);
                            gf6Var7.b0(4112);
                            break;
                        case 25:
                            gf6 gf6Var8 = new gf6();
                            eVar2.presentFragment(gf6Var8);
                            gf6Var8.b0(360928);
                            break;
                        case 26:
                            gf6 gf6Var9 = new gf6();
                            eVar2.presentFragment(gf6Var9);
                            gf6Var9.c0(360928);
                            gf6Var9.b0(32);
                            break;
                        case 27:
                            gf6 gf6Var10 = new gf6();
                            eVar2.presentFragment(gf6Var10);
                            gf6Var10.c0(360928);
                            gf6Var10.b0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            break;
                        default:
                            gf6 gf6Var11 = new gf6();
                            eVar2.presentFragment(gf6Var11);
                            gf6Var11.c0(360928);
                            gf6Var11.b0(128);
                            break;
                    }
                }
            });
        } else {
            i19Var14 = null;
        }
        if (F(currentAccount, 4)) {
            final byte b92 = 7;
            i19Var15 = new i19(807, hi6.L0(2131746627), hi6.L0(2131743787), R.drawable.msg_settings_premium, new Runnable() { // from class: d19
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b92;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            rt8 rt8Var = new rt8(eVar2, 0, false);
                            rt8Var.A0();
                            eVar2.showDialog(rt8Var);
                            break;
                        case 1:
                            rt8 rt8Var2 = new rt8(eVar2, 11, false);
                            rt8Var2.A0();
                            eVar2.showDialog(rt8Var2);
                            break;
                        case 2:
                            rt8 rt8Var3 = new rt8(eVar2, 1, false);
                            rt8Var3.A0();
                            eVar2.showDialog(rt8Var3);
                            break;
                        case 3:
                            rt8 rt8Var4 = new rt8(eVar2, 2, false);
                            rt8Var4.A0();
                            eVar2.showDialog(rt8Var4);
                            break;
                        case 4:
                            rt8 rt8Var5 = new rt8(eVar2, 8, false);
                            rt8Var5.A0();
                            eVar2.showDialog(rt8Var5);
                            break;
                        case 5:
                            rt8 rt8Var6 = new rt8(eVar2, 3, false);
                            rt8Var6.A0();
                            eVar2.showDialog(rt8Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            rt8 rt8Var7 = new rt8(eVar2, 4, false);
                            rt8Var7.A0();
                            eVar2.showDialog(rt8Var7);
                            break;
                        case 8:
                            rt8 rt8Var8 = new rt8(eVar2, 5, false);
                            rt8Var8.A0();
                            eVar2.showDialog(rt8Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            rt8 rt8Var9 = new rt8(eVar2, 9, false);
                            rt8Var9.A0();
                            eVar2.showDialog(rt8Var9);
                            break;
                        case 11:
                            rt8 rt8Var10 = new rt8(eVar2, 6, false);
                            rt8Var10.A0();
                            eVar2.showDialog(rt8Var10);
                            break;
                        case 12:
                            rt8 rt8Var11 = new rt8(eVar2, 7, false);
                            rt8Var11.A0();
                            eVar2.showDialog(rt8Var11);
                            break;
                        case 13:
                            rt8 rt8Var12 = new rt8(eVar2, 10, false);
                            rt8Var12.A0();
                            eVar2.showDialog(rt8Var12);
                            break;
                        case 14:
                            rt8 rt8Var13 = new rt8(eVar2, 12, false);
                            rt8Var13.A0();
                            eVar2.showDialog(rt8Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new gf6());
                            break;
                        case 16:
                            gf6 gf6Var = new gf6();
                            eVar2.presentFragment(gf6Var);
                            gf6Var.b0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            break;
                        case 18:
                            gf6 gf6Var2 = new gf6();
                            eVar2.presentFragment(gf6Var2);
                            gf6Var2.c0(3);
                            gf6Var2.b0(1);
                            break;
                        case 19:
                            gf6 gf6Var3 = new gf6();
                            eVar2.presentFragment(gf6Var3);
                            gf6Var3.c0(3);
                            gf6Var3.b0(2);
                            break;
                        case 20:
                            gf6 gf6Var4 = new gf6();
                            eVar2.presentFragment(gf6Var4);
                            gf6Var4.b0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            gf6 gf6Var5 = new gf6();
                            eVar2.presentFragment(gf6Var5);
                            gf6Var5.c0(28700);
                            gf6Var5.b0(16388);
                            break;
                        case 23:
                            gf6 gf6Var6 = new gf6();
                            eVar2.presentFragment(gf6Var6);
                            gf6Var6.c0(28700);
                            gf6Var6.b0(8200);
                            break;
                        case 24:
                            gf6 gf6Var7 = new gf6();
                            eVar2.presentFragment(gf6Var7);
                            gf6Var7.c0(28700);
                            gf6Var7.b0(4112);
                            break;
                        case 25:
                            gf6 gf6Var8 = new gf6();
                            eVar2.presentFragment(gf6Var8);
                            gf6Var8.b0(360928);
                            break;
                        case 26:
                            gf6 gf6Var9 = new gf6();
                            eVar2.presentFragment(gf6Var9);
                            gf6Var9.c0(360928);
                            gf6Var9.b0(32);
                            break;
                        case 27:
                            gf6 gf6Var10 = new gf6();
                            eVar2.presentFragment(gf6Var10);
                            gf6Var10.c0(360928);
                            gf6Var10.b0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            break;
                        default:
                            gf6 gf6Var11 = new gf6();
                            eVar2.presentFragment(gf6Var11);
                            gf6Var11.c0(360928);
                            gf6Var11.b0(128);
                            break;
                    }
                }
            });
        } else {
            i19Var15 = null;
        }
        if (F(currentAccount, 5)) {
            final byte b93 = 8;
            i19Var16 = new i19(808, hi6.L0(2131746620), hi6.L0(2131743787), R.drawable.msg_settings_premium, new Runnable() { // from class: d19
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b93;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            rt8 rt8Var = new rt8(eVar2, 0, false);
                            rt8Var.A0();
                            eVar2.showDialog(rt8Var);
                            break;
                        case 1:
                            rt8 rt8Var2 = new rt8(eVar2, 11, false);
                            rt8Var2.A0();
                            eVar2.showDialog(rt8Var2);
                            break;
                        case 2:
                            rt8 rt8Var3 = new rt8(eVar2, 1, false);
                            rt8Var3.A0();
                            eVar2.showDialog(rt8Var3);
                            break;
                        case 3:
                            rt8 rt8Var4 = new rt8(eVar2, 2, false);
                            rt8Var4.A0();
                            eVar2.showDialog(rt8Var4);
                            break;
                        case 4:
                            rt8 rt8Var5 = new rt8(eVar2, 8, false);
                            rt8Var5.A0();
                            eVar2.showDialog(rt8Var5);
                            break;
                        case 5:
                            rt8 rt8Var6 = new rt8(eVar2, 3, false);
                            rt8Var6.A0();
                            eVar2.showDialog(rt8Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            rt8 rt8Var7 = new rt8(eVar2, 4, false);
                            rt8Var7.A0();
                            eVar2.showDialog(rt8Var7);
                            break;
                        case 8:
                            rt8 rt8Var8 = new rt8(eVar2, 5, false);
                            rt8Var8.A0();
                            eVar2.showDialog(rt8Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            rt8 rt8Var9 = new rt8(eVar2, 9, false);
                            rt8Var9.A0();
                            eVar2.showDialog(rt8Var9);
                            break;
                        case 11:
                            rt8 rt8Var10 = new rt8(eVar2, 6, false);
                            rt8Var10.A0();
                            eVar2.showDialog(rt8Var10);
                            break;
                        case 12:
                            rt8 rt8Var11 = new rt8(eVar2, 7, false);
                            rt8Var11.A0();
                            eVar2.showDialog(rt8Var11);
                            break;
                        case 13:
                            rt8 rt8Var12 = new rt8(eVar2, 10, false);
                            rt8Var12.A0();
                            eVar2.showDialog(rt8Var12);
                            break;
                        case 14:
                            rt8 rt8Var13 = new rt8(eVar2, 12, false);
                            rt8Var13.A0();
                            eVar2.showDialog(rt8Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new gf6());
                            break;
                        case 16:
                            gf6 gf6Var = new gf6();
                            eVar2.presentFragment(gf6Var);
                            gf6Var.b0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            break;
                        case 18:
                            gf6 gf6Var2 = new gf6();
                            eVar2.presentFragment(gf6Var2);
                            gf6Var2.c0(3);
                            gf6Var2.b0(1);
                            break;
                        case 19:
                            gf6 gf6Var3 = new gf6();
                            eVar2.presentFragment(gf6Var3);
                            gf6Var3.c0(3);
                            gf6Var3.b0(2);
                            break;
                        case 20:
                            gf6 gf6Var4 = new gf6();
                            eVar2.presentFragment(gf6Var4);
                            gf6Var4.b0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            gf6 gf6Var5 = new gf6();
                            eVar2.presentFragment(gf6Var5);
                            gf6Var5.c0(28700);
                            gf6Var5.b0(16388);
                            break;
                        case 23:
                            gf6 gf6Var6 = new gf6();
                            eVar2.presentFragment(gf6Var6);
                            gf6Var6.c0(28700);
                            gf6Var6.b0(8200);
                            break;
                        case 24:
                            gf6 gf6Var7 = new gf6();
                            eVar2.presentFragment(gf6Var7);
                            gf6Var7.c0(28700);
                            gf6Var7.b0(4112);
                            break;
                        case 25:
                            gf6 gf6Var8 = new gf6();
                            eVar2.presentFragment(gf6Var8);
                            gf6Var8.b0(360928);
                            break;
                        case 26:
                            gf6 gf6Var9 = new gf6();
                            eVar2.presentFragment(gf6Var9);
                            gf6Var9.c0(360928);
                            gf6Var9.b0(32);
                            break;
                        case 27:
                            gf6 gf6Var10 = new gf6();
                            eVar2.presentFragment(gf6Var10);
                            gf6Var10.c0(360928);
                            gf6Var10.b0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            break;
                        default:
                            gf6 gf6Var11 = new gf6();
                            eVar2.presentFragment(gf6Var11);
                            gf6Var11.c0(360928);
                            gf6Var11.b0(128);
                            break;
                    }
                }
            });
        } else {
            i19Var16 = null;
        }
        if (F(currentAccount, 9)) {
            final byte b94 = 10;
            i19Var17 = new i19(809, hi6.L0(2131746669), hi6.L0(2131743787), R.drawable.msg_settings_premium, new Runnable() { // from class: d19
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b94;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            rt8 rt8Var = new rt8(eVar2, 0, false);
                            rt8Var.A0();
                            eVar2.showDialog(rt8Var);
                            break;
                        case 1:
                            rt8 rt8Var2 = new rt8(eVar2, 11, false);
                            rt8Var2.A0();
                            eVar2.showDialog(rt8Var2);
                            break;
                        case 2:
                            rt8 rt8Var3 = new rt8(eVar2, 1, false);
                            rt8Var3.A0();
                            eVar2.showDialog(rt8Var3);
                            break;
                        case 3:
                            rt8 rt8Var4 = new rt8(eVar2, 2, false);
                            rt8Var4.A0();
                            eVar2.showDialog(rt8Var4);
                            break;
                        case 4:
                            rt8 rt8Var5 = new rt8(eVar2, 8, false);
                            rt8Var5.A0();
                            eVar2.showDialog(rt8Var5);
                            break;
                        case 5:
                            rt8 rt8Var6 = new rt8(eVar2, 3, false);
                            rt8Var6.A0();
                            eVar2.showDialog(rt8Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            rt8 rt8Var7 = new rt8(eVar2, 4, false);
                            rt8Var7.A0();
                            eVar2.showDialog(rt8Var7);
                            break;
                        case 8:
                            rt8 rt8Var8 = new rt8(eVar2, 5, false);
                            rt8Var8.A0();
                            eVar2.showDialog(rt8Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            rt8 rt8Var9 = new rt8(eVar2, 9, false);
                            rt8Var9.A0();
                            eVar2.showDialog(rt8Var9);
                            break;
                        case 11:
                            rt8 rt8Var10 = new rt8(eVar2, 6, false);
                            rt8Var10.A0();
                            eVar2.showDialog(rt8Var10);
                            break;
                        case 12:
                            rt8 rt8Var11 = new rt8(eVar2, 7, false);
                            rt8Var11.A0();
                            eVar2.showDialog(rt8Var11);
                            break;
                        case 13:
                            rt8 rt8Var12 = new rt8(eVar2, 10, false);
                            rt8Var12.A0();
                            eVar2.showDialog(rt8Var12);
                            break;
                        case 14:
                            rt8 rt8Var13 = new rt8(eVar2, 12, false);
                            rt8Var13.A0();
                            eVar2.showDialog(rt8Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new gf6());
                            break;
                        case 16:
                            gf6 gf6Var = new gf6();
                            eVar2.presentFragment(gf6Var);
                            gf6Var.b0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            break;
                        case 18:
                            gf6 gf6Var2 = new gf6();
                            eVar2.presentFragment(gf6Var2);
                            gf6Var2.c0(3);
                            gf6Var2.b0(1);
                            break;
                        case 19:
                            gf6 gf6Var3 = new gf6();
                            eVar2.presentFragment(gf6Var3);
                            gf6Var3.c0(3);
                            gf6Var3.b0(2);
                            break;
                        case 20:
                            gf6 gf6Var4 = new gf6();
                            eVar2.presentFragment(gf6Var4);
                            gf6Var4.b0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            gf6 gf6Var5 = new gf6();
                            eVar2.presentFragment(gf6Var5);
                            gf6Var5.c0(28700);
                            gf6Var5.b0(16388);
                            break;
                        case 23:
                            gf6 gf6Var6 = new gf6();
                            eVar2.presentFragment(gf6Var6);
                            gf6Var6.c0(28700);
                            gf6Var6.b0(8200);
                            break;
                        case 24:
                            gf6 gf6Var7 = new gf6();
                            eVar2.presentFragment(gf6Var7);
                            gf6Var7.c0(28700);
                            gf6Var7.b0(4112);
                            break;
                        case 25:
                            gf6 gf6Var8 = new gf6();
                            eVar2.presentFragment(gf6Var8);
                            gf6Var8.b0(360928);
                            break;
                        case 26:
                            gf6 gf6Var9 = new gf6();
                            eVar2.presentFragment(gf6Var9);
                            gf6Var9.c0(360928);
                            gf6Var9.b0(32);
                            break;
                        case 27:
                            gf6 gf6Var10 = new gf6();
                            eVar2.presentFragment(gf6Var10);
                            gf6Var10.c0(360928);
                            gf6Var10.b0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            break;
                        default:
                            gf6 gf6Var11 = new gf6();
                            eVar2.presentFragment(gf6Var11);
                            gf6Var11.c0(360928);
                            gf6Var11.b0(128);
                            break;
                    }
                }
            });
        } else {
            i19Var17 = null;
        }
        if (F(currentAccount, 6)) {
            final byte b95 = 11;
            i19Var18 = new i19(810, hi6.L0(2131746631), hi6.L0(2131743787), R.drawable.msg_settings_premium, new Runnable() { // from class: d19
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b95;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            rt8 rt8Var = new rt8(eVar2, 0, false);
                            rt8Var.A0();
                            eVar2.showDialog(rt8Var);
                            break;
                        case 1:
                            rt8 rt8Var2 = new rt8(eVar2, 11, false);
                            rt8Var2.A0();
                            eVar2.showDialog(rt8Var2);
                            break;
                        case 2:
                            rt8 rt8Var3 = new rt8(eVar2, 1, false);
                            rt8Var3.A0();
                            eVar2.showDialog(rt8Var3);
                            break;
                        case 3:
                            rt8 rt8Var4 = new rt8(eVar2, 2, false);
                            rt8Var4.A0();
                            eVar2.showDialog(rt8Var4);
                            break;
                        case 4:
                            rt8 rt8Var5 = new rt8(eVar2, 8, false);
                            rt8Var5.A0();
                            eVar2.showDialog(rt8Var5);
                            break;
                        case 5:
                            rt8 rt8Var6 = new rt8(eVar2, 3, false);
                            rt8Var6.A0();
                            eVar2.showDialog(rt8Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            rt8 rt8Var7 = new rt8(eVar2, 4, false);
                            rt8Var7.A0();
                            eVar2.showDialog(rt8Var7);
                            break;
                        case 8:
                            rt8 rt8Var8 = new rt8(eVar2, 5, false);
                            rt8Var8.A0();
                            eVar2.showDialog(rt8Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            rt8 rt8Var9 = new rt8(eVar2, 9, false);
                            rt8Var9.A0();
                            eVar2.showDialog(rt8Var9);
                            break;
                        case 11:
                            rt8 rt8Var10 = new rt8(eVar2, 6, false);
                            rt8Var10.A0();
                            eVar2.showDialog(rt8Var10);
                            break;
                        case 12:
                            rt8 rt8Var11 = new rt8(eVar2, 7, false);
                            rt8Var11.A0();
                            eVar2.showDialog(rt8Var11);
                            break;
                        case 13:
                            rt8 rt8Var12 = new rt8(eVar2, 10, false);
                            rt8Var12.A0();
                            eVar2.showDialog(rt8Var12);
                            break;
                        case 14:
                            rt8 rt8Var13 = new rt8(eVar2, 12, false);
                            rt8Var13.A0();
                            eVar2.showDialog(rt8Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new gf6());
                            break;
                        case 16:
                            gf6 gf6Var = new gf6();
                            eVar2.presentFragment(gf6Var);
                            gf6Var.b0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            break;
                        case 18:
                            gf6 gf6Var2 = new gf6();
                            eVar2.presentFragment(gf6Var2);
                            gf6Var2.c0(3);
                            gf6Var2.b0(1);
                            break;
                        case 19:
                            gf6 gf6Var3 = new gf6();
                            eVar2.presentFragment(gf6Var3);
                            gf6Var3.c0(3);
                            gf6Var3.b0(2);
                            break;
                        case 20:
                            gf6 gf6Var4 = new gf6();
                            eVar2.presentFragment(gf6Var4);
                            gf6Var4.b0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            gf6 gf6Var5 = new gf6();
                            eVar2.presentFragment(gf6Var5);
                            gf6Var5.c0(28700);
                            gf6Var5.b0(16388);
                            break;
                        case 23:
                            gf6 gf6Var6 = new gf6();
                            eVar2.presentFragment(gf6Var6);
                            gf6Var6.c0(28700);
                            gf6Var6.b0(8200);
                            break;
                        case 24:
                            gf6 gf6Var7 = new gf6();
                            eVar2.presentFragment(gf6Var7);
                            gf6Var7.c0(28700);
                            gf6Var7.b0(4112);
                            break;
                        case 25:
                            gf6 gf6Var8 = new gf6();
                            eVar2.presentFragment(gf6Var8);
                            gf6Var8.b0(360928);
                            break;
                        case 26:
                            gf6 gf6Var9 = new gf6();
                            eVar2.presentFragment(gf6Var9);
                            gf6Var9.c0(360928);
                            gf6Var9.b0(32);
                            break;
                        case 27:
                            gf6 gf6Var10 = new gf6();
                            eVar2.presentFragment(gf6Var10);
                            gf6Var10.c0(360928);
                            gf6Var10.b0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            break;
                        default:
                            gf6 gf6Var11 = new gf6();
                            eVar2.presentFragment(gf6Var11);
                            gf6Var11.c0(360928);
                            gf6Var11.b0(128);
                            break;
                    }
                }
            });
        } else {
            i19Var18 = null;
        }
        if (F(currentAccount, 7)) {
            final byte b96 = 12;
            i19Var19 = new i19(811, hi6.L0(2131746666), hi6.L0(2131743787), R.drawable.msg_settings_premium, new Runnable() { // from class: d19
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b96;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            rt8 rt8Var = new rt8(eVar2, 0, false);
                            rt8Var.A0();
                            eVar2.showDialog(rt8Var);
                            break;
                        case 1:
                            rt8 rt8Var2 = new rt8(eVar2, 11, false);
                            rt8Var2.A0();
                            eVar2.showDialog(rt8Var2);
                            break;
                        case 2:
                            rt8 rt8Var3 = new rt8(eVar2, 1, false);
                            rt8Var3.A0();
                            eVar2.showDialog(rt8Var3);
                            break;
                        case 3:
                            rt8 rt8Var4 = new rt8(eVar2, 2, false);
                            rt8Var4.A0();
                            eVar2.showDialog(rt8Var4);
                            break;
                        case 4:
                            rt8 rt8Var5 = new rt8(eVar2, 8, false);
                            rt8Var5.A0();
                            eVar2.showDialog(rt8Var5);
                            break;
                        case 5:
                            rt8 rt8Var6 = new rt8(eVar2, 3, false);
                            rt8Var6.A0();
                            eVar2.showDialog(rt8Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            rt8 rt8Var7 = new rt8(eVar2, 4, false);
                            rt8Var7.A0();
                            eVar2.showDialog(rt8Var7);
                            break;
                        case 8:
                            rt8 rt8Var8 = new rt8(eVar2, 5, false);
                            rt8Var8.A0();
                            eVar2.showDialog(rt8Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            rt8 rt8Var9 = new rt8(eVar2, 9, false);
                            rt8Var9.A0();
                            eVar2.showDialog(rt8Var9);
                            break;
                        case 11:
                            rt8 rt8Var10 = new rt8(eVar2, 6, false);
                            rt8Var10.A0();
                            eVar2.showDialog(rt8Var10);
                            break;
                        case 12:
                            rt8 rt8Var11 = new rt8(eVar2, 7, false);
                            rt8Var11.A0();
                            eVar2.showDialog(rt8Var11);
                            break;
                        case 13:
                            rt8 rt8Var12 = new rt8(eVar2, 10, false);
                            rt8Var12.A0();
                            eVar2.showDialog(rt8Var12);
                            break;
                        case 14:
                            rt8 rt8Var13 = new rt8(eVar2, 12, false);
                            rt8Var13.A0();
                            eVar2.showDialog(rt8Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new gf6());
                            break;
                        case 16:
                            gf6 gf6Var = new gf6();
                            eVar2.presentFragment(gf6Var);
                            gf6Var.b0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            break;
                        case 18:
                            gf6 gf6Var2 = new gf6();
                            eVar2.presentFragment(gf6Var2);
                            gf6Var2.c0(3);
                            gf6Var2.b0(1);
                            break;
                        case 19:
                            gf6 gf6Var3 = new gf6();
                            eVar2.presentFragment(gf6Var3);
                            gf6Var3.c0(3);
                            gf6Var3.b0(2);
                            break;
                        case 20:
                            gf6 gf6Var4 = new gf6();
                            eVar2.presentFragment(gf6Var4);
                            gf6Var4.b0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            gf6 gf6Var5 = new gf6();
                            eVar2.presentFragment(gf6Var5);
                            gf6Var5.c0(28700);
                            gf6Var5.b0(16388);
                            break;
                        case 23:
                            gf6 gf6Var6 = new gf6();
                            eVar2.presentFragment(gf6Var6);
                            gf6Var6.c0(28700);
                            gf6Var6.b0(8200);
                            break;
                        case 24:
                            gf6 gf6Var7 = new gf6();
                            eVar2.presentFragment(gf6Var7);
                            gf6Var7.c0(28700);
                            gf6Var7.b0(4112);
                            break;
                        case 25:
                            gf6 gf6Var8 = new gf6();
                            eVar2.presentFragment(gf6Var8);
                            gf6Var8.b0(360928);
                            break;
                        case 26:
                            gf6 gf6Var9 = new gf6();
                            eVar2.presentFragment(gf6Var9);
                            gf6Var9.c0(360928);
                            gf6Var9.b0(32);
                            break;
                        case 27:
                            gf6 gf6Var10 = new gf6();
                            eVar2.presentFragment(gf6Var10);
                            gf6Var10.c0(360928);
                            gf6Var10.b0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            break;
                        default:
                            gf6 gf6Var11 = new gf6();
                            eVar2.presentFragment(gf6Var11);
                            gf6Var11.c0(360928);
                            gf6Var11.b0(128);
                            break;
                    }
                }
            });
        } else {
            i19Var19 = null;
        }
        if (F(currentAccount, 10)) {
            final byte b97 = 13;
            i19Var20 = new i19(812, hi6.L0(2131746664), hi6.L0(2131743787), R.drawable.msg_settings_premium, new Runnable() { // from class: d19
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b97;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            rt8 rt8Var = new rt8(eVar2, 0, false);
                            rt8Var.A0();
                            eVar2.showDialog(rt8Var);
                            break;
                        case 1:
                            rt8 rt8Var2 = new rt8(eVar2, 11, false);
                            rt8Var2.A0();
                            eVar2.showDialog(rt8Var2);
                            break;
                        case 2:
                            rt8 rt8Var3 = new rt8(eVar2, 1, false);
                            rt8Var3.A0();
                            eVar2.showDialog(rt8Var3);
                            break;
                        case 3:
                            rt8 rt8Var4 = new rt8(eVar2, 2, false);
                            rt8Var4.A0();
                            eVar2.showDialog(rt8Var4);
                            break;
                        case 4:
                            rt8 rt8Var5 = new rt8(eVar2, 8, false);
                            rt8Var5.A0();
                            eVar2.showDialog(rt8Var5);
                            break;
                        case 5:
                            rt8 rt8Var6 = new rt8(eVar2, 3, false);
                            rt8Var6.A0();
                            eVar2.showDialog(rt8Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            rt8 rt8Var7 = new rt8(eVar2, 4, false);
                            rt8Var7.A0();
                            eVar2.showDialog(rt8Var7);
                            break;
                        case 8:
                            rt8 rt8Var8 = new rt8(eVar2, 5, false);
                            rt8Var8.A0();
                            eVar2.showDialog(rt8Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            rt8 rt8Var9 = new rt8(eVar2, 9, false);
                            rt8Var9.A0();
                            eVar2.showDialog(rt8Var9);
                            break;
                        case 11:
                            rt8 rt8Var10 = new rt8(eVar2, 6, false);
                            rt8Var10.A0();
                            eVar2.showDialog(rt8Var10);
                            break;
                        case 12:
                            rt8 rt8Var11 = new rt8(eVar2, 7, false);
                            rt8Var11.A0();
                            eVar2.showDialog(rt8Var11);
                            break;
                        case 13:
                            rt8 rt8Var12 = new rt8(eVar2, 10, false);
                            rt8Var12.A0();
                            eVar2.showDialog(rt8Var12);
                            break;
                        case 14:
                            rt8 rt8Var13 = new rt8(eVar2, 12, false);
                            rt8Var13.A0();
                            eVar2.showDialog(rt8Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new gf6());
                            break;
                        case 16:
                            gf6 gf6Var = new gf6();
                            eVar2.presentFragment(gf6Var);
                            gf6Var.b0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            break;
                        case 18:
                            gf6 gf6Var2 = new gf6();
                            eVar2.presentFragment(gf6Var2);
                            gf6Var2.c0(3);
                            gf6Var2.b0(1);
                            break;
                        case 19:
                            gf6 gf6Var3 = new gf6();
                            eVar2.presentFragment(gf6Var3);
                            gf6Var3.c0(3);
                            gf6Var3.b0(2);
                            break;
                        case 20:
                            gf6 gf6Var4 = new gf6();
                            eVar2.presentFragment(gf6Var4);
                            gf6Var4.b0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            gf6 gf6Var5 = new gf6();
                            eVar2.presentFragment(gf6Var5);
                            gf6Var5.c0(28700);
                            gf6Var5.b0(16388);
                            break;
                        case 23:
                            gf6 gf6Var6 = new gf6();
                            eVar2.presentFragment(gf6Var6);
                            gf6Var6.c0(28700);
                            gf6Var6.b0(8200);
                            break;
                        case 24:
                            gf6 gf6Var7 = new gf6();
                            eVar2.presentFragment(gf6Var7);
                            gf6Var7.c0(28700);
                            gf6Var7.b0(4112);
                            break;
                        case 25:
                            gf6 gf6Var8 = new gf6();
                            eVar2.presentFragment(gf6Var8);
                            gf6Var8.b0(360928);
                            break;
                        case 26:
                            gf6 gf6Var9 = new gf6();
                            eVar2.presentFragment(gf6Var9);
                            gf6Var9.c0(360928);
                            gf6Var9.b0(32);
                            break;
                        case 27:
                            gf6 gf6Var10 = new gf6();
                            eVar2.presentFragment(gf6Var10);
                            gf6Var10.c0(360928);
                            gf6Var10.b0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            break;
                        default:
                            gf6 gf6Var11 = new gf6();
                            eVar2.presentFragment(gf6Var11);
                            gf6Var11.c0(360928);
                            gf6Var11.b0(128);
                            break;
                    }
                }
            });
        } else {
            i19Var20 = null;
        }
        if (F(currentAccount, 12)) {
            final byte b98 = 14;
            i19Var21 = new i19(813, hi6.L0(2131746648), hi6.L0(2131743787), R.drawable.msg_settings_premium, new Runnable() { // from class: d19
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b98;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            rt8 rt8Var = new rt8(eVar2, 0, false);
                            rt8Var.A0();
                            eVar2.showDialog(rt8Var);
                            break;
                        case 1:
                            rt8 rt8Var2 = new rt8(eVar2, 11, false);
                            rt8Var2.A0();
                            eVar2.showDialog(rt8Var2);
                            break;
                        case 2:
                            rt8 rt8Var3 = new rt8(eVar2, 1, false);
                            rt8Var3.A0();
                            eVar2.showDialog(rt8Var3);
                            break;
                        case 3:
                            rt8 rt8Var4 = new rt8(eVar2, 2, false);
                            rt8Var4.A0();
                            eVar2.showDialog(rt8Var4);
                            break;
                        case 4:
                            rt8 rt8Var5 = new rt8(eVar2, 8, false);
                            rt8Var5.A0();
                            eVar2.showDialog(rt8Var5);
                            break;
                        case 5:
                            rt8 rt8Var6 = new rt8(eVar2, 3, false);
                            rt8Var6.A0();
                            eVar2.showDialog(rt8Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            rt8 rt8Var7 = new rt8(eVar2, 4, false);
                            rt8Var7.A0();
                            eVar2.showDialog(rt8Var7);
                            break;
                        case 8:
                            rt8 rt8Var8 = new rt8(eVar2, 5, false);
                            rt8Var8.A0();
                            eVar2.showDialog(rt8Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            rt8 rt8Var9 = new rt8(eVar2, 9, false);
                            rt8Var9.A0();
                            eVar2.showDialog(rt8Var9);
                            break;
                        case 11:
                            rt8 rt8Var10 = new rt8(eVar2, 6, false);
                            rt8Var10.A0();
                            eVar2.showDialog(rt8Var10);
                            break;
                        case 12:
                            rt8 rt8Var11 = new rt8(eVar2, 7, false);
                            rt8Var11.A0();
                            eVar2.showDialog(rt8Var11);
                            break;
                        case 13:
                            rt8 rt8Var12 = new rt8(eVar2, 10, false);
                            rt8Var12.A0();
                            eVar2.showDialog(rt8Var12);
                            break;
                        case 14:
                            rt8 rt8Var13 = new rt8(eVar2, 12, false);
                            rt8Var13.A0();
                            eVar2.showDialog(rt8Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new gf6());
                            break;
                        case 16:
                            gf6 gf6Var = new gf6();
                            eVar2.presentFragment(gf6Var);
                            gf6Var.b0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            break;
                        case 18:
                            gf6 gf6Var2 = new gf6();
                            eVar2.presentFragment(gf6Var2);
                            gf6Var2.c0(3);
                            gf6Var2.b0(1);
                            break;
                        case 19:
                            gf6 gf6Var3 = new gf6();
                            eVar2.presentFragment(gf6Var3);
                            gf6Var3.c0(3);
                            gf6Var3.b0(2);
                            break;
                        case 20:
                            gf6 gf6Var4 = new gf6();
                            eVar2.presentFragment(gf6Var4);
                            gf6Var4.b0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            gf6 gf6Var5 = new gf6();
                            eVar2.presentFragment(gf6Var5);
                            gf6Var5.c0(28700);
                            gf6Var5.b0(16388);
                            break;
                        case 23:
                            gf6 gf6Var6 = new gf6();
                            eVar2.presentFragment(gf6Var6);
                            gf6Var6.c0(28700);
                            gf6Var6.b0(8200);
                            break;
                        case 24:
                            gf6 gf6Var7 = new gf6();
                            eVar2.presentFragment(gf6Var7);
                            gf6Var7.c0(28700);
                            gf6Var7.b0(4112);
                            break;
                        case 25:
                            gf6 gf6Var8 = new gf6();
                            eVar2.presentFragment(gf6Var8);
                            gf6Var8.b0(360928);
                            break;
                        case 26:
                            gf6 gf6Var9 = new gf6();
                            eVar2.presentFragment(gf6Var9);
                            gf6Var9.c0(360928);
                            gf6Var9.b0(32);
                            break;
                        case 27:
                            gf6 gf6Var10 = new gf6();
                            eVar2.presentFragment(gf6Var10);
                            gf6Var10.c0(360928);
                            gf6Var10.b0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            break;
                        default:
                            gf6 gf6Var11 = new gf6();
                            eVar2.presentFragment(gf6Var11);
                            gf6Var11.c0(360928);
                            gf6Var11.b0(128);
                            break;
                    }
                }
            });
        } else {
            i19Var21 = null;
        }
        final byte b99 = 15;
        i19 i19Var134 = new i19(900, hi6.L0(2131746710), null, R.drawable.msg2_battery, new Runnable() { // from class: d19
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b99;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        rt8 rt8Var = new rt8(eVar2, 0, false);
                        rt8Var.A0();
                        eVar2.showDialog(rt8Var);
                        break;
                    case 1:
                        rt8 rt8Var2 = new rt8(eVar2, 11, false);
                        rt8Var2.A0();
                        eVar2.showDialog(rt8Var2);
                        break;
                    case 2:
                        rt8 rt8Var3 = new rt8(eVar2, 1, false);
                        rt8Var3.A0();
                        eVar2.showDialog(rt8Var3);
                        break;
                    case 3:
                        rt8 rt8Var4 = new rt8(eVar2, 2, false);
                        rt8Var4.A0();
                        eVar2.showDialog(rt8Var4);
                        break;
                    case 4:
                        rt8 rt8Var5 = new rt8(eVar2, 8, false);
                        rt8Var5.A0();
                        eVar2.showDialog(rt8Var5);
                        break;
                    case 5:
                        rt8 rt8Var6 = new rt8(eVar2, 3, false);
                        rt8Var6.A0();
                        eVar2.showDialog(rt8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        rt8 rt8Var7 = new rt8(eVar2, 4, false);
                        rt8Var7.A0();
                        eVar2.showDialog(rt8Var7);
                        break;
                    case 8:
                        rt8 rt8Var8 = new rt8(eVar2, 5, false);
                        rt8Var8.A0();
                        eVar2.showDialog(rt8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        rt8 rt8Var9 = new rt8(eVar2, 9, false);
                        rt8Var9.A0();
                        eVar2.showDialog(rt8Var9);
                        break;
                    case 11:
                        rt8 rt8Var10 = new rt8(eVar2, 6, false);
                        rt8Var10.A0();
                        eVar2.showDialog(rt8Var10);
                        break;
                    case 12:
                        rt8 rt8Var11 = new rt8(eVar2, 7, false);
                        rt8Var11.A0();
                        eVar2.showDialog(rt8Var11);
                        break;
                    case 13:
                        rt8 rt8Var12 = new rt8(eVar2, 10, false);
                        rt8Var12.A0();
                        eVar2.showDialog(rt8Var12);
                        break;
                    case 14:
                        rt8 rt8Var13 = new rt8(eVar2, 12, false);
                        rt8Var13.A0();
                        eVar2.showDialog(rt8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new gf6());
                        break;
                    case 16:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.b0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        break;
                    case 18:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(3);
                        gf6Var2.b0(1);
                        break;
                    case 19:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.c0(3);
                        gf6Var3.b0(2);
                        break;
                    case 20:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.c0(28700);
                        gf6Var5.b0(16388);
                        break;
                    case 23:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        gf6Var6.c0(28700);
                        gf6Var6.b0(8200);
                        break;
                    case 24:
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(28700);
                        gf6Var7.b0(4112);
                        break;
                    case 25:
                        gf6 gf6Var8 = new gf6();
                        eVar2.presentFragment(gf6Var8);
                        gf6Var8.b0(360928);
                        break;
                    case 26:
                        gf6 gf6Var9 = new gf6();
                        eVar2.presentFragment(gf6Var9);
                        gf6Var9.c0(360928);
                        gf6Var9.b0(32);
                        break;
                    case 27:
                        gf6 gf6Var10 = new gf6();
                        eVar2.presentFragment(gf6Var10);
                        gf6Var10.c0(360928);
                        gf6Var10.b0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        break;
                    default:
                        gf6 gf6Var11 = new gf6();
                        eVar2.presentFragment(gf6Var11);
                        gf6Var11.c0(360928);
                        gf6Var11.b0(128);
                        break;
                }
            }
        });
        i19Var134.h = "tg://settings/power-saving";
        final byte b100 = 16;
        i19 i19Var135 = new i19(901, hi6.L0(2131748568), hi6.L0(2131746710), R.drawable.msg2_battery, new Runnable() { // from class: d19
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b100;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        rt8 rt8Var = new rt8(eVar2, 0, false);
                        rt8Var.A0();
                        eVar2.showDialog(rt8Var);
                        break;
                    case 1:
                        rt8 rt8Var2 = new rt8(eVar2, 11, false);
                        rt8Var2.A0();
                        eVar2.showDialog(rt8Var2);
                        break;
                    case 2:
                        rt8 rt8Var3 = new rt8(eVar2, 1, false);
                        rt8Var3.A0();
                        eVar2.showDialog(rt8Var3);
                        break;
                    case 3:
                        rt8 rt8Var4 = new rt8(eVar2, 2, false);
                        rt8Var4.A0();
                        eVar2.showDialog(rt8Var4);
                        break;
                    case 4:
                        rt8 rt8Var5 = new rt8(eVar2, 8, false);
                        rt8Var5.A0();
                        eVar2.showDialog(rt8Var5);
                        break;
                    case 5:
                        rt8 rt8Var6 = new rt8(eVar2, 3, false);
                        rt8Var6.A0();
                        eVar2.showDialog(rt8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        rt8 rt8Var7 = new rt8(eVar2, 4, false);
                        rt8Var7.A0();
                        eVar2.showDialog(rt8Var7);
                        break;
                    case 8:
                        rt8 rt8Var8 = new rt8(eVar2, 5, false);
                        rt8Var8.A0();
                        eVar2.showDialog(rt8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        rt8 rt8Var9 = new rt8(eVar2, 9, false);
                        rt8Var9.A0();
                        eVar2.showDialog(rt8Var9);
                        break;
                    case 11:
                        rt8 rt8Var10 = new rt8(eVar2, 6, false);
                        rt8Var10.A0();
                        eVar2.showDialog(rt8Var10);
                        break;
                    case 12:
                        rt8 rt8Var11 = new rt8(eVar2, 7, false);
                        rt8Var11.A0();
                        eVar2.showDialog(rt8Var11);
                        break;
                    case 13:
                        rt8 rt8Var12 = new rt8(eVar2, 10, false);
                        rt8Var12.A0();
                        eVar2.showDialog(rt8Var12);
                        break;
                    case 14:
                        rt8 rt8Var13 = new rt8(eVar2, 12, false);
                        rt8Var13.A0();
                        eVar2.showDialog(rt8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new gf6());
                        break;
                    case 16:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.b0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        break;
                    case 18:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(3);
                        gf6Var2.b0(1);
                        break;
                    case 19:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.c0(3);
                        gf6Var3.b0(2);
                        break;
                    case 20:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.c0(28700);
                        gf6Var5.b0(16388);
                        break;
                    case 23:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        gf6Var6.c0(28700);
                        gf6Var6.b0(8200);
                        break;
                    case 24:
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(28700);
                        gf6Var7.b0(4112);
                        break;
                    case 25:
                        gf6 gf6Var8 = new gf6();
                        eVar2.presentFragment(gf6Var8);
                        gf6Var8.b0(360928);
                        break;
                    case 26:
                        gf6 gf6Var9 = new gf6();
                        eVar2.presentFragment(gf6Var9);
                        gf6Var9.c0(360928);
                        gf6Var9.b0(32);
                        break;
                    case 27:
                        gf6 gf6Var10 = new gf6();
                        eVar2.presentFragment(gf6Var10);
                        gf6Var10.c0(360928);
                        gf6Var10.b0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        break;
                    default:
                        gf6 gf6Var11 = new gf6();
                        eVar2.presentFragment(gf6Var11);
                        gf6Var11.c0(360928);
                        gf6Var11.b0(128);
                        break;
                }
            }
        });
        i19Var135.h = "tg://settings/power-saving/stickers";
        final byte b101 = 18;
        i19 i19Var136 = new i19(902, hi6.L0(2131748580), null, hi6.L0(2131746710), hi6.L0(2131748568), R.drawable.msg2_battery, new Runnable() { // from class: d19
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b101;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        rt8 rt8Var = new rt8(eVar2, 0, false);
                        rt8Var.A0();
                        eVar2.showDialog(rt8Var);
                        break;
                    case 1:
                        rt8 rt8Var2 = new rt8(eVar2, 11, false);
                        rt8Var2.A0();
                        eVar2.showDialog(rt8Var2);
                        break;
                    case 2:
                        rt8 rt8Var3 = new rt8(eVar2, 1, false);
                        rt8Var3.A0();
                        eVar2.showDialog(rt8Var3);
                        break;
                    case 3:
                        rt8 rt8Var4 = new rt8(eVar2, 2, false);
                        rt8Var4.A0();
                        eVar2.showDialog(rt8Var4);
                        break;
                    case 4:
                        rt8 rt8Var5 = new rt8(eVar2, 8, false);
                        rt8Var5.A0();
                        eVar2.showDialog(rt8Var5);
                        break;
                    case 5:
                        rt8 rt8Var6 = new rt8(eVar2, 3, false);
                        rt8Var6.A0();
                        eVar2.showDialog(rt8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        rt8 rt8Var7 = new rt8(eVar2, 4, false);
                        rt8Var7.A0();
                        eVar2.showDialog(rt8Var7);
                        break;
                    case 8:
                        rt8 rt8Var8 = new rt8(eVar2, 5, false);
                        rt8Var8.A0();
                        eVar2.showDialog(rt8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        rt8 rt8Var9 = new rt8(eVar2, 9, false);
                        rt8Var9.A0();
                        eVar2.showDialog(rt8Var9);
                        break;
                    case 11:
                        rt8 rt8Var10 = new rt8(eVar2, 6, false);
                        rt8Var10.A0();
                        eVar2.showDialog(rt8Var10);
                        break;
                    case 12:
                        rt8 rt8Var11 = new rt8(eVar2, 7, false);
                        rt8Var11.A0();
                        eVar2.showDialog(rt8Var11);
                        break;
                    case 13:
                        rt8 rt8Var12 = new rt8(eVar2, 10, false);
                        rt8Var12.A0();
                        eVar2.showDialog(rt8Var12);
                        break;
                    case 14:
                        rt8 rt8Var13 = new rt8(eVar2, 12, false);
                        rt8Var13.A0();
                        eVar2.showDialog(rt8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new gf6());
                        break;
                    case 16:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.b0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        break;
                    case 18:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(3);
                        gf6Var2.b0(1);
                        break;
                    case 19:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.c0(3);
                        gf6Var3.b0(2);
                        break;
                    case 20:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.c0(28700);
                        gf6Var5.b0(16388);
                        break;
                    case 23:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        gf6Var6.c0(28700);
                        gf6Var6.b0(8200);
                        break;
                    case 24:
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(28700);
                        gf6Var7.b0(4112);
                        break;
                    case 25:
                        gf6 gf6Var8 = new gf6();
                        eVar2.presentFragment(gf6Var8);
                        gf6Var8.b0(360928);
                        break;
                    case 26:
                        gf6 gf6Var9 = new gf6();
                        eVar2.presentFragment(gf6Var9);
                        gf6Var9.c0(360928);
                        gf6Var9.b0(32);
                        break;
                    case 27:
                        gf6 gf6Var10 = new gf6();
                        eVar2.presentFragment(gf6Var10);
                        gf6Var10.c0(360928);
                        gf6Var10.b0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        break;
                    default:
                        gf6 gf6Var11 = new gf6();
                        eVar2.presentFragment(gf6Var11);
                        gf6Var11.c0(360928);
                        gf6Var11.b0(128);
                        break;
                }
            }
        });
        final byte b102 = 19;
        i19 i19Var137 = new i19(903, hi6.L0(2131748582), null, hi6.L0(2131746710), hi6.L0(2131748568), R.drawable.msg2_battery, new Runnable() { // from class: d19
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b102;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        rt8 rt8Var = new rt8(eVar2, 0, false);
                        rt8Var.A0();
                        eVar2.showDialog(rt8Var);
                        break;
                    case 1:
                        rt8 rt8Var2 = new rt8(eVar2, 11, false);
                        rt8Var2.A0();
                        eVar2.showDialog(rt8Var2);
                        break;
                    case 2:
                        rt8 rt8Var3 = new rt8(eVar2, 1, false);
                        rt8Var3.A0();
                        eVar2.showDialog(rt8Var3);
                        break;
                    case 3:
                        rt8 rt8Var4 = new rt8(eVar2, 2, false);
                        rt8Var4.A0();
                        eVar2.showDialog(rt8Var4);
                        break;
                    case 4:
                        rt8 rt8Var5 = new rt8(eVar2, 8, false);
                        rt8Var5.A0();
                        eVar2.showDialog(rt8Var5);
                        break;
                    case 5:
                        rt8 rt8Var6 = new rt8(eVar2, 3, false);
                        rt8Var6.A0();
                        eVar2.showDialog(rt8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        rt8 rt8Var7 = new rt8(eVar2, 4, false);
                        rt8Var7.A0();
                        eVar2.showDialog(rt8Var7);
                        break;
                    case 8:
                        rt8 rt8Var8 = new rt8(eVar2, 5, false);
                        rt8Var8.A0();
                        eVar2.showDialog(rt8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        rt8 rt8Var9 = new rt8(eVar2, 9, false);
                        rt8Var9.A0();
                        eVar2.showDialog(rt8Var9);
                        break;
                    case 11:
                        rt8 rt8Var10 = new rt8(eVar2, 6, false);
                        rt8Var10.A0();
                        eVar2.showDialog(rt8Var10);
                        break;
                    case 12:
                        rt8 rt8Var11 = new rt8(eVar2, 7, false);
                        rt8Var11.A0();
                        eVar2.showDialog(rt8Var11);
                        break;
                    case 13:
                        rt8 rt8Var12 = new rt8(eVar2, 10, false);
                        rt8Var12.A0();
                        eVar2.showDialog(rt8Var12);
                        break;
                    case 14:
                        rt8 rt8Var13 = new rt8(eVar2, 12, false);
                        rt8Var13.A0();
                        eVar2.showDialog(rt8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new gf6());
                        break;
                    case 16:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.b0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        break;
                    case 18:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(3);
                        gf6Var2.b0(1);
                        break;
                    case 19:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.c0(3);
                        gf6Var3.b0(2);
                        break;
                    case 20:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.c0(28700);
                        gf6Var5.b0(16388);
                        break;
                    case 23:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        gf6Var6.c0(28700);
                        gf6Var6.b0(8200);
                        break;
                    case 24:
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(28700);
                        gf6Var7.b0(4112);
                        break;
                    case 25:
                        gf6 gf6Var8 = new gf6();
                        eVar2.presentFragment(gf6Var8);
                        gf6Var8.b0(360928);
                        break;
                    case 26:
                        gf6 gf6Var9 = new gf6();
                        eVar2.presentFragment(gf6Var9);
                        gf6Var9.c0(360928);
                        gf6Var9.b0(32);
                        break;
                    case 27:
                        gf6 gf6Var10 = new gf6();
                        eVar2.presentFragment(gf6Var10);
                        gf6Var10.c0(360928);
                        gf6Var10.b0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        break;
                    default:
                        gf6 gf6Var11 = new gf6();
                        eVar2.presentFragment(gf6Var11);
                        gf6Var11.c0(360928);
                        gf6Var11.b0(128);
                        break;
                }
            }
        });
        final byte b103 = 20;
        i19 i19Var138 = new i19(904, hi6.L0(2131748573), hi6.L0(2131746710), R.drawable.msg2_battery, new Runnable() { // from class: d19
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b103;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        rt8 rt8Var = new rt8(eVar2, 0, false);
                        rt8Var.A0();
                        eVar2.showDialog(rt8Var);
                        break;
                    case 1:
                        rt8 rt8Var2 = new rt8(eVar2, 11, false);
                        rt8Var2.A0();
                        eVar2.showDialog(rt8Var2);
                        break;
                    case 2:
                        rt8 rt8Var3 = new rt8(eVar2, 1, false);
                        rt8Var3.A0();
                        eVar2.showDialog(rt8Var3);
                        break;
                    case 3:
                        rt8 rt8Var4 = new rt8(eVar2, 2, false);
                        rt8Var4.A0();
                        eVar2.showDialog(rt8Var4);
                        break;
                    case 4:
                        rt8 rt8Var5 = new rt8(eVar2, 8, false);
                        rt8Var5.A0();
                        eVar2.showDialog(rt8Var5);
                        break;
                    case 5:
                        rt8 rt8Var6 = new rt8(eVar2, 3, false);
                        rt8Var6.A0();
                        eVar2.showDialog(rt8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        rt8 rt8Var7 = new rt8(eVar2, 4, false);
                        rt8Var7.A0();
                        eVar2.showDialog(rt8Var7);
                        break;
                    case 8:
                        rt8 rt8Var8 = new rt8(eVar2, 5, false);
                        rt8Var8.A0();
                        eVar2.showDialog(rt8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        rt8 rt8Var9 = new rt8(eVar2, 9, false);
                        rt8Var9.A0();
                        eVar2.showDialog(rt8Var9);
                        break;
                    case 11:
                        rt8 rt8Var10 = new rt8(eVar2, 6, false);
                        rt8Var10.A0();
                        eVar2.showDialog(rt8Var10);
                        break;
                    case 12:
                        rt8 rt8Var11 = new rt8(eVar2, 7, false);
                        rt8Var11.A0();
                        eVar2.showDialog(rt8Var11);
                        break;
                    case 13:
                        rt8 rt8Var12 = new rt8(eVar2, 10, false);
                        rt8Var12.A0();
                        eVar2.showDialog(rt8Var12);
                        break;
                    case 14:
                        rt8 rt8Var13 = new rt8(eVar2, 12, false);
                        rt8Var13.A0();
                        eVar2.showDialog(rt8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new gf6());
                        break;
                    case 16:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.b0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        break;
                    case 18:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(3);
                        gf6Var2.b0(1);
                        break;
                    case 19:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.c0(3);
                        gf6Var3.b0(2);
                        break;
                    case 20:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.c0(28700);
                        gf6Var5.b0(16388);
                        break;
                    case 23:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        gf6Var6.c0(28700);
                        gf6Var6.b0(8200);
                        break;
                    case 24:
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(28700);
                        gf6Var7.b0(4112);
                        break;
                    case 25:
                        gf6 gf6Var8 = new gf6();
                        eVar2.presentFragment(gf6Var8);
                        gf6Var8.b0(360928);
                        break;
                    case 26:
                        gf6 gf6Var9 = new gf6();
                        eVar2.presentFragment(gf6Var9);
                        gf6Var9.c0(360928);
                        gf6Var9.b0(32);
                        break;
                    case 27:
                        gf6 gf6Var10 = new gf6();
                        eVar2.presentFragment(gf6Var10);
                        gf6Var10.c0(360928);
                        gf6Var10.b0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        break;
                    default:
                        gf6 gf6Var11 = new gf6();
                        eVar2.presentFragment(gf6Var11);
                        gf6Var11.c0(360928);
                        gf6Var11.b0(128);
                        break;
                }
            }
        });
        i19Var138.h = "tg://settings/power-saving/emoji";
        final byte b104 = 22;
        i19 i19Var139 = new i19(905, hi6.L0(2131748580), null, hi6.L0(2131746710), hi6.L0(2131748573), R.drawable.msg2_battery, new Runnable() { // from class: d19
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b104;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        rt8 rt8Var = new rt8(eVar2, 0, false);
                        rt8Var.A0();
                        eVar2.showDialog(rt8Var);
                        break;
                    case 1:
                        rt8 rt8Var2 = new rt8(eVar2, 11, false);
                        rt8Var2.A0();
                        eVar2.showDialog(rt8Var2);
                        break;
                    case 2:
                        rt8 rt8Var3 = new rt8(eVar2, 1, false);
                        rt8Var3.A0();
                        eVar2.showDialog(rt8Var3);
                        break;
                    case 3:
                        rt8 rt8Var4 = new rt8(eVar2, 2, false);
                        rt8Var4.A0();
                        eVar2.showDialog(rt8Var4);
                        break;
                    case 4:
                        rt8 rt8Var5 = new rt8(eVar2, 8, false);
                        rt8Var5.A0();
                        eVar2.showDialog(rt8Var5);
                        break;
                    case 5:
                        rt8 rt8Var6 = new rt8(eVar2, 3, false);
                        rt8Var6.A0();
                        eVar2.showDialog(rt8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        rt8 rt8Var7 = new rt8(eVar2, 4, false);
                        rt8Var7.A0();
                        eVar2.showDialog(rt8Var7);
                        break;
                    case 8:
                        rt8 rt8Var8 = new rt8(eVar2, 5, false);
                        rt8Var8.A0();
                        eVar2.showDialog(rt8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        rt8 rt8Var9 = new rt8(eVar2, 9, false);
                        rt8Var9.A0();
                        eVar2.showDialog(rt8Var9);
                        break;
                    case 11:
                        rt8 rt8Var10 = new rt8(eVar2, 6, false);
                        rt8Var10.A0();
                        eVar2.showDialog(rt8Var10);
                        break;
                    case 12:
                        rt8 rt8Var11 = new rt8(eVar2, 7, false);
                        rt8Var11.A0();
                        eVar2.showDialog(rt8Var11);
                        break;
                    case 13:
                        rt8 rt8Var12 = new rt8(eVar2, 10, false);
                        rt8Var12.A0();
                        eVar2.showDialog(rt8Var12);
                        break;
                    case 14:
                        rt8 rt8Var13 = new rt8(eVar2, 12, false);
                        rt8Var13.A0();
                        eVar2.showDialog(rt8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new gf6());
                        break;
                    case 16:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.b0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        break;
                    case 18:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(3);
                        gf6Var2.b0(1);
                        break;
                    case 19:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.c0(3);
                        gf6Var3.b0(2);
                        break;
                    case 20:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.c0(28700);
                        gf6Var5.b0(16388);
                        break;
                    case 23:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        gf6Var6.c0(28700);
                        gf6Var6.b0(8200);
                        break;
                    case 24:
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(28700);
                        gf6Var7.b0(4112);
                        break;
                    case 25:
                        gf6 gf6Var8 = new gf6();
                        eVar2.presentFragment(gf6Var8);
                        gf6Var8.b0(360928);
                        break;
                    case 26:
                        gf6 gf6Var9 = new gf6();
                        eVar2.presentFragment(gf6Var9);
                        gf6Var9.c0(360928);
                        gf6Var9.b0(32);
                        break;
                    case 27:
                        gf6 gf6Var10 = new gf6();
                        eVar2.presentFragment(gf6Var10);
                        gf6Var10.c0(360928);
                        gf6Var10.b0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        break;
                    default:
                        gf6 gf6Var11 = new gf6();
                        eVar2.presentFragment(gf6Var11);
                        gf6Var11.c0(360928);
                        gf6Var11.b0(128);
                        break;
                }
            }
        });
        final byte b105 = 23;
        i19 i19Var140 = new i19(906, hi6.L0(2131748579), null, hi6.L0(2131746710), hi6.L0(2131748573), R.drawable.msg2_battery, new Runnable() { // from class: d19
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b105;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        rt8 rt8Var = new rt8(eVar2, 0, false);
                        rt8Var.A0();
                        eVar2.showDialog(rt8Var);
                        break;
                    case 1:
                        rt8 rt8Var2 = new rt8(eVar2, 11, false);
                        rt8Var2.A0();
                        eVar2.showDialog(rt8Var2);
                        break;
                    case 2:
                        rt8 rt8Var3 = new rt8(eVar2, 1, false);
                        rt8Var3.A0();
                        eVar2.showDialog(rt8Var3);
                        break;
                    case 3:
                        rt8 rt8Var4 = new rt8(eVar2, 2, false);
                        rt8Var4.A0();
                        eVar2.showDialog(rt8Var4);
                        break;
                    case 4:
                        rt8 rt8Var5 = new rt8(eVar2, 8, false);
                        rt8Var5.A0();
                        eVar2.showDialog(rt8Var5);
                        break;
                    case 5:
                        rt8 rt8Var6 = new rt8(eVar2, 3, false);
                        rt8Var6.A0();
                        eVar2.showDialog(rt8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        rt8 rt8Var7 = new rt8(eVar2, 4, false);
                        rt8Var7.A0();
                        eVar2.showDialog(rt8Var7);
                        break;
                    case 8:
                        rt8 rt8Var8 = new rt8(eVar2, 5, false);
                        rt8Var8.A0();
                        eVar2.showDialog(rt8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        rt8 rt8Var9 = new rt8(eVar2, 9, false);
                        rt8Var9.A0();
                        eVar2.showDialog(rt8Var9);
                        break;
                    case 11:
                        rt8 rt8Var10 = new rt8(eVar2, 6, false);
                        rt8Var10.A0();
                        eVar2.showDialog(rt8Var10);
                        break;
                    case 12:
                        rt8 rt8Var11 = new rt8(eVar2, 7, false);
                        rt8Var11.A0();
                        eVar2.showDialog(rt8Var11);
                        break;
                    case 13:
                        rt8 rt8Var12 = new rt8(eVar2, 10, false);
                        rt8Var12.A0();
                        eVar2.showDialog(rt8Var12);
                        break;
                    case 14:
                        rt8 rt8Var13 = new rt8(eVar2, 12, false);
                        rt8Var13.A0();
                        eVar2.showDialog(rt8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new gf6());
                        break;
                    case 16:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.b0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        break;
                    case 18:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(3);
                        gf6Var2.b0(1);
                        break;
                    case 19:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.c0(3);
                        gf6Var3.b0(2);
                        break;
                    case 20:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.c0(28700);
                        gf6Var5.b0(16388);
                        break;
                    case 23:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        gf6Var6.c0(28700);
                        gf6Var6.b0(8200);
                        break;
                    case 24:
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(28700);
                        gf6Var7.b0(4112);
                        break;
                    case 25:
                        gf6 gf6Var8 = new gf6();
                        eVar2.presentFragment(gf6Var8);
                        gf6Var8.b0(360928);
                        break;
                    case 26:
                        gf6 gf6Var9 = new gf6();
                        eVar2.presentFragment(gf6Var9);
                        gf6Var9.c0(360928);
                        gf6Var9.b0(32);
                        break;
                    case 27:
                        gf6 gf6Var10 = new gf6();
                        eVar2.presentFragment(gf6Var10);
                        gf6Var10.c0(360928);
                        gf6Var10.b0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        break;
                    default:
                        gf6 gf6Var11 = new gf6();
                        eVar2.presentFragment(gf6Var11);
                        gf6Var11.c0(360928);
                        gf6Var11.b0(128);
                        break;
                }
            }
        });
        final byte b106 = 24;
        i19 i19Var141 = new i19(907, hi6.L0(2131748582), null, hi6.L0(2131746710), hi6.L0(2131748573), R.drawable.msg2_battery, new Runnable() { // from class: d19
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b106;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        rt8 rt8Var = new rt8(eVar2, 0, false);
                        rt8Var.A0();
                        eVar2.showDialog(rt8Var);
                        break;
                    case 1:
                        rt8 rt8Var2 = new rt8(eVar2, 11, false);
                        rt8Var2.A0();
                        eVar2.showDialog(rt8Var2);
                        break;
                    case 2:
                        rt8 rt8Var3 = new rt8(eVar2, 1, false);
                        rt8Var3.A0();
                        eVar2.showDialog(rt8Var3);
                        break;
                    case 3:
                        rt8 rt8Var4 = new rt8(eVar2, 2, false);
                        rt8Var4.A0();
                        eVar2.showDialog(rt8Var4);
                        break;
                    case 4:
                        rt8 rt8Var5 = new rt8(eVar2, 8, false);
                        rt8Var5.A0();
                        eVar2.showDialog(rt8Var5);
                        break;
                    case 5:
                        rt8 rt8Var6 = new rt8(eVar2, 3, false);
                        rt8Var6.A0();
                        eVar2.showDialog(rt8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        rt8 rt8Var7 = new rt8(eVar2, 4, false);
                        rt8Var7.A0();
                        eVar2.showDialog(rt8Var7);
                        break;
                    case 8:
                        rt8 rt8Var8 = new rt8(eVar2, 5, false);
                        rt8Var8.A0();
                        eVar2.showDialog(rt8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        rt8 rt8Var9 = new rt8(eVar2, 9, false);
                        rt8Var9.A0();
                        eVar2.showDialog(rt8Var9);
                        break;
                    case 11:
                        rt8 rt8Var10 = new rt8(eVar2, 6, false);
                        rt8Var10.A0();
                        eVar2.showDialog(rt8Var10);
                        break;
                    case 12:
                        rt8 rt8Var11 = new rt8(eVar2, 7, false);
                        rt8Var11.A0();
                        eVar2.showDialog(rt8Var11);
                        break;
                    case 13:
                        rt8 rt8Var12 = new rt8(eVar2, 10, false);
                        rt8Var12.A0();
                        eVar2.showDialog(rt8Var12);
                        break;
                    case 14:
                        rt8 rt8Var13 = new rt8(eVar2, 12, false);
                        rt8Var13.A0();
                        eVar2.showDialog(rt8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new gf6());
                        break;
                    case 16:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.b0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        break;
                    case 18:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(3);
                        gf6Var2.b0(1);
                        break;
                    case 19:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.c0(3);
                        gf6Var3.b0(2);
                        break;
                    case 20:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.c0(28700);
                        gf6Var5.b0(16388);
                        break;
                    case 23:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        gf6Var6.c0(28700);
                        gf6Var6.b0(8200);
                        break;
                    case 24:
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(28700);
                        gf6Var7.b0(4112);
                        break;
                    case 25:
                        gf6 gf6Var8 = new gf6();
                        eVar2.presentFragment(gf6Var8);
                        gf6Var8.b0(360928);
                        break;
                    case 26:
                        gf6 gf6Var9 = new gf6();
                        eVar2.presentFragment(gf6Var9);
                        gf6Var9.c0(360928);
                        gf6Var9.b0(32);
                        break;
                    case 27:
                        gf6 gf6Var10 = new gf6();
                        eVar2.presentFragment(gf6Var10);
                        gf6Var10.c0(360928);
                        gf6Var10.b0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        break;
                    default:
                        gf6 gf6Var11 = new gf6();
                        eVar2.presentFragment(gf6Var11);
                        gf6Var11.c0(360928);
                        gf6Var11.b0(128);
                        break;
                }
            }
        });
        final byte b107 = 25;
        i19 i19Var142 = new i19(908, hi6.L0(2131748574), hi6.L0(2131746710), R.drawable.msg2_battery, new Runnable() { // from class: d19
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b107;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        rt8 rt8Var = new rt8(eVar2, 0, false);
                        rt8Var.A0();
                        eVar2.showDialog(rt8Var);
                        break;
                    case 1:
                        rt8 rt8Var2 = new rt8(eVar2, 11, false);
                        rt8Var2.A0();
                        eVar2.showDialog(rt8Var2);
                        break;
                    case 2:
                        rt8 rt8Var3 = new rt8(eVar2, 1, false);
                        rt8Var3.A0();
                        eVar2.showDialog(rt8Var3);
                        break;
                    case 3:
                        rt8 rt8Var4 = new rt8(eVar2, 2, false);
                        rt8Var4.A0();
                        eVar2.showDialog(rt8Var4);
                        break;
                    case 4:
                        rt8 rt8Var5 = new rt8(eVar2, 8, false);
                        rt8Var5.A0();
                        eVar2.showDialog(rt8Var5);
                        break;
                    case 5:
                        rt8 rt8Var6 = new rt8(eVar2, 3, false);
                        rt8Var6.A0();
                        eVar2.showDialog(rt8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        rt8 rt8Var7 = new rt8(eVar2, 4, false);
                        rt8Var7.A0();
                        eVar2.showDialog(rt8Var7);
                        break;
                    case 8:
                        rt8 rt8Var8 = new rt8(eVar2, 5, false);
                        rt8Var8.A0();
                        eVar2.showDialog(rt8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        rt8 rt8Var9 = new rt8(eVar2, 9, false);
                        rt8Var9.A0();
                        eVar2.showDialog(rt8Var9);
                        break;
                    case 11:
                        rt8 rt8Var10 = new rt8(eVar2, 6, false);
                        rt8Var10.A0();
                        eVar2.showDialog(rt8Var10);
                        break;
                    case 12:
                        rt8 rt8Var11 = new rt8(eVar2, 7, false);
                        rt8Var11.A0();
                        eVar2.showDialog(rt8Var11);
                        break;
                    case 13:
                        rt8 rt8Var12 = new rt8(eVar2, 10, false);
                        rt8Var12.A0();
                        eVar2.showDialog(rt8Var12);
                        break;
                    case 14:
                        rt8 rt8Var13 = new rt8(eVar2, 12, false);
                        rt8Var13.A0();
                        eVar2.showDialog(rt8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new gf6());
                        break;
                    case 16:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.b0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        break;
                    case 18:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(3);
                        gf6Var2.b0(1);
                        break;
                    case 19:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.c0(3);
                        gf6Var3.b0(2);
                        break;
                    case 20:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.c0(28700);
                        gf6Var5.b0(16388);
                        break;
                    case 23:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        gf6Var6.c0(28700);
                        gf6Var6.b0(8200);
                        break;
                    case 24:
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(28700);
                        gf6Var7.b0(4112);
                        break;
                    case 25:
                        gf6 gf6Var8 = new gf6();
                        eVar2.presentFragment(gf6Var8);
                        gf6Var8.b0(360928);
                        break;
                    case 26:
                        gf6 gf6Var9 = new gf6();
                        eVar2.presentFragment(gf6Var9);
                        gf6Var9.c0(360928);
                        gf6Var9.b0(32);
                        break;
                    case 27:
                        gf6 gf6Var10 = new gf6();
                        eVar2.presentFragment(gf6Var10);
                        gf6Var10.c0(360928);
                        gf6Var10.b0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        break;
                    default:
                        gf6 gf6Var11 = new gf6();
                        eVar2.presentFragment(gf6Var11);
                        gf6Var11.c0(360928);
                        gf6Var11.b0(128);
                        break;
                }
            }
        });
        i19Var142.h = "tg://settings/power-saving/effects";
        final byte b108 = 26;
        i19 i19Var143 = new i19(909, hi6.L0(2131748577), null, hi6.L0(2131746710), hi6.L0(2131748574), R.drawable.msg2_battery, new Runnable() { // from class: d19
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b108;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        rt8 rt8Var = new rt8(eVar2, 0, false);
                        rt8Var.A0();
                        eVar2.showDialog(rt8Var);
                        break;
                    case 1:
                        rt8 rt8Var2 = new rt8(eVar2, 11, false);
                        rt8Var2.A0();
                        eVar2.showDialog(rt8Var2);
                        break;
                    case 2:
                        rt8 rt8Var3 = new rt8(eVar2, 1, false);
                        rt8Var3.A0();
                        eVar2.showDialog(rt8Var3);
                        break;
                    case 3:
                        rt8 rt8Var4 = new rt8(eVar2, 2, false);
                        rt8Var4.A0();
                        eVar2.showDialog(rt8Var4);
                        break;
                    case 4:
                        rt8 rt8Var5 = new rt8(eVar2, 8, false);
                        rt8Var5.A0();
                        eVar2.showDialog(rt8Var5);
                        break;
                    case 5:
                        rt8 rt8Var6 = new rt8(eVar2, 3, false);
                        rt8Var6.A0();
                        eVar2.showDialog(rt8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        rt8 rt8Var7 = new rt8(eVar2, 4, false);
                        rt8Var7.A0();
                        eVar2.showDialog(rt8Var7);
                        break;
                    case 8:
                        rt8 rt8Var8 = new rt8(eVar2, 5, false);
                        rt8Var8.A0();
                        eVar2.showDialog(rt8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        rt8 rt8Var9 = new rt8(eVar2, 9, false);
                        rt8Var9.A0();
                        eVar2.showDialog(rt8Var9);
                        break;
                    case 11:
                        rt8 rt8Var10 = new rt8(eVar2, 6, false);
                        rt8Var10.A0();
                        eVar2.showDialog(rt8Var10);
                        break;
                    case 12:
                        rt8 rt8Var11 = new rt8(eVar2, 7, false);
                        rt8Var11.A0();
                        eVar2.showDialog(rt8Var11);
                        break;
                    case 13:
                        rt8 rt8Var12 = new rt8(eVar2, 10, false);
                        rt8Var12.A0();
                        eVar2.showDialog(rt8Var12);
                        break;
                    case 14:
                        rt8 rt8Var13 = new rt8(eVar2, 12, false);
                        rt8Var13.A0();
                        eVar2.showDialog(rt8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new gf6());
                        break;
                    case 16:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.b0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        break;
                    case 18:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(3);
                        gf6Var2.b0(1);
                        break;
                    case 19:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.c0(3);
                        gf6Var3.b0(2);
                        break;
                    case 20:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.c0(28700);
                        gf6Var5.b0(16388);
                        break;
                    case 23:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        gf6Var6.c0(28700);
                        gf6Var6.b0(8200);
                        break;
                    case 24:
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(28700);
                        gf6Var7.b0(4112);
                        break;
                    case 25:
                        gf6 gf6Var8 = new gf6();
                        eVar2.presentFragment(gf6Var8);
                        gf6Var8.b0(360928);
                        break;
                    case 26:
                        gf6 gf6Var9 = new gf6();
                        eVar2.presentFragment(gf6Var9);
                        gf6Var9.c0(360928);
                        gf6Var9.b0(32);
                        break;
                    case 27:
                        gf6 gf6Var10 = new gf6();
                        eVar2.presentFragment(gf6Var10);
                        gf6Var10.c0(360928);
                        gf6Var10.b0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        break;
                    default:
                        gf6 gf6Var11 = new gf6();
                        eVar2.presentFragment(gf6Var11);
                        gf6Var11.c0(360928);
                        gf6Var11.b0(128);
                        break;
                }
            }
        });
        i19Var143.h = "tg://settings/power-saving/background";
        final byte b109 = 27;
        i19 i19Var144 = new i19(910, hi6.L0(2131748565), null, hi6.L0(2131746710), hi6.L0(2131748574), R.drawable.msg2_battery, new Runnable() { // from class: d19
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b109;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        rt8 rt8Var = new rt8(eVar2, 0, false);
                        rt8Var.A0();
                        eVar2.showDialog(rt8Var);
                        break;
                    case 1:
                        rt8 rt8Var2 = new rt8(eVar2, 11, false);
                        rt8Var2.A0();
                        eVar2.showDialog(rt8Var2);
                        break;
                    case 2:
                        rt8 rt8Var3 = new rt8(eVar2, 1, false);
                        rt8Var3.A0();
                        eVar2.showDialog(rt8Var3);
                        break;
                    case 3:
                        rt8 rt8Var4 = new rt8(eVar2, 2, false);
                        rt8Var4.A0();
                        eVar2.showDialog(rt8Var4);
                        break;
                    case 4:
                        rt8 rt8Var5 = new rt8(eVar2, 8, false);
                        rt8Var5.A0();
                        eVar2.showDialog(rt8Var5);
                        break;
                    case 5:
                        rt8 rt8Var6 = new rt8(eVar2, 3, false);
                        rt8Var6.A0();
                        eVar2.showDialog(rt8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        rt8 rt8Var7 = new rt8(eVar2, 4, false);
                        rt8Var7.A0();
                        eVar2.showDialog(rt8Var7);
                        break;
                    case 8:
                        rt8 rt8Var8 = new rt8(eVar2, 5, false);
                        rt8Var8.A0();
                        eVar2.showDialog(rt8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        rt8 rt8Var9 = new rt8(eVar2, 9, false);
                        rt8Var9.A0();
                        eVar2.showDialog(rt8Var9);
                        break;
                    case 11:
                        rt8 rt8Var10 = new rt8(eVar2, 6, false);
                        rt8Var10.A0();
                        eVar2.showDialog(rt8Var10);
                        break;
                    case 12:
                        rt8 rt8Var11 = new rt8(eVar2, 7, false);
                        rt8Var11.A0();
                        eVar2.showDialog(rt8Var11);
                        break;
                    case 13:
                        rt8 rt8Var12 = new rt8(eVar2, 10, false);
                        rt8Var12.A0();
                        eVar2.showDialog(rt8Var12);
                        break;
                    case 14:
                        rt8 rt8Var13 = new rt8(eVar2, 12, false);
                        rt8Var13.A0();
                        eVar2.showDialog(rt8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new gf6());
                        break;
                    case 16:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.b0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        break;
                    case 18:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(3);
                        gf6Var2.b0(1);
                        break;
                    case 19:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.c0(3);
                        gf6Var3.b0(2);
                        break;
                    case 20:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.c0(28700);
                        gf6Var5.b0(16388);
                        break;
                    case 23:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        gf6Var6.c0(28700);
                        gf6Var6.b0(8200);
                        break;
                    case 24:
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(28700);
                        gf6Var7.b0(4112);
                        break;
                    case 25:
                        gf6 gf6Var8 = new gf6();
                        eVar2.presentFragment(gf6Var8);
                        gf6Var8.b0(360928);
                        break;
                    case 26:
                        gf6 gf6Var9 = new gf6();
                        eVar2.presentFragment(gf6Var9);
                        gf6Var9.c0(360928);
                        gf6Var9.b0(32);
                        break;
                    case 27:
                        gf6 gf6Var10 = new gf6();
                        eVar2.presentFragment(gf6Var10);
                        gf6Var10.c0(360928);
                        gf6Var10.b0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        break;
                    default:
                        gf6 gf6Var11 = new gf6();
                        eVar2.presentFragment(gf6Var11);
                        gf6Var11.c0(360928);
                        gf6Var11.b0(128);
                        break;
                }
            }
        });
        final byte b110 = 29;
        i19 i19Var145 = new i19(911, hi6.L0(2131748569), null, hi6.L0(2131746710), hi6.L0(2131748574), R.drawable.msg2_battery, new Runnable() { // from class: d19
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b110;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        rt8 rt8Var = new rt8(eVar2, 0, false);
                        rt8Var.A0();
                        eVar2.showDialog(rt8Var);
                        break;
                    case 1:
                        rt8 rt8Var2 = new rt8(eVar2, 11, false);
                        rt8Var2.A0();
                        eVar2.showDialog(rt8Var2);
                        break;
                    case 2:
                        rt8 rt8Var3 = new rt8(eVar2, 1, false);
                        rt8Var3.A0();
                        eVar2.showDialog(rt8Var3);
                        break;
                    case 3:
                        rt8 rt8Var4 = new rt8(eVar2, 2, false);
                        rt8Var4.A0();
                        eVar2.showDialog(rt8Var4);
                        break;
                    case 4:
                        rt8 rt8Var5 = new rt8(eVar2, 8, false);
                        rt8Var5.A0();
                        eVar2.showDialog(rt8Var5);
                        break;
                    case 5:
                        rt8 rt8Var6 = new rt8(eVar2, 3, false);
                        rt8Var6.A0();
                        eVar2.showDialog(rt8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        rt8 rt8Var7 = new rt8(eVar2, 4, false);
                        rt8Var7.A0();
                        eVar2.showDialog(rt8Var7);
                        break;
                    case 8:
                        rt8 rt8Var8 = new rt8(eVar2, 5, false);
                        rt8Var8.A0();
                        eVar2.showDialog(rt8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        rt8 rt8Var9 = new rt8(eVar2, 9, false);
                        rt8Var9.A0();
                        eVar2.showDialog(rt8Var9);
                        break;
                    case 11:
                        rt8 rt8Var10 = new rt8(eVar2, 6, false);
                        rt8Var10.A0();
                        eVar2.showDialog(rt8Var10);
                        break;
                    case 12:
                        rt8 rt8Var11 = new rt8(eVar2, 7, false);
                        rt8Var11.A0();
                        eVar2.showDialog(rt8Var11);
                        break;
                    case 13:
                        rt8 rt8Var12 = new rt8(eVar2, 10, false);
                        rt8Var12.A0();
                        eVar2.showDialog(rt8Var12);
                        break;
                    case 14:
                        rt8 rt8Var13 = new rt8(eVar2, 12, false);
                        rt8Var13.A0();
                        eVar2.showDialog(rt8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new gf6());
                        break;
                    case 16:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.b0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        break;
                    case 18:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(3);
                        gf6Var2.b0(1);
                        break;
                    case 19:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.c0(3);
                        gf6Var3.b0(2);
                        break;
                    case 20:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.c0(28700);
                        gf6Var5.b0(16388);
                        break;
                    case 23:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        gf6Var6.c0(28700);
                        gf6Var6.b0(8200);
                        break;
                    case 24:
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(28700);
                        gf6Var7.b0(4112);
                        break;
                    case 25:
                        gf6 gf6Var8 = new gf6();
                        eVar2.presentFragment(gf6Var8);
                        gf6Var8.b0(360928);
                        break;
                    case 26:
                        gf6 gf6Var9 = new gf6();
                        eVar2.presentFragment(gf6Var9);
                        gf6Var9.c0(360928);
                        gf6Var9.b0(32);
                        break;
                    case 27:
                        gf6 gf6Var10 = new gf6();
                        eVar2.presentFragment(gf6Var10);
                        gf6Var10.c0(360928);
                        gf6Var10.b0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        break;
                    default:
                        gf6 gf6Var11 = new gf6();
                        eVar2.presentFragment(gf6Var11);
                        gf6Var11.c0(360928);
                        gf6Var11.b0(128);
                        break;
                }
            }
        });
        if (goa.e()) {
            final byte b111 = 0;
            i19Var22 = new i19(rv7.w5, hi6.L0(2131748576), null, hi6.L0(2131746710), hi6.L0(2131748574), R.drawable.msg2_battery, new Runnable() { // from class: e19
                @Override // java.lang.Runnable
                public final void run() {
                    byte b522 = b111;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b522) {
                        case 0:
                            gf6 gf6Var = new gf6();
                            eVar2.presentFragment(gf6Var);
                            gf6Var.c0(360928);
                            gf6Var.b0(256);
                            break;
                        case 1:
                            gf6 gf6Var2 = new gf6();
                            eVar2.presentFragment(gf6Var2);
                            gf6Var2.c0(360928);
                            gf6Var2.b0(32768);
                            break;
                        case 2:
                            gf6 gf6Var3 = new gf6();
                            eVar2.presentFragment(gf6Var3);
                            gf6Var3.b0(512);
                            break;
                        case 3:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 4:
                            gf6 gf6Var4 = new gf6();
                            eVar2.presentFragment(gf6Var4);
                            gf6Var4.b0(1024);
                            break;
                        case 5:
                            gf6 gf6Var5 = new gf6();
                            eVar2.presentFragment(gf6Var5);
                            gf6Var5.b0(2048);
                            break;
                        case 6:
                            gf6 gf6Var6 = new gf6();
                            eVar2.presentFragment(gf6Var6);
                            while (true) {
                                ArrayList arrayList = gf6Var6.s;
                                if (i >= arrayList.size()) {
                                    break;
                                } else if (((af6) arrayList.get(i)).f) {
                                    gf6Var6.b.j1(new qh(gf6Var6, i, (byte) 10));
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
                            eVar2.showDialog(dk.R(eVar2, null));
                            break;
                        case 12:
                            v11.u(eVar2.getParentActivity(), hi6.M0(2131743796, null));
                            break;
                        case 13:
                            v11.u(eVar2.getParentActivity(), hi6.M0(2131746425, null));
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
                            eVar2.presentFragment(PasscodeActivity.o0());
                            break;
                        case 19:
                            gf6 gf6Var7 = new gf6();
                            eVar2.presentFragment(gf6Var7);
                            gf6Var7.c0(3);
                            gf6Var7.b0(2);
                            break;
                        case 20:
                            eVar2.presentFragment(new x8(3));
                            break;
                        case 21:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            break;
                        case 22:
                            qw8 qw8Var = new qw8();
                            qw8Var.getMessagesController().F0(true);
                            eVar2.presentFragment(qw8Var);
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
            i19Var22 = null;
        }
        final byte b112 = 1;
        i19 i19Var146 = new i19(912, hi6.L0(2131748570), null, hi6.L0(2131746710), hi6.L0(2131748574), R.drawable.msg2_battery, new Runnable() { // from class: e19
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b112;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.c0(360928);
                        gf6Var.b0(256);
                        break;
                    case 1:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(360928);
                        gf6Var2.b0(32768);
                        break;
                    case 2:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.b0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(1024);
                        break;
                    case 5:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.b0(2048);
                        break;
                    case 6:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        while (true) {
                            ArrayList arrayList = gf6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((af6) arrayList.get(i)).f) {
                                gf6Var6.b.j1(new qh(gf6Var6, i, (byte) 10));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        break;
                    case 12:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131743796, null));
                        break;
                    case 13:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131746425, null));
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
                        eVar2.presentFragment(PasscodeActivity.o0());
                        break;
                    case 19:
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(3);
                        gf6Var7.b0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        qw8 qw8Var = new qw8();
                        qw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(qw8Var);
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
        i19 i19Var147 = new i19(913, hi6.L0(2131748575), hi6.L0(2131746710), R.drawable.msg2_battery, new Runnable() { // from class: e19
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b113;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.c0(360928);
                        gf6Var.b0(256);
                        break;
                    case 1:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(360928);
                        gf6Var2.b0(32768);
                        break;
                    case 2:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.b0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(1024);
                        break;
                    case 5:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.b0(2048);
                        break;
                    case 6:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        while (true) {
                            ArrayList arrayList = gf6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((af6) arrayList.get(i)).f) {
                                gf6Var6.b.j1(new qh(gf6Var6, i, (byte) 10));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        break;
                    case 12:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131743796, null));
                        break;
                    case 13:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131746425, null));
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
                        eVar2.presentFragment(PasscodeActivity.o0());
                        break;
                    case 19:
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(3);
                        gf6Var7.b0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        qw8 qw8Var = new qw8();
                        qw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(qw8Var);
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
        i19Var147.h = "tg://settings/power-saving/call-animations";
        final byte b114 = 4;
        i19 i19Var148 = new i19(rv7.q3, hi6.L0(2131748578), hi6.L0(2131746710), R.drawable.msg2_battery, new Runnable() { // from class: e19
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b114;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.c0(360928);
                        gf6Var.b0(256);
                        break;
                    case 1:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(360928);
                        gf6Var2.b0(32768);
                        break;
                    case 2:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.b0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(1024);
                        break;
                    case 5:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.b0(2048);
                        break;
                    case 6:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        while (true) {
                            ArrayList arrayList = gf6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((af6) arrayList.get(i)).f) {
                                gf6Var6.b.j1(new qh(gf6Var6, i, (byte) 10));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        break;
                    case 12:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131743796, null));
                        break;
                    case 13:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131746425, null));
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
                        eVar2.presentFragment(PasscodeActivity.o0());
                        break;
                    case 19:
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(3);
                        gf6Var7.b0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        qw8 qw8Var = new qw8();
                        qw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(qw8Var);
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
        i19Var148.h = "tg://settings/power-saving/videos";
        final byte b115 = 5;
        i19 i19Var149 = new i19(rv7.p3, hi6.L0(2131748581), hi6.L0(2131746710), R.drawable.msg2_battery, new Runnable() { // from class: e19
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b115;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.c0(360928);
                        gf6Var.b0(256);
                        break;
                    case 1:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(360928);
                        gf6Var2.b0(32768);
                        break;
                    case 2:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.b0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(1024);
                        break;
                    case 5:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.b0(2048);
                        break;
                    case 6:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        while (true) {
                            ArrayList arrayList = gf6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((af6) arrayList.get(i)).f) {
                                gf6Var6.b.j1(new qh(gf6Var6, i, (byte) 10));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        break;
                    case 12:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131743796, null));
                        break;
                    case 13:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131746425, null));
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
                        eVar2.presentFragment(PasscodeActivity.o0());
                        break;
                    case 19:
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(3);
                        gf6Var7.b0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        qw8 qw8Var = new qw8();
                        qw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(qw8Var);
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
        i19Var149.h = "tg://settings/power-saving/gifs";
        final byte b116 = 6;
        i19 i19Var150 = new i19(914, hi6.L0(2131748564), hi6.L0(2131746710), R.drawable.msg2_battery, new Runnable() { // from class: e19
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b116;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.c0(360928);
                        gf6Var.b0(256);
                        break;
                    case 1:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(360928);
                        gf6Var2.b0(32768);
                        break;
                    case 2:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.b0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(1024);
                        break;
                    case 5:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.b0(2048);
                        break;
                    case 6:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        while (true) {
                            ArrayList arrayList = gf6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((af6) arrayList.get(i)).f) {
                                gf6Var6.b.j1(new qh(gf6Var6, i, (byte) 10));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        break;
                    case 12:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131743796, null));
                        break;
                    case 13:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131746425, null));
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
                        eVar2.presentFragment(PasscodeActivity.o0());
                        break;
                    case 19:
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(3);
                        gf6Var7.b0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        qw8 qw8Var = new qw8();
                        qw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(qw8Var);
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
        i19Var150.h = "tg://settings/power-saving/transitions";
        final byte b117 = 7;
        i19 i19Var151 = new i19(400, hi6.L0(2131748775), R.drawable.msg2_language, new Runnable() { // from class: e19
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b117;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.c0(360928);
                        gf6Var.b0(256);
                        break;
                    case 1:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(360928);
                        gf6Var2.b0(32768);
                        break;
                    case 2:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.b0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(1024);
                        break;
                    case 5:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.b0(2048);
                        break;
                    case 6:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        while (true) {
                            ArrayList arrayList = gf6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((af6) arrayList.get(i)).f) {
                                gf6Var6.b.j1(new qh(gf6Var6, i, (byte) 10));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        break;
                    case 12:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131743796, null));
                        break;
                    case 13:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131746425, null));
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
                        eVar2.presentFragment(PasscodeActivity.o0());
                        break;
                    case 19:
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(3);
                        gf6Var7.b0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        qw8 qw8Var = new qw8();
                        qw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(qw8Var);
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
        i19Var151.h = "tg://settings/language";
        final byte b118 = 8;
        i19 i19Var152 = new i19(405, hi6.L0(2131744961), hi6.L0(2131748775), R.drawable.msg2_language, new Runnable() { // from class: e19
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b118;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.c0(360928);
                        gf6Var.b0(256);
                        break;
                    case 1:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(360928);
                        gf6Var2.b0(32768);
                        break;
                    case 2:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.b0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(1024);
                        break;
                    case 5:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.b0(2048);
                        break;
                    case 6:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        while (true) {
                            ArrayList arrayList = gf6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((af6) arrayList.get(i)).f) {
                                gf6Var6.b.j1(new qh(gf6Var6, i, (byte) 10));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        break;
                    case 12:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131743796, null));
                        break;
                    case 13:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131746425, null));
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
                        eVar2.presentFragment(PasscodeActivity.o0());
                        break;
                    case 19:
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(3);
                        gf6Var7.b0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        qw8 qw8Var = new qw8();
                        qw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(qw8Var);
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
        i19Var152.h = "tg://settings/language/show-button";
        if (lj7.s1(currentAccount).l4.s()) {
            final byte b119 = 10;
            i19 i19Var153 = new i19(406, hi6.L0(2131751317), hi6.L0(2131748775), R.drawable.msg2_language, new Runnable() { // from class: e19
                @Override // java.lang.Runnable
                public final void run() {
                    byte b522 = b119;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b522) {
                        case 0:
                            gf6 gf6Var = new gf6();
                            eVar2.presentFragment(gf6Var);
                            gf6Var.c0(360928);
                            gf6Var.b0(256);
                            break;
                        case 1:
                            gf6 gf6Var2 = new gf6();
                            eVar2.presentFragment(gf6Var2);
                            gf6Var2.c0(360928);
                            gf6Var2.b0(32768);
                            break;
                        case 2:
                            gf6 gf6Var3 = new gf6();
                            eVar2.presentFragment(gf6Var3);
                            gf6Var3.b0(512);
                            break;
                        case 3:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 4:
                            gf6 gf6Var4 = new gf6();
                            eVar2.presentFragment(gf6Var4);
                            gf6Var4.b0(1024);
                            break;
                        case 5:
                            gf6 gf6Var5 = new gf6();
                            eVar2.presentFragment(gf6Var5);
                            gf6Var5.b0(2048);
                            break;
                        case 6:
                            gf6 gf6Var6 = new gf6();
                            eVar2.presentFragment(gf6Var6);
                            while (true) {
                                ArrayList arrayList = gf6Var6.s;
                                if (i >= arrayList.size()) {
                                    break;
                                } else if (((af6) arrayList.get(i)).f) {
                                    gf6Var6.b.j1(new qh(gf6Var6, i, (byte) 10));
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
                            eVar2.showDialog(dk.R(eVar2, null));
                            break;
                        case 12:
                            v11.u(eVar2.getParentActivity(), hi6.M0(2131743796, null));
                            break;
                        case 13:
                            v11.u(eVar2.getParentActivity(), hi6.M0(2131746425, null));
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
                            eVar2.presentFragment(PasscodeActivity.o0());
                            break;
                        case 19:
                            gf6 gf6Var7 = new gf6();
                            eVar2.presentFragment(gf6Var7);
                            gf6Var7.c0(3);
                            gf6Var7.b0(2);
                            break;
                        case 20:
                            eVar2.presentFragment(new x8(3));
                            break;
                        case 21:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            break;
                        case 22:
                            qw8 qw8Var = new qw8();
                            qw8Var.getMessagesController().F0(true);
                            eVar2.presentFragment(qw8Var);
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
            i19Var153.h = "tg://settings/language/do-not-translate";
            i19Var43 = i19Var153;
        }
        final byte b120 = 11;
        i19 i19Var154 = new i19(402, hi6.L0(2131753971), hi6.L0(2131745113), R.drawable.msg2_help, new Runnable() { // from class: e19
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b120;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.c0(360928);
                        gf6Var.b0(256);
                        break;
                    case 1:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(360928);
                        gf6Var2.b0(32768);
                        break;
                    case 2:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.b0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(1024);
                        break;
                    case 5:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.b0(2048);
                        break;
                    case 6:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        while (true) {
                            ArrayList arrayList = gf6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((af6) arrayList.get(i)).f) {
                                gf6Var6.b.j1(new qh(gf6Var6, i, (byte) 10));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        break;
                    case 12:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131743796, null));
                        break;
                    case 13:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131746425, null));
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
                        eVar2.presentFragment(PasscodeActivity.o0());
                        break;
                    case 19:
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(3);
                        gf6Var7.b0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        qw8 qw8Var = new qw8();
                        qw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(qw8Var);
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
        i19Var154.h = "tg://settings/ask-question";
        final byte b121 = 12;
        i19 i19Var155 = new i19(403, hi6.L0(2131743798), hi6.L0(2131745113), R.drawable.msg2_help, new Runnable() { // from class: e19
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b121;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.c0(360928);
                        gf6Var.b0(256);
                        break;
                    case 1:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(360928);
                        gf6Var2.b0(32768);
                        break;
                    case 2:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.b0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(1024);
                        break;
                    case 5:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.b0(2048);
                        break;
                    case 6:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        while (true) {
                            ArrayList arrayList = gf6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((af6) arrayList.get(i)).f) {
                                gf6Var6.b.j1(new qh(gf6Var6, i, (byte) 10));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        break;
                    case 12:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131743796, null));
                        break;
                    case 13:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131746425, null));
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
                        eVar2.presentFragment(PasscodeActivity.o0());
                        break;
                    case 19:
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(3);
                        gf6Var7.b0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        qw8 qw8Var = new qw8();
                        qw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(qw8Var);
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
        i19Var155.h = "tg://settings/faq";
        final byte b122 = 13;
        i19 i19Var156 = new i19(404, hi6.L0(2131746427), hi6.L0(2131745113), R.drawable.msg2_help, new Runnable() { // from class: e19
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b122;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        gf6 gf6Var = new gf6();
                        eVar2.presentFragment(gf6Var);
                        gf6Var.c0(360928);
                        gf6Var.b0(256);
                        break;
                    case 1:
                        gf6 gf6Var2 = new gf6();
                        eVar2.presentFragment(gf6Var2);
                        gf6Var2.c0(360928);
                        gf6Var2.b0(32768);
                        break;
                    case 2:
                        gf6 gf6Var3 = new gf6();
                        eVar2.presentFragment(gf6Var3);
                        gf6Var3.b0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        gf6 gf6Var4 = new gf6();
                        eVar2.presentFragment(gf6Var4);
                        gf6Var4.b0(1024);
                        break;
                    case 5:
                        gf6 gf6Var5 = new gf6();
                        eVar2.presentFragment(gf6Var5);
                        gf6Var5.b0(2048);
                        break;
                    case 6:
                        gf6 gf6Var6 = new gf6();
                        eVar2.presentFragment(gf6Var6);
                        while (true) {
                            ArrayList arrayList = gf6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((af6) arrayList.get(i)).f) {
                                gf6Var6.b.j1(new qh(gf6Var6, i, (byte) 10));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        break;
                    case 12:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131743796, null));
                        break;
                    case 13:
                        v11.u(eVar2.getParentActivity(), hi6.M0(2131746425, null));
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
                        eVar2.presentFragment(PasscodeActivity.o0());
                        break;
                    case 19:
                        gf6 gf6Var7 = new gf6();
                        eVar2.presentFragment(gf6Var7);
                        gf6Var7.c0(3);
                        gf6Var7.b0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        qw8 qw8Var = new qw8();
                        qw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(qw8Var);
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
        i19Var156.h = "tg://settings/privacy-policy";
        return new i19[]{i19Var23, i19Var24, i19Var25, i19Var26, i19Var27, i19Var28, i19Var29, i19Var30, i19Var31, i19Var32, i19Var33, i19Var34, i19Var35, i19Var36, i19Var37, i19Var38, i19Var39, i19Var, i19Var41, i19Var42, i19Var2, i19Var44, i19Var45, i19Var46, i19Var47, i19Var48, i19Var49, i19Var50, i19Var51, i19Var52, i19Var3, i19Var4, i19Var54, i19Var55, i19Var56, i19Var57, i19Var58, i19Var59, i19Var60, i19Var61, i19Var62, i19Var63, i19Var64, i19Var65, i19Var66, i19Var67, i19Var68, i19Var69, i19Var70, i19Var71, i19Var72, i19Var73, i19Var74, i19Var75, i19Var76, i19Var77, i19Var78, i19Var79, i19Var80, i19Var81, i19Var82, i19Var83, i19Var84, i19Var85, i19Var86, i19Var87, i19Var88, i19Var89, i19Var90, i19Var91, i19Var92, i19Var93, i19Var94, i19Var95, i19Var96, i19Var97, i19Var98, i19Var99, i19Var100, i19Var101, i19Var102, i19Var103, i19Var104, i19Var105, i19Var106, i19Var107, i19Var108, i19Var109, i19Var110, i19Var111, i19Var112, i19Var113, i19Var114, i19Var115, i19Var116, i19Var117, i19Var118, i19Var119, i19Var120, i19Var121, i19Var122, i19Var6, i19Var124, i19Var7, i19Var126, i19Var8, i19Var128, i19Var129, i19Var130, i19Var131, i19Var5, i19Var9, i19Var133, i19Var10, i19Var11, i19Var12, i19Var13, i19Var14, i19Var15, i19Var16, i19Var17, i19Var18, i19Var19, i19Var20, i19Var21, i19Var134, i19Var135, i19Var136, i19Var137, i19Var138, i19Var139, i19Var140, i19Var141, i19Var142, i19Var143, i19Var144, i19Var145, i19Var22, i19Var146, i19Var147, i19Var148, i19Var149, i19Var150, i19Var151, i19Var152, i19Var43, i19Var154, i19Var155, i19Var156};
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        return eh9Var.f == 0;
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
            io4.v(1, arrayList);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Object obj2 = arrayList.get(i);
            if (obj2 instanceof i19) {
                ((i19) obj2).g = i;
            } else if (obj2 instanceof xi7) {
                ((xi7) obj2).d = i;
            }
            linkedHashSet.add(obj2.toString());
        }
        lj7.e1().edit().putStringSet("settingsSearchRecent2", linkedHashSet).commit();
    }

    public final void H() {
        int i = this.f;
        TLRPC.WebPage webPage = lj7.s1(i).l2;
        this.F = webPage;
        if (webPage != null) {
            this.d.addAll(lj7.s1(i).k2);
        }
        if (this.F != null || this.G) {
            return;
        }
        this.G = true;
        TLRPC.TL_messages_getWebPage tL_messages_getWebPage = new TLRPC.TL_messages_getWebPage();
        tL_messages_getWebPage.url = hi6.M0(2131743796, null);
        tL_messages_getWebPage.hash = 0;
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_getWebPage, new r75(this, (byte) 23));
    }

    public final void J(String str) {
        this.E = str;
        if (this.y != null) {
            Utilities.g.a(this.y);
            this.y = null;
        }
        if (!TextUtils.isEmpty(str)) {
            sr3 sr3Var = Utilities.g;
            wz8 wz8Var = new wz8((Object) this, (Object) str, (byte) 4);
            this.y = wz8Var;
            sr3Var.c(wz8Var, 300L);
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
                ((ProfileActivity) this.e).P.d.setText(hi6.M0(2131745111, null));
            } catch (Exception e) {
                bg4.g(e, true);
            }
        }
        f();
    }

    public final void K() {
        String[] strArr;
        i19 i19Var;
        HashMap hashMap = new HashMap();
        int i = 0;
        while (true) {
            i19[] i19VarArr = this.c;
            if (i >= i19VarArr.length) {
                break;
            }
            i19 i19Var2 = i19VarArr[i];
            if (i19Var2 != null) {
                hashMap.put(Integer.valueOf(i19Var2.f), this.c[i]);
            }
            i++;
        }
        Set<String> stringSet = lj7.e1().getStringSet("settingsSearchRecent2", null);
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
                        xi7 xi7Var = new xi7(readString, strArr, serializedData.readString(false));
                        xi7Var.d = readInt32;
                        arrayList.add(xi7Var);
                    } else if (readInt322 == 1 && (i19Var = (i19) hashMap.get(Integer.valueOf(serializedData.readInt32(false)))) != null && G(this.f, i19Var.f)) {
                        i19Var.g = readInt32;
                        arrayList.add(i19Var);
                    }
                } catch (Exception unused) {
                }
            }
        }
        Collections.sort(arrayList, new ns7(this, (byte) 11));
    }

    @Override // ig9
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

    @Override // ig9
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

    @Override // ig9
    public final void t(eh9 eh9Var, int i) {
        int i2 = eh9Var.f;
        View view = eh9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                ((ub5) view).setText(hi6.M0(2131745116, null));
                return;
            } else {
                if (i2 == 2) {
                    ((vl5) view).setText(hi6.M0(2131745103, null));
                    return;
                }
                return;
            }
        }
        kla klaVar = (kla) view;
        if (this.x) {
            int size = this.r.size();
            ArrayList arrayList = this.r;
            if (i >= size) {
                int i3 = zu2.i(1, i, arrayList);
                klaVar.a((CharSequence) this.n.get(this.r.size() + i3), ((xi7) this.s.get(i3)).b, true, i3 < this.r.size() - 1);
                return;
            } else {
                i19 i19Var = (i19) arrayList.get(i);
                i19 i19Var2 = i > 0 ? (i19) this.r.get(i - 1) : null;
                klaVar.b((CharSequence) this.n.get(i), i19Var.d, (i19Var2 == null || i19Var2.e != i19Var.e) ? i19Var.e : 0, i < this.r.size() - 1);
                return;
            }
        }
        ArrayList arrayList2 = this.w;
        if (!arrayList2.isEmpty()) {
            i--;
        }
        if (i >= arrayList2.size()) {
            int i4 = zu2.i(1, i, arrayList2);
            xi7 xi7Var = (xi7) this.d.get(i4);
            klaVar.a(xi7Var.a, xi7Var.b, true, i4 < arrayList2.size() - 1);
            return;
        }
        Object obj = arrayList2.get(i);
        if (obj instanceof i19) {
            i19 i19Var3 = (i19) obj;
            klaVar.a(i19Var3.a, i19Var3.d, false, i < arrayList2.size() - 1);
        } else if (obj instanceof xi7) {
            xi7 xi7Var2 = (xi7) obj;
            klaVar.a(xi7Var2.a, xi7Var2.b, true, i < arrayList2.size() - 1);
        }
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        Context context = this.h;
        View vl5Var = i != 0 ? i != 1 ? new vl5(context, 16) : new ub5(context, null) : new kla(context);
        vl5Var.setLayoutParams(new qg9(-1, -2));
        return new nf9(vl5Var);
    }
}
