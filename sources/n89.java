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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class n89 extends on9 {
    public String H;
    public TLRPC.WebPage I;
    public boolean J;
    public m89[] c;
    public final e e;
    public final int f;
    public final Context h;
    public boolean x;
    public s39 y;
    public final ArrayList d = new ArrayList();
    public ArrayList n = new ArrayList();
    public ArrayList r = new ArrayList();
    public ArrayList s = new ArrayList();
    public final ArrayList w = new ArrayList();

    public n89(e eVar, Context context) {
        this.e = eVar;
        this.f = eVar.getCurrentAccount();
        this.h = context;
        this.c = I(eVar);
        K();
    }

    public static boolean F(int i, int i2) {
        if (!wp7.w1(i).T3() || aee.h(i).p()) {
            return i2 == -1 || wp7.w1(i).J0.get(i2, -1) != -1;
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

    public static m89[] I(final e eVar) {
        m89 m89Var;
        m89 m89Var2;
        m89 m89Var3;
        m89 m89Var4;
        m89 m89Var5;
        m89 m89Var6;
        m89 m89Var7;
        m89 m89Var8;
        m89 m89Var9;
        final byte b;
        m89 m89Var10;
        final byte b2;
        m89 m89Var11;
        m89 m89Var12;
        m89 m89Var13;
        m89 m89Var14;
        m89 m89Var15;
        m89 m89Var16;
        m89 m89Var17;
        m89 m89Var18;
        m89 m89Var19;
        m89 m89Var20;
        m89 m89Var21;
        m89 m89Var22;
        final int currentAccount = eVar.getCurrentAccount();
        final byte b3 = 16;
        m89 m89Var23 = new m89(500, oo6.L0(2131751187), 0, new s39(eVar, eVar.getResourceProvider(), b3));
        final byte b4 = 20;
        m89 m89Var24 = new m89(501, oo6.L0(2131752480), 0, new Runnable() { // from class: i89
            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b4;
                int i = 0;
                e eVar2 = eVar;
                switch (b5) {
                    case 0:
                        ol6 ol6Var = new ol6();
                        eVar2.presentFragment(ol6Var);
                        ol6Var.j0(360928);
                        ol6Var.i0(256);
                        break;
                    case 1:
                        ol6 ol6Var2 = new ol6();
                        eVar2.presentFragment(ol6Var2);
                        ol6Var2.j0(360928);
                        ol6Var2.i0(32768);
                        break;
                    case 2:
                        ol6 ol6Var3 = new ol6();
                        eVar2.presentFragment(ol6Var3);
                        ol6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        ol6 ol6Var4 = new ol6();
                        eVar2.presentFragment(ol6Var4);
                        ol6Var4.i0(1024);
                        break;
                    case 5:
                        ol6 ol6Var5 = new ol6();
                        eVar2.presentFragment(ol6Var5);
                        ol6Var5.i0(2048);
                        break;
                    case 6:
                        ol6 ol6Var6 = new ol6();
                        eVar2.presentFragment(ol6Var6);
                        while (true) {
                            ArrayList arrayList = ol6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((il6) arrayList.get(i)).f) {
                                ol6Var6.b.k1(new qi(ol6Var6, i, (byte) 11));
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
                        eVar2.showDialog(dl.R(eVar2, null));
                        break;
                    case 12:
                        f31.u(eVar2.getParentActivity(), oo6.M0(2131743689, null));
                        break;
                    case 13:
                        f31.u(eVar2.getParentActivity(), oo6.M0(2131746347, null));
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
                        ol6 ol6Var7 = new ol6();
                        eVar2.presentFragment(ol6Var7);
                        ol6Var7.j0(3);
                        ol6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        v39 v39Var = new v39();
                        v39Var.getMessagesController().H0(true);
                        eVar2.presentFragment(v39Var);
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
        m89Var24.h = "tg://settings/edit/change-number";
        final byte b5 = 2;
        m89 m89Var25 = new m89(502, oo6.L0(2131754461), 0, new Runnable() { // from class: k89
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
                        eVar2.presentFragment(new w91());
                        return;
                    case 20:
                        eVar2.presentFragment(new w91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new w91());
                        return;
                    case 23:
                        eVar2.presentFragment(new w91());
                        return;
                    case 24:
                        eVar2.presentFragment(new wd3());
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
                    } else if (aee.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new vu6(i));
                }
            }
        });
        m89Var25.h = "tg://settings/edit/add-account";
        final byte b6 = 13;
        m89 m89Var26 = new m89(1, oo6.L0(2131747487), R.drawable.msg_notifications, new Runnable() { // from class: k89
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
                        eVar2.presentFragment(new w91());
                        return;
                    case 20:
                        eVar2.presentFragment(new w91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new w91());
                        return;
                    case 23:
                        eVar2.presentFragment(new w91());
                        return;
                    case 24:
                        eVar2.presentFragment(new wd3());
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
                    } else if (aee.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new vu6(i));
                }
            }
        });
        m89Var26.h = "tg://settings/notifications";
        final byte b7 = 25;
        m89 m89Var27 = new m89(2, oo6.L0(2131747443), oo6.L0(2131747487), R.drawable.msg_notifications, new Runnable() { // from class: k89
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
                        eVar2.presentFragment(new w91());
                        return;
                    case 20:
                        eVar2.presentFragment(new w91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new w91());
                        return;
                    case 23:
                        eVar2.presentFragment(new w91());
                        return;
                    case 24:
                        eVar2.presentFragment(new wd3());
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
                    } else if (aee.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new vu6(i));
                }
            }
        });
        m89Var27.h = "tg://settings/notifications/private-chats";
        m89 m89Var28 = new m89(3, oo6.L0(2131747472), oo6.L0(2131747487), R.drawable.msg_notifications, new qi0(eVar, (byte) 11));
        m89Var28.h = "tg://settings/notifications/groups";
        m89 m89Var29 = new m89(4, oo6.L0(2131747486), oo6.L0(2131747487), R.drawable.msg_notifications, new qi0(eVar, (byte) 23));
        m89Var29.h = "tg://settings/notifications/channels";
        final byte b8 = 5;
        m89 m89Var30 = new m89(5, oo6.L0(2131742724), "callsSectionRow", oo6.L0(2131747487), R.drawable.msg_notifications, new Runnable() { // from class: g89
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
                        uwb.s(0, eVar2);
                        break;
                    case 3:
                        uwb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 15:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 16:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        a7b a7bVar = new a7b();
                        a7bVar.w = (byte) 6;
                        a7bVar.p0();
                        eVar2.presentFragment(a7bVar);
                        break;
                    case 19:
                        a7b a7bVar2 = new a7b();
                        a7bVar2.w = (byte) 2;
                        a7bVar2.p0();
                        eVar2.presentFragment(a7bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        a7b a7bVar3 = new a7b();
                        a7bVar3.w = (byte) 1;
                        a7bVar3.p0();
                        eVar2.presentFragment(a7bVar3);
                        break;
                    case 22:
                        a7b a7bVar4 = new a7b();
                        a7bVar4.w = (byte) 4;
                        a7bVar4.p0();
                        eVar2.presentFragment(a7bVar4);
                        break;
                    case 23:
                        a7b a7bVar5 = new a7b();
                        a7bVar5.w = (byte) 3;
                        a7bVar5.p0();
                        eVar2.presentFragment(a7bVar5);
                        break;
                    case 24:
                        a7b a7bVar6 = new a7b();
                        a7bVar6.w = (byte) 10;
                        a7bVar6.p0();
                        eVar2.presentFragment(a7bVar6);
                        break;
                    case 25:
                        a7b a7bVar7 = new a7b();
                        a7bVar7.w = (byte) 11;
                        a7bVar7.p0();
                        eVar2.presentFragment(a7bVar7);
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
        m89 m89Var31 = new m89(6, oo6.L0(2131753687), "badgeNumberSection", oo6.L0(2131747487), R.drawable.msg_notifications, new Runnable() { // from class: g89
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
                        uwb.s(0, eVar2);
                        break;
                    case 3:
                        uwb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 15:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 16:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        a7b a7bVar = new a7b();
                        a7bVar.w = (byte) 6;
                        a7bVar.p0();
                        eVar2.presentFragment(a7bVar);
                        break;
                    case 19:
                        a7b a7bVar2 = new a7b();
                        a7bVar2.w = (byte) 2;
                        a7bVar2.p0();
                        eVar2.presentFragment(a7bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        a7b a7bVar3 = new a7b();
                        a7bVar3.w = (byte) 1;
                        a7bVar3.p0();
                        eVar2.presentFragment(a7bVar3);
                        break;
                    case 22:
                        a7b a7bVar4 = new a7b();
                        a7bVar4.w = (byte) 4;
                        a7bVar4.p0();
                        eVar2.presentFragment(a7bVar4);
                        break;
                    case 23:
                        a7b a7bVar5 = new a7b();
                        a7bVar5.w = (byte) 3;
                        a7bVar5.p0();
                        eVar2.presentFragment(a7bVar5);
                        break;
                    case 24:
                        a7b a7bVar6 = new a7b();
                        a7bVar6.w = (byte) 10;
                        a7bVar6.p0();
                        eVar2.presentFragment(a7bVar6);
                        break;
                    case 25:
                        a7b a7bVar7 = new a7b();
                        a7bVar7.w = (byte) 11;
                        a7bVar7.p0();
                        eVar2.presentFragment(a7bVar7);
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
        m89 m89Var32 = new m89(7, oo6.L0(2131748861), "inappSectionRow", oo6.L0(2131747487), R.drawable.msg_notifications, new Runnable() { // from class: g89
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
                        uwb.s(0, eVar2);
                        break;
                    case 3:
                        uwb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 15:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 16:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        a7b a7bVar = new a7b();
                        a7bVar.w = (byte) 6;
                        a7bVar.p0();
                        eVar2.presentFragment(a7bVar);
                        break;
                    case 19:
                        a7b a7bVar2 = new a7b();
                        a7bVar2.w = (byte) 2;
                        a7bVar2.p0();
                        eVar2.presentFragment(a7bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        a7b a7bVar3 = new a7b();
                        a7bVar3.w = (byte) 1;
                        a7bVar3.p0();
                        eVar2.presentFragment(a7bVar3);
                        break;
                    case 22:
                        a7b a7bVar4 = new a7b();
                        a7bVar4.w = (byte) 4;
                        a7bVar4.p0();
                        eVar2.presentFragment(a7bVar4);
                        break;
                    case 23:
                        a7b a7bVar5 = new a7b();
                        a7bVar5.w = (byte) 3;
                        a7bVar5.p0();
                        eVar2.presentFragment(a7bVar5);
                        break;
                    case 24:
                        a7b a7bVar6 = new a7b();
                        a7bVar6.w = (byte) 10;
                        a7bVar6.p0();
                        eVar2.presentFragment(a7bVar6);
                        break;
                    case 25:
                        a7b a7bVar7 = new a7b();
                        a7bVar7.w = (byte) 11;
                        a7bVar7.p0();
                        eVar2.presentFragment(a7bVar7);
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
        m89 m89Var33 = new m89(8, oo6.L0(2131751713), "contactJoinedRow", oo6.L0(2131747487), R.drawable.msg_notifications, new qi0(eVar, (byte) 28));
        m89Var33.h = "tg://settings/notifications/new-contacts";
        final byte b11 = 9;
        m89 m89Var34 = new m89(9, oo6.L0(2131746792), "pinnedMessageRow", oo6.L0(2131747487), R.drawable.msg_notifications, new Runnable() { // from class: h89
            @Override // java.lang.Runnable
            public final void run() {
                byte b12 = b11;
                e eVar2 = eVar;
                switch (b12) {
                    case 0:
                        w09 w09Var = new w09(eVar2, 0, false);
                        w09Var.B0();
                        eVar2.showDialog(w09Var);
                        break;
                    case 1:
                        w09 w09Var2 = new w09(eVar2, 11, false);
                        w09Var2.B0();
                        eVar2.showDialog(w09Var2);
                        break;
                    case 2:
                        w09 w09Var3 = new w09(eVar2, 1, false);
                        w09Var3.B0();
                        eVar2.showDialog(w09Var3);
                        break;
                    case 3:
                        w09 w09Var4 = new w09(eVar2, 2, false);
                        w09Var4.B0();
                        eVar2.showDialog(w09Var4);
                        break;
                    case 4:
                        w09 w09Var5 = new w09(eVar2, 8, false);
                        w09Var5.B0();
                        eVar2.showDialog(w09Var5);
                        break;
                    case 5:
                        w09 w09Var6 = new w09(eVar2, 3, false);
                        w09Var6.B0();
                        eVar2.showDialog(w09Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        w09 w09Var7 = new w09(eVar2, 4, false);
                        w09Var7.B0();
                        eVar2.showDialog(w09Var7);
                        break;
                    case 8:
                        w09 w09Var8 = new w09(eVar2, 5, false);
                        w09Var8.B0();
                        eVar2.showDialog(w09Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        w09 w09Var9 = new w09(eVar2, 9, false);
                        w09Var9.B0();
                        eVar2.showDialog(w09Var9);
                        break;
                    case 11:
                        w09 w09Var10 = new w09(eVar2, 6, false);
                        w09Var10.B0();
                        eVar2.showDialog(w09Var10);
                        break;
                    case 12:
                        w09 w09Var11 = new w09(eVar2, 7, false);
                        w09Var11.B0();
                        eVar2.showDialog(w09Var11);
                        break;
                    case 13:
                        w09 w09Var12 = new w09(eVar2, 10, false);
                        w09Var12.B0();
                        eVar2.showDialog(w09Var12);
                        break;
                    case 14:
                        w09 w09Var13 = new w09(eVar2, 12, false);
                        w09Var13.B0();
                        eVar2.showDialog(w09Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new ol6());
                        break;
                    case 16:
                        ol6 ol6Var = new ol6();
                        eVar2.presentFragment(ol6Var);
                        ol6Var.i0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new gu(0));
                        break;
                    case 18:
                        ol6 ol6Var2 = new ol6();
                        eVar2.presentFragment(ol6Var2);
                        ol6Var2.j0(3);
                        ol6Var2.i0(1);
                        break;
                    case 19:
                        ol6 ol6Var3 = new ol6();
                        eVar2.presentFragment(ol6Var3);
                        ol6Var3.j0(3);
                        ol6Var3.i0(2);
                        break;
                    case 20:
                        ol6 ol6Var4 = new ol6();
                        eVar2.presentFragment(ol6Var4);
                        ol6Var4.i0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        ol6 ol6Var5 = new ol6();
                        eVar2.presentFragment(ol6Var5);
                        ol6Var5.j0(28700);
                        ol6Var5.i0(16388);
                        break;
                    case 23:
                        ol6 ol6Var6 = new ol6();
                        eVar2.presentFragment(ol6Var6);
                        ol6Var6.j0(28700);
                        ol6Var6.i0(8200);
                        break;
                    case 24:
                        ol6 ol6Var7 = new ol6();
                        eVar2.presentFragment(ol6Var7);
                        ol6Var7.j0(28700);
                        ol6Var7.i0(4112);
                        break;
                    case 25:
                        ol6 ol6Var8 = new ol6();
                        eVar2.presentFragment(ol6Var8);
                        ol6Var8.i0(360928);
                        break;
                    case 26:
                        ol6 ol6Var9 = new ol6();
                        eVar2.presentFragment(ol6Var9);
                        ol6Var9.j0(360928);
                        ol6Var9.i0(32);
                        break;
                    case 27:
                        ol6 ol6Var10 = new ol6();
                        eVar2.presentFragment(ol6Var10);
                        ol6Var10.j0(360928);
                        ol6Var10.i0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new gu(1));
                        break;
                    default:
                        ol6 ol6Var11 = new ol6();
                        eVar2.presentFragment(ol6Var11);
                        ol6Var11.j0(360928);
                        ol6Var11.i0(128);
                        break;
                }
            }
        });
        m89Var34.h = "tg://settings/notifications/pinned-messages";
        final byte b12 = 21;
        m89 m89Var35 = new m89(10, oo6.L0(2131745673), "resetNotificationsRow", oo6.L0(2131747487), R.drawable.msg_notifications, new Runnable() { // from class: h89
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b12;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        w09 w09Var = new w09(eVar2, 0, false);
                        w09Var.B0();
                        eVar2.showDialog(w09Var);
                        break;
                    case 1:
                        w09 w09Var2 = new w09(eVar2, 11, false);
                        w09Var2.B0();
                        eVar2.showDialog(w09Var2);
                        break;
                    case 2:
                        w09 w09Var3 = new w09(eVar2, 1, false);
                        w09Var3.B0();
                        eVar2.showDialog(w09Var3);
                        break;
                    case 3:
                        w09 w09Var4 = new w09(eVar2, 2, false);
                        w09Var4.B0();
                        eVar2.showDialog(w09Var4);
                        break;
                    case 4:
                        w09 w09Var5 = new w09(eVar2, 8, false);
                        w09Var5.B0();
                        eVar2.showDialog(w09Var5);
                        break;
                    case 5:
                        w09 w09Var6 = new w09(eVar2, 3, false);
                        w09Var6.B0();
                        eVar2.showDialog(w09Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        w09 w09Var7 = new w09(eVar2, 4, false);
                        w09Var7.B0();
                        eVar2.showDialog(w09Var7);
                        break;
                    case 8:
                        w09 w09Var8 = new w09(eVar2, 5, false);
                        w09Var8.B0();
                        eVar2.showDialog(w09Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        w09 w09Var9 = new w09(eVar2, 9, false);
                        w09Var9.B0();
                        eVar2.showDialog(w09Var9);
                        break;
                    case 11:
                        w09 w09Var10 = new w09(eVar2, 6, false);
                        w09Var10.B0();
                        eVar2.showDialog(w09Var10);
                        break;
                    case 12:
                        w09 w09Var11 = new w09(eVar2, 7, false);
                        w09Var11.B0();
                        eVar2.showDialog(w09Var11);
                        break;
                    case 13:
                        w09 w09Var12 = new w09(eVar2, 10, false);
                        w09Var12.B0();
                        eVar2.showDialog(w09Var12);
                        break;
                    case 14:
                        w09 w09Var13 = new w09(eVar2, 12, false);
                        w09Var13.B0();
                        eVar2.showDialog(w09Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new ol6());
                        break;
                    case 16:
                        ol6 ol6Var = new ol6();
                        eVar2.presentFragment(ol6Var);
                        ol6Var.i0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new gu(0));
                        break;
                    case 18:
                        ol6 ol6Var2 = new ol6();
                        eVar2.presentFragment(ol6Var2);
                        ol6Var2.j0(3);
                        ol6Var2.i0(1);
                        break;
                    case 19:
                        ol6 ol6Var3 = new ol6();
                        eVar2.presentFragment(ol6Var3);
                        ol6Var3.j0(3);
                        ol6Var3.i0(2);
                        break;
                    case 20:
                        ol6 ol6Var4 = new ol6();
                        eVar2.presentFragment(ol6Var4);
                        ol6Var4.i0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        ol6 ol6Var5 = new ol6();
                        eVar2.presentFragment(ol6Var5);
                        ol6Var5.j0(28700);
                        ol6Var5.i0(16388);
                        break;
                    case 23:
                        ol6 ol6Var6 = new ol6();
                        eVar2.presentFragment(ol6Var6);
                        ol6Var6.j0(28700);
                        ol6Var6.i0(8200);
                        break;
                    case 24:
                        ol6 ol6Var7 = new ol6();
                        eVar2.presentFragment(ol6Var7);
                        ol6Var7.j0(28700);
                        ol6Var7.i0(4112);
                        break;
                    case 25:
                        ol6 ol6Var8 = new ol6();
                        eVar2.presentFragment(ol6Var8);
                        ol6Var8.i0(360928);
                        break;
                    case 26:
                        ol6 ol6Var9 = new ol6();
                        eVar2.presentFragment(ol6Var9);
                        ol6Var9.j0(360928);
                        ol6Var9.i0(32);
                        break;
                    case 27:
                        ol6 ol6Var10 = new ol6();
                        eVar2.presentFragment(ol6Var10);
                        ol6Var10.j0(360928);
                        ol6Var10.i0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new gu(1));
                        break;
                    default:
                        ol6 ol6Var11 = new ol6();
                        eVar2.presentFragment(ol6Var11);
                        ol6Var11.j0(360928);
                        ol6Var11.i0(128);
                        break;
                }
            }
        });
        m89Var35.h = "tg://settings/notifications/reset";
        final byte b13 = 3;
        m89 m89Var36 = new m89(11, oo6.L0(2131747441), "notificationsServiceRow", oo6.L0(2131747487), R.drawable.msg_notifications, new Runnable() { // from class: i89
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b13;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        ol6 ol6Var = new ol6();
                        eVar2.presentFragment(ol6Var);
                        ol6Var.j0(360928);
                        ol6Var.i0(256);
                        break;
                    case 1:
                        ol6 ol6Var2 = new ol6();
                        eVar2.presentFragment(ol6Var2);
                        ol6Var2.j0(360928);
                        ol6Var2.i0(32768);
                        break;
                    case 2:
                        ol6 ol6Var3 = new ol6();
                        eVar2.presentFragment(ol6Var3);
                        ol6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        ol6 ol6Var4 = new ol6();
                        eVar2.presentFragment(ol6Var4);
                        ol6Var4.i0(1024);
                        break;
                    case 5:
                        ol6 ol6Var5 = new ol6();
                        eVar2.presentFragment(ol6Var5);
                        ol6Var5.i0(2048);
                        break;
                    case 6:
                        ol6 ol6Var6 = new ol6();
                        eVar2.presentFragment(ol6Var6);
                        while (true) {
                            ArrayList arrayList = ol6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((il6) arrayList.get(i)).f) {
                                ol6Var6.b.k1(new qi(ol6Var6, i, (byte) 11));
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
                        eVar2.showDialog(dl.R(eVar2, null));
                        break;
                    case 12:
                        f31.u(eVar2.getParentActivity(), oo6.M0(2131743689, null));
                        break;
                    case 13:
                        f31.u(eVar2.getParentActivity(), oo6.M0(2131746347, null));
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
                        ol6 ol6Var7 = new ol6();
                        eVar2.presentFragment(ol6Var7);
                        ol6Var7.j0(3);
                        ol6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        v39 v39Var = new v39();
                        v39Var.getMessagesController().H0(true);
                        eVar2.presentFragment(v39Var);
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
        m89 m89Var37 = new m89(12, oo6.L0(2131747440), "notificationsServiceConnectionRow", oo6.L0(2131747487), R.drawable.msg_notifications, new Runnable() { // from class: i89
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b14;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        ol6 ol6Var = new ol6();
                        eVar2.presentFragment(ol6Var);
                        ol6Var.j0(360928);
                        ol6Var.i0(256);
                        break;
                    case 1:
                        ol6 ol6Var2 = new ol6();
                        eVar2.presentFragment(ol6Var2);
                        ol6Var2.j0(360928);
                        ol6Var2.i0(32768);
                        break;
                    case 2:
                        ol6 ol6Var3 = new ol6();
                        eVar2.presentFragment(ol6Var3);
                        ol6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        ol6 ol6Var4 = new ol6();
                        eVar2.presentFragment(ol6Var4);
                        ol6Var4.i0(1024);
                        break;
                    case 5:
                        ol6 ol6Var5 = new ol6();
                        eVar2.presentFragment(ol6Var5);
                        ol6Var5.i0(2048);
                        break;
                    case 6:
                        ol6 ol6Var6 = new ol6();
                        eVar2.presentFragment(ol6Var6);
                        while (true) {
                            ArrayList arrayList = ol6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((il6) arrayList.get(i)).f) {
                                ol6Var6.b.k1(new qi(ol6Var6, i, (byte) 11));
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
                        eVar2.showDialog(dl.R(eVar2, null));
                        break;
                    case 12:
                        f31.u(eVar2.getParentActivity(), oo6.M0(2131743689, null));
                        break;
                    case 13:
                        f31.u(eVar2.getParentActivity(), oo6.M0(2131746347, null));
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
                        ol6 ol6Var7 = new ol6();
                        eVar2.presentFragment(ol6Var7);
                        ol6Var7.j0(3);
                        ol6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        v39 v39Var = new v39();
                        v39Var.getMessagesController().H0(true);
                        eVar2.presentFragment(v39Var);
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
        m89 m89Var38 = new m89(13, oo6.L0(2131745837), "repeatRow", oo6.L0(2131747487), R.drawable.msg_notifications, new Runnable() { // from class: i89
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b15;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        ol6 ol6Var = new ol6();
                        eVar2.presentFragment(ol6Var);
                        ol6Var.j0(360928);
                        ol6Var.i0(256);
                        break;
                    case 1:
                        ol6 ol6Var2 = new ol6();
                        eVar2.presentFragment(ol6Var2);
                        ol6Var2.j0(360928);
                        ol6Var2.i0(32768);
                        break;
                    case 2:
                        ol6 ol6Var3 = new ol6();
                        eVar2.presentFragment(ol6Var3);
                        ol6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        ol6 ol6Var4 = new ol6();
                        eVar2.presentFragment(ol6Var4);
                        ol6Var4.i0(1024);
                        break;
                    case 5:
                        ol6 ol6Var5 = new ol6();
                        eVar2.presentFragment(ol6Var5);
                        ol6Var5.i0(2048);
                        break;
                    case 6:
                        ol6 ol6Var6 = new ol6();
                        eVar2.presentFragment(ol6Var6);
                        while (true) {
                            ArrayList arrayList = ol6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((il6) arrayList.get(i)).f) {
                                ol6Var6.b.k1(new qi(ol6Var6, i, (byte) 11));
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
                        eVar2.showDialog(dl.R(eVar2, null));
                        break;
                    case 12:
                        f31.u(eVar2.getParentActivity(), oo6.M0(2131743689, null));
                        break;
                    case 13:
                        f31.u(eVar2.getParentActivity(), oo6.M0(2131746347, null));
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
                        ol6 ol6Var7 = new ol6();
                        eVar2.presentFragment(ol6Var7);
                        ol6Var7.j0(3);
                        ol6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        v39 v39Var = new v39();
                        v39Var.getMessagesController().H0(true);
                        eVar2.presentFragment(v39Var);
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
        m89 m89Var39 = new m89(100, oo6.L0(2131746337), R.drawable.msg_secret, new Runnable() { // from class: i89
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b3;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        ol6 ol6Var = new ol6();
                        eVar2.presentFragment(ol6Var);
                        ol6Var.j0(360928);
                        ol6Var.i0(256);
                        break;
                    case 1:
                        ol6 ol6Var2 = new ol6();
                        eVar2.presentFragment(ol6Var2);
                        ol6Var2.j0(360928);
                        ol6Var2.i0(32768);
                        break;
                    case 2:
                        ol6 ol6Var3 = new ol6();
                        eVar2.presentFragment(ol6Var3);
                        ol6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        ol6 ol6Var4 = new ol6();
                        eVar2.presentFragment(ol6Var4);
                        ol6Var4.i0(1024);
                        break;
                    case 5:
                        ol6 ol6Var5 = new ol6();
                        eVar2.presentFragment(ol6Var5);
                        ol6Var5.i0(2048);
                        break;
                    case 6:
                        ol6 ol6Var6 = new ol6();
                        eVar2.presentFragment(ol6Var6);
                        while (true) {
                            ArrayList arrayList = ol6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((il6) arrayList.get(i)).f) {
                                ol6Var6.b.k1(new qi(ol6Var6, i, (byte) 11));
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
                        eVar2.showDialog(dl.R(eVar2, null));
                        break;
                    case 12:
                        f31.u(eVar2.getParentActivity(), oo6.M0(2131743689, null));
                        break;
                    case 13:
                        f31.u(eVar2.getParentActivity(), oo6.M0(2131746347, null));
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
                        ol6 ol6Var7 = new ol6();
                        eVar2.presentFragment(ol6Var7);
                        ol6Var7.j0(3);
                        ol6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        v39 v39Var = new v39();
                        v39Var.getMessagesController().H0(true);
                        eVar2.presentFragment(v39Var);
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
        m89Var39.h = "tg://settings/privacy";
        final byte b16 = 17;
        m89 m89Var40 = new m89(q28.t1, oo6.L0(2131743387), oo6.L0(2131746337), R.drawable.msg2_secret, new Runnable() { // from class: i89
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b16;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        ol6 ol6Var = new ol6();
                        eVar2.presentFragment(ol6Var);
                        ol6Var.j0(360928);
                        ol6Var.i0(256);
                        break;
                    case 1:
                        ol6 ol6Var2 = new ol6();
                        eVar2.presentFragment(ol6Var2);
                        ol6Var2.j0(360928);
                        ol6Var2.i0(32768);
                        break;
                    case 2:
                        ol6 ol6Var3 = new ol6();
                        eVar2.presentFragment(ol6Var3);
                        ol6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        ol6 ol6Var4 = new ol6();
                        eVar2.presentFragment(ol6Var4);
                        ol6Var4.i0(1024);
                        break;
                    case 5:
                        ol6 ol6Var5 = new ol6();
                        eVar2.presentFragment(ol6Var5);
                        ol6Var5.i0(2048);
                        break;
                    case 6:
                        ol6 ol6Var6 = new ol6();
                        eVar2.presentFragment(ol6Var6);
                        while (true) {
                            ArrayList arrayList = ol6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((il6) arrayList.get(i)).f) {
                                ol6Var6.b.k1(new qi(ol6Var6, i, (byte) 11));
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
                        eVar2.showDialog(dl.R(eVar2, null));
                        break;
                    case 12:
                        f31.u(eVar2.getParentActivity(), oo6.M0(2131743689, null));
                        break;
                    case 13:
                        f31.u(eVar2.getParentActivity(), oo6.M0(2131746347, null));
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
                        ol6 ol6Var7 = new ol6();
                        eVar2.presentFragment(ol6Var7);
                        ol6Var7.j0(3);
                        ol6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        v39 v39Var = new v39();
                        v39Var.getMessagesController().H0(true);
                        eVar2.presentFragment(v39Var);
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
        m89Var40.h = "tg://settings/privacy/2sv";
        final byte b17 = 0;
        m89 m89Var41 = new m89(q28.H1, oo6.L0(2131753804), oo6.L0(2131746337), R.drawable.msg2_secret, new Runnable() { // from class: j89
            @Override // java.lang.Runnable
            public final void run() {
                byte b18 = b17;
                e eVar2 = eVar;
                int i = currentAccount;
                switch (b18) {
                    case 0:
                        if (aee.h(i).t0 >= 0) {
                            eVar2.presentFragment(new o90());
                            break;
                        }
                        break;
                    default:
                        if (!aee.h(i).p()) {
                            w51 b0 = w51.b0(eVar2);
                            b0.getClass();
                            w41 w41Var = new w41(b0.X(), null);
                            byte b19 = 0;
                            w41Var.h(R.raw.voip_muted, new String[0]);
                            String M0 = oo6.M0(2131746321, null);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                            int indexOf = M0.indexOf(42);
                            int lastIndexOf = M0.lastIndexOf(42);
                            if (indexOf >= 0) {
                                spannableStringBuilder.replace(indexOf, lastIndexOf + 1, (CharSequence) M0.substring(indexOf + 1, lastIndexOf));
                                spannableStringBuilder.setSpan(new t51(b0, b19), indexOf, lastIndexOf - 1, 33);
                            }
                            w41Var.b.setText(spannableStringBuilder);
                            w41Var.b.setSingleLine(false);
                            w41Var.b.setMaxLines(2);
                            b0.b(w41Var, 2750).j();
                            break;
                        } else {
                            eVar2.presentFragment(new PrivacyControlActivity(8, true));
                            break;
                        }
                }
            }
        });
        m89Var41.h = "tg://settings/privacy/auto-delete";
        final byte b18 = 18;
        m89 m89Var42 = new m89(q28.s1, oo6.L0(2131747222), oo6.L0(2131746337), R.drawable.msg2_secret, new Runnable() { // from class: i89
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b18;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        ol6 ol6Var = new ol6();
                        eVar2.presentFragment(ol6Var);
                        ol6Var.j0(360928);
                        ol6Var.i0(256);
                        break;
                    case 1:
                        ol6 ol6Var2 = new ol6();
                        eVar2.presentFragment(ol6Var2);
                        ol6Var2.j0(360928);
                        ol6Var2.i0(32768);
                        break;
                    case 2:
                        ol6 ol6Var3 = new ol6();
                        eVar2.presentFragment(ol6Var3);
                        ol6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        ol6 ol6Var4 = new ol6();
                        eVar2.presentFragment(ol6Var4);
                        ol6Var4.i0(1024);
                        break;
                    case 5:
                        ol6 ol6Var5 = new ol6();
                        eVar2.presentFragment(ol6Var5);
                        ol6Var5.i0(2048);
                        break;
                    case 6:
                        ol6 ol6Var6 = new ol6();
                        eVar2.presentFragment(ol6Var6);
                        while (true) {
                            ArrayList arrayList = ol6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((il6) arrayList.get(i)).f) {
                                ol6Var6.b.k1(new qi(ol6Var6, i, (byte) 11));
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
                        eVar2.showDialog(dl.R(eVar2, null));
                        break;
                    case 12:
                        f31.u(eVar2.getParentActivity(), oo6.M0(2131743689, null));
                        break;
                    case 13:
                        f31.u(eVar2.getParentActivity(), oo6.M0(2131746347, null));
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
                        ol6 ol6Var7 = new ol6();
                        eVar2.presentFragment(ol6Var7);
                        ol6Var7.j0(3);
                        ol6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        v39 v39Var = new v39();
                        v39Var.getMessagesController().H0(true);
                        eVar2.presentFragment(v39Var);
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
        m89Var42.h = "tg://settings/privacy/passcode";
        m89 m89Var43 = null;
        if (pwa.i1) {
            m89Var = m89Var40;
            final byte b19 = 21;
            m89Var2 = new m89(q28.I1, oo6.L0(2131751125), "emailLoginRow", oo6.L0(2131746337), R.drawable.msg2_secret, new Runnable() { // from class: i89
                @Override // java.lang.Runnable
                public final void run() {
                    byte b52 = b19;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b52) {
                        case 0:
                            ol6 ol6Var = new ol6();
                            eVar2.presentFragment(ol6Var);
                            ol6Var.j0(360928);
                            ol6Var.i0(256);
                            break;
                        case 1:
                            ol6 ol6Var2 = new ol6();
                            eVar2.presentFragment(ol6Var2);
                            ol6Var2.j0(360928);
                            ol6Var2.i0(32768);
                            break;
                        case 2:
                            ol6 ol6Var3 = new ol6();
                            eVar2.presentFragment(ol6Var3);
                            ol6Var3.i0(512);
                            break;
                        case 3:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 4:
                            ol6 ol6Var4 = new ol6();
                            eVar2.presentFragment(ol6Var4);
                            ol6Var4.i0(1024);
                            break;
                        case 5:
                            ol6 ol6Var5 = new ol6();
                            eVar2.presentFragment(ol6Var5);
                            ol6Var5.i0(2048);
                            break;
                        case 6:
                            ol6 ol6Var6 = new ol6();
                            eVar2.presentFragment(ol6Var6);
                            while (true) {
                                ArrayList arrayList = ol6Var6.s;
                                if (i >= arrayList.size()) {
                                    break;
                                } else if (((il6) arrayList.get(i)).f) {
                                    ol6Var6.b.k1(new qi(ol6Var6, i, (byte) 11));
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
                            eVar2.showDialog(dl.R(eVar2, null));
                            break;
                        case 12:
                            f31.u(eVar2.getParentActivity(), oo6.M0(2131743689, null));
                            break;
                        case 13:
                            f31.u(eVar2.getParentActivity(), oo6.M0(2131746347, null));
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
                            ol6 ol6Var7 = new ol6();
                            eVar2.presentFragment(ol6Var7);
                            ol6Var7.j0(3);
                            ol6Var7.i0(2);
                            break;
                        case 20:
                            eVar2.presentFragment(new x8(3));
                            break;
                        case 21:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            break;
                        case 22:
                            v39 v39Var = new v39();
                            v39Var.getMessagesController().H0(true);
                            eVar2.presentFragment(v39Var);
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
            m89Var2.h = "tg://settings/privacy/login-email";
        } else {
            m89Var = m89Var40;
            m89Var2 = null;
        }
        final byte b20 = 22;
        m89 m89Var44 = new m89(101, oo6.L0(2131753635), oo6.L0(2131746337), R.drawable.msg_secret, new Runnable() { // from class: i89
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b20;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        ol6 ol6Var = new ol6();
                        eVar2.presentFragment(ol6Var);
                        ol6Var.j0(360928);
                        ol6Var.i0(256);
                        break;
                    case 1:
                        ol6 ol6Var2 = new ol6();
                        eVar2.presentFragment(ol6Var2);
                        ol6Var2.j0(360928);
                        ol6Var2.i0(32768);
                        break;
                    case 2:
                        ol6 ol6Var3 = new ol6();
                        eVar2.presentFragment(ol6Var3);
                        ol6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        ol6 ol6Var4 = new ol6();
                        eVar2.presentFragment(ol6Var4);
                        ol6Var4.i0(1024);
                        break;
                    case 5:
                        ol6 ol6Var5 = new ol6();
                        eVar2.presentFragment(ol6Var5);
                        ol6Var5.i0(2048);
                        break;
                    case 6:
                        ol6 ol6Var6 = new ol6();
                        eVar2.presentFragment(ol6Var6);
                        while (true) {
                            ArrayList arrayList = ol6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((il6) arrayList.get(i)).f) {
                                ol6Var6.b.k1(new qi(ol6Var6, i, (byte) 11));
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
                        eVar2.showDialog(dl.R(eVar2, null));
                        break;
                    case 12:
                        f31.u(eVar2.getParentActivity(), oo6.M0(2131743689, null));
                        break;
                    case 13:
                        f31.u(eVar2.getParentActivity(), oo6.M0(2131746347, null));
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
                        ol6 ol6Var7 = new ol6();
                        eVar2.presentFragment(ol6Var7);
                        ol6Var7.j0(3);
                        ol6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        v39 v39Var = new v39();
                        v39Var.getMessagesController().H0(true);
                        eVar2.presentFragment(v39Var);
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
        m89Var44.h = "tg://settings/privacy/blocked";
        final byte b21 = 23;
        m89 m89Var45 = new m89(q28.u1, oo6.L0(2131745107), R.drawable.msg2_secret, new Runnable() { // from class: i89
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b21;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        ol6 ol6Var = new ol6();
                        eVar2.presentFragment(ol6Var);
                        ol6Var.j0(360928);
                        ol6Var.i0(256);
                        break;
                    case 1:
                        ol6 ol6Var2 = new ol6();
                        eVar2.presentFragment(ol6Var2);
                        ol6Var2.j0(360928);
                        ol6Var2.i0(32768);
                        break;
                    case 2:
                        ol6 ol6Var3 = new ol6();
                        eVar2.presentFragment(ol6Var3);
                        ol6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        ol6 ol6Var4 = new ol6();
                        eVar2.presentFragment(ol6Var4);
                        ol6Var4.i0(1024);
                        break;
                    case 5:
                        ol6 ol6Var5 = new ol6();
                        eVar2.presentFragment(ol6Var5);
                        ol6Var5.i0(2048);
                        break;
                    case 6:
                        ol6 ol6Var6 = new ol6();
                        eVar2.presentFragment(ol6Var6);
                        while (true) {
                            ArrayList arrayList = ol6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((il6) arrayList.get(i)).f) {
                                ol6Var6.b.k1(new qi(ol6Var6, i, (byte) 11));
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
                        eVar2.showDialog(dl.R(eVar2, null));
                        break;
                    case 12:
                        f31.u(eVar2.getParentActivity(), oo6.M0(2131743689, null));
                        break;
                    case 13:
                        f31.u(eVar2.getParentActivity(), oo6.M0(2131746347, null));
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
                        ol6 ol6Var7 = new ol6();
                        eVar2.presentFragment(ol6Var7);
                        ol6Var7.j0(3);
                        ol6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        v39 v39Var = new v39();
                        v39Var.getMessagesController().H0(true);
                        eVar2.presentFragment(v39Var);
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
        m89Var45.h = "tg://settings/devices";
        final byte b22 = 24;
        m89 m89Var46 = new m89(q28.p1, oo6.L0(2131746356), oo6.L0(2131746337), R.drawable.msg_secret, new Runnable() { // from class: i89
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b22;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        ol6 ol6Var = new ol6();
                        eVar2.presentFragment(ol6Var);
                        ol6Var.j0(360928);
                        ol6Var.i0(256);
                        break;
                    case 1:
                        ol6 ol6Var2 = new ol6();
                        eVar2.presentFragment(ol6Var2);
                        ol6Var2.j0(360928);
                        ol6Var2.i0(32768);
                        break;
                    case 2:
                        ol6 ol6Var3 = new ol6();
                        eVar2.presentFragment(ol6Var3);
                        ol6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        ol6 ol6Var4 = new ol6();
                        eVar2.presentFragment(ol6Var4);
                        ol6Var4.i0(1024);
                        break;
                    case 5:
                        ol6 ol6Var5 = new ol6();
                        eVar2.presentFragment(ol6Var5);
                        ol6Var5.i0(2048);
                        break;
                    case 6:
                        ol6 ol6Var6 = new ol6();
                        eVar2.presentFragment(ol6Var6);
                        while (true) {
                            ArrayList arrayList = ol6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((il6) arrayList.get(i)).f) {
                                ol6Var6.b.k1(new qi(ol6Var6, i, (byte) 11));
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
                        eVar2.showDialog(dl.R(eVar2, null));
                        break;
                    case 12:
                        f31.u(eVar2.getParentActivity(), oo6.M0(2131743689, null));
                        break;
                    case 13:
                        f31.u(eVar2.getParentActivity(), oo6.M0(2131746347, null));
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
                        ol6 ol6Var7 = new ol6();
                        eVar2.presentFragment(ol6Var7);
                        ol6Var7.j0(3);
                        ol6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        v39 v39Var = new v39();
                        v39Var.getMessagesController().H0(true);
                        eVar2.presentFragment(v39Var);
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
        m89Var46.h = "tg://settings/privacy/phone-number/";
        final byte b23 = 25;
        m89 m89Var47 = new m89(q28.m1, oo6.L0(2131746381), oo6.L0(2131746337), R.drawable.msg_secret, new Runnable() { // from class: i89
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b23;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        ol6 ol6Var = new ol6();
                        eVar2.presentFragment(ol6Var);
                        ol6Var.j0(360928);
                        ol6Var.i0(256);
                        break;
                    case 1:
                        ol6 ol6Var2 = new ol6();
                        eVar2.presentFragment(ol6Var2);
                        ol6Var2.j0(360928);
                        ol6Var2.i0(32768);
                        break;
                    case 2:
                        ol6 ol6Var3 = new ol6();
                        eVar2.presentFragment(ol6Var3);
                        ol6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        ol6 ol6Var4 = new ol6();
                        eVar2.presentFragment(ol6Var4);
                        ol6Var4.i0(1024);
                        break;
                    case 5:
                        ol6 ol6Var5 = new ol6();
                        eVar2.presentFragment(ol6Var5);
                        ol6Var5.i0(2048);
                        break;
                    case 6:
                        ol6 ol6Var6 = new ol6();
                        eVar2.presentFragment(ol6Var6);
                        while (true) {
                            ArrayList arrayList = ol6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((il6) arrayList.get(i)).f) {
                                ol6Var6.b.k1(new qi(ol6Var6, i, (byte) 11));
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
                        eVar2.showDialog(dl.R(eVar2, null));
                        break;
                    case 12:
                        f31.u(eVar2.getParentActivity(), oo6.M0(2131743689, null));
                        break;
                    case 13:
                        f31.u(eVar2.getParentActivity(), oo6.M0(2131746347, null));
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
                        ol6 ol6Var7 = new ol6();
                        eVar2.presentFragment(ol6Var7);
                        ol6Var7.j0(3);
                        ol6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        v39 v39Var = new v39();
                        v39Var.getMessagesController().H0(true);
                        eVar2.presentFragment(v39Var);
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
        m89Var47.h = "tg://settings/privacy/last-seen";
        final byte b24 = 26;
        m89 m89Var48 = new m89(q28.n1, oo6.L0(2131746343), oo6.L0(2131746337), R.drawable.msg_secret, new Runnable() { // from class: i89
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b24;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        ol6 ol6Var = new ol6();
                        eVar2.presentFragment(ol6Var);
                        ol6Var.j0(360928);
                        ol6Var.i0(256);
                        break;
                    case 1:
                        ol6 ol6Var2 = new ol6();
                        eVar2.presentFragment(ol6Var2);
                        ol6Var2.j0(360928);
                        ol6Var2.i0(32768);
                        break;
                    case 2:
                        ol6 ol6Var3 = new ol6();
                        eVar2.presentFragment(ol6Var3);
                        ol6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        ol6 ol6Var4 = new ol6();
                        eVar2.presentFragment(ol6Var4);
                        ol6Var4.i0(1024);
                        break;
                    case 5:
                        ol6 ol6Var5 = new ol6();
                        eVar2.presentFragment(ol6Var5);
                        ol6Var5.i0(2048);
                        break;
                    case 6:
                        ol6 ol6Var6 = new ol6();
                        eVar2.presentFragment(ol6Var6);
                        while (true) {
                            ArrayList arrayList = ol6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((il6) arrayList.get(i)).f) {
                                ol6Var6.b.k1(new qi(ol6Var6, i, (byte) 11));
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
                        eVar2.showDialog(dl.R(eVar2, null));
                        break;
                    case 12:
                        f31.u(eVar2.getParentActivity(), oo6.M0(2131743689, null));
                        break;
                    case 13:
                        f31.u(eVar2.getParentActivity(), oo6.M0(2131746347, null));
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
                        ol6 ol6Var7 = new ol6();
                        eVar2.presentFragment(ol6Var7);
                        ol6Var7.j0(3);
                        ol6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        v39 v39Var = new v39();
                        v39Var.getMessagesController().H0(true);
                        eVar2.presentFragment(v39Var);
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
        m89Var48.h = "tg://settings/privacy/profile-photos";
        final byte b25 = 27;
        m89 m89Var49 = new m89(q28.o1, oo6.L0(2131746403), oo6.L0(2131746337), R.drawable.msg_secret, new Runnable() { // from class: i89
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b25;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        ol6 ol6Var = new ol6();
                        eVar2.presentFragment(ol6Var);
                        ol6Var.j0(360928);
                        ol6Var.i0(256);
                        break;
                    case 1:
                        ol6 ol6Var2 = new ol6();
                        eVar2.presentFragment(ol6Var2);
                        ol6Var2.j0(360928);
                        ol6Var2.i0(32768);
                        break;
                    case 2:
                        ol6 ol6Var3 = new ol6();
                        eVar2.presentFragment(ol6Var3);
                        ol6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        ol6 ol6Var4 = new ol6();
                        eVar2.presentFragment(ol6Var4);
                        ol6Var4.i0(1024);
                        break;
                    case 5:
                        ol6 ol6Var5 = new ol6();
                        eVar2.presentFragment(ol6Var5);
                        ol6Var5.i0(2048);
                        break;
                    case 6:
                        ol6 ol6Var6 = new ol6();
                        eVar2.presentFragment(ol6Var6);
                        while (true) {
                            ArrayList arrayList = ol6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((il6) arrayList.get(i)).f) {
                                ol6Var6.b.k1(new qi(ol6Var6, i, (byte) 11));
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
                        eVar2.showDialog(dl.R(eVar2, null));
                        break;
                    case 12:
                        f31.u(eVar2.getParentActivity(), oo6.M0(2131743689, null));
                        break;
                    case 13:
                        f31.u(eVar2.getParentActivity(), oo6.M0(2131746347, null));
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
                        ol6 ol6Var7 = new ol6();
                        eVar2.presentFragment(ol6Var7);
                        ol6Var7.j0(3);
                        ol6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        v39 v39Var = new v39();
                        v39Var.getMessagesController().H0(true);
                        eVar2.presentFragment(v39Var);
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
        m89Var49.h = "tg://settings/privacy/forwards";
        final byte b26 = 28;
        m89 m89Var50 = new m89(q28.G1, oo6.L0(2131746366), oo6.L0(2131746337), R.drawable.msg_secret, new Runnable() { // from class: i89
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b26;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        ol6 ol6Var = new ol6();
                        eVar2.presentFragment(ol6Var);
                        ol6Var.j0(360928);
                        ol6Var.i0(256);
                        break;
                    case 1:
                        ol6 ol6Var2 = new ol6();
                        eVar2.presentFragment(ol6Var2);
                        ol6Var2.j0(360928);
                        ol6Var2.i0(32768);
                        break;
                    case 2:
                        ol6 ol6Var3 = new ol6();
                        eVar2.presentFragment(ol6Var3);
                        ol6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        ol6 ol6Var4 = new ol6();
                        eVar2.presentFragment(ol6Var4);
                        ol6Var4.i0(1024);
                        break;
                    case 5:
                        ol6 ol6Var5 = new ol6();
                        eVar2.presentFragment(ol6Var5);
                        ol6Var5.i0(2048);
                        break;
                    case 6:
                        ol6 ol6Var6 = new ol6();
                        eVar2.presentFragment(ol6Var6);
                        while (true) {
                            ArrayList arrayList = ol6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((il6) arrayList.get(i)).f) {
                                ol6Var6.b.k1(new qi(ol6Var6, i, (byte) 11));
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
                        eVar2.showDialog(dl.R(eVar2, null));
                        break;
                    case 12:
                        f31.u(eVar2.getParentActivity(), oo6.M0(2131743689, null));
                        break;
                    case 13:
                        f31.u(eVar2.getParentActivity(), oo6.M0(2131746347, null));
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
                        ol6 ol6Var7 = new ol6();
                        eVar2.presentFragment(ol6Var7);
                        ol6Var7.j0(3);
                        ol6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        v39 v39Var = new v39();
                        v39Var.getMessagesController().H0(true);
                        eVar2.presentFragment(v39Var);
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
        m89Var50.h = "tg://settings/privacy/calls/p2p";
        final byte b27 = 29;
        m89 m89Var51 = new m89(q28.q1, oo6.L0(2131752539), oo6.L0(2131746337), R.drawable.msg_secret, new Runnable() { // from class: i89
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b27;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        ol6 ol6Var = new ol6();
                        eVar2.presentFragment(ol6Var);
                        ol6Var.j0(360928);
                        ol6Var.i0(256);
                        break;
                    case 1:
                        ol6 ol6Var2 = new ol6();
                        eVar2.presentFragment(ol6Var2);
                        ol6Var2.j0(360928);
                        ol6Var2.i0(32768);
                        break;
                    case 2:
                        ol6 ol6Var3 = new ol6();
                        eVar2.presentFragment(ol6Var3);
                        ol6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        ol6 ol6Var4 = new ol6();
                        eVar2.presentFragment(ol6Var4);
                        ol6Var4.i0(1024);
                        break;
                    case 5:
                        ol6 ol6Var5 = new ol6();
                        eVar2.presentFragment(ol6Var5);
                        ol6Var5.i0(2048);
                        break;
                    case 6:
                        ol6 ol6Var6 = new ol6();
                        eVar2.presentFragment(ol6Var6);
                        while (true) {
                            ArrayList arrayList = ol6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((il6) arrayList.get(i)).f) {
                                ol6Var6.b.k1(new qi(ol6Var6, i, (byte) 11));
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
                        eVar2.showDialog(dl.R(eVar2, null));
                        break;
                    case 12:
                        f31.u(eVar2.getParentActivity(), oo6.M0(2131743689, null));
                        break;
                    case 13:
                        f31.u(eVar2.getParentActivity(), oo6.M0(2131746347, null));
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
                        ol6 ol6Var7 = new ol6();
                        eVar2.presentFragment(ol6Var7);
                        ol6Var7.j0(3);
                        ol6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        v39 v39Var = new v39();
                        v39Var.getMessagesController().H0(true);
                        eVar2.presentFragment(v39Var);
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
        m89Var51.h = "tg://settings/privacy/calls";
        final byte b28 = 1;
        m89 m89Var52 = new m89(q28.r1, oo6.L0(2131746383), oo6.L0(2131746337), R.drawable.msg_secret, new Runnable() { // from class: k89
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
                        eVar2.presentFragment(new w91());
                        return;
                    case 20:
                        eVar2.presentFragment(new w91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new w91());
                        return;
                    case 23:
                        eVar2.presentFragment(new w91());
                        return;
                    case 24:
                        eVar2.presentFragment(new wd3());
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
                    } else if (aee.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new vu6(i));
                }
            }
        });
        m89Var52.h = "tg://settings/privacy/invites";
        final byte b29 = 1;
        m89 m89Var53 = new m89(123, oo6.L0(2131746324), oo6.L0(2131746337), R.drawable.msg_secret, new Runnable() { // from class: j89
            @Override // java.lang.Runnable
            public final void run() {
                byte b182 = b29;
                e eVar2 = eVar;
                int i = currentAccount;
                switch (b182) {
                    case 0:
                        if (aee.h(i).t0 >= 0) {
                            eVar2.presentFragment(new o90());
                            break;
                        }
                        break;
                    default:
                        if (!aee.h(i).p()) {
                            w51 b0 = w51.b0(eVar2);
                            b0.getClass();
                            w41 w41Var = new w41(b0.X(), null);
                            byte b192 = 0;
                            w41Var.h(R.raw.voip_muted, new String[0]);
                            String M0 = oo6.M0(2131746321, null);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                            int indexOf = M0.indexOf(42);
                            int lastIndexOf = M0.lastIndexOf(42);
                            if (indexOf >= 0) {
                                spannableStringBuilder.replace(indexOf, lastIndexOf + 1, (CharSequence) M0.substring(indexOf + 1, lastIndexOf));
                                spannableStringBuilder.setSpan(new t51(b0, b192), indexOf, lastIndexOf - 1, 33);
                            }
                            w41Var.b.setText(spannableStringBuilder);
                            w41Var.b.setSingleLine(false);
                            w41Var.b.setMaxLines(2);
                            b0.b(w41Var, 2750).j();
                            break;
                        } else {
                            eVar2.presentFragment(new PrivacyControlActivity(8, true));
                            break;
                        }
                }
            }
        });
        m89Var53.h = "tg://settings/privacy/voice";
        if (wp7.w1(currentAccount).r4.b1.f()) {
            m89Var3 = m89Var53;
            final byte b30 = 3;
            m89Var4 = new m89(q28.F1, oo6.L0(2131754124), "newChatsRow", oo6.L0(2131746337), R.drawable.msg2_secret, new Runnable() { // from class: k89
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
                            eVar2.presentFragment(new w91());
                            return;
                        case 20:
                            eVar2.presentFragment(new w91());
                            return;
                        case 21:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            return;
                        case 22:
                            eVar2.presentFragment(new w91());
                            return;
                        case 23:
                            eVar2.presentFragment(new w91());
                            return;
                        case 24:
                            eVar2.presentFragment(new wd3());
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
                        } else if (aee.h(i).o()) {
                            i++;
                        }
                    }
                    if (i >= 0) {
                        eVar2.presentFragment(new vu6(i));
                    }
                }
            });
            m89Var4.h = "tg://settings/privacy/archive-and-mute";
        } else {
            m89Var3 = m89Var53;
            m89Var4 = null;
        }
        final byte b31 = 4;
        m89 m89Var54 = new m89(q28.w1, oo6.L0(2131751519), "deleteAccountRow", oo6.L0(2131746337), R.drawable.msg2_secret, new Runnable() { // from class: k89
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
                        eVar2.presentFragment(new w91());
                        return;
                    case 20:
                        eVar2.presentFragment(new w91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new w91());
                        return;
                    case 23:
                        eVar2.presentFragment(new w91());
                        return;
                    case 24:
                        eVar2.presentFragment(new wd3());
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
                    } else if (aee.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new vu6(i));
                }
            }
        });
        m89Var54.h = "tg://settings/privacy/self-destruct";
        final byte b32 = 5;
        m89 m89Var55 = new m89(q28.x1, oo6.L0(2131746363), "paymentsClearRow", oo6.L0(2131746337), R.drawable.msg2_secret, new Runnable() { // from class: k89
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
                        eVar2.presentFragment(new w91());
                        return;
                    case 20:
                        eVar2.presentFragment(new w91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new w91());
                        return;
                    case 23:
                        eVar2.presentFragment(new w91());
                        return;
                    case 24:
                        eVar2.presentFragment(new wd3());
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
                    } else if (aee.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new vu6(i));
                }
            }
        });
        m89Var55.h = "tg://settings/privacy/data-settings/clear-payment-info";
        final byte b33 = 6;
        m89 m89Var56 = new m89(q28.y1, oo6.L0(2131742257), oo6.L0(2131746337), R.drawable.msg2_secret, new Runnable() { // from class: k89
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
                        eVar2.presentFragment(new w91());
                        return;
                    case 20:
                        eVar2.presentFragment(new w91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new w91());
                        return;
                    case 23:
                        eVar2.presentFragment(new w91());
                        return;
                    case 24:
                        eVar2.presentFragment(new wd3());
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
                    } else if (aee.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new vu6(i));
                }
            }
        });
        m89Var56.h = "tg://settings/privacy/active-websites";
        final byte b34 = 7;
        m89 m89Var57 = new m89(q28.z1, oo6.L0(2131743745), "contactsDeleteRow", oo6.L0(2131746337), R.drawable.msg2_secret, new Runnable() { // from class: k89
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
                        eVar2.presentFragment(new w91());
                        return;
                    case 20:
                        eVar2.presentFragment(new w91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new w91());
                        return;
                    case 23:
                        eVar2.presentFragment(new w91());
                        return;
                    case 24:
                        eVar2.presentFragment(new wd3());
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
                    } else if (aee.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new vu6(i));
                }
            }
        });
        m89Var57.h = "tg://settings/privacy/data-settings/delete-synced";
        final byte b35 = 8;
        m89 m89Var58 = new m89(q28.A1, oo6.L0(2131743747), "contactsSyncRow", oo6.L0(2131746337), R.drawable.msg2_secret, new Runnable() { // from class: k89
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
                        eVar2.presentFragment(new w91());
                        return;
                    case 20:
                        eVar2.presentFragment(new w91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new w91());
                        return;
                    case 23:
                        eVar2.presentFragment(new w91());
                        return;
                    case 24:
                        eVar2.presentFragment(new wd3());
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
                    } else if (aee.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new vu6(i));
                }
            }
        });
        m89Var58.h = "tg://settings/privacy/data-settings/sync-contacts";
        final byte b36 = 9;
        m89 m89Var59 = new m89(q28.B1, oo6.L0(2131743861), "contactsSuggestRow", oo6.L0(2131746337), R.drawable.msg2_secret, new Runnable() { // from class: k89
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
                        eVar2.presentFragment(new w91());
                        return;
                    case 20:
                        eVar2.presentFragment(new w91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new w91());
                        return;
                    case 23:
                        eVar2.presentFragment(new w91());
                        return;
                    case 24:
                        eVar2.presentFragment(new wd3());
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
                    } else if (aee.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new vu6(i));
                }
            }
        });
        m89Var59.h = "tg://settings/privacy/data-settings/suggest-contacts";
        final byte b37 = 11;
        m89 m89Var60 = new m89(q28.C1, oo6.L0(2131748328), "secretMapRow", oo6.L0(2131746337), R.drawable.msg2_secret, new Runnable() { // from class: k89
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
                        eVar2.presentFragment(new w91());
                        return;
                    case 20:
                        eVar2.presentFragment(new w91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new w91());
                        return;
                    case 23:
                        eVar2.presentFragment(new w91());
                        return;
                    case 24:
                        eVar2.presentFragment(new wd3());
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
                    } else if (aee.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new vu6(i));
                }
            }
        });
        m89Var60.h = "tg://settings/privacy/data-settings/map-provider";
        final byte b38 = 12;
        m89 m89Var61 = new m89(q28.D1, oo6.L0(2131745246), "secretWebpageRow", oo6.L0(2131746337), R.drawable.msg2_secret, new Runnable() { // from class: k89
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
                        eVar2.presentFragment(new w91());
                        return;
                    case 20:
                        eVar2.presentFragment(new w91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new w91());
                        return;
                    case 23:
                        eVar2.presentFragment(new w91());
                        return;
                    case 24:
                        eVar2.presentFragment(new wd3());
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
                    } else if (aee.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new vu6(i));
                }
            }
        });
        m89Var61.h = "tg://settings/privacy/data-settings/link-previews";
        final byte b39 = 14;
        m89 m89Var62 = new m89(q28.E1, oo6.L0(2131751378), R.drawable.msg2_devices, new Runnable() { // from class: k89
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
                        eVar2.presentFragment(new w91());
                        return;
                    case 20:
                        eVar2.presentFragment(new w91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new w91());
                        return;
                    case 23:
                        eVar2.presentFragment(new w91());
                        return;
                    case 24:
                        eVar2.presentFragment(new wd3());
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
                    } else if (aee.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new vu6(i));
                }
            }
        });
        m89Var62.h = "tg://settings/devices";
        final byte b40 = 15;
        m89 m89Var63 = new m89(q28.F1, oo6.L0(2131743657), "terminateAllSessionsRow", oo6.L0(2131751378), R.drawable.msg2_devices, new Runnable() { // from class: k89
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
                        eVar2.presentFragment(new w91());
                        return;
                    case 20:
                        eVar2.presentFragment(new w91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new w91());
                        return;
                    case 23:
                        eVar2.presentFragment(new w91());
                        return;
                    case 24:
                        eVar2.presentFragment(new wd3());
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
                    } else if (aee.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new vu6(i));
                }
            }
        });
        m89Var63.h = "tg://settings/devices/terminate-sessions";
        final byte b41 = 16;
        m89 m89Var64 = new m89(q28.G1, oo6.L0(2131748556), oo6.L0(2131751378), R.drawable.msg2_devices, new Runnable() { // from class: k89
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
                        eVar2.presentFragment(new w91());
                        return;
                    case 20:
                        eVar2.presentFragment(new w91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new w91());
                        return;
                    case 23:
                        eVar2.presentFragment(new w91());
                        return;
                    case 24:
                        eVar2.presentFragment(new wd3());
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
                    } else if (aee.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new vu6(i));
                }
            }
        });
        m89Var64.h = "tg://settings/devices/link-desktop";
        final byte b42 = 17;
        m89 m89Var65 = new m89(q28.d3, oo6.L0(2131751600), R.drawable.msg2_data, new Runnable() { // from class: k89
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
                        eVar2.presentFragment(new w91());
                        return;
                    case 20:
                        eVar2.presentFragment(new w91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new w91());
                        return;
                    case 23:
                        eVar2.presentFragment(new w91());
                        return;
                    case 24:
                        eVar2.presentFragment(new wd3());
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
                    } else if (aee.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new vu6(i));
                }
            }
        });
        m89Var65.h = "tg://settings/privacy/data-settings";
        final byte b43 = 18;
        m89 m89Var66 = new m89(q28.e3, oo6.L0(2131751599), "usageSectionRow", oo6.L0(2131751600), R.drawable.msg2_data, new Runnable() { // from class: k89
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
                        eVar2.presentFragment(new w91());
                        return;
                    case 20:
                        eVar2.presentFragment(new w91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new w91());
                        return;
                    case 23:
                        eVar2.presentFragment(new w91());
                        return;
                    case 24:
                        eVar2.presentFragment(new wd3());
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
                    } else if (aee.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new vu6(i));
                }
            }
        });
        final byte b44 = 19;
        m89 m89Var67 = new m89(q28.f3, oo6.L0(2131744269), oo6.L0(2131751600), R.drawable.msg2_data, new Runnable() { // from class: k89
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
                        eVar2.presentFragment(new w91());
                        return;
                    case 20:
                        eVar2.presentFragment(new w91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new w91());
                        return;
                    case 23:
                        eVar2.presentFragment(new w91());
                        return;
                    case 24:
                        eVar2.presentFragment(new wd3());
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
                    } else if (aee.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new vu6(i));
                }
            }
        });
        m89Var67.h = "tg://settings/data/storage";
        final byte b45 = 20;
        m89 m89Var68 = new m89(203, oo6.L0(2131748702), "keepMediaRow", oo6.L0(2131751600), oo6.L0(2131744269), R.drawable.msg2_data, new Runnable() { // from class: k89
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
                        eVar2.presentFragment(new w91());
                        return;
                    case 20:
                        eVar2.presentFragment(new w91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new w91());
                        return;
                    case 23:
                        eVar2.presentFragment(new w91());
                        return;
                    case 24:
                        eVar2.presentFragment(new wd3());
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
                    } else if (aee.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new vu6(i));
                }
            }
        });
        final byte b46 = 22;
        m89 m89Var69 = new m89(q28.h3, oo6.L0(2131751998), "cacheRow", oo6.L0(2131751600), oo6.L0(2131744269), R.drawable.msg2_data, new Runnable() { // from class: k89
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
                        eVar2.presentFragment(new w91());
                        return;
                    case 20:
                        eVar2.presentFragment(new w91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new w91());
                        return;
                    case 23:
                        eVar2.presentFragment(new w91());
                        return;
                    case 24:
                        eVar2.presentFragment(new wd3());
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
                    } else if (aee.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new vu6(i));
                }
            }
        });
        final byte b47 = 23;
        m89 m89Var70 = new m89(q28.i3, oo6.L0(2131748413), "databaseRow", oo6.L0(2131751600), oo6.L0(2131744269), R.drawable.msg2_data, new Runnable() { // from class: k89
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
                        eVar2.presentFragment(new w91());
                        return;
                    case 20:
                        eVar2.presentFragment(new w91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new w91());
                        return;
                    case 23:
                        eVar2.presentFragment(new w91());
                        return;
                    case 24:
                        eVar2.presentFragment(new wd3());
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
                    } else if (aee.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new vu6(i));
                }
            }
        });
        final byte b48 = 24;
        m89 m89Var71 = new m89(q28.j3, oo6.L0(2131747932), oo6.L0(2131751600), R.drawable.msg2_data, new Runnable() { // from class: k89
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
                        eVar2.presentFragment(new w91());
                        return;
                    case 20:
                        eVar2.presentFragment(new w91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new w91());
                        return;
                    case 23:
                        eVar2.presentFragment(new w91());
                        return;
                    case 24:
                        eVar2.presentFragment(new wd3());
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
                    } else if (aee.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new vu6(i));
                }
            }
        });
        m89Var71.h = "tg://settings/data/usage";
        final byte b49 = 26;
        m89 m89Var72 = new m89(q28.k3, oo6.L0(2131753721), "mediaDownloadSectionRow", oo6.L0(2131751600), R.drawable.msg2_data, new Runnable() { // from class: k89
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
                        eVar2.presentFragment(new w91());
                        return;
                    case 20:
                        eVar2.presentFragment(new w91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new w91());
                        return;
                    case 23:
                        eVar2.presentFragment(new w91());
                        return;
                    case 24:
                        eVar2.presentFragment(new wd3());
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
                    } else if (aee.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new vu6(i));
                }
            }
        });
        final byte b50 = 27;
        m89 m89Var73 = new m89(q28.l3, oo6.L0(2131742230), oo6.L0(2131751600), R.drawable.msg2_data, new Runnable() { // from class: k89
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
                        eVar2.presentFragment(new w91());
                        return;
                    case 20:
                        eVar2.presentFragment(new w91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new w91());
                        return;
                    case 23:
                        eVar2.presentFragment(new w91());
                        return;
                    case 24:
                        eVar2.presentFragment(new wd3());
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
                    } else if (aee.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new vu6(i));
                }
            }
        });
        final byte b51 = 28;
        m89 m89Var74 = new m89(q28.m3, oo6.L0(2131742232), oo6.L0(2131751600), R.drawable.msg2_data, new Runnable() { // from class: k89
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
                        eVar2.presentFragment(new w91());
                        return;
                    case 20:
                        eVar2.presentFragment(new w91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new w91());
                        return;
                    case 23:
                        eVar2.presentFragment(new w91());
                        return;
                    case 24:
                        eVar2.presentFragment(new wd3());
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
                    } else if (aee.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new vu6(i));
                }
            }
        });
        final byte b52 = 29;
        m89 m89Var75 = new m89(q28.n3, oo6.L0(2131742231), oo6.L0(2131751600), R.drawable.msg2_data, new Runnable() { // from class: k89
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
                        eVar2.presentFragment(new w91());
                        return;
                    case 20:
                        eVar2.presentFragment(new w91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new w91());
                        return;
                    case 23:
                        eVar2.presentFragment(new w91());
                        return;
                    case 24:
                        eVar2.presentFragment(new wd3());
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
                    } else if (aee.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new vu6(i));
                }
            }
        });
        m89 m89Var76 = new m89(q28.o3, oo6.L0(2131745672), "resetDownloadRow", oo6.L0(2131751600), R.drawable.msg2_data, new l89(eVar, (byte) 0));
        m89Var76.h = "tg://settings/data/auto-download/reset";
        m89 m89Var77 = new m89(215, oo6.L0(2131743887), "streamSectionRow", oo6.L0(2131751600), R.drawable.msg2_data, new l89(eVar, (byte) 1));
        m89 m89Var78 = new m89(q28.s3, oo6.L0(2131751067), "enableStreamRow", oo6.L0(2131751600), R.drawable.msg2_data, new qi0(eVar, (byte) 7));
        m89 m89Var79 = new m89(q28.t3, oo6.L0(2131752539), "callsSectionRow", oo6.L0(2131751600), R.drawable.msg2_data, new qi0(eVar, (byte) 8));
        m89 m89Var80 = new m89(q28.u3, oo6.L0(2131742674), "useLessDataForCallsRow", oo6.L0(2131751600), R.drawable.msg2_data, new qi0(eVar, (byte) 9));
        m89Var80.h = "tg://settings/data/use-less-data";
        m89 m89Var81 = new m89(q28.v3, oo6.L0(2131742703), "quickRepliesRow", oo6.L0(2131751600), R.drawable.msg2_data, new qi0(eVar, (byte) 10));
        m89 m89Var82 = new m89(q28.w3, oo6.L0(2131746165), oo6.L0(2131751600), R.drawable.msg2_data, new qi0(eVar, (byte) 12));
        m89Var82.h = "tg://settings/data/proxy";
        m89 m89Var83 = new m89(q28.v1, oo6.L0(2131746407), "clearDraftsRow", oo6.L0(2131751600), R.drawable.msg2_data, new qi0(eVar, (byte) 13));
        m89Var83.h = "tg://settings/privacy/data-settings/delete-cloud-drafts";
        m89 m89Var84 = new m89(q28.y3, oo6.L0(2131745491), "saveToGallerySectionRow", oo6.L0(2131751600), R.drawable.msg2_data, new qi0(eVar, (byte) 14));
        m89 m89Var85 = new m89(q28.z3, oo6.L0(2131745481), "saveToGalleryPeerRow", oo6.L0(2131751600), oo6.L0(2131745491), R.drawable.msg2_data, new qi0(eVar, (byte) 15));
        m89Var85.h = "tg://settings/data/save-to-photos/chats";
        m89 m89Var86 = new m89(q28.A3, oo6.L0(2131745488), "saveToGalleryGroupsRow", oo6.L0(2131751600), oo6.L0(2131745491), R.drawable.msg2_data, new qi0(eVar, (byte) 16));
        m89Var86.h = "tg://settings/data/save-to-photos/groups";
        m89 m89Var87 = new m89(q28.B3, oo6.L0(2131745490), "saveToGalleryChannelsRow", oo6.L0(2131751600), oo6.L0(2131745491), R.drawable.msg2_data, new qi0(eVar, (byte) 18));
        m89Var87.h = "tg://settings/data/save-to-photos/channels";
        m89 m89Var88 = new m89(q28.W4, oo6.L0(2131752134), R.drawable.msg2_discussion, new qi0(eVar, (byte) 19));
        m89Var88.h = "tg://settings/appearance/themes";
        m89 m89Var89 = new m89(q28.X4, oo6.L0(2131743640), "textSizeHeaderRow", oo6.L0(2131752134), R.drawable.msg2_discussion, new qi0(eVar, (byte) 20));
        m89Var89.h = "tg://settings/appearance/text-size";
        m89 m89Var90 = new m89(q28.Y4, oo6.L0(2131752493), oo6.L0(2131752134), R.drawable.msg2_discussion, new qi0(eVar, (byte) 21));
        m89Var90.h = "tg://settings/appearance/wallpapers";
        m89 m89Var91 = new m89(q28.Z4, oo6.L0(2131745094), null, oo6.L0(2131752134), oo6.L0(2131752168), R.drawable.msg2_discussion, new qi0(eVar, (byte) 22));
        m89 m89Var92 = new m89(q28.a5, oo6.L0(2131745669), "resetRow", oo6.L0(2131752134), oo6.L0(2131752168), R.drawable.msg2_discussion, new qi0(eVar, (byte) 24));
        m89 m89Var93 = new m89(q28.c5, oo6.L0(2131751934), "themeHeaderRow", oo6.L0(2131752134), R.drawable.msg2_discussion, new qi0(eVar, (byte) 25));
        m89 m89Var94 = new m89(q28.p5, oo6.L0(2131752821), null, oo6.L0(2131752134), R.drawable.msg2_discussion, new qi0(eVar, (byte) 26));
        m89 m89Var95 = new m89(q28.q5, oo6.L0(2131751635), "createNewThemeRow", oo6.L0(2131752134), oo6.L0(2131752821), R.drawable.msg2_discussion, new qi0(eVar, (byte) 27));
        m89Var95.h = "tg://settings/appearance/themes/create";
        m89 m89Var96 = new m89(q28.r5, oo6.L0(2131752783), "bubbleRadiusHeaderRow", oo6.L0(2131752134), R.drawable.msg2_discussion, new qi0(eVar, (byte) 29));
        m89Var96.h = "tg://settings/appearance/message-corners";
        final byte b53 = 0;
        m89 m89Var97 = new m89(q28.s5, oo6.L0(2131752149), "chatListHeaderRow", oo6.L0(2131752134), R.drawable.msg2_discussion, new Runnable() { // from class: g89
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
                        uwb.s(0, eVar2);
                        break;
                    case 3:
                        uwb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 15:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 16:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        a7b a7bVar = new a7b();
                        a7bVar.w = (byte) 6;
                        a7bVar.p0();
                        eVar2.presentFragment(a7bVar);
                        break;
                    case 19:
                        a7b a7bVar2 = new a7b();
                        a7bVar2.w = (byte) 2;
                        a7bVar2.p0();
                        eVar2.presentFragment(a7bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        a7b a7bVar3 = new a7b();
                        a7bVar3.w = (byte) 1;
                        a7bVar3.p0();
                        eVar2.presentFragment(a7bVar3);
                        break;
                    case 22:
                        a7b a7bVar4 = new a7b();
                        a7bVar4.w = (byte) 4;
                        a7bVar4.p0();
                        eVar2.presentFragment(a7bVar4);
                        break;
                    case 23:
                        a7b a7bVar5 = new a7b();
                        a7bVar5.w = (byte) 3;
                        a7bVar5.p0();
                        eVar2.presentFragment(a7bVar5);
                        break;
                    case 24:
                        a7b a7bVar6 = new a7b();
                        a7bVar6.w = (byte) 10;
                        a7bVar6.p0();
                        eVar2.presentFragment(a7bVar6);
                        break;
                    case 25:
                        a7b a7bVar7 = new a7b();
                        a7bVar7.w = (byte) 11;
                        a7bVar7.p0();
                        eVar2.presentFragment(a7bVar7);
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
        m89 m89Var98 = new m89(q28.t5, oo6.L0(2131752146), "swipeGestureHeaderRow", oo6.L0(2131752134), R.drawable.msg2_discussion, new Runnable() { // from class: g89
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
                        uwb.s(0, eVar2);
                        break;
                    case 3:
                        uwb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 15:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 16:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        a7b a7bVar = new a7b();
                        a7bVar.w = (byte) 6;
                        a7bVar.p0();
                        eVar2.presentFragment(a7bVar);
                        break;
                    case 19:
                        a7b a7bVar2 = new a7b();
                        a7bVar2.w = (byte) 2;
                        a7bVar2.p0();
                        eVar2.presentFragment(a7bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        a7b a7bVar3 = new a7b();
                        a7bVar3.w = (byte) 1;
                        a7bVar3.p0();
                        eVar2.presentFragment(a7bVar3);
                        break;
                    case 22:
                        a7b a7bVar4 = new a7b();
                        a7bVar4.w = (byte) 4;
                        a7bVar4.p0();
                        eVar2.presentFragment(a7bVar4);
                        break;
                    case 23:
                        a7b a7bVar5 = new a7b();
                        a7bVar5.w = (byte) 3;
                        a7bVar5.p0();
                        eVar2.presentFragment(a7bVar5);
                        break;
                    case 24:
                        a7b a7bVar6 = new a7b();
                        a7bVar6.w = (byte) 10;
                        a7bVar6.p0();
                        eVar2.presentFragment(a7bVar6);
                        break;
                    case 25:
                        a7b a7bVar7 = new a7b();
                        a7bVar7.w = (byte) 11;
                        a7bVar7.p0();
                        eVar2.presentFragment(a7bVar7);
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
        m89 m89Var99 = new m89(q28.u5, oo6.L0(2131754193), "appIconHeaderRow", oo6.L0(2131752134), R.drawable.msg2_discussion, new Runnable() { // from class: g89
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
                        uwb.s(0, eVar2);
                        break;
                    case 3:
                        uwb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 15:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 16:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        a7b a7bVar = new a7b();
                        a7bVar.w = (byte) 6;
                        a7bVar.p0();
                        eVar2.presentFragment(a7bVar);
                        break;
                    case 19:
                        a7b a7bVar2 = new a7b();
                        a7bVar2.w = (byte) 2;
                        a7bVar2.p0();
                        eVar2.presentFragment(a7bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        a7b a7bVar3 = new a7b();
                        a7bVar3.w = (byte) 1;
                        a7bVar3.p0();
                        eVar2.presentFragment(a7bVar3);
                        break;
                    case 22:
                        a7b a7bVar4 = new a7b();
                        a7bVar4.w = (byte) 4;
                        a7bVar4.p0();
                        eVar2.presentFragment(a7bVar4);
                        break;
                    case 23:
                        a7b a7bVar5 = new a7b();
                        a7bVar5.w = (byte) 3;
                        a7bVar5.p0();
                        eVar2.presentFragment(a7bVar5);
                        break;
                    case 24:
                        a7b a7bVar6 = new a7b();
                        a7bVar6.w = (byte) 10;
                        a7bVar6.p0();
                        eVar2.presentFragment(a7bVar6);
                        break;
                    case 25:
                        a7b a7bVar7 = new a7b();
                        a7bVar7.w = (byte) 11;
                        a7bVar7.p0();
                        eVar2.presentFragment(a7bVar7);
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
        m89Var99.h = "tg://settings/appearance/app-icon";
        final byte b56 = 3;
        m89 m89Var100 = new m89(q28.b5, oo6.L0(2131753738), oo6.L0(2131752134), R.drawable.msg2_discussion, new Runnable() { // from class: g89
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
                        uwb.s(0, eVar2);
                        break;
                    case 3:
                        uwb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 15:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 16:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        a7b a7bVar = new a7b();
                        a7bVar.w = (byte) 6;
                        a7bVar.p0();
                        eVar2.presentFragment(a7bVar);
                        break;
                    case 19:
                        a7b a7bVar2 = new a7b();
                        a7bVar2.w = (byte) 2;
                        a7bVar2.p0();
                        eVar2.presentFragment(a7bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        a7b a7bVar3 = new a7b();
                        a7bVar3.w = (byte) 1;
                        a7bVar3.p0();
                        eVar2.presentFragment(a7bVar3);
                        break;
                    case 22:
                        a7b a7bVar4 = new a7b();
                        a7bVar4.w = (byte) 4;
                        a7bVar4.p0();
                        eVar2.presentFragment(a7bVar4);
                        break;
                    case 23:
                        a7b a7bVar5 = new a7b();
                        a7bVar5.w = (byte) 3;
                        a7bVar5.p0();
                        eVar2.presentFragment(a7bVar5);
                        break;
                    case 24:
                        a7b a7bVar6 = new a7b();
                        a7bVar6.w = (byte) 10;
                        a7bVar6.p0();
                        eVar2.presentFragment(a7bVar6);
                        break;
                    case 25:
                        a7b a7bVar7 = new a7b();
                        a7bVar7.w = (byte) 11;
                        a7bVar7.p0();
                        eVar2.presentFragment(a7bVar7);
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
        m89 m89Var101 = new m89(q28.y5, oo6.L0(2131747818), "nextMediaTapRow", oo6.L0(2131752134), R.drawable.msg2_discussion, new Runnable() { // from class: g89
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
                        uwb.s(0, eVar2);
                        break;
                    case 3:
                        uwb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 15:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 16:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        a7b a7bVar = new a7b();
                        a7bVar.w = (byte) 6;
                        a7bVar.p0();
                        eVar2.presentFragment(a7bVar);
                        break;
                    case 19:
                        a7b a7bVar2 = new a7b();
                        a7bVar2.w = (byte) 2;
                        a7bVar2.p0();
                        eVar2.presentFragment(a7bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        a7b a7bVar3 = new a7b();
                        a7bVar3.w = (byte) 1;
                        a7bVar3.p0();
                        eVar2.presentFragment(a7bVar3);
                        break;
                    case 22:
                        a7b a7bVar4 = new a7b();
                        a7bVar4.w = (byte) 4;
                        a7bVar4.p0();
                        eVar2.presentFragment(a7bVar4);
                        break;
                    case 23:
                        a7b a7bVar5 = new a7b();
                        a7bVar5.w = (byte) 3;
                        a7bVar5.p0();
                        eVar2.presentFragment(a7bVar5);
                        break;
                    case 24:
                        a7b a7bVar6 = new a7b();
                        a7bVar6.w = (byte) 10;
                        a7bVar6.p0();
                        eVar2.presentFragment(a7bVar6);
                        break;
                    case 25:
                        a7b a7bVar7 = new a7b();
                        a7bVar7.w = (byte) 11;
                        a7bVar7.p0();
                        eVar2.presentFragment(a7bVar7);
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
        m89Var101.h = "tg://settings/appearance/tap-for-next-media";
        final byte b58 = 6;
        m89 m89Var102 = new m89(q28.x5, oo6.L0(2131745991), "raiseToListenRow", oo6.L0(2131752134), R.drawable.msg2_discussion, new Runnable() { // from class: g89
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
                        uwb.s(0, eVar2);
                        break;
                    case 3:
                        uwb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 15:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 16:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        a7b a7bVar = new a7b();
                        a7bVar.w = (byte) 6;
                        a7bVar.p0();
                        eVar2.presentFragment(a7bVar);
                        break;
                    case 19:
                        a7b a7bVar2 = new a7b();
                        a7bVar2.w = (byte) 2;
                        a7bVar2.p0();
                        eVar2.presentFragment(a7bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        a7b a7bVar3 = new a7b();
                        a7bVar3.w = (byte) 1;
                        a7bVar3.p0();
                        eVar2.presentFragment(a7bVar3);
                        break;
                    case 22:
                        a7b a7bVar4 = new a7b();
                        a7bVar4.w = (byte) 4;
                        a7bVar4.p0();
                        eVar2.presentFragment(a7bVar4);
                        break;
                    case 23:
                        a7b a7bVar5 = new a7b();
                        a7bVar5.w = (byte) 3;
                        a7bVar5.p0();
                        eVar2.presentFragment(a7bVar5);
                        break;
                    case 24:
                        a7b a7bVar6 = new a7b();
                        a7bVar6.w = (byte) 10;
                        a7bVar6.p0();
                        eVar2.presentFragment(a7bVar6);
                        break;
                    case 25:
                        a7b a7bVar7 = new a7b();
                        a7bVar7.w = (byte) 11;
                        a7bVar7.p0();
                        eVar2.presentFragment(a7bVar7);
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
        m89Var102.h = "tg://settings/data/raise-to-listen";
        final byte b59 = 7;
        m89 m89Var103 = new m89(q28.g5, oo6.L0(2131745989), "raiseToSpeakRow", oo6.L0(2131752134), R.drawable.msg2_discussion, new Runnable() { // from class: g89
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
                        uwb.s(0, eVar2);
                        break;
                    case 3:
                        uwb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 15:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 16:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        a7b a7bVar = new a7b();
                        a7bVar.w = (byte) 6;
                        a7bVar.p0();
                        eVar2.presentFragment(a7bVar);
                        break;
                    case 19:
                        a7b a7bVar2 = new a7b();
                        a7bVar2.w = (byte) 2;
                        a7bVar2.p0();
                        eVar2.presentFragment(a7bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        a7b a7bVar3 = new a7b();
                        a7bVar3.w = (byte) 1;
                        a7bVar3.p0();
                        eVar2.presentFragment(a7bVar3);
                        break;
                    case 22:
                        a7b a7bVar4 = new a7b();
                        a7bVar4.w = (byte) 4;
                        a7bVar4.p0();
                        eVar2.presentFragment(a7bVar4);
                        break;
                    case 23:
                        a7b a7bVar5 = new a7b();
                        a7bVar5.w = (byte) 3;
                        a7bVar5.p0();
                        eVar2.presentFragment(a7bVar5);
                        break;
                    case 24:
                        a7b a7bVar6 = new a7b();
                        a7bVar6.w = (byte) 10;
                        a7bVar6.p0();
                        eVar2.presentFragment(a7bVar6);
                        break;
                    case 25:
                        a7b a7bVar7 = new a7b();
                        a7bVar7.w = (byte) 11;
                        a7bVar7.p0();
                        eVar2.presentFragment(a7bVar7);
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
        m89Var103.h = "tg://settings/data/raise-to-speak";
        final byte b60 = 8;
        m89 m89Var104 = new m89(q28.w5, oo6.L0(2131746997), "pauseOnMediaRow", oo6.L0(2131752134), R.drawable.msg2_discussion, new Runnable() { // from class: g89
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
                        uwb.s(0, eVar2);
                        break;
                    case 3:
                        uwb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 15:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 16:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        a7b a7bVar = new a7b();
                        a7bVar.w = (byte) 6;
                        a7bVar.p0();
                        eVar2.presentFragment(a7bVar);
                        break;
                    case 19:
                        a7b a7bVar2 = new a7b();
                        a7bVar2.w = (byte) 2;
                        a7bVar2.p0();
                        eVar2.presentFragment(a7bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        a7b a7bVar3 = new a7b();
                        a7bVar3.w = (byte) 1;
                        a7bVar3.p0();
                        eVar2.presentFragment(a7bVar3);
                        break;
                    case 22:
                        a7b a7bVar4 = new a7b();
                        a7bVar4.w = (byte) 4;
                        a7bVar4.p0();
                        eVar2.presentFragment(a7bVar4);
                        break;
                    case 23:
                        a7b a7bVar5 = new a7b();
                        a7bVar5.w = (byte) 3;
                        a7bVar5.p0();
                        eVar2.presentFragment(a7bVar5);
                        break;
                    case 24:
                        a7b a7bVar6 = new a7b();
                        a7bVar6.w = (byte) 10;
                        a7bVar6.p0();
                        eVar2.presentFragment(a7bVar6);
                        break;
                    case 25:
                        a7b a7bVar7 = new a7b();
                        a7bVar7.w = (byte) 11;
                        a7bVar7.p0();
                        eVar2.presentFragment(a7bVar7);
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
        m89Var104.h = "tg://settings/data/pause-music";
        final byte b61 = 10;
        m89 m89Var105 = new m89(q28.v5, oo6.L0(2131748073), "bluetoothScoRow", oo6.L0(2131752134), R.drawable.msg2_discussion, new Runnable() { // from class: g89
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
                        uwb.s(0, eVar2);
                        break;
                    case 3:
                        uwb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 15:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 16:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        a7b a7bVar = new a7b();
                        a7bVar.w = (byte) 6;
                        a7bVar.p0();
                        eVar2.presentFragment(a7bVar);
                        break;
                    case 19:
                        a7b a7bVar2 = new a7b();
                        a7bVar2.w = (byte) 2;
                        a7bVar2.p0();
                        eVar2.presentFragment(a7bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        a7b a7bVar3 = new a7b();
                        a7bVar3.w = (byte) 1;
                        a7bVar3.p0();
                        eVar2.presentFragment(a7bVar3);
                        break;
                    case 22:
                        a7b a7bVar4 = new a7b();
                        a7bVar4.w = (byte) 4;
                        a7bVar4.p0();
                        eVar2.presentFragment(a7bVar4);
                        break;
                    case 23:
                        a7b a7bVar5 = new a7b();
                        a7bVar5.w = (byte) 3;
                        a7bVar5.p0();
                        eVar2.presentFragment(a7bVar5);
                        break;
                    case 24:
                        a7b a7bVar6 = new a7b();
                        a7bVar6.w = (byte) 10;
                        a7bVar6.p0();
                        eVar2.presentFragment(a7bVar6);
                        break;
                    case 25:
                        a7b a7bVar7 = new a7b();
                        a7bVar7.w = (byte) 11;
                        a7bVar7.p0();
                        eVar2.presentFragment(a7bVar7);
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
        m89 m89Var106 = new m89(q28.e5, oo6.L0(2131751361), "directShareRow", oo6.L0(2131752134), R.drawable.msg2_discussion, new Runnable() { // from class: g89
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
                        uwb.s(0, eVar2);
                        break;
                    case 3:
                        uwb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 15:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 16:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        a7b a7bVar = new a7b();
                        a7bVar.w = (byte) 6;
                        a7bVar.p0();
                        eVar2.presentFragment(a7bVar);
                        break;
                    case 19:
                        a7b a7bVar2 = new a7b();
                        a7bVar2.w = (byte) 2;
                        a7bVar2.p0();
                        eVar2.presentFragment(a7bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        a7b a7bVar3 = new a7b();
                        a7bVar3.w = (byte) 1;
                        a7bVar3.p0();
                        eVar2.presentFragment(a7bVar3);
                        break;
                    case 22:
                        a7b a7bVar4 = new a7b();
                        a7bVar4.w = (byte) 4;
                        a7bVar4.p0();
                        eVar2.presentFragment(a7bVar4);
                        break;
                    case 23:
                        a7b a7bVar5 = new a7b();
                        a7bVar5.w = (byte) 3;
                        a7bVar5.p0();
                        eVar2.presentFragment(a7bVar5);
                        break;
                    case 24:
                        a7b a7bVar6 = new a7b();
                        a7bVar6.w = (byte) 10;
                        a7bVar6.p0();
                        eVar2.presentFragment(a7bVar6);
                        break;
                    case 25:
                        a7b a7bVar7 = new a7b();
                        a7bVar7.w = (byte) 11;
                        a7bVar7.p0();
                        eVar2.presentFragment(a7bVar7);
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
        m89 m89Var107 = new m89(q28.h5, oo6.L0(2131745188), "sendByEnterRow", oo6.L0(2131752134), R.drawable.msg2_discussion, new Runnable() { // from class: g89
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
                        uwb.s(0, eVar2);
                        break;
                    case 3:
                        uwb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 15:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 16:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        a7b a7bVar = new a7b();
                        a7bVar.w = (byte) 6;
                        a7bVar.p0();
                        eVar2.presentFragment(a7bVar);
                        break;
                    case 19:
                        a7b a7bVar2 = new a7b();
                        a7bVar2.w = (byte) 2;
                        a7bVar2.p0();
                        eVar2.presentFragment(a7bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        a7b a7bVar3 = new a7b();
                        a7bVar3.w = (byte) 1;
                        a7bVar3.p0();
                        eVar2.presentFragment(a7bVar3);
                        break;
                    case 22:
                        a7b a7bVar4 = new a7b();
                        a7bVar4.w = (byte) 4;
                        a7bVar4.p0();
                        eVar2.presentFragment(a7bVar4);
                        break;
                    case 23:
                        a7b a7bVar5 = new a7b();
                        a7bVar5.w = (byte) 3;
                        a7bVar5.p0();
                        eVar2.presentFragment(a7bVar5);
                        break;
                    case 24:
                        a7b a7bVar6 = new a7b();
                        a7bVar6.w = (byte) 10;
                        a7bVar6.p0();
                        eVar2.presentFragment(a7bVar6);
                        break;
                    case 25:
                        a7b a7bVar7 = new a7b();
                        a7bVar7.w = (byte) 11;
                        a7bVar7.p0();
                        eVar2.presentFragment(a7bVar7);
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
        m89 m89Var108 = new m89(q28.o5, oo6.L0(2131751290), "distanceRow", oo6.L0(2131752134), R.drawable.msg2_discussion, new Runnable() { // from class: g89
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
                        uwb.s(0, eVar2);
                        break;
                    case 3:
                        uwb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 15:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 16:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        a7b a7bVar = new a7b();
                        a7bVar.w = (byte) 6;
                        a7bVar.p0();
                        eVar2.presentFragment(a7bVar);
                        break;
                    case 19:
                        a7b a7bVar2 = new a7b();
                        a7bVar2.w = (byte) 2;
                        a7bVar2.p0();
                        eVar2.presentFragment(a7bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        a7b a7bVar3 = new a7b();
                        a7bVar3.w = (byte) 1;
                        a7bVar3.p0();
                        eVar2.presentFragment(a7bVar3);
                        break;
                    case 22:
                        a7b a7bVar4 = new a7b();
                        a7bVar4.w = (byte) 4;
                        a7bVar4.p0();
                        eVar2.presentFragment(a7bVar4);
                        break;
                    case 23:
                        a7b a7bVar5 = new a7b();
                        a7bVar5.w = (byte) 3;
                        a7bVar5.p0();
                        eVar2.presentFragment(a7bVar5);
                        break;
                    case 24:
                        a7b a7bVar6 = new a7b();
                        a7bVar6.w = (byte) 10;
                        a7bVar6.p0();
                        eVar2.presentFragment(a7bVar6);
                        break;
                    case 25:
                        a7b a7bVar7 = new a7b();
                        a7bVar7.w = (byte) 11;
                        a7bVar7.p0();
                        eVar2.presentFragment(a7bVar7);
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
        m89 m89Var109 = new m89(1000, oo6.L0(2131744757), oo6.L0(2131752134), R.drawable.msg2_speech, new Runnable() { // from class: g89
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
                        uwb.s(0, eVar2);
                        break;
                    case 3:
                        uwb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 15:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 16:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        a7b a7bVar = new a7b();
                        a7bVar.w = (byte) 6;
                        a7bVar.p0();
                        eVar2.presentFragment(a7bVar);
                        break;
                    case 19:
                        a7b a7bVar2 = new a7b();
                        a7bVar2.w = (byte) 2;
                        a7bVar2.p0();
                        eVar2.presentFragment(a7bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        a7b a7bVar3 = new a7b();
                        a7bVar3.w = (byte) 1;
                        a7bVar3.p0();
                        eVar2.presentFragment(a7bVar3);
                        break;
                    case 22:
                        a7b a7bVar4 = new a7b();
                        a7bVar4.w = (byte) 4;
                        a7bVar4.p0();
                        eVar2.presentFragment(a7bVar4);
                        break;
                    case 23:
                        a7b a7bVar5 = new a7b();
                        a7bVar5.w = (byte) 3;
                        a7bVar5.p0();
                        eVar2.presentFragment(a7bVar5);
                        break;
                    case 24:
                        a7b a7bVar6 = new a7b();
                        a7bVar6.w = (byte) 10;
                        a7bVar6.p0();
                        eVar2.presentFragment(a7bVar6);
                        break;
                    case 25:
                        a7b a7bVar7 = new a7b();
                        a7bVar7.w = (byte) 11;
                        a7bVar7.p0();
                        eVar2.presentFragment(a7bVar7);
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
        m89 m89Var110 = new m89(1001, oo6.L0(2131744754), null, oo6.L0(2131752134), oo6.L0(2131744757), R.drawable.msg2_speech, new Runnable() { // from class: g89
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
                        uwb.s(0, eVar2);
                        break;
                    case 3:
                        uwb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 15:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 16:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        a7b a7bVar = new a7b();
                        a7bVar.w = (byte) 6;
                        a7bVar.p0();
                        eVar2.presentFragment(a7bVar);
                        break;
                    case 19:
                        a7b a7bVar2 = new a7b();
                        a7bVar2.w = (byte) 2;
                        a7bVar2.p0();
                        eVar2.presentFragment(a7bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        a7b a7bVar3 = new a7b();
                        a7bVar3.w = (byte) 1;
                        a7bVar3.p0();
                        eVar2.presentFragment(a7bVar3);
                        break;
                    case 22:
                        a7b a7bVar4 = new a7b();
                        a7bVar4.w = (byte) 4;
                        a7bVar4.p0();
                        eVar2.presentFragment(a7bVar4);
                        break;
                    case 23:
                        a7b a7bVar5 = new a7b();
                        a7bVar5.w = (byte) 3;
                        a7bVar5.p0();
                        eVar2.presentFragment(a7bVar5);
                        break;
                    case 24:
                        a7b a7bVar6 = new a7b();
                        a7bVar6.w = (byte) 10;
                        a7bVar6.p0();
                        eVar2.presentFragment(a7bVar6);
                        break;
                    case 25:
                        a7b a7bVar7 = new a7b();
                        a7bVar7.w = (byte) 11;
                        a7bVar7.p0();
                        eVar2.presentFragment(a7bVar7);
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
        m89 m89Var111 = new m89(1002, oo6.L0(2131744788), null, oo6.L0(2131752134), oo6.L0(2131744757), R.drawable.msg2_speech, new Runnable() { // from class: g89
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
                        uwb.s(0, eVar2);
                        break;
                    case 3:
                        uwb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 15:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 16:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        a7b a7bVar = new a7b();
                        a7bVar.w = (byte) 6;
                        a7bVar.p0();
                        eVar2.presentFragment(a7bVar);
                        break;
                    case 19:
                        a7b a7bVar2 = new a7b();
                        a7bVar2.w = (byte) 2;
                        a7bVar2.p0();
                        eVar2.presentFragment(a7bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        a7b a7bVar3 = new a7b();
                        a7bVar3.w = (byte) 1;
                        a7bVar3.p0();
                        eVar2.presentFragment(a7bVar3);
                        break;
                    case 22:
                        a7b a7bVar4 = new a7b();
                        a7bVar4.w = (byte) 4;
                        a7bVar4.p0();
                        eVar2.presentFragment(a7bVar4);
                        break;
                    case 23:
                        a7b a7bVar5 = new a7b();
                        a7bVar5.w = (byte) 3;
                        a7bVar5.p0();
                        eVar2.presentFragment(a7bVar5);
                        break;
                    case 24:
                        a7b a7bVar6 = new a7b();
                        a7bVar6.w = (byte) 10;
                        a7bVar6.p0();
                        eVar2.presentFragment(a7bVar6);
                        break;
                    case 25:
                        a7b a7bVar7 = new a7b();
                        a7bVar7.w = (byte) 11;
                        a7bVar7.p0();
                        eVar2.presentFragment(a7bVar7);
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
        m89 m89Var112 = new m89(1003, oo6.L0(2131744762), null, oo6.L0(2131752134), oo6.L0(2131744757), R.drawable.msg2_speech, new Runnable() { // from class: g89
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
                        uwb.s(0, eVar2);
                        break;
                    case 3:
                        uwb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 15:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 16:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        a7b a7bVar = new a7b();
                        a7bVar.w = (byte) 6;
                        a7bVar.p0();
                        eVar2.presentFragment(a7bVar);
                        break;
                    case 19:
                        a7b a7bVar2 = new a7b();
                        a7bVar2.w = (byte) 2;
                        a7bVar2.p0();
                        eVar2.presentFragment(a7bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        a7b a7bVar3 = new a7b();
                        a7bVar3.w = (byte) 1;
                        a7bVar3.p0();
                        eVar2.presentFragment(a7bVar3);
                        break;
                    case 22:
                        a7b a7bVar4 = new a7b();
                        a7bVar4.w = (byte) 4;
                        a7bVar4.p0();
                        eVar2.presentFragment(a7bVar4);
                        break;
                    case 23:
                        a7b a7bVar5 = new a7b();
                        a7bVar5.w = (byte) 3;
                        a7bVar5.p0();
                        eVar2.presentFragment(a7bVar5);
                        break;
                    case 24:
                        a7b a7bVar6 = new a7b();
                        a7bVar6.w = (byte) 10;
                        a7bVar6.p0();
                        eVar2.presentFragment(a7bVar6);
                        break;
                    case 25:
                        a7b a7bVar7 = new a7b();
                        a7bVar7.w = (byte) 11;
                        a7bVar7.p0();
                        eVar2.presentFragment(a7bVar7);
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
        m89 m89Var113 = new m89(1004, oo6.L0(2131744770), null, oo6.L0(2131752134), oo6.L0(2131744757), R.drawable.msg2_speech, new Runnable() { // from class: g89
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
                        uwb.s(0, eVar2);
                        break;
                    case 3:
                        uwb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 15:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 16:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        a7b a7bVar = new a7b();
                        a7bVar.w = (byte) 6;
                        a7bVar.p0();
                        eVar2.presentFragment(a7bVar);
                        break;
                    case 19:
                        a7b a7bVar2 = new a7b();
                        a7bVar2.w = (byte) 2;
                        a7bVar2.p0();
                        eVar2.presentFragment(a7bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        a7b a7bVar3 = new a7b();
                        a7bVar3.w = (byte) 1;
                        a7bVar3.p0();
                        eVar2.presentFragment(a7bVar3);
                        break;
                    case 22:
                        a7b a7bVar4 = new a7b();
                        a7bVar4.w = (byte) 4;
                        a7bVar4.p0();
                        eVar2.presentFragment(a7bVar4);
                        break;
                    case 23:
                        a7b a7bVar5 = new a7b();
                        a7bVar5.w = (byte) 3;
                        a7bVar5.p0();
                        eVar2.presentFragment(a7bVar5);
                        break;
                    case 24:
                        a7b a7bVar6 = new a7b();
                        a7bVar6.w = (byte) 10;
                        a7bVar6.p0();
                        eVar2.presentFragment(a7bVar6);
                        break;
                    case 25:
                        a7b a7bVar7 = new a7b();
                        a7bVar7.w = (byte) 11;
                        a7bVar7.p0();
                        eVar2.presentFragment(a7bVar7);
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
        m89 m89Var114 = new m89(1005, oo6.L0(2131744789), null, oo6.L0(2131752134), oo6.L0(2131744757), R.drawable.msg2_speech, new Runnable() { // from class: g89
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
                        uwb.s(0, eVar2);
                        break;
                    case 3:
                        uwb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 15:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 16:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        a7b a7bVar = new a7b();
                        a7bVar.w = (byte) 6;
                        a7bVar.p0();
                        eVar2.presentFragment(a7bVar);
                        break;
                    case 19:
                        a7b a7bVar2 = new a7b();
                        a7bVar2.w = (byte) 2;
                        a7bVar2.p0();
                        eVar2.presentFragment(a7bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        a7b a7bVar3 = new a7b();
                        a7bVar3.w = (byte) 1;
                        a7bVar3.p0();
                        eVar2.presentFragment(a7bVar3);
                        break;
                    case 22:
                        a7b a7bVar4 = new a7b();
                        a7bVar4.w = (byte) 4;
                        a7bVar4.p0();
                        eVar2.presentFragment(a7bVar4);
                        break;
                    case 23:
                        a7b a7bVar5 = new a7b();
                        a7bVar5.w = (byte) 3;
                        a7bVar5.p0();
                        eVar2.presentFragment(a7bVar5);
                        break;
                    case 24:
                        a7b a7bVar6 = new a7b();
                        a7bVar6.w = (byte) 10;
                        a7bVar6.p0();
                        eVar2.presentFragment(a7bVar6);
                        break;
                    case 25:
                        a7b a7bVar7 = new a7b();
                        a7bVar7.w = (byte) 11;
                        a7bVar7.p0();
                        eVar2.presentFragment(a7bVar7);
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
        m89 m89Var115 = new m89(1006, oo6.L0(2131744787), null, oo6.L0(2131752134), oo6.L0(2131744757), R.drawable.msg2_speech, new Runnable() { // from class: g89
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
                        uwb.s(0, eVar2);
                        break;
                    case 3:
                        uwb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 15:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 16:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        a7b a7bVar = new a7b();
                        a7bVar.w = (byte) 6;
                        a7bVar.p0();
                        eVar2.presentFragment(a7bVar);
                        break;
                    case 19:
                        a7b a7bVar2 = new a7b();
                        a7bVar2.w = (byte) 2;
                        a7bVar2.p0();
                        eVar2.presentFragment(a7bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        a7b a7bVar3 = new a7b();
                        a7bVar3.w = (byte) 1;
                        a7bVar3.p0();
                        eVar2.presentFragment(a7bVar3);
                        break;
                    case 22:
                        a7b a7bVar4 = new a7b();
                        a7bVar4.w = (byte) 4;
                        a7bVar4.p0();
                        eVar2.presentFragment(a7bVar4);
                        break;
                    case 23:
                        a7b a7bVar5 = new a7b();
                        a7bVar5.w = (byte) 3;
                        a7bVar5.p0();
                        eVar2.presentFragment(a7bVar5);
                        break;
                    case 24:
                        a7b a7bVar6 = new a7b();
                        a7bVar6.w = (byte) 10;
                        a7bVar6.p0();
                        eVar2.presentFragment(a7bVar6);
                        break;
                    case 25:
                        a7b a7bVar7 = new a7b();
                        a7bVar7.w = (byte) 11;
                        a7bVar7.p0();
                        eVar2.presentFragment(a7bVar7);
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
        m89 m89Var116 = new m89(1007, oo6.L0(2131744731), null, oo6.L0(2131752134), oo6.L0(2131744757), R.drawable.msg2_speech, new Runnable() { // from class: g89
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
                        uwb.s(0, eVar2);
                        break;
                    case 3:
                        uwb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 15:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 16:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        a7b a7bVar = new a7b();
                        a7bVar.w = (byte) 6;
                        a7bVar.p0();
                        eVar2.presentFragment(a7bVar);
                        break;
                    case 19:
                        a7b a7bVar2 = new a7b();
                        a7bVar2.w = (byte) 2;
                        a7bVar2.p0();
                        eVar2.presentFragment(a7bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        a7b a7bVar3 = new a7b();
                        a7bVar3.w = (byte) 1;
                        a7bVar3.p0();
                        eVar2.presentFragment(a7bVar3);
                        break;
                    case 22:
                        a7b a7bVar4 = new a7b();
                        a7bVar4.w = (byte) 4;
                        a7bVar4.p0();
                        eVar2.presentFragment(a7bVar4);
                        break;
                    case 23:
                        a7b a7bVar5 = new a7b();
                        a7bVar5.w = (byte) 3;
                        a7bVar5.p0();
                        eVar2.presentFragment(a7bVar5);
                        break;
                    case 24:
                        a7b a7bVar6 = new a7b();
                        a7bVar6.w = (byte) 10;
                        a7bVar6.p0();
                        eVar2.presentFragment(a7bVar6);
                        break;
                    case 25:
                        a7b a7bVar7 = new a7b();
                        a7bVar7.w = (byte) 11;
                        a7bVar7.p0();
                        eVar2.presentFragment(a7bVar7);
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
        m89 m89Var117 = new m89(1008, oo6.L0(2131744729), null, oo6.L0(2131752134), oo6.L0(2131744757), R.drawable.msg2_speech, new Runnable() { // from class: g89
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
                        uwb.s(0, eVar2);
                        break;
                    case 3:
                        uwb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 15:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 16:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        a7b a7bVar = new a7b();
                        a7bVar.w = (byte) 6;
                        a7bVar.p0();
                        eVar2.presentFragment(a7bVar);
                        break;
                    case 19:
                        a7b a7bVar2 = new a7b();
                        a7bVar2.w = (byte) 2;
                        a7bVar2.p0();
                        eVar2.presentFragment(a7bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        a7b a7bVar3 = new a7b();
                        a7bVar3.w = (byte) 1;
                        a7bVar3.p0();
                        eVar2.presentFragment(a7bVar3);
                        break;
                    case 22:
                        a7b a7bVar4 = new a7b();
                        a7bVar4.w = (byte) 4;
                        a7bVar4.p0();
                        eVar2.presentFragment(a7bVar4);
                        break;
                    case 23:
                        a7b a7bVar5 = new a7b();
                        a7bVar5.w = (byte) 3;
                        a7bVar5.p0();
                        eVar2.presentFragment(a7bVar5);
                        break;
                    case 24:
                        a7b a7bVar6 = new a7b();
                        a7bVar6.w = (byte) 10;
                        a7bVar6.p0();
                        eVar2.presentFragment(a7bVar6);
                        break;
                    case 25:
                        a7b a7bVar7 = new a7b();
                        a7bVar7.w = (byte) 11;
                        a7bVar7.p0();
                        eVar2.presentFragment(a7bVar7);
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
        m89 m89Var118 = new m89(1009, oo6.L0(2131744733), null, oo6.L0(2131752134), oo6.L0(2131744757), R.drawable.msg2_speech, new Runnable() { // from class: g89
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
                        uwb.s(0, eVar2);
                        break;
                    case 3:
                        uwb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 15:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 16:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        a7b a7bVar = new a7b();
                        a7bVar.w = (byte) 6;
                        a7bVar.p0();
                        eVar2.presentFragment(a7bVar);
                        break;
                    case 19:
                        a7b a7bVar2 = new a7b();
                        a7bVar2.w = (byte) 2;
                        a7bVar2.p0();
                        eVar2.presentFragment(a7bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        a7b a7bVar3 = new a7b();
                        a7bVar3.w = (byte) 1;
                        a7bVar3.p0();
                        eVar2.presentFragment(a7bVar3);
                        break;
                    case 22:
                        a7b a7bVar4 = new a7b();
                        a7bVar4.w = (byte) 4;
                        a7bVar4.p0();
                        eVar2.presentFragment(a7bVar4);
                        break;
                    case 23:
                        a7b a7bVar5 = new a7b();
                        a7bVar5.w = (byte) 3;
                        a7bVar5.p0();
                        eVar2.presentFragment(a7bVar5);
                        break;
                    case 24:
                        a7b a7bVar6 = new a7b();
                        a7bVar6.w = (byte) 10;
                        a7bVar6.p0();
                        eVar2.presentFragment(a7bVar6);
                        break;
                    case 25:
                        a7b a7bVar7 = new a7b();
                        a7bVar7.w = (byte) 11;
                        a7bVar7.p0();
                        eVar2.presentFragment(a7bVar7);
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
        m89 m89Var119 = new m89(600, oo6.L0(2131744310), R.drawable.msg2_sticker, new Runnable() { // from class: g89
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
                        uwb.s(0, eVar2);
                        break;
                    case 3:
                        uwb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 15:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 16:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        a7b a7bVar = new a7b();
                        a7bVar.w = (byte) 6;
                        a7bVar.p0();
                        eVar2.presentFragment(a7bVar);
                        break;
                    case 19:
                        a7b a7bVar2 = new a7b();
                        a7bVar2.w = (byte) 2;
                        a7bVar2.p0();
                        eVar2.presentFragment(a7bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        a7b a7bVar3 = new a7b();
                        a7bVar3.w = (byte) 1;
                        a7bVar3.p0();
                        eVar2.presentFragment(a7bVar3);
                        break;
                    case 22:
                        a7b a7bVar4 = new a7b();
                        a7bVar4.w = (byte) 4;
                        a7bVar4.p0();
                        eVar2.presentFragment(a7bVar4);
                        break;
                    case 23:
                        a7b a7bVar5 = new a7b();
                        a7bVar5.w = (byte) 3;
                        a7bVar5.p0();
                        eVar2.presentFragment(a7bVar5);
                        break;
                    case 24:
                        a7b a7bVar6 = new a7b();
                        a7bVar6.w = (byte) 10;
                        a7bVar6.p0();
                        eVar2.presentFragment(a7bVar6);
                        break;
                    case 25:
                        a7b a7bVar7 = new a7b();
                        a7bVar7.w = (byte) 11;
                        a7bVar7.p0();
                        eVar2.presentFragment(a7bVar7);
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
        m89Var119.h = "tg://settings/appearance/stickers-and-emoji";
        final byte b76 = 27;
        m89 m89Var120 = new m89(601, oo6.L0(2131743851), "suggestRow", oo6.L0(2131744310), R.drawable.msg2_sticker, new Runnable() { // from class: g89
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
                        uwb.s(0, eVar2);
                        break;
                    case 3:
                        uwb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 15:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 16:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        a7b a7bVar = new a7b();
                        a7bVar.w = (byte) 6;
                        a7bVar.p0();
                        eVar2.presentFragment(a7bVar);
                        break;
                    case 19:
                        a7b a7bVar2 = new a7b();
                        a7bVar2.w = (byte) 2;
                        a7bVar2.p0();
                        eVar2.presentFragment(a7bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        a7b a7bVar3 = new a7b();
                        a7bVar3.w = (byte) 1;
                        a7bVar3.p0();
                        eVar2.presentFragment(a7bVar3);
                        break;
                    case 22:
                        a7b a7bVar4 = new a7b();
                        a7bVar4.w = (byte) 4;
                        a7bVar4.p0();
                        eVar2.presentFragment(a7bVar4);
                        break;
                    case 23:
                        a7b a7bVar5 = new a7b();
                        a7bVar5.w = (byte) 3;
                        a7bVar5.p0();
                        eVar2.presentFragment(a7bVar5);
                        break;
                    case 24:
                        a7b a7bVar6 = new a7b();
                        a7bVar6.w = (byte) 10;
                        a7bVar6.p0();
                        eVar2.presentFragment(a7bVar6);
                        break;
                    case 25:
                        a7b a7bVar7 = new a7b();
                        a7bVar7.w = (byte) 11;
                        a7bVar7.p0();
                        eVar2.presentFragment(a7bVar7);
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
        m89 m89Var121 = new m89(602, oo6.L0(2131750756), "featuredStickersHeaderRow", oo6.L0(2131744310), R.drawable.msg2_sticker, new Runnable() { // from class: g89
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
                        uwb.s(0, eVar2);
                        break;
                    case 3:
                        uwb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 15:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 16:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        a7b a7bVar = new a7b();
                        a7bVar.w = (byte) 6;
                        a7bVar.p0();
                        eVar2.presentFragment(a7bVar);
                        break;
                    case 19:
                        a7b a7bVar2 = new a7b();
                        a7bVar2.w = (byte) 2;
                        a7bVar2.p0();
                        eVar2.presentFragment(a7bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        a7b a7bVar3 = new a7b();
                        a7bVar3.w = (byte) 1;
                        a7bVar3.p0();
                        eVar2.presentFragment(a7bVar3);
                        break;
                    case 22:
                        a7b a7bVar4 = new a7b();
                        a7bVar4.w = (byte) 4;
                        a7bVar4.p0();
                        eVar2.presentFragment(a7bVar4);
                        break;
                    case 23:
                        a7b a7bVar5 = new a7b();
                        a7bVar5.w = (byte) 3;
                        a7bVar5.p0();
                        eVar2.presentFragment(a7bVar5);
                        break;
                    case 24:
                        a7b a7bVar6 = new a7b();
                        a7bVar6.w = (byte) 10;
                        a7bVar6.p0();
                        eVar2.presentFragment(a7bVar6);
                        break;
                    case 25:
                        a7b a7bVar7 = new a7b();
                        a7bVar7.w = (byte) 11;
                        a7bVar7.p0();
                        eVar2.presentFragment(a7bVar7);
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
        m89 m89Var122 = new m89(603, oo6.L0(2131748318), null, oo6.L0(2131744310), R.drawable.msg2_sticker, new Runnable() { // from class: h89
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b78;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        w09 w09Var = new w09(eVar2, 0, false);
                        w09Var.B0();
                        eVar2.showDialog(w09Var);
                        break;
                    case 1:
                        w09 w09Var2 = new w09(eVar2, 11, false);
                        w09Var2.B0();
                        eVar2.showDialog(w09Var2);
                        break;
                    case 2:
                        w09 w09Var3 = new w09(eVar2, 1, false);
                        w09Var3.B0();
                        eVar2.showDialog(w09Var3);
                        break;
                    case 3:
                        w09 w09Var4 = new w09(eVar2, 2, false);
                        w09Var4.B0();
                        eVar2.showDialog(w09Var4);
                        break;
                    case 4:
                        w09 w09Var5 = new w09(eVar2, 8, false);
                        w09Var5.B0();
                        eVar2.showDialog(w09Var5);
                        break;
                    case 5:
                        w09 w09Var6 = new w09(eVar2, 3, false);
                        w09Var6.B0();
                        eVar2.showDialog(w09Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        w09 w09Var7 = new w09(eVar2, 4, false);
                        w09Var7.B0();
                        eVar2.showDialog(w09Var7);
                        break;
                    case 8:
                        w09 w09Var8 = new w09(eVar2, 5, false);
                        w09Var8.B0();
                        eVar2.showDialog(w09Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        w09 w09Var9 = new w09(eVar2, 9, false);
                        w09Var9.B0();
                        eVar2.showDialog(w09Var9);
                        break;
                    case 11:
                        w09 w09Var10 = new w09(eVar2, 6, false);
                        w09Var10.B0();
                        eVar2.showDialog(w09Var10);
                        break;
                    case 12:
                        w09 w09Var11 = new w09(eVar2, 7, false);
                        w09Var11.B0();
                        eVar2.showDialog(w09Var11);
                        break;
                    case 13:
                        w09 w09Var12 = new w09(eVar2, 10, false);
                        w09Var12.B0();
                        eVar2.showDialog(w09Var12);
                        break;
                    case 14:
                        w09 w09Var13 = new w09(eVar2, 12, false);
                        w09Var13.B0();
                        eVar2.showDialog(w09Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new ol6());
                        break;
                    case 16:
                        ol6 ol6Var = new ol6();
                        eVar2.presentFragment(ol6Var);
                        ol6Var.i0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new gu(0));
                        break;
                    case 18:
                        ol6 ol6Var2 = new ol6();
                        eVar2.presentFragment(ol6Var2);
                        ol6Var2.j0(3);
                        ol6Var2.i0(1);
                        break;
                    case 19:
                        ol6 ol6Var3 = new ol6();
                        eVar2.presentFragment(ol6Var3);
                        ol6Var3.j0(3);
                        ol6Var3.i0(2);
                        break;
                    case 20:
                        ol6 ol6Var4 = new ol6();
                        eVar2.presentFragment(ol6Var4);
                        ol6Var4.i0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        ol6 ol6Var5 = new ol6();
                        eVar2.presentFragment(ol6Var5);
                        ol6Var5.j0(28700);
                        ol6Var5.i0(16388);
                        break;
                    case 23:
                        ol6 ol6Var6 = new ol6();
                        eVar2.presentFragment(ol6Var6);
                        ol6Var6.j0(28700);
                        ol6Var6.i0(8200);
                        break;
                    case 24:
                        ol6 ol6Var7 = new ol6();
                        eVar2.presentFragment(ol6Var7);
                        ol6Var7.j0(28700);
                        ol6Var7.i0(4112);
                        break;
                    case 25:
                        ol6 ol6Var8 = new ol6();
                        eVar2.presentFragment(ol6Var8);
                        ol6Var8.i0(360928);
                        break;
                    case 26:
                        ol6 ol6Var9 = new ol6();
                        eVar2.presentFragment(ol6Var9);
                        ol6Var9.j0(360928);
                        ol6Var9.i0(32);
                        break;
                    case 27:
                        ol6 ol6Var10 = new ol6();
                        eVar2.presentFragment(ol6Var10);
                        ol6Var10.j0(360928);
                        ol6Var10.i0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new gu(1));
                        break;
                    default:
                        ol6 ol6Var11 = new ol6();
                        eVar2.presentFragment(ol6Var11);
                        ol6Var11.j0(360928);
                        ol6Var11.i0(128);
                        break;
                }
            }
        });
        final byte b79 = 17;
        m89 m89Var123 = new m89(604, oo6.L0(2131754081), null, oo6.L0(2131744310), R.drawable.msg2_sticker, new Runnable() { // from class: h89
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b79;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        w09 w09Var = new w09(eVar2, 0, false);
                        w09Var.B0();
                        eVar2.showDialog(w09Var);
                        break;
                    case 1:
                        w09 w09Var2 = new w09(eVar2, 11, false);
                        w09Var2.B0();
                        eVar2.showDialog(w09Var2);
                        break;
                    case 2:
                        w09 w09Var3 = new w09(eVar2, 1, false);
                        w09Var3.B0();
                        eVar2.showDialog(w09Var3);
                        break;
                    case 3:
                        w09 w09Var4 = new w09(eVar2, 2, false);
                        w09Var4.B0();
                        eVar2.showDialog(w09Var4);
                        break;
                    case 4:
                        w09 w09Var5 = new w09(eVar2, 8, false);
                        w09Var5.B0();
                        eVar2.showDialog(w09Var5);
                        break;
                    case 5:
                        w09 w09Var6 = new w09(eVar2, 3, false);
                        w09Var6.B0();
                        eVar2.showDialog(w09Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        w09 w09Var7 = new w09(eVar2, 4, false);
                        w09Var7.B0();
                        eVar2.showDialog(w09Var7);
                        break;
                    case 8:
                        w09 w09Var8 = new w09(eVar2, 5, false);
                        w09Var8.B0();
                        eVar2.showDialog(w09Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        w09 w09Var9 = new w09(eVar2, 9, false);
                        w09Var9.B0();
                        eVar2.showDialog(w09Var9);
                        break;
                    case 11:
                        w09 w09Var10 = new w09(eVar2, 6, false);
                        w09Var10.B0();
                        eVar2.showDialog(w09Var10);
                        break;
                    case 12:
                        w09 w09Var11 = new w09(eVar2, 7, false);
                        w09Var11.B0();
                        eVar2.showDialog(w09Var11);
                        break;
                    case 13:
                        w09 w09Var12 = new w09(eVar2, 10, false);
                        w09Var12.B0();
                        eVar2.showDialog(w09Var12);
                        break;
                    case 14:
                        w09 w09Var13 = new w09(eVar2, 12, false);
                        w09Var13.B0();
                        eVar2.showDialog(w09Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new ol6());
                        break;
                    case 16:
                        ol6 ol6Var = new ol6();
                        eVar2.presentFragment(ol6Var);
                        ol6Var.i0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new gu(0));
                        break;
                    case 18:
                        ol6 ol6Var2 = new ol6();
                        eVar2.presentFragment(ol6Var2);
                        ol6Var2.j0(3);
                        ol6Var2.i0(1);
                        break;
                    case 19:
                        ol6 ol6Var3 = new ol6();
                        eVar2.presentFragment(ol6Var3);
                        ol6Var3.j0(3);
                        ol6Var3.i0(2);
                        break;
                    case 20:
                        ol6 ol6Var4 = new ol6();
                        eVar2.presentFragment(ol6Var4);
                        ol6Var4.i0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        ol6 ol6Var5 = new ol6();
                        eVar2.presentFragment(ol6Var5);
                        ol6Var5.j0(28700);
                        ol6Var5.i0(16388);
                        break;
                    case 23:
                        ol6 ol6Var6 = new ol6();
                        eVar2.presentFragment(ol6Var6);
                        ol6Var6.j0(28700);
                        ol6Var6.i0(8200);
                        break;
                    case 24:
                        ol6 ol6Var7 = new ol6();
                        eVar2.presentFragment(ol6Var7);
                        ol6Var7.j0(28700);
                        ol6Var7.i0(4112);
                        break;
                    case 25:
                        ol6 ol6Var8 = new ol6();
                        eVar2.presentFragment(ol6Var8);
                        ol6Var8.i0(360928);
                        break;
                    case 26:
                        ol6 ol6Var9 = new ol6();
                        eVar2.presentFragment(ol6Var9);
                        ol6Var9.j0(360928);
                        ol6Var9.i0(32);
                        break;
                    case 27:
                        ol6 ol6Var10 = new ol6();
                        eVar2.presentFragment(ol6Var10);
                        ol6Var10.j0(360928);
                        ol6Var10.i0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new gu(1));
                        break;
                    default:
                        ol6 ol6Var11 = new ol6();
                        eVar2.presentFragment(ol6Var11);
                        ol6Var11.j0(360928);
                        ol6Var11.i0(128);
                        break;
                }
            }
        });
        m89Var123.h = "tg://settings/appearance/stickers-and-emoji/archived";
        final byte b80 = 28;
        m89 m89Var124 = new m89(605, oo6.L0(2131754086), null, oo6.L0(2131744310), R.drawable.msg2_sticker, new Runnable() { // from class: h89
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b80;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        w09 w09Var = new w09(eVar2, 0, false);
                        w09Var.B0();
                        eVar2.showDialog(w09Var);
                        break;
                    case 1:
                        w09 w09Var2 = new w09(eVar2, 11, false);
                        w09Var2.B0();
                        eVar2.showDialog(w09Var2);
                        break;
                    case 2:
                        w09 w09Var3 = new w09(eVar2, 1, false);
                        w09Var3.B0();
                        eVar2.showDialog(w09Var3);
                        break;
                    case 3:
                        w09 w09Var4 = new w09(eVar2, 2, false);
                        w09Var4.B0();
                        eVar2.showDialog(w09Var4);
                        break;
                    case 4:
                        w09 w09Var5 = new w09(eVar2, 8, false);
                        w09Var5.B0();
                        eVar2.showDialog(w09Var5);
                        break;
                    case 5:
                        w09 w09Var6 = new w09(eVar2, 3, false);
                        w09Var6.B0();
                        eVar2.showDialog(w09Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        w09 w09Var7 = new w09(eVar2, 4, false);
                        w09Var7.B0();
                        eVar2.showDialog(w09Var7);
                        break;
                    case 8:
                        w09 w09Var8 = new w09(eVar2, 5, false);
                        w09Var8.B0();
                        eVar2.showDialog(w09Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        w09 w09Var9 = new w09(eVar2, 9, false);
                        w09Var9.B0();
                        eVar2.showDialog(w09Var9);
                        break;
                    case 11:
                        w09 w09Var10 = new w09(eVar2, 6, false);
                        w09Var10.B0();
                        eVar2.showDialog(w09Var10);
                        break;
                    case 12:
                        w09 w09Var11 = new w09(eVar2, 7, false);
                        w09Var11.B0();
                        eVar2.showDialog(w09Var11);
                        break;
                    case 13:
                        w09 w09Var12 = new w09(eVar2, 10, false);
                        w09Var12.B0();
                        eVar2.showDialog(w09Var12);
                        break;
                    case 14:
                        w09 w09Var13 = new w09(eVar2, 12, false);
                        w09Var13.B0();
                        eVar2.showDialog(w09Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new ol6());
                        break;
                    case 16:
                        ol6 ol6Var = new ol6();
                        eVar2.presentFragment(ol6Var);
                        ol6Var.i0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new gu(0));
                        break;
                    case 18:
                        ol6 ol6Var2 = new ol6();
                        eVar2.presentFragment(ol6Var2);
                        ol6Var2.j0(3);
                        ol6Var2.i0(1);
                        break;
                    case 19:
                        ol6 ol6Var3 = new ol6();
                        eVar2.presentFragment(ol6Var3);
                        ol6Var3.j0(3);
                        ol6Var3.i0(2);
                        break;
                    case 20:
                        ol6 ol6Var4 = new ol6();
                        eVar2.presentFragment(ol6Var4);
                        ol6Var4.i0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        ol6 ol6Var5 = new ol6();
                        eVar2.presentFragment(ol6Var5);
                        ol6Var5.j0(28700);
                        ol6Var5.i0(16388);
                        break;
                    case 23:
                        ol6 ol6Var6 = new ol6();
                        eVar2.presentFragment(ol6Var6);
                        ol6Var6.j0(28700);
                        ol6Var6.i0(8200);
                        break;
                    case 24:
                        ol6 ol6Var7 = new ol6();
                        eVar2.presentFragment(ol6Var7);
                        ol6Var7.j0(28700);
                        ol6Var7.i0(4112);
                        break;
                    case 25:
                        ol6 ol6Var8 = new ol6();
                        eVar2.presentFragment(ol6Var8);
                        ol6Var8.i0(360928);
                        break;
                    case 26:
                        ol6 ol6Var9 = new ol6();
                        eVar2.presentFragment(ol6Var9);
                        ol6Var9.j0(360928);
                        ol6Var9.i0(32);
                        break;
                    case 27:
                        ol6 ol6Var10 = new ol6();
                        eVar2.presentFragment(ol6Var10);
                        ol6Var10.j0(360928);
                        ol6Var10.i0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new gu(1));
                        break;
                    default:
                        ol6 ol6Var11 = new ol6();
                        eVar2.presentFragment(ol6Var11);
                        ol6Var11.j0(360928);
                        ol6Var11.i0(128);
                        break;
                }
            }
        });
        final byte b81 = 9;
        m89 m89Var125 = new m89(606, oo6.L0(2131748673), "largeEmojiRow", oo6.L0(2131744310), R.drawable.msg2_sticker, new Runnable() { // from class: i89
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b81;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        ol6 ol6Var = new ol6();
                        eVar2.presentFragment(ol6Var);
                        ol6Var.j0(360928);
                        ol6Var.i0(256);
                        break;
                    case 1:
                        ol6 ol6Var2 = new ol6();
                        eVar2.presentFragment(ol6Var2);
                        ol6Var2.j0(360928);
                        ol6Var2.i0(32768);
                        break;
                    case 2:
                        ol6 ol6Var3 = new ol6();
                        eVar2.presentFragment(ol6Var3);
                        ol6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        ol6 ol6Var4 = new ol6();
                        eVar2.presentFragment(ol6Var4);
                        ol6Var4.i0(1024);
                        break;
                    case 5:
                        ol6 ol6Var5 = new ol6();
                        eVar2.presentFragment(ol6Var5);
                        ol6Var5.i0(2048);
                        break;
                    case 6:
                        ol6 ol6Var6 = new ol6();
                        eVar2.presentFragment(ol6Var6);
                        while (true) {
                            ArrayList arrayList = ol6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((il6) arrayList.get(i)).f) {
                                ol6Var6.b.k1(new qi(ol6Var6, i, (byte) 11));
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
                        eVar2.showDialog(dl.R(eVar2, null));
                        break;
                    case 12:
                        f31.u(eVar2.getParentActivity(), oo6.M0(2131743689, null));
                        break;
                    case 13:
                        f31.u(eVar2.getParentActivity(), oo6.M0(2131746347, null));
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
                        ol6 ol6Var7 = new ol6();
                        eVar2.presentFragment(ol6Var7);
                        ol6Var7.j0(3);
                        ol6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        v39 v39Var = new v39();
                        v39Var.getMessagesController().H0(true);
                        eVar2.presentFragment(v39Var);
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
        m89Var125.h = "tg://settings/appearance/stickers-and-emoji/emoji/large";
        final byte b82 = 19;
        m89 m89Var126 = new m89(607, oo6.L0(2131748361), null, oo6.L0(2131746632), oo6.L0(2131748489), R.drawable.msg2_battery, new Runnable() { // from class: i89
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b82;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        ol6 ol6Var = new ol6();
                        eVar2.presentFragment(ol6Var);
                        ol6Var.j0(360928);
                        ol6Var.i0(256);
                        break;
                    case 1:
                        ol6 ol6Var2 = new ol6();
                        eVar2.presentFragment(ol6Var2);
                        ol6Var2.j0(360928);
                        ol6Var2.i0(32768);
                        break;
                    case 2:
                        ol6 ol6Var3 = new ol6();
                        eVar2.presentFragment(ol6Var3);
                        ol6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        ol6 ol6Var4 = new ol6();
                        eVar2.presentFragment(ol6Var4);
                        ol6Var4.i0(1024);
                        break;
                    case 5:
                        ol6 ol6Var5 = new ol6();
                        eVar2.presentFragment(ol6Var5);
                        ol6Var5.i0(2048);
                        break;
                    case 6:
                        ol6 ol6Var6 = new ol6();
                        eVar2.presentFragment(ol6Var6);
                        while (true) {
                            ArrayList arrayList = ol6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((il6) arrayList.get(i)).f) {
                                ol6Var6.b.k1(new qi(ol6Var6, i, (byte) 11));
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
                        eVar2.showDialog(dl.R(eVar2, null));
                        break;
                    case 12:
                        f31.u(eVar2.getParentActivity(), oo6.M0(2131743689, null));
                        break;
                    case 13:
                        f31.u(eVar2.getParentActivity(), oo6.M0(2131746347, null));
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
                        ol6 ol6Var7 = new ol6();
                        eVar2.presentFragment(ol6Var7);
                        ol6Var7.j0(3);
                        ol6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        v39 v39Var = new v39();
                        v39Var.getMessagesController().H0(true);
                        eVar2.presentFragment(v39Var);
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
        m89 m89Var127 = new m89(608, oo6.L0(2131751119), null, oo6.L0(2131744310), R.drawable.input_smile, new Runnable() { // from class: k89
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
                        eVar2.presentFragment(new w91());
                        return;
                    case 20:
                        eVar2.presentFragment(new w91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new w91());
                        return;
                    case 23:
                        eVar2.presentFragment(new w91());
                        return;
                    case 24:
                        eVar2.presentFragment(new wd3());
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
                    } else if (aee.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new vu6(i));
                }
            }
        });
        m89Var127.h = "tg://settings/appearance/stickers-and-emoji/emoji";
        final byte b84 = 10;
        m89 m89Var128 = new m89(609, oo6.L0(2131743865), "suggestAnimatedEmojiRow", oo6.L0(2131744310), oo6.L0(2131751119), R.drawable.input_smile, new Runnable() { // from class: k89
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
                        eVar2.presentFragment(new w91());
                        return;
                    case 20:
                        eVar2.presentFragment(new w91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new w91());
                        return;
                    case 23:
                        eVar2.presentFragment(new w91());
                        return;
                    case 24:
                        eVar2.presentFragment(new wd3());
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
                    } else if (aee.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new vu6(i));
                }
            }
        });
        m89Var128.h = "tg://settings/appearance/stickers-and-emoji/emoji/suggest";
        final byte b85 = 21;
        m89 m89Var129 = new m89(610, oo6.L0(2131750758), "featuredStickersHeaderRow", oo6.L0(2131744310), oo6.L0(2131751119), R.drawable.input_smile, new Runnable() { // from class: k89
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
                        eVar2.presentFragment(new w91());
                        return;
                    case 20:
                        eVar2.presentFragment(new w91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new w91());
                        return;
                    case 23:
                        eVar2.presentFragment(new w91());
                        return;
                    case 24:
                        eVar2.presentFragment(new wd3());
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
                    } else if (aee.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new vu6(i));
                }
            }
        });
        m89 m89Var130 = new m89(611, oo6.L0(2131751273), null, oo6.L0(2131744310), R.drawable.msg2_sticker, new l89(eVar, (byte) 2));
        m89Var130.h = "tg://settings/appearance/stickers-and-emoji/emoji/quick-reaction";
        m89 m89Var131 = new m89(700, oo6.L0(2131750614), null, R.drawable.msg2_folder, new qi0(eVar, (byte) 17));
        m89Var131.h = "tg://settings/folders";
        final byte b86 = 9;
        m89 m89Var132 = new m89(701, oo6.L0(2131751639), "createFilterRow", oo6.L0(2131750614), R.drawable.msg2_folder, new Runnable() { // from class: g89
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
                        uwb.s(0, eVar2);
                        break;
                    case 3:
                        uwb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 15:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 16:
                        eVar2.presentFragment(new a7b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        a7b a7bVar = new a7b();
                        a7bVar.w = (byte) 6;
                        a7bVar.p0();
                        eVar2.presentFragment(a7bVar);
                        break;
                    case 19:
                        a7b a7bVar2 = new a7b();
                        a7bVar2.w = (byte) 2;
                        a7bVar2.p0();
                        eVar2.presentFragment(a7bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        a7b a7bVar3 = new a7b();
                        a7bVar3.w = (byte) 1;
                        a7bVar3.p0();
                        eVar2.presentFragment(a7bVar3);
                        break;
                    case 22:
                        a7b a7bVar4 = new a7b();
                        a7bVar4.w = (byte) 4;
                        a7bVar4.p0();
                        eVar2.presentFragment(a7bVar4);
                        break;
                    case 23:
                        a7b a7bVar5 = new a7b();
                        a7bVar5.w = (byte) 3;
                        a7bVar5.p0();
                        eVar2.presentFragment(a7bVar5);
                        break;
                    case 24:
                        a7b a7bVar6 = new a7b();
                        a7bVar6.w = (byte) 10;
                        a7bVar6.p0();
                        eVar2.presentFragment(a7bVar6);
                        break;
                    case 25:
                        a7b a7bVar7 = new a7b();
                        a7bVar7.w = (byte) 11;
                        a7bVar7.p0();
                        eVar2.presentFragment(a7bVar7);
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
        m89Var132.h = "tg://settings/folders/create";
        if (F(currentAccount, -1)) {
            m89Var5 = m89Var132;
            m89Var6 = m89Var123;
            m89Var7 = m89Var125;
            final byte b87 = 20;
            m89Var8 = m89Var127;
            m89Var9 = new m89(800, oo6.L0(2131743680), R.drawable.msg_settings_premium, new Runnable() { // from class: g89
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
                            uwb.s(0, eVar2);
                            break;
                        case 3:
                            uwb.s(1, eVar2);
                            break;
                        case 5:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 9:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 14:
                            eVar2.presentFragment(new a7b());
                            break;
                        case 15:
                            eVar2.presentFragment(new a7b());
                            break;
                        case 16:
                            eVar2.presentFragment(new a7b());
                            break;
                        case 17:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 18:
                            a7b a7bVar = new a7b();
                            a7bVar.w = (byte) 6;
                            a7bVar.p0();
                            eVar2.presentFragment(a7bVar);
                            break;
                        case 19:
                            a7b a7bVar2 = new a7b();
                            a7bVar2.w = (byte) 2;
                            a7bVar2.p0();
                            eVar2.presentFragment(a7bVar2);
                            break;
                        case 20:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            break;
                        case 21:
                            a7b a7bVar3 = new a7b();
                            a7bVar3.w = (byte) 1;
                            a7bVar3.p0();
                            eVar2.presentFragment(a7bVar3);
                            break;
                        case 22:
                            a7b a7bVar4 = new a7b();
                            a7bVar4.w = (byte) 4;
                            a7bVar4.p0();
                            eVar2.presentFragment(a7bVar4);
                            break;
                        case 23:
                            a7b a7bVar5 = new a7b();
                            a7bVar5.w = (byte) 3;
                            a7bVar5.p0();
                            eVar2.presentFragment(a7bVar5);
                            break;
                        case 24:
                            a7b a7bVar6 = new a7b();
                            a7bVar6.w = (byte) 10;
                            a7bVar6.p0();
                            eVar2.presentFragment(a7bVar6);
                            break;
                        case 25:
                            a7b a7bVar7 = new a7b();
                            a7bVar7.w = (byte) 11;
                            a7bVar7.p0();
                            eVar2.presentFragment(a7bVar7);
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
            m89Var5 = m89Var132;
            m89Var6 = m89Var123;
            m89Var7 = m89Var125;
            m89Var8 = m89Var127;
            m89Var9 = null;
        }
        final byte b88 = 0;
        m89 m89Var133 = F(currentAccount, 0) ? new m89(801, oo6.L0(2131746564), oo6.L0(2131743680), R.drawable.msg_settings_premium, new Runnable() { // from class: h89
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b88;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        w09 w09Var = new w09(eVar2, 0, false);
                        w09Var.B0();
                        eVar2.showDialog(w09Var);
                        break;
                    case 1:
                        w09 w09Var2 = new w09(eVar2, 11, false);
                        w09Var2.B0();
                        eVar2.showDialog(w09Var2);
                        break;
                    case 2:
                        w09 w09Var3 = new w09(eVar2, 1, false);
                        w09Var3.B0();
                        eVar2.showDialog(w09Var3);
                        break;
                    case 3:
                        w09 w09Var4 = new w09(eVar2, 2, false);
                        w09Var4.B0();
                        eVar2.showDialog(w09Var4);
                        break;
                    case 4:
                        w09 w09Var5 = new w09(eVar2, 8, false);
                        w09Var5.B0();
                        eVar2.showDialog(w09Var5);
                        break;
                    case 5:
                        w09 w09Var6 = new w09(eVar2, 3, false);
                        w09Var6.B0();
                        eVar2.showDialog(w09Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        w09 w09Var7 = new w09(eVar2, 4, false);
                        w09Var7.B0();
                        eVar2.showDialog(w09Var7);
                        break;
                    case 8:
                        w09 w09Var8 = new w09(eVar2, 5, false);
                        w09Var8.B0();
                        eVar2.showDialog(w09Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        w09 w09Var9 = new w09(eVar2, 9, false);
                        w09Var9.B0();
                        eVar2.showDialog(w09Var9);
                        break;
                    case 11:
                        w09 w09Var10 = new w09(eVar2, 6, false);
                        w09Var10.B0();
                        eVar2.showDialog(w09Var10);
                        break;
                    case 12:
                        w09 w09Var11 = new w09(eVar2, 7, false);
                        w09Var11.B0();
                        eVar2.showDialog(w09Var11);
                        break;
                    case 13:
                        w09 w09Var12 = new w09(eVar2, 10, false);
                        w09Var12.B0();
                        eVar2.showDialog(w09Var12);
                        break;
                    case 14:
                        w09 w09Var13 = new w09(eVar2, 12, false);
                        w09Var13.B0();
                        eVar2.showDialog(w09Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new ol6());
                        break;
                    case 16:
                        ol6 ol6Var = new ol6();
                        eVar2.presentFragment(ol6Var);
                        ol6Var.i0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new gu(0));
                        break;
                    case 18:
                        ol6 ol6Var2 = new ol6();
                        eVar2.presentFragment(ol6Var2);
                        ol6Var2.j0(3);
                        ol6Var2.i0(1);
                        break;
                    case 19:
                        ol6 ol6Var3 = new ol6();
                        eVar2.presentFragment(ol6Var3);
                        ol6Var3.j0(3);
                        ol6Var3.i0(2);
                        break;
                    case 20:
                        ol6 ol6Var4 = new ol6();
                        eVar2.presentFragment(ol6Var4);
                        ol6Var4.i0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        ol6 ol6Var5 = new ol6();
                        eVar2.presentFragment(ol6Var5);
                        ol6Var5.j0(28700);
                        ol6Var5.i0(16388);
                        break;
                    case 23:
                        ol6 ol6Var6 = new ol6();
                        eVar2.presentFragment(ol6Var6);
                        ol6Var6.j0(28700);
                        ol6Var6.i0(8200);
                        break;
                    case 24:
                        ol6 ol6Var7 = new ol6();
                        eVar2.presentFragment(ol6Var7);
                        ol6Var7.j0(28700);
                        ol6Var7.i0(4112);
                        break;
                    case 25:
                        ol6 ol6Var8 = new ol6();
                        eVar2.presentFragment(ol6Var8);
                        ol6Var8.i0(360928);
                        break;
                    case 26:
                        ol6 ol6Var9 = new ol6();
                        eVar2.presentFragment(ol6Var9);
                        ol6Var9.j0(360928);
                        ol6Var9.i0(32);
                        break;
                    case 27:
                        ol6 ol6Var10 = new ol6();
                        eVar2.presentFragment(ol6Var10);
                        ol6Var10.j0(360928);
                        ol6Var10.i0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new gu(1));
                        break;
                    default:
                        ol6 ol6Var11 = new ol6();
                        eVar2.presentFragment(ol6Var11);
                        ol6Var11.j0(360928);
                        ol6Var11.i0(128);
                        break;
                }
            }
        }) : null;
        if (F(currentAccount, 11)) {
            b = 1;
            m89Var10 = new m89(802, oo6.L0(2131746573), oo6.L0(2131743680), R.drawable.msg_settings_premium, new Runnable() { // from class: h89
                @Override // java.lang.Runnable
                public final void run() {
                    byte b122 = b;
                    e eVar2 = eVar;
                    switch (b122) {
                        case 0:
                            w09 w09Var = new w09(eVar2, 0, false);
                            w09Var.B0();
                            eVar2.showDialog(w09Var);
                            break;
                        case 1:
                            w09 w09Var2 = new w09(eVar2, 11, false);
                            w09Var2.B0();
                            eVar2.showDialog(w09Var2);
                            break;
                        case 2:
                            w09 w09Var3 = new w09(eVar2, 1, false);
                            w09Var3.B0();
                            eVar2.showDialog(w09Var3);
                            break;
                        case 3:
                            w09 w09Var4 = new w09(eVar2, 2, false);
                            w09Var4.B0();
                            eVar2.showDialog(w09Var4);
                            break;
                        case 4:
                            w09 w09Var5 = new w09(eVar2, 8, false);
                            w09Var5.B0();
                            eVar2.showDialog(w09Var5);
                            break;
                        case 5:
                            w09 w09Var6 = new w09(eVar2, 3, false);
                            w09Var6.B0();
                            eVar2.showDialog(w09Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            w09 w09Var7 = new w09(eVar2, 4, false);
                            w09Var7.B0();
                            eVar2.showDialog(w09Var7);
                            break;
                        case 8:
                            w09 w09Var8 = new w09(eVar2, 5, false);
                            w09Var8.B0();
                            eVar2.showDialog(w09Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            w09 w09Var9 = new w09(eVar2, 9, false);
                            w09Var9.B0();
                            eVar2.showDialog(w09Var9);
                            break;
                        case 11:
                            w09 w09Var10 = new w09(eVar2, 6, false);
                            w09Var10.B0();
                            eVar2.showDialog(w09Var10);
                            break;
                        case 12:
                            w09 w09Var11 = new w09(eVar2, 7, false);
                            w09Var11.B0();
                            eVar2.showDialog(w09Var11);
                            break;
                        case 13:
                            w09 w09Var12 = new w09(eVar2, 10, false);
                            w09Var12.B0();
                            eVar2.showDialog(w09Var12);
                            break;
                        case 14:
                            w09 w09Var13 = new w09(eVar2, 12, false);
                            w09Var13.B0();
                            eVar2.showDialog(w09Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new ol6());
                            break;
                        case 16:
                            ol6 ol6Var = new ol6();
                            eVar2.presentFragment(ol6Var);
                            ol6Var.i0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new gu(0));
                            break;
                        case 18:
                            ol6 ol6Var2 = new ol6();
                            eVar2.presentFragment(ol6Var2);
                            ol6Var2.j0(3);
                            ol6Var2.i0(1);
                            break;
                        case 19:
                            ol6 ol6Var3 = new ol6();
                            eVar2.presentFragment(ol6Var3);
                            ol6Var3.j0(3);
                            ol6Var3.i0(2);
                            break;
                        case 20:
                            ol6 ol6Var4 = new ol6();
                            eVar2.presentFragment(ol6Var4);
                            ol6Var4.i0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            ol6 ol6Var5 = new ol6();
                            eVar2.presentFragment(ol6Var5);
                            ol6Var5.j0(28700);
                            ol6Var5.i0(16388);
                            break;
                        case 23:
                            ol6 ol6Var6 = new ol6();
                            eVar2.presentFragment(ol6Var6);
                            ol6Var6.j0(28700);
                            ol6Var6.i0(8200);
                            break;
                        case 24:
                            ol6 ol6Var7 = new ol6();
                            eVar2.presentFragment(ol6Var7);
                            ol6Var7.j0(28700);
                            ol6Var7.i0(4112);
                            break;
                        case 25:
                            ol6 ol6Var8 = new ol6();
                            eVar2.presentFragment(ol6Var8);
                            ol6Var8.i0(360928);
                            break;
                        case 26:
                            ol6 ol6Var9 = new ol6();
                            eVar2.presentFragment(ol6Var9);
                            ol6Var9.j0(360928);
                            ol6Var9.i0(32);
                            break;
                        case 27:
                            ol6 ol6Var10 = new ol6();
                            eVar2.presentFragment(ol6Var10);
                            ol6Var10.j0(360928);
                            ol6Var10.i0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new gu(1));
                            break;
                        default:
                            ol6 ol6Var11 = new ol6();
                            eVar2.presentFragment(ol6Var11);
                            ol6Var11.j0(360928);
                            ol6Var11.i0(128);
                            break;
                    }
                }
            });
        } else {
            b = 1;
            m89Var10 = null;
        }
        if (F(currentAccount, b)) {
            b2 = 2;
            m89Var11 = new m89(803, oo6.L0(2131746530), oo6.L0(2131743680), R.drawable.msg_settings_premium, new Runnable() { // from class: h89
                @Override // java.lang.Runnable
                public final void run() {
                    byte b122 = b2;
                    e eVar2 = eVar;
                    switch (b122) {
                        case 0:
                            w09 w09Var = new w09(eVar2, 0, false);
                            w09Var.B0();
                            eVar2.showDialog(w09Var);
                            break;
                        case 1:
                            w09 w09Var2 = new w09(eVar2, 11, false);
                            w09Var2.B0();
                            eVar2.showDialog(w09Var2);
                            break;
                        case 2:
                            w09 w09Var3 = new w09(eVar2, 1, false);
                            w09Var3.B0();
                            eVar2.showDialog(w09Var3);
                            break;
                        case 3:
                            w09 w09Var4 = new w09(eVar2, 2, false);
                            w09Var4.B0();
                            eVar2.showDialog(w09Var4);
                            break;
                        case 4:
                            w09 w09Var5 = new w09(eVar2, 8, false);
                            w09Var5.B0();
                            eVar2.showDialog(w09Var5);
                            break;
                        case 5:
                            w09 w09Var6 = new w09(eVar2, 3, false);
                            w09Var6.B0();
                            eVar2.showDialog(w09Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            w09 w09Var7 = new w09(eVar2, 4, false);
                            w09Var7.B0();
                            eVar2.showDialog(w09Var7);
                            break;
                        case 8:
                            w09 w09Var8 = new w09(eVar2, 5, false);
                            w09Var8.B0();
                            eVar2.showDialog(w09Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            w09 w09Var9 = new w09(eVar2, 9, false);
                            w09Var9.B0();
                            eVar2.showDialog(w09Var9);
                            break;
                        case 11:
                            w09 w09Var10 = new w09(eVar2, 6, false);
                            w09Var10.B0();
                            eVar2.showDialog(w09Var10);
                            break;
                        case 12:
                            w09 w09Var11 = new w09(eVar2, 7, false);
                            w09Var11.B0();
                            eVar2.showDialog(w09Var11);
                            break;
                        case 13:
                            w09 w09Var12 = new w09(eVar2, 10, false);
                            w09Var12.B0();
                            eVar2.showDialog(w09Var12);
                            break;
                        case 14:
                            w09 w09Var13 = new w09(eVar2, 12, false);
                            w09Var13.B0();
                            eVar2.showDialog(w09Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new ol6());
                            break;
                        case 16:
                            ol6 ol6Var = new ol6();
                            eVar2.presentFragment(ol6Var);
                            ol6Var.i0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new gu(0));
                            break;
                        case 18:
                            ol6 ol6Var2 = new ol6();
                            eVar2.presentFragment(ol6Var2);
                            ol6Var2.j0(3);
                            ol6Var2.i0(1);
                            break;
                        case 19:
                            ol6 ol6Var3 = new ol6();
                            eVar2.presentFragment(ol6Var3);
                            ol6Var3.j0(3);
                            ol6Var3.i0(2);
                            break;
                        case 20:
                            ol6 ol6Var4 = new ol6();
                            eVar2.presentFragment(ol6Var4);
                            ol6Var4.i0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            ol6 ol6Var5 = new ol6();
                            eVar2.presentFragment(ol6Var5);
                            ol6Var5.j0(28700);
                            ol6Var5.i0(16388);
                            break;
                        case 23:
                            ol6 ol6Var6 = new ol6();
                            eVar2.presentFragment(ol6Var6);
                            ol6Var6.j0(28700);
                            ol6Var6.i0(8200);
                            break;
                        case 24:
                            ol6 ol6Var7 = new ol6();
                            eVar2.presentFragment(ol6Var7);
                            ol6Var7.j0(28700);
                            ol6Var7.i0(4112);
                            break;
                        case 25:
                            ol6 ol6Var8 = new ol6();
                            eVar2.presentFragment(ol6Var8);
                            ol6Var8.i0(360928);
                            break;
                        case 26:
                            ol6 ol6Var9 = new ol6();
                            eVar2.presentFragment(ol6Var9);
                            ol6Var9.j0(360928);
                            ol6Var9.i0(32);
                            break;
                        case 27:
                            ol6 ol6Var10 = new ol6();
                            eVar2.presentFragment(ol6Var10);
                            ol6Var10.j0(360928);
                            ol6Var10.i0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new gu(1));
                            break;
                        default:
                            ol6 ol6Var11 = new ol6();
                            eVar2.presentFragment(ol6Var11);
                            ol6Var11.j0(360928);
                            ol6Var11.i0(128);
                            break;
                    }
                }
            });
        } else {
            b2 = 2;
            m89Var11 = null;
        }
        if (F(currentAccount, b2)) {
            final byte b89 = 3;
            m89Var12 = new m89(804, oo6.L0(2131746578), oo6.L0(2131743680), R.drawable.msg_settings_premium, new Runnable() { // from class: h89
                @Override // java.lang.Runnable
                public final void run() {
                    byte b122 = b89;
                    e eVar2 = eVar;
                    switch (b122) {
                        case 0:
                            w09 w09Var = new w09(eVar2, 0, false);
                            w09Var.B0();
                            eVar2.showDialog(w09Var);
                            break;
                        case 1:
                            w09 w09Var2 = new w09(eVar2, 11, false);
                            w09Var2.B0();
                            eVar2.showDialog(w09Var2);
                            break;
                        case 2:
                            w09 w09Var3 = new w09(eVar2, 1, false);
                            w09Var3.B0();
                            eVar2.showDialog(w09Var3);
                            break;
                        case 3:
                            w09 w09Var4 = new w09(eVar2, 2, false);
                            w09Var4.B0();
                            eVar2.showDialog(w09Var4);
                            break;
                        case 4:
                            w09 w09Var5 = new w09(eVar2, 8, false);
                            w09Var5.B0();
                            eVar2.showDialog(w09Var5);
                            break;
                        case 5:
                            w09 w09Var6 = new w09(eVar2, 3, false);
                            w09Var6.B0();
                            eVar2.showDialog(w09Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            w09 w09Var7 = new w09(eVar2, 4, false);
                            w09Var7.B0();
                            eVar2.showDialog(w09Var7);
                            break;
                        case 8:
                            w09 w09Var8 = new w09(eVar2, 5, false);
                            w09Var8.B0();
                            eVar2.showDialog(w09Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            w09 w09Var9 = new w09(eVar2, 9, false);
                            w09Var9.B0();
                            eVar2.showDialog(w09Var9);
                            break;
                        case 11:
                            w09 w09Var10 = new w09(eVar2, 6, false);
                            w09Var10.B0();
                            eVar2.showDialog(w09Var10);
                            break;
                        case 12:
                            w09 w09Var11 = new w09(eVar2, 7, false);
                            w09Var11.B0();
                            eVar2.showDialog(w09Var11);
                            break;
                        case 13:
                            w09 w09Var12 = new w09(eVar2, 10, false);
                            w09Var12.B0();
                            eVar2.showDialog(w09Var12);
                            break;
                        case 14:
                            w09 w09Var13 = new w09(eVar2, 12, false);
                            w09Var13.B0();
                            eVar2.showDialog(w09Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new ol6());
                            break;
                        case 16:
                            ol6 ol6Var = new ol6();
                            eVar2.presentFragment(ol6Var);
                            ol6Var.i0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new gu(0));
                            break;
                        case 18:
                            ol6 ol6Var2 = new ol6();
                            eVar2.presentFragment(ol6Var2);
                            ol6Var2.j0(3);
                            ol6Var2.i0(1);
                            break;
                        case 19:
                            ol6 ol6Var3 = new ol6();
                            eVar2.presentFragment(ol6Var3);
                            ol6Var3.j0(3);
                            ol6Var3.i0(2);
                            break;
                        case 20:
                            ol6 ol6Var4 = new ol6();
                            eVar2.presentFragment(ol6Var4);
                            ol6Var4.i0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            ol6 ol6Var5 = new ol6();
                            eVar2.presentFragment(ol6Var5);
                            ol6Var5.j0(28700);
                            ol6Var5.i0(16388);
                            break;
                        case 23:
                            ol6 ol6Var6 = new ol6();
                            eVar2.presentFragment(ol6Var6);
                            ol6Var6.j0(28700);
                            ol6Var6.i0(8200);
                            break;
                        case 24:
                            ol6 ol6Var7 = new ol6();
                            eVar2.presentFragment(ol6Var7);
                            ol6Var7.j0(28700);
                            ol6Var7.i0(4112);
                            break;
                        case 25:
                            ol6 ol6Var8 = new ol6();
                            eVar2.presentFragment(ol6Var8);
                            ol6Var8.i0(360928);
                            break;
                        case 26:
                            ol6 ol6Var9 = new ol6();
                            eVar2.presentFragment(ol6Var9);
                            ol6Var9.j0(360928);
                            ol6Var9.i0(32);
                            break;
                        case 27:
                            ol6 ol6Var10 = new ol6();
                            eVar2.presentFragment(ol6Var10);
                            ol6Var10.j0(360928);
                            ol6Var10.i0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new gu(1));
                            break;
                        default:
                            ol6 ol6Var11 = new ol6();
                            eVar2.presentFragment(ol6Var11);
                            ol6Var11.j0(360928);
                            ol6Var11.i0(128);
                            break;
                    }
                }
            });
        } else {
            m89Var12 = null;
        }
        if (F(currentAccount, 8)) {
            final byte b90 = 4;
            m89Var13 = new m89(805, oo6.L0(2131746528), oo6.L0(2131743680), R.drawable.msg_settings_premium, new Runnable() { // from class: h89
                @Override // java.lang.Runnable
                public final void run() {
                    byte b122 = b90;
                    e eVar2 = eVar;
                    switch (b122) {
                        case 0:
                            w09 w09Var = new w09(eVar2, 0, false);
                            w09Var.B0();
                            eVar2.showDialog(w09Var);
                            break;
                        case 1:
                            w09 w09Var2 = new w09(eVar2, 11, false);
                            w09Var2.B0();
                            eVar2.showDialog(w09Var2);
                            break;
                        case 2:
                            w09 w09Var3 = new w09(eVar2, 1, false);
                            w09Var3.B0();
                            eVar2.showDialog(w09Var3);
                            break;
                        case 3:
                            w09 w09Var4 = new w09(eVar2, 2, false);
                            w09Var4.B0();
                            eVar2.showDialog(w09Var4);
                            break;
                        case 4:
                            w09 w09Var5 = new w09(eVar2, 8, false);
                            w09Var5.B0();
                            eVar2.showDialog(w09Var5);
                            break;
                        case 5:
                            w09 w09Var6 = new w09(eVar2, 3, false);
                            w09Var6.B0();
                            eVar2.showDialog(w09Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            w09 w09Var7 = new w09(eVar2, 4, false);
                            w09Var7.B0();
                            eVar2.showDialog(w09Var7);
                            break;
                        case 8:
                            w09 w09Var8 = new w09(eVar2, 5, false);
                            w09Var8.B0();
                            eVar2.showDialog(w09Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            w09 w09Var9 = new w09(eVar2, 9, false);
                            w09Var9.B0();
                            eVar2.showDialog(w09Var9);
                            break;
                        case 11:
                            w09 w09Var10 = new w09(eVar2, 6, false);
                            w09Var10.B0();
                            eVar2.showDialog(w09Var10);
                            break;
                        case 12:
                            w09 w09Var11 = new w09(eVar2, 7, false);
                            w09Var11.B0();
                            eVar2.showDialog(w09Var11);
                            break;
                        case 13:
                            w09 w09Var12 = new w09(eVar2, 10, false);
                            w09Var12.B0();
                            eVar2.showDialog(w09Var12);
                            break;
                        case 14:
                            w09 w09Var13 = new w09(eVar2, 12, false);
                            w09Var13.B0();
                            eVar2.showDialog(w09Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new ol6());
                            break;
                        case 16:
                            ol6 ol6Var = new ol6();
                            eVar2.presentFragment(ol6Var);
                            ol6Var.i0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new gu(0));
                            break;
                        case 18:
                            ol6 ol6Var2 = new ol6();
                            eVar2.presentFragment(ol6Var2);
                            ol6Var2.j0(3);
                            ol6Var2.i0(1);
                            break;
                        case 19:
                            ol6 ol6Var3 = new ol6();
                            eVar2.presentFragment(ol6Var3);
                            ol6Var3.j0(3);
                            ol6Var3.i0(2);
                            break;
                        case 20:
                            ol6 ol6Var4 = new ol6();
                            eVar2.presentFragment(ol6Var4);
                            ol6Var4.i0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            ol6 ol6Var5 = new ol6();
                            eVar2.presentFragment(ol6Var5);
                            ol6Var5.j0(28700);
                            ol6Var5.i0(16388);
                            break;
                        case 23:
                            ol6 ol6Var6 = new ol6();
                            eVar2.presentFragment(ol6Var6);
                            ol6Var6.j0(28700);
                            ol6Var6.i0(8200);
                            break;
                        case 24:
                            ol6 ol6Var7 = new ol6();
                            eVar2.presentFragment(ol6Var7);
                            ol6Var7.j0(28700);
                            ol6Var7.i0(4112);
                            break;
                        case 25:
                            ol6 ol6Var8 = new ol6();
                            eVar2.presentFragment(ol6Var8);
                            ol6Var8.i0(360928);
                            break;
                        case 26:
                            ol6 ol6Var9 = new ol6();
                            eVar2.presentFragment(ol6Var9);
                            ol6Var9.j0(360928);
                            ol6Var9.i0(32);
                            break;
                        case 27:
                            ol6 ol6Var10 = new ol6();
                            eVar2.presentFragment(ol6Var10);
                            ol6Var10.j0(360928);
                            ol6Var10.i0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new gu(1));
                            break;
                        default:
                            ol6 ol6Var11 = new ol6();
                            eVar2.presentFragment(ol6Var11);
                            ol6Var11.j0(360928);
                            ol6Var11.i0(128);
                            break;
                    }
                }
            });
        } else {
            m89Var13 = null;
        }
        if (F(currentAccount, 3)) {
            final byte b91 = 5;
            m89Var14 = new m89(806, oo6.L0(2131746558), oo6.L0(2131743680), R.drawable.msg_settings_premium, new Runnable() { // from class: h89
                @Override // java.lang.Runnable
                public final void run() {
                    byte b122 = b91;
                    e eVar2 = eVar;
                    switch (b122) {
                        case 0:
                            w09 w09Var = new w09(eVar2, 0, false);
                            w09Var.B0();
                            eVar2.showDialog(w09Var);
                            break;
                        case 1:
                            w09 w09Var2 = new w09(eVar2, 11, false);
                            w09Var2.B0();
                            eVar2.showDialog(w09Var2);
                            break;
                        case 2:
                            w09 w09Var3 = new w09(eVar2, 1, false);
                            w09Var3.B0();
                            eVar2.showDialog(w09Var3);
                            break;
                        case 3:
                            w09 w09Var4 = new w09(eVar2, 2, false);
                            w09Var4.B0();
                            eVar2.showDialog(w09Var4);
                            break;
                        case 4:
                            w09 w09Var5 = new w09(eVar2, 8, false);
                            w09Var5.B0();
                            eVar2.showDialog(w09Var5);
                            break;
                        case 5:
                            w09 w09Var6 = new w09(eVar2, 3, false);
                            w09Var6.B0();
                            eVar2.showDialog(w09Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            w09 w09Var7 = new w09(eVar2, 4, false);
                            w09Var7.B0();
                            eVar2.showDialog(w09Var7);
                            break;
                        case 8:
                            w09 w09Var8 = new w09(eVar2, 5, false);
                            w09Var8.B0();
                            eVar2.showDialog(w09Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            w09 w09Var9 = new w09(eVar2, 9, false);
                            w09Var9.B0();
                            eVar2.showDialog(w09Var9);
                            break;
                        case 11:
                            w09 w09Var10 = new w09(eVar2, 6, false);
                            w09Var10.B0();
                            eVar2.showDialog(w09Var10);
                            break;
                        case 12:
                            w09 w09Var11 = new w09(eVar2, 7, false);
                            w09Var11.B0();
                            eVar2.showDialog(w09Var11);
                            break;
                        case 13:
                            w09 w09Var12 = new w09(eVar2, 10, false);
                            w09Var12.B0();
                            eVar2.showDialog(w09Var12);
                            break;
                        case 14:
                            w09 w09Var13 = new w09(eVar2, 12, false);
                            w09Var13.B0();
                            eVar2.showDialog(w09Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new ol6());
                            break;
                        case 16:
                            ol6 ol6Var = new ol6();
                            eVar2.presentFragment(ol6Var);
                            ol6Var.i0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new gu(0));
                            break;
                        case 18:
                            ol6 ol6Var2 = new ol6();
                            eVar2.presentFragment(ol6Var2);
                            ol6Var2.j0(3);
                            ol6Var2.i0(1);
                            break;
                        case 19:
                            ol6 ol6Var3 = new ol6();
                            eVar2.presentFragment(ol6Var3);
                            ol6Var3.j0(3);
                            ol6Var3.i0(2);
                            break;
                        case 20:
                            ol6 ol6Var4 = new ol6();
                            eVar2.presentFragment(ol6Var4);
                            ol6Var4.i0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            ol6 ol6Var5 = new ol6();
                            eVar2.presentFragment(ol6Var5);
                            ol6Var5.j0(28700);
                            ol6Var5.i0(16388);
                            break;
                        case 23:
                            ol6 ol6Var6 = new ol6();
                            eVar2.presentFragment(ol6Var6);
                            ol6Var6.j0(28700);
                            ol6Var6.i0(8200);
                            break;
                        case 24:
                            ol6 ol6Var7 = new ol6();
                            eVar2.presentFragment(ol6Var7);
                            ol6Var7.j0(28700);
                            ol6Var7.i0(4112);
                            break;
                        case 25:
                            ol6 ol6Var8 = new ol6();
                            eVar2.presentFragment(ol6Var8);
                            ol6Var8.i0(360928);
                            break;
                        case 26:
                            ol6 ol6Var9 = new ol6();
                            eVar2.presentFragment(ol6Var9);
                            ol6Var9.j0(360928);
                            ol6Var9.i0(32);
                            break;
                        case 27:
                            ol6 ol6Var10 = new ol6();
                            eVar2.presentFragment(ol6Var10);
                            ol6Var10.j0(360928);
                            ol6Var10.i0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new gu(1));
                            break;
                        default:
                            ol6 ol6Var11 = new ol6();
                            eVar2.presentFragment(ol6Var11);
                            ol6Var11.j0(360928);
                            ol6Var11.i0(128);
                            break;
                    }
                }
            });
        } else {
            m89Var14 = null;
        }
        if (F(currentAccount, 4)) {
            final byte b92 = 7;
            m89Var15 = new m89(807, oo6.L0(2131746549), oo6.L0(2131743680), R.drawable.msg_settings_premium, new Runnable() { // from class: h89
                @Override // java.lang.Runnable
                public final void run() {
                    byte b122 = b92;
                    e eVar2 = eVar;
                    switch (b122) {
                        case 0:
                            w09 w09Var = new w09(eVar2, 0, false);
                            w09Var.B0();
                            eVar2.showDialog(w09Var);
                            break;
                        case 1:
                            w09 w09Var2 = new w09(eVar2, 11, false);
                            w09Var2.B0();
                            eVar2.showDialog(w09Var2);
                            break;
                        case 2:
                            w09 w09Var3 = new w09(eVar2, 1, false);
                            w09Var3.B0();
                            eVar2.showDialog(w09Var3);
                            break;
                        case 3:
                            w09 w09Var4 = new w09(eVar2, 2, false);
                            w09Var4.B0();
                            eVar2.showDialog(w09Var4);
                            break;
                        case 4:
                            w09 w09Var5 = new w09(eVar2, 8, false);
                            w09Var5.B0();
                            eVar2.showDialog(w09Var5);
                            break;
                        case 5:
                            w09 w09Var6 = new w09(eVar2, 3, false);
                            w09Var6.B0();
                            eVar2.showDialog(w09Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            w09 w09Var7 = new w09(eVar2, 4, false);
                            w09Var7.B0();
                            eVar2.showDialog(w09Var7);
                            break;
                        case 8:
                            w09 w09Var8 = new w09(eVar2, 5, false);
                            w09Var8.B0();
                            eVar2.showDialog(w09Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            w09 w09Var9 = new w09(eVar2, 9, false);
                            w09Var9.B0();
                            eVar2.showDialog(w09Var9);
                            break;
                        case 11:
                            w09 w09Var10 = new w09(eVar2, 6, false);
                            w09Var10.B0();
                            eVar2.showDialog(w09Var10);
                            break;
                        case 12:
                            w09 w09Var11 = new w09(eVar2, 7, false);
                            w09Var11.B0();
                            eVar2.showDialog(w09Var11);
                            break;
                        case 13:
                            w09 w09Var12 = new w09(eVar2, 10, false);
                            w09Var12.B0();
                            eVar2.showDialog(w09Var12);
                            break;
                        case 14:
                            w09 w09Var13 = new w09(eVar2, 12, false);
                            w09Var13.B0();
                            eVar2.showDialog(w09Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new ol6());
                            break;
                        case 16:
                            ol6 ol6Var = new ol6();
                            eVar2.presentFragment(ol6Var);
                            ol6Var.i0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new gu(0));
                            break;
                        case 18:
                            ol6 ol6Var2 = new ol6();
                            eVar2.presentFragment(ol6Var2);
                            ol6Var2.j0(3);
                            ol6Var2.i0(1);
                            break;
                        case 19:
                            ol6 ol6Var3 = new ol6();
                            eVar2.presentFragment(ol6Var3);
                            ol6Var3.j0(3);
                            ol6Var3.i0(2);
                            break;
                        case 20:
                            ol6 ol6Var4 = new ol6();
                            eVar2.presentFragment(ol6Var4);
                            ol6Var4.i0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            ol6 ol6Var5 = new ol6();
                            eVar2.presentFragment(ol6Var5);
                            ol6Var5.j0(28700);
                            ol6Var5.i0(16388);
                            break;
                        case 23:
                            ol6 ol6Var6 = new ol6();
                            eVar2.presentFragment(ol6Var6);
                            ol6Var6.j0(28700);
                            ol6Var6.i0(8200);
                            break;
                        case 24:
                            ol6 ol6Var7 = new ol6();
                            eVar2.presentFragment(ol6Var7);
                            ol6Var7.j0(28700);
                            ol6Var7.i0(4112);
                            break;
                        case 25:
                            ol6 ol6Var8 = new ol6();
                            eVar2.presentFragment(ol6Var8);
                            ol6Var8.i0(360928);
                            break;
                        case 26:
                            ol6 ol6Var9 = new ol6();
                            eVar2.presentFragment(ol6Var9);
                            ol6Var9.j0(360928);
                            ol6Var9.i0(32);
                            break;
                        case 27:
                            ol6 ol6Var10 = new ol6();
                            eVar2.presentFragment(ol6Var10);
                            ol6Var10.j0(360928);
                            ol6Var10.i0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new gu(1));
                            break;
                        default:
                            ol6 ol6Var11 = new ol6();
                            eVar2.presentFragment(ol6Var11);
                            ol6Var11.j0(360928);
                            ol6Var11.i0(128);
                            break;
                    }
                }
            });
        } else {
            m89Var15 = null;
        }
        if (F(currentAccount, 5)) {
            final byte b93 = 8;
            m89Var16 = new m89(808, oo6.L0(2131746542), oo6.L0(2131743680), R.drawable.msg_settings_premium, new Runnable() { // from class: h89
                @Override // java.lang.Runnable
                public final void run() {
                    byte b122 = b93;
                    e eVar2 = eVar;
                    switch (b122) {
                        case 0:
                            w09 w09Var = new w09(eVar2, 0, false);
                            w09Var.B0();
                            eVar2.showDialog(w09Var);
                            break;
                        case 1:
                            w09 w09Var2 = new w09(eVar2, 11, false);
                            w09Var2.B0();
                            eVar2.showDialog(w09Var2);
                            break;
                        case 2:
                            w09 w09Var3 = new w09(eVar2, 1, false);
                            w09Var3.B0();
                            eVar2.showDialog(w09Var3);
                            break;
                        case 3:
                            w09 w09Var4 = new w09(eVar2, 2, false);
                            w09Var4.B0();
                            eVar2.showDialog(w09Var4);
                            break;
                        case 4:
                            w09 w09Var5 = new w09(eVar2, 8, false);
                            w09Var5.B0();
                            eVar2.showDialog(w09Var5);
                            break;
                        case 5:
                            w09 w09Var6 = new w09(eVar2, 3, false);
                            w09Var6.B0();
                            eVar2.showDialog(w09Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            w09 w09Var7 = new w09(eVar2, 4, false);
                            w09Var7.B0();
                            eVar2.showDialog(w09Var7);
                            break;
                        case 8:
                            w09 w09Var8 = new w09(eVar2, 5, false);
                            w09Var8.B0();
                            eVar2.showDialog(w09Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            w09 w09Var9 = new w09(eVar2, 9, false);
                            w09Var9.B0();
                            eVar2.showDialog(w09Var9);
                            break;
                        case 11:
                            w09 w09Var10 = new w09(eVar2, 6, false);
                            w09Var10.B0();
                            eVar2.showDialog(w09Var10);
                            break;
                        case 12:
                            w09 w09Var11 = new w09(eVar2, 7, false);
                            w09Var11.B0();
                            eVar2.showDialog(w09Var11);
                            break;
                        case 13:
                            w09 w09Var12 = new w09(eVar2, 10, false);
                            w09Var12.B0();
                            eVar2.showDialog(w09Var12);
                            break;
                        case 14:
                            w09 w09Var13 = new w09(eVar2, 12, false);
                            w09Var13.B0();
                            eVar2.showDialog(w09Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new ol6());
                            break;
                        case 16:
                            ol6 ol6Var = new ol6();
                            eVar2.presentFragment(ol6Var);
                            ol6Var.i0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new gu(0));
                            break;
                        case 18:
                            ol6 ol6Var2 = new ol6();
                            eVar2.presentFragment(ol6Var2);
                            ol6Var2.j0(3);
                            ol6Var2.i0(1);
                            break;
                        case 19:
                            ol6 ol6Var3 = new ol6();
                            eVar2.presentFragment(ol6Var3);
                            ol6Var3.j0(3);
                            ol6Var3.i0(2);
                            break;
                        case 20:
                            ol6 ol6Var4 = new ol6();
                            eVar2.presentFragment(ol6Var4);
                            ol6Var4.i0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            ol6 ol6Var5 = new ol6();
                            eVar2.presentFragment(ol6Var5);
                            ol6Var5.j0(28700);
                            ol6Var5.i0(16388);
                            break;
                        case 23:
                            ol6 ol6Var6 = new ol6();
                            eVar2.presentFragment(ol6Var6);
                            ol6Var6.j0(28700);
                            ol6Var6.i0(8200);
                            break;
                        case 24:
                            ol6 ol6Var7 = new ol6();
                            eVar2.presentFragment(ol6Var7);
                            ol6Var7.j0(28700);
                            ol6Var7.i0(4112);
                            break;
                        case 25:
                            ol6 ol6Var8 = new ol6();
                            eVar2.presentFragment(ol6Var8);
                            ol6Var8.i0(360928);
                            break;
                        case 26:
                            ol6 ol6Var9 = new ol6();
                            eVar2.presentFragment(ol6Var9);
                            ol6Var9.j0(360928);
                            ol6Var9.i0(32);
                            break;
                        case 27:
                            ol6 ol6Var10 = new ol6();
                            eVar2.presentFragment(ol6Var10);
                            ol6Var10.j0(360928);
                            ol6Var10.i0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new gu(1));
                            break;
                        default:
                            ol6 ol6Var11 = new ol6();
                            eVar2.presentFragment(ol6Var11);
                            ol6Var11.j0(360928);
                            ol6Var11.i0(128);
                            break;
                    }
                }
            });
        } else {
            m89Var16 = null;
        }
        if (F(currentAccount, 9)) {
            final byte b94 = 10;
            m89Var17 = new m89(809, oo6.L0(2131746591), oo6.L0(2131743680), R.drawable.msg_settings_premium, new Runnable() { // from class: h89
                @Override // java.lang.Runnable
                public final void run() {
                    byte b122 = b94;
                    e eVar2 = eVar;
                    switch (b122) {
                        case 0:
                            w09 w09Var = new w09(eVar2, 0, false);
                            w09Var.B0();
                            eVar2.showDialog(w09Var);
                            break;
                        case 1:
                            w09 w09Var2 = new w09(eVar2, 11, false);
                            w09Var2.B0();
                            eVar2.showDialog(w09Var2);
                            break;
                        case 2:
                            w09 w09Var3 = new w09(eVar2, 1, false);
                            w09Var3.B0();
                            eVar2.showDialog(w09Var3);
                            break;
                        case 3:
                            w09 w09Var4 = new w09(eVar2, 2, false);
                            w09Var4.B0();
                            eVar2.showDialog(w09Var4);
                            break;
                        case 4:
                            w09 w09Var5 = new w09(eVar2, 8, false);
                            w09Var5.B0();
                            eVar2.showDialog(w09Var5);
                            break;
                        case 5:
                            w09 w09Var6 = new w09(eVar2, 3, false);
                            w09Var6.B0();
                            eVar2.showDialog(w09Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            w09 w09Var7 = new w09(eVar2, 4, false);
                            w09Var7.B0();
                            eVar2.showDialog(w09Var7);
                            break;
                        case 8:
                            w09 w09Var8 = new w09(eVar2, 5, false);
                            w09Var8.B0();
                            eVar2.showDialog(w09Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            w09 w09Var9 = new w09(eVar2, 9, false);
                            w09Var9.B0();
                            eVar2.showDialog(w09Var9);
                            break;
                        case 11:
                            w09 w09Var10 = new w09(eVar2, 6, false);
                            w09Var10.B0();
                            eVar2.showDialog(w09Var10);
                            break;
                        case 12:
                            w09 w09Var11 = new w09(eVar2, 7, false);
                            w09Var11.B0();
                            eVar2.showDialog(w09Var11);
                            break;
                        case 13:
                            w09 w09Var12 = new w09(eVar2, 10, false);
                            w09Var12.B0();
                            eVar2.showDialog(w09Var12);
                            break;
                        case 14:
                            w09 w09Var13 = new w09(eVar2, 12, false);
                            w09Var13.B0();
                            eVar2.showDialog(w09Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new ol6());
                            break;
                        case 16:
                            ol6 ol6Var = new ol6();
                            eVar2.presentFragment(ol6Var);
                            ol6Var.i0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new gu(0));
                            break;
                        case 18:
                            ol6 ol6Var2 = new ol6();
                            eVar2.presentFragment(ol6Var2);
                            ol6Var2.j0(3);
                            ol6Var2.i0(1);
                            break;
                        case 19:
                            ol6 ol6Var3 = new ol6();
                            eVar2.presentFragment(ol6Var3);
                            ol6Var3.j0(3);
                            ol6Var3.i0(2);
                            break;
                        case 20:
                            ol6 ol6Var4 = new ol6();
                            eVar2.presentFragment(ol6Var4);
                            ol6Var4.i0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            ol6 ol6Var5 = new ol6();
                            eVar2.presentFragment(ol6Var5);
                            ol6Var5.j0(28700);
                            ol6Var5.i0(16388);
                            break;
                        case 23:
                            ol6 ol6Var6 = new ol6();
                            eVar2.presentFragment(ol6Var6);
                            ol6Var6.j0(28700);
                            ol6Var6.i0(8200);
                            break;
                        case 24:
                            ol6 ol6Var7 = new ol6();
                            eVar2.presentFragment(ol6Var7);
                            ol6Var7.j0(28700);
                            ol6Var7.i0(4112);
                            break;
                        case 25:
                            ol6 ol6Var8 = new ol6();
                            eVar2.presentFragment(ol6Var8);
                            ol6Var8.i0(360928);
                            break;
                        case 26:
                            ol6 ol6Var9 = new ol6();
                            eVar2.presentFragment(ol6Var9);
                            ol6Var9.j0(360928);
                            ol6Var9.i0(32);
                            break;
                        case 27:
                            ol6 ol6Var10 = new ol6();
                            eVar2.presentFragment(ol6Var10);
                            ol6Var10.j0(360928);
                            ol6Var10.i0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new gu(1));
                            break;
                        default:
                            ol6 ol6Var11 = new ol6();
                            eVar2.presentFragment(ol6Var11);
                            ol6Var11.j0(360928);
                            ol6Var11.i0(128);
                            break;
                    }
                }
            });
        } else {
            m89Var17 = null;
        }
        if (F(currentAccount, 6)) {
            final byte b95 = 11;
            m89Var18 = new m89(810, oo6.L0(2131746553), oo6.L0(2131743680), R.drawable.msg_settings_premium, new Runnable() { // from class: h89
                @Override // java.lang.Runnable
                public final void run() {
                    byte b122 = b95;
                    e eVar2 = eVar;
                    switch (b122) {
                        case 0:
                            w09 w09Var = new w09(eVar2, 0, false);
                            w09Var.B0();
                            eVar2.showDialog(w09Var);
                            break;
                        case 1:
                            w09 w09Var2 = new w09(eVar2, 11, false);
                            w09Var2.B0();
                            eVar2.showDialog(w09Var2);
                            break;
                        case 2:
                            w09 w09Var3 = new w09(eVar2, 1, false);
                            w09Var3.B0();
                            eVar2.showDialog(w09Var3);
                            break;
                        case 3:
                            w09 w09Var4 = new w09(eVar2, 2, false);
                            w09Var4.B0();
                            eVar2.showDialog(w09Var4);
                            break;
                        case 4:
                            w09 w09Var5 = new w09(eVar2, 8, false);
                            w09Var5.B0();
                            eVar2.showDialog(w09Var5);
                            break;
                        case 5:
                            w09 w09Var6 = new w09(eVar2, 3, false);
                            w09Var6.B0();
                            eVar2.showDialog(w09Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            w09 w09Var7 = new w09(eVar2, 4, false);
                            w09Var7.B0();
                            eVar2.showDialog(w09Var7);
                            break;
                        case 8:
                            w09 w09Var8 = new w09(eVar2, 5, false);
                            w09Var8.B0();
                            eVar2.showDialog(w09Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            w09 w09Var9 = new w09(eVar2, 9, false);
                            w09Var9.B0();
                            eVar2.showDialog(w09Var9);
                            break;
                        case 11:
                            w09 w09Var10 = new w09(eVar2, 6, false);
                            w09Var10.B0();
                            eVar2.showDialog(w09Var10);
                            break;
                        case 12:
                            w09 w09Var11 = new w09(eVar2, 7, false);
                            w09Var11.B0();
                            eVar2.showDialog(w09Var11);
                            break;
                        case 13:
                            w09 w09Var12 = new w09(eVar2, 10, false);
                            w09Var12.B0();
                            eVar2.showDialog(w09Var12);
                            break;
                        case 14:
                            w09 w09Var13 = new w09(eVar2, 12, false);
                            w09Var13.B0();
                            eVar2.showDialog(w09Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new ol6());
                            break;
                        case 16:
                            ol6 ol6Var = new ol6();
                            eVar2.presentFragment(ol6Var);
                            ol6Var.i0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new gu(0));
                            break;
                        case 18:
                            ol6 ol6Var2 = new ol6();
                            eVar2.presentFragment(ol6Var2);
                            ol6Var2.j0(3);
                            ol6Var2.i0(1);
                            break;
                        case 19:
                            ol6 ol6Var3 = new ol6();
                            eVar2.presentFragment(ol6Var3);
                            ol6Var3.j0(3);
                            ol6Var3.i0(2);
                            break;
                        case 20:
                            ol6 ol6Var4 = new ol6();
                            eVar2.presentFragment(ol6Var4);
                            ol6Var4.i0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            ol6 ol6Var5 = new ol6();
                            eVar2.presentFragment(ol6Var5);
                            ol6Var5.j0(28700);
                            ol6Var5.i0(16388);
                            break;
                        case 23:
                            ol6 ol6Var6 = new ol6();
                            eVar2.presentFragment(ol6Var6);
                            ol6Var6.j0(28700);
                            ol6Var6.i0(8200);
                            break;
                        case 24:
                            ol6 ol6Var7 = new ol6();
                            eVar2.presentFragment(ol6Var7);
                            ol6Var7.j0(28700);
                            ol6Var7.i0(4112);
                            break;
                        case 25:
                            ol6 ol6Var8 = new ol6();
                            eVar2.presentFragment(ol6Var8);
                            ol6Var8.i0(360928);
                            break;
                        case 26:
                            ol6 ol6Var9 = new ol6();
                            eVar2.presentFragment(ol6Var9);
                            ol6Var9.j0(360928);
                            ol6Var9.i0(32);
                            break;
                        case 27:
                            ol6 ol6Var10 = new ol6();
                            eVar2.presentFragment(ol6Var10);
                            ol6Var10.j0(360928);
                            ol6Var10.i0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new gu(1));
                            break;
                        default:
                            ol6 ol6Var11 = new ol6();
                            eVar2.presentFragment(ol6Var11);
                            ol6Var11.j0(360928);
                            ol6Var11.i0(128);
                            break;
                    }
                }
            });
        } else {
            m89Var18 = null;
        }
        if (F(currentAccount, 7)) {
            final byte b96 = 12;
            m89Var19 = new m89(811, oo6.L0(2131746588), oo6.L0(2131743680), R.drawable.msg_settings_premium, new Runnable() { // from class: h89
                @Override // java.lang.Runnable
                public final void run() {
                    byte b122 = b96;
                    e eVar2 = eVar;
                    switch (b122) {
                        case 0:
                            w09 w09Var = new w09(eVar2, 0, false);
                            w09Var.B0();
                            eVar2.showDialog(w09Var);
                            break;
                        case 1:
                            w09 w09Var2 = new w09(eVar2, 11, false);
                            w09Var2.B0();
                            eVar2.showDialog(w09Var2);
                            break;
                        case 2:
                            w09 w09Var3 = new w09(eVar2, 1, false);
                            w09Var3.B0();
                            eVar2.showDialog(w09Var3);
                            break;
                        case 3:
                            w09 w09Var4 = new w09(eVar2, 2, false);
                            w09Var4.B0();
                            eVar2.showDialog(w09Var4);
                            break;
                        case 4:
                            w09 w09Var5 = new w09(eVar2, 8, false);
                            w09Var5.B0();
                            eVar2.showDialog(w09Var5);
                            break;
                        case 5:
                            w09 w09Var6 = new w09(eVar2, 3, false);
                            w09Var6.B0();
                            eVar2.showDialog(w09Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            w09 w09Var7 = new w09(eVar2, 4, false);
                            w09Var7.B0();
                            eVar2.showDialog(w09Var7);
                            break;
                        case 8:
                            w09 w09Var8 = new w09(eVar2, 5, false);
                            w09Var8.B0();
                            eVar2.showDialog(w09Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            w09 w09Var9 = new w09(eVar2, 9, false);
                            w09Var9.B0();
                            eVar2.showDialog(w09Var9);
                            break;
                        case 11:
                            w09 w09Var10 = new w09(eVar2, 6, false);
                            w09Var10.B0();
                            eVar2.showDialog(w09Var10);
                            break;
                        case 12:
                            w09 w09Var11 = new w09(eVar2, 7, false);
                            w09Var11.B0();
                            eVar2.showDialog(w09Var11);
                            break;
                        case 13:
                            w09 w09Var12 = new w09(eVar2, 10, false);
                            w09Var12.B0();
                            eVar2.showDialog(w09Var12);
                            break;
                        case 14:
                            w09 w09Var13 = new w09(eVar2, 12, false);
                            w09Var13.B0();
                            eVar2.showDialog(w09Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new ol6());
                            break;
                        case 16:
                            ol6 ol6Var = new ol6();
                            eVar2.presentFragment(ol6Var);
                            ol6Var.i0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new gu(0));
                            break;
                        case 18:
                            ol6 ol6Var2 = new ol6();
                            eVar2.presentFragment(ol6Var2);
                            ol6Var2.j0(3);
                            ol6Var2.i0(1);
                            break;
                        case 19:
                            ol6 ol6Var3 = new ol6();
                            eVar2.presentFragment(ol6Var3);
                            ol6Var3.j0(3);
                            ol6Var3.i0(2);
                            break;
                        case 20:
                            ol6 ol6Var4 = new ol6();
                            eVar2.presentFragment(ol6Var4);
                            ol6Var4.i0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            ol6 ol6Var5 = new ol6();
                            eVar2.presentFragment(ol6Var5);
                            ol6Var5.j0(28700);
                            ol6Var5.i0(16388);
                            break;
                        case 23:
                            ol6 ol6Var6 = new ol6();
                            eVar2.presentFragment(ol6Var6);
                            ol6Var6.j0(28700);
                            ol6Var6.i0(8200);
                            break;
                        case 24:
                            ol6 ol6Var7 = new ol6();
                            eVar2.presentFragment(ol6Var7);
                            ol6Var7.j0(28700);
                            ol6Var7.i0(4112);
                            break;
                        case 25:
                            ol6 ol6Var8 = new ol6();
                            eVar2.presentFragment(ol6Var8);
                            ol6Var8.i0(360928);
                            break;
                        case 26:
                            ol6 ol6Var9 = new ol6();
                            eVar2.presentFragment(ol6Var9);
                            ol6Var9.j0(360928);
                            ol6Var9.i0(32);
                            break;
                        case 27:
                            ol6 ol6Var10 = new ol6();
                            eVar2.presentFragment(ol6Var10);
                            ol6Var10.j0(360928);
                            ol6Var10.i0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new gu(1));
                            break;
                        default:
                            ol6 ol6Var11 = new ol6();
                            eVar2.presentFragment(ol6Var11);
                            ol6Var11.j0(360928);
                            ol6Var11.i0(128);
                            break;
                    }
                }
            });
        } else {
            m89Var19 = null;
        }
        if (F(currentAccount, 10)) {
            final byte b97 = 13;
            m89Var20 = new m89(812, oo6.L0(2131746586), oo6.L0(2131743680), R.drawable.msg_settings_premium, new Runnable() { // from class: h89
                @Override // java.lang.Runnable
                public final void run() {
                    byte b122 = b97;
                    e eVar2 = eVar;
                    switch (b122) {
                        case 0:
                            w09 w09Var = new w09(eVar2, 0, false);
                            w09Var.B0();
                            eVar2.showDialog(w09Var);
                            break;
                        case 1:
                            w09 w09Var2 = new w09(eVar2, 11, false);
                            w09Var2.B0();
                            eVar2.showDialog(w09Var2);
                            break;
                        case 2:
                            w09 w09Var3 = new w09(eVar2, 1, false);
                            w09Var3.B0();
                            eVar2.showDialog(w09Var3);
                            break;
                        case 3:
                            w09 w09Var4 = new w09(eVar2, 2, false);
                            w09Var4.B0();
                            eVar2.showDialog(w09Var4);
                            break;
                        case 4:
                            w09 w09Var5 = new w09(eVar2, 8, false);
                            w09Var5.B0();
                            eVar2.showDialog(w09Var5);
                            break;
                        case 5:
                            w09 w09Var6 = new w09(eVar2, 3, false);
                            w09Var6.B0();
                            eVar2.showDialog(w09Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            w09 w09Var7 = new w09(eVar2, 4, false);
                            w09Var7.B0();
                            eVar2.showDialog(w09Var7);
                            break;
                        case 8:
                            w09 w09Var8 = new w09(eVar2, 5, false);
                            w09Var8.B0();
                            eVar2.showDialog(w09Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            w09 w09Var9 = new w09(eVar2, 9, false);
                            w09Var9.B0();
                            eVar2.showDialog(w09Var9);
                            break;
                        case 11:
                            w09 w09Var10 = new w09(eVar2, 6, false);
                            w09Var10.B0();
                            eVar2.showDialog(w09Var10);
                            break;
                        case 12:
                            w09 w09Var11 = new w09(eVar2, 7, false);
                            w09Var11.B0();
                            eVar2.showDialog(w09Var11);
                            break;
                        case 13:
                            w09 w09Var12 = new w09(eVar2, 10, false);
                            w09Var12.B0();
                            eVar2.showDialog(w09Var12);
                            break;
                        case 14:
                            w09 w09Var13 = new w09(eVar2, 12, false);
                            w09Var13.B0();
                            eVar2.showDialog(w09Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new ol6());
                            break;
                        case 16:
                            ol6 ol6Var = new ol6();
                            eVar2.presentFragment(ol6Var);
                            ol6Var.i0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new gu(0));
                            break;
                        case 18:
                            ol6 ol6Var2 = new ol6();
                            eVar2.presentFragment(ol6Var2);
                            ol6Var2.j0(3);
                            ol6Var2.i0(1);
                            break;
                        case 19:
                            ol6 ol6Var3 = new ol6();
                            eVar2.presentFragment(ol6Var3);
                            ol6Var3.j0(3);
                            ol6Var3.i0(2);
                            break;
                        case 20:
                            ol6 ol6Var4 = new ol6();
                            eVar2.presentFragment(ol6Var4);
                            ol6Var4.i0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            ol6 ol6Var5 = new ol6();
                            eVar2.presentFragment(ol6Var5);
                            ol6Var5.j0(28700);
                            ol6Var5.i0(16388);
                            break;
                        case 23:
                            ol6 ol6Var6 = new ol6();
                            eVar2.presentFragment(ol6Var6);
                            ol6Var6.j0(28700);
                            ol6Var6.i0(8200);
                            break;
                        case 24:
                            ol6 ol6Var7 = new ol6();
                            eVar2.presentFragment(ol6Var7);
                            ol6Var7.j0(28700);
                            ol6Var7.i0(4112);
                            break;
                        case 25:
                            ol6 ol6Var8 = new ol6();
                            eVar2.presentFragment(ol6Var8);
                            ol6Var8.i0(360928);
                            break;
                        case 26:
                            ol6 ol6Var9 = new ol6();
                            eVar2.presentFragment(ol6Var9);
                            ol6Var9.j0(360928);
                            ol6Var9.i0(32);
                            break;
                        case 27:
                            ol6 ol6Var10 = new ol6();
                            eVar2.presentFragment(ol6Var10);
                            ol6Var10.j0(360928);
                            ol6Var10.i0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new gu(1));
                            break;
                        default:
                            ol6 ol6Var11 = new ol6();
                            eVar2.presentFragment(ol6Var11);
                            ol6Var11.j0(360928);
                            ol6Var11.i0(128);
                            break;
                    }
                }
            });
        } else {
            m89Var20 = null;
        }
        if (F(currentAccount, 12)) {
            final byte b98 = 14;
            m89Var21 = new m89(813, oo6.L0(2131746570), oo6.L0(2131743680), R.drawable.msg_settings_premium, new Runnable() { // from class: h89
                @Override // java.lang.Runnable
                public final void run() {
                    byte b122 = b98;
                    e eVar2 = eVar;
                    switch (b122) {
                        case 0:
                            w09 w09Var = new w09(eVar2, 0, false);
                            w09Var.B0();
                            eVar2.showDialog(w09Var);
                            break;
                        case 1:
                            w09 w09Var2 = new w09(eVar2, 11, false);
                            w09Var2.B0();
                            eVar2.showDialog(w09Var2);
                            break;
                        case 2:
                            w09 w09Var3 = new w09(eVar2, 1, false);
                            w09Var3.B0();
                            eVar2.showDialog(w09Var3);
                            break;
                        case 3:
                            w09 w09Var4 = new w09(eVar2, 2, false);
                            w09Var4.B0();
                            eVar2.showDialog(w09Var4);
                            break;
                        case 4:
                            w09 w09Var5 = new w09(eVar2, 8, false);
                            w09Var5.B0();
                            eVar2.showDialog(w09Var5);
                            break;
                        case 5:
                            w09 w09Var6 = new w09(eVar2, 3, false);
                            w09Var6.B0();
                            eVar2.showDialog(w09Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            w09 w09Var7 = new w09(eVar2, 4, false);
                            w09Var7.B0();
                            eVar2.showDialog(w09Var7);
                            break;
                        case 8:
                            w09 w09Var8 = new w09(eVar2, 5, false);
                            w09Var8.B0();
                            eVar2.showDialog(w09Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            w09 w09Var9 = new w09(eVar2, 9, false);
                            w09Var9.B0();
                            eVar2.showDialog(w09Var9);
                            break;
                        case 11:
                            w09 w09Var10 = new w09(eVar2, 6, false);
                            w09Var10.B0();
                            eVar2.showDialog(w09Var10);
                            break;
                        case 12:
                            w09 w09Var11 = new w09(eVar2, 7, false);
                            w09Var11.B0();
                            eVar2.showDialog(w09Var11);
                            break;
                        case 13:
                            w09 w09Var12 = new w09(eVar2, 10, false);
                            w09Var12.B0();
                            eVar2.showDialog(w09Var12);
                            break;
                        case 14:
                            w09 w09Var13 = new w09(eVar2, 12, false);
                            w09Var13.B0();
                            eVar2.showDialog(w09Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new ol6());
                            break;
                        case 16:
                            ol6 ol6Var = new ol6();
                            eVar2.presentFragment(ol6Var);
                            ol6Var.i0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new gu(0));
                            break;
                        case 18:
                            ol6 ol6Var2 = new ol6();
                            eVar2.presentFragment(ol6Var2);
                            ol6Var2.j0(3);
                            ol6Var2.i0(1);
                            break;
                        case 19:
                            ol6 ol6Var3 = new ol6();
                            eVar2.presentFragment(ol6Var3);
                            ol6Var3.j0(3);
                            ol6Var3.i0(2);
                            break;
                        case 20:
                            ol6 ol6Var4 = new ol6();
                            eVar2.presentFragment(ol6Var4);
                            ol6Var4.i0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            ol6 ol6Var5 = new ol6();
                            eVar2.presentFragment(ol6Var5);
                            ol6Var5.j0(28700);
                            ol6Var5.i0(16388);
                            break;
                        case 23:
                            ol6 ol6Var6 = new ol6();
                            eVar2.presentFragment(ol6Var6);
                            ol6Var6.j0(28700);
                            ol6Var6.i0(8200);
                            break;
                        case 24:
                            ol6 ol6Var7 = new ol6();
                            eVar2.presentFragment(ol6Var7);
                            ol6Var7.j0(28700);
                            ol6Var7.i0(4112);
                            break;
                        case 25:
                            ol6 ol6Var8 = new ol6();
                            eVar2.presentFragment(ol6Var8);
                            ol6Var8.i0(360928);
                            break;
                        case 26:
                            ol6 ol6Var9 = new ol6();
                            eVar2.presentFragment(ol6Var9);
                            ol6Var9.j0(360928);
                            ol6Var9.i0(32);
                            break;
                        case 27:
                            ol6 ol6Var10 = new ol6();
                            eVar2.presentFragment(ol6Var10);
                            ol6Var10.j0(360928);
                            ol6Var10.i0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new gu(1));
                            break;
                        default:
                            ol6 ol6Var11 = new ol6();
                            eVar2.presentFragment(ol6Var11);
                            ol6Var11.j0(360928);
                            ol6Var11.i0(128);
                            break;
                    }
                }
            });
        } else {
            m89Var21 = null;
        }
        final byte b99 = 15;
        m89 m89Var134 = new m89(900, oo6.L0(2131746632), null, R.drawable.msg2_battery, new Runnable() { // from class: h89
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b99;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        w09 w09Var = new w09(eVar2, 0, false);
                        w09Var.B0();
                        eVar2.showDialog(w09Var);
                        break;
                    case 1:
                        w09 w09Var2 = new w09(eVar2, 11, false);
                        w09Var2.B0();
                        eVar2.showDialog(w09Var2);
                        break;
                    case 2:
                        w09 w09Var3 = new w09(eVar2, 1, false);
                        w09Var3.B0();
                        eVar2.showDialog(w09Var3);
                        break;
                    case 3:
                        w09 w09Var4 = new w09(eVar2, 2, false);
                        w09Var4.B0();
                        eVar2.showDialog(w09Var4);
                        break;
                    case 4:
                        w09 w09Var5 = new w09(eVar2, 8, false);
                        w09Var5.B0();
                        eVar2.showDialog(w09Var5);
                        break;
                    case 5:
                        w09 w09Var6 = new w09(eVar2, 3, false);
                        w09Var6.B0();
                        eVar2.showDialog(w09Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        w09 w09Var7 = new w09(eVar2, 4, false);
                        w09Var7.B0();
                        eVar2.showDialog(w09Var7);
                        break;
                    case 8:
                        w09 w09Var8 = new w09(eVar2, 5, false);
                        w09Var8.B0();
                        eVar2.showDialog(w09Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        w09 w09Var9 = new w09(eVar2, 9, false);
                        w09Var9.B0();
                        eVar2.showDialog(w09Var9);
                        break;
                    case 11:
                        w09 w09Var10 = new w09(eVar2, 6, false);
                        w09Var10.B0();
                        eVar2.showDialog(w09Var10);
                        break;
                    case 12:
                        w09 w09Var11 = new w09(eVar2, 7, false);
                        w09Var11.B0();
                        eVar2.showDialog(w09Var11);
                        break;
                    case 13:
                        w09 w09Var12 = new w09(eVar2, 10, false);
                        w09Var12.B0();
                        eVar2.showDialog(w09Var12);
                        break;
                    case 14:
                        w09 w09Var13 = new w09(eVar2, 12, false);
                        w09Var13.B0();
                        eVar2.showDialog(w09Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new ol6());
                        break;
                    case 16:
                        ol6 ol6Var = new ol6();
                        eVar2.presentFragment(ol6Var);
                        ol6Var.i0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new gu(0));
                        break;
                    case 18:
                        ol6 ol6Var2 = new ol6();
                        eVar2.presentFragment(ol6Var2);
                        ol6Var2.j0(3);
                        ol6Var2.i0(1);
                        break;
                    case 19:
                        ol6 ol6Var3 = new ol6();
                        eVar2.presentFragment(ol6Var3);
                        ol6Var3.j0(3);
                        ol6Var3.i0(2);
                        break;
                    case 20:
                        ol6 ol6Var4 = new ol6();
                        eVar2.presentFragment(ol6Var4);
                        ol6Var4.i0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        ol6 ol6Var5 = new ol6();
                        eVar2.presentFragment(ol6Var5);
                        ol6Var5.j0(28700);
                        ol6Var5.i0(16388);
                        break;
                    case 23:
                        ol6 ol6Var6 = new ol6();
                        eVar2.presentFragment(ol6Var6);
                        ol6Var6.j0(28700);
                        ol6Var6.i0(8200);
                        break;
                    case 24:
                        ol6 ol6Var7 = new ol6();
                        eVar2.presentFragment(ol6Var7);
                        ol6Var7.j0(28700);
                        ol6Var7.i0(4112);
                        break;
                    case 25:
                        ol6 ol6Var8 = new ol6();
                        eVar2.presentFragment(ol6Var8);
                        ol6Var8.i0(360928);
                        break;
                    case 26:
                        ol6 ol6Var9 = new ol6();
                        eVar2.presentFragment(ol6Var9);
                        ol6Var9.j0(360928);
                        ol6Var9.i0(32);
                        break;
                    case 27:
                        ol6 ol6Var10 = new ol6();
                        eVar2.presentFragment(ol6Var10);
                        ol6Var10.j0(360928);
                        ol6Var10.i0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new gu(1));
                        break;
                    default:
                        ol6 ol6Var11 = new ol6();
                        eVar2.presentFragment(ol6Var11);
                        ol6Var11.j0(360928);
                        ol6Var11.i0(128);
                        break;
                }
            }
        });
        m89Var134.h = "tg://settings/power-saving";
        final byte b100 = 16;
        m89 m89Var135 = new m89(901, oo6.L0(2131748489), oo6.L0(2131746632), R.drawable.msg2_battery, new Runnable() { // from class: h89
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b100;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        w09 w09Var = new w09(eVar2, 0, false);
                        w09Var.B0();
                        eVar2.showDialog(w09Var);
                        break;
                    case 1:
                        w09 w09Var2 = new w09(eVar2, 11, false);
                        w09Var2.B0();
                        eVar2.showDialog(w09Var2);
                        break;
                    case 2:
                        w09 w09Var3 = new w09(eVar2, 1, false);
                        w09Var3.B0();
                        eVar2.showDialog(w09Var3);
                        break;
                    case 3:
                        w09 w09Var4 = new w09(eVar2, 2, false);
                        w09Var4.B0();
                        eVar2.showDialog(w09Var4);
                        break;
                    case 4:
                        w09 w09Var5 = new w09(eVar2, 8, false);
                        w09Var5.B0();
                        eVar2.showDialog(w09Var5);
                        break;
                    case 5:
                        w09 w09Var6 = new w09(eVar2, 3, false);
                        w09Var6.B0();
                        eVar2.showDialog(w09Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        w09 w09Var7 = new w09(eVar2, 4, false);
                        w09Var7.B0();
                        eVar2.showDialog(w09Var7);
                        break;
                    case 8:
                        w09 w09Var8 = new w09(eVar2, 5, false);
                        w09Var8.B0();
                        eVar2.showDialog(w09Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        w09 w09Var9 = new w09(eVar2, 9, false);
                        w09Var9.B0();
                        eVar2.showDialog(w09Var9);
                        break;
                    case 11:
                        w09 w09Var10 = new w09(eVar2, 6, false);
                        w09Var10.B0();
                        eVar2.showDialog(w09Var10);
                        break;
                    case 12:
                        w09 w09Var11 = new w09(eVar2, 7, false);
                        w09Var11.B0();
                        eVar2.showDialog(w09Var11);
                        break;
                    case 13:
                        w09 w09Var12 = new w09(eVar2, 10, false);
                        w09Var12.B0();
                        eVar2.showDialog(w09Var12);
                        break;
                    case 14:
                        w09 w09Var13 = new w09(eVar2, 12, false);
                        w09Var13.B0();
                        eVar2.showDialog(w09Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new ol6());
                        break;
                    case 16:
                        ol6 ol6Var = new ol6();
                        eVar2.presentFragment(ol6Var);
                        ol6Var.i0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new gu(0));
                        break;
                    case 18:
                        ol6 ol6Var2 = new ol6();
                        eVar2.presentFragment(ol6Var2);
                        ol6Var2.j0(3);
                        ol6Var2.i0(1);
                        break;
                    case 19:
                        ol6 ol6Var3 = new ol6();
                        eVar2.presentFragment(ol6Var3);
                        ol6Var3.j0(3);
                        ol6Var3.i0(2);
                        break;
                    case 20:
                        ol6 ol6Var4 = new ol6();
                        eVar2.presentFragment(ol6Var4);
                        ol6Var4.i0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        ol6 ol6Var5 = new ol6();
                        eVar2.presentFragment(ol6Var5);
                        ol6Var5.j0(28700);
                        ol6Var5.i0(16388);
                        break;
                    case 23:
                        ol6 ol6Var6 = new ol6();
                        eVar2.presentFragment(ol6Var6);
                        ol6Var6.j0(28700);
                        ol6Var6.i0(8200);
                        break;
                    case 24:
                        ol6 ol6Var7 = new ol6();
                        eVar2.presentFragment(ol6Var7);
                        ol6Var7.j0(28700);
                        ol6Var7.i0(4112);
                        break;
                    case 25:
                        ol6 ol6Var8 = new ol6();
                        eVar2.presentFragment(ol6Var8);
                        ol6Var8.i0(360928);
                        break;
                    case 26:
                        ol6 ol6Var9 = new ol6();
                        eVar2.presentFragment(ol6Var9);
                        ol6Var9.j0(360928);
                        ol6Var9.i0(32);
                        break;
                    case 27:
                        ol6 ol6Var10 = new ol6();
                        eVar2.presentFragment(ol6Var10);
                        ol6Var10.j0(360928);
                        ol6Var10.i0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new gu(1));
                        break;
                    default:
                        ol6 ol6Var11 = new ol6();
                        eVar2.presentFragment(ol6Var11);
                        ol6Var11.j0(360928);
                        ol6Var11.i0(128);
                        break;
                }
            }
        });
        m89Var135.h = "tg://settings/power-saving/stickers";
        final byte b101 = 18;
        m89 m89Var136 = new m89(902, oo6.L0(2131748501), null, oo6.L0(2131746632), oo6.L0(2131748489), R.drawable.msg2_battery, new Runnable() { // from class: h89
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b101;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        w09 w09Var = new w09(eVar2, 0, false);
                        w09Var.B0();
                        eVar2.showDialog(w09Var);
                        break;
                    case 1:
                        w09 w09Var2 = new w09(eVar2, 11, false);
                        w09Var2.B0();
                        eVar2.showDialog(w09Var2);
                        break;
                    case 2:
                        w09 w09Var3 = new w09(eVar2, 1, false);
                        w09Var3.B0();
                        eVar2.showDialog(w09Var3);
                        break;
                    case 3:
                        w09 w09Var4 = new w09(eVar2, 2, false);
                        w09Var4.B0();
                        eVar2.showDialog(w09Var4);
                        break;
                    case 4:
                        w09 w09Var5 = new w09(eVar2, 8, false);
                        w09Var5.B0();
                        eVar2.showDialog(w09Var5);
                        break;
                    case 5:
                        w09 w09Var6 = new w09(eVar2, 3, false);
                        w09Var6.B0();
                        eVar2.showDialog(w09Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        w09 w09Var7 = new w09(eVar2, 4, false);
                        w09Var7.B0();
                        eVar2.showDialog(w09Var7);
                        break;
                    case 8:
                        w09 w09Var8 = new w09(eVar2, 5, false);
                        w09Var8.B0();
                        eVar2.showDialog(w09Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        w09 w09Var9 = new w09(eVar2, 9, false);
                        w09Var9.B0();
                        eVar2.showDialog(w09Var9);
                        break;
                    case 11:
                        w09 w09Var10 = new w09(eVar2, 6, false);
                        w09Var10.B0();
                        eVar2.showDialog(w09Var10);
                        break;
                    case 12:
                        w09 w09Var11 = new w09(eVar2, 7, false);
                        w09Var11.B0();
                        eVar2.showDialog(w09Var11);
                        break;
                    case 13:
                        w09 w09Var12 = new w09(eVar2, 10, false);
                        w09Var12.B0();
                        eVar2.showDialog(w09Var12);
                        break;
                    case 14:
                        w09 w09Var13 = new w09(eVar2, 12, false);
                        w09Var13.B0();
                        eVar2.showDialog(w09Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new ol6());
                        break;
                    case 16:
                        ol6 ol6Var = new ol6();
                        eVar2.presentFragment(ol6Var);
                        ol6Var.i0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new gu(0));
                        break;
                    case 18:
                        ol6 ol6Var2 = new ol6();
                        eVar2.presentFragment(ol6Var2);
                        ol6Var2.j0(3);
                        ol6Var2.i0(1);
                        break;
                    case 19:
                        ol6 ol6Var3 = new ol6();
                        eVar2.presentFragment(ol6Var3);
                        ol6Var3.j0(3);
                        ol6Var3.i0(2);
                        break;
                    case 20:
                        ol6 ol6Var4 = new ol6();
                        eVar2.presentFragment(ol6Var4);
                        ol6Var4.i0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        ol6 ol6Var5 = new ol6();
                        eVar2.presentFragment(ol6Var5);
                        ol6Var5.j0(28700);
                        ol6Var5.i0(16388);
                        break;
                    case 23:
                        ol6 ol6Var6 = new ol6();
                        eVar2.presentFragment(ol6Var6);
                        ol6Var6.j0(28700);
                        ol6Var6.i0(8200);
                        break;
                    case 24:
                        ol6 ol6Var7 = new ol6();
                        eVar2.presentFragment(ol6Var7);
                        ol6Var7.j0(28700);
                        ol6Var7.i0(4112);
                        break;
                    case 25:
                        ol6 ol6Var8 = new ol6();
                        eVar2.presentFragment(ol6Var8);
                        ol6Var8.i0(360928);
                        break;
                    case 26:
                        ol6 ol6Var9 = new ol6();
                        eVar2.presentFragment(ol6Var9);
                        ol6Var9.j0(360928);
                        ol6Var9.i0(32);
                        break;
                    case 27:
                        ol6 ol6Var10 = new ol6();
                        eVar2.presentFragment(ol6Var10);
                        ol6Var10.j0(360928);
                        ol6Var10.i0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new gu(1));
                        break;
                    default:
                        ol6 ol6Var11 = new ol6();
                        eVar2.presentFragment(ol6Var11);
                        ol6Var11.j0(360928);
                        ol6Var11.i0(128);
                        break;
                }
            }
        });
        final byte b102 = 19;
        m89 m89Var137 = new m89(903, oo6.L0(2131748503), null, oo6.L0(2131746632), oo6.L0(2131748489), R.drawable.msg2_battery, new Runnable() { // from class: h89
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b102;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        w09 w09Var = new w09(eVar2, 0, false);
                        w09Var.B0();
                        eVar2.showDialog(w09Var);
                        break;
                    case 1:
                        w09 w09Var2 = new w09(eVar2, 11, false);
                        w09Var2.B0();
                        eVar2.showDialog(w09Var2);
                        break;
                    case 2:
                        w09 w09Var3 = new w09(eVar2, 1, false);
                        w09Var3.B0();
                        eVar2.showDialog(w09Var3);
                        break;
                    case 3:
                        w09 w09Var4 = new w09(eVar2, 2, false);
                        w09Var4.B0();
                        eVar2.showDialog(w09Var4);
                        break;
                    case 4:
                        w09 w09Var5 = new w09(eVar2, 8, false);
                        w09Var5.B0();
                        eVar2.showDialog(w09Var5);
                        break;
                    case 5:
                        w09 w09Var6 = new w09(eVar2, 3, false);
                        w09Var6.B0();
                        eVar2.showDialog(w09Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        w09 w09Var7 = new w09(eVar2, 4, false);
                        w09Var7.B0();
                        eVar2.showDialog(w09Var7);
                        break;
                    case 8:
                        w09 w09Var8 = new w09(eVar2, 5, false);
                        w09Var8.B0();
                        eVar2.showDialog(w09Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        w09 w09Var9 = new w09(eVar2, 9, false);
                        w09Var9.B0();
                        eVar2.showDialog(w09Var9);
                        break;
                    case 11:
                        w09 w09Var10 = new w09(eVar2, 6, false);
                        w09Var10.B0();
                        eVar2.showDialog(w09Var10);
                        break;
                    case 12:
                        w09 w09Var11 = new w09(eVar2, 7, false);
                        w09Var11.B0();
                        eVar2.showDialog(w09Var11);
                        break;
                    case 13:
                        w09 w09Var12 = new w09(eVar2, 10, false);
                        w09Var12.B0();
                        eVar2.showDialog(w09Var12);
                        break;
                    case 14:
                        w09 w09Var13 = new w09(eVar2, 12, false);
                        w09Var13.B0();
                        eVar2.showDialog(w09Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new ol6());
                        break;
                    case 16:
                        ol6 ol6Var = new ol6();
                        eVar2.presentFragment(ol6Var);
                        ol6Var.i0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new gu(0));
                        break;
                    case 18:
                        ol6 ol6Var2 = new ol6();
                        eVar2.presentFragment(ol6Var2);
                        ol6Var2.j0(3);
                        ol6Var2.i0(1);
                        break;
                    case 19:
                        ol6 ol6Var3 = new ol6();
                        eVar2.presentFragment(ol6Var3);
                        ol6Var3.j0(3);
                        ol6Var3.i0(2);
                        break;
                    case 20:
                        ol6 ol6Var4 = new ol6();
                        eVar2.presentFragment(ol6Var4);
                        ol6Var4.i0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        ol6 ol6Var5 = new ol6();
                        eVar2.presentFragment(ol6Var5);
                        ol6Var5.j0(28700);
                        ol6Var5.i0(16388);
                        break;
                    case 23:
                        ol6 ol6Var6 = new ol6();
                        eVar2.presentFragment(ol6Var6);
                        ol6Var6.j0(28700);
                        ol6Var6.i0(8200);
                        break;
                    case 24:
                        ol6 ol6Var7 = new ol6();
                        eVar2.presentFragment(ol6Var7);
                        ol6Var7.j0(28700);
                        ol6Var7.i0(4112);
                        break;
                    case 25:
                        ol6 ol6Var8 = new ol6();
                        eVar2.presentFragment(ol6Var8);
                        ol6Var8.i0(360928);
                        break;
                    case 26:
                        ol6 ol6Var9 = new ol6();
                        eVar2.presentFragment(ol6Var9);
                        ol6Var9.j0(360928);
                        ol6Var9.i0(32);
                        break;
                    case 27:
                        ol6 ol6Var10 = new ol6();
                        eVar2.presentFragment(ol6Var10);
                        ol6Var10.j0(360928);
                        ol6Var10.i0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new gu(1));
                        break;
                    default:
                        ol6 ol6Var11 = new ol6();
                        eVar2.presentFragment(ol6Var11);
                        ol6Var11.j0(360928);
                        ol6Var11.i0(128);
                        break;
                }
            }
        });
        final byte b103 = 20;
        m89 m89Var138 = new m89(904, oo6.L0(2131748494), oo6.L0(2131746632), R.drawable.msg2_battery, new Runnable() { // from class: h89
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b103;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        w09 w09Var = new w09(eVar2, 0, false);
                        w09Var.B0();
                        eVar2.showDialog(w09Var);
                        break;
                    case 1:
                        w09 w09Var2 = new w09(eVar2, 11, false);
                        w09Var2.B0();
                        eVar2.showDialog(w09Var2);
                        break;
                    case 2:
                        w09 w09Var3 = new w09(eVar2, 1, false);
                        w09Var3.B0();
                        eVar2.showDialog(w09Var3);
                        break;
                    case 3:
                        w09 w09Var4 = new w09(eVar2, 2, false);
                        w09Var4.B0();
                        eVar2.showDialog(w09Var4);
                        break;
                    case 4:
                        w09 w09Var5 = new w09(eVar2, 8, false);
                        w09Var5.B0();
                        eVar2.showDialog(w09Var5);
                        break;
                    case 5:
                        w09 w09Var6 = new w09(eVar2, 3, false);
                        w09Var6.B0();
                        eVar2.showDialog(w09Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        w09 w09Var7 = new w09(eVar2, 4, false);
                        w09Var7.B0();
                        eVar2.showDialog(w09Var7);
                        break;
                    case 8:
                        w09 w09Var8 = new w09(eVar2, 5, false);
                        w09Var8.B0();
                        eVar2.showDialog(w09Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        w09 w09Var9 = new w09(eVar2, 9, false);
                        w09Var9.B0();
                        eVar2.showDialog(w09Var9);
                        break;
                    case 11:
                        w09 w09Var10 = new w09(eVar2, 6, false);
                        w09Var10.B0();
                        eVar2.showDialog(w09Var10);
                        break;
                    case 12:
                        w09 w09Var11 = new w09(eVar2, 7, false);
                        w09Var11.B0();
                        eVar2.showDialog(w09Var11);
                        break;
                    case 13:
                        w09 w09Var12 = new w09(eVar2, 10, false);
                        w09Var12.B0();
                        eVar2.showDialog(w09Var12);
                        break;
                    case 14:
                        w09 w09Var13 = new w09(eVar2, 12, false);
                        w09Var13.B0();
                        eVar2.showDialog(w09Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new ol6());
                        break;
                    case 16:
                        ol6 ol6Var = new ol6();
                        eVar2.presentFragment(ol6Var);
                        ol6Var.i0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new gu(0));
                        break;
                    case 18:
                        ol6 ol6Var2 = new ol6();
                        eVar2.presentFragment(ol6Var2);
                        ol6Var2.j0(3);
                        ol6Var2.i0(1);
                        break;
                    case 19:
                        ol6 ol6Var3 = new ol6();
                        eVar2.presentFragment(ol6Var3);
                        ol6Var3.j0(3);
                        ol6Var3.i0(2);
                        break;
                    case 20:
                        ol6 ol6Var4 = new ol6();
                        eVar2.presentFragment(ol6Var4);
                        ol6Var4.i0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        ol6 ol6Var5 = new ol6();
                        eVar2.presentFragment(ol6Var5);
                        ol6Var5.j0(28700);
                        ol6Var5.i0(16388);
                        break;
                    case 23:
                        ol6 ol6Var6 = new ol6();
                        eVar2.presentFragment(ol6Var6);
                        ol6Var6.j0(28700);
                        ol6Var6.i0(8200);
                        break;
                    case 24:
                        ol6 ol6Var7 = new ol6();
                        eVar2.presentFragment(ol6Var7);
                        ol6Var7.j0(28700);
                        ol6Var7.i0(4112);
                        break;
                    case 25:
                        ol6 ol6Var8 = new ol6();
                        eVar2.presentFragment(ol6Var8);
                        ol6Var8.i0(360928);
                        break;
                    case 26:
                        ol6 ol6Var9 = new ol6();
                        eVar2.presentFragment(ol6Var9);
                        ol6Var9.j0(360928);
                        ol6Var9.i0(32);
                        break;
                    case 27:
                        ol6 ol6Var10 = new ol6();
                        eVar2.presentFragment(ol6Var10);
                        ol6Var10.j0(360928);
                        ol6Var10.i0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new gu(1));
                        break;
                    default:
                        ol6 ol6Var11 = new ol6();
                        eVar2.presentFragment(ol6Var11);
                        ol6Var11.j0(360928);
                        ol6Var11.i0(128);
                        break;
                }
            }
        });
        m89Var138.h = "tg://settings/power-saving/emoji";
        final byte b104 = 22;
        m89 m89Var139 = new m89(905, oo6.L0(2131748501), null, oo6.L0(2131746632), oo6.L0(2131748494), R.drawable.msg2_battery, new Runnable() { // from class: h89
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b104;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        w09 w09Var = new w09(eVar2, 0, false);
                        w09Var.B0();
                        eVar2.showDialog(w09Var);
                        break;
                    case 1:
                        w09 w09Var2 = new w09(eVar2, 11, false);
                        w09Var2.B0();
                        eVar2.showDialog(w09Var2);
                        break;
                    case 2:
                        w09 w09Var3 = new w09(eVar2, 1, false);
                        w09Var3.B0();
                        eVar2.showDialog(w09Var3);
                        break;
                    case 3:
                        w09 w09Var4 = new w09(eVar2, 2, false);
                        w09Var4.B0();
                        eVar2.showDialog(w09Var4);
                        break;
                    case 4:
                        w09 w09Var5 = new w09(eVar2, 8, false);
                        w09Var5.B0();
                        eVar2.showDialog(w09Var5);
                        break;
                    case 5:
                        w09 w09Var6 = new w09(eVar2, 3, false);
                        w09Var6.B0();
                        eVar2.showDialog(w09Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        w09 w09Var7 = new w09(eVar2, 4, false);
                        w09Var7.B0();
                        eVar2.showDialog(w09Var7);
                        break;
                    case 8:
                        w09 w09Var8 = new w09(eVar2, 5, false);
                        w09Var8.B0();
                        eVar2.showDialog(w09Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        w09 w09Var9 = new w09(eVar2, 9, false);
                        w09Var9.B0();
                        eVar2.showDialog(w09Var9);
                        break;
                    case 11:
                        w09 w09Var10 = new w09(eVar2, 6, false);
                        w09Var10.B0();
                        eVar2.showDialog(w09Var10);
                        break;
                    case 12:
                        w09 w09Var11 = new w09(eVar2, 7, false);
                        w09Var11.B0();
                        eVar2.showDialog(w09Var11);
                        break;
                    case 13:
                        w09 w09Var12 = new w09(eVar2, 10, false);
                        w09Var12.B0();
                        eVar2.showDialog(w09Var12);
                        break;
                    case 14:
                        w09 w09Var13 = new w09(eVar2, 12, false);
                        w09Var13.B0();
                        eVar2.showDialog(w09Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new ol6());
                        break;
                    case 16:
                        ol6 ol6Var = new ol6();
                        eVar2.presentFragment(ol6Var);
                        ol6Var.i0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new gu(0));
                        break;
                    case 18:
                        ol6 ol6Var2 = new ol6();
                        eVar2.presentFragment(ol6Var2);
                        ol6Var2.j0(3);
                        ol6Var2.i0(1);
                        break;
                    case 19:
                        ol6 ol6Var3 = new ol6();
                        eVar2.presentFragment(ol6Var3);
                        ol6Var3.j0(3);
                        ol6Var3.i0(2);
                        break;
                    case 20:
                        ol6 ol6Var4 = new ol6();
                        eVar2.presentFragment(ol6Var4);
                        ol6Var4.i0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        ol6 ol6Var5 = new ol6();
                        eVar2.presentFragment(ol6Var5);
                        ol6Var5.j0(28700);
                        ol6Var5.i0(16388);
                        break;
                    case 23:
                        ol6 ol6Var6 = new ol6();
                        eVar2.presentFragment(ol6Var6);
                        ol6Var6.j0(28700);
                        ol6Var6.i0(8200);
                        break;
                    case 24:
                        ol6 ol6Var7 = new ol6();
                        eVar2.presentFragment(ol6Var7);
                        ol6Var7.j0(28700);
                        ol6Var7.i0(4112);
                        break;
                    case 25:
                        ol6 ol6Var8 = new ol6();
                        eVar2.presentFragment(ol6Var8);
                        ol6Var8.i0(360928);
                        break;
                    case 26:
                        ol6 ol6Var9 = new ol6();
                        eVar2.presentFragment(ol6Var9);
                        ol6Var9.j0(360928);
                        ol6Var9.i0(32);
                        break;
                    case 27:
                        ol6 ol6Var10 = new ol6();
                        eVar2.presentFragment(ol6Var10);
                        ol6Var10.j0(360928);
                        ol6Var10.i0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new gu(1));
                        break;
                    default:
                        ol6 ol6Var11 = new ol6();
                        eVar2.presentFragment(ol6Var11);
                        ol6Var11.j0(360928);
                        ol6Var11.i0(128);
                        break;
                }
            }
        });
        final byte b105 = 23;
        m89 m89Var140 = new m89(906, oo6.L0(2131748500), null, oo6.L0(2131746632), oo6.L0(2131748494), R.drawable.msg2_battery, new Runnable() { // from class: h89
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b105;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        w09 w09Var = new w09(eVar2, 0, false);
                        w09Var.B0();
                        eVar2.showDialog(w09Var);
                        break;
                    case 1:
                        w09 w09Var2 = new w09(eVar2, 11, false);
                        w09Var2.B0();
                        eVar2.showDialog(w09Var2);
                        break;
                    case 2:
                        w09 w09Var3 = new w09(eVar2, 1, false);
                        w09Var3.B0();
                        eVar2.showDialog(w09Var3);
                        break;
                    case 3:
                        w09 w09Var4 = new w09(eVar2, 2, false);
                        w09Var4.B0();
                        eVar2.showDialog(w09Var4);
                        break;
                    case 4:
                        w09 w09Var5 = new w09(eVar2, 8, false);
                        w09Var5.B0();
                        eVar2.showDialog(w09Var5);
                        break;
                    case 5:
                        w09 w09Var6 = new w09(eVar2, 3, false);
                        w09Var6.B0();
                        eVar2.showDialog(w09Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        w09 w09Var7 = new w09(eVar2, 4, false);
                        w09Var7.B0();
                        eVar2.showDialog(w09Var7);
                        break;
                    case 8:
                        w09 w09Var8 = new w09(eVar2, 5, false);
                        w09Var8.B0();
                        eVar2.showDialog(w09Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        w09 w09Var9 = new w09(eVar2, 9, false);
                        w09Var9.B0();
                        eVar2.showDialog(w09Var9);
                        break;
                    case 11:
                        w09 w09Var10 = new w09(eVar2, 6, false);
                        w09Var10.B0();
                        eVar2.showDialog(w09Var10);
                        break;
                    case 12:
                        w09 w09Var11 = new w09(eVar2, 7, false);
                        w09Var11.B0();
                        eVar2.showDialog(w09Var11);
                        break;
                    case 13:
                        w09 w09Var12 = new w09(eVar2, 10, false);
                        w09Var12.B0();
                        eVar2.showDialog(w09Var12);
                        break;
                    case 14:
                        w09 w09Var13 = new w09(eVar2, 12, false);
                        w09Var13.B0();
                        eVar2.showDialog(w09Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new ol6());
                        break;
                    case 16:
                        ol6 ol6Var = new ol6();
                        eVar2.presentFragment(ol6Var);
                        ol6Var.i0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new gu(0));
                        break;
                    case 18:
                        ol6 ol6Var2 = new ol6();
                        eVar2.presentFragment(ol6Var2);
                        ol6Var2.j0(3);
                        ol6Var2.i0(1);
                        break;
                    case 19:
                        ol6 ol6Var3 = new ol6();
                        eVar2.presentFragment(ol6Var3);
                        ol6Var3.j0(3);
                        ol6Var3.i0(2);
                        break;
                    case 20:
                        ol6 ol6Var4 = new ol6();
                        eVar2.presentFragment(ol6Var4);
                        ol6Var4.i0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        ol6 ol6Var5 = new ol6();
                        eVar2.presentFragment(ol6Var5);
                        ol6Var5.j0(28700);
                        ol6Var5.i0(16388);
                        break;
                    case 23:
                        ol6 ol6Var6 = new ol6();
                        eVar2.presentFragment(ol6Var6);
                        ol6Var6.j0(28700);
                        ol6Var6.i0(8200);
                        break;
                    case 24:
                        ol6 ol6Var7 = new ol6();
                        eVar2.presentFragment(ol6Var7);
                        ol6Var7.j0(28700);
                        ol6Var7.i0(4112);
                        break;
                    case 25:
                        ol6 ol6Var8 = new ol6();
                        eVar2.presentFragment(ol6Var8);
                        ol6Var8.i0(360928);
                        break;
                    case 26:
                        ol6 ol6Var9 = new ol6();
                        eVar2.presentFragment(ol6Var9);
                        ol6Var9.j0(360928);
                        ol6Var9.i0(32);
                        break;
                    case 27:
                        ol6 ol6Var10 = new ol6();
                        eVar2.presentFragment(ol6Var10);
                        ol6Var10.j0(360928);
                        ol6Var10.i0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new gu(1));
                        break;
                    default:
                        ol6 ol6Var11 = new ol6();
                        eVar2.presentFragment(ol6Var11);
                        ol6Var11.j0(360928);
                        ol6Var11.i0(128);
                        break;
                }
            }
        });
        final byte b106 = 24;
        m89 m89Var141 = new m89(907, oo6.L0(2131748503), null, oo6.L0(2131746632), oo6.L0(2131748494), R.drawable.msg2_battery, new Runnable() { // from class: h89
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b106;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        w09 w09Var = new w09(eVar2, 0, false);
                        w09Var.B0();
                        eVar2.showDialog(w09Var);
                        break;
                    case 1:
                        w09 w09Var2 = new w09(eVar2, 11, false);
                        w09Var2.B0();
                        eVar2.showDialog(w09Var2);
                        break;
                    case 2:
                        w09 w09Var3 = new w09(eVar2, 1, false);
                        w09Var3.B0();
                        eVar2.showDialog(w09Var3);
                        break;
                    case 3:
                        w09 w09Var4 = new w09(eVar2, 2, false);
                        w09Var4.B0();
                        eVar2.showDialog(w09Var4);
                        break;
                    case 4:
                        w09 w09Var5 = new w09(eVar2, 8, false);
                        w09Var5.B0();
                        eVar2.showDialog(w09Var5);
                        break;
                    case 5:
                        w09 w09Var6 = new w09(eVar2, 3, false);
                        w09Var6.B0();
                        eVar2.showDialog(w09Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        w09 w09Var7 = new w09(eVar2, 4, false);
                        w09Var7.B0();
                        eVar2.showDialog(w09Var7);
                        break;
                    case 8:
                        w09 w09Var8 = new w09(eVar2, 5, false);
                        w09Var8.B0();
                        eVar2.showDialog(w09Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        w09 w09Var9 = new w09(eVar2, 9, false);
                        w09Var9.B0();
                        eVar2.showDialog(w09Var9);
                        break;
                    case 11:
                        w09 w09Var10 = new w09(eVar2, 6, false);
                        w09Var10.B0();
                        eVar2.showDialog(w09Var10);
                        break;
                    case 12:
                        w09 w09Var11 = new w09(eVar2, 7, false);
                        w09Var11.B0();
                        eVar2.showDialog(w09Var11);
                        break;
                    case 13:
                        w09 w09Var12 = new w09(eVar2, 10, false);
                        w09Var12.B0();
                        eVar2.showDialog(w09Var12);
                        break;
                    case 14:
                        w09 w09Var13 = new w09(eVar2, 12, false);
                        w09Var13.B0();
                        eVar2.showDialog(w09Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new ol6());
                        break;
                    case 16:
                        ol6 ol6Var = new ol6();
                        eVar2.presentFragment(ol6Var);
                        ol6Var.i0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new gu(0));
                        break;
                    case 18:
                        ol6 ol6Var2 = new ol6();
                        eVar2.presentFragment(ol6Var2);
                        ol6Var2.j0(3);
                        ol6Var2.i0(1);
                        break;
                    case 19:
                        ol6 ol6Var3 = new ol6();
                        eVar2.presentFragment(ol6Var3);
                        ol6Var3.j0(3);
                        ol6Var3.i0(2);
                        break;
                    case 20:
                        ol6 ol6Var4 = new ol6();
                        eVar2.presentFragment(ol6Var4);
                        ol6Var4.i0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        ol6 ol6Var5 = new ol6();
                        eVar2.presentFragment(ol6Var5);
                        ol6Var5.j0(28700);
                        ol6Var5.i0(16388);
                        break;
                    case 23:
                        ol6 ol6Var6 = new ol6();
                        eVar2.presentFragment(ol6Var6);
                        ol6Var6.j0(28700);
                        ol6Var6.i0(8200);
                        break;
                    case 24:
                        ol6 ol6Var7 = new ol6();
                        eVar2.presentFragment(ol6Var7);
                        ol6Var7.j0(28700);
                        ol6Var7.i0(4112);
                        break;
                    case 25:
                        ol6 ol6Var8 = new ol6();
                        eVar2.presentFragment(ol6Var8);
                        ol6Var8.i0(360928);
                        break;
                    case 26:
                        ol6 ol6Var9 = new ol6();
                        eVar2.presentFragment(ol6Var9);
                        ol6Var9.j0(360928);
                        ol6Var9.i0(32);
                        break;
                    case 27:
                        ol6 ol6Var10 = new ol6();
                        eVar2.presentFragment(ol6Var10);
                        ol6Var10.j0(360928);
                        ol6Var10.i0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new gu(1));
                        break;
                    default:
                        ol6 ol6Var11 = new ol6();
                        eVar2.presentFragment(ol6Var11);
                        ol6Var11.j0(360928);
                        ol6Var11.i0(128);
                        break;
                }
            }
        });
        final byte b107 = 25;
        m89 m89Var142 = new m89(908, oo6.L0(2131748495), oo6.L0(2131746632), R.drawable.msg2_battery, new Runnable() { // from class: h89
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b107;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        w09 w09Var = new w09(eVar2, 0, false);
                        w09Var.B0();
                        eVar2.showDialog(w09Var);
                        break;
                    case 1:
                        w09 w09Var2 = new w09(eVar2, 11, false);
                        w09Var2.B0();
                        eVar2.showDialog(w09Var2);
                        break;
                    case 2:
                        w09 w09Var3 = new w09(eVar2, 1, false);
                        w09Var3.B0();
                        eVar2.showDialog(w09Var3);
                        break;
                    case 3:
                        w09 w09Var4 = new w09(eVar2, 2, false);
                        w09Var4.B0();
                        eVar2.showDialog(w09Var4);
                        break;
                    case 4:
                        w09 w09Var5 = new w09(eVar2, 8, false);
                        w09Var5.B0();
                        eVar2.showDialog(w09Var5);
                        break;
                    case 5:
                        w09 w09Var6 = new w09(eVar2, 3, false);
                        w09Var6.B0();
                        eVar2.showDialog(w09Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        w09 w09Var7 = new w09(eVar2, 4, false);
                        w09Var7.B0();
                        eVar2.showDialog(w09Var7);
                        break;
                    case 8:
                        w09 w09Var8 = new w09(eVar2, 5, false);
                        w09Var8.B0();
                        eVar2.showDialog(w09Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        w09 w09Var9 = new w09(eVar2, 9, false);
                        w09Var9.B0();
                        eVar2.showDialog(w09Var9);
                        break;
                    case 11:
                        w09 w09Var10 = new w09(eVar2, 6, false);
                        w09Var10.B0();
                        eVar2.showDialog(w09Var10);
                        break;
                    case 12:
                        w09 w09Var11 = new w09(eVar2, 7, false);
                        w09Var11.B0();
                        eVar2.showDialog(w09Var11);
                        break;
                    case 13:
                        w09 w09Var12 = new w09(eVar2, 10, false);
                        w09Var12.B0();
                        eVar2.showDialog(w09Var12);
                        break;
                    case 14:
                        w09 w09Var13 = new w09(eVar2, 12, false);
                        w09Var13.B0();
                        eVar2.showDialog(w09Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new ol6());
                        break;
                    case 16:
                        ol6 ol6Var = new ol6();
                        eVar2.presentFragment(ol6Var);
                        ol6Var.i0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new gu(0));
                        break;
                    case 18:
                        ol6 ol6Var2 = new ol6();
                        eVar2.presentFragment(ol6Var2);
                        ol6Var2.j0(3);
                        ol6Var2.i0(1);
                        break;
                    case 19:
                        ol6 ol6Var3 = new ol6();
                        eVar2.presentFragment(ol6Var3);
                        ol6Var3.j0(3);
                        ol6Var3.i0(2);
                        break;
                    case 20:
                        ol6 ol6Var4 = new ol6();
                        eVar2.presentFragment(ol6Var4);
                        ol6Var4.i0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        ol6 ol6Var5 = new ol6();
                        eVar2.presentFragment(ol6Var5);
                        ol6Var5.j0(28700);
                        ol6Var5.i0(16388);
                        break;
                    case 23:
                        ol6 ol6Var6 = new ol6();
                        eVar2.presentFragment(ol6Var6);
                        ol6Var6.j0(28700);
                        ol6Var6.i0(8200);
                        break;
                    case 24:
                        ol6 ol6Var7 = new ol6();
                        eVar2.presentFragment(ol6Var7);
                        ol6Var7.j0(28700);
                        ol6Var7.i0(4112);
                        break;
                    case 25:
                        ol6 ol6Var8 = new ol6();
                        eVar2.presentFragment(ol6Var8);
                        ol6Var8.i0(360928);
                        break;
                    case 26:
                        ol6 ol6Var9 = new ol6();
                        eVar2.presentFragment(ol6Var9);
                        ol6Var9.j0(360928);
                        ol6Var9.i0(32);
                        break;
                    case 27:
                        ol6 ol6Var10 = new ol6();
                        eVar2.presentFragment(ol6Var10);
                        ol6Var10.j0(360928);
                        ol6Var10.i0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new gu(1));
                        break;
                    default:
                        ol6 ol6Var11 = new ol6();
                        eVar2.presentFragment(ol6Var11);
                        ol6Var11.j0(360928);
                        ol6Var11.i0(128);
                        break;
                }
            }
        });
        m89Var142.h = "tg://settings/power-saving/effects";
        final byte b108 = 26;
        m89 m89Var143 = new m89(909, oo6.L0(2131748498), null, oo6.L0(2131746632), oo6.L0(2131748495), R.drawable.msg2_battery, new Runnable() { // from class: h89
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b108;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        w09 w09Var = new w09(eVar2, 0, false);
                        w09Var.B0();
                        eVar2.showDialog(w09Var);
                        break;
                    case 1:
                        w09 w09Var2 = new w09(eVar2, 11, false);
                        w09Var2.B0();
                        eVar2.showDialog(w09Var2);
                        break;
                    case 2:
                        w09 w09Var3 = new w09(eVar2, 1, false);
                        w09Var3.B0();
                        eVar2.showDialog(w09Var3);
                        break;
                    case 3:
                        w09 w09Var4 = new w09(eVar2, 2, false);
                        w09Var4.B0();
                        eVar2.showDialog(w09Var4);
                        break;
                    case 4:
                        w09 w09Var5 = new w09(eVar2, 8, false);
                        w09Var5.B0();
                        eVar2.showDialog(w09Var5);
                        break;
                    case 5:
                        w09 w09Var6 = new w09(eVar2, 3, false);
                        w09Var6.B0();
                        eVar2.showDialog(w09Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        w09 w09Var7 = new w09(eVar2, 4, false);
                        w09Var7.B0();
                        eVar2.showDialog(w09Var7);
                        break;
                    case 8:
                        w09 w09Var8 = new w09(eVar2, 5, false);
                        w09Var8.B0();
                        eVar2.showDialog(w09Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        w09 w09Var9 = new w09(eVar2, 9, false);
                        w09Var9.B0();
                        eVar2.showDialog(w09Var9);
                        break;
                    case 11:
                        w09 w09Var10 = new w09(eVar2, 6, false);
                        w09Var10.B0();
                        eVar2.showDialog(w09Var10);
                        break;
                    case 12:
                        w09 w09Var11 = new w09(eVar2, 7, false);
                        w09Var11.B0();
                        eVar2.showDialog(w09Var11);
                        break;
                    case 13:
                        w09 w09Var12 = new w09(eVar2, 10, false);
                        w09Var12.B0();
                        eVar2.showDialog(w09Var12);
                        break;
                    case 14:
                        w09 w09Var13 = new w09(eVar2, 12, false);
                        w09Var13.B0();
                        eVar2.showDialog(w09Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new ol6());
                        break;
                    case 16:
                        ol6 ol6Var = new ol6();
                        eVar2.presentFragment(ol6Var);
                        ol6Var.i0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new gu(0));
                        break;
                    case 18:
                        ol6 ol6Var2 = new ol6();
                        eVar2.presentFragment(ol6Var2);
                        ol6Var2.j0(3);
                        ol6Var2.i0(1);
                        break;
                    case 19:
                        ol6 ol6Var3 = new ol6();
                        eVar2.presentFragment(ol6Var3);
                        ol6Var3.j0(3);
                        ol6Var3.i0(2);
                        break;
                    case 20:
                        ol6 ol6Var4 = new ol6();
                        eVar2.presentFragment(ol6Var4);
                        ol6Var4.i0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        ol6 ol6Var5 = new ol6();
                        eVar2.presentFragment(ol6Var5);
                        ol6Var5.j0(28700);
                        ol6Var5.i0(16388);
                        break;
                    case 23:
                        ol6 ol6Var6 = new ol6();
                        eVar2.presentFragment(ol6Var6);
                        ol6Var6.j0(28700);
                        ol6Var6.i0(8200);
                        break;
                    case 24:
                        ol6 ol6Var7 = new ol6();
                        eVar2.presentFragment(ol6Var7);
                        ol6Var7.j0(28700);
                        ol6Var7.i0(4112);
                        break;
                    case 25:
                        ol6 ol6Var8 = new ol6();
                        eVar2.presentFragment(ol6Var8);
                        ol6Var8.i0(360928);
                        break;
                    case 26:
                        ol6 ol6Var9 = new ol6();
                        eVar2.presentFragment(ol6Var9);
                        ol6Var9.j0(360928);
                        ol6Var9.i0(32);
                        break;
                    case 27:
                        ol6 ol6Var10 = new ol6();
                        eVar2.presentFragment(ol6Var10);
                        ol6Var10.j0(360928);
                        ol6Var10.i0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new gu(1));
                        break;
                    default:
                        ol6 ol6Var11 = new ol6();
                        eVar2.presentFragment(ol6Var11);
                        ol6Var11.j0(360928);
                        ol6Var11.i0(128);
                        break;
                }
            }
        });
        m89Var143.h = "tg://settings/power-saving/background";
        final byte b109 = 27;
        m89 m89Var144 = new m89(910, oo6.L0(2131748486), null, oo6.L0(2131746632), oo6.L0(2131748495), R.drawable.msg2_battery, new Runnable() { // from class: h89
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b109;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        w09 w09Var = new w09(eVar2, 0, false);
                        w09Var.B0();
                        eVar2.showDialog(w09Var);
                        break;
                    case 1:
                        w09 w09Var2 = new w09(eVar2, 11, false);
                        w09Var2.B0();
                        eVar2.showDialog(w09Var2);
                        break;
                    case 2:
                        w09 w09Var3 = new w09(eVar2, 1, false);
                        w09Var3.B0();
                        eVar2.showDialog(w09Var3);
                        break;
                    case 3:
                        w09 w09Var4 = new w09(eVar2, 2, false);
                        w09Var4.B0();
                        eVar2.showDialog(w09Var4);
                        break;
                    case 4:
                        w09 w09Var5 = new w09(eVar2, 8, false);
                        w09Var5.B0();
                        eVar2.showDialog(w09Var5);
                        break;
                    case 5:
                        w09 w09Var6 = new w09(eVar2, 3, false);
                        w09Var6.B0();
                        eVar2.showDialog(w09Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        w09 w09Var7 = new w09(eVar2, 4, false);
                        w09Var7.B0();
                        eVar2.showDialog(w09Var7);
                        break;
                    case 8:
                        w09 w09Var8 = new w09(eVar2, 5, false);
                        w09Var8.B0();
                        eVar2.showDialog(w09Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        w09 w09Var9 = new w09(eVar2, 9, false);
                        w09Var9.B0();
                        eVar2.showDialog(w09Var9);
                        break;
                    case 11:
                        w09 w09Var10 = new w09(eVar2, 6, false);
                        w09Var10.B0();
                        eVar2.showDialog(w09Var10);
                        break;
                    case 12:
                        w09 w09Var11 = new w09(eVar2, 7, false);
                        w09Var11.B0();
                        eVar2.showDialog(w09Var11);
                        break;
                    case 13:
                        w09 w09Var12 = new w09(eVar2, 10, false);
                        w09Var12.B0();
                        eVar2.showDialog(w09Var12);
                        break;
                    case 14:
                        w09 w09Var13 = new w09(eVar2, 12, false);
                        w09Var13.B0();
                        eVar2.showDialog(w09Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new ol6());
                        break;
                    case 16:
                        ol6 ol6Var = new ol6();
                        eVar2.presentFragment(ol6Var);
                        ol6Var.i0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new gu(0));
                        break;
                    case 18:
                        ol6 ol6Var2 = new ol6();
                        eVar2.presentFragment(ol6Var2);
                        ol6Var2.j0(3);
                        ol6Var2.i0(1);
                        break;
                    case 19:
                        ol6 ol6Var3 = new ol6();
                        eVar2.presentFragment(ol6Var3);
                        ol6Var3.j0(3);
                        ol6Var3.i0(2);
                        break;
                    case 20:
                        ol6 ol6Var4 = new ol6();
                        eVar2.presentFragment(ol6Var4);
                        ol6Var4.i0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        ol6 ol6Var5 = new ol6();
                        eVar2.presentFragment(ol6Var5);
                        ol6Var5.j0(28700);
                        ol6Var5.i0(16388);
                        break;
                    case 23:
                        ol6 ol6Var6 = new ol6();
                        eVar2.presentFragment(ol6Var6);
                        ol6Var6.j0(28700);
                        ol6Var6.i0(8200);
                        break;
                    case 24:
                        ol6 ol6Var7 = new ol6();
                        eVar2.presentFragment(ol6Var7);
                        ol6Var7.j0(28700);
                        ol6Var7.i0(4112);
                        break;
                    case 25:
                        ol6 ol6Var8 = new ol6();
                        eVar2.presentFragment(ol6Var8);
                        ol6Var8.i0(360928);
                        break;
                    case 26:
                        ol6 ol6Var9 = new ol6();
                        eVar2.presentFragment(ol6Var9);
                        ol6Var9.j0(360928);
                        ol6Var9.i0(32);
                        break;
                    case 27:
                        ol6 ol6Var10 = new ol6();
                        eVar2.presentFragment(ol6Var10);
                        ol6Var10.j0(360928);
                        ol6Var10.i0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new gu(1));
                        break;
                    default:
                        ol6 ol6Var11 = new ol6();
                        eVar2.presentFragment(ol6Var11);
                        ol6Var11.j0(360928);
                        ol6Var11.i0(128);
                        break;
                }
            }
        });
        final byte b110 = 29;
        m89 m89Var145 = new m89(911, oo6.L0(2131748490), null, oo6.L0(2131746632), oo6.L0(2131748495), R.drawable.msg2_battery, new Runnable() { // from class: h89
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b110;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        w09 w09Var = new w09(eVar2, 0, false);
                        w09Var.B0();
                        eVar2.showDialog(w09Var);
                        break;
                    case 1:
                        w09 w09Var2 = new w09(eVar2, 11, false);
                        w09Var2.B0();
                        eVar2.showDialog(w09Var2);
                        break;
                    case 2:
                        w09 w09Var3 = new w09(eVar2, 1, false);
                        w09Var3.B0();
                        eVar2.showDialog(w09Var3);
                        break;
                    case 3:
                        w09 w09Var4 = new w09(eVar2, 2, false);
                        w09Var4.B0();
                        eVar2.showDialog(w09Var4);
                        break;
                    case 4:
                        w09 w09Var5 = new w09(eVar2, 8, false);
                        w09Var5.B0();
                        eVar2.showDialog(w09Var5);
                        break;
                    case 5:
                        w09 w09Var6 = new w09(eVar2, 3, false);
                        w09Var6.B0();
                        eVar2.showDialog(w09Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        w09 w09Var7 = new w09(eVar2, 4, false);
                        w09Var7.B0();
                        eVar2.showDialog(w09Var7);
                        break;
                    case 8:
                        w09 w09Var8 = new w09(eVar2, 5, false);
                        w09Var8.B0();
                        eVar2.showDialog(w09Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        w09 w09Var9 = new w09(eVar2, 9, false);
                        w09Var9.B0();
                        eVar2.showDialog(w09Var9);
                        break;
                    case 11:
                        w09 w09Var10 = new w09(eVar2, 6, false);
                        w09Var10.B0();
                        eVar2.showDialog(w09Var10);
                        break;
                    case 12:
                        w09 w09Var11 = new w09(eVar2, 7, false);
                        w09Var11.B0();
                        eVar2.showDialog(w09Var11);
                        break;
                    case 13:
                        w09 w09Var12 = new w09(eVar2, 10, false);
                        w09Var12.B0();
                        eVar2.showDialog(w09Var12);
                        break;
                    case 14:
                        w09 w09Var13 = new w09(eVar2, 12, false);
                        w09Var13.B0();
                        eVar2.showDialog(w09Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new ol6());
                        break;
                    case 16:
                        ol6 ol6Var = new ol6();
                        eVar2.presentFragment(ol6Var);
                        ol6Var.i0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new gu(0));
                        break;
                    case 18:
                        ol6 ol6Var2 = new ol6();
                        eVar2.presentFragment(ol6Var2);
                        ol6Var2.j0(3);
                        ol6Var2.i0(1);
                        break;
                    case 19:
                        ol6 ol6Var3 = new ol6();
                        eVar2.presentFragment(ol6Var3);
                        ol6Var3.j0(3);
                        ol6Var3.i0(2);
                        break;
                    case 20:
                        ol6 ol6Var4 = new ol6();
                        eVar2.presentFragment(ol6Var4);
                        ol6Var4.i0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        ol6 ol6Var5 = new ol6();
                        eVar2.presentFragment(ol6Var5);
                        ol6Var5.j0(28700);
                        ol6Var5.i0(16388);
                        break;
                    case 23:
                        ol6 ol6Var6 = new ol6();
                        eVar2.presentFragment(ol6Var6);
                        ol6Var6.j0(28700);
                        ol6Var6.i0(8200);
                        break;
                    case 24:
                        ol6 ol6Var7 = new ol6();
                        eVar2.presentFragment(ol6Var7);
                        ol6Var7.j0(28700);
                        ol6Var7.i0(4112);
                        break;
                    case 25:
                        ol6 ol6Var8 = new ol6();
                        eVar2.presentFragment(ol6Var8);
                        ol6Var8.i0(360928);
                        break;
                    case 26:
                        ol6 ol6Var9 = new ol6();
                        eVar2.presentFragment(ol6Var9);
                        ol6Var9.j0(360928);
                        ol6Var9.i0(32);
                        break;
                    case 27:
                        ol6 ol6Var10 = new ol6();
                        eVar2.presentFragment(ol6Var10);
                        ol6Var10.j0(360928);
                        ol6Var10.i0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new gu(1));
                        break;
                    default:
                        ol6 ol6Var11 = new ol6();
                        eVar2.presentFragment(ol6Var11);
                        ol6Var11.j0(360928);
                        ol6Var11.i0(128);
                        break;
                }
            }
        });
        if (pwa.e()) {
            final byte b111 = 0;
            m89Var22 = new m89(q28.w5, oo6.L0(2131748497), null, oo6.L0(2131746632), oo6.L0(2131748495), R.drawable.msg2_battery, new Runnable() { // from class: i89
                @Override // java.lang.Runnable
                public final void run() {
                    byte b522 = b111;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b522) {
                        case 0:
                            ol6 ol6Var = new ol6();
                            eVar2.presentFragment(ol6Var);
                            ol6Var.j0(360928);
                            ol6Var.i0(256);
                            break;
                        case 1:
                            ol6 ol6Var2 = new ol6();
                            eVar2.presentFragment(ol6Var2);
                            ol6Var2.j0(360928);
                            ol6Var2.i0(32768);
                            break;
                        case 2:
                            ol6 ol6Var3 = new ol6();
                            eVar2.presentFragment(ol6Var3);
                            ol6Var3.i0(512);
                            break;
                        case 3:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 4:
                            ol6 ol6Var4 = new ol6();
                            eVar2.presentFragment(ol6Var4);
                            ol6Var4.i0(1024);
                            break;
                        case 5:
                            ol6 ol6Var5 = new ol6();
                            eVar2.presentFragment(ol6Var5);
                            ol6Var5.i0(2048);
                            break;
                        case 6:
                            ol6 ol6Var6 = new ol6();
                            eVar2.presentFragment(ol6Var6);
                            while (true) {
                                ArrayList arrayList = ol6Var6.s;
                                if (i >= arrayList.size()) {
                                    break;
                                } else if (((il6) arrayList.get(i)).f) {
                                    ol6Var6.b.k1(new qi(ol6Var6, i, (byte) 11));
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
                            eVar2.showDialog(dl.R(eVar2, null));
                            break;
                        case 12:
                            f31.u(eVar2.getParentActivity(), oo6.M0(2131743689, null));
                            break;
                        case 13:
                            f31.u(eVar2.getParentActivity(), oo6.M0(2131746347, null));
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
                            ol6 ol6Var7 = new ol6();
                            eVar2.presentFragment(ol6Var7);
                            ol6Var7.j0(3);
                            ol6Var7.i0(2);
                            break;
                        case 20:
                            eVar2.presentFragment(new x8(3));
                            break;
                        case 21:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            break;
                        case 22:
                            v39 v39Var = new v39();
                            v39Var.getMessagesController().H0(true);
                            eVar2.presentFragment(v39Var);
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
            m89Var22 = null;
        }
        final byte b112 = 1;
        m89 m89Var146 = new m89(912, oo6.L0(2131748491), null, oo6.L0(2131746632), oo6.L0(2131748495), R.drawable.msg2_battery, new Runnable() { // from class: i89
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b112;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        ol6 ol6Var = new ol6();
                        eVar2.presentFragment(ol6Var);
                        ol6Var.j0(360928);
                        ol6Var.i0(256);
                        break;
                    case 1:
                        ol6 ol6Var2 = new ol6();
                        eVar2.presentFragment(ol6Var2);
                        ol6Var2.j0(360928);
                        ol6Var2.i0(32768);
                        break;
                    case 2:
                        ol6 ol6Var3 = new ol6();
                        eVar2.presentFragment(ol6Var3);
                        ol6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        ol6 ol6Var4 = new ol6();
                        eVar2.presentFragment(ol6Var4);
                        ol6Var4.i0(1024);
                        break;
                    case 5:
                        ol6 ol6Var5 = new ol6();
                        eVar2.presentFragment(ol6Var5);
                        ol6Var5.i0(2048);
                        break;
                    case 6:
                        ol6 ol6Var6 = new ol6();
                        eVar2.presentFragment(ol6Var6);
                        while (true) {
                            ArrayList arrayList = ol6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((il6) arrayList.get(i)).f) {
                                ol6Var6.b.k1(new qi(ol6Var6, i, (byte) 11));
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
                        eVar2.showDialog(dl.R(eVar2, null));
                        break;
                    case 12:
                        f31.u(eVar2.getParentActivity(), oo6.M0(2131743689, null));
                        break;
                    case 13:
                        f31.u(eVar2.getParentActivity(), oo6.M0(2131746347, null));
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
                        ol6 ol6Var7 = new ol6();
                        eVar2.presentFragment(ol6Var7);
                        ol6Var7.j0(3);
                        ol6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        v39 v39Var = new v39();
                        v39Var.getMessagesController().H0(true);
                        eVar2.presentFragment(v39Var);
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
        m89 m89Var147 = new m89(913, oo6.L0(2131748496), oo6.L0(2131746632), R.drawable.msg2_battery, new Runnable() { // from class: i89
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b113;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        ol6 ol6Var = new ol6();
                        eVar2.presentFragment(ol6Var);
                        ol6Var.j0(360928);
                        ol6Var.i0(256);
                        break;
                    case 1:
                        ol6 ol6Var2 = new ol6();
                        eVar2.presentFragment(ol6Var2);
                        ol6Var2.j0(360928);
                        ol6Var2.i0(32768);
                        break;
                    case 2:
                        ol6 ol6Var3 = new ol6();
                        eVar2.presentFragment(ol6Var3);
                        ol6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        ol6 ol6Var4 = new ol6();
                        eVar2.presentFragment(ol6Var4);
                        ol6Var4.i0(1024);
                        break;
                    case 5:
                        ol6 ol6Var5 = new ol6();
                        eVar2.presentFragment(ol6Var5);
                        ol6Var5.i0(2048);
                        break;
                    case 6:
                        ol6 ol6Var6 = new ol6();
                        eVar2.presentFragment(ol6Var6);
                        while (true) {
                            ArrayList arrayList = ol6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((il6) arrayList.get(i)).f) {
                                ol6Var6.b.k1(new qi(ol6Var6, i, (byte) 11));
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
                        eVar2.showDialog(dl.R(eVar2, null));
                        break;
                    case 12:
                        f31.u(eVar2.getParentActivity(), oo6.M0(2131743689, null));
                        break;
                    case 13:
                        f31.u(eVar2.getParentActivity(), oo6.M0(2131746347, null));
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
                        ol6 ol6Var7 = new ol6();
                        eVar2.presentFragment(ol6Var7);
                        ol6Var7.j0(3);
                        ol6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        v39 v39Var = new v39();
                        v39Var.getMessagesController().H0(true);
                        eVar2.presentFragment(v39Var);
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
        m89Var147.h = "tg://settings/power-saving/call-animations";
        final byte b114 = 4;
        m89 m89Var148 = new m89(q28.r3, oo6.L0(2131748499), oo6.L0(2131746632), R.drawable.msg2_battery, new Runnable() { // from class: i89
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b114;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        ol6 ol6Var = new ol6();
                        eVar2.presentFragment(ol6Var);
                        ol6Var.j0(360928);
                        ol6Var.i0(256);
                        break;
                    case 1:
                        ol6 ol6Var2 = new ol6();
                        eVar2.presentFragment(ol6Var2);
                        ol6Var2.j0(360928);
                        ol6Var2.i0(32768);
                        break;
                    case 2:
                        ol6 ol6Var3 = new ol6();
                        eVar2.presentFragment(ol6Var3);
                        ol6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        ol6 ol6Var4 = new ol6();
                        eVar2.presentFragment(ol6Var4);
                        ol6Var4.i0(1024);
                        break;
                    case 5:
                        ol6 ol6Var5 = new ol6();
                        eVar2.presentFragment(ol6Var5);
                        ol6Var5.i0(2048);
                        break;
                    case 6:
                        ol6 ol6Var6 = new ol6();
                        eVar2.presentFragment(ol6Var6);
                        while (true) {
                            ArrayList arrayList = ol6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((il6) arrayList.get(i)).f) {
                                ol6Var6.b.k1(new qi(ol6Var6, i, (byte) 11));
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
                        eVar2.showDialog(dl.R(eVar2, null));
                        break;
                    case 12:
                        f31.u(eVar2.getParentActivity(), oo6.M0(2131743689, null));
                        break;
                    case 13:
                        f31.u(eVar2.getParentActivity(), oo6.M0(2131746347, null));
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
                        ol6 ol6Var7 = new ol6();
                        eVar2.presentFragment(ol6Var7);
                        ol6Var7.j0(3);
                        ol6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        v39 v39Var = new v39();
                        v39Var.getMessagesController().H0(true);
                        eVar2.presentFragment(v39Var);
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
        m89Var148.h = "tg://settings/power-saving/videos";
        final byte b115 = 5;
        m89 m89Var149 = new m89(q28.q3, oo6.L0(2131748502), oo6.L0(2131746632), R.drawable.msg2_battery, new Runnable() { // from class: i89
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b115;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        ol6 ol6Var = new ol6();
                        eVar2.presentFragment(ol6Var);
                        ol6Var.j0(360928);
                        ol6Var.i0(256);
                        break;
                    case 1:
                        ol6 ol6Var2 = new ol6();
                        eVar2.presentFragment(ol6Var2);
                        ol6Var2.j0(360928);
                        ol6Var2.i0(32768);
                        break;
                    case 2:
                        ol6 ol6Var3 = new ol6();
                        eVar2.presentFragment(ol6Var3);
                        ol6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        ol6 ol6Var4 = new ol6();
                        eVar2.presentFragment(ol6Var4);
                        ol6Var4.i0(1024);
                        break;
                    case 5:
                        ol6 ol6Var5 = new ol6();
                        eVar2.presentFragment(ol6Var5);
                        ol6Var5.i0(2048);
                        break;
                    case 6:
                        ol6 ol6Var6 = new ol6();
                        eVar2.presentFragment(ol6Var6);
                        while (true) {
                            ArrayList arrayList = ol6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((il6) arrayList.get(i)).f) {
                                ol6Var6.b.k1(new qi(ol6Var6, i, (byte) 11));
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
                        eVar2.showDialog(dl.R(eVar2, null));
                        break;
                    case 12:
                        f31.u(eVar2.getParentActivity(), oo6.M0(2131743689, null));
                        break;
                    case 13:
                        f31.u(eVar2.getParentActivity(), oo6.M0(2131746347, null));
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
                        ol6 ol6Var7 = new ol6();
                        eVar2.presentFragment(ol6Var7);
                        ol6Var7.j0(3);
                        ol6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        v39 v39Var = new v39();
                        v39Var.getMessagesController().H0(true);
                        eVar2.presentFragment(v39Var);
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
        m89Var149.h = "tg://settings/power-saving/gifs";
        final byte b116 = 6;
        m89 m89Var150 = new m89(914, oo6.L0(2131748485), oo6.L0(2131746632), R.drawable.msg2_battery, new Runnable() { // from class: i89
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b116;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        ol6 ol6Var = new ol6();
                        eVar2.presentFragment(ol6Var);
                        ol6Var.j0(360928);
                        ol6Var.i0(256);
                        break;
                    case 1:
                        ol6 ol6Var2 = new ol6();
                        eVar2.presentFragment(ol6Var2);
                        ol6Var2.j0(360928);
                        ol6Var2.i0(32768);
                        break;
                    case 2:
                        ol6 ol6Var3 = new ol6();
                        eVar2.presentFragment(ol6Var3);
                        ol6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        ol6 ol6Var4 = new ol6();
                        eVar2.presentFragment(ol6Var4);
                        ol6Var4.i0(1024);
                        break;
                    case 5:
                        ol6 ol6Var5 = new ol6();
                        eVar2.presentFragment(ol6Var5);
                        ol6Var5.i0(2048);
                        break;
                    case 6:
                        ol6 ol6Var6 = new ol6();
                        eVar2.presentFragment(ol6Var6);
                        while (true) {
                            ArrayList arrayList = ol6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((il6) arrayList.get(i)).f) {
                                ol6Var6.b.k1(new qi(ol6Var6, i, (byte) 11));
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
                        eVar2.showDialog(dl.R(eVar2, null));
                        break;
                    case 12:
                        f31.u(eVar2.getParentActivity(), oo6.M0(2131743689, null));
                        break;
                    case 13:
                        f31.u(eVar2.getParentActivity(), oo6.M0(2131746347, null));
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
                        ol6 ol6Var7 = new ol6();
                        eVar2.presentFragment(ol6Var7);
                        ol6Var7.j0(3);
                        ol6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        v39 v39Var = new v39();
                        v39Var.getMessagesController().H0(true);
                        eVar2.presentFragment(v39Var);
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
        m89Var150.h = "tg://settings/power-saving/transitions";
        final byte b117 = 7;
        m89 m89Var151 = new m89(400, oo6.L0(2131748696), R.drawable.msg2_language, new Runnable() { // from class: i89
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b117;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        ol6 ol6Var = new ol6();
                        eVar2.presentFragment(ol6Var);
                        ol6Var.j0(360928);
                        ol6Var.i0(256);
                        break;
                    case 1:
                        ol6 ol6Var2 = new ol6();
                        eVar2.presentFragment(ol6Var2);
                        ol6Var2.j0(360928);
                        ol6Var2.i0(32768);
                        break;
                    case 2:
                        ol6 ol6Var3 = new ol6();
                        eVar2.presentFragment(ol6Var3);
                        ol6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        ol6 ol6Var4 = new ol6();
                        eVar2.presentFragment(ol6Var4);
                        ol6Var4.i0(1024);
                        break;
                    case 5:
                        ol6 ol6Var5 = new ol6();
                        eVar2.presentFragment(ol6Var5);
                        ol6Var5.i0(2048);
                        break;
                    case 6:
                        ol6 ol6Var6 = new ol6();
                        eVar2.presentFragment(ol6Var6);
                        while (true) {
                            ArrayList arrayList = ol6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((il6) arrayList.get(i)).f) {
                                ol6Var6.b.k1(new qi(ol6Var6, i, (byte) 11));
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
                        eVar2.showDialog(dl.R(eVar2, null));
                        break;
                    case 12:
                        f31.u(eVar2.getParentActivity(), oo6.M0(2131743689, null));
                        break;
                    case 13:
                        f31.u(eVar2.getParentActivity(), oo6.M0(2131746347, null));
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
                        ol6 ol6Var7 = new ol6();
                        eVar2.presentFragment(ol6Var7);
                        ol6Var7.j0(3);
                        ol6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        v39 v39Var = new v39();
                        v39Var.getMessagesController().H0(true);
                        eVar2.presentFragment(v39Var);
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
        m89Var151.h = "tg://settings/language";
        final byte b118 = 8;
        m89 m89Var152 = new m89(405, oo6.L0(2131744883), oo6.L0(2131748696), R.drawable.msg2_language, new Runnable() { // from class: i89
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b118;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        ol6 ol6Var = new ol6();
                        eVar2.presentFragment(ol6Var);
                        ol6Var.j0(360928);
                        ol6Var.i0(256);
                        break;
                    case 1:
                        ol6 ol6Var2 = new ol6();
                        eVar2.presentFragment(ol6Var2);
                        ol6Var2.j0(360928);
                        ol6Var2.i0(32768);
                        break;
                    case 2:
                        ol6 ol6Var3 = new ol6();
                        eVar2.presentFragment(ol6Var3);
                        ol6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        ol6 ol6Var4 = new ol6();
                        eVar2.presentFragment(ol6Var4);
                        ol6Var4.i0(1024);
                        break;
                    case 5:
                        ol6 ol6Var5 = new ol6();
                        eVar2.presentFragment(ol6Var5);
                        ol6Var5.i0(2048);
                        break;
                    case 6:
                        ol6 ol6Var6 = new ol6();
                        eVar2.presentFragment(ol6Var6);
                        while (true) {
                            ArrayList arrayList = ol6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((il6) arrayList.get(i)).f) {
                                ol6Var6.b.k1(new qi(ol6Var6, i, (byte) 11));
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
                        eVar2.showDialog(dl.R(eVar2, null));
                        break;
                    case 12:
                        f31.u(eVar2.getParentActivity(), oo6.M0(2131743689, null));
                        break;
                    case 13:
                        f31.u(eVar2.getParentActivity(), oo6.M0(2131746347, null));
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
                        ol6 ol6Var7 = new ol6();
                        eVar2.presentFragment(ol6Var7);
                        ol6Var7.j0(3);
                        ol6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        v39 v39Var = new v39();
                        v39Var.getMessagesController().H0(true);
                        eVar2.presentFragment(v39Var);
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
        m89Var152.h = "tg://settings/language/show-button";
        if (wp7.w1(currentAccount).o4.t()) {
            final byte b119 = 10;
            m89 m89Var153 = new m89(406, oo6.L0(2131751281), oo6.L0(2131748696), R.drawable.msg2_language, new Runnable() { // from class: i89
                @Override // java.lang.Runnable
                public final void run() {
                    byte b522 = b119;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b522) {
                        case 0:
                            ol6 ol6Var = new ol6();
                            eVar2.presentFragment(ol6Var);
                            ol6Var.j0(360928);
                            ol6Var.i0(256);
                            break;
                        case 1:
                            ol6 ol6Var2 = new ol6();
                            eVar2.presentFragment(ol6Var2);
                            ol6Var2.j0(360928);
                            ol6Var2.i0(32768);
                            break;
                        case 2:
                            ol6 ol6Var3 = new ol6();
                            eVar2.presentFragment(ol6Var3);
                            ol6Var3.i0(512);
                            break;
                        case 3:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 4:
                            ol6 ol6Var4 = new ol6();
                            eVar2.presentFragment(ol6Var4);
                            ol6Var4.i0(1024);
                            break;
                        case 5:
                            ol6 ol6Var5 = new ol6();
                            eVar2.presentFragment(ol6Var5);
                            ol6Var5.i0(2048);
                            break;
                        case 6:
                            ol6 ol6Var6 = new ol6();
                            eVar2.presentFragment(ol6Var6);
                            while (true) {
                                ArrayList arrayList = ol6Var6.s;
                                if (i >= arrayList.size()) {
                                    break;
                                } else if (((il6) arrayList.get(i)).f) {
                                    ol6Var6.b.k1(new qi(ol6Var6, i, (byte) 11));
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
                            eVar2.showDialog(dl.R(eVar2, null));
                            break;
                        case 12:
                            f31.u(eVar2.getParentActivity(), oo6.M0(2131743689, null));
                            break;
                        case 13:
                            f31.u(eVar2.getParentActivity(), oo6.M0(2131746347, null));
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
                            ol6 ol6Var7 = new ol6();
                            eVar2.presentFragment(ol6Var7);
                            ol6Var7.j0(3);
                            ol6Var7.i0(2);
                            break;
                        case 20:
                            eVar2.presentFragment(new x8(3));
                            break;
                        case 21:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            break;
                        case 22:
                            v39 v39Var = new v39();
                            v39Var.getMessagesController().H0(true);
                            eVar2.presentFragment(v39Var);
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
            m89Var153.h = "tg://settings/language/do-not-translate";
            m89Var43 = m89Var153;
        }
        final byte b120 = 11;
        m89 m89Var154 = new m89(402, oo6.L0(2131753939), oo6.L0(2131745035), R.drawable.msg2_help, new Runnable() { // from class: i89
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b120;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        ol6 ol6Var = new ol6();
                        eVar2.presentFragment(ol6Var);
                        ol6Var.j0(360928);
                        ol6Var.i0(256);
                        break;
                    case 1:
                        ol6 ol6Var2 = new ol6();
                        eVar2.presentFragment(ol6Var2);
                        ol6Var2.j0(360928);
                        ol6Var2.i0(32768);
                        break;
                    case 2:
                        ol6 ol6Var3 = new ol6();
                        eVar2.presentFragment(ol6Var3);
                        ol6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        ol6 ol6Var4 = new ol6();
                        eVar2.presentFragment(ol6Var4);
                        ol6Var4.i0(1024);
                        break;
                    case 5:
                        ol6 ol6Var5 = new ol6();
                        eVar2.presentFragment(ol6Var5);
                        ol6Var5.i0(2048);
                        break;
                    case 6:
                        ol6 ol6Var6 = new ol6();
                        eVar2.presentFragment(ol6Var6);
                        while (true) {
                            ArrayList arrayList = ol6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((il6) arrayList.get(i)).f) {
                                ol6Var6.b.k1(new qi(ol6Var6, i, (byte) 11));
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
                        eVar2.showDialog(dl.R(eVar2, null));
                        break;
                    case 12:
                        f31.u(eVar2.getParentActivity(), oo6.M0(2131743689, null));
                        break;
                    case 13:
                        f31.u(eVar2.getParentActivity(), oo6.M0(2131746347, null));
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
                        ol6 ol6Var7 = new ol6();
                        eVar2.presentFragment(ol6Var7);
                        ol6Var7.j0(3);
                        ol6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        v39 v39Var = new v39();
                        v39Var.getMessagesController().H0(true);
                        eVar2.presentFragment(v39Var);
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
        m89Var154.h = "tg://settings/ask-question";
        final byte b121 = 12;
        m89 m89Var155 = new m89(403, oo6.L0(2131743691), oo6.L0(2131745035), R.drawable.msg2_help, new Runnable() { // from class: i89
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b121;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        ol6 ol6Var = new ol6();
                        eVar2.presentFragment(ol6Var);
                        ol6Var.j0(360928);
                        ol6Var.i0(256);
                        break;
                    case 1:
                        ol6 ol6Var2 = new ol6();
                        eVar2.presentFragment(ol6Var2);
                        ol6Var2.j0(360928);
                        ol6Var2.i0(32768);
                        break;
                    case 2:
                        ol6 ol6Var3 = new ol6();
                        eVar2.presentFragment(ol6Var3);
                        ol6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        ol6 ol6Var4 = new ol6();
                        eVar2.presentFragment(ol6Var4);
                        ol6Var4.i0(1024);
                        break;
                    case 5:
                        ol6 ol6Var5 = new ol6();
                        eVar2.presentFragment(ol6Var5);
                        ol6Var5.i0(2048);
                        break;
                    case 6:
                        ol6 ol6Var6 = new ol6();
                        eVar2.presentFragment(ol6Var6);
                        while (true) {
                            ArrayList arrayList = ol6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((il6) arrayList.get(i)).f) {
                                ol6Var6.b.k1(new qi(ol6Var6, i, (byte) 11));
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
                        eVar2.showDialog(dl.R(eVar2, null));
                        break;
                    case 12:
                        f31.u(eVar2.getParentActivity(), oo6.M0(2131743689, null));
                        break;
                    case 13:
                        f31.u(eVar2.getParentActivity(), oo6.M0(2131746347, null));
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
                        ol6 ol6Var7 = new ol6();
                        eVar2.presentFragment(ol6Var7);
                        ol6Var7.j0(3);
                        ol6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        v39 v39Var = new v39();
                        v39Var.getMessagesController().H0(true);
                        eVar2.presentFragment(v39Var);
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
        m89Var155.h = "tg://settings/faq";
        final byte b122 = 13;
        m89 m89Var156 = new m89(404, oo6.L0(2131746349), oo6.L0(2131745035), R.drawable.msg2_help, new Runnable() { // from class: i89
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b122;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        ol6 ol6Var = new ol6();
                        eVar2.presentFragment(ol6Var);
                        ol6Var.j0(360928);
                        ol6Var.i0(256);
                        break;
                    case 1:
                        ol6 ol6Var2 = new ol6();
                        eVar2.presentFragment(ol6Var2);
                        ol6Var2.j0(360928);
                        ol6Var2.i0(32768);
                        break;
                    case 2:
                        ol6 ol6Var3 = new ol6();
                        eVar2.presentFragment(ol6Var3);
                        ol6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        ol6 ol6Var4 = new ol6();
                        eVar2.presentFragment(ol6Var4);
                        ol6Var4.i0(1024);
                        break;
                    case 5:
                        ol6 ol6Var5 = new ol6();
                        eVar2.presentFragment(ol6Var5);
                        ol6Var5.i0(2048);
                        break;
                    case 6:
                        ol6 ol6Var6 = new ol6();
                        eVar2.presentFragment(ol6Var6);
                        while (true) {
                            ArrayList arrayList = ol6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((il6) arrayList.get(i)).f) {
                                ol6Var6.b.k1(new qi(ol6Var6, i, (byte) 11));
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
                        eVar2.showDialog(dl.R(eVar2, null));
                        break;
                    case 12:
                        f31.u(eVar2.getParentActivity(), oo6.M0(2131743689, null));
                        break;
                    case 13:
                        f31.u(eVar2.getParentActivity(), oo6.M0(2131746347, null));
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
                        ol6 ol6Var7 = new ol6();
                        eVar2.presentFragment(ol6Var7);
                        ol6Var7.j0(3);
                        ol6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        v39 v39Var = new v39();
                        v39Var.getMessagesController().H0(true);
                        eVar2.presentFragment(v39Var);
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
        m89Var156.h = "tg://settings/privacy-policy";
        return new m89[]{m89Var23, m89Var24, m89Var25, m89Var26, m89Var27, m89Var28, m89Var29, m89Var30, m89Var31, m89Var32, m89Var33, m89Var34, m89Var35, m89Var36, m89Var37, m89Var38, m89Var39, m89Var, m89Var41, m89Var42, m89Var2, m89Var44, m89Var45, m89Var46, m89Var47, m89Var48, m89Var49, m89Var50, m89Var51, m89Var52, m89Var3, m89Var4, m89Var54, m89Var55, m89Var56, m89Var57, m89Var58, m89Var59, m89Var60, m89Var61, m89Var62, m89Var63, m89Var64, m89Var65, m89Var66, m89Var67, m89Var68, m89Var69, m89Var70, m89Var71, m89Var72, m89Var73, m89Var74, m89Var75, m89Var76, m89Var77, m89Var78, m89Var79, m89Var80, m89Var81, m89Var82, m89Var83, m89Var84, m89Var85, m89Var86, m89Var87, m89Var88, m89Var89, m89Var90, m89Var91, m89Var92, m89Var93, m89Var94, m89Var95, m89Var96, m89Var97, m89Var98, m89Var99, m89Var100, m89Var101, m89Var102, m89Var103, m89Var104, m89Var105, m89Var106, m89Var107, m89Var108, m89Var109, m89Var110, m89Var111, m89Var112, m89Var113, m89Var114, m89Var115, m89Var116, m89Var117, m89Var118, m89Var119, m89Var120, m89Var121, m89Var122, m89Var6, m89Var124, m89Var7, m89Var126, m89Var8, m89Var128, m89Var129, m89Var130, m89Var131, m89Var5, m89Var9, m89Var133, m89Var10, m89Var11, m89Var12, m89Var13, m89Var14, m89Var15, m89Var16, m89Var17, m89Var18, m89Var19, m89Var20, m89Var21, m89Var134, m89Var135, m89Var136, m89Var137, m89Var138, m89Var139, m89Var140, m89Var141, m89Var142, m89Var143, m89Var144, m89Var145, m89Var22, m89Var146, m89Var147, m89Var148, m89Var149, m89Var150, m89Var151, m89Var152, m89Var43, m89Var154, m89Var155, m89Var156};
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        return qo9Var.f == 0;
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
            jl4.v(1, arrayList);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Object obj2 = arrayList.get(i);
            if (obj2 instanceof m89) {
                ((m89) obj2).g = i;
            } else if (obj2 instanceof jp7) {
                ((jp7) obj2).d = i;
            }
            linkedHashSet.add(obj2.toString());
        }
        wp7.g1().edit().putStringSet("settingsSearchRecent2", linkedHashSet).commit();
    }

    public final void H() {
        int i = this.f;
        TLRPC.WebPage webPage = wp7.w1(i).o2;
        this.I = webPage;
        if (webPage != null) {
            this.d.addAll(wp7.w1(i).n2);
        }
        if (this.I != null || this.J) {
            return;
        }
        this.J = true;
        i7d i7dVar = new i7d();
        i7dVar.url = oo6.M0(2131743689, null);
        i7dVar.hash = 0;
        ConnectionsManager.getInstance(i).sendRequest(i7dVar, new jk5(this, (byte) 21));
    }

    public final void J(String str) {
        this.H = str;
        if (this.y != null) {
            Utilities.g.a(this.y);
            this.y = null;
        }
        if (!TextUtils.isEmpty(str)) {
            iv3 iv3Var = Utilities.g;
            s39 s39Var = new s39(this, str, (byte) 18);
            this.y = s39Var;
            iv3Var.c(s39Var, 300L);
            return;
        }
        this.x = false;
        this.r.clear();
        this.s.clear();
        this.n.clear();
        e eVar = this.e;
        if (eVar instanceof ProfileActivity) {
            try {
                ((ProfileActivity) eVar).S.b.getImageReceiver().v0(false);
                ((ProfileActivity) this.e).S.d.setText(oo6.M0(2131745033, null));
            } catch (Exception e) {
                lk4.g(e, true);
            }
        }
        f();
    }

    public final void K() {
        String[] strArr;
        m89 m89Var;
        HashMap hashMap = new HashMap();
        int i = 0;
        while (true) {
            m89[] m89VarArr = this.c;
            if (i >= m89VarArr.length) {
                break;
            }
            m89 m89Var2 = m89VarArr[i];
            if (m89Var2 != null) {
                hashMap.put(Integer.valueOf(m89Var2.f), this.c[i]);
            }
            i++;
        }
        Set<String> stringSet = wp7.g1().getStringSet("settingsSearchRecent2", null);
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
                        jp7 jp7Var = new jp7(readString, strArr, serializedData.readString(false));
                        jp7Var.d = readInt32;
                        arrayList.add(jp7Var);
                    } else if (readInt322 == 1 && (m89Var = (m89) hashMap.get(Integer.valueOf(serializedData.readInt32(false)))) != null && G(this.f, m89Var.f)) {
                        m89Var.g = readInt32;
                        arrayList.add(m89Var);
                    }
                } catch (Exception unused) {
                }
            }
        }
        Collections.sort(arrayList, new ev7(this, (byte) 12));
    }

    @Override // un9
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

    @Override // un9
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

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        int i2 = qo9Var.f;
        View view = qo9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                ((kh5) view).setText(oo6.M0(2131745038, null));
                return;
            } else {
                if (i2 == 2) {
                    ((mr5) view).setText(oo6.M0(2131745025, null));
                    return;
                }
                return;
            }
        }
        uta utaVar = (uta) view;
        if (this.x) {
            int size = this.r.size();
            ArrayList arrayList = this.r;
            if (i >= size) {
                int l = rw2.l(1, i, arrayList);
                utaVar.a((CharSequence) this.n.get(this.r.size() + l), ((jp7) this.s.get(l)).b, true, l < this.r.size() - 1);
                return;
            } else {
                m89 m89Var = (m89) arrayList.get(i);
                m89 m89Var2 = i > 0 ? (m89) this.r.get(i - 1) : null;
                utaVar.b((CharSequence) this.n.get(i), m89Var.d, (m89Var2 == null || m89Var2.e != m89Var.e) ? m89Var.e : 0, i < this.r.size() - 1);
                return;
            }
        }
        ArrayList arrayList2 = this.w;
        if (!arrayList2.isEmpty()) {
            i--;
        }
        if (i >= arrayList2.size()) {
            int l2 = rw2.l(1, i, arrayList2);
            jp7 jp7Var = (jp7) this.d.get(l2);
            utaVar.a(jp7Var.a, jp7Var.b, true, l2 < arrayList2.size() - 1);
            return;
        }
        Object obj = arrayList2.get(i);
        if (obj instanceof m89) {
            m89 m89Var3 = (m89) obj;
            utaVar.a(m89Var3.a, m89Var3.d, false, i < arrayList2.size() - 1);
        } else if (obj instanceof jp7) {
            jp7 jp7Var2 = (jp7) obj;
            utaVar.a(jp7Var2.a, jp7Var2.b, true, i < arrayList2.size() - 1);
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        Context context = this.h;
        View mr5Var = i != 0 ? i != 1 ? new mr5(context, 16) : new kh5(context, null) : new uta(context);
        mr5Var.setLayoutParams(new co9(-1, -2));
        return new zm9(mr5Var);
    }
}
