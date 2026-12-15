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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public class g19 extends zf9 {
    public String E;
    public TLRPC.WebPage F;
    public boolean G;
    public f19[] c;
    public final e e;
    public final int f;
    public final Context h;
    public boolean x;
    public j09 y;
    public final ArrayList d = new ArrayList();
    public ArrayList n = new ArrayList();
    public ArrayList r = new ArrayList();
    public ArrayList s = new ArrayList();
    public final ArrayList w = new ArrayList();

    public g19(e eVar, Context context) {
        this.e = eVar;
        this.f = eVar.getCurrentAccount();
        this.h = context;
        this.c = I(eVar);
        K();
    }

    public static boolean F(int i, int i2) {
        if (!ij7.s1(i).N3() || wkc.h(i).p()) {
            return i2 == -1 || ij7.s1(i).G0.get(i2, -1) != -1;
        }
        return false;
    }

    public static boolean G(int i, int i2) {
        if (i2 < 1000 || i2 > 1009) {
            return true;
        }
        if (DictationAsr.I(i)) {
            return i2 != 1006 || DictationAsr.m();
        }
        return false;
    }

    public static f19[] I(final e eVar) {
        f19 f19Var;
        f19 f19Var2;
        f19 f19Var3;
        f19 f19Var4;
        f19 f19Var5;
        f19 f19Var6;
        f19 f19Var7;
        f19 f19Var8;
        f19 f19Var9;
        final byte b;
        f19 f19Var10;
        final byte b2;
        f19 f19Var11;
        f19 f19Var12;
        f19 f19Var13;
        f19 f19Var14;
        f19 f19Var15;
        f19 f19Var16;
        f19 f19Var17;
        f19 f19Var18;
        f19 f19Var19;
        f19 f19Var20;
        f19 f19Var21;
        f19 f19Var22;
        final int currentAccount = eVar.getCurrentAccount();
        f19 f19Var23 = new f19(500, fi6.L0(2131751223), 0, new j09(eVar, eVar.getResourceProvider(), (byte) 1));
        final byte b3 = 20;
        f19 f19Var24 = new f19(501, fi6.L0(2131752512), 0, new Runnable() { // from class: b19
            @Override // java.lang.Runnable
            public final void run() {
                byte b4 = b3;
                int i = 0;
                e eVar2 = eVar;
                switch (b4) {
                    case 0:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.c0(360928);
                        ef6Var.b0(256);
                        break;
                    case 1:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(360928);
                        ef6Var2.b0(32768);
                        break;
                    case 2:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.b0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(1024);
                        break;
                    case 5:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.b0(2048);
                        break;
                    case 6:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        while (true) {
                            ArrayList arrayList = ef6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ye6) arrayList.get(i)).f) {
                                ef6Var6.b.j1(new qh(ef6Var6, i, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131743796, null));
                        break;
                    case 13:
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131746425, null));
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
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(3);
                        ef6Var7.b0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        nw8 nw8Var = new nw8();
                        nw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(nw8Var);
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
        f19Var24.h = "tg://settings/edit/change-number";
        final byte b4 = 2;
        f19 f19Var25 = new f19(502, fi6.L0(2131754461), 0, new Runnable() { // from class: d19
            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b4;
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
                    } else if (wkc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new io6(i));
                }
            }
        });
        f19Var25.h = "tg://settings/edit/add-account";
        final byte b5 = 13;
        f19 f19Var26 = new f19(1, fi6.L0(2131747564), R.drawable.msg_notifications, new Runnable() { // from class: d19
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
                    } else if (wkc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new io6(i));
                }
            }
        });
        f19Var26.h = "tg://settings/notifications";
        final byte b6 = 25;
        f19 f19Var27 = new f19(2, fi6.L0(2131747520), fi6.L0(2131747564), R.drawable.msg_notifications, new Runnable() { // from class: d19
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
                    } else if (wkc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new io6(i));
                }
            }
        });
        f19Var27.h = "tg://settings/notifications/private-chats";
        f19 f19Var28 = new f19(3, fi6.L0(2131747549), fi6.L0(2131747564), R.drawable.msg_notifications, new hh0(eVar, (byte) 11));
        f19Var28.h = "tg://settings/notifications/groups";
        f19 f19Var29 = new f19(4, fi6.L0(2131747563), fi6.L0(2131747564), R.drawable.msg_notifications, new hh0(eVar, (byte) 23));
        f19Var29.h = "tg://settings/notifications/channels";
        final byte b7 = 5;
        f19 f19Var30 = new f19(5, fi6.L0(2131742833), "callsSectionRow", fi6.L0(2131747564), R.drawable.msg_notifications, new Runnable() { // from class: z09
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
                        ms9.n(0, eVar2);
                        break;
                    case 3:
                        ms9.n(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new iya());
                        break;
                    case 15:
                        eVar2.presentFragment(new iya());
                        break;
                    case 16:
                        eVar2.presentFragment(new iya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        iya iyaVar = new iya();
                        iyaVar.s = (byte) 6;
                        iyaVar.h0();
                        eVar2.presentFragment(iyaVar);
                        break;
                    case 19:
                        iya iyaVar2 = new iya();
                        iyaVar2.s = (byte) 2;
                        iyaVar2.h0();
                        eVar2.presentFragment(iyaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        iya iyaVar3 = new iya();
                        iyaVar3.s = (byte) 1;
                        iyaVar3.h0();
                        eVar2.presentFragment(iyaVar3);
                        break;
                    case 22:
                        iya iyaVar4 = new iya();
                        iyaVar4.s = (byte) 4;
                        iyaVar4.h0();
                        eVar2.presentFragment(iyaVar4);
                        break;
                    case 23:
                        iya iyaVar5 = new iya();
                        iyaVar5.s = (byte) 3;
                        iyaVar5.h0();
                        eVar2.presentFragment(iyaVar5);
                        break;
                    case 24:
                        iya iyaVar6 = new iya();
                        iyaVar6.s = (byte) 10;
                        iyaVar6.h0();
                        eVar2.presentFragment(iyaVar6);
                        break;
                    case 25:
                        iya iyaVar7 = new iya();
                        iyaVar7.s = (byte) 11;
                        iyaVar7.h0();
                        eVar2.presentFragment(iyaVar7);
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
        f19 f19Var31 = new f19(6, fi6.L0(2131753719), "badgeNumberSection", fi6.L0(2131747564), R.drawable.msg_notifications, new Runnable() { // from class: z09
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
                        ms9.n(0, eVar2);
                        break;
                    case 3:
                        ms9.n(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new iya());
                        break;
                    case 15:
                        eVar2.presentFragment(new iya());
                        break;
                    case 16:
                        eVar2.presentFragment(new iya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        iya iyaVar = new iya();
                        iyaVar.s = (byte) 6;
                        iyaVar.h0();
                        eVar2.presentFragment(iyaVar);
                        break;
                    case 19:
                        iya iyaVar2 = new iya();
                        iyaVar2.s = (byte) 2;
                        iyaVar2.h0();
                        eVar2.presentFragment(iyaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        iya iyaVar3 = new iya();
                        iyaVar3.s = (byte) 1;
                        iyaVar3.h0();
                        eVar2.presentFragment(iyaVar3);
                        break;
                    case 22:
                        iya iyaVar4 = new iya();
                        iyaVar4.s = (byte) 4;
                        iyaVar4.h0();
                        eVar2.presentFragment(iyaVar4);
                        break;
                    case 23:
                        iya iyaVar5 = new iya();
                        iyaVar5.s = (byte) 3;
                        iyaVar5.h0();
                        eVar2.presentFragment(iyaVar5);
                        break;
                    case 24:
                        iya iyaVar6 = new iya();
                        iyaVar6.s = (byte) 10;
                        iyaVar6.h0();
                        eVar2.presentFragment(iyaVar6);
                        break;
                    case 25:
                        iya iyaVar7 = new iya();
                        iyaVar7.s = (byte) 11;
                        iyaVar7.h0();
                        eVar2.presentFragment(iyaVar7);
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
        f19 f19Var32 = new f19(7, fi6.L0(2131748940), "inappSectionRow", fi6.L0(2131747564), R.drawable.msg_notifications, new Runnable() { // from class: z09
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
                        ms9.n(0, eVar2);
                        break;
                    case 3:
                        ms9.n(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new iya());
                        break;
                    case 15:
                        eVar2.presentFragment(new iya());
                        break;
                    case 16:
                        eVar2.presentFragment(new iya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        iya iyaVar = new iya();
                        iyaVar.s = (byte) 6;
                        iyaVar.h0();
                        eVar2.presentFragment(iyaVar);
                        break;
                    case 19:
                        iya iyaVar2 = new iya();
                        iyaVar2.s = (byte) 2;
                        iyaVar2.h0();
                        eVar2.presentFragment(iyaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        iya iyaVar3 = new iya();
                        iyaVar3.s = (byte) 1;
                        iyaVar3.h0();
                        eVar2.presentFragment(iyaVar3);
                        break;
                    case 22:
                        iya iyaVar4 = new iya();
                        iyaVar4.s = (byte) 4;
                        iyaVar4.h0();
                        eVar2.presentFragment(iyaVar4);
                        break;
                    case 23:
                        iya iyaVar5 = new iya();
                        iyaVar5.s = (byte) 3;
                        iyaVar5.h0();
                        eVar2.presentFragment(iyaVar5);
                        break;
                    case 24:
                        iya iyaVar6 = new iya();
                        iyaVar6.s = (byte) 10;
                        iyaVar6.h0();
                        eVar2.presentFragment(iyaVar6);
                        break;
                    case 25:
                        iya iyaVar7 = new iya();
                        iyaVar7.s = (byte) 11;
                        iyaVar7.h0();
                        eVar2.presentFragment(iyaVar7);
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
        f19 f19Var33 = new f19(8, fi6.L0(2131751749), "contactJoinedRow", fi6.L0(2131747564), R.drawable.msg_notifications, new hh0(eVar, (byte) 28));
        f19Var33.h = "tg://settings/notifications/new-contacts";
        final byte b10 = 9;
        f19 f19Var34 = new f19(9, fi6.L0(2131746870), "pinnedMessageRow", fi6.L0(2131747564), R.drawable.msg_notifications, new Runnable() { // from class: a19
            @Override // java.lang.Runnable
            public final void run() {
                byte b11 = b10;
                e eVar2 = eVar;
                switch (b11) {
                    case 0:
                        ot8 ot8Var = new ot8(eVar2, 0, false);
                        ot8Var.A0();
                        eVar2.showDialog(ot8Var);
                        break;
                    case 1:
                        ot8 ot8Var2 = new ot8(eVar2, 11, false);
                        ot8Var2.A0();
                        eVar2.showDialog(ot8Var2);
                        break;
                    case 2:
                        ot8 ot8Var3 = new ot8(eVar2, 1, false);
                        ot8Var3.A0();
                        eVar2.showDialog(ot8Var3);
                        break;
                    case 3:
                        ot8 ot8Var4 = new ot8(eVar2, 2, false);
                        ot8Var4.A0();
                        eVar2.showDialog(ot8Var4);
                        break;
                    case 4:
                        ot8 ot8Var5 = new ot8(eVar2, 8, false);
                        ot8Var5.A0();
                        eVar2.showDialog(ot8Var5);
                        break;
                    case 5:
                        ot8 ot8Var6 = new ot8(eVar2, 3, false);
                        ot8Var6.A0();
                        eVar2.showDialog(ot8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        ot8 ot8Var7 = new ot8(eVar2, 4, false);
                        ot8Var7.A0();
                        eVar2.showDialog(ot8Var7);
                        break;
                    case 8:
                        ot8 ot8Var8 = new ot8(eVar2, 5, false);
                        ot8Var8.A0();
                        eVar2.showDialog(ot8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        ot8 ot8Var9 = new ot8(eVar2, 9, false);
                        ot8Var9.A0();
                        eVar2.showDialog(ot8Var9);
                        break;
                    case 11:
                        ot8 ot8Var10 = new ot8(eVar2, 6, false);
                        ot8Var10.A0();
                        eVar2.showDialog(ot8Var10);
                        break;
                    case 12:
                        ot8 ot8Var11 = new ot8(eVar2, 7, false);
                        ot8Var11.A0();
                        eVar2.showDialog(ot8Var11);
                        break;
                    case 13:
                        ot8 ot8Var12 = new ot8(eVar2, 10, false);
                        ot8Var12.A0();
                        eVar2.showDialog(ot8Var12);
                        break;
                    case 14:
                        ot8 ot8Var13 = new ot8(eVar2, 12, false);
                        ot8Var13.A0();
                        eVar2.showDialog(ot8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new ef6());
                        break;
                    case 16:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.b0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        break;
                    case 18:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(3);
                        ef6Var2.b0(1);
                        break;
                    case 19:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.c0(3);
                        ef6Var3.b0(2);
                        break;
                    case 20:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.c0(28700);
                        ef6Var5.b0(16388);
                        break;
                    case 23:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        ef6Var6.c0(28700);
                        ef6Var6.b0(8200);
                        break;
                    case 24:
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(28700);
                        ef6Var7.b0(4112);
                        break;
                    case 25:
                        ef6 ef6Var8 = new ef6();
                        eVar2.presentFragment(ef6Var8);
                        ef6Var8.b0(360928);
                        break;
                    case 26:
                        ef6 ef6Var9 = new ef6();
                        eVar2.presentFragment(ef6Var9);
                        ef6Var9.c0(360928);
                        ef6Var9.b0(32);
                        break;
                    case 27:
                        ef6 ef6Var10 = new ef6();
                        eVar2.presentFragment(ef6Var10);
                        ef6Var10.c0(360928);
                        ef6Var10.b0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        break;
                    default:
                        ef6 ef6Var11 = new ef6();
                        eVar2.presentFragment(ef6Var11);
                        ef6Var11.c0(360928);
                        ef6Var11.b0(128);
                        break;
                }
            }
        });
        f19Var34.h = "tg://settings/notifications/pinned-messages";
        final byte b11 = 21;
        f19 f19Var35 = new f19(10, fi6.L0(2131745751), "resetNotificationsRow", fi6.L0(2131747564), R.drawable.msg_notifications, new Runnable() { // from class: a19
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b11;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        ot8 ot8Var = new ot8(eVar2, 0, false);
                        ot8Var.A0();
                        eVar2.showDialog(ot8Var);
                        break;
                    case 1:
                        ot8 ot8Var2 = new ot8(eVar2, 11, false);
                        ot8Var2.A0();
                        eVar2.showDialog(ot8Var2);
                        break;
                    case 2:
                        ot8 ot8Var3 = new ot8(eVar2, 1, false);
                        ot8Var3.A0();
                        eVar2.showDialog(ot8Var3);
                        break;
                    case 3:
                        ot8 ot8Var4 = new ot8(eVar2, 2, false);
                        ot8Var4.A0();
                        eVar2.showDialog(ot8Var4);
                        break;
                    case 4:
                        ot8 ot8Var5 = new ot8(eVar2, 8, false);
                        ot8Var5.A0();
                        eVar2.showDialog(ot8Var5);
                        break;
                    case 5:
                        ot8 ot8Var6 = new ot8(eVar2, 3, false);
                        ot8Var6.A0();
                        eVar2.showDialog(ot8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        ot8 ot8Var7 = new ot8(eVar2, 4, false);
                        ot8Var7.A0();
                        eVar2.showDialog(ot8Var7);
                        break;
                    case 8:
                        ot8 ot8Var8 = new ot8(eVar2, 5, false);
                        ot8Var8.A0();
                        eVar2.showDialog(ot8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        ot8 ot8Var9 = new ot8(eVar2, 9, false);
                        ot8Var9.A0();
                        eVar2.showDialog(ot8Var9);
                        break;
                    case 11:
                        ot8 ot8Var10 = new ot8(eVar2, 6, false);
                        ot8Var10.A0();
                        eVar2.showDialog(ot8Var10);
                        break;
                    case 12:
                        ot8 ot8Var11 = new ot8(eVar2, 7, false);
                        ot8Var11.A0();
                        eVar2.showDialog(ot8Var11);
                        break;
                    case 13:
                        ot8 ot8Var12 = new ot8(eVar2, 10, false);
                        ot8Var12.A0();
                        eVar2.showDialog(ot8Var12);
                        break;
                    case 14:
                        ot8 ot8Var13 = new ot8(eVar2, 12, false);
                        ot8Var13.A0();
                        eVar2.showDialog(ot8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new ef6());
                        break;
                    case 16:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.b0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        break;
                    case 18:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(3);
                        ef6Var2.b0(1);
                        break;
                    case 19:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.c0(3);
                        ef6Var3.b0(2);
                        break;
                    case 20:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.c0(28700);
                        ef6Var5.b0(16388);
                        break;
                    case 23:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        ef6Var6.c0(28700);
                        ef6Var6.b0(8200);
                        break;
                    case 24:
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(28700);
                        ef6Var7.b0(4112);
                        break;
                    case 25:
                        ef6 ef6Var8 = new ef6();
                        eVar2.presentFragment(ef6Var8);
                        ef6Var8.b0(360928);
                        break;
                    case 26:
                        ef6 ef6Var9 = new ef6();
                        eVar2.presentFragment(ef6Var9);
                        ef6Var9.c0(360928);
                        ef6Var9.b0(32);
                        break;
                    case 27:
                        ef6 ef6Var10 = new ef6();
                        eVar2.presentFragment(ef6Var10);
                        ef6Var10.c0(360928);
                        ef6Var10.b0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        break;
                    default:
                        ef6 ef6Var11 = new ef6();
                        eVar2.presentFragment(ef6Var11);
                        ef6Var11.c0(360928);
                        ef6Var11.b0(128);
                        break;
                }
            }
        });
        f19Var35.h = "tg://settings/notifications/reset";
        final byte b12 = 3;
        f19 f19Var36 = new f19(11, fi6.L0(2131747518), "notificationsServiceRow", fi6.L0(2131747564), R.drawable.msg_notifications, new Runnable() { // from class: b19
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b12;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.c0(360928);
                        ef6Var.b0(256);
                        break;
                    case 1:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(360928);
                        ef6Var2.b0(32768);
                        break;
                    case 2:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.b0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(1024);
                        break;
                    case 5:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.b0(2048);
                        break;
                    case 6:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        while (true) {
                            ArrayList arrayList = ef6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ye6) arrayList.get(i)).f) {
                                ef6Var6.b.j1(new qh(ef6Var6, i, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131743796, null));
                        break;
                    case 13:
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131746425, null));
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
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(3);
                        ef6Var7.b0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        nw8 nw8Var = new nw8();
                        nw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(nw8Var);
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
        f19 f19Var37 = new f19(12, fi6.L0(2131747517), "notificationsServiceConnectionRow", fi6.L0(2131747564), R.drawable.msg_notifications, new Runnable() { // from class: b19
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b13;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.c0(360928);
                        ef6Var.b0(256);
                        break;
                    case 1:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(360928);
                        ef6Var2.b0(32768);
                        break;
                    case 2:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.b0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(1024);
                        break;
                    case 5:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.b0(2048);
                        break;
                    case 6:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        while (true) {
                            ArrayList arrayList = ef6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ye6) arrayList.get(i)).f) {
                                ef6Var6.b.j1(new qh(ef6Var6, i, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131743796, null));
                        break;
                    case 13:
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131746425, null));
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
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(3);
                        ef6Var7.b0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        nw8 nw8Var = new nw8();
                        nw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(nw8Var);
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
        f19 f19Var38 = new f19(13, fi6.L0(2131745915), "repeatRow", fi6.L0(2131747564), R.drawable.msg_notifications, new Runnable() { // from class: b19
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b14;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.c0(360928);
                        ef6Var.b0(256);
                        break;
                    case 1:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(360928);
                        ef6Var2.b0(32768);
                        break;
                    case 2:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.b0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(1024);
                        break;
                    case 5:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.b0(2048);
                        break;
                    case 6:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        while (true) {
                            ArrayList arrayList = ef6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ye6) arrayList.get(i)).f) {
                                ef6Var6.b.j1(new qh(ef6Var6, i, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131743796, null));
                        break;
                    case 13:
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131746425, null));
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
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(3);
                        ef6Var7.b0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        nw8 nw8Var = new nw8();
                        nw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(nw8Var);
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
        f19 f19Var39 = new f19(100, fi6.L0(2131746415), R.drawable.msg_secret, new Runnable() { // from class: b19
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b15;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.c0(360928);
                        ef6Var.b0(256);
                        break;
                    case 1:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(360928);
                        ef6Var2.b0(32768);
                        break;
                    case 2:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.b0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(1024);
                        break;
                    case 5:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.b0(2048);
                        break;
                    case 6:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        while (true) {
                            ArrayList arrayList = ef6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ye6) arrayList.get(i)).f) {
                                ef6Var6.b.j1(new qh(ef6Var6, i, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131743796, null));
                        break;
                    case 13:
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131746425, null));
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
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(3);
                        ef6Var7.b0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        nw8 nw8Var = new nw8();
                        nw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(nw8Var);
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
        f19Var39.h = "tg://settings/privacy";
        final byte b16 = 17;
        f19 f19Var40 = new f19(ov7.t1, fi6.L0(2131743496), fi6.L0(2131746415), R.drawable.msg2_secret, new Runnable() { // from class: b19
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b16;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.c0(360928);
                        ef6Var.b0(256);
                        break;
                    case 1:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(360928);
                        ef6Var2.b0(32768);
                        break;
                    case 2:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.b0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(1024);
                        break;
                    case 5:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.b0(2048);
                        break;
                    case 6:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        while (true) {
                            ArrayList arrayList = ef6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ye6) arrayList.get(i)).f) {
                                ef6Var6.b.j1(new qh(ef6Var6, i, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131743796, null));
                        break;
                    case 13:
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131746425, null));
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
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(3);
                        ef6Var7.b0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        nw8 nw8Var = new nw8();
                        nw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(nw8Var);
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
        f19Var40.h = "tg://settings/privacy/2sv";
        final byte b17 = 0;
        f19 f19Var41 = new f19(ov7.H1, fi6.L0(2131753836), fi6.L0(2131746415), R.drawable.msg2_secret, new Runnable() { // from class: c19
            @Override // java.lang.Runnable
            public final void run() {
                byte b18 = b17;
                e eVar2 = eVar;
                int i = currentAccount;
                switch (b18) {
                    case 0:
                        if (wkc.h(i).q0 >= 0) {
                            eVar2.presentFragment(new f80());
                            break;
                        }
                        break;
                    default:
                        if (!wkc.h(i).p()) {
                            m41 b0 = m41.b0(eVar2);
                            b0.getClass();
                            l31 l31Var = new l31(b0.X(), null);
                            byte b19 = 0;
                            l31Var.h(R.raw.voip_muted, new String[0]);
                            String M0 = fi6.M0(2131746399, null);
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
        f19Var41.h = "tg://settings/privacy/auto-delete";
        final byte b18 = 18;
        f19 f19Var42 = new f19(ov7.s1, fi6.L0(2131747299), fi6.L0(2131746415), R.drawable.msg2_secret, new Runnable() { // from class: b19
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b18;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.c0(360928);
                        ef6Var.b0(256);
                        break;
                    case 1:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(360928);
                        ef6Var2.b0(32768);
                        break;
                    case 2:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.b0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(1024);
                        break;
                    case 5:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.b0(2048);
                        break;
                    case 6:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        while (true) {
                            ArrayList arrayList = ef6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ye6) arrayList.get(i)).f) {
                                ef6Var6.b.j1(new qh(ef6Var6, i, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131743796, null));
                        break;
                    case 13:
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131746425, null));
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
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(3);
                        ef6Var7.b0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        nw8 nw8Var = new nw8();
                        nw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(nw8Var);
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
        f19Var42.h = "tg://settings/privacy/passcode";
        f19 f19Var43 = null;
        if (doa.i1) {
            f19Var = f19Var40;
            final byte b19 = 21;
            f19Var2 = new f19(ov7.I1, fi6.L0(2131751161), "emailLoginRow", fi6.L0(2131746415), R.drawable.msg2_secret, new Runnable() { // from class: b19
                @Override // java.lang.Runnable
                public final void run() {
                    byte b42 = b19;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b42) {
                        case 0:
                            ef6 ef6Var = new ef6();
                            eVar2.presentFragment(ef6Var);
                            ef6Var.c0(360928);
                            ef6Var.b0(256);
                            break;
                        case 1:
                            ef6 ef6Var2 = new ef6();
                            eVar2.presentFragment(ef6Var2);
                            ef6Var2.c0(360928);
                            ef6Var2.b0(32768);
                            break;
                        case 2:
                            ef6 ef6Var3 = new ef6();
                            eVar2.presentFragment(ef6Var3);
                            ef6Var3.b0(512);
                            break;
                        case 3:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 4:
                            ef6 ef6Var4 = new ef6();
                            eVar2.presentFragment(ef6Var4);
                            ef6Var4.b0(1024);
                            break;
                        case 5:
                            ef6 ef6Var5 = new ef6();
                            eVar2.presentFragment(ef6Var5);
                            ef6Var5.b0(2048);
                            break;
                        case 6:
                            ef6 ef6Var6 = new ef6();
                            eVar2.presentFragment(ef6Var6);
                            while (true) {
                                ArrayList arrayList = ef6Var6.s;
                                if (i >= arrayList.size()) {
                                    break;
                                } else if (((ye6) arrayList.get(i)).f) {
                                    ef6Var6.b.j1(new qh(ef6Var6, i, (byte) 10));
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
                            v11.u(eVar2.getParentActivity(), fi6.M0(2131743796, null));
                            break;
                        case 13:
                            v11.u(eVar2.getParentActivity(), fi6.M0(2131746425, null));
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
                            ef6 ef6Var7 = new ef6();
                            eVar2.presentFragment(ef6Var7);
                            ef6Var7.c0(3);
                            ef6Var7.b0(2);
                            break;
                        case 20:
                            eVar2.presentFragment(new x8(3));
                            break;
                        case 21:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            break;
                        case 22:
                            nw8 nw8Var = new nw8();
                            nw8Var.getMessagesController().F0(true);
                            eVar2.presentFragment(nw8Var);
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
            f19Var2.h = "tg://settings/privacy/login-email";
        } else {
            f19Var = f19Var40;
            f19Var2 = null;
        }
        final byte b20 = 22;
        f19 f19Var44 = new f19(101, fi6.L0(2131753667), fi6.L0(2131746415), R.drawable.msg_secret, new Runnable() { // from class: b19
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b20;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.c0(360928);
                        ef6Var.b0(256);
                        break;
                    case 1:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(360928);
                        ef6Var2.b0(32768);
                        break;
                    case 2:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.b0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(1024);
                        break;
                    case 5:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.b0(2048);
                        break;
                    case 6:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        while (true) {
                            ArrayList arrayList = ef6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ye6) arrayList.get(i)).f) {
                                ef6Var6.b.j1(new qh(ef6Var6, i, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131743796, null));
                        break;
                    case 13:
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131746425, null));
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
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(3);
                        ef6Var7.b0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        nw8 nw8Var = new nw8();
                        nw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(nw8Var);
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
        f19Var44.h = "tg://settings/privacy/blocked";
        final byte b21 = 23;
        f19 f19Var45 = new f19(ov7.u1, fi6.L0(2131745185), R.drawable.msg2_secret, new Runnable() { // from class: b19
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b21;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.c0(360928);
                        ef6Var.b0(256);
                        break;
                    case 1:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(360928);
                        ef6Var2.b0(32768);
                        break;
                    case 2:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.b0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(1024);
                        break;
                    case 5:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.b0(2048);
                        break;
                    case 6:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        while (true) {
                            ArrayList arrayList = ef6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ye6) arrayList.get(i)).f) {
                                ef6Var6.b.j1(new qh(ef6Var6, i, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131743796, null));
                        break;
                    case 13:
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131746425, null));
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
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(3);
                        ef6Var7.b0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        nw8 nw8Var = new nw8();
                        nw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(nw8Var);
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
        f19Var45.h = "tg://settings/devices";
        final byte b22 = 24;
        f19 f19Var46 = new f19(ov7.p1, fi6.L0(2131746434), fi6.L0(2131746415), R.drawable.msg_secret, new Runnable() { // from class: b19
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b22;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.c0(360928);
                        ef6Var.b0(256);
                        break;
                    case 1:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(360928);
                        ef6Var2.b0(32768);
                        break;
                    case 2:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.b0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(1024);
                        break;
                    case 5:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.b0(2048);
                        break;
                    case 6:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        while (true) {
                            ArrayList arrayList = ef6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ye6) arrayList.get(i)).f) {
                                ef6Var6.b.j1(new qh(ef6Var6, i, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131743796, null));
                        break;
                    case 13:
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131746425, null));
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
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(3);
                        ef6Var7.b0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        nw8 nw8Var = new nw8();
                        nw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(nw8Var);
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
        f19Var46.h = "tg://settings/privacy/phone-number/";
        final byte b23 = 25;
        f19 f19Var47 = new f19(ov7.m1, fi6.L0(2131746459), fi6.L0(2131746415), R.drawable.msg_secret, new Runnable() { // from class: b19
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b23;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.c0(360928);
                        ef6Var.b0(256);
                        break;
                    case 1:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(360928);
                        ef6Var2.b0(32768);
                        break;
                    case 2:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.b0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(1024);
                        break;
                    case 5:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.b0(2048);
                        break;
                    case 6:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        while (true) {
                            ArrayList arrayList = ef6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ye6) arrayList.get(i)).f) {
                                ef6Var6.b.j1(new qh(ef6Var6, i, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131743796, null));
                        break;
                    case 13:
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131746425, null));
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
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(3);
                        ef6Var7.b0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        nw8 nw8Var = new nw8();
                        nw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(nw8Var);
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
        f19Var47.h = "tg://settings/privacy/last-seen";
        final byte b24 = 26;
        f19 f19Var48 = new f19(ov7.n1, fi6.L0(2131746421), fi6.L0(2131746415), R.drawable.msg_secret, new Runnable() { // from class: b19
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b24;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.c0(360928);
                        ef6Var.b0(256);
                        break;
                    case 1:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(360928);
                        ef6Var2.b0(32768);
                        break;
                    case 2:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.b0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(1024);
                        break;
                    case 5:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.b0(2048);
                        break;
                    case 6:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        while (true) {
                            ArrayList arrayList = ef6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ye6) arrayList.get(i)).f) {
                                ef6Var6.b.j1(new qh(ef6Var6, i, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131743796, null));
                        break;
                    case 13:
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131746425, null));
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
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(3);
                        ef6Var7.b0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        nw8 nw8Var = new nw8();
                        nw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(nw8Var);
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
        f19Var48.h = "tg://settings/privacy/profile-photos";
        final byte b25 = 27;
        f19 f19Var49 = new f19(ov7.o1, fi6.L0(2131746481), fi6.L0(2131746415), R.drawable.msg_secret, new Runnable() { // from class: b19
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b25;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.c0(360928);
                        ef6Var.b0(256);
                        break;
                    case 1:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(360928);
                        ef6Var2.b0(32768);
                        break;
                    case 2:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.b0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(1024);
                        break;
                    case 5:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.b0(2048);
                        break;
                    case 6:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        while (true) {
                            ArrayList arrayList = ef6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ye6) arrayList.get(i)).f) {
                                ef6Var6.b.j1(new qh(ef6Var6, i, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131743796, null));
                        break;
                    case 13:
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131746425, null));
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
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(3);
                        ef6Var7.b0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        nw8 nw8Var = new nw8();
                        nw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(nw8Var);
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
        f19Var49.h = "tg://settings/privacy/forwards";
        final byte b26 = 28;
        f19 f19Var50 = new f19(ov7.G1, fi6.L0(2131746444), fi6.L0(2131746415), R.drawable.msg_secret, new Runnable() { // from class: b19
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b26;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.c0(360928);
                        ef6Var.b0(256);
                        break;
                    case 1:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(360928);
                        ef6Var2.b0(32768);
                        break;
                    case 2:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.b0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(1024);
                        break;
                    case 5:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.b0(2048);
                        break;
                    case 6:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        while (true) {
                            ArrayList arrayList = ef6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ye6) arrayList.get(i)).f) {
                                ef6Var6.b.j1(new qh(ef6Var6, i, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131743796, null));
                        break;
                    case 13:
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131746425, null));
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
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(3);
                        ef6Var7.b0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        nw8 nw8Var = new nw8();
                        nw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(nw8Var);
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
        f19Var50.h = "tg://settings/privacy/calls/p2p";
        final byte b27 = 29;
        f19 f19Var51 = new f19(ov7.q1, fi6.L0(2131752571), fi6.L0(2131746415), R.drawable.msg_secret, new Runnable() { // from class: b19
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b27;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.c0(360928);
                        ef6Var.b0(256);
                        break;
                    case 1:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(360928);
                        ef6Var2.b0(32768);
                        break;
                    case 2:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.b0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(1024);
                        break;
                    case 5:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.b0(2048);
                        break;
                    case 6:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        while (true) {
                            ArrayList arrayList = ef6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ye6) arrayList.get(i)).f) {
                                ef6Var6.b.j1(new qh(ef6Var6, i, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131743796, null));
                        break;
                    case 13:
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131746425, null));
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
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(3);
                        ef6Var7.b0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        nw8 nw8Var = new nw8();
                        nw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(nw8Var);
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
        f19Var51.h = "tg://settings/privacy/calls";
        final byte b28 = 1;
        f19 f19Var52 = new f19(ov7.r1, fi6.L0(2131746461), fi6.L0(2131746415), R.drawable.msg_secret, new Runnable() { // from class: d19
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
                    } else if (wkc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new io6(i));
                }
            }
        });
        f19Var52.h = "tg://settings/privacy/invites";
        final byte b29 = 1;
        f19 f19Var53 = new f19(123, fi6.L0(2131746402), fi6.L0(2131746415), R.drawable.msg_secret, new Runnable() { // from class: c19
            @Override // java.lang.Runnable
            public final void run() {
                byte b182 = b29;
                e eVar2 = eVar;
                int i = currentAccount;
                switch (b182) {
                    case 0:
                        if (wkc.h(i).q0 >= 0) {
                            eVar2.presentFragment(new f80());
                            break;
                        }
                        break;
                    default:
                        if (!wkc.h(i).p()) {
                            m41 b0 = m41.b0(eVar2);
                            b0.getClass();
                            l31 l31Var = new l31(b0.X(), null);
                            byte b192 = 0;
                            l31Var.h(R.raw.voip_muted, new String[0]);
                            String M0 = fi6.M0(2131746399, null);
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
        f19Var53.h = "tg://settings/privacy/voice";
        if (ij7.s1(currentAccount).n4.U0.f()) {
            f19Var3 = f19Var53;
            final byte b30 = 3;
            f19Var4 = new f19(ov7.F1, fi6.L0(2131754156), "newChatsRow", fi6.L0(2131746415), R.drawable.msg2_secret, new Runnable() { // from class: d19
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
                        } else if (wkc.h(i).o()) {
                            i++;
                        }
                    }
                    if (i >= 0) {
                        eVar2.presentFragment(new io6(i));
                    }
                }
            });
            f19Var4.h = "tg://settings/privacy/archive-and-mute";
        } else {
            f19Var3 = f19Var53;
            f19Var4 = null;
        }
        final byte b31 = 4;
        f19 f19Var54 = new f19(ov7.w1, fi6.L0(2131751555), "deleteAccountRow", fi6.L0(2131746415), R.drawable.msg2_secret, new Runnable() { // from class: d19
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
                    } else if (wkc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new io6(i));
                }
            }
        });
        f19Var54.h = "tg://settings/privacy/self-destruct";
        final byte b32 = 5;
        f19 f19Var55 = new f19(ov7.x1, fi6.L0(2131746441), "paymentsClearRow", fi6.L0(2131746415), R.drawable.msg2_secret, new Runnable() { // from class: d19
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
                    } else if (wkc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new io6(i));
                }
            }
        });
        f19Var55.h = "tg://settings/privacy/data-settings/clear-payment-info";
        final byte b33 = 6;
        f19 f19Var56 = new f19(ov7.y1, fi6.L0(2131742368), fi6.L0(2131746415), R.drawable.msg2_secret, new Runnable() { // from class: d19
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
                    } else if (wkc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new io6(i));
                }
            }
        });
        f19Var56.h = "tg://settings/privacy/active-websites";
        final byte b34 = 7;
        f19 f19Var57 = new f19(ov7.z1, fi6.L0(2131743852), "contactsDeleteRow", fi6.L0(2131746415), R.drawable.msg2_secret, new Runnable() { // from class: d19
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
                    } else if (wkc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new io6(i));
                }
            }
        });
        f19Var57.h = "tg://settings/privacy/data-settings/delete-synced";
        final byte b35 = 8;
        f19 f19Var58 = new f19(ov7.A1, fi6.L0(2131743854), "contactsSyncRow", fi6.L0(2131746415), R.drawable.msg2_secret, new Runnable() { // from class: d19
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
                    } else if (wkc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new io6(i));
                }
            }
        });
        f19Var58.h = "tg://settings/privacy/data-settings/sync-contacts";
        final byte b36 = 9;
        f19 f19Var59 = new f19(ov7.B1, fi6.L0(2131743968), "contactsSuggestRow", fi6.L0(2131746415), R.drawable.msg2_secret, new Runnable() { // from class: d19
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
                    } else if (wkc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new io6(i));
                }
            }
        });
        f19Var59.h = "tg://settings/privacy/data-settings/suggest-contacts";
        final byte b37 = 11;
        f19 f19Var60 = new f19(ov7.C1, fi6.L0(2131748407), "secretMapRow", fi6.L0(2131746415), R.drawable.msg2_secret, new Runnable() { // from class: d19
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
                    } else if (wkc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new io6(i));
                }
            }
        });
        f19Var60.h = "tg://settings/privacy/data-settings/map-provider";
        final byte b38 = 12;
        f19 f19Var61 = new f19(ov7.D1, fi6.L0(2131745324), "secretWebpageRow", fi6.L0(2131746415), R.drawable.msg2_secret, new Runnable() { // from class: d19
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
                    } else if (wkc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new io6(i));
                }
            }
        });
        f19Var61.h = "tg://settings/privacy/data-settings/link-previews";
        final byte b39 = 14;
        f19 f19Var62 = new f19(ov7.E1, fi6.L0(2131751414), R.drawable.msg2_devices, new Runnable() { // from class: d19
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
                    } else if (wkc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new io6(i));
                }
            }
        });
        f19Var62.h = "tg://settings/devices";
        final byte b40 = 15;
        f19 f19Var63 = new f19(ov7.F1, fi6.L0(2131743764), "terminateAllSessionsRow", fi6.L0(2131751414), R.drawable.msg2_devices, new Runnable() { // from class: d19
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
                    } else if (wkc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new io6(i));
                }
            }
        });
        f19Var63.h = "tg://settings/devices/terminate-sessions";
        final byte b41 = 16;
        f19 f19Var64 = new f19(ov7.G1, fi6.L0(2131748635), fi6.L0(2131751414), R.drawable.msg2_devices, new Runnable() { // from class: d19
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
                    } else if (wkc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new io6(i));
                }
            }
        });
        f19Var64.h = "tg://settings/devices/link-desktop";
        final byte b42 = 17;
        f19 f19Var65 = new f19(ov7.d3, fi6.L0(2131751636), R.drawable.msg2_data, new Runnable() { // from class: d19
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
                    } else if (wkc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new io6(i));
                }
            }
        });
        f19Var65.h = "tg://settings/privacy/data-settings";
        final byte b43 = 18;
        f19 f19Var66 = new f19(ov7.e3, fi6.L0(2131751635), "usageSectionRow", fi6.L0(2131751636), R.drawable.msg2_data, new Runnable() { // from class: d19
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
                    } else if (wkc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new io6(i));
                }
            }
        });
        final byte b44 = 19;
        f19 f19Var67 = new f19(ov7.f3, fi6.L0(2131744376), fi6.L0(2131751636), R.drawable.msg2_data, new Runnable() { // from class: d19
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
                    } else if (wkc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new io6(i));
                }
            }
        });
        f19Var67.h = "tg://settings/data/storage";
        final byte b45 = 20;
        f19 f19Var68 = new f19(203, fi6.L0(2131748781), "keepMediaRow", fi6.L0(2131751636), fi6.L0(2131744376), R.drawable.msg2_data, new Runnable() { // from class: d19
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
                    } else if (wkc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new io6(i));
                }
            }
        });
        final byte b46 = 22;
        f19 f19Var69 = new f19(ov7.h3, fi6.L0(2131752034), "cacheRow", fi6.L0(2131751636), fi6.L0(2131744376), R.drawable.msg2_data, new Runnable() { // from class: d19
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
                    } else if (wkc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new io6(i));
                }
            }
        });
        final byte b47 = 23;
        f19 f19Var70 = new f19(ov7.i3, fi6.L0(2131748492), "databaseRow", fi6.L0(2131751636), fi6.L0(2131744376), R.drawable.msg2_data, new Runnable() { // from class: d19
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
                    } else if (wkc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new io6(i));
                }
            }
        });
        final byte b48 = 24;
        f19 f19Var71 = new f19(ov7.j3, fi6.L0(2131748009), fi6.L0(2131751636), R.drawable.msg2_data, new Runnable() { // from class: d19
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
                    } else if (wkc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new io6(i));
                }
            }
        });
        f19Var71.h = "tg://settings/data/usage";
        final byte b49 = 26;
        f19 f19Var72 = new f19(ov7.k3, fi6.L0(2131753753), "mediaDownloadSectionRow", fi6.L0(2131751636), R.drawable.msg2_data, new Runnable() { // from class: d19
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
                    } else if (wkc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new io6(i));
                }
            }
        });
        final byte b50 = 27;
        f19 f19Var73 = new f19(ov7.l3, fi6.L0(2131742341), fi6.L0(2131751636), R.drawable.msg2_data, new Runnable() { // from class: d19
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
                    } else if (wkc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new io6(i));
                }
            }
        });
        final byte b51 = 28;
        f19 f19Var74 = new f19(ov7.m3, fi6.L0(2131742343), fi6.L0(2131751636), R.drawable.msg2_data, new Runnable() { // from class: d19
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
                    } else if (wkc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new io6(i));
                }
            }
        });
        final byte b52 = 29;
        f19 f19Var75 = new f19(ov7.n3, fi6.L0(2131742342), fi6.L0(2131751636), R.drawable.msg2_data, new Runnable() { // from class: d19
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
                    } else if (wkc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new io6(i));
                }
            }
        });
        f19 f19Var76 = new f19(ov7.o3, fi6.L0(2131745750), "resetDownloadRow", fi6.L0(2131751636), R.drawable.msg2_data, new e19(eVar, (byte) 0));
        f19Var76.h = "tg://settings/data/auto-download/reset";
        f19 f19Var77 = new f19(ov7.r3, fi6.L0(2131743994), "streamSectionRow", fi6.L0(2131751636), R.drawable.msg2_data, new e19(eVar, (byte) 1));
        f19 f19Var78 = new f19(ov7.s3, fi6.L0(2131751103), "enableStreamRow", fi6.L0(2131751636), R.drawable.msg2_data, new hh0(eVar, (byte) 7));
        f19 f19Var79 = new f19(ov7.t3, fi6.L0(2131752571), "callsSectionRow", fi6.L0(2131751636), R.drawable.msg2_data, new hh0(eVar, (byte) 8));
        f19 f19Var80 = new f19(ov7.u3, fi6.L0(2131742783), "useLessDataForCallsRow", fi6.L0(2131751636), R.drawable.msg2_data, new hh0(eVar, (byte) 9));
        f19Var80.h = "tg://settings/data/use-less-data";
        f19 f19Var81 = new f19(ov7.v3, fi6.L0(2131742812), "quickRepliesRow", fi6.L0(2131751636), R.drawable.msg2_data, new hh0(eVar, (byte) 10));
        f19 f19Var82 = new f19(ov7.w3, fi6.L0(2131746243), fi6.L0(2131751636), R.drawable.msg2_data, new hh0(eVar, (byte) 12));
        f19Var82.h = "tg://settings/data/proxy";
        f19 f19Var83 = new f19(ov7.v1, fi6.L0(2131746485), "clearDraftsRow", fi6.L0(2131751636), R.drawable.msg2_data, new hh0(eVar, (byte) 13));
        f19Var83.h = "tg://settings/privacy/data-settings/delete-cloud-drafts";
        f19 f19Var84 = new f19(ov7.y3, fi6.L0(2131745569), "saveToGallerySectionRow", fi6.L0(2131751636), R.drawable.msg2_data, new hh0(eVar, (byte) 14));
        f19 f19Var85 = new f19(ov7.z3, fi6.L0(2131745559), "saveToGalleryPeerRow", fi6.L0(2131751636), fi6.L0(2131745569), R.drawable.msg2_data, new hh0(eVar, (byte) 15));
        f19Var85.h = "tg://settings/data/save-to-photos/chats";
        f19 f19Var86 = new f19(ov7.A3, fi6.L0(2131745566), "saveToGalleryGroupsRow", fi6.L0(2131751636), fi6.L0(2131745569), R.drawable.msg2_data, new hh0(eVar, (byte) 16));
        f19Var86.h = "tg://settings/data/save-to-photos/groups";
        f19 f19Var87 = new f19(ov7.B3, fi6.L0(2131745568), "saveToGalleryChannelsRow", fi6.L0(2131751636), fi6.L0(2131745569), R.drawable.msg2_data, new hh0(eVar, (byte) 18));
        f19Var87.h = "tg://settings/data/save-to-photos/channels";
        f19 f19Var88 = new f19(ov7.W4, fi6.L0(2131752169), R.drawable.msg2_discussion, new hh0(eVar, (byte) 19));
        f19Var88.h = "tg://settings/appearance/themes";
        f19 f19Var89 = new f19(ov7.X4, fi6.L0(2131743747), "textSizeHeaderRow", fi6.L0(2131752169), R.drawable.msg2_discussion, new hh0(eVar, (byte) 20));
        f19Var89.h = "tg://settings/appearance/text-size";
        f19 f19Var90 = new f19(ov7.Y4, fi6.L0(2131752525), fi6.L0(2131752169), R.drawable.msg2_discussion, new hh0(eVar, (byte) 21));
        f19Var90.h = "tg://settings/appearance/wallpapers";
        f19 f19Var91 = new f19(ov7.Z4, fi6.L0(2131745172), null, fi6.L0(2131752169), fi6.L0(2131752203), R.drawable.msg2_discussion, new hh0(eVar, (byte) 22));
        f19 f19Var92 = new f19(ov7.a5, fi6.L0(2131745747), "resetRow", fi6.L0(2131752169), fi6.L0(2131752203), R.drawable.msg2_discussion, new hh0(eVar, (byte) 24));
        f19 f19Var93 = new f19(ov7.c5, fi6.L0(2131751970), "themeHeaderRow", fi6.L0(2131752169), R.drawable.msg2_discussion, new hh0(eVar, (byte) 25));
        f19 f19Var94 = new f19(ov7.p5, fi6.L0(2131752853), null, fi6.L0(2131752169), R.drawable.msg2_discussion, new hh0(eVar, (byte) 26));
        f19 f19Var95 = new f19(ov7.q5, fi6.L0(2131751671), "createNewThemeRow", fi6.L0(2131752169), fi6.L0(2131752853), R.drawable.msg2_discussion, new hh0(eVar, (byte) 27));
        f19Var95.h = "tg://settings/appearance/themes/create";
        f19 f19Var96 = new f19(ov7.r5, fi6.L0(2131752815), "bubbleRadiusHeaderRow", fi6.L0(2131752169), R.drawable.msg2_discussion, new hh0(eVar, (byte) 29));
        f19Var96.h = "tg://settings/appearance/message-corners";
        final byte b53 = 0;
        f19 f19Var97 = new f19(ov7.s5, fi6.L0(2131752184), "chatListHeaderRow", fi6.L0(2131752169), R.drawable.msg2_discussion, new Runnable() { // from class: z09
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
                        ms9.n(0, eVar2);
                        break;
                    case 3:
                        ms9.n(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new iya());
                        break;
                    case 15:
                        eVar2.presentFragment(new iya());
                        break;
                    case 16:
                        eVar2.presentFragment(new iya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        iya iyaVar = new iya();
                        iyaVar.s = (byte) 6;
                        iyaVar.h0();
                        eVar2.presentFragment(iyaVar);
                        break;
                    case 19:
                        iya iyaVar2 = new iya();
                        iyaVar2.s = (byte) 2;
                        iyaVar2.h0();
                        eVar2.presentFragment(iyaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        iya iyaVar3 = new iya();
                        iyaVar3.s = (byte) 1;
                        iyaVar3.h0();
                        eVar2.presentFragment(iyaVar3);
                        break;
                    case 22:
                        iya iyaVar4 = new iya();
                        iyaVar4.s = (byte) 4;
                        iyaVar4.h0();
                        eVar2.presentFragment(iyaVar4);
                        break;
                    case 23:
                        iya iyaVar5 = new iya();
                        iyaVar5.s = (byte) 3;
                        iyaVar5.h0();
                        eVar2.presentFragment(iyaVar5);
                        break;
                    case 24:
                        iya iyaVar6 = new iya();
                        iyaVar6.s = (byte) 10;
                        iyaVar6.h0();
                        eVar2.presentFragment(iyaVar6);
                        break;
                    case 25:
                        iya iyaVar7 = new iya();
                        iyaVar7.s = (byte) 11;
                        iyaVar7.h0();
                        eVar2.presentFragment(iyaVar7);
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
        f19 f19Var98 = new f19(ov7.t5, fi6.L0(2131752181), "swipeGestureHeaderRow", fi6.L0(2131752169), R.drawable.msg2_discussion, new Runnable() { // from class: z09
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
                        ms9.n(0, eVar2);
                        break;
                    case 3:
                        ms9.n(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new iya());
                        break;
                    case 15:
                        eVar2.presentFragment(new iya());
                        break;
                    case 16:
                        eVar2.presentFragment(new iya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        iya iyaVar = new iya();
                        iyaVar.s = (byte) 6;
                        iyaVar.h0();
                        eVar2.presentFragment(iyaVar);
                        break;
                    case 19:
                        iya iyaVar2 = new iya();
                        iyaVar2.s = (byte) 2;
                        iyaVar2.h0();
                        eVar2.presentFragment(iyaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        iya iyaVar3 = new iya();
                        iyaVar3.s = (byte) 1;
                        iyaVar3.h0();
                        eVar2.presentFragment(iyaVar3);
                        break;
                    case 22:
                        iya iyaVar4 = new iya();
                        iyaVar4.s = (byte) 4;
                        iyaVar4.h0();
                        eVar2.presentFragment(iyaVar4);
                        break;
                    case 23:
                        iya iyaVar5 = new iya();
                        iyaVar5.s = (byte) 3;
                        iyaVar5.h0();
                        eVar2.presentFragment(iyaVar5);
                        break;
                    case 24:
                        iya iyaVar6 = new iya();
                        iyaVar6.s = (byte) 10;
                        iyaVar6.h0();
                        eVar2.presentFragment(iyaVar6);
                        break;
                    case 25:
                        iya iyaVar7 = new iya();
                        iyaVar7.s = (byte) 11;
                        iyaVar7.h0();
                        eVar2.presentFragment(iyaVar7);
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
        f19 f19Var99 = new f19(ov7.u5, fi6.L0(2131754225), "appIconHeaderRow", fi6.L0(2131752169), R.drawable.msg2_discussion, new Runnable() { // from class: z09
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
                        ms9.n(0, eVar2);
                        break;
                    case 3:
                        ms9.n(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new iya());
                        break;
                    case 15:
                        eVar2.presentFragment(new iya());
                        break;
                    case 16:
                        eVar2.presentFragment(new iya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        iya iyaVar = new iya();
                        iyaVar.s = (byte) 6;
                        iyaVar.h0();
                        eVar2.presentFragment(iyaVar);
                        break;
                    case 19:
                        iya iyaVar2 = new iya();
                        iyaVar2.s = (byte) 2;
                        iyaVar2.h0();
                        eVar2.presentFragment(iyaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        iya iyaVar3 = new iya();
                        iyaVar3.s = (byte) 1;
                        iyaVar3.h0();
                        eVar2.presentFragment(iyaVar3);
                        break;
                    case 22:
                        iya iyaVar4 = new iya();
                        iyaVar4.s = (byte) 4;
                        iyaVar4.h0();
                        eVar2.presentFragment(iyaVar4);
                        break;
                    case 23:
                        iya iyaVar5 = new iya();
                        iyaVar5.s = (byte) 3;
                        iyaVar5.h0();
                        eVar2.presentFragment(iyaVar5);
                        break;
                    case 24:
                        iya iyaVar6 = new iya();
                        iyaVar6.s = (byte) 10;
                        iyaVar6.h0();
                        eVar2.presentFragment(iyaVar6);
                        break;
                    case 25:
                        iya iyaVar7 = new iya();
                        iyaVar7.s = (byte) 11;
                        iyaVar7.h0();
                        eVar2.presentFragment(iyaVar7);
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
        f19Var99.h = "tg://settings/appearance/app-icon";
        final byte b56 = 3;
        f19 f19Var100 = new f19(ov7.b5, fi6.L0(2131753770), fi6.L0(2131752169), R.drawable.msg2_discussion, new Runnable() { // from class: z09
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
                        ms9.n(0, eVar2);
                        break;
                    case 3:
                        ms9.n(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new iya());
                        break;
                    case 15:
                        eVar2.presentFragment(new iya());
                        break;
                    case 16:
                        eVar2.presentFragment(new iya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        iya iyaVar = new iya();
                        iyaVar.s = (byte) 6;
                        iyaVar.h0();
                        eVar2.presentFragment(iyaVar);
                        break;
                    case 19:
                        iya iyaVar2 = new iya();
                        iyaVar2.s = (byte) 2;
                        iyaVar2.h0();
                        eVar2.presentFragment(iyaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        iya iyaVar3 = new iya();
                        iyaVar3.s = (byte) 1;
                        iyaVar3.h0();
                        eVar2.presentFragment(iyaVar3);
                        break;
                    case 22:
                        iya iyaVar4 = new iya();
                        iyaVar4.s = (byte) 4;
                        iyaVar4.h0();
                        eVar2.presentFragment(iyaVar4);
                        break;
                    case 23:
                        iya iyaVar5 = new iya();
                        iyaVar5.s = (byte) 3;
                        iyaVar5.h0();
                        eVar2.presentFragment(iyaVar5);
                        break;
                    case 24:
                        iya iyaVar6 = new iya();
                        iyaVar6.s = (byte) 10;
                        iyaVar6.h0();
                        eVar2.presentFragment(iyaVar6);
                        break;
                    case 25:
                        iya iyaVar7 = new iya();
                        iyaVar7.s = (byte) 11;
                        iyaVar7.h0();
                        eVar2.presentFragment(iyaVar7);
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
        f19 f19Var101 = new f19(ov7.y5, fi6.L0(2131747895), "nextMediaTapRow", fi6.L0(2131752169), R.drawable.msg2_discussion, new Runnable() { // from class: z09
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
                        ms9.n(0, eVar2);
                        break;
                    case 3:
                        ms9.n(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new iya());
                        break;
                    case 15:
                        eVar2.presentFragment(new iya());
                        break;
                    case 16:
                        eVar2.presentFragment(new iya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        iya iyaVar = new iya();
                        iyaVar.s = (byte) 6;
                        iyaVar.h0();
                        eVar2.presentFragment(iyaVar);
                        break;
                    case 19:
                        iya iyaVar2 = new iya();
                        iyaVar2.s = (byte) 2;
                        iyaVar2.h0();
                        eVar2.presentFragment(iyaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        iya iyaVar3 = new iya();
                        iyaVar3.s = (byte) 1;
                        iyaVar3.h0();
                        eVar2.presentFragment(iyaVar3);
                        break;
                    case 22:
                        iya iyaVar4 = new iya();
                        iyaVar4.s = (byte) 4;
                        iyaVar4.h0();
                        eVar2.presentFragment(iyaVar4);
                        break;
                    case 23:
                        iya iyaVar5 = new iya();
                        iyaVar5.s = (byte) 3;
                        iyaVar5.h0();
                        eVar2.presentFragment(iyaVar5);
                        break;
                    case 24:
                        iya iyaVar6 = new iya();
                        iyaVar6.s = (byte) 10;
                        iyaVar6.h0();
                        eVar2.presentFragment(iyaVar6);
                        break;
                    case 25:
                        iya iyaVar7 = new iya();
                        iyaVar7.s = (byte) 11;
                        iyaVar7.h0();
                        eVar2.presentFragment(iyaVar7);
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
        f19Var101.h = "tg://settings/appearance/tap-for-next-media";
        final byte b58 = 6;
        f19 f19Var102 = new f19(ov7.x5, fi6.L0(2131746069), "raiseToListenRow", fi6.L0(2131752169), R.drawable.msg2_discussion, new Runnable() { // from class: z09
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
                        ms9.n(0, eVar2);
                        break;
                    case 3:
                        ms9.n(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new iya());
                        break;
                    case 15:
                        eVar2.presentFragment(new iya());
                        break;
                    case 16:
                        eVar2.presentFragment(new iya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        iya iyaVar = new iya();
                        iyaVar.s = (byte) 6;
                        iyaVar.h0();
                        eVar2.presentFragment(iyaVar);
                        break;
                    case 19:
                        iya iyaVar2 = new iya();
                        iyaVar2.s = (byte) 2;
                        iyaVar2.h0();
                        eVar2.presentFragment(iyaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        iya iyaVar3 = new iya();
                        iyaVar3.s = (byte) 1;
                        iyaVar3.h0();
                        eVar2.presentFragment(iyaVar3);
                        break;
                    case 22:
                        iya iyaVar4 = new iya();
                        iyaVar4.s = (byte) 4;
                        iyaVar4.h0();
                        eVar2.presentFragment(iyaVar4);
                        break;
                    case 23:
                        iya iyaVar5 = new iya();
                        iyaVar5.s = (byte) 3;
                        iyaVar5.h0();
                        eVar2.presentFragment(iyaVar5);
                        break;
                    case 24:
                        iya iyaVar6 = new iya();
                        iyaVar6.s = (byte) 10;
                        iyaVar6.h0();
                        eVar2.presentFragment(iyaVar6);
                        break;
                    case 25:
                        iya iyaVar7 = new iya();
                        iyaVar7.s = (byte) 11;
                        iyaVar7.h0();
                        eVar2.presentFragment(iyaVar7);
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
        f19Var102.h = "tg://settings/data/raise-to-listen";
        final byte b59 = 7;
        f19 f19Var103 = new f19(ov7.g5, fi6.L0(2131746067), "raiseToSpeakRow", fi6.L0(2131752169), R.drawable.msg2_discussion, new Runnable() { // from class: z09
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
                        ms9.n(0, eVar2);
                        break;
                    case 3:
                        ms9.n(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new iya());
                        break;
                    case 15:
                        eVar2.presentFragment(new iya());
                        break;
                    case 16:
                        eVar2.presentFragment(new iya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        iya iyaVar = new iya();
                        iyaVar.s = (byte) 6;
                        iyaVar.h0();
                        eVar2.presentFragment(iyaVar);
                        break;
                    case 19:
                        iya iyaVar2 = new iya();
                        iyaVar2.s = (byte) 2;
                        iyaVar2.h0();
                        eVar2.presentFragment(iyaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        iya iyaVar3 = new iya();
                        iyaVar3.s = (byte) 1;
                        iyaVar3.h0();
                        eVar2.presentFragment(iyaVar3);
                        break;
                    case 22:
                        iya iyaVar4 = new iya();
                        iyaVar4.s = (byte) 4;
                        iyaVar4.h0();
                        eVar2.presentFragment(iyaVar4);
                        break;
                    case 23:
                        iya iyaVar5 = new iya();
                        iyaVar5.s = (byte) 3;
                        iyaVar5.h0();
                        eVar2.presentFragment(iyaVar5);
                        break;
                    case 24:
                        iya iyaVar6 = new iya();
                        iyaVar6.s = (byte) 10;
                        iyaVar6.h0();
                        eVar2.presentFragment(iyaVar6);
                        break;
                    case 25:
                        iya iyaVar7 = new iya();
                        iyaVar7.s = (byte) 11;
                        iyaVar7.h0();
                        eVar2.presentFragment(iyaVar7);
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
        f19Var103.h = "tg://settings/data/raise-to-speak";
        final byte b60 = 8;
        f19 f19Var104 = new f19(ov7.w5, fi6.L0(2131747074), "pauseOnMediaRow", fi6.L0(2131752169), R.drawable.msg2_discussion, new Runnable() { // from class: z09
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
                        ms9.n(0, eVar2);
                        break;
                    case 3:
                        ms9.n(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new iya());
                        break;
                    case 15:
                        eVar2.presentFragment(new iya());
                        break;
                    case 16:
                        eVar2.presentFragment(new iya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        iya iyaVar = new iya();
                        iyaVar.s = (byte) 6;
                        iyaVar.h0();
                        eVar2.presentFragment(iyaVar);
                        break;
                    case 19:
                        iya iyaVar2 = new iya();
                        iyaVar2.s = (byte) 2;
                        iyaVar2.h0();
                        eVar2.presentFragment(iyaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        iya iyaVar3 = new iya();
                        iyaVar3.s = (byte) 1;
                        iyaVar3.h0();
                        eVar2.presentFragment(iyaVar3);
                        break;
                    case 22:
                        iya iyaVar4 = new iya();
                        iyaVar4.s = (byte) 4;
                        iyaVar4.h0();
                        eVar2.presentFragment(iyaVar4);
                        break;
                    case 23:
                        iya iyaVar5 = new iya();
                        iyaVar5.s = (byte) 3;
                        iyaVar5.h0();
                        eVar2.presentFragment(iyaVar5);
                        break;
                    case 24:
                        iya iyaVar6 = new iya();
                        iyaVar6.s = (byte) 10;
                        iyaVar6.h0();
                        eVar2.presentFragment(iyaVar6);
                        break;
                    case 25:
                        iya iyaVar7 = new iya();
                        iyaVar7.s = (byte) 11;
                        iyaVar7.h0();
                        eVar2.presentFragment(iyaVar7);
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
        f19Var104.h = "tg://settings/data/pause-music";
        final byte b61 = 10;
        f19 f19Var105 = new f19(ov7.v5, fi6.L0(2131748150), "bluetoothScoRow", fi6.L0(2131752169), R.drawable.msg2_discussion, new Runnable() { // from class: z09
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
                        ms9.n(0, eVar2);
                        break;
                    case 3:
                        ms9.n(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new iya());
                        break;
                    case 15:
                        eVar2.presentFragment(new iya());
                        break;
                    case 16:
                        eVar2.presentFragment(new iya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        iya iyaVar = new iya();
                        iyaVar.s = (byte) 6;
                        iyaVar.h0();
                        eVar2.presentFragment(iyaVar);
                        break;
                    case 19:
                        iya iyaVar2 = new iya();
                        iyaVar2.s = (byte) 2;
                        iyaVar2.h0();
                        eVar2.presentFragment(iyaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        iya iyaVar3 = new iya();
                        iyaVar3.s = (byte) 1;
                        iyaVar3.h0();
                        eVar2.presentFragment(iyaVar3);
                        break;
                    case 22:
                        iya iyaVar4 = new iya();
                        iyaVar4.s = (byte) 4;
                        iyaVar4.h0();
                        eVar2.presentFragment(iyaVar4);
                        break;
                    case 23:
                        iya iyaVar5 = new iya();
                        iyaVar5.s = (byte) 3;
                        iyaVar5.h0();
                        eVar2.presentFragment(iyaVar5);
                        break;
                    case 24:
                        iya iyaVar6 = new iya();
                        iyaVar6.s = (byte) 10;
                        iyaVar6.h0();
                        eVar2.presentFragment(iyaVar6);
                        break;
                    case 25:
                        iya iyaVar7 = new iya();
                        iyaVar7.s = (byte) 11;
                        iyaVar7.h0();
                        eVar2.presentFragment(iyaVar7);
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
        f19 f19Var106 = new f19(ov7.e5, fi6.L0(2131751397), "directShareRow", fi6.L0(2131752169), R.drawable.msg2_discussion, new Runnable() { // from class: z09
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
                        ms9.n(0, eVar2);
                        break;
                    case 3:
                        ms9.n(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new iya());
                        break;
                    case 15:
                        eVar2.presentFragment(new iya());
                        break;
                    case 16:
                        eVar2.presentFragment(new iya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        iya iyaVar = new iya();
                        iyaVar.s = (byte) 6;
                        iyaVar.h0();
                        eVar2.presentFragment(iyaVar);
                        break;
                    case 19:
                        iya iyaVar2 = new iya();
                        iyaVar2.s = (byte) 2;
                        iyaVar2.h0();
                        eVar2.presentFragment(iyaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        iya iyaVar3 = new iya();
                        iyaVar3.s = (byte) 1;
                        iyaVar3.h0();
                        eVar2.presentFragment(iyaVar3);
                        break;
                    case 22:
                        iya iyaVar4 = new iya();
                        iyaVar4.s = (byte) 4;
                        iyaVar4.h0();
                        eVar2.presentFragment(iyaVar4);
                        break;
                    case 23:
                        iya iyaVar5 = new iya();
                        iyaVar5.s = (byte) 3;
                        iyaVar5.h0();
                        eVar2.presentFragment(iyaVar5);
                        break;
                    case 24:
                        iya iyaVar6 = new iya();
                        iyaVar6.s = (byte) 10;
                        iyaVar6.h0();
                        eVar2.presentFragment(iyaVar6);
                        break;
                    case 25:
                        iya iyaVar7 = new iya();
                        iyaVar7.s = (byte) 11;
                        iyaVar7.h0();
                        eVar2.presentFragment(iyaVar7);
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
        f19 f19Var107 = new f19(ov7.h5, fi6.L0(2131745266), "sendByEnterRow", fi6.L0(2131752169), R.drawable.msg2_discussion, new Runnable() { // from class: z09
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
                        ms9.n(0, eVar2);
                        break;
                    case 3:
                        ms9.n(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new iya());
                        break;
                    case 15:
                        eVar2.presentFragment(new iya());
                        break;
                    case 16:
                        eVar2.presentFragment(new iya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        iya iyaVar = new iya();
                        iyaVar.s = (byte) 6;
                        iyaVar.h0();
                        eVar2.presentFragment(iyaVar);
                        break;
                    case 19:
                        iya iyaVar2 = new iya();
                        iyaVar2.s = (byte) 2;
                        iyaVar2.h0();
                        eVar2.presentFragment(iyaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        iya iyaVar3 = new iya();
                        iyaVar3.s = (byte) 1;
                        iyaVar3.h0();
                        eVar2.presentFragment(iyaVar3);
                        break;
                    case 22:
                        iya iyaVar4 = new iya();
                        iyaVar4.s = (byte) 4;
                        iyaVar4.h0();
                        eVar2.presentFragment(iyaVar4);
                        break;
                    case 23:
                        iya iyaVar5 = new iya();
                        iyaVar5.s = (byte) 3;
                        iyaVar5.h0();
                        eVar2.presentFragment(iyaVar5);
                        break;
                    case 24:
                        iya iyaVar6 = new iya();
                        iyaVar6.s = (byte) 10;
                        iyaVar6.h0();
                        eVar2.presentFragment(iyaVar6);
                        break;
                    case 25:
                        iya iyaVar7 = new iya();
                        iyaVar7.s = (byte) 11;
                        iyaVar7.h0();
                        eVar2.presentFragment(iyaVar7);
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
        f19 f19Var108 = new f19(ov7.o5, fi6.L0(2131751326), "distanceRow", fi6.L0(2131752169), R.drawable.msg2_discussion, new Runnable() { // from class: z09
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
                        ms9.n(0, eVar2);
                        break;
                    case 3:
                        ms9.n(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new iya());
                        break;
                    case 15:
                        eVar2.presentFragment(new iya());
                        break;
                    case 16:
                        eVar2.presentFragment(new iya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        iya iyaVar = new iya();
                        iyaVar.s = (byte) 6;
                        iyaVar.h0();
                        eVar2.presentFragment(iyaVar);
                        break;
                    case 19:
                        iya iyaVar2 = new iya();
                        iyaVar2.s = (byte) 2;
                        iyaVar2.h0();
                        eVar2.presentFragment(iyaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        iya iyaVar3 = new iya();
                        iyaVar3.s = (byte) 1;
                        iyaVar3.h0();
                        eVar2.presentFragment(iyaVar3);
                        break;
                    case 22:
                        iya iyaVar4 = new iya();
                        iyaVar4.s = (byte) 4;
                        iyaVar4.h0();
                        eVar2.presentFragment(iyaVar4);
                        break;
                    case 23:
                        iya iyaVar5 = new iya();
                        iyaVar5.s = (byte) 3;
                        iyaVar5.h0();
                        eVar2.presentFragment(iyaVar5);
                        break;
                    case 24:
                        iya iyaVar6 = new iya();
                        iyaVar6.s = (byte) 10;
                        iyaVar6.h0();
                        eVar2.presentFragment(iyaVar6);
                        break;
                    case 25:
                        iya iyaVar7 = new iya();
                        iyaVar7.s = (byte) 11;
                        iyaVar7.h0();
                        eVar2.presentFragment(iyaVar7);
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
        f19 f19Var109 = new f19(1000, fi6.L0(2131744864), fi6.L0(2131752169), R.drawable.msg2_speech, new Runnable() { // from class: z09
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
                        ms9.n(0, eVar2);
                        break;
                    case 3:
                        ms9.n(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new iya());
                        break;
                    case 15:
                        eVar2.presentFragment(new iya());
                        break;
                    case 16:
                        eVar2.presentFragment(new iya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        iya iyaVar = new iya();
                        iyaVar.s = (byte) 6;
                        iyaVar.h0();
                        eVar2.presentFragment(iyaVar);
                        break;
                    case 19:
                        iya iyaVar2 = new iya();
                        iyaVar2.s = (byte) 2;
                        iyaVar2.h0();
                        eVar2.presentFragment(iyaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        iya iyaVar3 = new iya();
                        iyaVar3.s = (byte) 1;
                        iyaVar3.h0();
                        eVar2.presentFragment(iyaVar3);
                        break;
                    case 22:
                        iya iyaVar4 = new iya();
                        iyaVar4.s = (byte) 4;
                        iyaVar4.h0();
                        eVar2.presentFragment(iyaVar4);
                        break;
                    case 23:
                        iya iyaVar5 = new iya();
                        iyaVar5.s = (byte) 3;
                        iyaVar5.h0();
                        eVar2.presentFragment(iyaVar5);
                        break;
                    case 24:
                        iya iyaVar6 = new iya();
                        iyaVar6.s = (byte) 10;
                        iyaVar6.h0();
                        eVar2.presentFragment(iyaVar6);
                        break;
                    case 25:
                        iya iyaVar7 = new iya();
                        iyaVar7.s = (byte) 11;
                        iyaVar7.h0();
                        eVar2.presentFragment(iyaVar7);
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
        f19 f19Var110 = new f19(1001, fi6.L0(2131744861), null, fi6.L0(2131752169), fi6.L0(2131744864), R.drawable.msg2_speech, new Runnable() { // from class: z09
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
                        ms9.n(0, eVar2);
                        break;
                    case 3:
                        ms9.n(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new iya());
                        break;
                    case 15:
                        eVar2.presentFragment(new iya());
                        break;
                    case 16:
                        eVar2.presentFragment(new iya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        iya iyaVar = new iya();
                        iyaVar.s = (byte) 6;
                        iyaVar.h0();
                        eVar2.presentFragment(iyaVar);
                        break;
                    case 19:
                        iya iyaVar2 = new iya();
                        iyaVar2.s = (byte) 2;
                        iyaVar2.h0();
                        eVar2.presentFragment(iyaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        iya iyaVar3 = new iya();
                        iyaVar3.s = (byte) 1;
                        iyaVar3.h0();
                        eVar2.presentFragment(iyaVar3);
                        break;
                    case 22:
                        iya iyaVar4 = new iya();
                        iyaVar4.s = (byte) 4;
                        iyaVar4.h0();
                        eVar2.presentFragment(iyaVar4);
                        break;
                    case 23:
                        iya iyaVar5 = new iya();
                        iyaVar5.s = (byte) 3;
                        iyaVar5.h0();
                        eVar2.presentFragment(iyaVar5);
                        break;
                    case 24:
                        iya iyaVar6 = new iya();
                        iyaVar6.s = (byte) 10;
                        iyaVar6.h0();
                        eVar2.presentFragment(iyaVar6);
                        break;
                    case 25:
                        iya iyaVar7 = new iya();
                        iyaVar7.s = (byte) 11;
                        iyaVar7.h0();
                        eVar2.presentFragment(iyaVar7);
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
        f19 f19Var111 = new f19(1002, fi6.L0(2131744895), null, fi6.L0(2131752169), fi6.L0(2131744864), R.drawable.msg2_speech, new Runnable() { // from class: z09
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
                        ms9.n(0, eVar2);
                        break;
                    case 3:
                        ms9.n(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new iya());
                        break;
                    case 15:
                        eVar2.presentFragment(new iya());
                        break;
                    case 16:
                        eVar2.presentFragment(new iya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        iya iyaVar = new iya();
                        iyaVar.s = (byte) 6;
                        iyaVar.h0();
                        eVar2.presentFragment(iyaVar);
                        break;
                    case 19:
                        iya iyaVar2 = new iya();
                        iyaVar2.s = (byte) 2;
                        iyaVar2.h0();
                        eVar2.presentFragment(iyaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        iya iyaVar3 = new iya();
                        iyaVar3.s = (byte) 1;
                        iyaVar3.h0();
                        eVar2.presentFragment(iyaVar3);
                        break;
                    case 22:
                        iya iyaVar4 = new iya();
                        iyaVar4.s = (byte) 4;
                        iyaVar4.h0();
                        eVar2.presentFragment(iyaVar4);
                        break;
                    case 23:
                        iya iyaVar5 = new iya();
                        iyaVar5.s = (byte) 3;
                        iyaVar5.h0();
                        eVar2.presentFragment(iyaVar5);
                        break;
                    case 24:
                        iya iyaVar6 = new iya();
                        iyaVar6.s = (byte) 10;
                        iyaVar6.h0();
                        eVar2.presentFragment(iyaVar6);
                        break;
                    case 25:
                        iya iyaVar7 = new iya();
                        iyaVar7.s = (byte) 11;
                        iyaVar7.h0();
                        eVar2.presentFragment(iyaVar7);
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
        f19 f19Var112 = new f19(1003, fi6.L0(2131744869), null, fi6.L0(2131752169), fi6.L0(2131744864), R.drawable.msg2_speech, new Runnable() { // from class: z09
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
                        ms9.n(0, eVar2);
                        break;
                    case 3:
                        ms9.n(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new iya());
                        break;
                    case 15:
                        eVar2.presentFragment(new iya());
                        break;
                    case 16:
                        eVar2.presentFragment(new iya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        iya iyaVar = new iya();
                        iyaVar.s = (byte) 6;
                        iyaVar.h0();
                        eVar2.presentFragment(iyaVar);
                        break;
                    case 19:
                        iya iyaVar2 = new iya();
                        iyaVar2.s = (byte) 2;
                        iyaVar2.h0();
                        eVar2.presentFragment(iyaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        iya iyaVar3 = new iya();
                        iyaVar3.s = (byte) 1;
                        iyaVar3.h0();
                        eVar2.presentFragment(iyaVar3);
                        break;
                    case 22:
                        iya iyaVar4 = new iya();
                        iyaVar4.s = (byte) 4;
                        iyaVar4.h0();
                        eVar2.presentFragment(iyaVar4);
                        break;
                    case 23:
                        iya iyaVar5 = new iya();
                        iyaVar5.s = (byte) 3;
                        iyaVar5.h0();
                        eVar2.presentFragment(iyaVar5);
                        break;
                    case 24:
                        iya iyaVar6 = new iya();
                        iyaVar6.s = (byte) 10;
                        iyaVar6.h0();
                        eVar2.presentFragment(iyaVar6);
                        break;
                    case 25:
                        iya iyaVar7 = new iya();
                        iyaVar7.s = (byte) 11;
                        iyaVar7.h0();
                        eVar2.presentFragment(iyaVar7);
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
        f19 f19Var113 = new f19(1004, fi6.L0(2131744877), null, fi6.L0(2131752169), fi6.L0(2131744864), R.drawable.msg2_speech, new Runnable() { // from class: z09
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
                        ms9.n(0, eVar2);
                        break;
                    case 3:
                        ms9.n(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new iya());
                        break;
                    case 15:
                        eVar2.presentFragment(new iya());
                        break;
                    case 16:
                        eVar2.presentFragment(new iya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        iya iyaVar = new iya();
                        iyaVar.s = (byte) 6;
                        iyaVar.h0();
                        eVar2.presentFragment(iyaVar);
                        break;
                    case 19:
                        iya iyaVar2 = new iya();
                        iyaVar2.s = (byte) 2;
                        iyaVar2.h0();
                        eVar2.presentFragment(iyaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        iya iyaVar3 = new iya();
                        iyaVar3.s = (byte) 1;
                        iyaVar3.h0();
                        eVar2.presentFragment(iyaVar3);
                        break;
                    case 22:
                        iya iyaVar4 = new iya();
                        iyaVar4.s = (byte) 4;
                        iyaVar4.h0();
                        eVar2.presentFragment(iyaVar4);
                        break;
                    case 23:
                        iya iyaVar5 = new iya();
                        iyaVar5.s = (byte) 3;
                        iyaVar5.h0();
                        eVar2.presentFragment(iyaVar5);
                        break;
                    case 24:
                        iya iyaVar6 = new iya();
                        iyaVar6.s = (byte) 10;
                        iyaVar6.h0();
                        eVar2.presentFragment(iyaVar6);
                        break;
                    case 25:
                        iya iyaVar7 = new iya();
                        iyaVar7.s = (byte) 11;
                        iyaVar7.h0();
                        eVar2.presentFragment(iyaVar7);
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
        f19 f19Var114 = new f19(1005, fi6.L0(2131744896), null, fi6.L0(2131752169), fi6.L0(2131744864), R.drawable.msg2_speech, new Runnable() { // from class: z09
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
                        ms9.n(0, eVar2);
                        break;
                    case 3:
                        ms9.n(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new iya());
                        break;
                    case 15:
                        eVar2.presentFragment(new iya());
                        break;
                    case 16:
                        eVar2.presentFragment(new iya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        iya iyaVar = new iya();
                        iyaVar.s = (byte) 6;
                        iyaVar.h0();
                        eVar2.presentFragment(iyaVar);
                        break;
                    case 19:
                        iya iyaVar2 = new iya();
                        iyaVar2.s = (byte) 2;
                        iyaVar2.h0();
                        eVar2.presentFragment(iyaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        iya iyaVar3 = new iya();
                        iyaVar3.s = (byte) 1;
                        iyaVar3.h0();
                        eVar2.presentFragment(iyaVar3);
                        break;
                    case 22:
                        iya iyaVar4 = new iya();
                        iyaVar4.s = (byte) 4;
                        iyaVar4.h0();
                        eVar2.presentFragment(iyaVar4);
                        break;
                    case 23:
                        iya iyaVar5 = new iya();
                        iyaVar5.s = (byte) 3;
                        iyaVar5.h0();
                        eVar2.presentFragment(iyaVar5);
                        break;
                    case 24:
                        iya iyaVar6 = new iya();
                        iyaVar6.s = (byte) 10;
                        iyaVar6.h0();
                        eVar2.presentFragment(iyaVar6);
                        break;
                    case 25:
                        iya iyaVar7 = new iya();
                        iyaVar7.s = (byte) 11;
                        iyaVar7.h0();
                        eVar2.presentFragment(iyaVar7);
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
        f19 f19Var115 = new f19(1006, fi6.L0(2131744894), null, fi6.L0(2131752169), fi6.L0(2131744864), R.drawable.msg2_speech, new Runnable() { // from class: z09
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
                        ms9.n(0, eVar2);
                        break;
                    case 3:
                        ms9.n(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new iya());
                        break;
                    case 15:
                        eVar2.presentFragment(new iya());
                        break;
                    case 16:
                        eVar2.presentFragment(new iya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        iya iyaVar = new iya();
                        iyaVar.s = (byte) 6;
                        iyaVar.h0();
                        eVar2.presentFragment(iyaVar);
                        break;
                    case 19:
                        iya iyaVar2 = new iya();
                        iyaVar2.s = (byte) 2;
                        iyaVar2.h0();
                        eVar2.presentFragment(iyaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        iya iyaVar3 = new iya();
                        iyaVar3.s = (byte) 1;
                        iyaVar3.h0();
                        eVar2.presentFragment(iyaVar3);
                        break;
                    case 22:
                        iya iyaVar4 = new iya();
                        iyaVar4.s = (byte) 4;
                        iyaVar4.h0();
                        eVar2.presentFragment(iyaVar4);
                        break;
                    case 23:
                        iya iyaVar5 = new iya();
                        iyaVar5.s = (byte) 3;
                        iyaVar5.h0();
                        eVar2.presentFragment(iyaVar5);
                        break;
                    case 24:
                        iya iyaVar6 = new iya();
                        iyaVar6.s = (byte) 10;
                        iyaVar6.h0();
                        eVar2.presentFragment(iyaVar6);
                        break;
                    case 25:
                        iya iyaVar7 = new iya();
                        iyaVar7.s = (byte) 11;
                        iyaVar7.h0();
                        eVar2.presentFragment(iyaVar7);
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
        f19 f19Var116 = new f19(1007, fi6.L0(2131744838), null, fi6.L0(2131752169), fi6.L0(2131744864), R.drawable.msg2_speech, new Runnable() { // from class: z09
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
                        ms9.n(0, eVar2);
                        break;
                    case 3:
                        ms9.n(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new iya());
                        break;
                    case 15:
                        eVar2.presentFragment(new iya());
                        break;
                    case 16:
                        eVar2.presentFragment(new iya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        iya iyaVar = new iya();
                        iyaVar.s = (byte) 6;
                        iyaVar.h0();
                        eVar2.presentFragment(iyaVar);
                        break;
                    case 19:
                        iya iyaVar2 = new iya();
                        iyaVar2.s = (byte) 2;
                        iyaVar2.h0();
                        eVar2.presentFragment(iyaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        iya iyaVar3 = new iya();
                        iyaVar3.s = (byte) 1;
                        iyaVar3.h0();
                        eVar2.presentFragment(iyaVar3);
                        break;
                    case 22:
                        iya iyaVar4 = new iya();
                        iyaVar4.s = (byte) 4;
                        iyaVar4.h0();
                        eVar2.presentFragment(iyaVar4);
                        break;
                    case 23:
                        iya iyaVar5 = new iya();
                        iyaVar5.s = (byte) 3;
                        iyaVar5.h0();
                        eVar2.presentFragment(iyaVar5);
                        break;
                    case 24:
                        iya iyaVar6 = new iya();
                        iyaVar6.s = (byte) 10;
                        iyaVar6.h0();
                        eVar2.presentFragment(iyaVar6);
                        break;
                    case 25:
                        iya iyaVar7 = new iya();
                        iyaVar7.s = (byte) 11;
                        iyaVar7.h0();
                        eVar2.presentFragment(iyaVar7);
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
        f19 f19Var117 = new f19(1008, fi6.L0(2131744836), null, fi6.L0(2131752169), fi6.L0(2131744864), R.drawable.msg2_speech, new Runnable() { // from class: z09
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
                        ms9.n(0, eVar2);
                        break;
                    case 3:
                        ms9.n(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new iya());
                        break;
                    case 15:
                        eVar2.presentFragment(new iya());
                        break;
                    case 16:
                        eVar2.presentFragment(new iya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        iya iyaVar = new iya();
                        iyaVar.s = (byte) 6;
                        iyaVar.h0();
                        eVar2.presentFragment(iyaVar);
                        break;
                    case 19:
                        iya iyaVar2 = new iya();
                        iyaVar2.s = (byte) 2;
                        iyaVar2.h0();
                        eVar2.presentFragment(iyaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        iya iyaVar3 = new iya();
                        iyaVar3.s = (byte) 1;
                        iyaVar3.h0();
                        eVar2.presentFragment(iyaVar3);
                        break;
                    case 22:
                        iya iyaVar4 = new iya();
                        iyaVar4.s = (byte) 4;
                        iyaVar4.h0();
                        eVar2.presentFragment(iyaVar4);
                        break;
                    case 23:
                        iya iyaVar5 = new iya();
                        iyaVar5.s = (byte) 3;
                        iyaVar5.h0();
                        eVar2.presentFragment(iyaVar5);
                        break;
                    case 24:
                        iya iyaVar6 = new iya();
                        iyaVar6.s = (byte) 10;
                        iyaVar6.h0();
                        eVar2.presentFragment(iyaVar6);
                        break;
                    case 25:
                        iya iyaVar7 = new iya();
                        iyaVar7.s = (byte) 11;
                        iyaVar7.h0();
                        eVar2.presentFragment(iyaVar7);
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
        f19 f19Var118 = new f19(1009, fi6.L0(2131744840), null, fi6.L0(2131752169), fi6.L0(2131744864), R.drawable.msg2_speech, new Runnable() { // from class: z09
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
                        ms9.n(0, eVar2);
                        break;
                    case 3:
                        ms9.n(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new iya());
                        break;
                    case 15:
                        eVar2.presentFragment(new iya());
                        break;
                    case 16:
                        eVar2.presentFragment(new iya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        iya iyaVar = new iya();
                        iyaVar.s = (byte) 6;
                        iyaVar.h0();
                        eVar2.presentFragment(iyaVar);
                        break;
                    case 19:
                        iya iyaVar2 = new iya();
                        iyaVar2.s = (byte) 2;
                        iyaVar2.h0();
                        eVar2.presentFragment(iyaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        iya iyaVar3 = new iya();
                        iyaVar3.s = (byte) 1;
                        iyaVar3.h0();
                        eVar2.presentFragment(iyaVar3);
                        break;
                    case 22:
                        iya iyaVar4 = new iya();
                        iyaVar4.s = (byte) 4;
                        iyaVar4.h0();
                        eVar2.presentFragment(iyaVar4);
                        break;
                    case 23:
                        iya iyaVar5 = new iya();
                        iyaVar5.s = (byte) 3;
                        iyaVar5.h0();
                        eVar2.presentFragment(iyaVar5);
                        break;
                    case 24:
                        iya iyaVar6 = new iya();
                        iyaVar6.s = (byte) 10;
                        iyaVar6.h0();
                        eVar2.presentFragment(iyaVar6);
                        break;
                    case 25:
                        iya iyaVar7 = new iya();
                        iyaVar7.s = (byte) 11;
                        iyaVar7.h0();
                        eVar2.presentFragment(iyaVar7);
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
        f19 f19Var119 = new f19(600, fi6.L0(2131744417), R.drawable.msg2_sticker, new Runnable() { // from class: z09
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
                        ms9.n(0, eVar2);
                        break;
                    case 3:
                        ms9.n(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new iya());
                        break;
                    case 15:
                        eVar2.presentFragment(new iya());
                        break;
                    case 16:
                        eVar2.presentFragment(new iya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        iya iyaVar = new iya();
                        iyaVar.s = (byte) 6;
                        iyaVar.h0();
                        eVar2.presentFragment(iyaVar);
                        break;
                    case 19:
                        iya iyaVar2 = new iya();
                        iyaVar2.s = (byte) 2;
                        iyaVar2.h0();
                        eVar2.presentFragment(iyaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        iya iyaVar3 = new iya();
                        iyaVar3.s = (byte) 1;
                        iyaVar3.h0();
                        eVar2.presentFragment(iyaVar3);
                        break;
                    case 22:
                        iya iyaVar4 = new iya();
                        iyaVar4.s = (byte) 4;
                        iyaVar4.h0();
                        eVar2.presentFragment(iyaVar4);
                        break;
                    case 23:
                        iya iyaVar5 = new iya();
                        iyaVar5.s = (byte) 3;
                        iyaVar5.h0();
                        eVar2.presentFragment(iyaVar5);
                        break;
                    case 24:
                        iya iyaVar6 = new iya();
                        iyaVar6.s = (byte) 10;
                        iyaVar6.h0();
                        eVar2.presentFragment(iyaVar6);
                        break;
                    case 25:
                        iya iyaVar7 = new iya();
                        iyaVar7.s = (byte) 11;
                        iyaVar7.h0();
                        eVar2.presentFragment(iyaVar7);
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
        f19Var119.h = "tg://settings/appearance/stickers-and-emoji";
        final byte b76 = 27;
        f19 f19Var120 = new f19(601, fi6.L0(2131743958), "suggestRow", fi6.L0(2131744417), R.drawable.msg2_sticker, new Runnable() { // from class: z09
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
                        ms9.n(0, eVar2);
                        break;
                    case 3:
                        ms9.n(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new iya());
                        break;
                    case 15:
                        eVar2.presentFragment(new iya());
                        break;
                    case 16:
                        eVar2.presentFragment(new iya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        iya iyaVar = new iya();
                        iyaVar.s = (byte) 6;
                        iyaVar.h0();
                        eVar2.presentFragment(iyaVar);
                        break;
                    case 19:
                        iya iyaVar2 = new iya();
                        iyaVar2.s = (byte) 2;
                        iyaVar2.h0();
                        eVar2.presentFragment(iyaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        iya iyaVar3 = new iya();
                        iyaVar3.s = (byte) 1;
                        iyaVar3.h0();
                        eVar2.presentFragment(iyaVar3);
                        break;
                    case 22:
                        iya iyaVar4 = new iya();
                        iyaVar4.s = (byte) 4;
                        iyaVar4.h0();
                        eVar2.presentFragment(iyaVar4);
                        break;
                    case 23:
                        iya iyaVar5 = new iya();
                        iyaVar5.s = (byte) 3;
                        iyaVar5.h0();
                        eVar2.presentFragment(iyaVar5);
                        break;
                    case 24:
                        iya iyaVar6 = new iya();
                        iyaVar6.s = (byte) 10;
                        iyaVar6.h0();
                        eVar2.presentFragment(iyaVar6);
                        break;
                    case 25:
                        iya iyaVar7 = new iya();
                        iyaVar7.s = (byte) 11;
                        iyaVar7.h0();
                        eVar2.presentFragment(iyaVar7);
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
        f19 f19Var121 = new f19(602, fi6.L0(2131750792), "featuredStickersHeaderRow", fi6.L0(2131744417), R.drawable.msg2_sticker, new Runnable() { // from class: z09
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
                        ms9.n(0, eVar2);
                        break;
                    case 3:
                        ms9.n(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new iya());
                        break;
                    case 15:
                        eVar2.presentFragment(new iya());
                        break;
                    case 16:
                        eVar2.presentFragment(new iya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        iya iyaVar = new iya();
                        iyaVar.s = (byte) 6;
                        iyaVar.h0();
                        eVar2.presentFragment(iyaVar);
                        break;
                    case 19:
                        iya iyaVar2 = new iya();
                        iyaVar2.s = (byte) 2;
                        iyaVar2.h0();
                        eVar2.presentFragment(iyaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        iya iyaVar3 = new iya();
                        iyaVar3.s = (byte) 1;
                        iyaVar3.h0();
                        eVar2.presentFragment(iyaVar3);
                        break;
                    case 22:
                        iya iyaVar4 = new iya();
                        iyaVar4.s = (byte) 4;
                        iyaVar4.h0();
                        eVar2.presentFragment(iyaVar4);
                        break;
                    case 23:
                        iya iyaVar5 = new iya();
                        iyaVar5.s = (byte) 3;
                        iyaVar5.h0();
                        eVar2.presentFragment(iyaVar5);
                        break;
                    case 24:
                        iya iyaVar6 = new iya();
                        iyaVar6.s = (byte) 10;
                        iyaVar6.h0();
                        eVar2.presentFragment(iyaVar6);
                        break;
                    case 25:
                        iya iyaVar7 = new iya();
                        iyaVar7.s = (byte) 11;
                        iyaVar7.h0();
                        eVar2.presentFragment(iyaVar7);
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
        f19 f19Var122 = new f19(603, fi6.L0(2131748397), null, fi6.L0(2131744417), R.drawable.msg2_sticker, new Runnable() { // from class: a19
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b78;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        ot8 ot8Var = new ot8(eVar2, 0, false);
                        ot8Var.A0();
                        eVar2.showDialog(ot8Var);
                        break;
                    case 1:
                        ot8 ot8Var2 = new ot8(eVar2, 11, false);
                        ot8Var2.A0();
                        eVar2.showDialog(ot8Var2);
                        break;
                    case 2:
                        ot8 ot8Var3 = new ot8(eVar2, 1, false);
                        ot8Var3.A0();
                        eVar2.showDialog(ot8Var3);
                        break;
                    case 3:
                        ot8 ot8Var4 = new ot8(eVar2, 2, false);
                        ot8Var4.A0();
                        eVar2.showDialog(ot8Var4);
                        break;
                    case 4:
                        ot8 ot8Var5 = new ot8(eVar2, 8, false);
                        ot8Var5.A0();
                        eVar2.showDialog(ot8Var5);
                        break;
                    case 5:
                        ot8 ot8Var6 = new ot8(eVar2, 3, false);
                        ot8Var6.A0();
                        eVar2.showDialog(ot8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        ot8 ot8Var7 = new ot8(eVar2, 4, false);
                        ot8Var7.A0();
                        eVar2.showDialog(ot8Var7);
                        break;
                    case 8:
                        ot8 ot8Var8 = new ot8(eVar2, 5, false);
                        ot8Var8.A0();
                        eVar2.showDialog(ot8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        ot8 ot8Var9 = new ot8(eVar2, 9, false);
                        ot8Var9.A0();
                        eVar2.showDialog(ot8Var9);
                        break;
                    case 11:
                        ot8 ot8Var10 = new ot8(eVar2, 6, false);
                        ot8Var10.A0();
                        eVar2.showDialog(ot8Var10);
                        break;
                    case 12:
                        ot8 ot8Var11 = new ot8(eVar2, 7, false);
                        ot8Var11.A0();
                        eVar2.showDialog(ot8Var11);
                        break;
                    case 13:
                        ot8 ot8Var12 = new ot8(eVar2, 10, false);
                        ot8Var12.A0();
                        eVar2.showDialog(ot8Var12);
                        break;
                    case 14:
                        ot8 ot8Var13 = new ot8(eVar2, 12, false);
                        ot8Var13.A0();
                        eVar2.showDialog(ot8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new ef6());
                        break;
                    case 16:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.b0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        break;
                    case 18:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(3);
                        ef6Var2.b0(1);
                        break;
                    case 19:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.c0(3);
                        ef6Var3.b0(2);
                        break;
                    case 20:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.c0(28700);
                        ef6Var5.b0(16388);
                        break;
                    case 23:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        ef6Var6.c0(28700);
                        ef6Var6.b0(8200);
                        break;
                    case 24:
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(28700);
                        ef6Var7.b0(4112);
                        break;
                    case 25:
                        ef6 ef6Var8 = new ef6();
                        eVar2.presentFragment(ef6Var8);
                        ef6Var8.b0(360928);
                        break;
                    case 26:
                        ef6 ef6Var9 = new ef6();
                        eVar2.presentFragment(ef6Var9);
                        ef6Var9.c0(360928);
                        ef6Var9.b0(32);
                        break;
                    case 27:
                        ef6 ef6Var10 = new ef6();
                        eVar2.presentFragment(ef6Var10);
                        ef6Var10.c0(360928);
                        ef6Var10.b0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        break;
                    default:
                        ef6 ef6Var11 = new ef6();
                        eVar2.presentFragment(ef6Var11);
                        ef6Var11.c0(360928);
                        ef6Var11.b0(128);
                        break;
                }
            }
        });
        final byte b79 = 17;
        f19 f19Var123 = new f19(604, fi6.L0(2131754113), null, fi6.L0(2131744417), R.drawable.msg2_sticker, new Runnable() { // from class: a19
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b79;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        ot8 ot8Var = new ot8(eVar2, 0, false);
                        ot8Var.A0();
                        eVar2.showDialog(ot8Var);
                        break;
                    case 1:
                        ot8 ot8Var2 = new ot8(eVar2, 11, false);
                        ot8Var2.A0();
                        eVar2.showDialog(ot8Var2);
                        break;
                    case 2:
                        ot8 ot8Var3 = new ot8(eVar2, 1, false);
                        ot8Var3.A0();
                        eVar2.showDialog(ot8Var3);
                        break;
                    case 3:
                        ot8 ot8Var4 = new ot8(eVar2, 2, false);
                        ot8Var4.A0();
                        eVar2.showDialog(ot8Var4);
                        break;
                    case 4:
                        ot8 ot8Var5 = new ot8(eVar2, 8, false);
                        ot8Var5.A0();
                        eVar2.showDialog(ot8Var5);
                        break;
                    case 5:
                        ot8 ot8Var6 = new ot8(eVar2, 3, false);
                        ot8Var6.A0();
                        eVar2.showDialog(ot8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        ot8 ot8Var7 = new ot8(eVar2, 4, false);
                        ot8Var7.A0();
                        eVar2.showDialog(ot8Var7);
                        break;
                    case 8:
                        ot8 ot8Var8 = new ot8(eVar2, 5, false);
                        ot8Var8.A0();
                        eVar2.showDialog(ot8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        ot8 ot8Var9 = new ot8(eVar2, 9, false);
                        ot8Var9.A0();
                        eVar2.showDialog(ot8Var9);
                        break;
                    case 11:
                        ot8 ot8Var10 = new ot8(eVar2, 6, false);
                        ot8Var10.A0();
                        eVar2.showDialog(ot8Var10);
                        break;
                    case 12:
                        ot8 ot8Var11 = new ot8(eVar2, 7, false);
                        ot8Var11.A0();
                        eVar2.showDialog(ot8Var11);
                        break;
                    case 13:
                        ot8 ot8Var12 = new ot8(eVar2, 10, false);
                        ot8Var12.A0();
                        eVar2.showDialog(ot8Var12);
                        break;
                    case 14:
                        ot8 ot8Var13 = new ot8(eVar2, 12, false);
                        ot8Var13.A0();
                        eVar2.showDialog(ot8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new ef6());
                        break;
                    case 16:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.b0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        break;
                    case 18:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(3);
                        ef6Var2.b0(1);
                        break;
                    case 19:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.c0(3);
                        ef6Var3.b0(2);
                        break;
                    case 20:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.c0(28700);
                        ef6Var5.b0(16388);
                        break;
                    case 23:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        ef6Var6.c0(28700);
                        ef6Var6.b0(8200);
                        break;
                    case 24:
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(28700);
                        ef6Var7.b0(4112);
                        break;
                    case 25:
                        ef6 ef6Var8 = new ef6();
                        eVar2.presentFragment(ef6Var8);
                        ef6Var8.b0(360928);
                        break;
                    case 26:
                        ef6 ef6Var9 = new ef6();
                        eVar2.presentFragment(ef6Var9);
                        ef6Var9.c0(360928);
                        ef6Var9.b0(32);
                        break;
                    case 27:
                        ef6 ef6Var10 = new ef6();
                        eVar2.presentFragment(ef6Var10);
                        ef6Var10.c0(360928);
                        ef6Var10.b0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        break;
                    default:
                        ef6 ef6Var11 = new ef6();
                        eVar2.presentFragment(ef6Var11);
                        ef6Var11.c0(360928);
                        ef6Var11.b0(128);
                        break;
                }
            }
        });
        f19Var123.h = "tg://settings/appearance/stickers-and-emoji/archived";
        final byte b80 = 28;
        f19 f19Var124 = new f19(605, fi6.L0(2131754118), null, fi6.L0(2131744417), R.drawable.msg2_sticker, new Runnable() { // from class: a19
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b80;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        ot8 ot8Var = new ot8(eVar2, 0, false);
                        ot8Var.A0();
                        eVar2.showDialog(ot8Var);
                        break;
                    case 1:
                        ot8 ot8Var2 = new ot8(eVar2, 11, false);
                        ot8Var2.A0();
                        eVar2.showDialog(ot8Var2);
                        break;
                    case 2:
                        ot8 ot8Var3 = new ot8(eVar2, 1, false);
                        ot8Var3.A0();
                        eVar2.showDialog(ot8Var3);
                        break;
                    case 3:
                        ot8 ot8Var4 = new ot8(eVar2, 2, false);
                        ot8Var4.A0();
                        eVar2.showDialog(ot8Var4);
                        break;
                    case 4:
                        ot8 ot8Var5 = new ot8(eVar2, 8, false);
                        ot8Var5.A0();
                        eVar2.showDialog(ot8Var5);
                        break;
                    case 5:
                        ot8 ot8Var6 = new ot8(eVar2, 3, false);
                        ot8Var6.A0();
                        eVar2.showDialog(ot8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        ot8 ot8Var7 = new ot8(eVar2, 4, false);
                        ot8Var7.A0();
                        eVar2.showDialog(ot8Var7);
                        break;
                    case 8:
                        ot8 ot8Var8 = new ot8(eVar2, 5, false);
                        ot8Var8.A0();
                        eVar2.showDialog(ot8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        ot8 ot8Var9 = new ot8(eVar2, 9, false);
                        ot8Var9.A0();
                        eVar2.showDialog(ot8Var9);
                        break;
                    case 11:
                        ot8 ot8Var10 = new ot8(eVar2, 6, false);
                        ot8Var10.A0();
                        eVar2.showDialog(ot8Var10);
                        break;
                    case 12:
                        ot8 ot8Var11 = new ot8(eVar2, 7, false);
                        ot8Var11.A0();
                        eVar2.showDialog(ot8Var11);
                        break;
                    case 13:
                        ot8 ot8Var12 = new ot8(eVar2, 10, false);
                        ot8Var12.A0();
                        eVar2.showDialog(ot8Var12);
                        break;
                    case 14:
                        ot8 ot8Var13 = new ot8(eVar2, 12, false);
                        ot8Var13.A0();
                        eVar2.showDialog(ot8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new ef6());
                        break;
                    case 16:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.b0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        break;
                    case 18:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(3);
                        ef6Var2.b0(1);
                        break;
                    case 19:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.c0(3);
                        ef6Var3.b0(2);
                        break;
                    case 20:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.c0(28700);
                        ef6Var5.b0(16388);
                        break;
                    case 23:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        ef6Var6.c0(28700);
                        ef6Var6.b0(8200);
                        break;
                    case 24:
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(28700);
                        ef6Var7.b0(4112);
                        break;
                    case 25:
                        ef6 ef6Var8 = new ef6();
                        eVar2.presentFragment(ef6Var8);
                        ef6Var8.b0(360928);
                        break;
                    case 26:
                        ef6 ef6Var9 = new ef6();
                        eVar2.presentFragment(ef6Var9);
                        ef6Var9.c0(360928);
                        ef6Var9.b0(32);
                        break;
                    case 27:
                        ef6 ef6Var10 = new ef6();
                        eVar2.presentFragment(ef6Var10);
                        ef6Var10.c0(360928);
                        ef6Var10.b0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        break;
                    default:
                        ef6 ef6Var11 = new ef6();
                        eVar2.presentFragment(ef6Var11);
                        ef6Var11.c0(360928);
                        ef6Var11.b0(128);
                        break;
                }
            }
        });
        final byte b81 = 9;
        f19 f19Var125 = new f19(606, fi6.L0(2131748752), "largeEmojiRow", fi6.L0(2131744417), R.drawable.msg2_sticker, new Runnable() { // from class: b19
            @Override // java.lang.Runnable
            public final void run() {
                byte b422 = b81;
                int i = 0;
                e eVar2 = eVar;
                switch (b422) {
                    case 0:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.c0(360928);
                        ef6Var.b0(256);
                        break;
                    case 1:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(360928);
                        ef6Var2.b0(32768);
                        break;
                    case 2:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.b0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(1024);
                        break;
                    case 5:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.b0(2048);
                        break;
                    case 6:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        while (true) {
                            ArrayList arrayList = ef6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ye6) arrayList.get(i)).f) {
                                ef6Var6.b.j1(new qh(ef6Var6, i, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131743796, null));
                        break;
                    case 13:
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131746425, null));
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
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(3);
                        ef6Var7.b0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        nw8 nw8Var = new nw8();
                        nw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(nw8Var);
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
        f19Var125.h = "tg://settings/appearance/stickers-and-emoji/emoji/large";
        final byte b82 = 19;
        f19 f19Var126 = new f19(607, fi6.L0(2131748440), null, fi6.L0(2131746710), fi6.L0(2131748568), R.drawable.msg2_battery, new Runnable() { // from class: b19
            @Override // java.lang.Runnable
            public final void run() {
                byte b422 = b82;
                int i = 0;
                e eVar2 = eVar;
                switch (b422) {
                    case 0:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.c0(360928);
                        ef6Var.b0(256);
                        break;
                    case 1:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(360928);
                        ef6Var2.b0(32768);
                        break;
                    case 2:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.b0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(1024);
                        break;
                    case 5:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.b0(2048);
                        break;
                    case 6:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        while (true) {
                            ArrayList arrayList = ef6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ye6) arrayList.get(i)).f) {
                                ef6Var6.b.j1(new qh(ef6Var6, i, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131743796, null));
                        break;
                    case 13:
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131746425, null));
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
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(3);
                        ef6Var7.b0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        nw8 nw8Var = new nw8();
                        nw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(nw8Var);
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
        f19 f19Var127 = new f19(608, fi6.L0(2131751155), null, fi6.L0(2131744417), R.drawable.input_smile, new Runnable() { // from class: d19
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
                    } else if (wkc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new io6(i));
                }
            }
        });
        f19Var127.h = "tg://settings/appearance/stickers-and-emoji/emoji";
        final byte b84 = 10;
        f19 f19Var128 = new f19(609, fi6.L0(2131743972), "suggestAnimatedEmojiRow", fi6.L0(2131744417), fi6.L0(2131751155), R.drawable.input_smile, new Runnable() { // from class: d19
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
                    } else if (wkc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new io6(i));
                }
            }
        });
        f19Var128.h = "tg://settings/appearance/stickers-and-emoji/emoji/suggest";
        final byte b85 = 21;
        f19 f19Var129 = new f19(610, fi6.L0(2131750794), "featuredStickersHeaderRow", fi6.L0(2131744417), fi6.L0(2131751155), R.drawable.input_smile, new Runnable() { // from class: d19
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
                    } else if (wkc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new io6(i));
                }
            }
        });
        f19 f19Var130 = new f19(611, fi6.L0(2131751309), null, fi6.L0(2131744417), R.drawable.msg2_sticker, new e19(eVar, (byte) 2));
        f19Var130.h = "tg://settings/appearance/stickers-and-emoji/emoji/quick-reaction";
        f19 f19Var131 = new f19(700, fi6.L0(2131750650), null, R.drawable.msg2_folder, new hh0(eVar, (byte) 17));
        f19Var131.h = "tg://settings/folders";
        final byte b86 = 9;
        f19 f19Var132 = new f19(701, fi6.L0(2131751675), "createFilterRow", fi6.L0(2131750650), R.drawable.msg2_folder, new Runnable() { // from class: z09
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
                        ms9.n(0, eVar2);
                        break;
                    case 3:
                        ms9.n(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new iya());
                        break;
                    case 15:
                        eVar2.presentFragment(new iya());
                        break;
                    case 16:
                        eVar2.presentFragment(new iya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        iya iyaVar = new iya();
                        iyaVar.s = (byte) 6;
                        iyaVar.h0();
                        eVar2.presentFragment(iyaVar);
                        break;
                    case 19:
                        iya iyaVar2 = new iya();
                        iyaVar2.s = (byte) 2;
                        iyaVar2.h0();
                        eVar2.presentFragment(iyaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        iya iyaVar3 = new iya();
                        iyaVar3.s = (byte) 1;
                        iyaVar3.h0();
                        eVar2.presentFragment(iyaVar3);
                        break;
                    case 22:
                        iya iyaVar4 = new iya();
                        iyaVar4.s = (byte) 4;
                        iyaVar4.h0();
                        eVar2.presentFragment(iyaVar4);
                        break;
                    case 23:
                        iya iyaVar5 = new iya();
                        iyaVar5.s = (byte) 3;
                        iyaVar5.h0();
                        eVar2.presentFragment(iyaVar5);
                        break;
                    case 24:
                        iya iyaVar6 = new iya();
                        iyaVar6.s = (byte) 10;
                        iyaVar6.h0();
                        eVar2.presentFragment(iyaVar6);
                        break;
                    case 25:
                        iya iyaVar7 = new iya();
                        iyaVar7.s = (byte) 11;
                        iyaVar7.h0();
                        eVar2.presentFragment(iyaVar7);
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
        f19Var132.h = "tg://settings/folders/create";
        if (F(currentAccount, -1)) {
            f19Var5 = f19Var132;
            f19Var6 = f19Var123;
            f19Var7 = f19Var125;
            final byte b87 = 20;
            f19Var8 = f19Var127;
            f19Var9 = new f19(800, fi6.L0(2131743787), R.drawable.msg_settings_premium, new Runnable() { // from class: z09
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
                            ms9.n(0, eVar2);
                            break;
                        case 3:
                            ms9.n(1, eVar2);
                            break;
                        case 5:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 9:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 14:
                            eVar2.presentFragment(new iya());
                            break;
                        case 15:
                            eVar2.presentFragment(new iya());
                            break;
                        case 16:
                            eVar2.presentFragment(new iya());
                            break;
                        case 17:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 18:
                            iya iyaVar = new iya();
                            iyaVar.s = (byte) 6;
                            iyaVar.h0();
                            eVar2.presentFragment(iyaVar);
                            break;
                        case 19:
                            iya iyaVar2 = new iya();
                            iyaVar2.s = (byte) 2;
                            iyaVar2.h0();
                            eVar2.presentFragment(iyaVar2);
                            break;
                        case 20:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            break;
                        case 21:
                            iya iyaVar3 = new iya();
                            iyaVar3.s = (byte) 1;
                            iyaVar3.h0();
                            eVar2.presentFragment(iyaVar3);
                            break;
                        case 22:
                            iya iyaVar4 = new iya();
                            iyaVar4.s = (byte) 4;
                            iyaVar4.h0();
                            eVar2.presentFragment(iyaVar4);
                            break;
                        case 23:
                            iya iyaVar5 = new iya();
                            iyaVar5.s = (byte) 3;
                            iyaVar5.h0();
                            eVar2.presentFragment(iyaVar5);
                            break;
                        case 24:
                            iya iyaVar6 = new iya();
                            iyaVar6.s = (byte) 10;
                            iyaVar6.h0();
                            eVar2.presentFragment(iyaVar6);
                            break;
                        case 25:
                            iya iyaVar7 = new iya();
                            iyaVar7.s = (byte) 11;
                            iyaVar7.h0();
                            eVar2.presentFragment(iyaVar7);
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
            f19Var5 = f19Var132;
            f19Var6 = f19Var123;
            f19Var7 = f19Var125;
            f19Var8 = f19Var127;
            f19Var9 = null;
        }
        final byte b88 = 0;
        f19 f19Var133 = F(currentAccount, 0) ? new f19(801, fi6.L0(2131746642), fi6.L0(2131743787), R.drawable.msg_settings_premium, new Runnable() { // from class: a19
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b88;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        ot8 ot8Var = new ot8(eVar2, 0, false);
                        ot8Var.A0();
                        eVar2.showDialog(ot8Var);
                        break;
                    case 1:
                        ot8 ot8Var2 = new ot8(eVar2, 11, false);
                        ot8Var2.A0();
                        eVar2.showDialog(ot8Var2);
                        break;
                    case 2:
                        ot8 ot8Var3 = new ot8(eVar2, 1, false);
                        ot8Var3.A0();
                        eVar2.showDialog(ot8Var3);
                        break;
                    case 3:
                        ot8 ot8Var4 = new ot8(eVar2, 2, false);
                        ot8Var4.A0();
                        eVar2.showDialog(ot8Var4);
                        break;
                    case 4:
                        ot8 ot8Var5 = new ot8(eVar2, 8, false);
                        ot8Var5.A0();
                        eVar2.showDialog(ot8Var5);
                        break;
                    case 5:
                        ot8 ot8Var6 = new ot8(eVar2, 3, false);
                        ot8Var6.A0();
                        eVar2.showDialog(ot8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        ot8 ot8Var7 = new ot8(eVar2, 4, false);
                        ot8Var7.A0();
                        eVar2.showDialog(ot8Var7);
                        break;
                    case 8:
                        ot8 ot8Var8 = new ot8(eVar2, 5, false);
                        ot8Var8.A0();
                        eVar2.showDialog(ot8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        ot8 ot8Var9 = new ot8(eVar2, 9, false);
                        ot8Var9.A0();
                        eVar2.showDialog(ot8Var9);
                        break;
                    case 11:
                        ot8 ot8Var10 = new ot8(eVar2, 6, false);
                        ot8Var10.A0();
                        eVar2.showDialog(ot8Var10);
                        break;
                    case 12:
                        ot8 ot8Var11 = new ot8(eVar2, 7, false);
                        ot8Var11.A0();
                        eVar2.showDialog(ot8Var11);
                        break;
                    case 13:
                        ot8 ot8Var12 = new ot8(eVar2, 10, false);
                        ot8Var12.A0();
                        eVar2.showDialog(ot8Var12);
                        break;
                    case 14:
                        ot8 ot8Var13 = new ot8(eVar2, 12, false);
                        ot8Var13.A0();
                        eVar2.showDialog(ot8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new ef6());
                        break;
                    case 16:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.b0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        break;
                    case 18:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(3);
                        ef6Var2.b0(1);
                        break;
                    case 19:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.c0(3);
                        ef6Var3.b0(2);
                        break;
                    case 20:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.c0(28700);
                        ef6Var5.b0(16388);
                        break;
                    case 23:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        ef6Var6.c0(28700);
                        ef6Var6.b0(8200);
                        break;
                    case 24:
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(28700);
                        ef6Var7.b0(4112);
                        break;
                    case 25:
                        ef6 ef6Var8 = new ef6();
                        eVar2.presentFragment(ef6Var8);
                        ef6Var8.b0(360928);
                        break;
                    case 26:
                        ef6 ef6Var9 = new ef6();
                        eVar2.presentFragment(ef6Var9);
                        ef6Var9.c0(360928);
                        ef6Var9.b0(32);
                        break;
                    case 27:
                        ef6 ef6Var10 = new ef6();
                        eVar2.presentFragment(ef6Var10);
                        ef6Var10.c0(360928);
                        ef6Var10.b0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        break;
                    default:
                        ef6 ef6Var11 = new ef6();
                        eVar2.presentFragment(ef6Var11);
                        ef6Var11.c0(360928);
                        ef6Var11.b0(128);
                        break;
                }
            }
        }) : null;
        if (F(currentAccount, 11)) {
            b = 1;
            f19Var10 = new f19(802, fi6.L0(2131746651), fi6.L0(2131743787), R.drawable.msg_settings_premium, new Runnable() { // from class: a19
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            ot8 ot8Var = new ot8(eVar2, 0, false);
                            ot8Var.A0();
                            eVar2.showDialog(ot8Var);
                            break;
                        case 1:
                            ot8 ot8Var2 = new ot8(eVar2, 11, false);
                            ot8Var2.A0();
                            eVar2.showDialog(ot8Var2);
                            break;
                        case 2:
                            ot8 ot8Var3 = new ot8(eVar2, 1, false);
                            ot8Var3.A0();
                            eVar2.showDialog(ot8Var3);
                            break;
                        case 3:
                            ot8 ot8Var4 = new ot8(eVar2, 2, false);
                            ot8Var4.A0();
                            eVar2.showDialog(ot8Var4);
                            break;
                        case 4:
                            ot8 ot8Var5 = new ot8(eVar2, 8, false);
                            ot8Var5.A0();
                            eVar2.showDialog(ot8Var5);
                            break;
                        case 5:
                            ot8 ot8Var6 = new ot8(eVar2, 3, false);
                            ot8Var6.A0();
                            eVar2.showDialog(ot8Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            ot8 ot8Var7 = new ot8(eVar2, 4, false);
                            ot8Var7.A0();
                            eVar2.showDialog(ot8Var7);
                            break;
                        case 8:
                            ot8 ot8Var8 = new ot8(eVar2, 5, false);
                            ot8Var8.A0();
                            eVar2.showDialog(ot8Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            ot8 ot8Var9 = new ot8(eVar2, 9, false);
                            ot8Var9.A0();
                            eVar2.showDialog(ot8Var9);
                            break;
                        case 11:
                            ot8 ot8Var10 = new ot8(eVar2, 6, false);
                            ot8Var10.A0();
                            eVar2.showDialog(ot8Var10);
                            break;
                        case 12:
                            ot8 ot8Var11 = new ot8(eVar2, 7, false);
                            ot8Var11.A0();
                            eVar2.showDialog(ot8Var11);
                            break;
                        case 13:
                            ot8 ot8Var12 = new ot8(eVar2, 10, false);
                            ot8Var12.A0();
                            eVar2.showDialog(ot8Var12);
                            break;
                        case 14:
                            ot8 ot8Var13 = new ot8(eVar2, 12, false);
                            ot8Var13.A0();
                            eVar2.showDialog(ot8Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new ef6());
                            break;
                        case 16:
                            ef6 ef6Var = new ef6();
                            eVar2.presentFragment(ef6Var);
                            ef6Var.b0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            break;
                        case 18:
                            ef6 ef6Var2 = new ef6();
                            eVar2.presentFragment(ef6Var2);
                            ef6Var2.c0(3);
                            ef6Var2.b0(1);
                            break;
                        case 19:
                            ef6 ef6Var3 = new ef6();
                            eVar2.presentFragment(ef6Var3);
                            ef6Var3.c0(3);
                            ef6Var3.b0(2);
                            break;
                        case 20:
                            ef6 ef6Var4 = new ef6();
                            eVar2.presentFragment(ef6Var4);
                            ef6Var4.b0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            ef6 ef6Var5 = new ef6();
                            eVar2.presentFragment(ef6Var5);
                            ef6Var5.c0(28700);
                            ef6Var5.b0(16388);
                            break;
                        case 23:
                            ef6 ef6Var6 = new ef6();
                            eVar2.presentFragment(ef6Var6);
                            ef6Var6.c0(28700);
                            ef6Var6.b0(8200);
                            break;
                        case 24:
                            ef6 ef6Var7 = new ef6();
                            eVar2.presentFragment(ef6Var7);
                            ef6Var7.c0(28700);
                            ef6Var7.b0(4112);
                            break;
                        case 25:
                            ef6 ef6Var8 = new ef6();
                            eVar2.presentFragment(ef6Var8);
                            ef6Var8.b0(360928);
                            break;
                        case 26:
                            ef6 ef6Var9 = new ef6();
                            eVar2.presentFragment(ef6Var9);
                            ef6Var9.c0(360928);
                            ef6Var9.b0(32);
                            break;
                        case 27:
                            ef6 ef6Var10 = new ef6();
                            eVar2.presentFragment(ef6Var10);
                            ef6Var10.c0(360928);
                            ef6Var10.b0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            break;
                        default:
                            ef6 ef6Var11 = new ef6();
                            eVar2.presentFragment(ef6Var11);
                            ef6Var11.c0(360928);
                            ef6Var11.b0(128);
                            break;
                    }
                }
            });
        } else {
            b = 1;
            f19Var10 = null;
        }
        if (F(currentAccount, b)) {
            b2 = 2;
            f19Var11 = new f19(803, fi6.L0(2131746608), fi6.L0(2131743787), R.drawable.msg_settings_premium, new Runnable() { // from class: a19
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b2;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            ot8 ot8Var = new ot8(eVar2, 0, false);
                            ot8Var.A0();
                            eVar2.showDialog(ot8Var);
                            break;
                        case 1:
                            ot8 ot8Var2 = new ot8(eVar2, 11, false);
                            ot8Var2.A0();
                            eVar2.showDialog(ot8Var2);
                            break;
                        case 2:
                            ot8 ot8Var3 = new ot8(eVar2, 1, false);
                            ot8Var3.A0();
                            eVar2.showDialog(ot8Var3);
                            break;
                        case 3:
                            ot8 ot8Var4 = new ot8(eVar2, 2, false);
                            ot8Var4.A0();
                            eVar2.showDialog(ot8Var4);
                            break;
                        case 4:
                            ot8 ot8Var5 = new ot8(eVar2, 8, false);
                            ot8Var5.A0();
                            eVar2.showDialog(ot8Var5);
                            break;
                        case 5:
                            ot8 ot8Var6 = new ot8(eVar2, 3, false);
                            ot8Var6.A0();
                            eVar2.showDialog(ot8Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            ot8 ot8Var7 = new ot8(eVar2, 4, false);
                            ot8Var7.A0();
                            eVar2.showDialog(ot8Var7);
                            break;
                        case 8:
                            ot8 ot8Var8 = new ot8(eVar2, 5, false);
                            ot8Var8.A0();
                            eVar2.showDialog(ot8Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            ot8 ot8Var9 = new ot8(eVar2, 9, false);
                            ot8Var9.A0();
                            eVar2.showDialog(ot8Var9);
                            break;
                        case 11:
                            ot8 ot8Var10 = new ot8(eVar2, 6, false);
                            ot8Var10.A0();
                            eVar2.showDialog(ot8Var10);
                            break;
                        case 12:
                            ot8 ot8Var11 = new ot8(eVar2, 7, false);
                            ot8Var11.A0();
                            eVar2.showDialog(ot8Var11);
                            break;
                        case 13:
                            ot8 ot8Var12 = new ot8(eVar2, 10, false);
                            ot8Var12.A0();
                            eVar2.showDialog(ot8Var12);
                            break;
                        case 14:
                            ot8 ot8Var13 = new ot8(eVar2, 12, false);
                            ot8Var13.A0();
                            eVar2.showDialog(ot8Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new ef6());
                            break;
                        case 16:
                            ef6 ef6Var = new ef6();
                            eVar2.presentFragment(ef6Var);
                            ef6Var.b0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            break;
                        case 18:
                            ef6 ef6Var2 = new ef6();
                            eVar2.presentFragment(ef6Var2);
                            ef6Var2.c0(3);
                            ef6Var2.b0(1);
                            break;
                        case 19:
                            ef6 ef6Var3 = new ef6();
                            eVar2.presentFragment(ef6Var3);
                            ef6Var3.c0(3);
                            ef6Var3.b0(2);
                            break;
                        case 20:
                            ef6 ef6Var4 = new ef6();
                            eVar2.presentFragment(ef6Var4);
                            ef6Var4.b0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            ef6 ef6Var5 = new ef6();
                            eVar2.presentFragment(ef6Var5);
                            ef6Var5.c0(28700);
                            ef6Var5.b0(16388);
                            break;
                        case 23:
                            ef6 ef6Var6 = new ef6();
                            eVar2.presentFragment(ef6Var6);
                            ef6Var6.c0(28700);
                            ef6Var6.b0(8200);
                            break;
                        case 24:
                            ef6 ef6Var7 = new ef6();
                            eVar2.presentFragment(ef6Var7);
                            ef6Var7.c0(28700);
                            ef6Var7.b0(4112);
                            break;
                        case 25:
                            ef6 ef6Var8 = new ef6();
                            eVar2.presentFragment(ef6Var8);
                            ef6Var8.b0(360928);
                            break;
                        case 26:
                            ef6 ef6Var9 = new ef6();
                            eVar2.presentFragment(ef6Var9);
                            ef6Var9.c0(360928);
                            ef6Var9.b0(32);
                            break;
                        case 27:
                            ef6 ef6Var10 = new ef6();
                            eVar2.presentFragment(ef6Var10);
                            ef6Var10.c0(360928);
                            ef6Var10.b0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            break;
                        default:
                            ef6 ef6Var11 = new ef6();
                            eVar2.presentFragment(ef6Var11);
                            ef6Var11.c0(360928);
                            ef6Var11.b0(128);
                            break;
                    }
                }
            });
        } else {
            b2 = 2;
            f19Var11 = null;
        }
        if (F(currentAccount, b2)) {
            final byte b89 = 3;
            f19Var12 = new f19(804, fi6.L0(2131746656), fi6.L0(2131743787), R.drawable.msg_settings_premium, new Runnable() { // from class: a19
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b89;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            ot8 ot8Var = new ot8(eVar2, 0, false);
                            ot8Var.A0();
                            eVar2.showDialog(ot8Var);
                            break;
                        case 1:
                            ot8 ot8Var2 = new ot8(eVar2, 11, false);
                            ot8Var2.A0();
                            eVar2.showDialog(ot8Var2);
                            break;
                        case 2:
                            ot8 ot8Var3 = new ot8(eVar2, 1, false);
                            ot8Var3.A0();
                            eVar2.showDialog(ot8Var3);
                            break;
                        case 3:
                            ot8 ot8Var4 = new ot8(eVar2, 2, false);
                            ot8Var4.A0();
                            eVar2.showDialog(ot8Var4);
                            break;
                        case 4:
                            ot8 ot8Var5 = new ot8(eVar2, 8, false);
                            ot8Var5.A0();
                            eVar2.showDialog(ot8Var5);
                            break;
                        case 5:
                            ot8 ot8Var6 = new ot8(eVar2, 3, false);
                            ot8Var6.A0();
                            eVar2.showDialog(ot8Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            ot8 ot8Var7 = new ot8(eVar2, 4, false);
                            ot8Var7.A0();
                            eVar2.showDialog(ot8Var7);
                            break;
                        case 8:
                            ot8 ot8Var8 = new ot8(eVar2, 5, false);
                            ot8Var8.A0();
                            eVar2.showDialog(ot8Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            ot8 ot8Var9 = new ot8(eVar2, 9, false);
                            ot8Var9.A0();
                            eVar2.showDialog(ot8Var9);
                            break;
                        case 11:
                            ot8 ot8Var10 = new ot8(eVar2, 6, false);
                            ot8Var10.A0();
                            eVar2.showDialog(ot8Var10);
                            break;
                        case 12:
                            ot8 ot8Var11 = new ot8(eVar2, 7, false);
                            ot8Var11.A0();
                            eVar2.showDialog(ot8Var11);
                            break;
                        case 13:
                            ot8 ot8Var12 = new ot8(eVar2, 10, false);
                            ot8Var12.A0();
                            eVar2.showDialog(ot8Var12);
                            break;
                        case 14:
                            ot8 ot8Var13 = new ot8(eVar2, 12, false);
                            ot8Var13.A0();
                            eVar2.showDialog(ot8Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new ef6());
                            break;
                        case 16:
                            ef6 ef6Var = new ef6();
                            eVar2.presentFragment(ef6Var);
                            ef6Var.b0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            break;
                        case 18:
                            ef6 ef6Var2 = new ef6();
                            eVar2.presentFragment(ef6Var2);
                            ef6Var2.c0(3);
                            ef6Var2.b0(1);
                            break;
                        case 19:
                            ef6 ef6Var3 = new ef6();
                            eVar2.presentFragment(ef6Var3);
                            ef6Var3.c0(3);
                            ef6Var3.b0(2);
                            break;
                        case 20:
                            ef6 ef6Var4 = new ef6();
                            eVar2.presentFragment(ef6Var4);
                            ef6Var4.b0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            ef6 ef6Var5 = new ef6();
                            eVar2.presentFragment(ef6Var5);
                            ef6Var5.c0(28700);
                            ef6Var5.b0(16388);
                            break;
                        case 23:
                            ef6 ef6Var6 = new ef6();
                            eVar2.presentFragment(ef6Var6);
                            ef6Var6.c0(28700);
                            ef6Var6.b0(8200);
                            break;
                        case 24:
                            ef6 ef6Var7 = new ef6();
                            eVar2.presentFragment(ef6Var7);
                            ef6Var7.c0(28700);
                            ef6Var7.b0(4112);
                            break;
                        case 25:
                            ef6 ef6Var8 = new ef6();
                            eVar2.presentFragment(ef6Var8);
                            ef6Var8.b0(360928);
                            break;
                        case 26:
                            ef6 ef6Var9 = new ef6();
                            eVar2.presentFragment(ef6Var9);
                            ef6Var9.c0(360928);
                            ef6Var9.b0(32);
                            break;
                        case 27:
                            ef6 ef6Var10 = new ef6();
                            eVar2.presentFragment(ef6Var10);
                            ef6Var10.c0(360928);
                            ef6Var10.b0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            break;
                        default:
                            ef6 ef6Var11 = new ef6();
                            eVar2.presentFragment(ef6Var11);
                            ef6Var11.c0(360928);
                            ef6Var11.b0(128);
                            break;
                    }
                }
            });
        } else {
            f19Var12 = null;
        }
        if (F(currentAccount, 8)) {
            final byte b90 = 4;
            f19Var13 = new f19(805, fi6.L0(2131746606), fi6.L0(2131743787), R.drawable.msg_settings_premium, new Runnable() { // from class: a19
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b90;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            ot8 ot8Var = new ot8(eVar2, 0, false);
                            ot8Var.A0();
                            eVar2.showDialog(ot8Var);
                            break;
                        case 1:
                            ot8 ot8Var2 = new ot8(eVar2, 11, false);
                            ot8Var2.A0();
                            eVar2.showDialog(ot8Var2);
                            break;
                        case 2:
                            ot8 ot8Var3 = new ot8(eVar2, 1, false);
                            ot8Var3.A0();
                            eVar2.showDialog(ot8Var3);
                            break;
                        case 3:
                            ot8 ot8Var4 = new ot8(eVar2, 2, false);
                            ot8Var4.A0();
                            eVar2.showDialog(ot8Var4);
                            break;
                        case 4:
                            ot8 ot8Var5 = new ot8(eVar2, 8, false);
                            ot8Var5.A0();
                            eVar2.showDialog(ot8Var5);
                            break;
                        case 5:
                            ot8 ot8Var6 = new ot8(eVar2, 3, false);
                            ot8Var6.A0();
                            eVar2.showDialog(ot8Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            ot8 ot8Var7 = new ot8(eVar2, 4, false);
                            ot8Var7.A0();
                            eVar2.showDialog(ot8Var7);
                            break;
                        case 8:
                            ot8 ot8Var8 = new ot8(eVar2, 5, false);
                            ot8Var8.A0();
                            eVar2.showDialog(ot8Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            ot8 ot8Var9 = new ot8(eVar2, 9, false);
                            ot8Var9.A0();
                            eVar2.showDialog(ot8Var9);
                            break;
                        case 11:
                            ot8 ot8Var10 = new ot8(eVar2, 6, false);
                            ot8Var10.A0();
                            eVar2.showDialog(ot8Var10);
                            break;
                        case 12:
                            ot8 ot8Var11 = new ot8(eVar2, 7, false);
                            ot8Var11.A0();
                            eVar2.showDialog(ot8Var11);
                            break;
                        case 13:
                            ot8 ot8Var12 = new ot8(eVar2, 10, false);
                            ot8Var12.A0();
                            eVar2.showDialog(ot8Var12);
                            break;
                        case 14:
                            ot8 ot8Var13 = new ot8(eVar2, 12, false);
                            ot8Var13.A0();
                            eVar2.showDialog(ot8Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new ef6());
                            break;
                        case 16:
                            ef6 ef6Var = new ef6();
                            eVar2.presentFragment(ef6Var);
                            ef6Var.b0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            break;
                        case 18:
                            ef6 ef6Var2 = new ef6();
                            eVar2.presentFragment(ef6Var2);
                            ef6Var2.c0(3);
                            ef6Var2.b0(1);
                            break;
                        case 19:
                            ef6 ef6Var3 = new ef6();
                            eVar2.presentFragment(ef6Var3);
                            ef6Var3.c0(3);
                            ef6Var3.b0(2);
                            break;
                        case 20:
                            ef6 ef6Var4 = new ef6();
                            eVar2.presentFragment(ef6Var4);
                            ef6Var4.b0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            ef6 ef6Var5 = new ef6();
                            eVar2.presentFragment(ef6Var5);
                            ef6Var5.c0(28700);
                            ef6Var5.b0(16388);
                            break;
                        case 23:
                            ef6 ef6Var6 = new ef6();
                            eVar2.presentFragment(ef6Var6);
                            ef6Var6.c0(28700);
                            ef6Var6.b0(8200);
                            break;
                        case 24:
                            ef6 ef6Var7 = new ef6();
                            eVar2.presentFragment(ef6Var7);
                            ef6Var7.c0(28700);
                            ef6Var7.b0(4112);
                            break;
                        case 25:
                            ef6 ef6Var8 = new ef6();
                            eVar2.presentFragment(ef6Var8);
                            ef6Var8.b0(360928);
                            break;
                        case 26:
                            ef6 ef6Var9 = new ef6();
                            eVar2.presentFragment(ef6Var9);
                            ef6Var9.c0(360928);
                            ef6Var9.b0(32);
                            break;
                        case 27:
                            ef6 ef6Var10 = new ef6();
                            eVar2.presentFragment(ef6Var10);
                            ef6Var10.c0(360928);
                            ef6Var10.b0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            break;
                        default:
                            ef6 ef6Var11 = new ef6();
                            eVar2.presentFragment(ef6Var11);
                            ef6Var11.c0(360928);
                            ef6Var11.b0(128);
                            break;
                    }
                }
            });
        } else {
            f19Var13 = null;
        }
        if (F(currentAccount, 3)) {
            final byte b91 = 5;
            f19Var14 = new f19(806, fi6.L0(2131746636), fi6.L0(2131743787), R.drawable.msg_settings_premium, new Runnable() { // from class: a19
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b91;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            ot8 ot8Var = new ot8(eVar2, 0, false);
                            ot8Var.A0();
                            eVar2.showDialog(ot8Var);
                            break;
                        case 1:
                            ot8 ot8Var2 = new ot8(eVar2, 11, false);
                            ot8Var2.A0();
                            eVar2.showDialog(ot8Var2);
                            break;
                        case 2:
                            ot8 ot8Var3 = new ot8(eVar2, 1, false);
                            ot8Var3.A0();
                            eVar2.showDialog(ot8Var3);
                            break;
                        case 3:
                            ot8 ot8Var4 = new ot8(eVar2, 2, false);
                            ot8Var4.A0();
                            eVar2.showDialog(ot8Var4);
                            break;
                        case 4:
                            ot8 ot8Var5 = new ot8(eVar2, 8, false);
                            ot8Var5.A0();
                            eVar2.showDialog(ot8Var5);
                            break;
                        case 5:
                            ot8 ot8Var6 = new ot8(eVar2, 3, false);
                            ot8Var6.A0();
                            eVar2.showDialog(ot8Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            ot8 ot8Var7 = new ot8(eVar2, 4, false);
                            ot8Var7.A0();
                            eVar2.showDialog(ot8Var7);
                            break;
                        case 8:
                            ot8 ot8Var8 = new ot8(eVar2, 5, false);
                            ot8Var8.A0();
                            eVar2.showDialog(ot8Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            ot8 ot8Var9 = new ot8(eVar2, 9, false);
                            ot8Var9.A0();
                            eVar2.showDialog(ot8Var9);
                            break;
                        case 11:
                            ot8 ot8Var10 = new ot8(eVar2, 6, false);
                            ot8Var10.A0();
                            eVar2.showDialog(ot8Var10);
                            break;
                        case 12:
                            ot8 ot8Var11 = new ot8(eVar2, 7, false);
                            ot8Var11.A0();
                            eVar2.showDialog(ot8Var11);
                            break;
                        case 13:
                            ot8 ot8Var12 = new ot8(eVar2, 10, false);
                            ot8Var12.A0();
                            eVar2.showDialog(ot8Var12);
                            break;
                        case 14:
                            ot8 ot8Var13 = new ot8(eVar2, 12, false);
                            ot8Var13.A0();
                            eVar2.showDialog(ot8Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new ef6());
                            break;
                        case 16:
                            ef6 ef6Var = new ef6();
                            eVar2.presentFragment(ef6Var);
                            ef6Var.b0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            break;
                        case 18:
                            ef6 ef6Var2 = new ef6();
                            eVar2.presentFragment(ef6Var2);
                            ef6Var2.c0(3);
                            ef6Var2.b0(1);
                            break;
                        case 19:
                            ef6 ef6Var3 = new ef6();
                            eVar2.presentFragment(ef6Var3);
                            ef6Var3.c0(3);
                            ef6Var3.b0(2);
                            break;
                        case 20:
                            ef6 ef6Var4 = new ef6();
                            eVar2.presentFragment(ef6Var4);
                            ef6Var4.b0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            ef6 ef6Var5 = new ef6();
                            eVar2.presentFragment(ef6Var5);
                            ef6Var5.c0(28700);
                            ef6Var5.b0(16388);
                            break;
                        case 23:
                            ef6 ef6Var6 = new ef6();
                            eVar2.presentFragment(ef6Var6);
                            ef6Var6.c0(28700);
                            ef6Var6.b0(8200);
                            break;
                        case 24:
                            ef6 ef6Var7 = new ef6();
                            eVar2.presentFragment(ef6Var7);
                            ef6Var7.c0(28700);
                            ef6Var7.b0(4112);
                            break;
                        case 25:
                            ef6 ef6Var8 = new ef6();
                            eVar2.presentFragment(ef6Var8);
                            ef6Var8.b0(360928);
                            break;
                        case 26:
                            ef6 ef6Var9 = new ef6();
                            eVar2.presentFragment(ef6Var9);
                            ef6Var9.c0(360928);
                            ef6Var9.b0(32);
                            break;
                        case 27:
                            ef6 ef6Var10 = new ef6();
                            eVar2.presentFragment(ef6Var10);
                            ef6Var10.c0(360928);
                            ef6Var10.b0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            break;
                        default:
                            ef6 ef6Var11 = new ef6();
                            eVar2.presentFragment(ef6Var11);
                            ef6Var11.c0(360928);
                            ef6Var11.b0(128);
                            break;
                    }
                }
            });
        } else {
            f19Var14 = null;
        }
        if (F(currentAccount, 4)) {
            final byte b92 = 7;
            f19Var15 = new f19(807, fi6.L0(2131746627), fi6.L0(2131743787), R.drawable.msg_settings_premium, new Runnable() { // from class: a19
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b92;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            ot8 ot8Var = new ot8(eVar2, 0, false);
                            ot8Var.A0();
                            eVar2.showDialog(ot8Var);
                            break;
                        case 1:
                            ot8 ot8Var2 = new ot8(eVar2, 11, false);
                            ot8Var2.A0();
                            eVar2.showDialog(ot8Var2);
                            break;
                        case 2:
                            ot8 ot8Var3 = new ot8(eVar2, 1, false);
                            ot8Var3.A0();
                            eVar2.showDialog(ot8Var3);
                            break;
                        case 3:
                            ot8 ot8Var4 = new ot8(eVar2, 2, false);
                            ot8Var4.A0();
                            eVar2.showDialog(ot8Var4);
                            break;
                        case 4:
                            ot8 ot8Var5 = new ot8(eVar2, 8, false);
                            ot8Var5.A0();
                            eVar2.showDialog(ot8Var5);
                            break;
                        case 5:
                            ot8 ot8Var6 = new ot8(eVar2, 3, false);
                            ot8Var6.A0();
                            eVar2.showDialog(ot8Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            ot8 ot8Var7 = new ot8(eVar2, 4, false);
                            ot8Var7.A0();
                            eVar2.showDialog(ot8Var7);
                            break;
                        case 8:
                            ot8 ot8Var8 = new ot8(eVar2, 5, false);
                            ot8Var8.A0();
                            eVar2.showDialog(ot8Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            ot8 ot8Var9 = new ot8(eVar2, 9, false);
                            ot8Var9.A0();
                            eVar2.showDialog(ot8Var9);
                            break;
                        case 11:
                            ot8 ot8Var10 = new ot8(eVar2, 6, false);
                            ot8Var10.A0();
                            eVar2.showDialog(ot8Var10);
                            break;
                        case 12:
                            ot8 ot8Var11 = new ot8(eVar2, 7, false);
                            ot8Var11.A0();
                            eVar2.showDialog(ot8Var11);
                            break;
                        case 13:
                            ot8 ot8Var12 = new ot8(eVar2, 10, false);
                            ot8Var12.A0();
                            eVar2.showDialog(ot8Var12);
                            break;
                        case 14:
                            ot8 ot8Var13 = new ot8(eVar2, 12, false);
                            ot8Var13.A0();
                            eVar2.showDialog(ot8Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new ef6());
                            break;
                        case 16:
                            ef6 ef6Var = new ef6();
                            eVar2.presentFragment(ef6Var);
                            ef6Var.b0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            break;
                        case 18:
                            ef6 ef6Var2 = new ef6();
                            eVar2.presentFragment(ef6Var2);
                            ef6Var2.c0(3);
                            ef6Var2.b0(1);
                            break;
                        case 19:
                            ef6 ef6Var3 = new ef6();
                            eVar2.presentFragment(ef6Var3);
                            ef6Var3.c0(3);
                            ef6Var3.b0(2);
                            break;
                        case 20:
                            ef6 ef6Var4 = new ef6();
                            eVar2.presentFragment(ef6Var4);
                            ef6Var4.b0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            ef6 ef6Var5 = new ef6();
                            eVar2.presentFragment(ef6Var5);
                            ef6Var5.c0(28700);
                            ef6Var5.b0(16388);
                            break;
                        case 23:
                            ef6 ef6Var6 = new ef6();
                            eVar2.presentFragment(ef6Var6);
                            ef6Var6.c0(28700);
                            ef6Var6.b0(8200);
                            break;
                        case 24:
                            ef6 ef6Var7 = new ef6();
                            eVar2.presentFragment(ef6Var7);
                            ef6Var7.c0(28700);
                            ef6Var7.b0(4112);
                            break;
                        case 25:
                            ef6 ef6Var8 = new ef6();
                            eVar2.presentFragment(ef6Var8);
                            ef6Var8.b0(360928);
                            break;
                        case 26:
                            ef6 ef6Var9 = new ef6();
                            eVar2.presentFragment(ef6Var9);
                            ef6Var9.c0(360928);
                            ef6Var9.b0(32);
                            break;
                        case 27:
                            ef6 ef6Var10 = new ef6();
                            eVar2.presentFragment(ef6Var10);
                            ef6Var10.c0(360928);
                            ef6Var10.b0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            break;
                        default:
                            ef6 ef6Var11 = new ef6();
                            eVar2.presentFragment(ef6Var11);
                            ef6Var11.c0(360928);
                            ef6Var11.b0(128);
                            break;
                    }
                }
            });
        } else {
            f19Var15 = null;
        }
        if (F(currentAccount, 5)) {
            final byte b93 = 8;
            f19Var16 = new f19(808, fi6.L0(2131746620), fi6.L0(2131743787), R.drawable.msg_settings_premium, new Runnable() { // from class: a19
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b93;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            ot8 ot8Var = new ot8(eVar2, 0, false);
                            ot8Var.A0();
                            eVar2.showDialog(ot8Var);
                            break;
                        case 1:
                            ot8 ot8Var2 = new ot8(eVar2, 11, false);
                            ot8Var2.A0();
                            eVar2.showDialog(ot8Var2);
                            break;
                        case 2:
                            ot8 ot8Var3 = new ot8(eVar2, 1, false);
                            ot8Var3.A0();
                            eVar2.showDialog(ot8Var3);
                            break;
                        case 3:
                            ot8 ot8Var4 = new ot8(eVar2, 2, false);
                            ot8Var4.A0();
                            eVar2.showDialog(ot8Var4);
                            break;
                        case 4:
                            ot8 ot8Var5 = new ot8(eVar2, 8, false);
                            ot8Var5.A0();
                            eVar2.showDialog(ot8Var5);
                            break;
                        case 5:
                            ot8 ot8Var6 = new ot8(eVar2, 3, false);
                            ot8Var6.A0();
                            eVar2.showDialog(ot8Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            ot8 ot8Var7 = new ot8(eVar2, 4, false);
                            ot8Var7.A0();
                            eVar2.showDialog(ot8Var7);
                            break;
                        case 8:
                            ot8 ot8Var8 = new ot8(eVar2, 5, false);
                            ot8Var8.A0();
                            eVar2.showDialog(ot8Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            ot8 ot8Var9 = new ot8(eVar2, 9, false);
                            ot8Var9.A0();
                            eVar2.showDialog(ot8Var9);
                            break;
                        case 11:
                            ot8 ot8Var10 = new ot8(eVar2, 6, false);
                            ot8Var10.A0();
                            eVar2.showDialog(ot8Var10);
                            break;
                        case 12:
                            ot8 ot8Var11 = new ot8(eVar2, 7, false);
                            ot8Var11.A0();
                            eVar2.showDialog(ot8Var11);
                            break;
                        case 13:
                            ot8 ot8Var12 = new ot8(eVar2, 10, false);
                            ot8Var12.A0();
                            eVar2.showDialog(ot8Var12);
                            break;
                        case 14:
                            ot8 ot8Var13 = new ot8(eVar2, 12, false);
                            ot8Var13.A0();
                            eVar2.showDialog(ot8Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new ef6());
                            break;
                        case 16:
                            ef6 ef6Var = new ef6();
                            eVar2.presentFragment(ef6Var);
                            ef6Var.b0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            break;
                        case 18:
                            ef6 ef6Var2 = new ef6();
                            eVar2.presentFragment(ef6Var2);
                            ef6Var2.c0(3);
                            ef6Var2.b0(1);
                            break;
                        case 19:
                            ef6 ef6Var3 = new ef6();
                            eVar2.presentFragment(ef6Var3);
                            ef6Var3.c0(3);
                            ef6Var3.b0(2);
                            break;
                        case 20:
                            ef6 ef6Var4 = new ef6();
                            eVar2.presentFragment(ef6Var4);
                            ef6Var4.b0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            ef6 ef6Var5 = new ef6();
                            eVar2.presentFragment(ef6Var5);
                            ef6Var5.c0(28700);
                            ef6Var5.b0(16388);
                            break;
                        case 23:
                            ef6 ef6Var6 = new ef6();
                            eVar2.presentFragment(ef6Var6);
                            ef6Var6.c0(28700);
                            ef6Var6.b0(8200);
                            break;
                        case 24:
                            ef6 ef6Var7 = new ef6();
                            eVar2.presentFragment(ef6Var7);
                            ef6Var7.c0(28700);
                            ef6Var7.b0(4112);
                            break;
                        case 25:
                            ef6 ef6Var8 = new ef6();
                            eVar2.presentFragment(ef6Var8);
                            ef6Var8.b0(360928);
                            break;
                        case 26:
                            ef6 ef6Var9 = new ef6();
                            eVar2.presentFragment(ef6Var9);
                            ef6Var9.c0(360928);
                            ef6Var9.b0(32);
                            break;
                        case 27:
                            ef6 ef6Var10 = new ef6();
                            eVar2.presentFragment(ef6Var10);
                            ef6Var10.c0(360928);
                            ef6Var10.b0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            break;
                        default:
                            ef6 ef6Var11 = new ef6();
                            eVar2.presentFragment(ef6Var11);
                            ef6Var11.c0(360928);
                            ef6Var11.b0(128);
                            break;
                    }
                }
            });
        } else {
            f19Var16 = null;
        }
        if (F(currentAccount, 9)) {
            final byte b94 = 10;
            f19Var17 = new f19(809, fi6.L0(2131746669), fi6.L0(2131743787), R.drawable.msg_settings_premium, new Runnable() { // from class: a19
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b94;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            ot8 ot8Var = new ot8(eVar2, 0, false);
                            ot8Var.A0();
                            eVar2.showDialog(ot8Var);
                            break;
                        case 1:
                            ot8 ot8Var2 = new ot8(eVar2, 11, false);
                            ot8Var2.A0();
                            eVar2.showDialog(ot8Var2);
                            break;
                        case 2:
                            ot8 ot8Var3 = new ot8(eVar2, 1, false);
                            ot8Var3.A0();
                            eVar2.showDialog(ot8Var3);
                            break;
                        case 3:
                            ot8 ot8Var4 = new ot8(eVar2, 2, false);
                            ot8Var4.A0();
                            eVar2.showDialog(ot8Var4);
                            break;
                        case 4:
                            ot8 ot8Var5 = new ot8(eVar2, 8, false);
                            ot8Var5.A0();
                            eVar2.showDialog(ot8Var5);
                            break;
                        case 5:
                            ot8 ot8Var6 = new ot8(eVar2, 3, false);
                            ot8Var6.A0();
                            eVar2.showDialog(ot8Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            ot8 ot8Var7 = new ot8(eVar2, 4, false);
                            ot8Var7.A0();
                            eVar2.showDialog(ot8Var7);
                            break;
                        case 8:
                            ot8 ot8Var8 = new ot8(eVar2, 5, false);
                            ot8Var8.A0();
                            eVar2.showDialog(ot8Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            ot8 ot8Var9 = new ot8(eVar2, 9, false);
                            ot8Var9.A0();
                            eVar2.showDialog(ot8Var9);
                            break;
                        case 11:
                            ot8 ot8Var10 = new ot8(eVar2, 6, false);
                            ot8Var10.A0();
                            eVar2.showDialog(ot8Var10);
                            break;
                        case 12:
                            ot8 ot8Var11 = new ot8(eVar2, 7, false);
                            ot8Var11.A0();
                            eVar2.showDialog(ot8Var11);
                            break;
                        case 13:
                            ot8 ot8Var12 = new ot8(eVar2, 10, false);
                            ot8Var12.A0();
                            eVar2.showDialog(ot8Var12);
                            break;
                        case 14:
                            ot8 ot8Var13 = new ot8(eVar2, 12, false);
                            ot8Var13.A0();
                            eVar2.showDialog(ot8Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new ef6());
                            break;
                        case 16:
                            ef6 ef6Var = new ef6();
                            eVar2.presentFragment(ef6Var);
                            ef6Var.b0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            break;
                        case 18:
                            ef6 ef6Var2 = new ef6();
                            eVar2.presentFragment(ef6Var2);
                            ef6Var2.c0(3);
                            ef6Var2.b0(1);
                            break;
                        case 19:
                            ef6 ef6Var3 = new ef6();
                            eVar2.presentFragment(ef6Var3);
                            ef6Var3.c0(3);
                            ef6Var3.b0(2);
                            break;
                        case 20:
                            ef6 ef6Var4 = new ef6();
                            eVar2.presentFragment(ef6Var4);
                            ef6Var4.b0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            ef6 ef6Var5 = new ef6();
                            eVar2.presentFragment(ef6Var5);
                            ef6Var5.c0(28700);
                            ef6Var5.b0(16388);
                            break;
                        case 23:
                            ef6 ef6Var6 = new ef6();
                            eVar2.presentFragment(ef6Var6);
                            ef6Var6.c0(28700);
                            ef6Var6.b0(8200);
                            break;
                        case 24:
                            ef6 ef6Var7 = new ef6();
                            eVar2.presentFragment(ef6Var7);
                            ef6Var7.c0(28700);
                            ef6Var7.b0(4112);
                            break;
                        case 25:
                            ef6 ef6Var8 = new ef6();
                            eVar2.presentFragment(ef6Var8);
                            ef6Var8.b0(360928);
                            break;
                        case 26:
                            ef6 ef6Var9 = new ef6();
                            eVar2.presentFragment(ef6Var9);
                            ef6Var9.c0(360928);
                            ef6Var9.b0(32);
                            break;
                        case 27:
                            ef6 ef6Var10 = new ef6();
                            eVar2.presentFragment(ef6Var10);
                            ef6Var10.c0(360928);
                            ef6Var10.b0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            break;
                        default:
                            ef6 ef6Var11 = new ef6();
                            eVar2.presentFragment(ef6Var11);
                            ef6Var11.c0(360928);
                            ef6Var11.b0(128);
                            break;
                    }
                }
            });
        } else {
            f19Var17 = null;
        }
        if (F(currentAccount, 6)) {
            final byte b95 = 11;
            f19Var18 = new f19(810, fi6.L0(2131746631), fi6.L0(2131743787), R.drawable.msg_settings_premium, new Runnable() { // from class: a19
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b95;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            ot8 ot8Var = new ot8(eVar2, 0, false);
                            ot8Var.A0();
                            eVar2.showDialog(ot8Var);
                            break;
                        case 1:
                            ot8 ot8Var2 = new ot8(eVar2, 11, false);
                            ot8Var2.A0();
                            eVar2.showDialog(ot8Var2);
                            break;
                        case 2:
                            ot8 ot8Var3 = new ot8(eVar2, 1, false);
                            ot8Var3.A0();
                            eVar2.showDialog(ot8Var3);
                            break;
                        case 3:
                            ot8 ot8Var4 = new ot8(eVar2, 2, false);
                            ot8Var4.A0();
                            eVar2.showDialog(ot8Var4);
                            break;
                        case 4:
                            ot8 ot8Var5 = new ot8(eVar2, 8, false);
                            ot8Var5.A0();
                            eVar2.showDialog(ot8Var5);
                            break;
                        case 5:
                            ot8 ot8Var6 = new ot8(eVar2, 3, false);
                            ot8Var6.A0();
                            eVar2.showDialog(ot8Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            ot8 ot8Var7 = new ot8(eVar2, 4, false);
                            ot8Var7.A0();
                            eVar2.showDialog(ot8Var7);
                            break;
                        case 8:
                            ot8 ot8Var8 = new ot8(eVar2, 5, false);
                            ot8Var8.A0();
                            eVar2.showDialog(ot8Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            ot8 ot8Var9 = new ot8(eVar2, 9, false);
                            ot8Var9.A0();
                            eVar2.showDialog(ot8Var9);
                            break;
                        case 11:
                            ot8 ot8Var10 = new ot8(eVar2, 6, false);
                            ot8Var10.A0();
                            eVar2.showDialog(ot8Var10);
                            break;
                        case 12:
                            ot8 ot8Var11 = new ot8(eVar2, 7, false);
                            ot8Var11.A0();
                            eVar2.showDialog(ot8Var11);
                            break;
                        case 13:
                            ot8 ot8Var12 = new ot8(eVar2, 10, false);
                            ot8Var12.A0();
                            eVar2.showDialog(ot8Var12);
                            break;
                        case 14:
                            ot8 ot8Var13 = new ot8(eVar2, 12, false);
                            ot8Var13.A0();
                            eVar2.showDialog(ot8Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new ef6());
                            break;
                        case 16:
                            ef6 ef6Var = new ef6();
                            eVar2.presentFragment(ef6Var);
                            ef6Var.b0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            break;
                        case 18:
                            ef6 ef6Var2 = new ef6();
                            eVar2.presentFragment(ef6Var2);
                            ef6Var2.c0(3);
                            ef6Var2.b0(1);
                            break;
                        case 19:
                            ef6 ef6Var3 = new ef6();
                            eVar2.presentFragment(ef6Var3);
                            ef6Var3.c0(3);
                            ef6Var3.b0(2);
                            break;
                        case 20:
                            ef6 ef6Var4 = new ef6();
                            eVar2.presentFragment(ef6Var4);
                            ef6Var4.b0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            ef6 ef6Var5 = new ef6();
                            eVar2.presentFragment(ef6Var5);
                            ef6Var5.c0(28700);
                            ef6Var5.b0(16388);
                            break;
                        case 23:
                            ef6 ef6Var6 = new ef6();
                            eVar2.presentFragment(ef6Var6);
                            ef6Var6.c0(28700);
                            ef6Var6.b0(8200);
                            break;
                        case 24:
                            ef6 ef6Var7 = new ef6();
                            eVar2.presentFragment(ef6Var7);
                            ef6Var7.c0(28700);
                            ef6Var7.b0(4112);
                            break;
                        case 25:
                            ef6 ef6Var8 = new ef6();
                            eVar2.presentFragment(ef6Var8);
                            ef6Var8.b0(360928);
                            break;
                        case 26:
                            ef6 ef6Var9 = new ef6();
                            eVar2.presentFragment(ef6Var9);
                            ef6Var9.c0(360928);
                            ef6Var9.b0(32);
                            break;
                        case 27:
                            ef6 ef6Var10 = new ef6();
                            eVar2.presentFragment(ef6Var10);
                            ef6Var10.c0(360928);
                            ef6Var10.b0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            break;
                        default:
                            ef6 ef6Var11 = new ef6();
                            eVar2.presentFragment(ef6Var11);
                            ef6Var11.c0(360928);
                            ef6Var11.b0(128);
                            break;
                    }
                }
            });
        } else {
            f19Var18 = null;
        }
        if (F(currentAccount, 7)) {
            final byte b96 = 12;
            f19Var19 = new f19(811, fi6.L0(2131746666), fi6.L0(2131743787), R.drawable.msg_settings_premium, new Runnable() { // from class: a19
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b96;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            ot8 ot8Var = new ot8(eVar2, 0, false);
                            ot8Var.A0();
                            eVar2.showDialog(ot8Var);
                            break;
                        case 1:
                            ot8 ot8Var2 = new ot8(eVar2, 11, false);
                            ot8Var2.A0();
                            eVar2.showDialog(ot8Var2);
                            break;
                        case 2:
                            ot8 ot8Var3 = new ot8(eVar2, 1, false);
                            ot8Var3.A0();
                            eVar2.showDialog(ot8Var3);
                            break;
                        case 3:
                            ot8 ot8Var4 = new ot8(eVar2, 2, false);
                            ot8Var4.A0();
                            eVar2.showDialog(ot8Var4);
                            break;
                        case 4:
                            ot8 ot8Var5 = new ot8(eVar2, 8, false);
                            ot8Var5.A0();
                            eVar2.showDialog(ot8Var5);
                            break;
                        case 5:
                            ot8 ot8Var6 = new ot8(eVar2, 3, false);
                            ot8Var6.A0();
                            eVar2.showDialog(ot8Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            ot8 ot8Var7 = new ot8(eVar2, 4, false);
                            ot8Var7.A0();
                            eVar2.showDialog(ot8Var7);
                            break;
                        case 8:
                            ot8 ot8Var8 = new ot8(eVar2, 5, false);
                            ot8Var8.A0();
                            eVar2.showDialog(ot8Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            ot8 ot8Var9 = new ot8(eVar2, 9, false);
                            ot8Var9.A0();
                            eVar2.showDialog(ot8Var9);
                            break;
                        case 11:
                            ot8 ot8Var10 = new ot8(eVar2, 6, false);
                            ot8Var10.A0();
                            eVar2.showDialog(ot8Var10);
                            break;
                        case 12:
                            ot8 ot8Var11 = new ot8(eVar2, 7, false);
                            ot8Var11.A0();
                            eVar2.showDialog(ot8Var11);
                            break;
                        case 13:
                            ot8 ot8Var12 = new ot8(eVar2, 10, false);
                            ot8Var12.A0();
                            eVar2.showDialog(ot8Var12);
                            break;
                        case 14:
                            ot8 ot8Var13 = new ot8(eVar2, 12, false);
                            ot8Var13.A0();
                            eVar2.showDialog(ot8Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new ef6());
                            break;
                        case 16:
                            ef6 ef6Var = new ef6();
                            eVar2.presentFragment(ef6Var);
                            ef6Var.b0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            break;
                        case 18:
                            ef6 ef6Var2 = new ef6();
                            eVar2.presentFragment(ef6Var2);
                            ef6Var2.c0(3);
                            ef6Var2.b0(1);
                            break;
                        case 19:
                            ef6 ef6Var3 = new ef6();
                            eVar2.presentFragment(ef6Var3);
                            ef6Var3.c0(3);
                            ef6Var3.b0(2);
                            break;
                        case 20:
                            ef6 ef6Var4 = new ef6();
                            eVar2.presentFragment(ef6Var4);
                            ef6Var4.b0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            ef6 ef6Var5 = new ef6();
                            eVar2.presentFragment(ef6Var5);
                            ef6Var5.c0(28700);
                            ef6Var5.b0(16388);
                            break;
                        case 23:
                            ef6 ef6Var6 = new ef6();
                            eVar2.presentFragment(ef6Var6);
                            ef6Var6.c0(28700);
                            ef6Var6.b0(8200);
                            break;
                        case 24:
                            ef6 ef6Var7 = new ef6();
                            eVar2.presentFragment(ef6Var7);
                            ef6Var7.c0(28700);
                            ef6Var7.b0(4112);
                            break;
                        case 25:
                            ef6 ef6Var8 = new ef6();
                            eVar2.presentFragment(ef6Var8);
                            ef6Var8.b0(360928);
                            break;
                        case 26:
                            ef6 ef6Var9 = new ef6();
                            eVar2.presentFragment(ef6Var9);
                            ef6Var9.c0(360928);
                            ef6Var9.b0(32);
                            break;
                        case 27:
                            ef6 ef6Var10 = new ef6();
                            eVar2.presentFragment(ef6Var10);
                            ef6Var10.c0(360928);
                            ef6Var10.b0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            break;
                        default:
                            ef6 ef6Var11 = new ef6();
                            eVar2.presentFragment(ef6Var11);
                            ef6Var11.c0(360928);
                            ef6Var11.b0(128);
                            break;
                    }
                }
            });
        } else {
            f19Var19 = null;
        }
        if (F(currentAccount, 10)) {
            final byte b97 = 13;
            f19Var20 = new f19(812, fi6.L0(2131746664), fi6.L0(2131743787), R.drawable.msg_settings_premium, new Runnable() { // from class: a19
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b97;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            ot8 ot8Var = new ot8(eVar2, 0, false);
                            ot8Var.A0();
                            eVar2.showDialog(ot8Var);
                            break;
                        case 1:
                            ot8 ot8Var2 = new ot8(eVar2, 11, false);
                            ot8Var2.A0();
                            eVar2.showDialog(ot8Var2);
                            break;
                        case 2:
                            ot8 ot8Var3 = new ot8(eVar2, 1, false);
                            ot8Var3.A0();
                            eVar2.showDialog(ot8Var3);
                            break;
                        case 3:
                            ot8 ot8Var4 = new ot8(eVar2, 2, false);
                            ot8Var4.A0();
                            eVar2.showDialog(ot8Var4);
                            break;
                        case 4:
                            ot8 ot8Var5 = new ot8(eVar2, 8, false);
                            ot8Var5.A0();
                            eVar2.showDialog(ot8Var5);
                            break;
                        case 5:
                            ot8 ot8Var6 = new ot8(eVar2, 3, false);
                            ot8Var6.A0();
                            eVar2.showDialog(ot8Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            ot8 ot8Var7 = new ot8(eVar2, 4, false);
                            ot8Var7.A0();
                            eVar2.showDialog(ot8Var7);
                            break;
                        case 8:
                            ot8 ot8Var8 = new ot8(eVar2, 5, false);
                            ot8Var8.A0();
                            eVar2.showDialog(ot8Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            ot8 ot8Var9 = new ot8(eVar2, 9, false);
                            ot8Var9.A0();
                            eVar2.showDialog(ot8Var9);
                            break;
                        case 11:
                            ot8 ot8Var10 = new ot8(eVar2, 6, false);
                            ot8Var10.A0();
                            eVar2.showDialog(ot8Var10);
                            break;
                        case 12:
                            ot8 ot8Var11 = new ot8(eVar2, 7, false);
                            ot8Var11.A0();
                            eVar2.showDialog(ot8Var11);
                            break;
                        case 13:
                            ot8 ot8Var12 = new ot8(eVar2, 10, false);
                            ot8Var12.A0();
                            eVar2.showDialog(ot8Var12);
                            break;
                        case 14:
                            ot8 ot8Var13 = new ot8(eVar2, 12, false);
                            ot8Var13.A0();
                            eVar2.showDialog(ot8Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new ef6());
                            break;
                        case 16:
                            ef6 ef6Var = new ef6();
                            eVar2.presentFragment(ef6Var);
                            ef6Var.b0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            break;
                        case 18:
                            ef6 ef6Var2 = new ef6();
                            eVar2.presentFragment(ef6Var2);
                            ef6Var2.c0(3);
                            ef6Var2.b0(1);
                            break;
                        case 19:
                            ef6 ef6Var3 = new ef6();
                            eVar2.presentFragment(ef6Var3);
                            ef6Var3.c0(3);
                            ef6Var3.b0(2);
                            break;
                        case 20:
                            ef6 ef6Var4 = new ef6();
                            eVar2.presentFragment(ef6Var4);
                            ef6Var4.b0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            ef6 ef6Var5 = new ef6();
                            eVar2.presentFragment(ef6Var5);
                            ef6Var5.c0(28700);
                            ef6Var5.b0(16388);
                            break;
                        case 23:
                            ef6 ef6Var6 = new ef6();
                            eVar2.presentFragment(ef6Var6);
                            ef6Var6.c0(28700);
                            ef6Var6.b0(8200);
                            break;
                        case 24:
                            ef6 ef6Var7 = new ef6();
                            eVar2.presentFragment(ef6Var7);
                            ef6Var7.c0(28700);
                            ef6Var7.b0(4112);
                            break;
                        case 25:
                            ef6 ef6Var8 = new ef6();
                            eVar2.presentFragment(ef6Var8);
                            ef6Var8.b0(360928);
                            break;
                        case 26:
                            ef6 ef6Var9 = new ef6();
                            eVar2.presentFragment(ef6Var9);
                            ef6Var9.c0(360928);
                            ef6Var9.b0(32);
                            break;
                        case 27:
                            ef6 ef6Var10 = new ef6();
                            eVar2.presentFragment(ef6Var10);
                            ef6Var10.c0(360928);
                            ef6Var10.b0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            break;
                        default:
                            ef6 ef6Var11 = new ef6();
                            eVar2.presentFragment(ef6Var11);
                            ef6Var11.c0(360928);
                            ef6Var11.b0(128);
                            break;
                    }
                }
            });
        } else {
            f19Var20 = null;
        }
        if (F(currentAccount, 12)) {
            final byte b98 = 14;
            f19Var21 = new f19(813, fi6.L0(2131746648), fi6.L0(2131743787), R.drawable.msg_settings_premium, new Runnable() { // from class: a19
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b98;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            ot8 ot8Var = new ot8(eVar2, 0, false);
                            ot8Var.A0();
                            eVar2.showDialog(ot8Var);
                            break;
                        case 1:
                            ot8 ot8Var2 = new ot8(eVar2, 11, false);
                            ot8Var2.A0();
                            eVar2.showDialog(ot8Var2);
                            break;
                        case 2:
                            ot8 ot8Var3 = new ot8(eVar2, 1, false);
                            ot8Var3.A0();
                            eVar2.showDialog(ot8Var3);
                            break;
                        case 3:
                            ot8 ot8Var4 = new ot8(eVar2, 2, false);
                            ot8Var4.A0();
                            eVar2.showDialog(ot8Var4);
                            break;
                        case 4:
                            ot8 ot8Var5 = new ot8(eVar2, 8, false);
                            ot8Var5.A0();
                            eVar2.showDialog(ot8Var5);
                            break;
                        case 5:
                            ot8 ot8Var6 = new ot8(eVar2, 3, false);
                            ot8Var6.A0();
                            eVar2.showDialog(ot8Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            ot8 ot8Var7 = new ot8(eVar2, 4, false);
                            ot8Var7.A0();
                            eVar2.showDialog(ot8Var7);
                            break;
                        case 8:
                            ot8 ot8Var8 = new ot8(eVar2, 5, false);
                            ot8Var8.A0();
                            eVar2.showDialog(ot8Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            ot8 ot8Var9 = new ot8(eVar2, 9, false);
                            ot8Var9.A0();
                            eVar2.showDialog(ot8Var9);
                            break;
                        case 11:
                            ot8 ot8Var10 = new ot8(eVar2, 6, false);
                            ot8Var10.A0();
                            eVar2.showDialog(ot8Var10);
                            break;
                        case 12:
                            ot8 ot8Var11 = new ot8(eVar2, 7, false);
                            ot8Var11.A0();
                            eVar2.showDialog(ot8Var11);
                            break;
                        case 13:
                            ot8 ot8Var12 = new ot8(eVar2, 10, false);
                            ot8Var12.A0();
                            eVar2.showDialog(ot8Var12);
                            break;
                        case 14:
                            ot8 ot8Var13 = new ot8(eVar2, 12, false);
                            ot8Var13.A0();
                            eVar2.showDialog(ot8Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new ef6());
                            break;
                        case 16:
                            ef6 ef6Var = new ef6();
                            eVar2.presentFragment(ef6Var);
                            ef6Var.b0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new gt(0));
                            break;
                        case 18:
                            ef6 ef6Var2 = new ef6();
                            eVar2.presentFragment(ef6Var2);
                            ef6Var2.c0(3);
                            ef6Var2.b0(1);
                            break;
                        case 19:
                            ef6 ef6Var3 = new ef6();
                            eVar2.presentFragment(ef6Var3);
                            ef6Var3.c0(3);
                            ef6Var3.b0(2);
                            break;
                        case 20:
                            ef6 ef6Var4 = new ef6();
                            eVar2.presentFragment(ef6Var4);
                            ef6Var4.b0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            ef6 ef6Var5 = new ef6();
                            eVar2.presentFragment(ef6Var5);
                            ef6Var5.c0(28700);
                            ef6Var5.b0(16388);
                            break;
                        case 23:
                            ef6 ef6Var6 = new ef6();
                            eVar2.presentFragment(ef6Var6);
                            ef6Var6.c0(28700);
                            ef6Var6.b0(8200);
                            break;
                        case 24:
                            ef6 ef6Var7 = new ef6();
                            eVar2.presentFragment(ef6Var7);
                            ef6Var7.c0(28700);
                            ef6Var7.b0(4112);
                            break;
                        case 25:
                            ef6 ef6Var8 = new ef6();
                            eVar2.presentFragment(ef6Var8);
                            ef6Var8.b0(360928);
                            break;
                        case 26:
                            ef6 ef6Var9 = new ef6();
                            eVar2.presentFragment(ef6Var9);
                            ef6Var9.c0(360928);
                            ef6Var9.b0(32);
                            break;
                        case 27:
                            ef6 ef6Var10 = new ef6();
                            eVar2.presentFragment(ef6Var10);
                            ef6Var10.c0(360928);
                            ef6Var10.b0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new gt(1));
                            break;
                        default:
                            ef6 ef6Var11 = new ef6();
                            eVar2.presentFragment(ef6Var11);
                            ef6Var11.c0(360928);
                            ef6Var11.b0(128);
                            break;
                    }
                }
            });
        } else {
            f19Var21 = null;
        }
        final byte b99 = 15;
        f19 f19Var134 = new f19(900, fi6.L0(2131746710), null, R.drawable.msg2_battery, new Runnable() { // from class: a19
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b99;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        ot8 ot8Var = new ot8(eVar2, 0, false);
                        ot8Var.A0();
                        eVar2.showDialog(ot8Var);
                        break;
                    case 1:
                        ot8 ot8Var2 = new ot8(eVar2, 11, false);
                        ot8Var2.A0();
                        eVar2.showDialog(ot8Var2);
                        break;
                    case 2:
                        ot8 ot8Var3 = new ot8(eVar2, 1, false);
                        ot8Var3.A0();
                        eVar2.showDialog(ot8Var3);
                        break;
                    case 3:
                        ot8 ot8Var4 = new ot8(eVar2, 2, false);
                        ot8Var4.A0();
                        eVar2.showDialog(ot8Var4);
                        break;
                    case 4:
                        ot8 ot8Var5 = new ot8(eVar2, 8, false);
                        ot8Var5.A0();
                        eVar2.showDialog(ot8Var5);
                        break;
                    case 5:
                        ot8 ot8Var6 = new ot8(eVar2, 3, false);
                        ot8Var6.A0();
                        eVar2.showDialog(ot8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        ot8 ot8Var7 = new ot8(eVar2, 4, false);
                        ot8Var7.A0();
                        eVar2.showDialog(ot8Var7);
                        break;
                    case 8:
                        ot8 ot8Var8 = new ot8(eVar2, 5, false);
                        ot8Var8.A0();
                        eVar2.showDialog(ot8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        ot8 ot8Var9 = new ot8(eVar2, 9, false);
                        ot8Var9.A0();
                        eVar2.showDialog(ot8Var9);
                        break;
                    case 11:
                        ot8 ot8Var10 = new ot8(eVar2, 6, false);
                        ot8Var10.A0();
                        eVar2.showDialog(ot8Var10);
                        break;
                    case 12:
                        ot8 ot8Var11 = new ot8(eVar2, 7, false);
                        ot8Var11.A0();
                        eVar2.showDialog(ot8Var11);
                        break;
                    case 13:
                        ot8 ot8Var12 = new ot8(eVar2, 10, false);
                        ot8Var12.A0();
                        eVar2.showDialog(ot8Var12);
                        break;
                    case 14:
                        ot8 ot8Var13 = new ot8(eVar2, 12, false);
                        ot8Var13.A0();
                        eVar2.showDialog(ot8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new ef6());
                        break;
                    case 16:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.b0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        break;
                    case 18:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(3);
                        ef6Var2.b0(1);
                        break;
                    case 19:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.c0(3);
                        ef6Var3.b0(2);
                        break;
                    case 20:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.c0(28700);
                        ef6Var5.b0(16388);
                        break;
                    case 23:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        ef6Var6.c0(28700);
                        ef6Var6.b0(8200);
                        break;
                    case 24:
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(28700);
                        ef6Var7.b0(4112);
                        break;
                    case 25:
                        ef6 ef6Var8 = new ef6();
                        eVar2.presentFragment(ef6Var8);
                        ef6Var8.b0(360928);
                        break;
                    case 26:
                        ef6 ef6Var9 = new ef6();
                        eVar2.presentFragment(ef6Var9);
                        ef6Var9.c0(360928);
                        ef6Var9.b0(32);
                        break;
                    case 27:
                        ef6 ef6Var10 = new ef6();
                        eVar2.presentFragment(ef6Var10);
                        ef6Var10.c0(360928);
                        ef6Var10.b0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        break;
                    default:
                        ef6 ef6Var11 = new ef6();
                        eVar2.presentFragment(ef6Var11);
                        ef6Var11.c0(360928);
                        ef6Var11.b0(128);
                        break;
                }
            }
        });
        f19Var134.h = "tg://settings/power-saving";
        final byte b100 = 16;
        f19 f19Var135 = new f19(901, fi6.L0(2131748568), fi6.L0(2131746710), R.drawable.msg2_battery, new Runnable() { // from class: a19
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b100;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        ot8 ot8Var = new ot8(eVar2, 0, false);
                        ot8Var.A0();
                        eVar2.showDialog(ot8Var);
                        break;
                    case 1:
                        ot8 ot8Var2 = new ot8(eVar2, 11, false);
                        ot8Var2.A0();
                        eVar2.showDialog(ot8Var2);
                        break;
                    case 2:
                        ot8 ot8Var3 = new ot8(eVar2, 1, false);
                        ot8Var3.A0();
                        eVar2.showDialog(ot8Var3);
                        break;
                    case 3:
                        ot8 ot8Var4 = new ot8(eVar2, 2, false);
                        ot8Var4.A0();
                        eVar2.showDialog(ot8Var4);
                        break;
                    case 4:
                        ot8 ot8Var5 = new ot8(eVar2, 8, false);
                        ot8Var5.A0();
                        eVar2.showDialog(ot8Var5);
                        break;
                    case 5:
                        ot8 ot8Var6 = new ot8(eVar2, 3, false);
                        ot8Var6.A0();
                        eVar2.showDialog(ot8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        ot8 ot8Var7 = new ot8(eVar2, 4, false);
                        ot8Var7.A0();
                        eVar2.showDialog(ot8Var7);
                        break;
                    case 8:
                        ot8 ot8Var8 = new ot8(eVar2, 5, false);
                        ot8Var8.A0();
                        eVar2.showDialog(ot8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        ot8 ot8Var9 = new ot8(eVar2, 9, false);
                        ot8Var9.A0();
                        eVar2.showDialog(ot8Var9);
                        break;
                    case 11:
                        ot8 ot8Var10 = new ot8(eVar2, 6, false);
                        ot8Var10.A0();
                        eVar2.showDialog(ot8Var10);
                        break;
                    case 12:
                        ot8 ot8Var11 = new ot8(eVar2, 7, false);
                        ot8Var11.A0();
                        eVar2.showDialog(ot8Var11);
                        break;
                    case 13:
                        ot8 ot8Var12 = new ot8(eVar2, 10, false);
                        ot8Var12.A0();
                        eVar2.showDialog(ot8Var12);
                        break;
                    case 14:
                        ot8 ot8Var13 = new ot8(eVar2, 12, false);
                        ot8Var13.A0();
                        eVar2.showDialog(ot8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new ef6());
                        break;
                    case 16:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.b0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        break;
                    case 18:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(3);
                        ef6Var2.b0(1);
                        break;
                    case 19:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.c0(3);
                        ef6Var3.b0(2);
                        break;
                    case 20:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.c0(28700);
                        ef6Var5.b0(16388);
                        break;
                    case 23:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        ef6Var6.c0(28700);
                        ef6Var6.b0(8200);
                        break;
                    case 24:
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(28700);
                        ef6Var7.b0(4112);
                        break;
                    case 25:
                        ef6 ef6Var8 = new ef6();
                        eVar2.presentFragment(ef6Var8);
                        ef6Var8.b0(360928);
                        break;
                    case 26:
                        ef6 ef6Var9 = new ef6();
                        eVar2.presentFragment(ef6Var9);
                        ef6Var9.c0(360928);
                        ef6Var9.b0(32);
                        break;
                    case 27:
                        ef6 ef6Var10 = new ef6();
                        eVar2.presentFragment(ef6Var10);
                        ef6Var10.c0(360928);
                        ef6Var10.b0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        break;
                    default:
                        ef6 ef6Var11 = new ef6();
                        eVar2.presentFragment(ef6Var11);
                        ef6Var11.c0(360928);
                        ef6Var11.b0(128);
                        break;
                }
            }
        });
        f19Var135.h = "tg://settings/power-saving/stickers";
        final byte b101 = 18;
        f19 f19Var136 = new f19(902, fi6.L0(2131748580), null, fi6.L0(2131746710), fi6.L0(2131748568), R.drawable.msg2_battery, new Runnable() { // from class: a19
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b101;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        ot8 ot8Var = new ot8(eVar2, 0, false);
                        ot8Var.A0();
                        eVar2.showDialog(ot8Var);
                        break;
                    case 1:
                        ot8 ot8Var2 = new ot8(eVar2, 11, false);
                        ot8Var2.A0();
                        eVar2.showDialog(ot8Var2);
                        break;
                    case 2:
                        ot8 ot8Var3 = new ot8(eVar2, 1, false);
                        ot8Var3.A0();
                        eVar2.showDialog(ot8Var3);
                        break;
                    case 3:
                        ot8 ot8Var4 = new ot8(eVar2, 2, false);
                        ot8Var4.A0();
                        eVar2.showDialog(ot8Var4);
                        break;
                    case 4:
                        ot8 ot8Var5 = new ot8(eVar2, 8, false);
                        ot8Var5.A0();
                        eVar2.showDialog(ot8Var5);
                        break;
                    case 5:
                        ot8 ot8Var6 = new ot8(eVar2, 3, false);
                        ot8Var6.A0();
                        eVar2.showDialog(ot8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        ot8 ot8Var7 = new ot8(eVar2, 4, false);
                        ot8Var7.A0();
                        eVar2.showDialog(ot8Var7);
                        break;
                    case 8:
                        ot8 ot8Var8 = new ot8(eVar2, 5, false);
                        ot8Var8.A0();
                        eVar2.showDialog(ot8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        ot8 ot8Var9 = new ot8(eVar2, 9, false);
                        ot8Var9.A0();
                        eVar2.showDialog(ot8Var9);
                        break;
                    case 11:
                        ot8 ot8Var10 = new ot8(eVar2, 6, false);
                        ot8Var10.A0();
                        eVar2.showDialog(ot8Var10);
                        break;
                    case 12:
                        ot8 ot8Var11 = new ot8(eVar2, 7, false);
                        ot8Var11.A0();
                        eVar2.showDialog(ot8Var11);
                        break;
                    case 13:
                        ot8 ot8Var12 = new ot8(eVar2, 10, false);
                        ot8Var12.A0();
                        eVar2.showDialog(ot8Var12);
                        break;
                    case 14:
                        ot8 ot8Var13 = new ot8(eVar2, 12, false);
                        ot8Var13.A0();
                        eVar2.showDialog(ot8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new ef6());
                        break;
                    case 16:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.b0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        break;
                    case 18:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(3);
                        ef6Var2.b0(1);
                        break;
                    case 19:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.c0(3);
                        ef6Var3.b0(2);
                        break;
                    case 20:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.c0(28700);
                        ef6Var5.b0(16388);
                        break;
                    case 23:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        ef6Var6.c0(28700);
                        ef6Var6.b0(8200);
                        break;
                    case 24:
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(28700);
                        ef6Var7.b0(4112);
                        break;
                    case 25:
                        ef6 ef6Var8 = new ef6();
                        eVar2.presentFragment(ef6Var8);
                        ef6Var8.b0(360928);
                        break;
                    case 26:
                        ef6 ef6Var9 = new ef6();
                        eVar2.presentFragment(ef6Var9);
                        ef6Var9.c0(360928);
                        ef6Var9.b0(32);
                        break;
                    case 27:
                        ef6 ef6Var10 = new ef6();
                        eVar2.presentFragment(ef6Var10);
                        ef6Var10.c0(360928);
                        ef6Var10.b0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        break;
                    default:
                        ef6 ef6Var11 = new ef6();
                        eVar2.presentFragment(ef6Var11);
                        ef6Var11.c0(360928);
                        ef6Var11.b0(128);
                        break;
                }
            }
        });
        final byte b102 = 19;
        f19 f19Var137 = new f19(903, fi6.L0(2131748582), null, fi6.L0(2131746710), fi6.L0(2131748568), R.drawable.msg2_battery, new Runnable() { // from class: a19
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b102;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        ot8 ot8Var = new ot8(eVar2, 0, false);
                        ot8Var.A0();
                        eVar2.showDialog(ot8Var);
                        break;
                    case 1:
                        ot8 ot8Var2 = new ot8(eVar2, 11, false);
                        ot8Var2.A0();
                        eVar2.showDialog(ot8Var2);
                        break;
                    case 2:
                        ot8 ot8Var3 = new ot8(eVar2, 1, false);
                        ot8Var3.A0();
                        eVar2.showDialog(ot8Var3);
                        break;
                    case 3:
                        ot8 ot8Var4 = new ot8(eVar2, 2, false);
                        ot8Var4.A0();
                        eVar2.showDialog(ot8Var4);
                        break;
                    case 4:
                        ot8 ot8Var5 = new ot8(eVar2, 8, false);
                        ot8Var5.A0();
                        eVar2.showDialog(ot8Var5);
                        break;
                    case 5:
                        ot8 ot8Var6 = new ot8(eVar2, 3, false);
                        ot8Var6.A0();
                        eVar2.showDialog(ot8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        ot8 ot8Var7 = new ot8(eVar2, 4, false);
                        ot8Var7.A0();
                        eVar2.showDialog(ot8Var7);
                        break;
                    case 8:
                        ot8 ot8Var8 = new ot8(eVar2, 5, false);
                        ot8Var8.A0();
                        eVar2.showDialog(ot8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        ot8 ot8Var9 = new ot8(eVar2, 9, false);
                        ot8Var9.A0();
                        eVar2.showDialog(ot8Var9);
                        break;
                    case 11:
                        ot8 ot8Var10 = new ot8(eVar2, 6, false);
                        ot8Var10.A0();
                        eVar2.showDialog(ot8Var10);
                        break;
                    case 12:
                        ot8 ot8Var11 = new ot8(eVar2, 7, false);
                        ot8Var11.A0();
                        eVar2.showDialog(ot8Var11);
                        break;
                    case 13:
                        ot8 ot8Var12 = new ot8(eVar2, 10, false);
                        ot8Var12.A0();
                        eVar2.showDialog(ot8Var12);
                        break;
                    case 14:
                        ot8 ot8Var13 = new ot8(eVar2, 12, false);
                        ot8Var13.A0();
                        eVar2.showDialog(ot8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new ef6());
                        break;
                    case 16:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.b0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        break;
                    case 18:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(3);
                        ef6Var2.b0(1);
                        break;
                    case 19:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.c0(3);
                        ef6Var3.b0(2);
                        break;
                    case 20:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.c0(28700);
                        ef6Var5.b0(16388);
                        break;
                    case 23:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        ef6Var6.c0(28700);
                        ef6Var6.b0(8200);
                        break;
                    case 24:
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(28700);
                        ef6Var7.b0(4112);
                        break;
                    case 25:
                        ef6 ef6Var8 = new ef6();
                        eVar2.presentFragment(ef6Var8);
                        ef6Var8.b0(360928);
                        break;
                    case 26:
                        ef6 ef6Var9 = new ef6();
                        eVar2.presentFragment(ef6Var9);
                        ef6Var9.c0(360928);
                        ef6Var9.b0(32);
                        break;
                    case 27:
                        ef6 ef6Var10 = new ef6();
                        eVar2.presentFragment(ef6Var10);
                        ef6Var10.c0(360928);
                        ef6Var10.b0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        break;
                    default:
                        ef6 ef6Var11 = new ef6();
                        eVar2.presentFragment(ef6Var11);
                        ef6Var11.c0(360928);
                        ef6Var11.b0(128);
                        break;
                }
            }
        });
        final byte b103 = 20;
        f19 f19Var138 = new f19(904, fi6.L0(2131748573), fi6.L0(2131746710), R.drawable.msg2_battery, new Runnable() { // from class: a19
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b103;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        ot8 ot8Var = new ot8(eVar2, 0, false);
                        ot8Var.A0();
                        eVar2.showDialog(ot8Var);
                        break;
                    case 1:
                        ot8 ot8Var2 = new ot8(eVar2, 11, false);
                        ot8Var2.A0();
                        eVar2.showDialog(ot8Var2);
                        break;
                    case 2:
                        ot8 ot8Var3 = new ot8(eVar2, 1, false);
                        ot8Var3.A0();
                        eVar2.showDialog(ot8Var3);
                        break;
                    case 3:
                        ot8 ot8Var4 = new ot8(eVar2, 2, false);
                        ot8Var4.A0();
                        eVar2.showDialog(ot8Var4);
                        break;
                    case 4:
                        ot8 ot8Var5 = new ot8(eVar2, 8, false);
                        ot8Var5.A0();
                        eVar2.showDialog(ot8Var5);
                        break;
                    case 5:
                        ot8 ot8Var6 = new ot8(eVar2, 3, false);
                        ot8Var6.A0();
                        eVar2.showDialog(ot8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        ot8 ot8Var7 = new ot8(eVar2, 4, false);
                        ot8Var7.A0();
                        eVar2.showDialog(ot8Var7);
                        break;
                    case 8:
                        ot8 ot8Var8 = new ot8(eVar2, 5, false);
                        ot8Var8.A0();
                        eVar2.showDialog(ot8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        ot8 ot8Var9 = new ot8(eVar2, 9, false);
                        ot8Var9.A0();
                        eVar2.showDialog(ot8Var9);
                        break;
                    case 11:
                        ot8 ot8Var10 = new ot8(eVar2, 6, false);
                        ot8Var10.A0();
                        eVar2.showDialog(ot8Var10);
                        break;
                    case 12:
                        ot8 ot8Var11 = new ot8(eVar2, 7, false);
                        ot8Var11.A0();
                        eVar2.showDialog(ot8Var11);
                        break;
                    case 13:
                        ot8 ot8Var12 = new ot8(eVar2, 10, false);
                        ot8Var12.A0();
                        eVar2.showDialog(ot8Var12);
                        break;
                    case 14:
                        ot8 ot8Var13 = new ot8(eVar2, 12, false);
                        ot8Var13.A0();
                        eVar2.showDialog(ot8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new ef6());
                        break;
                    case 16:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.b0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        break;
                    case 18:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(3);
                        ef6Var2.b0(1);
                        break;
                    case 19:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.c0(3);
                        ef6Var3.b0(2);
                        break;
                    case 20:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.c0(28700);
                        ef6Var5.b0(16388);
                        break;
                    case 23:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        ef6Var6.c0(28700);
                        ef6Var6.b0(8200);
                        break;
                    case 24:
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(28700);
                        ef6Var7.b0(4112);
                        break;
                    case 25:
                        ef6 ef6Var8 = new ef6();
                        eVar2.presentFragment(ef6Var8);
                        ef6Var8.b0(360928);
                        break;
                    case 26:
                        ef6 ef6Var9 = new ef6();
                        eVar2.presentFragment(ef6Var9);
                        ef6Var9.c0(360928);
                        ef6Var9.b0(32);
                        break;
                    case 27:
                        ef6 ef6Var10 = new ef6();
                        eVar2.presentFragment(ef6Var10);
                        ef6Var10.c0(360928);
                        ef6Var10.b0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        break;
                    default:
                        ef6 ef6Var11 = new ef6();
                        eVar2.presentFragment(ef6Var11);
                        ef6Var11.c0(360928);
                        ef6Var11.b0(128);
                        break;
                }
            }
        });
        f19Var138.h = "tg://settings/power-saving/emoji";
        final byte b104 = 22;
        f19 f19Var139 = new f19(905, fi6.L0(2131748580), null, fi6.L0(2131746710), fi6.L0(2131748573), R.drawable.msg2_battery, new Runnable() { // from class: a19
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b104;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        ot8 ot8Var = new ot8(eVar2, 0, false);
                        ot8Var.A0();
                        eVar2.showDialog(ot8Var);
                        break;
                    case 1:
                        ot8 ot8Var2 = new ot8(eVar2, 11, false);
                        ot8Var2.A0();
                        eVar2.showDialog(ot8Var2);
                        break;
                    case 2:
                        ot8 ot8Var3 = new ot8(eVar2, 1, false);
                        ot8Var3.A0();
                        eVar2.showDialog(ot8Var3);
                        break;
                    case 3:
                        ot8 ot8Var4 = new ot8(eVar2, 2, false);
                        ot8Var4.A0();
                        eVar2.showDialog(ot8Var4);
                        break;
                    case 4:
                        ot8 ot8Var5 = new ot8(eVar2, 8, false);
                        ot8Var5.A0();
                        eVar2.showDialog(ot8Var5);
                        break;
                    case 5:
                        ot8 ot8Var6 = new ot8(eVar2, 3, false);
                        ot8Var6.A0();
                        eVar2.showDialog(ot8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        ot8 ot8Var7 = new ot8(eVar2, 4, false);
                        ot8Var7.A0();
                        eVar2.showDialog(ot8Var7);
                        break;
                    case 8:
                        ot8 ot8Var8 = new ot8(eVar2, 5, false);
                        ot8Var8.A0();
                        eVar2.showDialog(ot8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        ot8 ot8Var9 = new ot8(eVar2, 9, false);
                        ot8Var9.A0();
                        eVar2.showDialog(ot8Var9);
                        break;
                    case 11:
                        ot8 ot8Var10 = new ot8(eVar2, 6, false);
                        ot8Var10.A0();
                        eVar2.showDialog(ot8Var10);
                        break;
                    case 12:
                        ot8 ot8Var11 = new ot8(eVar2, 7, false);
                        ot8Var11.A0();
                        eVar2.showDialog(ot8Var11);
                        break;
                    case 13:
                        ot8 ot8Var12 = new ot8(eVar2, 10, false);
                        ot8Var12.A0();
                        eVar2.showDialog(ot8Var12);
                        break;
                    case 14:
                        ot8 ot8Var13 = new ot8(eVar2, 12, false);
                        ot8Var13.A0();
                        eVar2.showDialog(ot8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new ef6());
                        break;
                    case 16:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.b0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        break;
                    case 18:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(3);
                        ef6Var2.b0(1);
                        break;
                    case 19:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.c0(3);
                        ef6Var3.b0(2);
                        break;
                    case 20:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.c0(28700);
                        ef6Var5.b0(16388);
                        break;
                    case 23:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        ef6Var6.c0(28700);
                        ef6Var6.b0(8200);
                        break;
                    case 24:
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(28700);
                        ef6Var7.b0(4112);
                        break;
                    case 25:
                        ef6 ef6Var8 = new ef6();
                        eVar2.presentFragment(ef6Var8);
                        ef6Var8.b0(360928);
                        break;
                    case 26:
                        ef6 ef6Var9 = new ef6();
                        eVar2.presentFragment(ef6Var9);
                        ef6Var9.c0(360928);
                        ef6Var9.b0(32);
                        break;
                    case 27:
                        ef6 ef6Var10 = new ef6();
                        eVar2.presentFragment(ef6Var10);
                        ef6Var10.c0(360928);
                        ef6Var10.b0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        break;
                    default:
                        ef6 ef6Var11 = new ef6();
                        eVar2.presentFragment(ef6Var11);
                        ef6Var11.c0(360928);
                        ef6Var11.b0(128);
                        break;
                }
            }
        });
        final byte b105 = 23;
        f19 f19Var140 = new f19(906, fi6.L0(2131748579), null, fi6.L0(2131746710), fi6.L0(2131748573), R.drawable.msg2_battery, new Runnable() { // from class: a19
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b105;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        ot8 ot8Var = new ot8(eVar2, 0, false);
                        ot8Var.A0();
                        eVar2.showDialog(ot8Var);
                        break;
                    case 1:
                        ot8 ot8Var2 = new ot8(eVar2, 11, false);
                        ot8Var2.A0();
                        eVar2.showDialog(ot8Var2);
                        break;
                    case 2:
                        ot8 ot8Var3 = new ot8(eVar2, 1, false);
                        ot8Var3.A0();
                        eVar2.showDialog(ot8Var3);
                        break;
                    case 3:
                        ot8 ot8Var4 = new ot8(eVar2, 2, false);
                        ot8Var4.A0();
                        eVar2.showDialog(ot8Var4);
                        break;
                    case 4:
                        ot8 ot8Var5 = new ot8(eVar2, 8, false);
                        ot8Var5.A0();
                        eVar2.showDialog(ot8Var5);
                        break;
                    case 5:
                        ot8 ot8Var6 = new ot8(eVar2, 3, false);
                        ot8Var6.A0();
                        eVar2.showDialog(ot8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        ot8 ot8Var7 = new ot8(eVar2, 4, false);
                        ot8Var7.A0();
                        eVar2.showDialog(ot8Var7);
                        break;
                    case 8:
                        ot8 ot8Var8 = new ot8(eVar2, 5, false);
                        ot8Var8.A0();
                        eVar2.showDialog(ot8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        ot8 ot8Var9 = new ot8(eVar2, 9, false);
                        ot8Var9.A0();
                        eVar2.showDialog(ot8Var9);
                        break;
                    case 11:
                        ot8 ot8Var10 = new ot8(eVar2, 6, false);
                        ot8Var10.A0();
                        eVar2.showDialog(ot8Var10);
                        break;
                    case 12:
                        ot8 ot8Var11 = new ot8(eVar2, 7, false);
                        ot8Var11.A0();
                        eVar2.showDialog(ot8Var11);
                        break;
                    case 13:
                        ot8 ot8Var12 = new ot8(eVar2, 10, false);
                        ot8Var12.A0();
                        eVar2.showDialog(ot8Var12);
                        break;
                    case 14:
                        ot8 ot8Var13 = new ot8(eVar2, 12, false);
                        ot8Var13.A0();
                        eVar2.showDialog(ot8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new ef6());
                        break;
                    case 16:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.b0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        break;
                    case 18:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(3);
                        ef6Var2.b0(1);
                        break;
                    case 19:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.c0(3);
                        ef6Var3.b0(2);
                        break;
                    case 20:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.c0(28700);
                        ef6Var5.b0(16388);
                        break;
                    case 23:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        ef6Var6.c0(28700);
                        ef6Var6.b0(8200);
                        break;
                    case 24:
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(28700);
                        ef6Var7.b0(4112);
                        break;
                    case 25:
                        ef6 ef6Var8 = new ef6();
                        eVar2.presentFragment(ef6Var8);
                        ef6Var8.b0(360928);
                        break;
                    case 26:
                        ef6 ef6Var9 = new ef6();
                        eVar2.presentFragment(ef6Var9);
                        ef6Var9.c0(360928);
                        ef6Var9.b0(32);
                        break;
                    case 27:
                        ef6 ef6Var10 = new ef6();
                        eVar2.presentFragment(ef6Var10);
                        ef6Var10.c0(360928);
                        ef6Var10.b0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        break;
                    default:
                        ef6 ef6Var11 = new ef6();
                        eVar2.presentFragment(ef6Var11);
                        ef6Var11.c0(360928);
                        ef6Var11.b0(128);
                        break;
                }
            }
        });
        final byte b106 = 24;
        f19 f19Var141 = new f19(907, fi6.L0(2131748582), null, fi6.L0(2131746710), fi6.L0(2131748573), R.drawable.msg2_battery, new Runnable() { // from class: a19
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b106;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        ot8 ot8Var = new ot8(eVar2, 0, false);
                        ot8Var.A0();
                        eVar2.showDialog(ot8Var);
                        break;
                    case 1:
                        ot8 ot8Var2 = new ot8(eVar2, 11, false);
                        ot8Var2.A0();
                        eVar2.showDialog(ot8Var2);
                        break;
                    case 2:
                        ot8 ot8Var3 = new ot8(eVar2, 1, false);
                        ot8Var3.A0();
                        eVar2.showDialog(ot8Var3);
                        break;
                    case 3:
                        ot8 ot8Var4 = new ot8(eVar2, 2, false);
                        ot8Var4.A0();
                        eVar2.showDialog(ot8Var4);
                        break;
                    case 4:
                        ot8 ot8Var5 = new ot8(eVar2, 8, false);
                        ot8Var5.A0();
                        eVar2.showDialog(ot8Var5);
                        break;
                    case 5:
                        ot8 ot8Var6 = new ot8(eVar2, 3, false);
                        ot8Var6.A0();
                        eVar2.showDialog(ot8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        ot8 ot8Var7 = new ot8(eVar2, 4, false);
                        ot8Var7.A0();
                        eVar2.showDialog(ot8Var7);
                        break;
                    case 8:
                        ot8 ot8Var8 = new ot8(eVar2, 5, false);
                        ot8Var8.A0();
                        eVar2.showDialog(ot8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        ot8 ot8Var9 = new ot8(eVar2, 9, false);
                        ot8Var9.A0();
                        eVar2.showDialog(ot8Var9);
                        break;
                    case 11:
                        ot8 ot8Var10 = new ot8(eVar2, 6, false);
                        ot8Var10.A0();
                        eVar2.showDialog(ot8Var10);
                        break;
                    case 12:
                        ot8 ot8Var11 = new ot8(eVar2, 7, false);
                        ot8Var11.A0();
                        eVar2.showDialog(ot8Var11);
                        break;
                    case 13:
                        ot8 ot8Var12 = new ot8(eVar2, 10, false);
                        ot8Var12.A0();
                        eVar2.showDialog(ot8Var12);
                        break;
                    case 14:
                        ot8 ot8Var13 = new ot8(eVar2, 12, false);
                        ot8Var13.A0();
                        eVar2.showDialog(ot8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new ef6());
                        break;
                    case 16:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.b0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        break;
                    case 18:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(3);
                        ef6Var2.b0(1);
                        break;
                    case 19:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.c0(3);
                        ef6Var3.b0(2);
                        break;
                    case 20:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.c0(28700);
                        ef6Var5.b0(16388);
                        break;
                    case 23:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        ef6Var6.c0(28700);
                        ef6Var6.b0(8200);
                        break;
                    case 24:
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(28700);
                        ef6Var7.b0(4112);
                        break;
                    case 25:
                        ef6 ef6Var8 = new ef6();
                        eVar2.presentFragment(ef6Var8);
                        ef6Var8.b0(360928);
                        break;
                    case 26:
                        ef6 ef6Var9 = new ef6();
                        eVar2.presentFragment(ef6Var9);
                        ef6Var9.c0(360928);
                        ef6Var9.b0(32);
                        break;
                    case 27:
                        ef6 ef6Var10 = new ef6();
                        eVar2.presentFragment(ef6Var10);
                        ef6Var10.c0(360928);
                        ef6Var10.b0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        break;
                    default:
                        ef6 ef6Var11 = new ef6();
                        eVar2.presentFragment(ef6Var11);
                        ef6Var11.c0(360928);
                        ef6Var11.b0(128);
                        break;
                }
            }
        });
        final byte b107 = 25;
        f19 f19Var142 = new f19(908, fi6.L0(2131748574), fi6.L0(2131746710), R.drawable.msg2_battery, new Runnable() { // from class: a19
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b107;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        ot8 ot8Var = new ot8(eVar2, 0, false);
                        ot8Var.A0();
                        eVar2.showDialog(ot8Var);
                        break;
                    case 1:
                        ot8 ot8Var2 = new ot8(eVar2, 11, false);
                        ot8Var2.A0();
                        eVar2.showDialog(ot8Var2);
                        break;
                    case 2:
                        ot8 ot8Var3 = new ot8(eVar2, 1, false);
                        ot8Var3.A0();
                        eVar2.showDialog(ot8Var3);
                        break;
                    case 3:
                        ot8 ot8Var4 = new ot8(eVar2, 2, false);
                        ot8Var4.A0();
                        eVar2.showDialog(ot8Var4);
                        break;
                    case 4:
                        ot8 ot8Var5 = new ot8(eVar2, 8, false);
                        ot8Var5.A0();
                        eVar2.showDialog(ot8Var5);
                        break;
                    case 5:
                        ot8 ot8Var6 = new ot8(eVar2, 3, false);
                        ot8Var6.A0();
                        eVar2.showDialog(ot8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        ot8 ot8Var7 = new ot8(eVar2, 4, false);
                        ot8Var7.A0();
                        eVar2.showDialog(ot8Var7);
                        break;
                    case 8:
                        ot8 ot8Var8 = new ot8(eVar2, 5, false);
                        ot8Var8.A0();
                        eVar2.showDialog(ot8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        ot8 ot8Var9 = new ot8(eVar2, 9, false);
                        ot8Var9.A0();
                        eVar2.showDialog(ot8Var9);
                        break;
                    case 11:
                        ot8 ot8Var10 = new ot8(eVar2, 6, false);
                        ot8Var10.A0();
                        eVar2.showDialog(ot8Var10);
                        break;
                    case 12:
                        ot8 ot8Var11 = new ot8(eVar2, 7, false);
                        ot8Var11.A0();
                        eVar2.showDialog(ot8Var11);
                        break;
                    case 13:
                        ot8 ot8Var12 = new ot8(eVar2, 10, false);
                        ot8Var12.A0();
                        eVar2.showDialog(ot8Var12);
                        break;
                    case 14:
                        ot8 ot8Var13 = new ot8(eVar2, 12, false);
                        ot8Var13.A0();
                        eVar2.showDialog(ot8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new ef6());
                        break;
                    case 16:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.b0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        break;
                    case 18:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(3);
                        ef6Var2.b0(1);
                        break;
                    case 19:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.c0(3);
                        ef6Var3.b0(2);
                        break;
                    case 20:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.c0(28700);
                        ef6Var5.b0(16388);
                        break;
                    case 23:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        ef6Var6.c0(28700);
                        ef6Var6.b0(8200);
                        break;
                    case 24:
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(28700);
                        ef6Var7.b0(4112);
                        break;
                    case 25:
                        ef6 ef6Var8 = new ef6();
                        eVar2.presentFragment(ef6Var8);
                        ef6Var8.b0(360928);
                        break;
                    case 26:
                        ef6 ef6Var9 = new ef6();
                        eVar2.presentFragment(ef6Var9);
                        ef6Var9.c0(360928);
                        ef6Var9.b0(32);
                        break;
                    case 27:
                        ef6 ef6Var10 = new ef6();
                        eVar2.presentFragment(ef6Var10);
                        ef6Var10.c0(360928);
                        ef6Var10.b0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        break;
                    default:
                        ef6 ef6Var11 = new ef6();
                        eVar2.presentFragment(ef6Var11);
                        ef6Var11.c0(360928);
                        ef6Var11.b0(128);
                        break;
                }
            }
        });
        f19Var142.h = "tg://settings/power-saving/effects";
        final byte b108 = 26;
        f19 f19Var143 = new f19(909, fi6.L0(2131748577), null, fi6.L0(2131746710), fi6.L0(2131748574), R.drawable.msg2_battery, new Runnable() { // from class: a19
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b108;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        ot8 ot8Var = new ot8(eVar2, 0, false);
                        ot8Var.A0();
                        eVar2.showDialog(ot8Var);
                        break;
                    case 1:
                        ot8 ot8Var2 = new ot8(eVar2, 11, false);
                        ot8Var2.A0();
                        eVar2.showDialog(ot8Var2);
                        break;
                    case 2:
                        ot8 ot8Var3 = new ot8(eVar2, 1, false);
                        ot8Var3.A0();
                        eVar2.showDialog(ot8Var3);
                        break;
                    case 3:
                        ot8 ot8Var4 = new ot8(eVar2, 2, false);
                        ot8Var4.A0();
                        eVar2.showDialog(ot8Var4);
                        break;
                    case 4:
                        ot8 ot8Var5 = new ot8(eVar2, 8, false);
                        ot8Var5.A0();
                        eVar2.showDialog(ot8Var5);
                        break;
                    case 5:
                        ot8 ot8Var6 = new ot8(eVar2, 3, false);
                        ot8Var6.A0();
                        eVar2.showDialog(ot8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        ot8 ot8Var7 = new ot8(eVar2, 4, false);
                        ot8Var7.A0();
                        eVar2.showDialog(ot8Var7);
                        break;
                    case 8:
                        ot8 ot8Var8 = new ot8(eVar2, 5, false);
                        ot8Var8.A0();
                        eVar2.showDialog(ot8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        ot8 ot8Var9 = new ot8(eVar2, 9, false);
                        ot8Var9.A0();
                        eVar2.showDialog(ot8Var9);
                        break;
                    case 11:
                        ot8 ot8Var10 = new ot8(eVar2, 6, false);
                        ot8Var10.A0();
                        eVar2.showDialog(ot8Var10);
                        break;
                    case 12:
                        ot8 ot8Var11 = new ot8(eVar2, 7, false);
                        ot8Var11.A0();
                        eVar2.showDialog(ot8Var11);
                        break;
                    case 13:
                        ot8 ot8Var12 = new ot8(eVar2, 10, false);
                        ot8Var12.A0();
                        eVar2.showDialog(ot8Var12);
                        break;
                    case 14:
                        ot8 ot8Var13 = new ot8(eVar2, 12, false);
                        ot8Var13.A0();
                        eVar2.showDialog(ot8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new ef6());
                        break;
                    case 16:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.b0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        break;
                    case 18:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(3);
                        ef6Var2.b0(1);
                        break;
                    case 19:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.c0(3);
                        ef6Var3.b0(2);
                        break;
                    case 20:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.c0(28700);
                        ef6Var5.b0(16388);
                        break;
                    case 23:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        ef6Var6.c0(28700);
                        ef6Var6.b0(8200);
                        break;
                    case 24:
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(28700);
                        ef6Var7.b0(4112);
                        break;
                    case 25:
                        ef6 ef6Var8 = new ef6();
                        eVar2.presentFragment(ef6Var8);
                        ef6Var8.b0(360928);
                        break;
                    case 26:
                        ef6 ef6Var9 = new ef6();
                        eVar2.presentFragment(ef6Var9);
                        ef6Var9.c0(360928);
                        ef6Var9.b0(32);
                        break;
                    case 27:
                        ef6 ef6Var10 = new ef6();
                        eVar2.presentFragment(ef6Var10);
                        ef6Var10.c0(360928);
                        ef6Var10.b0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        break;
                    default:
                        ef6 ef6Var11 = new ef6();
                        eVar2.presentFragment(ef6Var11);
                        ef6Var11.c0(360928);
                        ef6Var11.b0(128);
                        break;
                }
            }
        });
        f19Var143.h = "tg://settings/power-saving/background";
        final byte b109 = 27;
        f19 f19Var144 = new f19(910, fi6.L0(2131748565), null, fi6.L0(2131746710), fi6.L0(2131748574), R.drawable.msg2_battery, new Runnable() { // from class: a19
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b109;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        ot8 ot8Var = new ot8(eVar2, 0, false);
                        ot8Var.A0();
                        eVar2.showDialog(ot8Var);
                        break;
                    case 1:
                        ot8 ot8Var2 = new ot8(eVar2, 11, false);
                        ot8Var2.A0();
                        eVar2.showDialog(ot8Var2);
                        break;
                    case 2:
                        ot8 ot8Var3 = new ot8(eVar2, 1, false);
                        ot8Var3.A0();
                        eVar2.showDialog(ot8Var3);
                        break;
                    case 3:
                        ot8 ot8Var4 = new ot8(eVar2, 2, false);
                        ot8Var4.A0();
                        eVar2.showDialog(ot8Var4);
                        break;
                    case 4:
                        ot8 ot8Var5 = new ot8(eVar2, 8, false);
                        ot8Var5.A0();
                        eVar2.showDialog(ot8Var5);
                        break;
                    case 5:
                        ot8 ot8Var6 = new ot8(eVar2, 3, false);
                        ot8Var6.A0();
                        eVar2.showDialog(ot8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        ot8 ot8Var7 = new ot8(eVar2, 4, false);
                        ot8Var7.A0();
                        eVar2.showDialog(ot8Var7);
                        break;
                    case 8:
                        ot8 ot8Var8 = new ot8(eVar2, 5, false);
                        ot8Var8.A0();
                        eVar2.showDialog(ot8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        ot8 ot8Var9 = new ot8(eVar2, 9, false);
                        ot8Var9.A0();
                        eVar2.showDialog(ot8Var9);
                        break;
                    case 11:
                        ot8 ot8Var10 = new ot8(eVar2, 6, false);
                        ot8Var10.A0();
                        eVar2.showDialog(ot8Var10);
                        break;
                    case 12:
                        ot8 ot8Var11 = new ot8(eVar2, 7, false);
                        ot8Var11.A0();
                        eVar2.showDialog(ot8Var11);
                        break;
                    case 13:
                        ot8 ot8Var12 = new ot8(eVar2, 10, false);
                        ot8Var12.A0();
                        eVar2.showDialog(ot8Var12);
                        break;
                    case 14:
                        ot8 ot8Var13 = new ot8(eVar2, 12, false);
                        ot8Var13.A0();
                        eVar2.showDialog(ot8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new ef6());
                        break;
                    case 16:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.b0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        break;
                    case 18:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(3);
                        ef6Var2.b0(1);
                        break;
                    case 19:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.c0(3);
                        ef6Var3.b0(2);
                        break;
                    case 20:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.c0(28700);
                        ef6Var5.b0(16388);
                        break;
                    case 23:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        ef6Var6.c0(28700);
                        ef6Var6.b0(8200);
                        break;
                    case 24:
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(28700);
                        ef6Var7.b0(4112);
                        break;
                    case 25:
                        ef6 ef6Var8 = new ef6();
                        eVar2.presentFragment(ef6Var8);
                        ef6Var8.b0(360928);
                        break;
                    case 26:
                        ef6 ef6Var9 = new ef6();
                        eVar2.presentFragment(ef6Var9);
                        ef6Var9.c0(360928);
                        ef6Var9.b0(32);
                        break;
                    case 27:
                        ef6 ef6Var10 = new ef6();
                        eVar2.presentFragment(ef6Var10);
                        ef6Var10.c0(360928);
                        ef6Var10.b0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        break;
                    default:
                        ef6 ef6Var11 = new ef6();
                        eVar2.presentFragment(ef6Var11);
                        ef6Var11.c0(360928);
                        ef6Var11.b0(128);
                        break;
                }
            }
        });
        final byte b110 = 29;
        f19 f19Var145 = new f19(911, fi6.L0(2131748569), null, fi6.L0(2131746710), fi6.L0(2131748574), R.drawable.msg2_battery, new Runnable() { // from class: a19
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b110;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        ot8 ot8Var = new ot8(eVar2, 0, false);
                        ot8Var.A0();
                        eVar2.showDialog(ot8Var);
                        break;
                    case 1:
                        ot8 ot8Var2 = new ot8(eVar2, 11, false);
                        ot8Var2.A0();
                        eVar2.showDialog(ot8Var2);
                        break;
                    case 2:
                        ot8 ot8Var3 = new ot8(eVar2, 1, false);
                        ot8Var3.A0();
                        eVar2.showDialog(ot8Var3);
                        break;
                    case 3:
                        ot8 ot8Var4 = new ot8(eVar2, 2, false);
                        ot8Var4.A0();
                        eVar2.showDialog(ot8Var4);
                        break;
                    case 4:
                        ot8 ot8Var5 = new ot8(eVar2, 8, false);
                        ot8Var5.A0();
                        eVar2.showDialog(ot8Var5);
                        break;
                    case 5:
                        ot8 ot8Var6 = new ot8(eVar2, 3, false);
                        ot8Var6.A0();
                        eVar2.showDialog(ot8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        ot8 ot8Var7 = new ot8(eVar2, 4, false);
                        ot8Var7.A0();
                        eVar2.showDialog(ot8Var7);
                        break;
                    case 8:
                        ot8 ot8Var8 = new ot8(eVar2, 5, false);
                        ot8Var8.A0();
                        eVar2.showDialog(ot8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        ot8 ot8Var9 = new ot8(eVar2, 9, false);
                        ot8Var9.A0();
                        eVar2.showDialog(ot8Var9);
                        break;
                    case 11:
                        ot8 ot8Var10 = new ot8(eVar2, 6, false);
                        ot8Var10.A0();
                        eVar2.showDialog(ot8Var10);
                        break;
                    case 12:
                        ot8 ot8Var11 = new ot8(eVar2, 7, false);
                        ot8Var11.A0();
                        eVar2.showDialog(ot8Var11);
                        break;
                    case 13:
                        ot8 ot8Var12 = new ot8(eVar2, 10, false);
                        ot8Var12.A0();
                        eVar2.showDialog(ot8Var12);
                        break;
                    case 14:
                        ot8 ot8Var13 = new ot8(eVar2, 12, false);
                        ot8Var13.A0();
                        eVar2.showDialog(ot8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new ef6());
                        break;
                    case 16:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.b0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new gt(0));
                        break;
                    case 18:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(3);
                        ef6Var2.b0(1);
                        break;
                    case 19:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.c0(3);
                        ef6Var3.b0(2);
                        break;
                    case 20:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.c0(28700);
                        ef6Var5.b0(16388);
                        break;
                    case 23:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        ef6Var6.c0(28700);
                        ef6Var6.b0(8200);
                        break;
                    case 24:
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(28700);
                        ef6Var7.b0(4112);
                        break;
                    case 25:
                        ef6 ef6Var8 = new ef6();
                        eVar2.presentFragment(ef6Var8);
                        ef6Var8.b0(360928);
                        break;
                    case 26:
                        ef6 ef6Var9 = new ef6();
                        eVar2.presentFragment(ef6Var9);
                        ef6Var9.c0(360928);
                        ef6Var9.b0(32);
                        break;
                    case 27:
                        ef6 ef6Var10 = new ef6();
                        eVar2.presentFragment(ef6Var10);
                        ef6Var10.c0(360928);
                        ef6Var10.b0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new gt(1));
                        break;
                    default:
                        ef6 ef6Var11 = new ef6();
                        eVar2.presentFragment(ef6Var11);
                        ef6Var11.c0(360928);
                        ef6Var11.b0(128);
                        break;
                }
            }
        });
        if (doa.e()) {
            final byte b111 = 0;
            f19Var22 = new f19(ov7.w5, fi6.L0(2131748576), null, fi6.L0(2131746710), fi6.L0(2131748574), R.drawable.msg2_battery, new Runnable() { // from class: b19
                @Override // java.lang.Runnable
                public final void run() {
                    byte b422 = b111;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b422) {
                        case 0:
                            ef6 ef6Var = new ef6();
                            eVar2.presentFragment(ef6Var);
                            ef6Var.c0(360928);
                            ef6Var.b0(256);
                            break;
                        case 1:
                            ef6 ef6Var2 = new ef6();
                            eVar2.presentFragment(ef6Var2);
                            ef6Var2.c0(360928);
                            ef6Var2.b0(32768);
                            break;
                        case 2:
                            ef6 ef6Var3 = new ef6();
                            eVar2.presentFragment(ef6Var3);
                            ef6Var3.b0(512);
                            break;
                        case 3:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 4:
                            ef6 ef6Var4 = new ef6();
                            eVar2.presentFragment(ef6Var4);
                            ef6Var4.b0(1024);
                            break;
                        case 5:
                            ef6 ef6Var5 = new ef6();
                            eVar2.presentFragment(ef6Var5);
                            ef6Var5.b0(2048);
                            break;
                        case 6:
                            ef6 ef6Var6 = new ef6();
                            eVar2.presentFragment(ef6Var6);
                            while (true) {
                                ArrayList arrayList = ef6Var6.s;
                                if (i >= arrayList.size()) {
                                    break;
                                } else if (((ye6) arrayList.get(i)).f) {
                                    ef6Var6.b.j1(new qh(ef6Var6, i, (byte) 10));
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
                            v11.u(eVar2.getParentActivity(), fi6.M0(2131743796, null));
                            break;
                        case 13:
                            v11.u(eVar2.getParentActivity(), fi6.M0(2131746425, null));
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
                            ef6 ef6Var7 = new ef6();
                            eVar2.presentFragment(ef6Var7);
                            ef6Var7.c0(3);
                            ef6Var7.b0(2);
                            break;
                        case 20:
                            eVar2.presentFragment(new x8(3));
                            break;
                        case 21:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            break;
                        case 22:
                            nw8 nw8Var = new nw8();
                            nw8Var.getMessagesController().F0(true);
                            eVar2.presentFragment(nw8Var);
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
            f19Var22 = null;
        }
        final byte b112 = 1;
        f19 f19Var146 = new f19(912, fi6.L0(2131748570), null, fi6.L0(2131746710), fi6.L0(2131748574), R.drawable.msg2_battery, new Runnable() { // from class: b19
            @Override // java.lang.Runnable
            public final void run() {
                byte b422 = b112;
                int i = 0;
                e eVar2 = eVar;
                switch (b422) {
                    case 0:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.c0(360928);
                        ef6Var.b0(256);
                        break;
                    case 1:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(360928);
                        ef6Var2.b0(32768);
                        break;
                    case 2:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.b0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(1024);
                        break;
                    case 5:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.b0(2048);
                        break;
                    case 6:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        while (true) {
                            ArrayList arrayList = ef6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ye6) arrayList.get(i)).f) {
                                ef6Var6.b.j1(new qh(ef6Var6, i, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131743796, null));
                        break;
                    case 13:
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131746425, null));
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
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(3);
                        ef6Var7.b0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        nw8 nw8Var = new nw8();
                        nw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(nw8Var);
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
        f19 f19Var147 = new f19(913, fi6.L0(2131748575), fi6.L0(2131746710), R.drawable.msg2_battery, new Runnable() { // from class: b19
            @Override // java.lang.Runnable
            public final void run() {
                byte b422 = b113;
                int i = 0;
                e eVar2 = eVar;
                switch (b422) {
                    case 0:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.c0(360928);
                        ef6Var.b0(256);
                        break;
                    case 1:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(360928);
                        ef6Var2.b0(32768);
                        break;
                    case 2:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.b0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(1024);
                        break;
                    case 5:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.b0(2048);
                        break;
                    case 6:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        while (true) {
                            ArrayList arrayList = ef6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ye6) arrayList.get(i)).f) {
                                ef6Var6.b.j1(new qh(ef6Var6, i, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131743796, null));
                        break;
                    case 13:
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131746425, null));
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
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(3);
                        ef6Var7.b0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        nw8 nw8Var = new nw8();
                        nw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(nw8Var);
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
        f19Var147.h = "tg://settings/power-saving/call-animations";
        final byte b114 = 4;
        f19 f19Var148 = new f19(ov7.q3, fi6.L0(2131748578), fi6.L0(2131746710), R.drawable.msg2_battery, new Runnable() { // from class: b19
            @Override // java.lang.Runnable
            public final void run() {
                byte b422 = b114;
                int i = 0;
                e eVar2 = eVar;
                switch (b422) {
                    case 0:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.c0(360928);
                        ef6Var.b0(256);
                        break;
                    case 1:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(360928);
                        ef6Var2.b0(32768);
                        break;
                    case 2:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.b0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(1024);
                        break;
                    case 5:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.b0(2048);
                        break;
                    case 6:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        while (true) {
                            ArrayList arrayList = ef6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ye6) arrayList.get(i)).f) {
                                ef6Var6.b.j1(new qh(ef6Var6, i, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131743796, null));
                        break;
                    case 13:
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131746425, null));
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
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(3);
                        ef6Var7.b0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        nw8 nw8Var = new nw8();
                        nw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(nw8Var);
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
        f19Var148.h = "tg://settings/power-saving/videos";
        final byte b115 = 5;
        f19 f19Var149 = new f19(ov7.p3, fi6.L0(2131748581), fi6.L0(2131746710), R.drawable.msg2_battery, new Runnable() { // from class: b19
            @Override // java.lang.Runnable
            public final void run() {
                byte b422 = b115;
                int i = 0;
                e eVar2 = eVar;
                switch (b422) {
                    case 0:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.c0(360928);
                        ef6Var.b0(256);
                        break;
                    case 1:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(360928);
                        ef6Var2.b0(32768);
                        break;
                    case 2:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.b0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(1024);
                        break;
                    case 5:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.b0(2048);
                        break;
                    case 6:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        while (true) {
                            ArrayList arrayList = ef6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ye6) arrayList.get(i)).f) {
                                ef6Var6.b.j1(new qh(ef6Var6, i, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131743796, null));
                        break;
                    case 13:
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131746425, null));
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
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(3);
                        ef6Var7.b0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        nw8 nw8Var = new nw8();
                        nw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(nw8Var);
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
        f19Var149.h = "tg://settings/power-saving/gifs";
        final byte b116 = 6;
        f19 f19Var150 = new f19(914, fi6.L0(2131748564), fi6.L0(2131746710), R.drawable.msg2_battery, new Runnable() { // from class: b19
            @Override // java.lang.Runnable
            public final void run() {
                byte b422 = b116;
                int i = 0;
                e eVar2 = eVar;
                switch (b422) {
                    case 0:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.c0(360928);
                        ef6Var.b0(256);
                        break;
                    case 1:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(360928);
                        ef6Var2.b0(32768);
                        break;
                    case 2:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.b0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(1024);
                        break;
                    case 5:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.b0(2048);
                        break;
                    case 6:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        while (true) {
                            ArrayList arrayList = ef6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ye6) arrayList.get(i)).f) {
                                ef6Var6.b.j1(new qh(ef6Var6, i, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131743796, null));
                        break;
                    case 13:
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131746425, null));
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
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(3);
                        ef6Var7.b0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        nw8 nw8Var = new nw8();
                        nw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(nw8Var);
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
        f19Var150.h = "tg://settings/power-saving/transitions";
        final byte b117 = 7;
        f19 f19Var151 = new f19(400, fi6.L0(2131748775), R.drawable.msg2_language, new Runnable() { // from class: b19
            @Override // java.lang.Runnable
            public final void run() {
                byte b422 = b117;
                int i = 0;
                e eVar2 = eVar;
                switch (b422) {
                    case 0:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.c0(360928);
                        ef6Var.b0(256);
                        break;
                    case 1:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(360928);
                        ef6Var2.b0(32768);
                        break;
                    case 2:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.b0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(1024);
                        break;
                    case 5:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.b0(2048);
                        break;
                    case 6:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        while (true) {
                            ArrayList arrayList = ef6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ye6) arrayList.get(i)).f) {
                                ef6Var6.b.j1(new qh(ef6Var6, i, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131743796, null));
                        break;
                    case 13:
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131746425, null));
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
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(3);
                        ef6Var7.b0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        nw8 nw8Var = new nw8();
                        nw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(nw8Var);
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
        f19Var151.h = "tg://settings/language";
        final byte b118 = 8;
        f19 f19Var152 = new f19(405, fi6.L0(2131744961), fi6.L0(2131748775), R.drawable.msg2_language, new Runnable() { // from class: b19
            @Override // java.lang.Runnable
            public final void run() {
                byte b422 = b118;
                int i = 0;
                e eVar2 = eVar;
                switch (b422) {
                    case 0:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.c0(360928);
                        ef6Var.b0(256);
                        break;
                    case 1:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(360928);
                        ef6Var2.b0(32768);
                        break;
                    case 2:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.b0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(1024);
                        break;
                    case 5:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.b0(2048);
                        break;
                    case 6:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        while (true) {
                            ArrayList arrayList = ef6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ye6) arrayList.get(i)).f) {
                                ef6Var6.b.j1(new qh(ef6Var6, i, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131743796, null));
                        break;
                    case 13:
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131746425, null));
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
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(3);
                        ef6Var7.b0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        nw8 nw8Var = new nw8();
                        nw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(nw8Var);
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
        f19Var152.h = "tg://settings/language/show-button";
        if (ij7.s1(currentAccount).l4.s()) {
            final byte b119 = 10;
            f19 f19Var153 = new f19(406, fi6.L0(2131751317), fi6.L0(2131748775), R.drawable.msg2_language, new Runnable() { // from class: b19
                @Override // java.lang.Runnable
                public final void run() {
                    byte b422 = b119;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b422) {
                        case 0:
                            ef6 ef6Var = new ef6();
                            eVar2.presentFragment(ef6Var);
                            ef6Var.c0(360928);
                            ef6Var.b0(256);
                            break;
                        case 1:
                            ef6 ef6Var2 = new ef6();
                            eVar2.presentFragment(ef6Var2);
                            ef6Var2.c0(360928);
                            ef6Var2.b0(32768);
                            break;
                        case 2:
                            ef6 ef6Var3 = new ef6();
                            eVar2.presentFragment(ef6Var3);
                            ef6Var3.b0(512);
                            break;
                        case 3:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 4:
                            ef6 ef6Var4 = new ef6();
                            eVar2.presentFragment(ef6Var4);
                            ef6Var4.b0(1024);
                            break;
                        case 5:
                            ef6 ef6Var5 = new ef6();
                            eVar2.presentFragment(ef6Var5);
                            ef6Var5.b0(2048);
                            break;
                        case 6:
                            ef6 ef6Var6 = new ef6();
                            eVar2.presentFragment(ef6Var6);
                            while (true) {
                                ArrayList arrayList = ef6Var6.s;
                                if (i >= arrayList.size()) {
                                    break;
                                } else if (((ye6) arrayList.get(i)).f) {
                                    ef6Var6.b.j1(new qh(ef6Var6, i, (byte) 10));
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
                            v11.u(eVar2.getParentActivity(), fi6.M0(2131743796, null));
                            break;
                        case 13:
                            v11.u(eVar2.getParentActivity(), fi6.M0(2131746425, null));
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
                            ef6 ef6Var7 = new ef6();
                            eVar2.presentFragment(ef6Var7);
                            ef6Var7.c0(3);
                            ef6Var7.b0(2);
                            break;
                        case 20:
                            eVar2.presentFragment(new x8(3));
                            break;
                        case 21:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            break;
                        case 22:
                            nw8 nw8Var = new nw8();
                            nw8Var.getMessagesController().F0(true);
                            eVar2.presentFragment(nw8Var);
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
            f19Var153.h = "tg://settings/language/do-not-translate";
            f19Var43 = f19Var153;
        }
        final byte b120 = 11;
        f19 f19Var154 = new f19(402, fi6.L0(2131753971), fi6.L0(2131745113), R.drawable.msg2_help, new Runnable() { // from class: b19
            @Override // java.lang.Runnable
            public final void run() {
                byte b422 = b120;
                int i = 0;
                e eVar2 = eVar;
                switch (b422) {
                    case 0:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.c0(360928);
                        ef6Var.b0(256);
                        break;
                    case 1:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(360928);
                        ef6Var2.b0(32768);
                        break;
                    case 2:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.b0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(1024);
                        break;
                    case 5:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.b0(2048);
                        break;
                    case 6:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        while (true) {
                            ArrayList arrayList = ef6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ye6) arrayList.get(i)).f) {
                                ef6Var6.b.j1(new qh(ef6Var6, i, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131743796, null));
                        break;
                    case 13:
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131746425, null));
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
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(3);
                        ef6Var7.b0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        nw8 nw8Var = new nw8();
                        nw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(nw8Var);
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
        f19Var154.h = "tg://settings/ask-question";
        final byte b121 = 12;
        f19 f19Var155 = new f19(403, fi6.L0(2131743798), fi6.L0(2131745113), R.drawable.msg2_help, new Runnable() { // from class: b19
            @Override // java.lang.Runnable
            public final void run() {
                byte b422 = b121;
                int i = 0;
                e eVar2 = eVar;
                switch (b422) {
                    case 0:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.c0(360928);
                        ef6Var.b0(256);
                        break;
                    case 1:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(360928);
                        ef6Var2.b0(32768);
                        break;
                    case 2:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.b0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(1024);
                        break;
                    case 5:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.b0(2048);
                        break;
                    case 6:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        while (true) {
                            ArrayList arrayList = ef6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ye6) arrayList.get(i)).f) {
                                ef6Var6.b.j1(new qh(ef6Var6, i, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131743796, null));
                        break;
                    case 13:
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131746425, null));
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
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(3);
                        ef6Var7.b0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        nw8 nw8Var = new nw8();
                        nw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(nw8Var);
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
        f19Var155.h = "tg://settings/faq";
        final byte b122 = 13;
        f19 f19Var156 = new f19(404, fi6.L0(2131746427), fi6.L0(2131745113), R.drawable.msg2_help, new Runnable() { // from class: b19
            @Override // java.lang.Runnable
            public final void run() {
                byte b422 = b122;
                int i = 0;
                e eVar2 = eVar;
                switch (b422) {
                    case 0:
                        ef6 ef6Var = new ef6();
                        eVar2.presentFragment(ef6Var);
                        ef6Var.c0(360928);
                        ef6Var.b0(256);
                        break;
                    case 1:
                        ef6 ef6Var2 = new ef6();
                        eVar2.presentFragment(ef6Var2);
                        ef6Var2.c0(360928);
                        ef6Var2.b0(32768);
                        break;
                    case 2:
                        ef6 ef6Var3 = new ef6();
                        eVar2.presentFragment(ef6Var3);
                        ef6Var3.b0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        ef6 ef6Var4 = new ef6();
                        eVar2.presentFragment(ef6Var4);
                        ef6Var4.b0(1024);
                        break;
                    case 5:
                        ef6 ef6Var5 = new ef6();
                        eVar2.presentFragment(ef6Var5);
                        ef6Var5.b0(2048);
                        break;
                    case 6:
                        ef6 ef6Var6 = new ef6();
                        eVar2.presentFragment(ef6Var6);
                        while (true) {
                            ArrayList arrayList = ef6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ye6) arrayList.get(i)).f) {
                                ef6Var6.b.j1(new qh(ef6Var6, i, (byte) 10));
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
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131743796, null));
                        break;
                    case 13:
                        v11.u(eVar2.getParentActivity(), fi6.M0(2131746425, null));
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
                        ef6 ef6Var7 = new ef6();
                        eVar2.presentFragment(ef6Var7);
                        ef6Var7.c0(3);
                        ef6Var7.b0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        nw8 nw8Var = new nw8();
                        nw8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(nw8Var);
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
        f19Var156.h = "tg://settings/privacy-policy";
        return new f19[]{f19Var23, f19Var24, f19Var25, f19Var26, f19Var27, f19Var28, f19Var29, f19Var30, f19Var31, f19Var32, f19Var33, f19Var34, f19Var35, f19Var36, f19Var37, f19Var38, f19Var39, f19Var, f19Var41, f19Var42, f19Var2, f19Var44, f19Var45, f19Var46, f19Var47, f19Var48, f19Var49, f19Var50, f19Var51, f19Var52, f19Var3, f19Var4, f19Var54, f19Var55, f19Var56, f19Var57, f19Var58, f19Var59, f19Var60, f19Var61, f19Var62, f19Var63, f19Var64, f19Var65, f19Var66, f19Var67, f19Var68, f19Var69, f19Var70, f19Var71, f19Var72, f19Var73, f19Var74, f19Var75, f19Var76, f19Var77, f19Var78, f19Var79, f19Var80, f19Var81, f19Var82, f19Var83, f19Var84, f19Var85, f19Var86, f19Var87, f19Var88, f19Var89, f19Var90, f19Var91, f19Var92, f19Var93, f19Var94, f19Var95, f19Var96, f19Var97, f19Var98, f19Var99, f19Var100, f19Var101, f19Var102, f19Var103, f19Var104, f19Var105, f19Var106, f19Var107, f19Var108, f19Var109, f19Var110, f19Var111, f19Var112, f19Var113, f19Var114, f19Var115, f19Var116, f19Var117, f19Var118, f19Var119, f19Var120, f19Var121, f19Var122, f19Var6, f19Var124, f19Var7, f19Var126, f19Var8, f19Var128, f19Var129, f19Var130, f19Var131, f19Var5, f19Var9, f19Var133, f19Var10, f19Var11, f19Var12, f19Var13, f19Var14, f19Var15, f19Var16, f19Var17, f19Var18, f19Var19, f19Var20, f19Var21, f19Var134, f19Var135, f19Var136, f19Var137, f19Var138, f19Var139, f19Var140, f19Var141, f19Var142, f19Var143, f19Var144, f19Var145, f19Var22, f19Var146, f19Var147, f19Var148, f19Var149, f19Var150, f19Var151, f19Var152, f19Var43, f19Var154, f19Var155, f19Var156};
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        return bh9Var.f == 0;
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
            go4.v(1, arrayList);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Object obj2 = arrayList.get(i);
            if (obj2 instanceof f19) {
                ((f19) obj2).g = i;
            } else if (obj2 instanceof ui7) {
                ((ui7) obj2).d = i;
            }
            linkedHashSet.add(obj2.toString());
        }
        ij7.e1().edit().putStringSet("settingsSearchRecent2", linkedHashSet).commit();
    }

    public final void H() {
        int i = this.f;
        TLRPC.WebPage webPage = ij7.s1(i).l2;
        this.F = webPage;
        if (webPage != null) {
            this.d.addAll(ij7.s1(i).k2);
        }
        if (this.F != null || this.G) {
            return;
        }
        this.G = true;
        TLRPC.TL_messages_getWebPage tL_messages_getWebPage = new TLRPC.TL_messages_getWebPage();
        tL_messages_getWebPage.url = fi6.M0(2131743796, null);
        tL_messages_getWebPage.hash = 0;
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_getWebPage, new p75(this, (byte) 23));
    }

    public final void J(String str) {
        this.E = str;
        if (this.y != null) {
            Utilities.g.a(this.y);
            this.y = null;
        }
        if (!TextUtils.isEmpty(str)) {
            qr3 qr3Var = Utilities.g;
            j09 j09Var = new j09(this, str, (byte) 3);
            this.y = j09Var;
            qr3Var.c(j09Var, 300L);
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
                ((ProfileActivity) this.e).P.d.setText(fi6.M0(2131745111, null));
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
        f();
    }

    public final void K() {
        String[] strArr;
        f19 f19Var;
        HashMap hashMap = new HashMap();
        int i = 0;
        while (true) {
            f19[] f19VarArr = this.c;
            if (i >= f19VarArr.length) {
                break;
            }
            f19 f19Var2 = f19VarArr[i];
            if (f19Var2 != null) {
                hashMap.put(Integer.valueOf(f19Var2.f), this.c[i]);
            }
            i++;
        }
        Set<String> stringSet = ij7.e1().getStringSet("settingsSearchRecent2", null);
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
                        ui7 ui7Var = new ui7(readString, strArr, serializedData.readString(false));
                        ui7Var.d = readInt32;
                        arrayList.add(ui7Var);
                    } else if (readInt322 == 1 && (f19Var = (f19) hashMap.get(Integer.valueOf(serializedData.readInt32(false)))) != null && G(this.f, f19Var.f)) {
                        f19Var.g = readInt32;
                        arrayList.add(f19Var);
                    }
                } catch (Exception unused) {
                }
            }
        }
        Collections.sort(arrayList, new ks7(this, (byte) 11));
    }

    @Override // fg9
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

    @Override // fg9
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

    @Override // fg9
    public final void t(bh9 bh9Var, int i) {
        int i2 = bh9Var.f;
        View view = bh9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                ((sb5) view).setText(fi6.M0(2131745116, null));
                return;
            } else {
                if (i2 == 2) {
                    ((tl5) view).setText(fi6.M0(2131745103, null));
                    return;
                }
                return;
            }
        }
        hla hlaVar = (hla) view;
        if (this.x) {
            int size = this.r.size();
            ArrayList arrayList = this.r;
            if (i >= size) {
                int i3 = zu2.i(1, i, arrayList);
                hlaVar.a((CharSequence) this.n.get(this.r.size() + i3), ((ui7) this.s.get(i3)).b, true, i3 < this.r.size() - 1);
                return;
            } else {
                f19 f19Var = (f19) arrayList.get(i);
                f19 f19Var2 = i > 0 ? (f19) this.r.get(i - 1) : null;
                hlaVar.b((CharSequence) this.n.get(i), f19Var.d, (f19Var2 == null || f19Var2.e != f19Var.e) ? f19Var.e : 0, i < this.r.size() - 1);
                return;
            }
        }
        ArrayList arrayList2 = this.w;
        if (!arrayList2.isEmpty()) {
            i--;
        }
        if (i >= arrayList2.size()) {
            int i4 = zu2.i(1, i, arrayList2);
            ui7 ui7Var = (ui7) this.d.get(i4);
            hlaVar.a(ui7Var.a, ui7Var.b, true, i4 < arrayList2.size() - 1);
            return;
        }
        Object obj = arrayList2.get(i);
        if (obj instanceof f19) {
            f19 f19Var3 = (f19) obj;
            hlaVar.a(f19Var3.a, f19Var3.d, false, i < arrayList2.size() - 1);
        } else if (obj instanceof ui7) {
            ui7 ui7Var2 = (ui7) obj;
            hlaVar.a(ui7Var2.a, ui7Var2.b, true, i < arrayList2.size() - 1);
        }
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        Context context = this.h;
        View tl5Var = i != 0 ? i != 1 ? new tl5(context, 16) : new sb5(context, null) : new hla(context);
        tl5Var.setLayoutParams(new ng9(-1, -2));
        return new kf9(tl5Var);
    }
}
