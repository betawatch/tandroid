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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class e89 extends an9 {
    public String H;
    public TLRPC.WebPage I;
    public boolean J;
    public d89[] c;
    public final e e;
    public final int f;
    public final Context h;
    public boolean x;
    public k39 y;
    public final ArrayList d = new ArrayList();
    public ArrayList n = new ArrayList();
    public ArrayList r = new ArrayList();
    public ArrayList s = new ArrayList();
    public final ArrayList w = new ArrayList();

    public e89(e eVar, Context context) {
        this.e = eVar;
        this.f = eVar.getCurrentAccount();
        this.h = context;
        this.c = I(eVar);
        K();
    }

    public static boolean F(int i, int i2) {
        if (!ep7.s1(i).N3() || ztc.h(i).p()) {
            return i2 == -1 || ep7.s1(i).J0.get(i2, -1) != -1;
        }
        return false;
    }

    public static boolean G(int i, int i2) {
        if (i2 < 1000 || i2 > 1009) {
            return true;
        }
        if (DictationAsr.K(i)) {
            return i2 != 1006 || DictationAsr.m();
        }
        return false;
    }

    public static d89[] I(final e eVar) {
        d89 d89Var;
        d89 d89Var2;
        d89 d89Var3;
        d89 d89Var4;
        d89 d89Var5;
        d89 d89Var6;
        d89 d89Var7;
        d89 d89Var8;
        d89 d89Var9;
        final byte b;
        d89 d89Var10;
        final byte b2;
        d89 d89Var11;
        d89 d89Var12;
        d89 d89Var13;
        d89 d89Var14;
        d89 d89Var15;
        d89 d89Var16;
        d89 d89Var17;
        d89 d89Var18;
        d89 d89Var19;
        d89 d89Var20;
        d89 d89Var21;
        d89 d89Var22;
        final int currentAccount = eVar.getCurrentAccount();
        final byte b3 = 15;
        d89 d89Var23 = new d89(500, on6.L0(2131751223), 0, new k39(eVar, eVar.getResourceProvider(), b3));
        final byte b4 = 20;
        d89 d89Var24 = new d89(501, on6.L0(2131752512), 0, new Runnable() { // from class: z79
            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b4;
                int i = 0;
                e eVar2 = eVar;
                switch (b5) {
                    case 0:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.i0(360928);
                        nk6Var.h0(256);
                        break;
                    case 1:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(360928);
                        nk6Var2.h0(32768);
                        break;
                    case 2:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.h0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(1024);
                        break;
                    case 5:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.h0(2048);
                        break;
                    case 6:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        while (true) {
                            ArrayList arrayList = nk6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((hk6) arrayList.get(i)).f) {
                                nk6Var6.b.j1(new rh(nk6Var6, i, (byte) 12));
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
                        eVar2.showDialog(ek.R(eVar2, null));
                        break;
                    case 12:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131743760, null));
                        break;
                    case 13:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131746389, null));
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
                        eVar2.presentFragment(PasscodeActivity.u0());
                        break;
                    case 19:
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(3);
                        nk6Var7.h0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        m39 m39Var = new m39();
                        m39Var.getMessagesController().F0(true);
                        eVar2.presentFragment(m39Var);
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
        d89Var24.h = "tg://settings/edit/change-number";
        final byte b5 = 2;
        d89 d89Var25 = new d89(502, on6.L0(2131754461), 0, new Runnable() { // from class: b89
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
                        eVar2.presentFragment(new c91());
                        return;
                    case 20:
                        eVar2.presentFragment(new c91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new c91());
                        return;
                    case 23:
                        eVar2.presentFragment(new c91());
                        return;
                    case 24:
                        eVar2.presentFragment(new bd3());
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
                    } else if (ztc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ut6(i));
                }
            }
        });
        d89Var25.h = "tg://settings/edit/add-account";
        final byte b6 = 13;
        d89 d89Var26 = new d89(1, on6.L0(2131747528), R.drawable.msg_notifications, new Runnable() { // from class: b89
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
                        eVar2.presentFragment(new c91());
                        return;
                    case 20:
                        eVar2.presentFragment(new c91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new c91());
                        return;
                    case 23:
                        eVar2.presentFragment(new c91());
                        return;
                    case 24:
                        eVar2.presentFragment(new bd3());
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
                    } else if (ztc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ut6(i));
                }
            }
        });
        d89Var26.h = "tg://settings/notifications";
        final byte b7 = 25;
        d89 d89Var27 = new d89(2, on6.L0(2131747484), on6.L0(2131747528), R.drawable.msg_notifications, new Runnable() { // from class: b89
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
                        eVar2.presentFragment(new c91());
                        return;
                    case 20:
                        eVar2.presentFragment(new c91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new c91());
                        return;
                    case 23:
                        eVar2.presentFragment(new c91());
                        return;
                    case 24:
                        eVar2.presentFragment(new bd3());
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
                    } else if (ztc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ut6(i));
                }
            }
        });
        d89Var27.h = "tg://settings/notifications/private-chats";
        d89 d89Var28 = new d89(3, on6.L0(2131747513), on6.L0(2131747528), R.drawable.msg_notifications, new sh0(eVar, (byte) 11));
        d89Var28.h = "tg://settings/notifications/groups";
        d89 d89Var29 = new d89(4, on6.L0(2131747527), on6.L0(2131747528), R.drawable.msg_notifications, new sh0(eVar, (byte) 23));
        d89Var29.h = "tg://settings/notifications/channels";
        final byte b8 = 5;
        d89 d89Var30 = new d89(5, on6.L0(2131742797), "callsSectionRow", on6.L0(2131747528), R.drawable.msg_notifications, new Runnable() { // from class: x79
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
                        cyb.s(0, eVar2);
                        break;
                    case 3:
                        cyb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 15:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 16:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        k6b k6bVar = new k6b();
                        k6bVar.w = (byte) 6;
                        k6bVar.o0();
                        eVar2.presentFragment(k6bVar);
                        break;
                    case 19:
                        k6b k6bVar2 = new k6b();
                        k6bVar2.w = (byte) 2;
                        k6bVar2.o0();
                        eVar2.presentFragment(k6bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        k6b k6bVar3 = new k6b();
                        k6bVar3.w = (byte) 1;
                        k6bVar3.o0();
                        eVar2.presentFragment(k6bVar3);
                        break;
                    case 22:
                        k6b k6bVar4 = new k6b();
                        k6bVar4.w = (byte) 4;
                        k6bVar4.o0();
                        eVar2.presentFragment(k6bVar4);
                        break;
                    case 23:
                        k6b k6bVar5 = new k6b();
                        k6bVar5.w = (byte) 3;
                        k6bVar5.o0();
                        eVar2.presentFragment(k6bVar5);
                        break;
                    case 24:
                        k6b k6bVar6 = new k6b();
                        k6bVar6.w = (byte) 10;
                        k6bVar6.o0();
                        eVar2.presentFragment(k6bVar6);
                        break;
                    case 25:
                        k6b k6bVar7 = new k6b();
                        k6bVar7.w = (byte) 11;
                        k6bVar7.o0();
                        eVar2.presentFragment(k6bVar7);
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
        d89 d89Var31 = new d89(6, on6.L0(2131753719), "badgeNumberSection", on6.L0(2131747528), R.drawable.msg_notifications, new Runnable() { // from class: x79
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
                        cyb.s(0, eVar2);
                        break;
                    case 3:
                        cyb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 15:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 16:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        k6b k6bVar = new k6b();
                        k6bVar.w = (byte) 6;
                        k6bVar.o0();
                        eVar2.presentFragment(k6bVar);
                        break;
                    case 19:
                        k6b k6bVar2 = new k6b();
                        k6bVar2.w = (byte) 2;
                        k6bVar2.o0();
                        eVar2.presentFragment(k6bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        k6b k6bVar3 = new k6b();
                        k6bVar3.w = (byte) 1;
                        k6bVar3.o0();
                        eVar2.presentFragment(k6bVar3);
                        break;
                    case 22:
                        k6b k6bVar4 = new k6b();
                        k6bVar4.w = (byte) 4;
                        k6bVar4.o0();
                        eVar2.presentFragment(k6bVar4);
                        break;
                    case 23:
                        k6b k6bVar5 = new k6b();
                        k6bVar5.w = (byte) 3;
                        k6bVar5.o0();
                        eVar2.presentFragment(k6bVar5);
                        break;
                    case 24:
                        k6b k6bVar6 = new k6b();
                        k6bVar6.w = (byte) 10;
                        k6bVar6.o0();
                        eVar2.presentFragment(k6bVar6);
                        break;
                    case 25:
                        k6b k6bVar7 = new k6b();
                        k6bVar7.w = (byte) 11;
                        k6bVar7.o0();
                        eVar2.presentFragment(k6bVar7);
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
        d89 d89Var32 = new d89(7, on6.L0(2131748904), "inappSectionRow", on6.L0(2131747528), R.drawable.msg_notifications, new Runnable() { // from class: x79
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
                        cyb.s(0, eVar2);
                        break;
                    case 3:
                        cyb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 15:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 16:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        k6b k6bVar = new k6b();
                        k6bVar.w = (byte) 6;
                        k6bVar.o0();
                        eVar2.presentFragment(k6bVar);
                        break;
                    case 19:
                        k6b k6bVar2 = new k6b();
                        k6bVar2.w = (byte) 2;
                        k6bVar2.o0();
                        eVar2.presentFragment(k6bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        k6b k6bVar3 = new k6b();
                        k6bVar3.w = (byte) 1;
                        k6bVar3.o0();
                        eVar2.presentFragment(k6bVar3);
                        break;
                    case 22:
                        k6b k6bVar4 = new k6b();
                        k6bVar4.w = (byte) 4;
                        k6bVar4.o0();
                        eVar2.presentFragment(k6bVar4);
                        break;
                    case 23:
                        k6b k6bVar5 = new k6b();
                        k6bVar5.w = (byte) 3;
                        k6bVar5.o0();
                        eVar2.presentFragment(k6bVar5);
                        break;
                    case 24:
                        k6b k6bVar6 = new k6b();
                        k6bVar6.w = (byte) 10;
                        k6bVar6.o0();
                        eVar2.presentFragment(k6bVar6);
                        break;
                    case 25:
                        k6b k6bVar7 = new k6b();
                        k6bVar7.w = (byte) 11;
                        k6bVar7.o0();
                        eVar2.presentFragment(k6bVar7);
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
        d89 d89Var33 = new d89(8, on6.L0(2131751749), "contactJoinedRow", on6.L0(2131747528), R.drawable.msg_notifications, new sh0(eVar, (byte) 28));
        d89Var33.h = "tg://settings/notifications/new-contacts";
        final byte b11 = 9;
        d89 d89Var34 = new d89(9, on6.L0(2131746834), "pinnedMessageRow", on6.L0(2131747528), R.drawable.msg_notifications, new Runnable() { // from class: y79
            @Override // java.lang.Runnable
            public final void run() {
                byte b12 = b11;
                e eVar2 = eVar;
                switch (b12) {
                    case 0:
                        m09 m09Var = new m09(eVar2, 0, false);
                        m09Var.A0();
                        eVar2.showDialog(m09Var);
                        break;
                    case 1:
                        m09 m09Var2 = new m09(eVar2, 11, false);
                        m09Var2.A0();
                        eVar2.showDialog(m09Var2);
                        break;
                    case 2:
                        m09 m09Var3 = new m09(eVar2, 1, false);
                        m09Var3.A0();
                        eVar2.showDialog(m09Var3);
                        break;
                    case 3:
                        m09 m09Var4 = new m09(eVar2, 2, false);
                        m09Var4.A0();
                        eVar2.showDialog(m09Var4);
                        break;
                    case 4:
                        m09 m09Var5 = new m09(eVar2, 8, false);
                        m09Var5.A0();
                        eVar2.showDialog(m09Var5);
                        break;
                    case 5:
                        m09 m09Var6 = new m09(eVar2, 3, false);
                        m09Var6.A0();
                        eVar2.showDialog(m09Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        m09 m09Var7 = new m09(eVar2, 4, false);
                        m09Var7.A0();
                        eVar2.showDialog(m09Var7);
                        break;
                    case 8:
                        m09 m09Var8 = new m09(eVar2, 5, false);
                        m09Var8.A0();
                        eVar2.showDialog(m09Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        m09 m09Var9 = new m09(eVar2, 9, false);
                        m09Var9.A0();
                        eVar2.showDialog(m09Var9);
                        break;
                    case 11:
                        m09 m09Var10 = new m09(eVar2, 6, false);
                        m09Var10.A0();
                        eVar2.showDialog(m09Var10);
                        break;
                    case 12:
                        m09 m09Var11 = new m09(eVar2, 7, false);
                        m09Var11.A0();
                        eVar2.showDialog(m09Var11);
                        break;
                    case 13:
                        m09 m09Var12 = new m09(eVar2, 10, false);
                        m09Var12.A0();
                        eVar2.showDialog(m09Var12);
                        break;
                    case 14:
                        m09 m09Var13 = new m09(eVar2, 12, false);
                        m09Var13.A0();
                        eVar2.showDialog(m09Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new nk6());
                        break;
                    case 16:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.h0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new ht(0));
                        break;
                    case 18:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(3);
                        nk6Var2.h0(1);
                        break;
                    case 19:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.i0(3);
                        nk6Var3.h0(2);
                        break;
                    case 20:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.i0(28700);
                        nk6Var5.h0(16388);
                        break;
                    case 23:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        nk6Var6.i0(28700);
                        nk6Var6.h0(8200);
                        break;
                    case 24:
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(28700);
                        nk6Var7.h0(4112);
                        break;
                    case 25:
                        nk6 nk6Var8 = new nk6();
                        eVar2.presentFragment(nk6Var8);
                        nk6Var8.h0(360928);
                        break;
                    case 26:
                        nk6 nk6Var9 = new nk6();
                        eVar2.presentFragment(nk6Var9);
                        nk6Var9.i0(360928);
                        nk6Var9.h0(32);
                        break;
                    case 27:
                        nk6 nk6Var10 = new nk6();
                        eVar2.presentFragment(nk6Var10);
                        nk6Var10.i0(360928);
                        nk6Var10.h0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new ht(1));
                        break;
                    default:
                        nk6 nk6Var11 = new nk6();
                        eVar2.presentFragment(nk6Var11);
                        nk6Var11.i0(360928);
                        nk6Var11.h0(128);
                        break;
                }
            }
        });
        d89Var34.h = "tg://settings/notifications/pinned-messages";
        final byte b12 = 21;
        d89 d89Var35 = new d89(10, on6.L0(2131745715), "resetNotificationsRow", on6.L0(2131747528), R.drawable.msg_notifications, new Runnable() { // from class: y79
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b12;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        m09 m09Var = new m09(eVar2, 0, false);
                        m09Var.A0();
                        eVar2.showDialog(m09Var);
                        break;
                    case 1:
                        m09 m09Var2 = new m09(eVar2, 11, false);
                        m09Var2.A0();
                        eVar2.showDialog(m09Var2);
                        break;
                    case 2:
                        m09 m09Var3 = new m09(eVar2, 1, false);
                        m09Var3.A0();
                        eVar2.showDialog(m09Var3);
                        break;
                    case 3:
                        m09 m09Var4 = new m09(eVar2, 2, false);
                        m09Var4.A0();
                        eVar2.showDialog(m09Var4);
                        break;
                    case 4:
                        m09 m09Var5 = new m09(eVar2, 8, false);
                        m09Var5.A0();
                        eVar2.showDialog(m09Var5);
                        break;
                    case 5:
                        m09 m09Var6 = new m09(eVar2, 3, false);
                        m09Var6.A0();
                        eVar2.showDialog(m09Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        m09 m09Var7 = new m09(eVar2, 4, false);
                        m09Var7.A0();
                        eVar2.showDialog(m09Var7);
                        break;
                    case 8:
                        m09 m09Var8 = new m09(eVar2, 5, false);
                        m09Var8.A0();
                        eVar2.showDialog(m09Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        m09 m09Var9 = new m09(eVar2, 9, false);
                        m09Var9.A0();
                        eVar2.showDialog(m09Var9);
                        break;
                    case 11:
                        m09 m09Var10 = new m09(eVar2, 6, false);
                        m09Var10.A0();
                        eVar2.showDialog(m09Var10);
                        break;
                    case 12:
                        m09 m09Var11 = new m09(eVar2, 7, false);
                        m09Var11.A0();
                        eVar2.showDialog(m09Var11);
                        break;
                    case 13:
                        m09 m09Var12 = new m09(eVar2, 10, false);
                        m09Var12.A0();
                        eVar2.showDialog(m09Var12);
                        break;
                    case 14:
                        m09 m09Var13 = new m09(eVar2, 12, false);
                        m09Var13.A0();
                        eVar2.showDialog(m09Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new nk6());
                        break;
                    case 16:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.h0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new ht(0));
                        break;
                    case 18:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(3);
                        nk6Var2.h0(1);
                        break;
                    case 19:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.i0(3);
                        nk6Var3.h0(2);
                        break;
                    case 20:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.i0(28700);
                        nk6Var5.h0(16388);
                        break;
                    case 23:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        nk6Var6.i0(28700);
                        nk6Var6.h0(8200);
                        break;
                    case 24:
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(28700);
                        nk6Var7.h0(4112);
                        break;
                    case 25:
                        nk6 nk6Var8 = new nk6();
                        eVar2.presentFragment(nk6Var8);
                        nk6Var8.h0(360928);
                        break;
                    case 26:
                        nk6 nk6Var9 = new nk6();
                        eVar2.presentFragment(nk6Var9);
                        nk6Var9.i0(360928);
                        nk6Var9.h0(32);
                        break;
                    case 27:
                        nk6 nk6Var10 = new nk6();
                        eVar2.presentFragment(nk6Var10);
                        nk6Var10.i0(360928);
                        nk6Var10.h0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new ht(1));
                        break;
                    default:
                        nk6 nk6Var11 = new nk6();
                        eVar2.presentFragment(nk6Var11);
                        nk6Var11.i0(360928);
                        nk6Var11.h0(128);
                        break;
                }
            }
        });
        d89Var35.h = "tg://settings/notifications/reset";
        final byte b13 = 3;
        d89 d89Var36 = new d89(11, on6.L0(2131747482), "notificationsServiceRow", on6.L0(2131747528), R.drawable.msg_notifications, new Runnable() { // from class: z79
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b13;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.i0(360928);
                        nk6Var.h0(256);
                        break;
                    case 1:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(360928);
                        nk6Var2.h0(32768);
                        break;
                    case 2:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.h0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(1024);
                        break;
                    case 5:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.h0(2048);
                        break;
                    case 6:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        while (true) {
                            ArrayList arrayList = nk6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((hk6) arrayList.get(i)).f) {
                                nk6Var6.b.j1(new rh(nk6Var6, i, (byte) 12));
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
                        eVar2.showDialog(ek.R(eVar2, null));
                        break;
                    case 12:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131743760, null));
                        break;
                    case 13:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131746389, null));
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
                        eVar2.presentFragment(PasscodeActivity.u0());
                        break;
                    case 19:
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(3);
                        nk6Var7.h0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        m39 m39Var = new m39();
                        m39Var.getMessagesController().F0(true);
                        eVar2.presentFragment(m39Var);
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
        d89 d89Var37 = new d89(12, on6.L0(2131747481), "notificationsServiceConnectionRow", on6.L0(2131747528), R.drawable.msg_notifications, new Runnable() { // from class: z79
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b14;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.i0(360928);
                        nk6Var.h0(256);
                        break;
                    case 1:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(360928);
                        nk6Var2.h0(32768);
                        break;
                    case 2:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.h0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(1024);
                        break;
                    case 5:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.h0(2048);
                        break;
                    case 6:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        while (true) {
                            ArrayList arrayList = nk6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((hk6) arrayList.get(i)).f) {
                                nk6Var6.b.j1(new rh(nk6Var6, i, (byte) 12));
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
                        eVar2.showDialog(ek.R(eVar2, null));
                        break;
                    case 12:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131743760, null));
                        break;
                    case 13:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131746389, null));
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
                        eVar2.presentFragment(PasscodeActivity.u0());
                        break;
                    case 19:
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(3);
                        nk6Var7.h0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        m39 m39Var = new m39();
                        m39Var.getMessagesController().F0(true);
                        eVar2.presentFragment(m39Var);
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
        d89 d89Var38 = new d89(13, on6.L0(2131745879), "repeatRow", on6.L0(2131747528), R.drawable.msg_notifications, new Runnable() { // from class: z79
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b3;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.i0(360928);
                        nk6Var.h0(256);
                        break;
                    case 1:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(360928);
                        nk6Var2.h0(32768);
                        break;
                    case 2:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.h0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(1024);
                        break;
                    case 5:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.h0(2048);
                        break;
                    case 6:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        while (true) {
                            ArrayList arrayList = nk6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((hk6) arrayList.get(i)).f) {
                                nk6Var6.b.j1(new rh(nk6Var6, i, (byte) 12));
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
                        eVar2.showDialog(ek.R(eVar2, null));
                        break;
                    case 12:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131743760, null));
                        break;
                    case 13:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131746389, null));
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
                        eVar2.presentFragment(PasscodeActivity.u0());
                        break;
                    case 19:
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(3);
                        nk6Var7.h0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        m39 m39Var = new m39();
                        m39Var.getMessagesController().F0(true);
                        eVar2.presentFragment(m39Var);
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
        d89 d89Var39 = new d89(100, on6.L0(2131746379), R.drawable.msg_secret, new Runnable() { // from class: z79
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b15;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.i0(360928);
                        nk6Var.h0(256);
                        break;
                    case 1:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(360928);
                        nk6Var2.h0(32768);
                        break;
                    case 2:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.h0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(1024);
                        break;
                    case 5:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.h0(2048);
                        break;
                    case 6:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        while (true) {
                            ArrayList arrayList = nk6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((hk6) arrayList.get(i)).f) {
                                nk6Var6.b.j1(new rh(nk6Var6, i, (byte) 12));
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
                        eVar2.showDialog(ek.R(eVar2, null));
                        break;
                    case 12:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131743760, null));
                        break;
                    case 13:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131746389, null));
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
                        eVar2.presentFragment(PasscodeActivity.u0());
                        break;
                    case 19:
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(3);
                        nk6Var7.h0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        m39 m39Var = new m39();
                        m39Var.getMessagesController().F0(true);
                        eVar2.presentFragment(m39Var);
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
        d89Var39.h = "tg://settings/privacy";
        final byte b16 = 17;
        d89 d89Var40 = new d89(v18.t1, on6.L0(2131743460), on6.L0(2131746379), R.drawable.msg2_secret, new Runnable() { // from class: z79
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b16;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.i0(360928);
                        nk6Var.h0(256);
                        break;
                    case 1:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(360928);
                        nk6Var2.h0(32768);
                        break;
                    case 2:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.h0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(1024);
                        break;
                    case 5:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.h0(2048);
                        break;
                    case 6:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        while (true) {
                            ArrayList arrayList = nk6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((hk6) arrayList.get(i)).f) {
                                nk6Var6.b.j1(new rh(nk6Var6, i, (byte) 12));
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
                        eVar2.showDialog(ek.R(eVar2, null));
                        break;
                    case 12:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131743760, null));
                        break;
                    case 13:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131746389, null));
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
                        eVar2.presentFragment(PasscodeActivity.u0());
                        break;
                    case 19:
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(3);
                        nk6Var7.h0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        m39 m39Var = new m39();
                        m39Var.getMessagesController().F0(true);
                        eVar2.presentFragment(m39Var);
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
        d89Var40.h = "tg://settings/privacy/2sv";
        final byte b17 = 0;
        d89 d89Var41 = new d89(v18.H1, on6.L0(2131753836), on6.L0(2131746379), R.drawable.msg2_secret, new Runnable() { // from class: a89
            @Override // java.lang.Runnable
            public final void run() {
                byte b18 = b17;
                e eVar2 = eVar;
                int i = currentAccount;
                switch (b18) {
                    case 0:
                        if (ztc.h(i).t0 >= 0) {
                            eVar2.presentFragment(new q80());
                            break;
                        }
                        break;
                    default:
                        if (!ztc.h(i).p()) {
                            d51 b0 = d51.b0(eVar2);
                            b0.getClass();
                            d41 d41Var = new d41(b0.X(), null);
                            byte b19 = 0;
                            d41Var.h(R.raw.voip_muted, new String[0]);
                            String M0 = on6.M0(2131746363, null);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                            int indexOf = M0.indexOf(42);
                            int lastIndexOf = M0.lastIndexOf(42);
                            if (indexOf >= 0) {
                                spannableStringBuilder.replace(indexOf, lastIndexOf + 1, (CharSequence) M0.substring(indexOf + 1, lastIndexOf));
                                spannableStringBuilder.setSpan(new a51(b0, b19), indexOf, lastIndexOf - 1, 33);
                            }
                            d41Var.b.setText(spannableStringBuilder);
                            d41Var.b.setSingleLine(false);
                            d41Var.b.setMaxLines(2);
                            b0.b(d41Var, 2750).j();
                            break;
                        } else {
                            eVar2.presentFragment(new PrivacyControlActivity(8, true));
                            break;
                        }
                }
            }
        });
        d89Var41.h = "tg://settings/privacy/auto-delete";
        final byte b18 = 18;
        d89 d89Var42 = new d89(v18.s1, on6.L0(2131747263), on6.L0(2131746379), R.drawable.msg2_secret, new Runnable() { // from class: z79
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b18;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.i0(360928);
                        nk6Var.h0(256);
                        break;
                    case 1:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(360928);
                        nk6Var2.h0(32768);
                        break;
                    case 2:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.h0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(1024);
                        break;
                    case 5:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.h0(2048);
                        break;
                    case 6:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        while (true) {
                            ArrayList arrayList = nk6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((hk6) arrayList.get(i)).f) {
                                nk6Var6.b.j1(new rh(nk6Var6, i, (byte) 12));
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
                        eVar2.showDialog(ek.R(eVar2, null));
                        break;
                    case 12:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131743760, null));
                        break;
                    case 13:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131746389, null));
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
                        eVar2.presentFragment(PasscodeActivity.u0());
                        break;
                    case 19:
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(3);
                        nk6Var7.h0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        m39 m39Var = new m39();
                        m39Var.getMessagesController().F0(true);
                        eVar2.presentFragment(m39Var);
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
        d89Var42.h = "tg://settings/privacy/passcode";
        d89 d89Var43 = null;
        if (hwa.i1) {
            d89Var = d89Var40;
            final byte b19 = 21;
            d89Var2 = new d89(v18.I1, on6.L0(2131751161), "emailLoginRow", on6.L0(2131746379), R.drawable.msg2_secret, new Runnable() { // from class: z79
                @Override // java.lang.Runnable
                public final void run() {
                    byte b52 = b19;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b52) {
                        case 0:
                            nk6 nk6Var = new nk6();
                            eVar2.presentFragment(nk6Var);
                            nk6Var.i0(360928);
                            nk6Var.h0(256);
                            break;
                        case 1:
                            nk6 nk6Var2 = new nk6();
                            eVar2.presentFragment(nk6Var2);
                            nk6Var2.i0(360928);
                            nk6Var2.h0(32768);
                            break;
                        case 2:
                            nk6 nk6Var3 = new nk6();
                            eVar2.presentFragment(nk6Var3);
                            nk6Var3.h0(512);
                            break;
                        case 3:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 4:
                            nk6 nk6Var4 = new nk6();
                            eVar2.presentFragment(nk6Var4);
                            nk6Var4.h0(1024);
                            break;
                        case 5:
                            nk6 nk6Var5 = new nk6();
                            eVar2.presentFragment(nk6Var5);
                            nk6Var5.h0(2048);
                            break;
                        case 6:
                            nk6 nk6Var6 = new nk6();
                            eVar2.presentFragment(nk6Var6);
                            while (true) {
                                ArrayList arrayList = nk6Var6.s;
                                if (i >= arrayList.size()) {
                                    break;
                                } else if (((hk6) arrayList.get(i)).f) {
                                    nk6Var6.b.j1(new rh(nk6Var6, i, (byte) 12));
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
                            eVar2.showDialog(ek.R(eVar2, null));
                            break;
                        case 12:
                            l21.u(eVar2.getParentActivity(), on6.M0(2131743760, null));
                            break;
                        case 13:
                            l21.u(eVar2.getParentActivity(), on6.M0(2131746389, null));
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
                            eVar2.presentFragment(PasscodeActivity.u0());
                            break;
                        case 19:
                            nk6 nk6Var7 = new nk6();
                            eVar2.presentFragment(nk6Var7);
                            nk6Var7.i0(3);
                            nk6Var7.h0(2);
                            break;
                        case 20:
                            eVar2.presentFragment(new x8(3));
                            break;
                        case 21:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            break;
                        case 22:
                            m39 m39Var = new m39();
                            m39Var.getMessagesController().F0(true);
                            eVar2.presentFragment(m39Var);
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
            d89Var2.h = "tg://settings/privacy/login-email";
        } else {
            d89Var = d89Var40;
            d89Var2 = null;
        }
        final byte b20 = 22;
        d89 d89Var44 = new d89(101, on6.L0(2131753667), on6.L0(2131746379), R.drawable.msg_secret, new Runnable() { // from class: z79
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b20;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.i0(360928);
                        nk6Var.h0(256);
                        break;
                    case 1:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(360928);
                        nk6Var2.h0(32768);
                        break;
                    case 2:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.h0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(1024);
                        break;
                    case 5:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.h0(2048);
                        break;
                    case 6:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        while (true) {
                            ArrayList arrayList = nk6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((hk6) arrayList.get(i)).f) {
                                nk6Var6.b.j1(new rh(nk6Var6, i, (byte) 12));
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
                        eVar2.showDialog(ek.R(eVar2, null));
                        break;
                    case 12:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131743760, null));
                        break;
                    case 13:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131746389, null));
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
                        eVar2.presentFragment(PasscodeActivity.u0());
                        break;
                    case 19:
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(3);
                        nk6Var7.h0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        m39 m39Var = new m39();
                        m39Var.getMessagesController().F0(true);
                        eVar2.presentFragment(m39Var);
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
        d89Var44.h = "tg://settings/privacy/blocked";
        final byte b21 = 23;
        d89 d89Var45 = new d89(v18.u1, on6.L0(2131745149), R.drawable.msg2_secret, new Runnable() { // from class: z79
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b21;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.i0(360928);
                        nk6Var.h0(256);
                        break;
                    case 1:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(360928);
                        nk6Var2.h0(32768);
                        break;
                    case 2:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.h0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(1024);
                        break;
                    case 5:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.h0(2048);
                        break;
                    case 6:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        while (true) {
                            ArrayList arrayList = nk6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((hk6) arrayList.get(i)).f) {
                                nk6Var6.b.j1(new rh(nk6Var6, i, (byte) 12));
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
                        eVar2.showDialog(ek.R(eVar2, null));
                        break;
                    case 12:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131743760, null));
                        break;
                    case 13:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131746389, null));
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
                        eVar2.presentFragment(PasscodeActivity.u0());
                        break;
                    case 19:
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(3);
                        nk6Var7.h0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        m39 m39Var = new m39();
                        m39Var.getMessagesController().F0(true);
                        eVar2.presentFragment(m39Var);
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
        d89Var45.h = "tg://settings/devices";
        final byte b22 = 24;
        d89 d89Var46 = new d89(v18.p1, on6.L0(2131746398), on6.L0(2131746379), R.drawable.msg_secret, new Runnable() { // from class: z79
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b22;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.i0(360928);
                        nk6Var.h0(256);
                        break;
                    case 1:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(360928);
                        nk6Var2.h0(32768);
                        break;
                    case 2:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.h0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(1024);
                        break;
                    case 5:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.h0(2048);
                        break;
                    case 6:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        while (true) {
                            ArrayList arrayList = nk6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((hk6) arrayList.get(i)).f) {
                                nk6Var6.b.j1(new rh(nk6Var6, i, (byte) 12));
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
                        eVar2.showDialog(ek.R(eVar2, null));
                        break;
                    case 12:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131743760, null));
                        break;
                    case 13:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131746389, null));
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
                        eVar2.presentFragment(PasscodeActivity.u0());
                        break;
                    case 19:
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(3);
                        nk6Var7.h0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        m39 m39Var = new m39();
                        m39Var.getMessagesController().F0(true);
                        eVar2.presentFragment(m39Var);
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
        d89Var46.h = "tg://settings/privacy/phone-number/";
        final byte b23 = 25;
        d89 d89Var47 = new d89(v18.m1, on6.L0(2131746423), on6.L0(2131746379), R.drawable.msg_secret, new Runnable() { // from class: z79
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b23;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.i0(360928);
                        nk6Var.h0(256);
                        break;
                    case 1:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(360928);
                        nk6Var2.h0(32768);
                        break;
                    case 2:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.h0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(1024);
                        break;
                    case 5:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.h0(2048);
                        break;
                    case 6:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        while (true) {
                            ArrayList arrayList = nk6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((hk6) arrayList.get(i)).f) {
                                nk6Var6.b.j1(new rh(nk6Var6, i, (byte) 12));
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
                        eVar2.showDialog(ek.R(eVar2, null));
                        break;
                    case 12:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131743760, null));
                        break;
                    case 13:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131746389, null));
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
                        eVar2.presentFragment(PasscodeActivity.u0());
                        break;
                    case 19:
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(3);
                        nk6Var7.h0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        m39 m39Var = new m39();
                        m39Var.getMessagesController().F0(true);
                        eVar2.presentFragment(m39Var);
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
        d89Var47.h = "tg://settings/privacy/last-seen";
        final byte b24 = 26;
        d89 d89Var48 = new d89(v18.n1, on6.L0(2131746385), on6.L0(2131746379), R.drawable.msg_secret, new Runnable() { // from class: z79
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b24;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.i0(360928);
                        nk6Var.h0(256);
                        break;
                    case 1:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(360928);
                        nk6Var2.h0(32768);
                        break;
                    case 2:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.h0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(1024);
                        break;
                    case 5:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.h0(2048);
                        break;
                    case 6:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        while (true) {
                            ArrayList arrayList = nk6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((hk6) arrayList.get(i)).f) {
                                nk6Var6.b.j1(new rh(nk6Var6, i, (byte) 12));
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
                        eVar2.showDialog(ek.R(eVar2, null));
                        break;
                    case 12:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131743760, null));
                        break;
                    case 13:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131746389, null));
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
                        eVar2.presentFragment(PasscodeActivity.u0());
                        break;
                    case 19:
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(3);
                        nk6Var7.h0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        m39 m39Var = new m39();
                        m39Var.getMessagesController().F0(true);
                        eVar2.presentFragment(m39Var);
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
        d89Var48.h = "tg://settings/privacy/profile-photos";
        final byte b25 = 27;
        d89 d89Var49 = new d89(v18.o1, on6.L0(2131746445), on6.L0(2131746379), R.drawable.msg_secret, new Runnable() { // from class: z79
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b25;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.i0(360928);
                        nk6Var.h0(256);
                        break;
                    case 1:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(360928);
                        nk6Var2.h0(32768);
                        break;
                    case 2:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.h0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(1024);
                        break;
                    case 5:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.h0(2048);
                        break;
                    case 6:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        while (true) {
                            ArrayList arrayList = nk6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((hk6) arrayList.get(i)).f) {
                                nk6Var6.b.j1(new rh(nk6Var6, i, (byte) 12));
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
                        eVar2.showDialog(ek.R(eVar2, null));
                        break;
                    case 12:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131743760, null));
                        break;
                    case 13:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131746389, null));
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
                        eVar2.presentFragment(PasscodeActivity.u0());
                        break;
                    case 19:
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(3);
                        nk6Var7.h0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        m39 m39Var = new m39();
                        m39Var.getMessagesController().F0(true);
                        eVar2.presentFragment(m39Var);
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
        d89Var49.h = "tg://settings/privacy/forwards";
        final byte b26 = 28;
        d89 d89Var50 = new d89(v18.G1, on6.L0(2131746408), on6.L0(2131746379), R.drawable.msg_secret, new Runnable() { // from class: z79
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b26;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.i0(360928);
                        nk6Var.h0(256);
                        break;
                    case 1:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(360928);
                        nk6Var2.h0(32768);
                        break;
                    case 2:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.h0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(1024);
                        break;
                    case 5:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.h0(2048);
                        break;
                    case 6:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        while (true) {
                            ArrayList arrayList = nk6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((hk6) arrayList.get(i)).f) {
                                nk6Var6.b.j1(new rh(nk6Var6, i, (byte) 12));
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
                        eVar2.showDialog(ek.R(eVar2, null));
                        break;
                    case 12:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131743760, null));
                        break;
                    case 13:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131746389, null));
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
                        eVar2.presentFragment(PasscodeActivity.u0());
                        break;
                    case 19:
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(3);
                        nk6Var7.h0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        m39 m39Var = new m39();
                        m39Var.getMessagesController().F0(true);
                        eVar2.presentFragment(m39Var);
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
        d89Var50.h = "tg://settings/privacy/calls/p2p";
        final byte b27 = 29;
        d89 d89Var51 = new d89(v18.q1, on6.L0(2131752571), on6.L0(2131746379), R.drawable.msg_secret, new Runnable() { // from class: z79
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b27;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.i0(360928);
                        nk6Var.h0(256);
                        break;
                    case 1:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(360928);
                        nk6Var2.h0(32768);
                        break;
                    case 2:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.h0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(1024);
                        break;
                    case 5:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.h0(2048);
                        break;
                    case 6:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        while (true) {
                            ArrayList arrayList = nk6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((hk6) arrayList.get(i)).f) {
                                nk6Var6.b.j1(new rh(nk6Var6, i, (byte) 12));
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
                        eVar2.showDialog(ek.R(eVar2, null));
                        break;
                    case 12:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131743760, null));
                        break;
                    case 13:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131746389, null));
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
                        eVar2.presentFragment(PasscodeActivity.u0());
                        break;
                    case 19:
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(3);
                        nk6Var7.h0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        m39 m39Var = new m39();
                        m39Var.getMessagesController().F0(true);
                        eVar2.presentFragment(m39Var);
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
        d89Var51.h = "tg://settings/privacy/calls";
        final byte b28 = 1;
        d89 d89Var52 = new d89(v18.r1, on6.L0(2131746425), on6.L0(2131746379), R.drawable.msg_secret, new Runnable() { // from class: b89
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
                        eVar2.presentFragment(new c91());
                        return;
                    case 20:
                        eVar2.presentFragment(new c91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new c91());
                        return;
                    case 23:
                        eVar2.presentFragment(new c91());
                        return;
                    case 24:
                        eVar2.presentFragment(new bd3());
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
                    } else if (ztc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ut6(i));
                }
            }
        });
        d89Var52.h = "tg://settings/privacy/invites";
        final byte b29 = 1;
        d89 d89Var53 = new d89(123, on6.L0(2131746366), on6.L0(2131746379), R.drawable.msg_secret, new Runnable() { // from class: a89
            @Override // java.lang.Runnable
            public final void run() {
                byte b182 = b29;
                e eVar2 = eVar;
                int i = currentAccount;
                switch (b182) {
                    case 0:
                        if (ztc.h(i).t0 >= 0) {
                            eVar2.presentFragment(new q80());
                            break;
                        }
                        break;
                    default:
                        if (!ztc.h(i).p()) {
                            d51 b0 = d51.b0(eVar2);
                            b0.getClass();
                            d41 d41Var = new d41(b0.X(), null);
                            byte b192 = 0;
                            d41Var.h(R.raw.voip_muted, new String[0]);
                            String M0 = on6.M0(2131746363, null);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                            int indexOf = M0.indexOf(42);
                            int lastIndexOf = M0.lastIndexOf(42);
                            if (indexOf >= 0) {
                                spannableStringBuilder.replace(indexOf, lastIndexOf + 1, (CharSequence) M0.substring(indexOf + 1, lastIndexOf));
                                spannableStringBuilder.setSpan(new a51(b0, b192), indexOf, lastIndexOf - 1, 33);
                            }
                            d41Var.b.setText(spannableStringBuilder);
                            d41Var.b.setSingleLine(false);
                            d41Var.b.setMaxLines(2);
                            b0.b(d41Var, 2750).j();
                            break;
                        } else {
                            eVar2.presentFragment(new PrivacyControlActivity(8, true));
                            break;
                        }
                }
            }
        });
        d89Var53.h = "tg://settings/privacy/voice";
        if (ep7.s1(currentAccount).q4.V0.f()) {
            d89Var3 = d89Var53;
            final byte b30 = 3;
            d89Var4 = new d89(v18.F1, on6.L0(2131754156), "newChatsRow", on6.L0(2131746379), R.drawable.msg2_secret, new Runnable() { // from class: b89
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
                            eVar2.presentFragment(new c91());
                            return;
                        case 20:
                            eVar2.presentFragment(new c91());
                            return;
                        case 21:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            return;
                        case 22:
                            eVar2.presentFragment(new c91());
                            return;
                        case 23:
                            eVar2.presentFragment(new c91());
                            return;
                        case 24:
                            eVar2.presentFragment(new bd3());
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
                        } else if (ztc.h(i).o()) {
                            i++;
                        }
                    }
                    if (i >= 0) {
                        eVar2.presentFragment(new ut6(i));
                    }
                }
            });
            d89Var4.h = "tg://settings/privacy/archive-and-mute";
        } else {
            d89Var3 = d89Var53;
            d89Var4 = null;
        }
        final byte b31 = 4;
        d89 d89Var54 = new d89(v18.w1, on6.L0(2131751555), "deleteAccountRow", on6.L0(2131746379), R.drawable.msg2_secret, new Runnable() { // from class: b89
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
                        eVar2.presentFragment(new c91());
                        return;
                    case 20:
                        eVar2.presentFragment(new c91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new c91());
                        return;
                    case 23:
                        eVar2.presentFragment(new c91());
                        return;
                    case 24:
                        eVar2.presentFragment(new bd3());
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
                    } else if (ztc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ut6(i));
                }
            }
        });
        d89Var54.h = "tg://settings/privacy/self-destruct";
        final byte b32 = 5;
        d89 d89Var55 = new d89(v18.x1, on6.L0(2131746405), "paymentsClearRow", on6.L0(2131746379), R.drawable.msg2_secret, new Runnable() { // from class: b89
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
                        eVar2.presentFragment(new c91());
                        return;
                    case 20:
                        eVar2.presentFragment(new c91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new c91());
                        return;
                    case 23:
                        eVar2.presentFragment(new c91());
                        return;
                    case 24:
                        eVar2.presentFragment(new bd3());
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
                    } else if (ztc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ut6(i));
                }
            }
        });
        d89Var55.h = "tg://settings/privacy/data-settings/clear-payment-info";
        final byte b33 = 6;
        d89 d89Var56 = new d89(v18.y1, on6.L0(2131742330), on6.L0(2131746379), R.drawable.msg2_secret, new Runnable() { // from class: b89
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
                        eVar2.presentFragment(new c91());
                        return;
                    case 20:
                        eVar2.presentFragment(new c91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new c91());
                        return;
                    case 23:
                        eVar2.presentFragment(new c91());
                        return;
                    case 24:
                        eVar2.presentFragment(new bd3());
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
                    } else if (ztc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ut6(i));
                }
            }
        });
        d89Var56.h = "tg://settings/privacy/active-websites";
        final byte b34 = 7;
        d89 d89Var57 = new d89(v18.z1, on6.L0(2131743816), "contactsDeleteRow", on6.L0(2131746379), R.drawable.msg2_secret, new Runnable() { // from class: b89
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
                        eVar2.presentFragment(new c91());
                        return;
                    case 20:
                        eVar2.presentFragment(new c91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new c91());
                        return;
                    case 23:
                        eVar2.presentFragment(new c91());
                        return;
                    case 24:
                        eVar2.presentFragment(new bd3());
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
                    } else if (ztc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ut6(i));
                }
            }
        });
        d89Var57.h = "tg://settings/privacy/data-settings/delete-synced";
        final byte b35 = 8;
        d89 d89Var58 = new d89(v18.A1, on6.L0(2131743818), "contactsSyncRow", on6.L0(2131746379), R.drawable.msg2_secret, new Runnable() { // from class: b89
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
                        eVar2.presentFragment(new c91());
                        return;
                    case 20:
                        eVar2.presentFragment(new c91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new c91());
                        return;
                    case 23:
                        eVar2.presentFragment(new c91());
                        return;
                    case 24:
                        eVar2.presentFragment(new bd3());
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
                    } else if (ztc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ut6(i));
                }
            }
        });
        d89Var58.h = "tg://settings/privacy/data-settings/sync-contacts";
        final byte b36 = 9;
        d89 d89Var59 = new d89(v18.B1, on6.L0(2131743932), "contactsSuggestRow", on6.L0(2131746379), R.drawable.msg2_secret, new Runnable() { // from class: b89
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
                        eVar2.presentFragment(new c91());
                        return;
                    case 20:
                        eVar2.presentFragment(new c91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new c91());
                        return;
                    case 23:
                        eVar2.presentFragment(new c91());
                        return;
                    case 24:
                        eVar2.presentFragment(new bd3());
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
                    } else if (ztc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ut6(i));
                }
            }
        });
        d89Var59.h = "tg://settings/privacy/data-settings/suggest-contacts";
        final byte b37 = 11;
        d89 d89Var60 = new d89(v18.C1, on6.L0(2131748371), "secretMapRow", on6.L0(2131746379), R.drawable.msg2_secret, new Runnable() { // from class: b89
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
                        eVar2.presentFragment(new c91());
                        return;
                    case 20:
                        eVar2.presentFragment(new c91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new c91());
                        return;
                    case 23:
                        eVar2.presentFragment(new c91());
                        return;
                    case 24:
                        eVar2.presentFragment(new bd3());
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
                    } else if (ztc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ut6(i));
                }
            }
        });
        d89Var60.h = "tg://settings/privacy/data-settings/map-provider";
        final byte b38 = 12;
        d89 d89Var61 = new d89(v18.D1, on6.L0(2131745288), "secretWebpageRow", on6.L0(2131746379), R.drawable.msg2_secret, new Runnable() { // from class: b89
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
                        eVar2.presentFragment(new c91());
                        return;
                    case 20:
                        eVar2.presentFragment(new c91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new c91());
                        return;
                    case 23:
                        eVar2.presentFragment(new c91());
                        return;
                    case 24:
                        eVar2.presentFragment(new bd3());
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
                    } else if (ztc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ut6(i));
                }
            }
        });
        d89Var61.h = "tg://settings/privacy/data-settings/link-previews";
        final byte b39 = 14;
        d89 d89Var62 = new d89(v18.E1, on6.L0(2131751414), R.drawable.msg2_devices, new Runnable() { // from class: b89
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
                        eVar2.presentFragment(new c91());
                        return;
                    case 20:
                        eVar2.presentFragment(new c91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new c91());
                        return;
                    case 23:
                        eVar2.presentFragment(new c91());
                        return;
                    case 24:
                        eVar2.presentFragment(new bd3());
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
                    } else if (ztc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ut6(i));
                }
            }
        });
        d89Var62.h = "tg://settings/devices";
        final byte b40 = 15;
        d89 d89Var63 = new d89(v18.F1, on6.L0(2131743728), "terminateAllSessionsRow", on6.L0(2131751414), R.drawable.msg2_devices, new Runnable() { // from class: b89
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
                        eVar2.presentFragment(new c91());
                        return;
                    case 20:
                        eVar2.presentFragment(new c91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new c91());
                        return;
                    case 23:
                        eVar2.presentFragment(new c91());
                        return;
                    case 24:
                        eVar2.presentFragment(new bd3());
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
                    } else if (ztc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ut6(i));
                }
            }
        });
        d89Var63.h = "tg://settings/devices/terminate-sessions";
        final byte b41 = 16;
        d89 d89Var64 = new d89(v18.G1, on6.L0(2131748599), on6.L0(2131751414), R.drawable.msg2_devices, new Runnable() { // from class: b89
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
                        eVar2.presentFragment(new c91());
                        return;
                    case 20:
                        eVar2.presentFragment(new c91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new c91());
                        return;
                    case 23:
                        eVar2.presentFragment(new c91());
                        return;
                    case 24:
                        eVar2.presentFragment(new bd3());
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
                    } else if (ztc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ut6(i));
                }
            }
        });
        d89Var64.h = "tg://settings/devices/link-desktop";
        final byte b42 = 17;
        d89 d89Var65 = new d89(v18.d3, on6.L0(2131751636), R.drawable.msg2_data, new Runnable() { // from class: b89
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
                        eVar2.presentFragment(new c91());
                        return;
                    case 20:
                        eVar2.presentFragment(new c91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new c91());
                        return;
                    case 23:
                        eVar2.presentFragment(new c91());
                        return;
                    case 24:
                        eVar2.presentFragment(new bd3());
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
                    } else if (ztc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ut6(i));
                }
            }
        });
        d89Var65.h = "tg://settings/privacy/data-settings";
        final byte b43 = 18;
        d89 d89Var66 = new d89(v18.e3, on6.L0(2131751635), "usageSectionRow", on6.L0(2131751636), R.drawable.msg2_data, new Runnable() { // from class: b89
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
                        eVar2.presentFragment(new c91());
                        return;
                    case 20:
                        eVar2.presentFragment(new c91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new c91());
                        return;
                    case 23:
                        eVar2.presentFragment(new c91());
                        return;
                    case 24:
                        eVar2.presentFragment(new bd3());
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
                    } else if (ztc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ut6(i));
                }
            }
        });
        final byte b44 = 19;
        d89 d89Var67 = new d89(v18.f3, on6.L0(2131744340), on6.L0(2131751636), R.drawable.msg2_data, new Runnable() { // from class: b89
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
                        eVar2.presentFragment(new c91());
                        return;
                    case 20:
                        eVar2.presentFragment(new c91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new c91());
                        return;
                    case 23:
                        eVar2.presentFragment(new c91());
                        return;
                    case 24:
                        eVar2.presentFragment(new bd3());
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
                    } else if (ztc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ut6(i));
                }
            }
        });
        d89Var67.h = "tg://settings/data/storage";
        final byte b45 = 20;
        d89 d89Var68 = new d89(203, on6.L0(2131748745), "keepMediaRow", on6.L0(2131751636), on6.L0(2131744340), R.drawable.msg2_data, new Runnable() { // from class: b89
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
                        eVar2.presentFragment(new c91());
                        return;
                    case 20:
                        eVar2.presentFragment(new c91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new c91());
                        return;
                    case 23:
                        eVar2.presentFragment(new c91());
                        return;
                    case 24:
                        eVar2.presentFragment(new bd3());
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
                    } else if (ztc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ut6(i));
                }
            }
        });
        final byte b46 = 22;
        d89 d89Var69 = new d89(v18.h3, on6.L0(2131752034), "cacheRow", on6.L0(2131751636), on6.L0(2131744340), R.drawable.msg2_data, new Runnable() { // from class: b89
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
                        eVar2.presentFragment(new c91());
                        return;
                    case 20:
                        eVar2.presentFragment(new c91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new c91());
                        return;
                    case 23:
                        eVar2.presentFragment(new c91());
                        return;
                    case 24:
                        eVar2.presentFragment(new bd3());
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
                    } else if (ztc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ut6(i));
                }
            }
        });
        final byte b47 = 23;
        d89 d89Var70 = new d89(v18.i3, on6.L0(2131748456), "databaseRow", on6.L0(2131751636), on6.L0(2131744340), R.drawable.msg2_data, new Runnable() { // from class: b89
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
                        eVar2.presentFragment(new c91());
                        return;
                    case 20:
                        eVar2.presentFragment(new c91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new c91());
                        return;
                    case 23:
                        eVar2.presentFragment(new c91());
                        return;
                    case 24:
                        eVar2.presentFragment(new bd3());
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
                    } else if (ztc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ut6(i));
                }
            }
        });
        final byte b48 = 24;
        d89 d89Var71 = new d89(v18.j3, on6.L0(2131747973), on6.L0(2131751636), R.drawable.msg2_data, new Runnable() { // from class: b89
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
                        eVar2.presentFragment(new c91());
                        return;
                    case 20:
                        eVar2.presentFragment(new c91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new c91());
                        return;
                    case 23:
                        eVar2.presentFragment(new c91());
                        return;
                    case 24:
                        eVar2.presentFragment(new bd3());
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
                    } else if (ztc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ut6(i));
                }
            }
        });
        d89Var71.h = "tg://settings/data/usage";
        final byte b49 = 26;
        d89 d89Var72 = new d89(v18.k3, on6.L0(2131753753), "mediaDownloadSectionRow", on6.L0(2131751636), R.drawable.msg2_data, new Runnable() { // from class: b89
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
                        eVar2.presentFragment(new c91());
                        return;
                    case 20:
                        eVar2.presentFragment(new c91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new c91());
                        return;
                    case 23:
                        eVar2.presentFragment(new c91());
                        return;
                    case 24:
                        eVar2.presentFragment(new bd3());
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
                    } else if (ztc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ut6(i));
                }
            }
        });
        final byte b50 = 27;
        d89 d89Var73 = new d89(v18.l3, on6.L0(2131742303), on6.L0(2131751636), R.drawable.msg2_data, new Runnable() { // from class: b89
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
                        eVar2.presentFragment(new c91());
                        return;
                    case 20:
                        eVar2.presentFragment(new c91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new c91());
                        return;
                    case 23:
                        eVar2.presentFragment(new c91());
                        return;
                    case 24:
                        eVar2.presentFragment(new bd3());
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
                    } else if (ztc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ut6(i));
                }
            }
        });
        final byte b51 = 28;
        d89 d89Var74 = new d89(v18.m3, on6.L0(2131742305), on6.L0(2131751636), R.drawable.msg2_data, new Runnable() { // from class: b89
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
                        eVar2.presentFragment(new c91());
                        return;
                    case 20:
                        eVar2.presentFragment(new c91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new c91());
                        return;
                    case 23:
                        eVar2.presentFragment(new c91());
                        return;
                    case 24:
                        eVar2.presentFragment(new bd3());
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
                    } else if (ztc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ut6(i));
                }
            }
        });
        final byte b52 = 29;
        d89 d89Var75 = new d89(v18.n3, on6.L0(2131742304), on6.L0(2131751636), R.drawable.msg2_data, new Runnable() { // from class: b89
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
                        eVar2.presentFragment(new c91());
                        return;
                    case 20:
                        eVar2.presentFragment(new c91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new c91());
                        return;
                    case 23:
                        eVar2.presentFragment(new c91());
                        return;
                    case 24:
                        eVar2.presentFragment(new bd3());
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
                    } else if (ztc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ut6(i));
                }
            }
        });
        d89 d89Var76 = new d89(v18.o3, on6.L0(2131745714), "resetDownloadRow", on6.L0(2131751636), R.drawable.msg2_data, new c89(eVar, (byte) 0));
        d89Var76.h = "tg://settings/data/auto-download/reset";
        d89 d89Var77 = new d89(v18.r3, on6.L0(2131743958), "streamSectionRow", on6.L0(2131751636), R.drawable.msg2_data, new c89(eVar, (byte) 1));
        d89 d89Var78 = new d89(v18.s3, on6.L0(2131751103), "enableStreamRow", on6.L0(2131751636), R.drawable.msg2_data, new sh0(eVar, (byte) 7));
        d89 d89Var79 = new d89(v18.t3, on6.L0(2131752571), "callsSectionRow", on6.L0(2131751636), R.drawable.msg2_data, new sh0(eVar, (byte) 8));
        d89 d89Var80 = new d89(v18.u3, on6.L0(2131742747), "useLessDataForCallsRow", on6.L0(2131751636), R.drawable.msg2_data, new sh0(eVar, (byte) 9));
        d89Var80.h = "tg://settings/data/use-less-data";
        d89 d89Var81 = new d89(v18.v3, on6.L0(2131742776), "quickRepliesRow", on6.L0(2131751636), R.drawable.msg2_data, new sh0(eVar, (byte) 10));
        d89 d89Var82 = new d89(v18.w3, on6.L0(2131746207), on6.L0(2131751636), R.drawable.msg2_data, new sh0(eVar, (byte) 12));
        d89Var82.h = "tg://settings/data/proxy";
        d89 d89Var83 = new d89(v18.v1, on6.L0(2131746449), "clearDraftsRow", on6.L0(2131751636), R.drawable.msg2_data, new sh0(eVar, (byte) 13));
        d89Var83.h = "tg://settings/privacy/data-settings/delete-cloud-drafts";
        d89 d89Var84 = new d89(v18.y3, on6.L0(2131745533), "saveToGallerySectionRow", on6.L0(2131751636), R.drawable.msg2_data, new sh0(eVar, (byte) 14));
        d89 d89Var85 = new d89(v18.z3, on6.L0(2131745523), "saveToGalleryPeerRow", on6.L0(2131751636), on6.L0(2131745533), R.drawable.msg2_data, new sh0(eVar, (byte) 15));
        d89Var85.h = "tg://settings/data/save-to-photos/chats";
        d89 d89Var86 = new d89(v18.A3, on6.L0(2131745530), "saveToGalleryGroupsRow", on6.L0(2131751636), on6.L0(2131745533), R.drawable.msg2_data, new sh0(eVar, (byte) 16));
        d89Var86.h = "tg://settings/data/save-to-photos/groups";
        d89 d89Var87 = new d89(v18.B3, on6.L0(2131745532), "saveToGalleryChannelsRow", on6.L0(2131751636), on6.L0(2131745533), R.drawable.msg2_data, new sh0(eVar, (byte) 18));
        d89Var87.h = "tg://settings/data/save-to-photos/channels";
        d89 d89Var88 = new d89(v18.W4, on6.L0(2131752169), R.drawable.msg2_discussion, new sh0(eVar, (byte) 19));
        d89Var88.h = "tg://settings/appearance/themes";
        d89 d89Var89 = new d89(v18.X4, on6.L0(2131743711), "textSizeHeaderRow", on6.L0(2131752169), R.drawable.msg2_discussion, new sh0(eVar, (byte) 20));
        d89Var89.h = "tg://settings/appearance/text-size";
        d89 d89Var90 = new d89(v18.Y4, on6.L0(2131752525), on6.L0(2131752169), R.drawable.msg2_discussion, new sh0(eVar, (byte) 21));
        d89Var90.h = "tg://settings/appearance/wallpapers";
        d89 d89Var91 = new d89(v18.Z4, on6.L0(2131745136), null, on6.L0(2131752169), on6.L0(2131752203), R.drawable.msg2_discussion, new sh0(eVar, (byte) 22));
        d89 d89Var92 = new d89(v18.a5, on6.L0(2131745711), "resetRow", on6.L0(2131752169), on6.L0(2131752203), R.drawable.msg2_discussion, new sh0(eVar, (byte) 24));
        d89 d89Var93 = new d89(v18.c5, on6.L0(2131751970), "themeHeaderRow", on6.L0(2131752169), R.drawable.msg2_discussion, new sh0(eVar, (byte) 25));
        d89 d89Var94 = new d89(v18.p5, on6.L0(2131752853), null, on6.L0(2131752169), R.drawable.msg2_discussion, new sh0(eVar, (byte) 26));
        d89 d89Var95 = new d89(v18.q5, on6.L0(2131751671), "createNewThemeRow", on6.L0(2131752169), on6.L0(2131752853), R.drawable.msg2_discussion, new sh0(eVar, (byte) 27));
        d89Var95.h = "tg://settings/appearance/themes/create";
        d89 d89Var96 = new d89(v18.r5, on6.L0(2131752815), "bubbleRadiusHeaderRow", on6.L0(2131752169), R.drawable.msg2_discussion, new sh0(eVar, (byte) 29));
        d89Var96.h = "tg://settings/appearance/message-corners";
        final byte b53 = 0;
        d89 d89Var97 = new d89(v18.s5, on6.L0(2131752184), "chatListHeaderRow", on6.L0(2131752169), R.drawable.msg2_discussion, new Runnable() { // from class: x79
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
                        cyb.s(0, eVar2);
                        break;
                    case 3:
                        cyb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 15:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 16:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        k6b k6bVar = new k6b();
                        k6bVar.w = (byte) 6;
                        k6bVar.o0();
                        eVar2.presentFragment(k6bVar);
                        break;
                    case 19:
                        k6b k6bVar2 = new k6b();
                        k6bVar2.w = (byte) 2;
                        k6bVar2.o0();
                        eVar2.presentFragment(k6bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        k6b k6bVar3 = new k6b();
                        k6bVar3.w = (byte) 1;
                        k6bVar3.o0();
                        eVar2.presentFragment(k6bVar3);
                        break;
                    case 22:
                        k6b k6bVar4 = new k6b();
                        k6bVar4.w = (byte) 4;
                        k6bVar4.o0();
                        eVar2.presentFragment(k6bVar4);
                        break;
                    case 23:
                        k6b k6bVar5 = new k6b();
                        k6bVar5.w = (byte) 3;
                        k6bVar5.o0();
                        eVar2.presentFragment(k6bVar5);
                        break;
                    case 24:
                        k6b k6bVar6 = new k6b();
                        k6bVar6.w = (byte) 10;
                        k6bVar6.o0();
                        eVar2.presentFragment(k6bVar6);
                        break;
                    case 25:
                        k6b k6bVar7 = new k6b();
                        k6bVar7.w = (byte) 11;
                        k6bVar7.o0();
                        eVar2.presentFragment(k6bVar7);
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
        d89 d89Var98 = new d89(v18.t5, on6.L0(2131752181), "swipeGestureHeaderRow", on6.L0(2131752169), R.drawable.msg2_discussion, new Runnable() { // from class: x79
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
                        cyb.s(0, eVar2);
                        break;
                    case 3:
                        cyb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 15:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 16:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        k6b k6bVar = new k6b();
                        k6bVar.w = (byte) 6;
                        k6bVar.o0();
                        eVar2.presentFragment(k6bVar);
                        break;
                    case 19:
                        k6b k6bVar2 = new k6b();
                        k6bVar2.w = (byte) 2;
                        k6bVar2.o0();
                        eVar2.presentFragment(k6bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        k6b k6bVar3 = new k6b();
                        k6bVar3.w = (byte) 1;
                        k6bVar3.o0();
                        eVar2.presentFragment(k6bVar3);
                        break;
                    case 22:
                        k6b k6bVar4 = new k6b();
                        k6bVar4.w = (byte) 4;
                        k6bVar4.o0();
                        eVar2.presentFragment(k6bVar4);
                        break;
                    case 23:
                        k6b k6bVar5 = new k6b();
                        k6bVar5.w = (byte) 3;
                        k6bVar5.o0();
                        eVar2.presentFragment(k6bVar5);
                        break;
                    case 24:
                        k6b k6bVar6 = new k6b();
                        k6bVar6.w = (byte) 10;
                        k6bVar6.o0();
                        eVar2.presentFragment(k6bVar6);
                        break;
                    case 25:
                        k6b k6bVar7 = new k6b();
                        k6bVar7.w = (byte) 11;
                        k6bVar7.o0();
                        eVar2.presentFragment(k6bVar7);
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
        d89 d89Var99 = new d89(v18.u5, on6.L0(2131754225), "appIconHeaderRow", on6.L0(2131752169), R.drawable.msg2_discussion, new Runnable() { // from class: x79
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
                        cyb.s(0, eVar2);
                        break;
                    case 3:
                        cyb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 15:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 16:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        k6b k6bVar = new k6b();
                        k6bVar.w = (byte) 6;
                        k6bVar.o0();
                        eVar2.presentFragment(k6bVar);
                        break;
                    case 19:
                        k6b k6bVar2 = new k6b();
                        k6bVar2.w = (byte) 2;
                        k6bVar2.o0();
                        eVar2.presentFragment(k6bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        k6b k6bVar3 = new k6b();
                        k6bVar3.w = (byte) 1;
                        k6bVar3.o0();
                        eVar2.presentFragment(k6bVar3);
                        break;
                    case 22:
                        k6b k6bVar4 = new k6b();
                        k6bVar4.w = (byte) 4;
                        k6bVar4.o0();
                        eVar2.presentFragment(k6bVar4);
                        break;
                    case 23:
                        k6b k6bVar5 = new k6b();
                        k6bVar5.w = (byte) 3;
                        k6bVar5.o0();
                        eVar2.presentFragment(k6bVar5);
                        break;
                    case 24:
                        k6b k6bVar6 = new k6b();
                        k6bVar6.w = (byte) 10;
                        k6bVar6.o0();
                        eVar2.presentFragment(k6bVar6);
                        break;
                    case 25:
                        k6b k6bVar7 = new k6b();
                        k6bVar7.w = (byte) 11;
                        k6bVar7.o0();
                        eVar2.presentFragment(k6bVar7);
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
        d89Var99.h = "tg://settings/appearance/app-icon";
        final byte b56 = 3;
        d89 d89Var100 = new d89(v18.b5, on6.L0(2131753770), on6.L0(2131752169), R.drawable.msg2_discussion, new Runnable() { // from class: x79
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
                        cyb.s(0, eVar2);
                        break;
                    case 3:
                        cyb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 15:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 16:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        k6b k6bVar = new k6b();
                        k6bVar.w = (byte) 6;
                        k6bVar.o0();
                        eVar2.presentFragment(k6bVar);
                        break;
                    case 19:
                        k6b k6bVar2 = new k6b();
                        k6bVar2.w = (byte) 2;
                        k6bVar2.o0();
                        eVar2.presentFragment(k6bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        k6b k6bVar3 = new k6b();
                        k6bVar3.w = (byte) 1;
                        k6bVar3.o0();
                        eVar2.presentFragment(k6bVar3);
                        break;
                    case 22:
                        k6b k6bVar4 = new k6b();
                        k6bVar4.w = (byte) 4;
                        k6bVar4.o0();
                        eVar2.presentFragment(k6bVar4);
                        break;
                    case 23:
                        k6b k6bVar5 = new k6b();
                        k6bVar5.w = (byte) 3;
                        k6bVar5.o0();
                        eVar2.presentFragment(k6bVar5);
                        break;
                    case 24:
                        k6b k6bVar6 = new k6b();
                        k6bVar6.w = (byte) 10;
                        k6bVar6.o0();
                        eVar2.presentFragment(k6bVar6);
                        break;
                    case 25:
                        k6b k6bVar7 = new k6b();
                        k6bVar7.w = (byte) 11;
                        k6bVar7.o0();
                        eVar2.presentFragment(k6bVar7);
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
        d89 d89Var101 = new d89(v18.y5, on6.L0(2131747859), "nextMediaTapRow", on6.L0(2131752169), R.drawable.msg2_discussion, new Runnable() { // from class: x79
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
                        cyb.s(0, eVar2);
                        break;
                    case 3:
                        cyb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 15:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 16:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        k6b k6bVar = new k6b();
                        k6bVar.w = (byte) 6;
                        k6bVar.o0();
                        eVar2.presentFragment(k6bVar);
                        break;
                    case 19:
                        k6b k6bVar2 = new k6b();
                        k6bVar2.w = (byte) 2;
                        k6bVar2.o0();
                        eVar2.presentFragment(k6bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        k6b k6bVar3 = new k6b();
                        k6bVar3.w = (byte) 1;
                        k6bVar3.o0();
                        eVar2.presentFragment(k6bVar3);
                        break;
                    case 22:
                        k6b k6bVar4 = new k6b();
                        k6bVar4.w = (byte) 4;
                        k6bVar4.o0();
                        eVar2.presentFragment(k6bVar4);
                        break;
                    case 23:
                        k6b k6bVar5 = new k6b();
                        k6bVar5.w = (byte) 3;
                        k6bVar5.o0();
                        eVar2.presentFragment(k6bVar5);
                        break;
                    case 24:
                        k6b k6bVar6 = new k6b();
                        k6bVar6.w = (byte) 10;
                        k6bVar6.o0();
                        eVar2.presentFragment(k6bVar6);
                        break;
                    case 25:
                        k6b k6bVar7 = new k6b();
                        k6bVar7.w = (byte) 11;
                        k6bVar7.o0();
                        eVar2.presentFragment(k6bVar7);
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
        d89Var101.h = "tg://settings/appearance/tap-for-next-media";
        final byte b58 = 6;
        d89 d89Var102 = new d89(v18.x5, on6.L0(2131746033), "raiseToListenRow", on6.L0(2131752169), R.drawable.msg2_discussion, new Runnable() { // from class: x79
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
                        cyb.s(0, eVar2);
                        break;
                    case 3:
                        cyb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 15:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 16:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        k6b k6bVar = new k6b();
                        k6bVar.w = (byte) 6;
                        k6bVar.o0();
                        eVar2.presentFragment(k6bVar);
                        break;
                    case 19:
                        k6b k6bVar2 = new k6b();
                        k6bVar2.w = (byte) 2;
                        k6bVar2.o0();
                        eVar2.presentFragment(k6bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        k6b k6bVar3 = new k6b();
                        k6bVar3.w = (byte) 1;
                        k6bVar3.o0();
                        eVar2.presentFragment(k6bVar3);
                        break;
                    case 22:
                        k6b k6bVar4 = new k6b();
                        k6bVar4.w = (byte) 4;
                        k6bVar4.o0();
                        eVar2.presentFragment(k6bVar4);
                        break;
                    case 23:
                        k6b k6bVar5 = new k6b();
                        k6bVar5.w = (byte) 3;
                        k6bVar5.o0();
                        eVar2.presentFragment(k6bVar5);
                        break;
                    case 24:
                        k6b k6bVar6 = new k6b();
                        k6bVar6.w = (byte) 10;
                        k6bVar6.o0();
                        eVar2.presentFragment(k6bVar6);
                        break;
                    case 25:
                        k6b k6bVar7 = new k6b();
                        k6bVar7.w = (byte) 11;
                        k6bVar7.o0();
                        eVar2.presentFragment(k6bVar7);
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
        d89Var102.h = "tg://settings/data/raise-to-listen";
        final byte b59 = 7;
        d89 d89Var103 = new d89(v18.g5, on6.L0(2131746031), "raiseToSpeakRow", on6.L0(2131752169), R.drawable.msg2_discussion, new Runnable() { // from class: x79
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
                        cyb.s(0, eVar2);
                        break;
                    case 3:
                        cyb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 15:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 16:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        k6b k6bVar = new k6b();
                        k6bVar.w = (byte) 6;
                        k6bVar.o0();
                        eVar2.presentFragment(k6bVar);
                        break;
                    case 19:
                        k6b k6bVar2 = new k6b();
                        k6bVar2.w = (byte) 2;
                        k6bVar2.o0();
                        eVar2.presentFragment(k6bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        k6b k6bVar3 = new k6b();
                        k6bVar3.w = (byte) 1;
                        k6bVar3.o0();
                        eVar2.presentFragment(k6bVar3);
                        break;
                    case 22:
                        k6b k6bVar4 = new k6b();
                        k6bVar4.w = (byte) 4;
                        k6bVar4.o0();
                        eVar2.presentFragment(k6bVar4);
                        break;
                    case 23:
                        k6b k6bVar5 = new k6b();
                        k6bVar5.w = (byte) 3;
                        k6bVar5.o0();
                        eVar2.presentFragment(k6bVar5);
                        break;
                    case 24:
                        k6b k6bVar6 = new k6b();
                        k6bVar6.w = (byte) 10;
                        k6bVar6.o0();
                        eVar2.presentFragment(k6bVar6);
                        break;
                    case 25:
                        k6b k6bVar7 = new k6b();
                        k6bVar7.w = (byte) 11;
                        k6bVar7.o0();
                        eVar2.presentFragment(k6bVar7);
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
        d89Var103.h = "tg://settings/data/raise-to-speak";
        final byte b60 = 8;
        d89 d89Var104 = new d89(v18.w5, on6.L0(2131747038), "pauseOnMediaRow", on6.L0(2131752169), R.drawable.msg2_discussion, new Runnable() { // from class: x79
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
                        cyb.s(0, eVar2);
                        break;
                    case 3:
                        cyb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 15:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 16:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        k6b k6bVar = new k6b();
                        k6bVar.w = (byte) 6;
                        k6bVar.o0();
                        eVar2.presentFragment(k6bVar);
                        break;
                    case 19:
                        k6b k6bVar2 = new k6b();
                        k6bVar2.w = (byte) 2;
                        k6bVar2.o0();
                        eVar2.presentFragment(k6bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        k6b k6bVar3 = new k6b();
                        k6bVar3.w = (byte) 1;
                        k6bVar3.o0();
                        eVar2.presentFragment(k6bVar3);
                        break;
                    case 22:
                        k6b k6bVar4 = new k6b();
                        k6bVar4.w = (byte) 4;
                        k6bVar4.o0();
                        eVar2.presentFragment(k6bVar4);
                        break;
                    case 23:
                        k6b k6bVar5 = new k6b();
                        k6bVar5.w = (byte) 3;
                        k6bVar5.o0();
                        eVar2.presentFragment(k6bVar5);
                        break;
                    case 24:
                        k6b k6bVar6 = new k6b();
                        k6bVar6.w = (byte) 10;
                        k6bVar6.o0();
                        eVar2.presentFragment(k6bVar6);
                        break;
                    case 25:
                        k6b k6bVar7 = new k6b();
                        k6bVar7.w = (byte) 11;
                        k6bVar7.o0();
                        eVar2.presentFragment(k6bVar7);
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
        d89Var104.h = "tg://settings/data/pause-music";
        final byte b61 = 10;
        d89 d89Var105 = new d89(v18.v5, on6.L0(2131748114), "bluetoothScoRow", on6.L0(2131752169), R.drawable.msg2_discussion, new Runnable() { // from class: x79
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
                        cyb.s(0, eVar2);
                        break;
                    case 3:
                        cyb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 15:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 16:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        k6b k6bVar = new k6b();
                        k6bVar.w = (byte) 6;
                        k6bVar.o0();
                        eVar2.presentFragment(k6bVar);
                        break;
                    case 19:
                        k6b k6bVar2 = new k6b();
                        k6bVar2.w = (byte) 2;
                        k6bVar2.o0();
                        eVar2.presentFragment(k6bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        k6b k6bVar3 = new k6b();
                        k6bVar3.w = (byte) 1;
                        k6bVar3.o0();
                        eVar2.presentFragment(k6bVar3);
                        break;
                    case 22:
                        k6b k6bVar4 = new k6b();
                        k6bVar4.w = (byte) 4;
                        k6bVar4.o0();
                        eVar2.presentFragment(k6bVar4);
                        break;
                    case 23:
                        k6b k6bVar5 = new k6b();
                        k6bVar5.w = (byte) 3;
                        k6bVar5.o0();
                        eVar2.presentFragment(k6bVar5);
                        break;
                    case 24:
                        k6b k6bVar6 = new k6b();
                        k6bVar6.w = (byte) 10;
                        k6bVar6.o0();
                        eVar2.presentFragment(k6bVar6);
                        break;
                    case 25:
                        k6b k6bVar7 = new k6b();
                        k6bVar7.w = (byte) 11;
                        k6bVar7.o0();
                        eVar2.presentFragment(k6bVar7);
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
        d89 d89Var106 = new d89(v18.e5, on6.L0(2131751397), "directShareRow", on6.L0(2131752169), R.drawable.msg2_discussion, new Runnable() { // from class: x79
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
                        cyb.s(0, eVar2);
                        break;
                    case 3:
                        cyb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 15:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 16:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        k6b k6bVar = new k6b();
                        k6bVar.w = (byte) 6;
                        k6bVar.o0();
                        eVar2.presentFragment(k6bVar);
                        break;
                    case 19:
                        k6b k6bVar2 = new k6b();
                        k6bVar2.w = (byte) 2;
                        k6bVar2.o0();
                        eVar2.presentFragment(k6bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        k6b k6bVar3 = new k6b();
                        k6bVar3.w = (byte) 1;
                        k6bVar3.o0();
                        eVar2.presentFragment(k6bVar3);
                        break;
                    case 22:
                        k6b k6bVar4 = new k6b();
                        k6bVar4.w = (byte) 4;
                        k6bVar4.o0();
                        eVar2.presentFragment(k6bVar4);
                        break;
                    case 23:
                        k6b k6bVar5 = new k6b();
                        k6bVar5.w = (byte) 3;
                        k6bVar5.o0();
                        eVar2.presentFragment(k6bVar5);
                        break;
                    case 24:
                        k6b k6bVar6 = new k6b();
                        k6bVar6.w = (byte) 10;
                        k6bVar6.o0();
                        eVar2.presentFragment(k6bVar6);
                        break;
                    case 25:
                        k6b k6bVar7 = new k6b();
                        k6bVar7.w = (byte) 11;
                        k6bVar7.o0();
                        eVar2.presentFragment(k6bVar7);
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
        d89 d89Var107 = new d89(v18.h5, on6.L0(2131745230), "sendByEnterRow", on6.L0(2131752169), R.drawable.msg2_discussion, new Runnable() { // from class: x79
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
                        cyb.s(0, eVar2);
                        break;
                    case 3:
                        cyb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 15:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 16:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        k6b k6bVar = new k6b();
                        k6bVar.w = (byte) 6;
                        k6bVar.o0();
                        eVar2.presentFragment(k6bVar);
                        break;
                    case 19:
                        k6b k6bVar2 = new k6b();
                        k6bVar2.w = (byte) 2;
                        k6bVar2.o0();
                        eVar2.presentFragment(k6bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        k6b k6bVar3 = new k6b();
                        k6bVar3.w = (byte) 1;
                        k6bVar3.o0();
                        eVar2.presentFragment(k6bVar3);
                        break;
                    case 22:
                        k6b k6bVar4 = new k6b();
                        k6bVar4.w = (byte) 4;
                        k6bVar4.o0();
                        eVar2.presentFragment(k6bVar4);
                        break;
                    case 23:
                        k6b k6bVar5 = new k6b();
                        k6bVar5.w = (byte) 3;
                        k6bVar5.o0();
                        eVar2.presentFragment(k6bVar5);
                        break;
                    case 24:
                        k6b k6bVar6 = new k6b();
                        k6bVar6.w = (byte) 10;
                        k6bVar6.o0();
                        eVar2.presentFragment(k6bVar6);
                        break;
                    case 25:
                        k6b k6bVar7 = new k6b();
                        k6bVar7.w = (byte) 11;
                        k6bVar7.o0();
                        eVar2.presentFragment(k6bVar7);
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
        d89 d89Var108 = new d89(v18.o5, on6.L0(2131751326), "distanceRow", on6.L0(2131752169), R.drawable.msg2_discussion, new Runnable() { // from class: x79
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
                        cyb.s(0, eVar2);
                        break;
                    case 3:
                        cyb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 15:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 16:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        k6b k6bVar = new k6b();
                        k6bVar.w = (byte) 6;
                        k6bVar.o0();
                        eVar2.presentFragment(k6bVar);
                        break;
                    case 19:
                        k6b k6bVar2 = new k6b();
                        k6bVar2.w = (byte) 2;
                        k6bVar2.o0();
                        eVar2.presentFragment(k6bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        k6b k6bVar3 = new k6b();
                        k6bVar3.w = (byte) 1;
                        k6bVar3.o0();
                        eVar2.presentFragment(k6bVar3);
                        break;
                    case 22:
                        k6b k6bVar4 = new k6b();
                        k6bVar4.w = (byte) 4;
                        k6bVar4.o0();
                        eVar2.presentFragment(k6bVar4);
                        break;
                    case 23:
                        k6b k6bVar5 = new k6b();
                        k6bVar5.w = (byte) 3;
                        k6bVar5.o0();
                        eVar2.presentFragment(k6bVar5);
                        break;
                    case 24:
                        k6b k6bVar6 = new k6b();
                        k6bVar6.w = (byte) 10;
                        k6bVar6.o0();
                        eVar2.presentFragment(k6bVar6);
                        break;
                    case 25:
                        k6b k6bVar7 = new k6b();
                        k6bVar7.w = (byte) 11;
                        k6bVar7.o0();
                        eVar2.presentFragment(k6bVar7);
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
        d89 d89Var109 = new d89(1000, on6.L0(2131744828), on6.L0(2131752169), R.drawable.msg2_speech, new Runnable() { // from class: x79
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
                        cyb.s(0, eVar2);
                        break;
                    case 3:
                        cyb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 15:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 16:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        k6b k6bVar = new k6b();
                        k6bVar.w = (byte) 6;
                        k6bVar.o0();
                        eVar2.presentFragment(k6bVar);
                        break;
                    case 19:
                        k6b k6bVar2 = new k6b();
                        k6bVar2.w = (byte) 2;
                        k6bVar2.o0();
                        eVar2.presentFragment(k6bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        k6b k6bVar3 = new k6b();
                        k6bVar3.w = (byte) 1;
                        k6bVar3.o0();
                        eVar2.presentFragment(k6bVar3);
                        break;
                    case 22:
                        k6b k6bVar4 = new k6b();
                        k6bVar4.w = (byte) 4;
                        k6bVar4.o0();
                        eVar2.presentFragment(k6bVar4);
                        break;
                    case 23:
                        k6b k6bVar5 = new k6b();
                        k6bVar5.w = (byte) 3;
                        k6bVar5.o0();
                        eVar2.presentFragment(k6bVar5);
                        break;
                    case 24:
                        k6b k6bVar6 = new k6b();
                        k6bVar6.w = (byte) 10;
                        k6bVar6.o0();
                        eVar2.presentFragment(k6bVar6);
                        break;
                    case 25:
                        k6b k6bVar7 = new k6b();
                        k6bVar7.w = (byte) 11;
                        k6bVar7.o0();
                        eVar2.presentFragment(k6bVar7);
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
        d89 d89Var110 = new d89(1001, on6.L0(2131744825), null, on6.L0(2131752169), on6.L0(2131744828), R.drawable.msg2_speech, new Runnable() { // from class: x79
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
                        cyb.s(0, eVar2);
                        break;
                    case 3:
                        cyb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 15:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 16:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        k6b k6bVar = new k6b();
                        k6bVar.w = (byte) 6;
                        k6bVar.o0();
                        eVar2.presentFragment(k6bVar);
                        break;
                    case 19:
                        k6b k6bVar2 = new k6b();
                        k6bVar2.w = (byte) 2;
                        k6bVar2.o0();
                        eVar2.presentFragment(k6bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        k6b k6bVar3 = new k6b();
                        k6bVar3.w = (byte) 1;
                        k6bVar3.o0();
                        eVar2.presentFragment(k6bVar3);
                        break;
                    case 22:
                        k6b k6bVar4 = new k6b();
                        k6bVar4.w = (byte) 4;
                        k6bVar4.o0();
                        eVar2.presentFragment(k6bVar4);
                        break;
                    case 23:
                        k6b k6bVar5 = new k6b();
                        k6bVar5.w = (byte) 3;
                        k6bVar5.o0();
                        eVar2.presentFragment(k6bVar5);
                        break;
                    case 24:
                        k6b k6bVar6 = new k6b();
                        k6bVar6.w = (byte) 10;
                        k6bVar6.o0();
                        eVar2.presentFragment(k6bVar6);
                        break;
                    case 25:
                        k6b k6bVar7 = new k6b();
                        k6bVar7.w = (byte) 11;
                        k6bVar7.o0();
                        eVar2.presentFragment(k6bVar7);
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
        d89 d89Var111 = new d89(1002, on6.L0(2131744859), null, on6.L0(2131752169), on6.L0(2131744828), R.drawable.msg2_speech, new Runnable() { // from class: x79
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
                        cyb.s(0, eVar2);
                        break;
                    case 3:
                        cyb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 15:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 16:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        k6b k6bVar = new k6b();
                        k6bVar.w = (byte) 6;
                        k6bVar.o0();
                        eVar2.presentFragment(k6bVar);
                        break;
                    case 19:
                        k6b k6bVar2 = new k6b();
                        k6bVar2.w = (byte) 2;
                        k6bVar2.o0();
                        eVar2.presentFragment(k6bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        k6b k6bVar3 = new k6b();
                        k6bVar3.w = (byte) 1;
                        k6bVar3.o0();
                        eVar2.presentFragment(k6bVar3);
                        break;
                    case 22:
                        k6b k6bVar4 = new k6b();
                        k6bVar4.w = (byte) 4;
                        k6bVar4.o0();
                        eVar2.presentFragment(k6bVar4);
                        break;
                    case 23:
                        k6b k6bVar5 = new k6b();
                        k6bVar5.w = (byte) 3;
                        k6bVar5.o0();
                        eVar2.presentFragment(k6bVar5);
                        break;
                    case 24:
                        k6b k6bVar6 = new k6b();
                        k6bVar6.w = (byte) 10;
                        k6bVar6.o0();
                        eVar2.presentFragment(k6bVar6);
                        break;
                    case 25:
                        k6b k6bVar7 = new k6b();
                        k6bVar7.w = (byte) 11;
                        k6bVar7.o0();
                        eVar2.presentFragment(k6bVar7);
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
        d89 d89Var112 = new d89(1003, on6.L0(2131744833), null, on6.L0(2131752169), on6.L0(2131744828), R.drawable.msg2_speech, new Runnable() { // from class: x79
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
                        cyb.s(0, eVar2);
                        break;
                    case 3:
                        cyb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 15:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 16:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        k6b k6bVar = new k6b();
                        k6bVar.w = (byte) 6;
                        k6bVar.o0();
                        eVar2.presentFragment(k6bVar);
                        break;
                    case 19:
                        k6b k6bVar2 = new k6b();
                        k6bVar2.w = (byte) 2;
                        k6bVar2.o0();
                        eVar2.presentFragment(k6bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        k6b k6bVar3 = new k6b();
                        k6bVar3.w = (byte) 1;
                        k6bVar3.o0();
                        eVar2.presentFragment(k6bVar3);
                        break;
                    case 22:
                        k6b k6bVar4 = new k6b();
                        k6bVar4.w = (byte) 4;
                        k6bVar4.o0();
                        eVar2.presentFragment(k6bVar4);
                        break;
                    case 23:
                        k6b k6bVar5 = new k6b();
                        k6bVar5.w = (byte) 3;
                        k6bVar5.o0();
                        eVar2.presentFragment(k6bVar5);
                        break;
                    case 24:
                        k6b k6bVar6 = new k6b();
                        k6bVar6.w = (byte) 10;
                        k6bVar6.o0();
                        eVar2.presentFragment(k6bVar6);
                        break;
                    case 25:
                        k6b k6bVar7 = new k6b();
                        k6bVar7.w = (byte) 11;
                        k6bVar7.o0();
                        eVar2.presentFragment(k6bVar7);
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
        d89 d89Var113 = new d89(1004, on6.L0(2131744841), null, on6.L0(2131752169), on6.L0(2131744828), R.drawable.msg2_speech, new Runnable() { // from class: x79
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
                        cyb.s(0, eVar2);
                        break;
                    case 3:
                        cyb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 15:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 16:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        k6b k6bVar = new k6b();
                        k6bVar.w = (byte) 6;
                        k6bVar.o0();
                        eVar2.presentFragment(k6bVar);
                        break;
                    case 19:
                        k6b k6bVar2 = new k6b();
                        k6bVar2.w = (byte) 2;
                        k6bVar2.o0();
                        eVar2.presentFragment(k6bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        k6b k6bVar3 = new k6b();
                        k6bVar3.w = (byte) 1;
                        k6bVar3.o0();
                        eVar2.presentFragment(k6bVar3);
                        break;
                    case 22:
                        k6b k6bVar4 = new k6b();
                        k6bVar4.w = (byte) 4;
                        k6bVar4.o0();
                        eVar2.presentFragment(k6bVar4);
                        break;
                    case 23:
                        k6b k6bVar5 = new k6b();
                        k6bVar5.w = (byte) 3;
                        k6bVar5.o0();
                        eVar2.presentFragment(k6bVar5);
                        break;
                    case 24:
                        k6b k6bVar6 = new k6b();
                        k6bVar6.w = (byte) 10;
                        k6bVar6.o0();
                        eVar2.presentFragment(k6bVar6);
                        break;
                    case 25:
                        k6b k6bVar7 = new k6b();
                        k6bVar7.w = (byte) 11;
                        k6bVar7.o0();
                        eVar2.presentFragment(k6bVar7);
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
        d89 d89Var114 = new d89(1005, on6.L0(2131744860), null, on6.L0(2131752169), on6.L0(2131744828), R.drawable.msg2_speech, new Runnable() { // from class: x79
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
                        cyb.s(0, eVar2);
                        break;
                    case 3:
                        cyb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 15:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 16:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        k6b k6bVar = new k6b();
                        k6bVar.w = (byte) 6;
                        k6bVar.o0();
                        eVar2.presentFragment(k6bVar);
                        break;
                    case 19:
                        k6b k6bVar2 = new k6b();
                        k6bVar2.w = (byte) 2;
                        k6bVar2.o0();
                        eVar2.presentFragment(k6bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        k6b k6bVar3 = new k6b();
                        k6bVar3.w = (byte) 1;
                        k6bVar3.o0();
                        eVar2.presentFragment(k6bVar3);
                        break;
                    case 22:
                        k6b k6bVar4 = new k6b();
                        k6bVar4.w = (byte) 4;
                        k6bVar4.o0();
                        eVar2.presentFragment(k6bVar4);
                        break;
                    case 23:
                        k6b k6bVar5 = new k6b();
                        k6bVar5.w = (byte) 3;
                        k6bVar5.o0();
                        eVar2.presentFragment(k6bVar5);
                        break;
                    case 24:
                        k6b k6bVar6 = new k6b();
                        k6bVar6.w = (byte) 10;
                        k6bVar6.o0();
                        eVar2.presentFragment(k6bVar6);
                        break;
                    case 25:
                        k6b k6bVar7 = new k6b();
                        k6bVar7.w = (byte) 11;
                        k6bVar7.o0();
                        eVar2.presentFragment(k6bVar7);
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
        d89 d89Var115 = new d89(1006, on6.L0(2131744858), null, on6.L0(2131752169), on6.L0(2131744828), R.drawable.msg2_speech, new Runnable() { // from class: x79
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
                        cyb.s(0, eVar2);
                        break;
                    case 3:
                        cyb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 15:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 16:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        k6b k6bVar = new k6b();
                        k6bVar.w = (byte) 6;
                        k6bVar.o0();
                        eVar2.presentFragment(k6bVar);
                        break;
                    case 19:
                        k6b k6bVar2 = new k6b();
                        k6bVar2.w = (byte) 2;
                        k6bVar2.o0();
                        eVar2.presentFragment(k6bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        k6b k6bVar3 = new k6b();
                        k6bVar3.w = (byte) 1;
                        k6bVar3.o0();
                        eVar2.presentFragment(k6bVar3);
                        break;
                    case 22:
                        k6b k6bVar4 = new k6b();
                        k6bVar4.w = (byte) 4;
                        k6bVar4.o0();
                        eVar2.presentFragment(k6bVar4);
                        break;
                    case 23:
                        k6b k6bVar5 = new k6b();
                        k6bVar5.w = (byte) 3;
                        k6bVar5.o0();
                        eVar2.presentFragment(k6bVar5);
                        break;
                    case 24:
                        k6b k6bVar6 = new k6b();
                        k6bVar6.w = (byte) 10;
                        k6bVar6.o0();
                        eVar2.presentFragment(k6bVar6);
                        break;
                    case 25:
                        k6b k6bVar7 = new k6b();
                        k6bVar7.w = (byte) 11;
                        k6bVar7.o0();
                        eVar2.presentFragment(k6bVar7);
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
        d89 d89Var116 = new d89(1007, on6.L0(2131744802), null, on6.L0(2131752169), on6.L0(2131744828), R.drawable.msg2_speech, new Runnable() { // from class: x79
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
                        cyb.s(0, eVar2);
                        break;
                    case 3:
                        cyb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 15:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 16:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        k6b k6bVar = new k6b();
                        k6bVar.w = (byte) 6;
                        k6bVar.o0();
                        eVar2.presentFragment(k6bVar);
                        break;
                    case 19:
                        k6b k6bVar2 = new k6b();
                        k6bVar2.w = (byte) 2;
                        k6bVar2.o0();
                        eVar2.presentFragment(k6bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        k6b k6bVar3 = new k6b();
                        k6bVar3.w = (byte) 1;
                        k6bVar3.o0();
                        eVar2.presentFragment(k6bVar3);
                        break;
                    case 22:
                        k6b k6bVar4 = new k6b();
                        k6bVar4.w = (byte) 4;
                        k6bVar4.o0();
                        eVar2.presentFragment(k6bVar4);
                        break;
                    case 23:
                        k6b k6bVar5 = new k6b();
                        k6bVar5.w = (byte) 3;
                        k6bVar5.o0();
                        eVar2.presentFragment(k6bVar5);
                        break;
                    case 24:
                        k6b k6bVar6 = new k6b();
                        k6bVar6.w = (byte) 10;
                        k6bVar6.o0();
                        eVar2.presentFragment(k6bVar6);
                        break;
                    case 25:
                        k6b k6bVar7 = new k6b();
                        k6bVar7.w = (byte) 11;
                        k6bVar7.o0();
                        eVar2.presentFragment(k6bVar7);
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
        d89 d89Var117 = new d89(1008, on6.L0(2131744800), null, on6.L0(2131752169), on6.L0(2131744828), R.drawable.msg2_speech, new Runnable() { // from class: x79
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
                        cyb.s(0, eVar2);
                        break;
                    case 3:
                        cyb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 15:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 16:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        k6b k6bVar = new k6b();
                        k6bVar.w = (byte) 6;
                        k6bVar.o0();
                        eVar2.presentFragment(k6bVar);
                        break;
                    case 19:
                        k6b k6bVar2 = new k6b();
                        k6bVar2.w = (byte) 2;
                        k6bVar2.o0();
                        eVar2.presentFragment(k6bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        k6b k6bVar3 = new k6b();
                        k6bVar3.w = (byte) 1;
                        k6bVar3.o0();
                        eVar2.presentFragment(k6bVar3);
                        break;
                    case 22:
                        k6b k6bVar4 = new k6b();
                        k6bVar4.w = (byte) 4;
                        k6bVar4.o0();
                        eVar2.presentFragment(k6bVar4);
                        break;
                    case 23:
                        k6b k6bVar5 = new k6b();
                        k6bVar5.w = (byte) 3;
                        k6bVar5.o0();
                        eVar2.presentFragment(k6bVar5);
                        break;
                    case 24:
                        k6b k6bVar6 = new k6b();
                        k6bVar6.w = (byte) 10;
                        k6bVar6.o0();
                        eVar2.presentFragment(k6bVar6);
                        break;
                    case 25:
                        k6b k6bVar7 = new k6b();
                        k6bVar7.w = (byte) 11;
                        k6bVar7.o0();
                        eVar2.presentFragment(k6bVar7);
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
        d89 d89Var118 = new d89(1009, on6.L0(2131744804), null, on6.L0(2131752169), on6.L0(2131744828), R.drawable.msg2_speech, new Runnable() { // from class: x79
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
                        cyb.s(0, eVar2);
                        break;
                    case 3:
                        cyb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 15:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 16:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        k6b k6bVar = new k6b();
                        k6bVar.w = (byte) 6;
                        k6bVar.o0();
                        eVar2.presentFragment(k6bVar);
                        break;
                    case 19:
                        k6b k6bVar2 = new k6b();
                        k6bVar2.w = (byte) 2;
                        k6bVar2.o0();
                        eVar2.presentFragment(k6bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        k6b k6bVar3 = new k6b();
                        k6bVar3.w = (byte) 1;
                        k6bVar3.o0();
                        eVar2.presentFragment(k6bVar3);
                        break;
                    case 22:
                        k6b k6bVar4 = new k6b();
                        k6bVar4.w = (byte) 4;
                        k6bVar4.o0();
                        eVar2.presentFragment(k6bVar4);
                        break;
                    case 23:
                        k6b k6bVar5 = new k6b();
                        k6bVar5.w = (byte) 3;
                        k6bVar5.o0();
                        eVar2.presentFragment(k6bVar5);
                        break;
                    case 24:
                        k6b k6bVar6 = new k6b();
                        k6bVar6.w = (byte) 10;
                        k6bVar6.o0();
                        eVar2.presentFragment(k6bVar6);
                        break;
                    case 25:
                        k6b k6bVar7 = new k6b();
                        k6bVar7.w = (byte) 11;
                        k6bVar7.o0();
                        eVar2.presentFragment(k6bVar7);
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
        d89 d89Var119 = new d89(600, on6.L0(2131744381), R.drawable.msg2_sticker, new Runnable() { // from class: x79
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
                        cyb.s(0, eVar2);
                        break;
                    case 3:
                        cyb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 15:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 16:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        k6b k6bVar = new k6b();
                        k6bVar.w = (byte) 6;
                        k6bVar.o0();
                        eVar2.presentFragment(k6bVar);
                        break;
                    case 19:
                        k6b k6bVar2 = new k6b();
                        k6bVar2.w = (byte) 2;
                        k6bVar2.o0();
                        eVar2.presentFragment(k6bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        k6b k6bVar3 = new k6b();
                        k6bVar3.w = (byte) 1;
                        k6bVar3.o0();
                        eVar2.presentFragment(k6bVar3);
                        break;
                    case 22:
                        k6b k6bVar4 = new k6b();
                        k6bVar4.w = (byte) 4;
                        k6bVar4.o0();
                        eVar2.presentFragment(k6bVar4);
                        break;
                    case 23:
                        k6b k6bVar5 = new k6b();
                        k6bVar5.w = (byte) 3;
                        k6bVar5.o0();
                        eVar2.presentFragment(k6bVar5);
                        break;
                    case 24:
                        k6b k6bVar6 = new k6b();
                        k6bVar6.w = (byte) 10;
                        k6bVar6.o0();
                        eVar2.presentFragment(k6bVar6);
                        break;
                    case 25:
                        k6b k6bVar7 = new k6b();
                        k6bVar7.w = (byte) 11;
                        k6bVar7.o0();
                        eVar2.presentFragment(k6bVar7);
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
        d89Var119.h = "tg://settings/appearance/stickers-and-emoji";
        final byte b76 = 27;
        d89 d89Var120 = new d89(601, on6.L0(2131743922), "suggestRow", on6.L0(2131744381), R.drawable.msg2_sticker, new Runnable() { // from class: x79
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
                        cyb.s(0, eVar2);
                        break;
                    case 3:
                        cyb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 15:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 16:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        k6b k6bVar = new k6b();
                        k6bVar.w = (byte) 6;
                        k6bVar.o0();
                        eVar2.presentFragment(k6bVar);
                        break;
                    case 19:
                        k6b k6bVar2 = new k6b();
                        k6bVar2.w = (byte) 2;
                        k6bVar2.o0();
                        eVar2.presentFragment(k6bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        k6b k6bVar3 = new k6b();
                        k6bVar3.w = (byte) 1;
                        k6bVar3.o0();
                        eVar2.presentFragment(k6bVar3);
                        break;
                    case 22:
                        k6b k6bVar4 = new k6b();
                        k6bVar4.w = (byte) 4;
                        k6bVar4.o0();
                        eVar2.presentFragment(k6bVar4);
                        break;
                    case 23:
                        k6b k6bVar5 = new k6b();
                        k6bVar5.w = (byte) 3;
                        k6bVar5.o0();
                        eVar2.presentFragment(k6bVar5);
                        break;
                    case 24:
                        k6b k6bVar6 = new k6b();
                        k6bVar6.w = (byte) 10;
                        k6bVar6.o0();
                        eVar2.presentFragment(k6bVar6);
                        break;
                    case 25:
                        k6b k6bVar7 = new k6b();
                        k6bVar7.w = (byte) 11;
                        k6bVar7.o0();
                        eVar2.presentFragment(k6bVar7);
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
        d89 d89Var121 = new d89(602, on6.L0(2131750792), "featuredStickersHeaderRow", on6.L0(2131744381), R.drawable.msg2_sticker, new Runnable() { // from class: x79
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
                        cyb.s(0, eVar2);
                        break;
                    case 3:
                        cyb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 15:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 16:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        k6b k6bVar = new k6b();
                        k6bVar.w = (byte) 6;
                        k6bVar.o0();
                        eVar2.presentFragment(k6bVar);
                        break;
                    case 19:
                        k6b k6bVar2 = new k6b();
                        k6bVar2.w = (byte) 2;
                        k6bVar2.o0();
                        eVar2.presentFragment(k6bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        k6b k6bVar3 = new k6b();
                        k6bVar3.w = (byte) 1;
                        k6bVar3.o0();
                        eVar2.presentFragment(k6bVar3);
                        break;
                    case 22:
                        k6b k6bVar4 = new k6b();
                        k6bVar4.w = (byte) 4;
                        k6bVar4.o0();
                        eVar2.presentFragment(k6bVar4);
                        break;
                    case 23:
                        k6b k6bVar5 = new k6b();
                        k6bVar5.w = (byte) 3;
                        k6bVar5.o0();
                        eVar2.presentFragment(k6bVar5);
                        break;
                    case 24:
                        k6b k6bVar6 = new k6b();
                        k6bVar6.w = (byte) 10;
                        k6bVar6.o0();
                        eVar2.presentFragment(k6bVar6);
                        break;
                    case 25:
                        k6b k6bVar7 = new k6b();
                        k6bVar7.w = (byte) 11;
                        k6bVar7.o0();
                        eVar2.presentFragment(k6bVar7);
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
        d89 d89Var122 = new d89(603, on6.L0(2131748361), null, on6.L0(2131744381), R.drawable.msg2_sticker, new Runnable() { // from class: y79
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b78;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        m09 m09Var = new m09(eVar2, 0, false);
                        m09Var.A0();
                        eVar2.showDialog(m09Var);
                        break;
                    case 1:
                        m09 m09Var2 = new m09(eVar2, 11, false);
                        m09Var2.A0();
                        eVar2.showDialog(m09Var2);
                        break;
                    case 2:
                        m09 m09Var3 = new m09(eVar2, 1, false);
                        m09Var3.A0();
                        eVar2.showDialog(m09Var3);
                        break;
                    case 3:
                        m09 m09Var4 = new m09(eVar2, 2, false);
                        m09Var4.A0();
                        eVar2.showDialog(m09Var4);
                        break;
                    case 4:
                        m09 m09Var5 = new m09(eVar2, 8, false);
                        m09Var5.A0();
                        eVar2.showDialog(m09Var5);
                        break;
                    case 5:
                        m09 m09Var6 = new m09(eVar2, 3, false);
                        m09Var6.A0();
                        eVar2.showDialog(m09Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        m09 m09Var7 = new m09(eVar2, 4, false);
                        m09Var7.A0();
                        eVar2.showDialog(m09Var7);
                        break;
                    case 8:
                        m09 m09Var8 = new m09(eVar2, 5, false);
                        m09Var8.A0();
                        eVar2.showDialog(m09Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        m09 m09Var9 = new m09(eVar2, 9, false);
                        m09Var9.A0();
                        eVar2.showDialog(m09Var9);
                        break;
                    case 11:
                        m09 m09Var10 = new m09(eVar2, 6, false);
                        m09Var10.A0();
                        eVar2.showDialog(m09Var10);
                        break;
                    case 12:
                        m09 m09Var11 = new m09(eVar2, 7, false);
                        m09Var11.A0();
                        eVar2.showDialog(m09Var11);
                        break;
                    case 13:
                        m09 m09Var12 = new m09(eVar2, 10, false);
                        m09Var12.A0();
                        eVar2.showDialog(m09Var12);
                        break;
                    case 14:
                        m09 m09Var13 = new m09(eVar2, 12, false);
                        m09Var13.A0();
                        eVar2.showDialog(m09Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new nk6());
                        break;
                    case 16:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.h0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new ht(0));
                        break;
                    case 18:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(3);
                        nk6Var2.h0(1);
                        break;
                    case 19:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.i0(3);
                        nk6Var3.h0(2);
                        break;
                    case 20:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.i0(28700);
                        nk6Var5.h0(16388);
                        break;
                    case 23:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        nk6Var6.i0(28700);
                        nk6Var6.h0(8200);
                        break;
                    case 24:
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(28700);
                        nk6Var7.h0(4112);
                        break;
                    case 25:
                        nk6 nk6Var8 = new nk6();
                        eVar2.presentFragment(nk6Var8);
                        nk6Var8.h0(360928);
                        break;
                    case 26:
                        nk6 nk6Var9 = new nk6();
                        eVar2.presentFragment(nk6Var9);
                        nk6Var9.i0(360928);
                        nk6Var9.h0(32);
                        break;
                    case 27:
                        nk6 nk6Var10 = new nk6();
                        eVar2.presentFragment(nk6Var10);
                        nk6Var10.i0(360928);
                        nk6Var10.h0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new ht(1));
                        break;
                    default:
                        nk6 nk6Var11 = new nk6();
                        eVar2.presentFragment(nk6Var11);
                        nk6Var11.i0(360928);
                        nk6Var11.h0(128);
                        break;
                }
            }
        });
        final byte b79 = 17;
        d89 d89Var123 = new d89(604, on6.L0(2131754113), null, on6.L0(2131744381), R.drawable.msg2_sticker, new Runnable() { // from class: y79
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b79;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        m09 m09Var = new m09(eVar2, 0, false);
                        m09Var.A0();
                        eVar2.showDialog(m09Var);
                        break;
                    case 1:
                        m09 m09Var2 = new m09(eVar2, 11, false);
                        m09Var2.A0();
                        eVar2.showDialog(m09Var2);
                        break;
                    case 2:
                        m09 m09Var3 = new m09(eVar2, 1, false);
                        m09Var3.A0();
                        eVar2.showDialog(m09Var3);
                        break;
                    case 3:
                        m09 m09Var4 = new m09(eVar2, 2, false);
                        m09Var4.A0();
                        eVar2.showDialog(m09Var4);
                        break;
                    case 4:
                        m09 m09Var5 = new m09(eVar2, 8, false);
                        m09Var5.A0();
                        eVar2.showDialog(m09Var5);
                        break;
                    case 5:
                        m09 m09Var6 = new m09(eVar2, 3, false);
                        m09Var6.A0();
                        eVar2.showDialog(m09Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        m09 m09Var7 = new m09(eVar2, 4, false);
                        m09Var7.A0();
                        eVar2.showDialog(m09Var7);
                        break;
                    case 8:
                        m09 m09Var8 = new m09(eVar2, 5, false);
                        m09Var8.A0();
                        eVar2.showDialog(m09Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        m09 m09Var9 = new m09(eVar2, 9, false);
                        m09Var9.A0();
                        eVar2.showDialog(m09Var9);
                        break;
                    case 11:
                        m09 m09Var10 = new m09(eVar2, 6, false);
                        m09Var10.A0();
                        eVar2.showDialog(m09Var10);
                        break;
                    case 12:
                        m09 m09Var11 = new m09(eVar2, 7, false);
                        m09Var11.A0();
                        eVar2.showDialog(m09Var11);
                        break;
                    case 13:
                        m09 m09Var12 = new m09(eVar2, 10, false);
                        m09Var12.A0();
                        eVar2.showDialog(m09Var12);
                        break;
                    case 14:
                        m09 m09Var13 = new m09(eVar2, 12, false);
                        m09Var13.A0();
                        eVar2.showDialog(m09Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new nk6());
                        break;
                    case 16:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.h0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new ht(0));
                        break;
                    case 18:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(3);
                        nk6Var2.h0(1);
                        break;
                    case 19:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.i0(3);
                        nk6Var3.h0(2);
                        break;
                    case 20:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.i0(28700);
                        nk6Var5.h0(16388);
                        break;
                    case 23:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        nk6Var6.i0(28700);
                        nk6Var6.h0(8200);
                        break;
                    case 24:
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(28700);
                        nk6Var7.h0(4112);
                        break;
                    case 25:
                        nk6 nk6Var8 = new nk6();
                        eVar2.presentFragment(nk6Var8);
                        nk6Var8.h0(360928);
                        break;
                    case 26:
                        nk6 nk6Var9 = new nk6();
                        eVar2.presentFragment(nk6Var9);
                        nk6Var9.i0(360928);
                        nk6Var9.h0(32);
                        break;
                    case 27:
                        nk6 nk6Var10 = new nk6();
                        eVar2.presentFragment(nk6Var10);
                        nk6Var10.i0(360928);
                        nk6Var10.h0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new ht(1));
                        break;
                    default:
                        nk6 nk6Var11 = new nk6();
                        eVar2.presentFragment(nk6Var11);
                        nk6Var11.i0(360928);
                        nk6Var11.h0(128);
                        break;
                }
            }
        });
        d89Var123.h = "tg://settings/appearance/stickers-and-emoji/archived";
        final byte b80 = 28;
        d89 d89Var124 = new d89(605, on6.L0(2131754118), null, on6.L0(2131744381), R.drawable.msg2_sticker, new Runnable() { // from class: y79
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b80;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        m09 m09Var = new m09(eVar2, 0, false);
                        m09Var.A0();
                        eVar2.showDialog(m09Var);
                        break;
                    case 1:
                        m09 m09Var2 = new m09(eVar2, 11, false);
                        m09Var2.A0();
                        eVar2.showDialog(m09Var2);
                        break;
                    case 2:
                        m09 m09Var3 = new m09(eVar2, 1, false);
                        m09Var3.A0();
                        eVar2.showDialog(m09Var3);
                        break;
                    case 3:
                        m09 m09Var4 = new m09(eVar2, 2, false);
                        m09Var4.A0();
                        eVar2.showDialog(m09Var4);
                        break;
                    case 4:
                        m09 m09Var5 = new m09(eVar2, 8, false);
                        m09Var5.A0();
                        eVar2.showDialog(m09Var5);
                        break;
                    case 5:
                        m09 m09Var6 = new m09(eVar2, 3, false);
                        m09Var6.A0();
                        eVar2.showDialog(m09Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        m09 m09Var7 = new m09(eVar2, 4, false);
                        m09Var7.A0();
                        eVar2.showDialog(m09Var7);
                        break;
                    case 8:
                        m09 m09Var8 = new m09(eVar2, 5, false);
                        m09Var8.A0();
                        eVar2.showDialog(m09Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        m09 m09Var9 = new m09(eVar2, 9, false);
                        m09Var9.A0();
                        eVar2.showDialog(m09Var9);
                        break;
                    case 11:
                        m09 m09Var10 = new m09(eVar2, 6, false);
                        m09Var10.A0();
                        eVar2.showDialog(m09Var10);
                        break;
                    case 12:
                        m09 m09Var11 = new m09(eVar2, 7, false);
                        m09Var11.A0();
                        eVar2.showDialog(m09Var11);
                        break;
                    case 13:
                        m09 m09Var12 = new m09(eVar2, 10, false);
                        m09Var12.A0();
                        eVar2.showDialog(m09Var12);
                        break;
                    case 14:
                        m09 m09Var13 = new m09(eVar2, 12, false);
                        m09Var13.A0();
                        eVar2.showDialog(m09Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new nk6());
                        break;
                    case 16:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.h0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new ht(0));
                        break;
                    case 18:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(3);
                        nk6Var2.h0(1);
                        break;
                    case 19:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.i0(3);
                        nk6Var3.h0(2);
                        break;
                    case 20:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.i0(28700);
                        nk6Var5.h0(16388);
                        break;
                    case 23:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        nk6Var6.i0(28700);
                        nk6Var6.h0(8200);
                        break;
                    case 24:
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(28700);
                        nk6Var7.h0(4112);
                        break;
                    case 25:
                        nk6 nk6Var8 = new nk6();
                        eVar2.presentFragment(nk6Var8);
                        nk6Var8.h0(360928);
                        break;
                    case 26:
                        nk6 nk6Var9 = new nk6();
                        eVar2.presentFragment(nk6Var9);
                        nk6Var9.i0(360928);
                        nk6Var9.h0(32);
                        break;
                    case 27:
                        nk6 nk6Var10 = new nk6();
                        eVar2.presentFragment(nk6Var10);
                        nk6Var10.i0(360928);
                        nk6Var10.h0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new ht(1));
                        break;
                    default:
                        nk6 nk6Var11 = new nk6();
                        eVar2.presentFragment(nk6Var11);
                        nk6Var11.i0(360928);
                        nk6Var11.h0(128);
                        break;
                }
            }
        });
        final byte b81 = 9;
        d89 d89Var125 = new d89(606, on6.L0(2131748716), "largeEmojiRow", on6.L0(2131744381), R.drawable.msg2_sticker, new Runnable() { // from class: z79
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b81;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.i0(360928);
                        nk6Var.h0(256);
                        break;
                    case 1:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(360928);
                        nk6Var2.h0(32768);
                        break;
                    case 2:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.h0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(1024);
                        break;
                    case 5:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.h0(2048);
                        break;
                    case 6:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        while (true) {
                            ArrayList arrayList = nk6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((hk6) arrayList.get(i)).f) {
                                nk6Var6.b.j1(new rh(nk6Var6, i, (byte) 12));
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
                        eVar2.showDialog(ek.R(eVar2, null));
                        break;
                    case 12:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131743760, null));
                        break;
                    case 13:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131746389, null));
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
                        eVar2.presentFragment(PasscodeActivity.u0());
                        break;
                    case 19:
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(3);
                        nk6Var7.h0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        m39 m39Var = new m39();
                        m39Var.getMessagesController().F0(true);
                        eVar2.presentFragment(m39Var);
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
        d89Var125.h = "tg://settings/appearance/stickers-and-emoji/emoji/large";
        final byte b82 = 19;
        d89 d89Var126 = new d89(607, on6.L0(2131748404), null, on6.L0(2131746674), on6.L0(2131748532), R.drawable.msg2_battery, new Runnable() { // from class: z79
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b82;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.i0(360928);
                        nk6Var.h0(256);
                        break;
                    case 1:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(360928);
                        nk6Var2.h0(32768);
                        break;
                    case 2:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.h0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(1024);
                        break;
                    case 5:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.h0(2048);
                        break;
                    case 6:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        while (true) {
                            ArrayList arrayList = nk6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((hk6) arrayList.get(i)).f) {
                                nk6Var6.b.j1(new rh(nk6Var6, i, (byte) 12));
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
                        eVar2.showDialog(ek.R(eVar2, null));
                        break;
                    case 12:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131743760, null));
                        break;
                    case 13:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131746389, null));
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
                        eVar2.presentFragment(PasscodeActivity.u0());
                        break;
                    case 19:
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(3);
                        nk6Var7.h0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        m39 m39Var = new m39();
                        m39Var.getMessagesController().F0(true);
                        eVar2.presentFragment(m39Var);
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
        d89 d89Var127 = new d89(608, on6.L0(2131751155), null, on6.L0(2131744381), R.drawable.input_smile, new Runnable() { // from class: b89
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
                        eVar2.presentFragment(new c91());
                        return;
                    case 20:
                        eVar2.presentFragment(new c91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new c91());
                        return;
                    case 23:
                        eVar2.presentFragment(new c91());
                        return;
                    case 24:
                        eVar2.presentFragment(new bd3());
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
                    } else if (ztc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ut6(i));
                }
            }
        });
        d89Var127.h = "tg://settings/appearance/stickers-and-emoji/emoji";
        final byte b84 = 10;
        d89 d89Var128 = new d89(609, on6.L0(2131743936), "suggestAnimatedEmojiRow", on6.L0(2131744381), on6.L0(2131751155), R.drawable.input_smile, new Runnable() { // from class: b89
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
                        eVar2.presentFragment(new c91());
                        return;
                    case 20:
                        eVar2.presentFragment(new c91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new c91());
                        return;
                    case 23:
                        eVar2.presentFragment(new c91());
                        return;
                    case 24:
                        eVar2.presentFragment(new bd3());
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
                    } else if (ztc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ut6(i));
                }
            }
        });
        d89Var128.h = "tg://settings/appearance/stickers-and-emoji/emoji/suggest";
        final byte b85 = 21;
        d89 d89Var129 = new d89(610, on6.L0(2131750794), "featuredStickersHeaderRow", on6.L0(2131744381), on6.L0(2131751155), R.drawable.input_smile, new Runnable() { // from class: b89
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
                        eVar2.presentFragment(new c91());
                        return;
                    case 20:
                        eVar2.presentFragment(new c91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new c91());
                        return;
                    case 23:
                        eVar2.presentFragment(new c91());
                        return;
                    case 24:
                        eVar2.presentFragment(new bd3());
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
                    } else if (ztc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ut6(i));
                }
            }
        });
        d89 d89Var130 = new d89(611, on6.L0(2131751309), null, on6.L0(2131744381), R.drawable.msg2_sticker, new c89(eVar, (byte) 2));
        d89Var130.h = "tg://settings/appearance/stickers-and-emoji/emoji/quick-reaction";
        d89 d89Var131 = new d89(700, on6.L0(2131750650), null, R.drawable.msg2_folder, new sh0(eVar, (byte) 17));
        d89Var131.h = "tg://settings/folders";
        final byte b86 = 9;
        d89 d89Var132 = new d89(701, on6.L0(2131751675), "createFilterRow", on6.L0(2131750650), R.drawable.msg2_folder, new Runnable() { // from class: x79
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
                        cyb.s(0, eVar2);
                        break;
                    case 3:
                        cyb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 15:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 16:
                        eVar2.presentFragment(new k6b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        k6b k6bVar = new k6b();
                        k6bVar.w = (byte) 6;
                        k6bVar.o0();
                        eVar2.presentFragment(k6bVar);
                        break;
                    case 19:
                        k6b k6bVar2 = new k6b();
                        k6bVar2.w = (byte) 2;
                        k6bVar2.o0();
                        eVar2.presentFragment(k6bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        k6b k6bVar3 = new k6b();
                        k6bVar3.w = (byte) 1;
                        k6bVar3.o0();
                        eVar2.presentFragment(k6bVar3);
                        break;
                    case 22:
                        k6b k6bVar4 = new k6b();
                        k6bVar4.w = (byte) 4;
                        k6bVar4.o0();
                        eVar2.presentFragment(k6bVar4);
                        break;
                    case 23:
                        k6b k6bVar5 = new k6b();
                        k6bVar5.w = (byte) 3;
                        k6bVar5.o0();
                        eVar2.presentFragment(k6bVar5);
                        break;
                    case 24:
                        k6b k6bVar6 = new k6b();
                        k6bVar6.w = (byte) 10;
                        k6bVar6.o0();
                        eVar2.presentFragment(k6bVar6);
                        break;
                    case 25:
                        k6b k6bVar7 = new k6b();
                        k6bVar7.w = (byte) 11;
                        k6bVar7.o0();
                        eVar2.presentFragment(k6bVar7);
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
        d89Var132.h = "tg://settings/folders/create";
        if (F(currentAccount, -1)) {
            d89Var5 = d89Var132;
            d89Var6 = d89Var123;
            d89Var7 = d89Var125;
            final byte b87 = 20;
            d89Var8 = d89Var127;
            d89Var9 = new d89(800, on6.L0(2131743751), R.drawable.msg_settings_premium, new Runnable() { // from class: x79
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
                            cyb.s(0, eVar2);
                            break;
                        case 3:
                            cyb.s(1, eVar2);
                            break;
                        case 5:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 9:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 14:
                            eVar2.presentFragment(new k6b());
                            break;
                        case 15:
                            eVar2.presentFragment(new k6b());
                            break;
                        case 16:
                            eVar2.presentFragment(new k6b());
                            break;
                        case 17:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 18:
                            k6b k6bVar = new k6b();
                            k6bVar.w = (byte) 6;
                            k6bVar.o0();
                            eVar2.presentFragment(k6bVar);
                            break;
                        case 19:
                            k6b k6bVar2 = new k6b();
                            k6bVar2.w = (byte) 2;
                            k6bVar2.o0();
                            eVar2.presentFragment(k6bVar2);
                            break;
                        case 20:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            break;
                        case 21:
                            k6b k6bVar3 = new k6b();
                            k6bVar3.w = (byte) 1;
                            k6bVar3.o0();
                            eVar2.presentFragment(k6bVar3);
                            break;
                        case 22:
                            k6b k6bVar4 = new k6b();
                            k6bVar4.w = (byte) 4;
                            k6bVar4.o0();
                            eVar2.presentFragment(k6bVar4);
                            break;
                        case 23:
                            k6b k6bVar5 = new k6b();
                            k6bVar5.w = (byte) 3;
                            k6bVar5.o0();
                            eVar2.presentFragment(k6bVar5);
                            break;
                        case 24:
                            k6b k6bVar6 = new k6b();
                            k6bVar6.w = (byte) 10;
                            k6bVar6.o0();
                            eVar2.presentFragment(k6bVar6);
                            break;
                        case 25:
                            k6b k6bVar7 = new k6b();
                            k6bVar7.w = (byte) 11;
                            k6bVar7.o0();
                            eVar2.presentFragment(k6bVar7);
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
            d89Var5 = d89Var132;
            d89Var6 = d89Var123;
            d89Var7 = d89Var125;
            d89Var8 = d89Var127;
            d89Var9 = null;
        }
        final byte b88 = 0;
        d89 d89Var133 = F(currentAccount, 0) ? new d89(801, on6.L0(2131746606), on6.L0(2131743751), R.drawable.msg_settings_premium, new Runnable() { // from class: y79
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b88;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        m09 m09Var = new m09(eVar2, 0, false);
                        m09Var.A0();
                        eVar2.showDialog(m09Var);
                        break;
                    case 1:
                        m09 m09Var2 = new m09(eVar2, 11, false);
                        m09Var2.A0();
                        eVar2.showDialog(m09Var2);
                        break;
                    case 2:
                        m09 m09Var3 = new m09(eVar2, 1, false);
                        m09Var3.A0();
                        eVar2.showDialog(m09Var3);
                        break;
                    case 3:
                        m09 m09Var4 = new m09(eVar2, 2, false);
                        m09Var4.A0();
                        eVar2.showDialog(m09Var4);
                        break;
                    case 4:
                        m09 m09Var5 = new m09(eVar2, 8, false);
                        m09Var5.A0();
                        eVar2.showDialog(m09Var5);
                        break;
                    case 5:
                        m09 m09Var6 = new m09(eVar2, 3, false);
                        m09Var6.A0();
                        eVar2.showDialog(m09Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        m09 m09Var7 = new m09(eVar2, 4, false);
                        m09Var7.A0();
                        eVar2.showDialog(m09Var7);
                        break;
                    case 8:
                        m09 m09Var8 = new m09(eVar2, 5, false);
                        m09Var8.A0();
                        eVar2.showDialog(m09Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        m09 m09Var9 = new m09(eVar2, 9, false);
                        m09Var9.A0();
                        eVar2.showDialog(m09Var9);
                        break;
                    case 11:
                        m09 m09Var10 = new m09(eVar2, 6, false);
                        m09Var10.A0();
                        eVar2.showDialog(m09Var10);
                        break;
                    case 12:
                        m09 m09Var11 = new m09(eVar2, 7, false);
                        m09Var11.A0();
                        eVar2.showDialog(m09Var11);
                        break;
                    case 13:
                        m09 m09Var12 = new m09(eVar2, 10, false);
                        m09Var12.A0();
                        eVar2.showDialog(m09Var12);
                        break;
                    case 14:
                        m09 m09Var13 = new m09(eVar2, 12, false);
                        m09Var13.A0();
                        eVar2.showDialog(m09Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new nk6());
                        break;
                    case 16:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.h0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new ht(0));
                        break;
                    case 18:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(3);
                        nk6Var2.h0(1);
                        break;
                    case 19:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.i0(3);
                        nk6Var3.h0(2);
                        break;
                    case 20:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.i0(28700);
                        nk6Var5.h0(16388);
                        break;
                    case 23:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        nk6Var6.i0(28700);
                        nk6Var6.h0(8200);
                        break;
                    case 24:
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(28700);
                        nk6Var7.h0(4112);
                        break;
                    case 25:
                        nk6 nk6Var8 = new nk6();
                        eVar2.presentFragment(nk6Var8);
                        nk6Var8.h0(360928);
                        break;
                    case 26:
                        nk6 nk6Var9 = new nk6();
                        eVar2.presentFragment(nk6Var9);
                        nk6Var9.i0(360928);
                        nk6Var9.h0(32);
                        break;
                    case 27:
                        nk6 nk6Var10 = new nk6();
                        eVar2.presentFragment(nk6Var10);
                        nk6Var10.i0(360928);
                        nk6Var10.h0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new ht(1));
                        break;
                    default:
                        nk6 nk6Var11 = new nk6();
                        eVar2.presentFragment(nk6Var11);
                        nk6Var11.i0(360928);
                        nk6Var11.h0(128);
                        break;
                }
            }
        }) : null;
        if (F(currentAccount, 11)) {
            b = 1;
            d89Var10 = new d89(802, on6.L0(2131746615), on6.L0(2131743751), R.drawable.msg_settings_premium, new Runnable() { // from class: y79
                @Override // java.lang.Runnable
                public final void run() {
                    byte b122 = b;
                    e eVar2 = eVar;
                    switch (b122) {
                        case 0:
                            m09 m09Var = new m09(eVar2, 0, false);
                            m09Var.A0();
                            eVar2.showDialog(m09Var);
                            break;
                        case 1:
                            m09 m09Var2 = new m09(eVar2, 11, false);
                            m09Var2.A0();
                            eVar2.showDialog(m09Var2);
                            break;
                        case 2:
                            m09 m09Var3 = new m09(eVar2, 1, false);
                            m09Var3.A0();
                            eVar2.showDialog(m09Var3);
                            break;
                        case 3:
                            m09 m09Var4 = new m09(eVar2, 2, false);
                            m09Var4.A0();
                            eVar2.showDialog(m09Var4);
                            break;
                        case 4:
                            m09 m09Var5 = new m09(eVar2, 8, false);
                            m09Var5.A0();
                            eVar2.showDialog(m09Var5);
                            break;
                        case 5:
                            m09 m09Var6 = new m09(eVar2, 3, false);
                            m09Var6.A0();
                            eVar2.showDialog(m09Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            m09 m09Var7 = new m09(eVar2, 4, false);
                            m09Var7.A0();
                            eVar2.showDialog(m09Var7);
                            break;
                        case 8:
                            m09 m09Var8 = new m09(eVar2, 5, false);
                            m09Var8.A0();
                            eVar2.showDialog(m09Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            m09 m09Var9 = new m09(eVar2, 9, false);
                            m09Var9.A0();
                            eVar2.showDialog(m09Var9);
                            break;
                        case 11:
                            m09 m09Var10 = new m09(eVar2, 6, false);
                            m09Var10.A0();
                            eVar2.showDialog(m09Var10);
                            break;
                        case 12:
                            m09 m09Var11 = new m09(eVar2, 7, false);
                            m09Var11.A0();
                            eVar2.showDialog(m09Var11);
                            break;
                        case 13:
                            m09 m09Var12 = new m09(eVar2, 10, false);
                            m09Var12.A0();
                            eVar2.showDialog(m09Var12);
                            break;
                        case 14:
                            m09 m09Var13 = new m09(eVar2, 12, false);
                            m09Var13.A0();
                            eVar2.showDialog(m09Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new nk6());
                            break;
                        case 16:
                            nk6 nk6Var = new nk6();
                            eVar2.presentFragment(nk6Var);
                            nk6Var.h0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new ht(0));
                            break;
                        case 18:
                            nk6 nk6Var2 = new nk6();
                            eVar2.presentFragment(nk6Var2);
                            nk6Var2.i0(3);
                            nk6Var2.h0(1);
                            break;
                        case 19:
                            nk6 nk6Var3 = new nk6();
                            eVar2.presentFragment(nk6Var3);
                            nk6Var3.i0(3);
                            nk6Var3.h0(2);
                            break;
                        case 20:
                            nk6 nk6Var4 = new nk6();
                            eVar2.presentFragment(nk6Var4);
                            nk6Var4.h0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            nk6 nk6Var5 = new nk6();
                            eVar2.presentFragment(nk6Var5);
                            nk6Var5.i0(28700);
                            nk6Var5.h0(16388);
                            break;
                        case 23:
                            nk6 nk6Var6 = new nk6();
                            eVar2.presentFragment(nk6Var6);
                            nk6Var6.i0(28700);
                            nk6Var6.h0(8200);
                            break;
                        case 24:
                            nk6 nk6Var7 = new nk6();
                            eVar2.presentFragment(nk6Var7);
                            nk6Var7.i0(28700);
                            nk6Var7.h0(4112);
                            break;
                        case 25:
                            nk6 nk6Var8 = new nk6();
                            eVar2.presentFragment(nk6Var8);
                            nk6Var8.h0(360928);
                            break;
                        case 26:
                            nk6 nk6Var9 = new nk6();
                            eVar2.presentFragment(nk6Var9);
                            nk6Var9.i0(360928);
                            nk6Var9.h0(32);
                            break;
                        case 27:
                            nk6 nk6Var10 = new nk6();
                            eVar2.presentFragment(nk6Var10);
                            nk6Var10.i0(360928);
                            nk6Var10.h0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new ht(1));
                            break;
                        default:
                            nk6 nk6Var11 = new nk6();
                            eVar2.presentFragment(nk6Var11);
                            nk6Var11.i0(360928);
                            nk6Var11.h0(128);
                            break;
                    }
                }
            });
        } else {
            b = 1;
            d89Var10 = null;
        }
        if (F(currentAccount, b)) {
            b2 = 2;
            d89Var11 = new d89(803, on6.L0(2131746572), on6.L0(2131743751), R.drawable.msg_settings_premium, new Runnable() { // from class: y79
                @Override // java.lang.Runnable
                public final void run() {
                    byte b122 = b2;
                    e eVar2 = eVar;
                    switch (b122) {
                        case 0:
                            m09 m09Var = new m09(eVar2, 0, false);
                            m09Var.A0();
                            eVar2.showDialog(m09Var);
                            break;
                        case 1:
                            m09 m09Var2 = new m09(eVar2, 11, false);
                            m09Var2.A0();
                            eVar2.showDialog(m09Var2);
                            break;
                        case 2:
                            m09 m09Var3 = new m09(eVar2, 1, false);
                            m09Var3.A0();
                            eVar2.showDialog(m09Var3);
                            break;
                        case 3:
                            m09 m09Var4 = new m09(eVar2, 2, false);
                            m09Var4.A0();
                            eVar2.showDialog(m09Var4);
                            break;
                        case 4:
                            m09 m09Var5 = new m09(eVar2, 8, false);
                            m09Var5.A0();
                            eVar2.showDialog(m09Var5);
                            break;
                        case 5:
                            m09 m09Var6 = new m09(eVar2, 3, false);
                            m09Var6.A0();
                            eVar2.showDialog(m09Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            m09 m09Var7 = new m09(eVar2, 4, false);
                            m09Var7.A0();
                            eVar2.showDialog(m09Var7);
                            break;
                        case 8:
                            m09 m09Var8 = new m09(eVar2, 5, false);
                            m09Var8.A0();
                            eVar2.showDialog(m09Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            m09 m09Var9 = new m09(eVar2, 9, false);
                            m09Var9.A0();
                            eVar2.showDialog(m09Var9);
                            break;
                        case 11:
                            m09 m09Var10 = new m09(eVar2, 6, false);
                            m09Var10.A0();
                            eVar2.showDialog(m09Var10);
                            break;
                        case 12:
                            m09 m09Var11 = new m09(eVar2, 7, false);
                            m09Var11.A0();
                            eVar2.showDialog(m09Var11);
                            break;
                        case 13:
                            m09 m09Var12 = new m09(eVar2, 10, false);
                            m09Var12.A0();
                            eVar2.showDialog(m09Var12);
                            break;
                        case 14:
                            m09 m09Var13 = new m09(eVar2, 12, false);
                            m09Var13.A0();
                            eVar2.showDialog(m09Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new nk6());
                            break;
                        case 16:
                            nk6 nk6Var = new nk6();
                            eVar2.presentFragment(nk6Var);
                            nk6Var.h0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new ht(0));
                            break;
                        case 18:
                            nk6 nk6Var2 = new nk6();
                            eVar2.presentFragment(nk6Var2);
                            nk6Var2.i0(3);
                            nk6Var2.h0(1);
                            break;
                        case 19:
                            nk6 nk6Var3 = new nk6();
                            eVar2.presentFragment(nk6Var3);
                            nk6Var3.i0(3);
                            nk6Var3.h0(2);
                            break;
                        case 20:
                            nk6 nk6Var4 = new nk6();
                            eVar2.presentFragment(nk6Var4);
                            nk6Var4.h0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            nk6 nk6Var5 = new nk6();
                            eVar2.presentFragment(nk6Var5);
                            nk6Var5.i0(28700);
                            nk6Var5.h0(16388);
                            break;
                        case 23:
                            nk6 nk6Var6 = new nk6();
                            eVar2.presentFragment(nk6Var6);
                            nk6Var6.i0(28700);
                            nk6Var6.h0(8200);
                            break;
                        case 24:
                            nk6 nk6Var7 = new nk6();
                            eVar2.presentFragment(nk6Var7);
                            nk6Var7.i0(28700);
                            nk6Var7.h0(4112);
                            break;
                        case 25:
                            nk6 nk6Var8 = new nk6();
                            eVar2.presentFragment(nk6Var8);
                            nk6Var8.h0(360928);
                            break;
                        case 26:
                            nk6 nk6Var9 = new nk6();
                            eVar2.presentFragment(nk6Var9);
                            nk6Var9.i0(360928);
                            nk6Var9.h0(32);
                            break;
                        case 27:
                            nk6 nk6Var10 = new nk6();
                            eVar2.presentFragment(nk6Var10);
                            nk6Var10.i0(360928);
                            nk6Var10.h0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new ht(1));
                            break;
                        default:
                            nk6 nk6Var11 = new nk6();
                            eVar2.presentFragment(nk6Var11);
                            nk6Var11.i0(360928);
                            nk6Var11.h0(128);
                            break;
                    }
                }
            });
        } else {
            b2 = 2;
            d89Var11 = null;
        }
        if (F(currentAccount, b2)) {
            final byte b89 = 3;
            d89Var12 = new d89(804, on6.L0(2131746620), on6.L0(2131743751), R.drawable.msg_settings_premium, new Runnable() { // from class: y79
                @Override // java.lang.Runnable
                public final void run() {
                    byte b122 = b89;
                    e eVar2 = eVar;
                    switch (b122) {
                        case 0:
                            m09 m09Var = new m09(eVar2, 0, false);
                            m09Var.A0();
                            eVar2.showDialog(m09Var);
                            break;
                        case 1:
                            m09 m09Var2 = new m09(eVar2, 11, false);
                            m09Var2.A0();
                            eVar2.showDialog(m09Var2);
                            break;
                        case 2:
                            m09 m09Var3 = new m09(eVar2, 1, false);
                            m09Var3.A0();
                            eVar2.showDialog(m09Var3);
                            break;
                        case 3:
                            m09 m09Var4 = new m09(eVar2, 2, false);
                            m09Var4.A0();
                            eVar2.showDialog(m09Var4);
                            break;
                        case 4:
                            m09 m09Var5 = new m09(eVar2, 8, false);
                            m09Var5.A0();
                            eVar2.showDialog(m09Var5);
                            break;
                        case 5:
                            m09 m09Var6 = new m09(eVar2, 3, false);
                            m09Var6.A0();
                            eVar2.showDialog(m09Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            m09 m09Var7 = new m09(eVar2, 4, false);
                            m09Var7.A0();
                            eVar2.showDialog(m09Var7);
                            break;
                        case 8:
                            m09 m09Var8 = new m09(eVar2, 5, false);
                            m09Var8.A0();
                            eVar2.showDialog(m09Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            m09 m09Var9 = new m09(eVar2, 9, false);
                            m09Var9.A0();
                            eVar2.showDialog(m09Var9);
                            break;
                        case 11:
                            m09 m09Var10 = new m09(eVar2, 6, false);
                            m09Var10.A0();
                            eVar2.showDialog(m09Var10);
                            break;
                        case 12:
                            m09 m09Var11 = new m09(eVar2, 7, false);
                            m09Var11.A0();
                            eVar2.showDialog(m09Var11);
                            break;
                        case 13:
                            m09 m09Var12 = new m09(eVar2, 10, false);
                            m09Var12.A0();
                            eVar2.showDialog(m09Var12);
                            break;
                        case 14:
                            m09 m09Var13 = new m09(eVar2, 12, false);
                            m09Var13.A0();
                            eVar2.showDialog(m09Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new nk6());
                            break;
                        case 16:
                            nk6 nk6Var = new nk6();
                            eVar2.presentFragment(nk6Var);
                            nk6Var.h0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new ht(0));
                            break;
                        case 18:
                            nk6 nk6Var2 = new nk6();
                            eVar2.presentFragment(nk6Var2);
                            nk6Var2.i0(3);
                            nk6Var2.h0(1);
                            break;
                        case 19:
                            nk6 nk6Var3 = new nk6();
                            eVar2.presentFragment(nk6Var3);
                            nk6Var3.i0(3);
                            nk6Var3.h0(2);
                            break;
                        case 20:
                            nk6 nk6Var4 = new nk6();
                            eVar2.presentFragment(nk6Var4);
                            nk6Var4.h0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            nk6 nk6Var5 = new nk6();
                            eVar2.presentFragment(nk6Var5);
                            nk6Var5.i0(28700);
                            nk6Var5.h0(16388);
                            break;
                        case 23:
                            nk6 nk6Var6 = new nk6();
                            eVar2.presentFragment(nk6Var6);
                            nk6Var6.i0(28700);
                            nk6Var6.h0(8200);
                            break;
                        case 24:
                            nk6 nk6Var7 = new nk6();
                            eVar2.presentFragment(nk6Var7);
                            nk6Var7.i0(28700);
                            nk6Var7.h0(4112);
                            break;
                        case 25:
                            nk6 nk6Var8 = new nk6();
                            eVar2.presentFragment(nk6Var8);
                            nk6Var8.h0(360928);
                            break;
                        case 26:
                            nk6 nk6Var9 = new nk6();
                            eVar2.presentFragment(nk6Var9);
                            nk6Var9.i0(360928);
                            nk6Var9.h0(32);
                            break;
                        case 27:
                            nk6 nk6Var10 = new nk6();
                            eVar2.presentFragment(nk6Var10);
                            nk6Var10.i0(360928);
                            nk6Var10.h0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new ht(1));
                            break;
                        default:
                            nk6 nk6Var11 = new nk6();
                            eVar2.presentFragment(nk6Var11);
                            nk6Var11.i0(360928);
                            nk6Var11.h0(128);
                            break;
                    }
                }
            });
        } else {
            d89Var12 = null;
        }
        if (F(currentAccount, 8)) {
            final byte b90 = 4;
            d89Var13 = new d89(805, on6.L0(2131746570), on6.L0(2131743751), R.drawable.msg_settings_premium, new Runnable() { // from class: y79
                @Override // java.lang.Runnable
                public final void run() {
                    byte b122 = b90;
                    e eVar2 = eVar;
                    switch (b122) {
                        case 0:
                            m09 m09Var = new m09(eVar2, 0, false);
                            m09Var.A0();
                            eVar2.showDialog(m09Var);
                            break;
                        case 1:
                            m09 m09Var2 = new m09(eVar2, 11, false);
                            m09Var2.A0();
                            eVar2.showDialog(m09Var2);
                            break;
                        case 2:
                            m09 m09Var3 = new m09(eVar2, 1, false);
                            m09Var3.A0();
                            eVar2.showDialog(m09Var3);
                            break;
                        case 3:
                            m09 m09Var4 = new m09(eVar2, 2, false);
                            m09Var4.A0();
                            eVar2.showDialog(m09Var4);
                            break;
                        case 4:
                            m09 m09Var5 = new m09(eVar2, 8, false);
                            m09Var5.A0();
                            eVar2.showDialog(m09Var5);
                            break;
                        case 5:
                            m09 m09Var6 = new m09(eVar2, 3, false);
                            m09Var6.A0();
                            eVar2.showDialog(m09Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            m09 m09Var7 = new m09(eVar2, 4, false);
                            m09Var7.A0();
                            eVar2.showDialog(m09Var7);
                            break;
                        case 8:
                            m09 m09Var8 = new m09(eVar2, 5, false);
                            m09Var8.A0();
                            eVar2.showDialog(m09Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            m09 m09Var9 = new m09(eVar2, 9, false);
                            m09Var9.A0();
                            eVar2.showDialog(m09Var9);
                            break;
                        case 11:
                            m09 m09Var10 = new m09(eVar2, 6, false);
                            m09Var10.A0();
                            eVar2.showDialog(m09Var10);
                            break;
                        case 12:
                            m09 m09Var11 = new m09(eVar2, 7, false);
                            m09Var11.A0();
                            eVar2.showDialog(m09Var11);
                            break;
                        case 13:
                            m09 m09Var12 = new m09(eVar2, 10, false);
                            m09Var12.A0();
                            eVar2.showDialog(m09Var12);
                            break;
                        case 14:
                            m09 m09Var13 = new m09(eVar2, 12, false);
                            m09Var13.A0();
                            eVar2.showDialog(m09Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new nk6());
                            break;
                        case 16:
                            nk6 nk6Var = new nk6();
                            eVar2.presentFragment(nk6Var);
                            nk6Var.h0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new ht(0));
                            break;
                        case 18:
                            nk6 nk6Var2 = new nk6();
                            eVar2.presentFragment(nk6Var2);
                            nk6Var2.i0(3);
                            nk6Var2.h0(1);
                            break;
                        case 19:
                            nk6 nk6Var3 = new nk6();
                            eVar2.presentFragment(nk6Var3);
                            nk6Var3.i0(3);
                            nk6Var3.h0(2);
                            break;
                        case 20:
                            nk6 nk6Var4 = new nk6();
                            eVar2.presentFragment(nk6Var4);
                            nk6Var4.h0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            nk6 nk6Var5 = new nk6();
                            eVar2.presentFragment(nk6Var5);
                            nk6Var5.i0(28700);
                            nk6Var5.h0(16388);
                            break;
                        case 23:
                            nk6 nk6Var6 = new nk6();
                            eVar2.presentFragment(nk6Var6);
                            nk6Var6.i0(28700);
                            nk6Var6.h0(8200);
                            break;
                        case 24:
                            nk6 nk6Var7 = new nk6();
                            eVar2.presentFragment(nk6Var7);
                            nk6Var7.i0(28700);
                            nk6Var7.h0(4112);
                            break;
                        case 25:
                            nk6 nk6Var8 = new nk6();
                            eVar2.presentFragment(nk6Var8);
                            nk6Var8.h0(360928);
                            break;
                        case 26:
                            nk6 nk6Var9 = new nk6();
                            eVar2.presentFragment(nk6Var9);
                            nk6Var9.i0(360928);
                            nk6Var9.h0(32);
                            break;
                        case 27:
                            nk6 nk6Var10 = new nk6();
                            eVar2.presentFragment(nk6Var10);
                            nk6Var10.i0(360928);
                            nk6Var10.h0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new ht(1));
                            break;
                        default:
                            nk6 nk6Var11 = new nk6();
                            eVar2.presentFragment(nk6Var11);
                            nk6Var11.i0(360928);
                            nk6Var11.h0(128);
                            break;
                    }
                }
            });
        } else {
            d89Var13 = null;
        }
        if (F(currentAccount, 3)) {
            final byte b91 = 5;
            d89Var14 = new d89(806, on6.L0(2131746600), on6.L0(2131743751), R.drawable.msg_settings_premium, new Runnable() { // from class: y79
                @Override // java.lang.Runnable
                public final void run() {
                    byte b122 = b91;
                    e eVar2 = eVar;
                    switch (b122) {
                        case 0:
                            m09 m09Var = new m09(eVar2, 0, false);
                            m09Var.A0();
                            eVar2.showDialog(m09Var);
                            break;
                        case 1:
                            m09 m09Var2 = new m09(eVar2, 11, false);
                            m09Var2.A0();
                            eVar2.showDialog(m09Var2);
                            break;
                        case 2:
                            m09 m09Var3 = new m09(eVar2, 1, false);
                            m09Var3.A0();
                            eVar2.showDialog(m09Var3);
                            break;
                        case 3:
                            m09 m09Var4 = new m09(eVar2, 2, false);
                            m09Var4.A0();
                            eVar2.showDialog(m09Var4);
                            break;
                        case 4:
                            m09 m09Var5 = new m09(eVar2, 8, false);
                            m09Var5.A0();
                            eVar2.showDialog(m09Var5);
                            break;
                        case 5:
                            m09 m09Var6 = new m09(eVar2, 3, false);
                            m09Var6.A0();
                            eVar2.showDialog(m09Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            m09 m09Var7 = new m09(eVar2, 4, false);
                            m09Var7.A0();
                            eVar2.showDialog(m09Var7);
                            break;
                        case 8:
                            m09 m09Var8 = new m09(eVar2, 5, false);
                            m09Var8.A0();
                            eVar2.showDialog(m09Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            m09 m09Var9 = new m09(eVar2, 9, false);
                            m09Var9.A0();
                            eVar2.showDialog(m09Var9);
                            break;
                        case 11:
                            m09 m09Var10 = new m09(eVar2, 6, false);
                            m09Var10.A0();
                            eVar2.showDialog(m09Var10);
                            break;
                        case 12:
                            m09 m09Var11 = new m09(eVar2, 7, false);
                            m09Var11.A0();
                            eVar2.showDialog(m09Var11);
                            break;
                        case 13:
                            m09 m09Var12 = new m09(eVar2, 10, false);
                            m09Var12.A0();
                            eVar2.showDialog(m09Var12);
                            break;
                        case 14:
                            m09 m09Var13 = new m09(eVar2, 12, false);
                            m09Var13.A0();
                            eVar2.showDialog(m09Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new nk6());
                            break;
                        case 16:
                            nk6 nk6Var = new nk6();
                            eVar2.presentFragment(nk6Var);
                            nk6Var.h0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new ht(0));
                            break;
                        case 18:
                            nk6 nk6Var2 = new nk6();
                            eVar2.presentFragment(nk6Var2);
                            nk6Var2.i0(3);
                            nk6Var2.h0(1);
                            break;
                        case 19:
                            nk6 nk6Var3 = new nk6();
                            eVar2.presentFragment(nk6Var3);
                            nk6Var3.i0(3);
                            nk6Var3.h0(2);
                            break;
                        case 20:
                            nk6 nk6Var4 = new nk6();
                            eVar2.presentFragment(nk6Var4);
                            nk6Var4.h0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            nk6 nk6Var5 = new nk6();
                            eVar2.presentFragment(nk6Var5);
                            nk6Var5.i0(28700);
                            nk6Var5.h0(16388);
                            break;
                        case 23:
                            nk6 nk6Var6 = new nk6();
                            eVar2.presentFragment(nk6Var6);
                            nk6Var6.i0(28700);
                            nk6Var6.h0(8200);
                            break;
                        case 24:
                            nk6 nk6Var7 = new nk6();
                            eVar2.presentFragment(nk6Var7);
                            nk6Var7.i0(28700);
                            nk6Var7.h0(4112);
                            break;
                        case 25:
                            nk6 nk6Var8 = new nk6();
                            eVar2.presentFragment(nk6Var8);
                            nk6Var8.h0(360928);
                            break;
                        case 26:
                            nk6 nk6Var9 = new nk6();
                            eVar2.presentFragment(nk6Var9);
                            nk6Var9.i0(360928);
                            nk6Var9.h0(32);
                            break;
                        case 27:
                            nk6 nk6Var10 = new nk6();
                            eVar2.presentFragment(nk6Var10);
                            nk6Var10.i0(360928);
                            nk6Var10.h0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new ht(1));
                            break;
                        default:
                            nk6 nk6Var11 = new nk6();
                            eVar2.presentFragment(nk6Var11);
                            nk6Var11.i0(360928);
                            nk6Var11.h0(128);
                            break;
                    }
                }
            });
        } else {
            d89Var14 = null;
        }
        if (F(currentAccount, 4)) {
            final byte b92 = 7;
            d89Var15 = new d89(807, on6.L0(2131746591), on6.L0(2131743751), R.drawable.msg_settings_premium, new Runnable() { // from class: y79
                @Override // java.lang.Runnable
                public final void run() {
                    byte b122 = b92;
                    e eVar2 = eVar;
                    switch (b122) {
                        case 0:
                            m09 m09Var = new m09(eVar2, 0, false);
                            m09Var.A0();
                            eVar2.showDialog(m09Var);
                            break;
                        case 1:
                            m09 m09Var2 = new m09(eVar2, 11, false);
                            m09Var2.A0();
                            eVar2.showDialog(m09Var2);
                            break;
                        case 2:
                            m09 m09Var3 = new m09(eVar2, 1, false);
                            m09Var3.A0();
                            eVar2.showDialog(m09Var3);
                            break;
                        case 3:
                            m09 m09Var4 = new m09(eVar2, 2, false);
                            m09Var4.A0();
                            eVar2.showDialog(m09Var4);
                            break;
                        case 4:
                            m09 m09Var5 = new m09(eVar2, 8, false);
                            m09Var5.A0();
                            eVar2.showDialog(m09Var5);
                            break;
                        case 5:
                            m09 m09Var6 = new m09(eVar2, 3, false);
                            m09Var6.A0();
                            eVar2.showDialog(m09Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            m09 m09Var7 = new m09(eVar2, 4, false);
                            m09Var7.A0();
                            eVar2.showDialog(m09Var7);
                            break;
                        case 8:
                            m09 m09Var8 = new m09(eVar2, 5, false);
                            m09Var8.A0();
                            eVar2.showDialog(m09Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            m09 m09Var9 = new m09(eVar2, 9, false);
                            m09Var9.A0();
                            eVar2.showDialog(m09Var9);
                            break;
                        case 11:
                            m09 m09Var10 = new m09(eVar2, 6, false);
                            m09Var10.A0();
                            eVar2.showDialog(m09Var10);
                            break;
                        case 12:
                            m09 m09Var11 = new m09(eVar2, 7, false);
                            m09Var11.A0();
                            eVar2.showDialog(m09Var11);
                            break;
                        case 13:
                            m09 m09Var12 = new m09(eVar2, 10, false);
                            m09Var12.A0();
                            eVar2.showDialog(m09Var12);
                            break;
                        case 14:
                            m09 m09Var13 = new m09(eVar2, 12, false);
                            m09Var13.A0();
                            eVar2.showDialog(m09Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new nk6());
                            break;
                        case 16:
                            nk6 nk6Var = new nk6();
                            eVar2.presentFragment(nk6Var);
                            nk6Var.h0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new ht(0));
                            break;
                        case 18:
                            nk6 nk6Var2 = new nk6();
                            eVar2.presentFragment(nk6Var2);
                            nk6Var2.i0(3);
                            nk6Var2.h0(1);
                            break;
                        case 19:
                            nk6 nk6Var3 = new nk6();
                            eVar2.presentFragment(nk6Var3);
                            nk6Var3.i0(3);
                            nk6Var3.h0(2);
                            break;
                        case 20:
                            nk6 nk6Var4 = new nk6();
                            eVar2.presentFragment(nk6Var4);
                            nk6Var4.h0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            nk6 nk6Var5 = new nk6();
                            eVar2.presentFragment(nk6Var5);
                            nk6Var5.i0(28700);
                            nk6Var5.h0(16388);
                            break;
                        case 23:
                            nk6 nk6Var6 = new nk6();
                            eVar2.presentFragment(nk6Var6);
                            nk6Var6.i0(28700);
                            nk6Var6.h0(8200);
                            break;
                        case 24:
                            nk6 nk6Var7 = new nk6();
                            eVar2.presentFragment(nk6Var7);
                            nk6Var7.i0(28700);
                            nk6Var7.h0(4112);
                            break;
                        case 25:
                            nk6 nk6Var8 = new nk6();
                            eVar2.presentFragment(nk6Var8);
                            nk6Var8.h0(360928);
                            break;
                        case 26:
                            nk6 nk6Var9 = new nk6();
                            eVar2.presentFragment(nk6Var9);
                            nk6Var9.i0(360928);
                            nk6Var9.h0(32);
                            break;
                        case 27:
                            nk6 nk6Var10 = new nk6();
                            eVar2.presentFragment(nk6Var10);
                            nk6Var10.i0(360928);
                            nk6Var10.h0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new ht(1));
                            break;
                        default:
                            nk6 nk6Var11 = new nk6();
                            eVar2.presentFragment(nk6Var11);
                            nk6Var11.i0(360928);
                            nk6Var11.h0(128);
                            break;
                    }
                }
            });
        } else {
            d89Var15 = null;
        }
        if (F(currentAccount, 5)) {
            final byte b93 = 8;
            d89Var16 = new d89(808, on6.L0(2131746584), on6.L0(2131743751), R.drawable.msg_settings_premium, new Runnable() { // from class: y79
                @Override // java.lang.Runnable
                public final void run() {
                    byte b122 = b93;
                    e eVar2 = eVar;
                    switch (b122) {
                        case 0:
                            m09 m09Var = new m09(eVar2, 0, false);
                            m09Var.A0();
                            eVar2.showDialog(m09Var);
                            break;
                        case 1:
                            m09 m09Var2 = new m09(eVar2, 11, false);
                            m09Var2.A0();
                            eVar2.showDialog(m09Var2);
                            break;
                        case 2:
                            m09 m09Var3 = new m09(eVar2, 1, false);
                            m09Var3.A0();
                            eVar2.showDialog(m09Var3);
                            break;
                        case 3:
                            m09 m09Var4 = new m09(eVar2, 2, false);
                            m09Var4.A0();
                            eVar2.showDialog(m09Var4);
                            break;
                        case 4:
                            m09 m09Var5 = new m09(eVar2, 8, false);
                            m09Var5.A0();
                            eVar2.showDialog(m09Var5);
                            break;
                        case 5:
                            m09 m09Var6 = new m09(eVar2, 3, false);
                            m09Var6.A0();
                            eVar2.showDialog(m09Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            m09 m09Var7 = new m09(eVar2, 4, false);
                            m09Var7.A0();
                            eVar2.showDialog(m09Var7);
                            break;
                        case 8:
                            m09 m09Var8 = new m09(eVar2, 5, false);
                            m09Var8.A0();
                            eVar2.showDialog(m09Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            m09 m09Var9 = new m09(eVar2, 9, false);
                            m09Var9.A0();
                            eVar2.showDialog(m09Var9);
                            break;
                        case 11:
                            m09 m09Var10 = new m09(eVar2, 6, false);
                            m09Var10.A0();
                            eVar2.showDialog(m09Var10);
                            break;
                        case 12:
                            m09 m09Var11 = new m09(eVar2, 7, false);
                            m09Var11.A0();
                            eVar2.showDialog(m09Var11);
                            break;
                        case 13:
                            m09 m09Var12 = new m09(eVar2, 10, false);
                            m09Var12.A0();
                            eVar2.showDialog(m09Var12);
                            break;
                        case 14:
                            m09 m09Var13 = new m09(eVar2, 12, false);
                            m09Var13.A0();
                            eVar2.showDialog(m09Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new nk6());
                            break;
                        case 16:
                            nk6 nk6Var = new nk6();
                            eVar2.presentFragment(nk6Var);
                            nk6Var.h0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new ht(0));
                            break;
                        case 18:
                            nk6 nk6Var2 = new nk6();
                            eVar2.presentFragment(nk6Var2);
                            nk6Var2.i0(3);
                            nk6Var2.h0(1);
                            break;
                        case 19:
                            nk6 nk6Var3 = new nk6();
                            eVar2.presentFragment(nk6Var3);
                            nk6Var3.i0(3);
                            nk6Var3.h0(2);
                            break;
                        case 20:
                            nk6 nk6Var4 = new nk6();
                            eVar2.presentFragment(nk6Var4);
                            nk6Var4.h0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            nk6 nk6Var5 = new nk6();
                            eVar2.presentFragment(nk6Var5);
                            nk6Var5.i0(28700);
                            nk6Var5.h0(16388);
                            break;
                        case 23:
                            nk6 nk6Var6 = new nk6();
                            eVar2.presentFragment(nk6Var6);
                            nk6Var6.i0(28700);
                            nk6Var6.h0(8200);
                            break;
                        case 24:
                            nk6 nk6Var7 = new nk6();
                            eVar2.presentFragment(nk6Var7);
                            nk6Var7.i0(28700);
                            nk6Var7.h0(4112);
                            break;
                        case 25:
                            nk6 nk6Var8 = new nk6();
                            eVar2.presentFragment(nk6Var8);
                            nk6Var8.h0(360928);
                            break;
                        case 26:
                            nk6 nk6Var9 = new nk6();
                            eVar2.presentFragment(nk6Var9);
                            nk6Var9.i0(360928);
                            nk6Var9.h0(32);
                            break;
                        case 27:
                            nk6 nk6Var10 = new nk6();
                            eVar2.presentFragment(nk6Var10);
                            nk6Var10.i0(360928);
                            nk6Var10.h0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new ht(1));
                            break;
                        default:
                            nk6 nk6Var11 = new nk6();
                            eVar2.presentFragment(nk6Var11);
                            nk6Var11.i0(360928);
                            nk6Var11.h0(128);
                            break;
                    }
                }
            });
        } else {
            d89Var16 = null;
        }
        if (F(currentAccount, 9)) {
            final byte b94 = 10;
            d89Var17 = new d89(809, on6.L0(2131746633), on6.L0(2131743751), R.drawable.msg_settings_premium, new Runnable() { // from class: y79
                @Override // java.lang.Runnable
                public final void run() {
                    byte b122 = b94;
                    e eVar2 = eVar;
                    switch (b122) {
                        case 0:
                            m09 m09Var = new m09(eVar2, 0, false);
                            m09Var.A0();
                            eVar2.showDialog(m09Var);
                            break;
                        case 1:
                            m09 m09Var2 = new m09(eVar2, 11, false);
                            m09Var2.A0();
                            eVar2.showDialog(m09Var2);
                            break;
                        case 2:
                            m09 m09Var3 = new m09(eVar2, 1, false);
                            m09Var3.A0();
                            eVar2.showDialog(m09Var3);
                            break;
                        case 3:
                            m09 m09Var4 = new m09(eVar2, 2, false);
                            m09Var4.A0();
                            eVar2.showDialog(m09Var4);
                            break;
                        case 4:
                            m09 m09Var5 = new m09(eVar2, 8, false);
                            m09Var5.A0();
                            eVar2.showDialog(m09Var5);
                            break;
                        case 5:
                            m09 m09Var6 = new m09(eVar2, 3, false);
                            m09Var6.A0();
                            eVar2.showDialog(m09Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            m09 m09Var7 = new m09(eVar2, 4, false);
                            m09Var7.A0();
                            eVar2.showDialog(m09Var7);
                            break;
                        case 8:
                            m09 m09Var8 = new m09(eVar2, 5, false);
                            m09Var8.A0();
                            eVar2.showDialog(m09Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            m09 m09Var9 = new m09(eVar2, 9, false);
                            m09Var9.A0();
                            eVar2.showDialog(m09Var9);
                            break;
                        case 11:
                            m09 m09Var10 = new m09(eVar2, 6, false);
                            m09Var10.A0();
                            eVar2.showDialog(m09Var10);
                            break;
                        case 12:
                            m09 m09Var11 = new m09(eVar2, 7, false);
                            m09Var11.A0();
                            eVar2.showDialog(m09Var11);
                            break;
                        case 13:
                            m09 m09Var12 = new m09(eVar2, 10, false);
                            m09Var12.A0();
                            eVar2.showDialog(m09Var12);
                            break;
                        case 14:
                            m09 m09Var13 = new m09(eVar2, 12, false);
                            m09Var13.A0();
                            eVar2.showDialog(m09Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new nk6());
                            break;
                        case 16:
                            nk6 nk6Var = new nk6();
                            eVar2.presentFragment(nk6Var);
                            nk6Var.h0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new ht(0));
                            break;
                        case 18:
                            nk6 nk6Var2 = new nk6();
                            eVar2.presentFragment(nk6Var2);
                            nk6Var2.i0(3);
                            nk6Var2.h0(1);
                            break;
                        case 19:
                            nk6 nk6Var3 = new nk6();
                            eVar2.presentFragment(nk6Var3);
                            nk6Var3.i0(3);
                            nk6Var3.h0(2);
                            break;
                        case 20:
                            nk6 nk6Var4 = new nk6();
                            eVar2.presentFragment(nk6Var4);
                            nk6Var4.h0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            nk6 nk6Var5 = new nk6();
                            eVar2.presentFragment(nk6Var5);
                            nk6Var5.i0(28700);
                            nk6Var5.h0(16388);
                            break;
                        case 23:
                            nk6 nk6Var6 = new nk6();
                            eVar2.presentFragment(nk6Var6);
                            nk6Var6.i0(28700);
                            nk6Var6.h0(8200);
                            break;
                        case 24:
                            nk6 nk6Var7 = new nk6();
                            eVar2.presentFragment(nk6Var7);
                            nk6Var7.i0(28700);
                            nk6Var7.h0(4112);
                            break;
                        case 25:
                            nk6 nk6Var8 = new nk6();
                            eVar2.presentFragment(nk6Var8);
                            nk6Var8.h0(360928);
                            break;
                        case 26:
                            nk6 nk6Var9 = new nk6();
                            eVar2.presentFragment(nk6Var9);
                            nk6Var9.i0(360928);
                            nk6Var9.h0(32);
                            break;
                        case 27:
                            nk6 nk6Var10 = new nk6();
                            eVar2.presentFragment(nk6Var10);
                            nk6Var10.i0(360928);
                            nk6Var10.h0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new ht(1));
                            break;
                        default:
                            nk6 nk6Var11 = new nk6();
                            eVar2.presentFragment(nk6Var11);
                            nk6Var11.i0(360928);
                            nk6Var11.h0(128);
                            break;
                    }
                }
            });
        } else {
            d89Var17 = null;
        }
        if (F(currentAccount, 6)) {
            final byte b95 = 11;
            d89Var18 = new d89(810, on6.L0(2131746595), on6.L0(2131743751), R.drawable.msg_settings_premium, new Runnable() { // from class: y79
                @Override // java.lang.Runnable
                public final void run() {
                    byte b122 = b95;
                    e eVar2 = eVar;
                    switch (b122) {
                        case 0:
                            m09 m09Var = new m09(eVar2, 0, false);
                            m09Var.A0();
                            eVar2.showDialog(m09Var);
                            break;
                        case 1:
                            m09 m09Var2 = new m09(eVar2, 11, false);
                            m09Var2.A0();
                            eVar2.showDialog(m09Var2);
                            break;
                        case 2:
                            m09 m09Var3 = new m09(eVar2, 1, false);
                            m09Var3.A0();
                            eVar2.showDialog(m09Var3);
                            break;
                        case 3:
                            m09 m09Var4 = new m09(eVar2, 2, false);
                            m09Var4.A0();
                            eVar2.showDialog(m09Var4);
                            break;
                        case 4:
                            m09 m09Var5 = new m09(eVar2, 8, false);
                            m09Var5.A0();
                            eVar2.showDialog(m09Var5);
                            break;
                        case 5:
                            m09 m09Var6 = new m09(eVar2, 3, false);
                            m09Var6.A0();
                            eVar2.showDialog(m09Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            m09 m09Var7 = new m09(eVar2, 4, false);
                            m09Var7.A0();
                            eVar2.showDialog(m09Var7);
                            break;
                        case 8:
                            m09 m09Var8 = new m09(eVar2, 5, false);
                            m09Var8.A0();
                            eVar2.showDialog(m09Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            m09 m09Var9 = new m09(eVar2, 9, false);
                            m09Var9.A0();
                            eVar2.showDialog(m09Var9);
                            break;
                        case 11:
                            m09 m09Var10 = new m09(eVar2, 6, false);
                            m09Var10.A0();
                            eVar2.showDialog(m09Var10);
                            break;
                        case 12:
                            m09 m09Var11 = new m09(eVar2, 7, false);
                            m09Var11.A0();
                            eVar2.showDialog(m09Var11);
                            break;
                        case 13:
                            m09 m09Var12 = new m09(eVar2, 10, false);
                            m09Var12.A0();
                            eVar2.showDialog(m09Var12);
                            break;
                        case 14:
                            m09 m09Var13 = new m09(eVar2, 12, false);
                            m09Var13.A0();
                            eVar2.showDialog(m09Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new nk6());
                            break;
                        case 16:
                            nk6 nk6Var = new nk6();
                            eVar2.presentFragment(nk6Var);
                            nk6Var.h0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new ht(0));
                            break;
                        case 18:
                            nk6 nk6Var2 = new nk6();
                            eVar2.presentFragment(nk6Var2);
                            nk6Var2.i0(3);
                            nk6Var2.h0(1);
                            break;
                        case 19:
                            nk6 nk6Var3 = new nk6();
                            eVar2.presentFragment(nk6Var3);
                            nk6Var3.i0(3);
                            nk6Var3.h0(2);
                            break;
                        case 20:
                            nk6 nk6Var4 = new nk6();
                            eVar2.presentFragment(nk6Var4);
                            nk6Var4.h0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            nk6 nk6Var5 = new nk6();
                            eVar2.presentFragment(nk6Var5);
                            nk6Var5.i0(28700);
                            nk6Var5.h0(16388);
                            break;
                        case 23:
                            nk6 nk6Var6 = new nk6();
                            eVar2.presentFragment(nk6Var6);
                            nk6Var6.i0(28700);
                            nk6Var6.h0(8200);
                            break;
                        case 24:
                            nk6 nk6Var7 = new nk6();
                            eVar2.presentFragment(nk6Var7);
                            nk6Var7.i0(28700);
                            nk6Var7.h0(4112);
                            break;
                        case 25:
                            nk6 nk6Var8 = new nk6();
                            eVar2.presentFragment(nk6Var8);
                            nk6Var8.h0(360928);
                            break;
                        case 26:
                            nk6 nk6Var9 = new nk6();
                            eVar2.presentFragment(nk6Var9);
                            nk6Var9.i0(360928);
                            nk6Var9.h0(32);
                            break;
                        case 27:
                            nk6 nk6Var10 = new nk6();
                            eVar2.presentFragment(nk6Var10);
                            nk6Var10.i0(360928);
                            nk6Var10.h0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new ht(1));
                            break;
                        default:
                            nk6 nk6Var11 = new nk6();
                            eVar2.presentFragment(nk6Var11);
                            nk6Var11.i0(360928);
                            nk6Var11.h0(128);
                            break;
                    }
                }
            });
        } else {
            d89Var18 = null;
        }
        if (F(currentAccount, 7)) {
            final byte b96 = 12;
            d89Var19 = new d89(811, on6.L0(2131746630), on6.L0(2131743751), R.drawable.msg_settings_premium, new Runnable() { // from class: y79
                @Override // java.lang.Runnable
                public final void run() {
                    byte b122 = b96;
                    e eVar2 = eVar;
                    switch (b122) {
                        case 0:
                            m09 m09Var = new m09(eVar2, 0, false);
                            m09Var.A0();
                            eVar2.showDialog(m09Var);
                            break;
                        case 1:
                            m09 m09Var2 = new m09(eVar2, 11, false);
                            m09Var2.A0();
                            eVar2.showDialog(m09Var2);
                            break;
                        case 2:
                            m09 m09Var3 = new m09(eVar2, 1, false);
                            m09Var3.A0();
                            eVar2.showDialog(m09Var3);
                            break;
                        case 3:
                            m09 m09Var4 = new m09(eVar2, 2, false);
                            m09Var4.A0();
                            eVar2.showDialog(m09Var4);
                            break;
                        case 4:
                            m09 m09Var5 = new m09(eVar2, 8, false);
                            m09Var5.A0();
                            eVar2.showDialog(m09Var5);
                            break;
                        case 5:
                            m09 m09Var6 = new m09(eVar2, 3, false);
                            m09Var6.A0();
                            eVar2.showDialog(m09Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            m09 m09Var7 = new m09(eVar2, 4, false);
                            m09Var7.A0();
                            eVar2.showDialog(m09Var7);
                            break;
                        case 8:
                            m09 m09Var8 = new m09(eVar2, 5, false);
                            m09Var8.A0();
                            eVar2.showDialog(m09Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            m09 m09Var9 = new m09(eVar2, 9, false);
                            m09Var9.A0();
                            eVar2.showDialog(m09Var9);
                            break;
                        case 11:
                            m09 m09Var10 = new m09(eVar2, 6, false);
                            m09Var10.A0();
                            eVar2.showDialog(m09Var10);
                            break;
                        case 12:
                            m09 m09Var11 = new m09(eVar2, 7, false);
                            m09Var11.A0();
                            eVar2.showDialog(m09Var11);
                            break;
                        case 13:
                            m09 m09Var12 = new m09(eVar2, 10, false);
                            m09Var12.A0();
                            eVar2.showDialog(m09Var12);
                            break;
                        case 14:
                            m09 m09Var13 = new m09(eVar2, 12, false);
                            m09Var13.A0();
                            eVar2.showDialog(m09Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new nk6());
                            break;
                        case 16:
                            nk6 nk6Var = new nk6();
                            eVar2.presentFragment(nk6Var);
                            nk6Var.h0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new ht(0));
                            break;
                        case 18:
                            nk6 nk6Var2 = new nk6();
                            eVar2.presentFragment(nk6Var2);
                            nk6Var2.i0(3);
                            nk6Var2.h0(1);
                            break;
                        case 19:
                            nk6 nk6Var3 = new nk6();
                            eVar2.presentFragment(nk6Var3);
                            nk6Var3.i0(3);
                            nk6Var3.h0(2);
                            break;
                        case 20:
                            nk6 nk6Var4 = new nk6();
                            eVar2.presentFragment(nk6Var4);
                            nk6Var4.h0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            nk6 nk6Var5 = new nk6();
                            eVar2.presentFragment(nk6Var5);
                            nk6Var5.i0(28700);
                            nk6Var5.h0(16388);
                            break;
                        case 23:
                            nk6 nk6Var6 = new nk6();
                            eVar2.presentFragment(nk6Var6);
                            nk6Var6.i0(28700);
                            nk6Var6.h0(8200);
                            break;
                        case 24:
                            nk6 nk6Var7 = new nk6();
                            eVar2.presentFragment(nk6Var7);
                            nk6Var7.i0(28700);
                            nk6Var7.h0(4112);
                            break;
                        case 25:
                            nk6 nk6Var8 = new nk6();
                            eVar2.presentFragment(nk6Var8);
                            nk6Var8.h0(360928);
                            break;
                        case 26:
                            nk6 nk6Var9 = new nk6();
                            eVar2.presentFragment(nk6Var9);
                            nk6Var9.i0(360928);
                            nk6Var9.h0(32);
                            break;
                        case 27:
                            nk6 nk6Var10 = new nk6();
                            eVar2.presentFragment(nk6Var10);
                            nk6Var10.i0(360928);
                            nk6Var10.h0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new ht(1));
                            break;
                        default:
                            nk6 nk6Var11 = new nk6();
                            eVar2.presentFragment(nk6Var11);
                            nk6Var11.i0(360928);
                            nk6Var11.h0(128);
                            break;
                    }
                }
            });
        } else {
            d89Var19 = null;
        }
        if (F(currentAccount, 10)) {
            final byte b97 = 13;
            d89Var20 = new d89(812, on6.L0(2131746628), on6.L0(2131743751), R.drawable.msg_settings_premium, new Runnable() { // from class: y79
                @Override // java.lang.Runnable
                public final void run() {
                    byte b122 = b97;
                    e eVar2 = eVar;
                    switch (b122) {
                        case 0:
                            m09 m09Var = new m09(eVar2, 0, false);
                            m09Var.A0();
                            eVar2.showDialog(m09Var);
                            break;
                        case 1:
                            m09 m09Var2 = new m09(eVar2, 11, false);
                            m09Var2.A0();
                            eVar2.showDialog(m09Var2);
                            break;
                        case 2:
                            m09 m09Var3 = new m09(eVar2, 1, false);
                            m09Var3.A0();
                            eVar2.showDialog(m09Var3);
                            break;
                        case 3:
                            m09 m09Var4 = new m09(eVar2, 2, false);
                            m09Var4.A0();
                            eVar2.showDialog(m09Var4);
                            break;
                        case 4:
                            m09 m09Var5 = new m09(eVar2, 8, false);
                            m09Var5.A0();
                            eVar2.showDialog(m09Var5);
                            break;
                        case 5:
                            m09 m09Var6 = new m09(eVar2, 3, false);
                            m09Var6.A0();
                            eVar2.showDialog(m09Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            m09 m09Var7 = new m09(eVar2, 4, false);
                            m09Var7.A0();
                            eVar2.showDialog(m09Var7);
                            break;
                        case 8:
                            m09 m09Var8 = new m09(eVar2, 5, false);
                            m09Var8.A0();
                            eVar2.showDialog(m09Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            m09 m09Var9 = new m09(eVar2, 9, false);
                            m09Var9.A0();
                            eVar2.showDialog(m09Var9);
                            break;
                        case 11:
                            m09 m09Var10 = new m09(eVar2, 6, false);
                            m09Var10.A0();
                            eVar2.showDialog(m09Var10);
                            break;
                        case 12:
                            m09 m09Var11 = new m09(eVar2, 7, false);
                            m09Var11.A0();
                            eVar2.showDialog(m09Var11);
                            break;
                        case 13:
                            m09 m09Var12 = new m09(eVar2, 10, false);
                            m09Var12.A0();
                            eVar2.showDialog(m09Var12);
                            break;
                        case 14:
                            m09 m09Var13 = new m09(eVar2, 12, false);
                            m09Var13.A0();
                            eVar2.showDialog(m09Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new nk6());
                            break;
                        case 16:
                            nk6 nk6Var = new nk6();
                            eVar2.presentFragment(nk6Var);
                            nk6Var.h0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new ht(0));
                            break;
                        case 18:
                            nk6 nk6Var2 = new nk6();
                            eVar2.presentFragment(nk6Var2);
                            nk6Var2.i0(3);
                            nk6Var2.h0(1);
                            break;
                        case 19:
                            nk6 nk6Var3 = new nk6();
                            eVar2.presentFragment(nk6Var3);
                            nk6Var3.i0(3);
                            nk6Var3.h0(2);
                            break;
                        case 20:
                            nk6 nk6Var4 = new nk6();
                            eVar2.presentFragment(nk6Var4);
                            nk6Var4.h0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            nk6 nk6Var5 = new nk6();
                            eVar2.presentFragment(nk6Var5);
                            nk6Var5.i0(28700);
                            nk6Var5.h0(16388);
                            break;
                        case 23:
                            nk6 nk6Var6 = new nk6();
                            eVar2.presentFragment(nk6Var6);
                            nk6Var6.i0(28700);
                            nk6Var6.h0(8200);
                            break;
                        case 24:
                            nk6 nk6Var7 = new nk6();
                            eVar2.presentFragment(nk6Var7);
                            nk6Var7.i0(28700);
                            nk6Var7.h0(4112);
                            break;
                        case 25:
                            nk6 nk6Var8 = new nk6();
                            eVar2.presentFragment(nk6Var8);
                            nk6Var8.h0(360928);
                            break;
                        case 26:
                            nk6 nk6Var9 = new nk6();
                            eVar2.presentFragment(nk6Var9);
                            nk6Var9.i0(360928);
                            nk6Var9.h0(32);
                            break;
                        case 27:
                            nk6 nk6Var10 = new nk6();
                            eVar2.presentFragment(nk6Var10);
                            nk6Var10.i0(360928);
                            nk6Var10.h0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new ht(1));
                            break;
                        default:
                            nk6 nk6Var11 = new nk6();
                            eVar2.presentFragment(nk6Var11);
                            nk6Var11.i0(360928);
                            nk6Var11.h0(128);
                            break;
                    }
                }
            });
        } else {
            d89Var20 = null;
        }
        if (F(currentAccount, 12)) {
            final byte b98 = 14;
            d89Var21 = new d89(813, on6.L0(2131746612), on6.L0(2131743751), R.drawable.msg_settings_premium, new Runnable() { // from class: y79
                @Override // java.lang.Runnable
                public final void run() {
                    byte b122 = b98;
                    e eVar2 = eVar;
                    switch (b122) {
                        case 0:
                            m09 m09Var = new m09(eVar2, 0, false);
                            m09Var.A0();
                            eVar2.showDialog(m09Var);
                            break;
                        case 1:
                            m09 m09Var2 = new m09(eVar2, 11, false);
                            m09Var2.A0();
                            eVar2.showDialog(m09Var2);
                            break;
                        case 2:
                            m09 m09Var3 = new m09(eVar2, 1, false);
                            m09Var3.A0();
                            eVar2.showDialog(m09Var3);
                            break;
                        case 3:
                            m09 m09Var4 = new m09(eVar2, 2, false);
                            m09Var4.A0();
                            eVar2.showDialog(m09Var4);
                            break;
                        case 4:
                            m09 m09Var5 = new m09(eVar2, 8, false);
                            m09Var5.A0();
                            eVar2.showDialog(m09Var5);
                            break;
                        case 5:
                            m09 m09Var6 = new m09(eVar2, 3, false);
                            m09Var6.A0();
                            eVar2.showDialog(m09Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            m09 m09Var7 = new m09(eVar2, 4, false);
                            m09Var7.A0();
                            eVar2.showDialog(m09Var7);
                            break;
                        case 8:
                            m09 m09Var8 = new m09(eVar2, 5, false);
                            m09Var8.A0();
                            eVar2.showDialog(m09Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            m09 m09Var9 = new m09(eVar2, 9, false);
                            m09Var9.A0();
                            eVar2.showDialog(m09Var9);
                            break;
                        case 11:
                            m09 m09Var10 = new m09(eVar2, 6, false);
                            m09Var10.A0();
                            eVar2.showDialog(m09Var10);
                            break;
                        case 12:
                            m09 m09Var11 = new m09(eVar2, 7, false);
                            m09Var11.A0();
                            eVar2.showDialog(m09Var11);
                            break;
                        case 13:
                            m09 m09Var12 = new m09(eVar2, 10, false);
                            m09Var12.A0();
                            eVar2.showDialog(m09Var12);
                            break;
                        case 14:
                            m09 m09Var13 = new m09(eVar2, 12, false);
                            m09Var13.A0();
                            eVar2.showDialog(m09Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new nk6());
                            break;
                        case 16:
                            nk6 nk6Var = new nk6();
                            eVar2.presentFragment(nk6Var);
                            nk6Var.h0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new ht(0));
                            break;
                        case 18:
                            nk6 nk6Var2 = new nk6();
                            eVar2.presentFragment(nk6Var2);
                            nk6Var2.i0(3);
                            nk6Var2.h0(1);
                            break;
                        case 19:
                            nk6 nk6Var3 = new nk6();
                            eVar2.presentFragment(nk6Var3);
                            nk6Var3.i0(3);
                            nk6Var3.h0(2);
                            break;
                        case 20:
                            nk6 nk6Var4 = new nk6();
                            eVar2.presentFragment(nk6Var4);
                            nk6Var4.h0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            nk6 nk6Var5 = new nk6();
                            eVar2.presentFragment(nk6Var5);
                            nk6Var5.i0(28700);
                            nk6Var5.h0(16388);
                            break;
                        case 23:
                            nk6 nk6Var6 = new nk6();
                            eVar2.presentFragment(nk6Var6);
                            nk6Var6.i0(28700);
                            nk6Var6.h0(8200);
                            break;
                        case 24:
                            nk6 nk6Var7 = new nk6();
                            eVar2.presentFragment(nk6Var7);
                            nk6Var7.i0(28700);
                            nk6Var7.h0(4112);
                            break;
                        case 25:
                            nk6 nk6Var8 = new nk6();
                            eVar2.presentFragment(nk6Var8);
                            nk6Var8.h0(360928);
                            break;
                        case 26:
                            nk6 nk6Var9 = new nk6();
                            eVar2.presentFragment(nk6Var9);
                            nk6Var9.i0(360928);
                            nk6Var9.h0(32);
                            break;
                        case 27:
                            nk6 nk6Var10 = new nk6();
                            eVar2.presentFragment(nk6Var10);
                            nk6Var10.i0(360928);
                            nk6Var10.h0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new ht(1));
                            break;
                        default:
                            nk6 nk6Var11 = new nk6();
                            eVar2.presentFragment(nk6Var11);
                            nk6Var11.i0(360928);
                            nk6Var11.h0(128);
                            break;
                    }
                }
            });
        } else {
            d89Var21 = null;
        }
        final byte b99 = 15;
        d89 d89Var134 = new d89(900, on6.L0(2131746674), null, R.drawable.msg2_battery, new Runnable() { // from class: y79
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b99;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        m09 m09Var = new m09(eVar2, 0, false);
                        m09Var.A0();
                        eVar2.showDialog(m09Var);
                        break;
                    case 1:
                        m09 m09Var2 = new m09(eVar2, 11, false);
                        m09Var2.A0();
                        eVar2.showDialog(m09Var2);
                        break;
                    case 2:
                        m09 m09Var3 = new m09(eVar2, 1, false);
                        m09Var3.A0();
                        eVar2.showDialog(m09Var3);
                        break;
                    case 3:
                        m09 m09Var4 = new m09(eVar2, 2, false);
                        m09Var4.A0();
                        eVar2.showDialog(m09Var4);
                        break;
                    case 4:
                        m09 m09Var5 = new m09(eVar2, 8, false);
                        m09Var5.A0();
                        eVar2.showDialog(m09Var5);
                        break;
                    case 5:
                        m09 m09Var6 = new m09(eVar2, 3, false);
                        m09Var6.A0();
                        eVar2.showDialog(m09Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        m09 m09Var7 = new m09(eVar2, 4, false);
                        m09Var7.A0();
                        eVar2.showDialog(m09Var7);
                        break;
                    case 8:
                        m09 m09Var8 = new m09(eVar2, 5, false);
                        m09Var8.A0();
                        eVar2.showDialog(m09Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        m09 m09Var9 = new m09(eVar2, 9, false);
                        m09Var9.A0();
                        eVar2.showDialog(m09Var9);
                        break;
                    case 11:
                        m09 m09Var10 = new m09(eVar2, 6, false);
                        m09Var10.A0();
                        eVar2.showDialog(m09Var10);
                        break;
                    case 12:
                        m09 m09Var11 = new m09(eVar2, 7, false);
                        m09Var11.A0();
                        eVar2.showDialog(m09Var11);
                        break;
                    case 13:
                        m09 m09Var12 = new m09(eVar2, 10, false);
                        m09Var12.A0();
                        eVar2.showDialog(m09Var12);
                        break;
                    case 14:
                        m09 m09Var13 = new m09(eVar2, 12, false);
                        m09Var13.A0();
                        eVar2.showDialog(m09Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new nk6());
                        break;
                    case 16:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.h0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new ht(0));
                        break;
                    case 18:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(3);
                        nk6Var2.h0(1);
                        break;
                    case 19:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.i0(3);
                        nk6Var3.h0(2);
                        break;
                    case 20:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.i0(28700);
                        nk6Var5.h0(16388);
                        break;
                    case 23:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        nk6Var6.i0(28700);
                        nk6Var6.h0(8200);
                        break;
                    case 24:
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(28700);
                        nk6Var7.h0(4112);
                        break;
                    case 25:
                        nk6 nk6Var8 = new nk6();
                        eVar2.presentFragment(nk6Var8);
                        nk6Var8.h0(360928);
                        break;
                    case 26:
                        nk6 nk6Var9 = new nk6();
                        eVar2.presentFragment(nk6Var9);
                        nk6Var9.i0(360928);
                        nk6Var9.h0(32);
                        break;
                    case 27:
                        nk6 nk6Var10 = new nk6();
                        eVar2.presentFragment(nk6Var10);
                        nk6Var10.i0(360928);
                        nk6Var10.h0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new ht(1));
                        break;
                    default:
                        nk6 nk6Var11 = new nk6();
                        eVar2.presentFragment(nk6Var11);
                        nk6Var11.i0(360928);
                        nk6Var11.h0(128);
                        break;
                }
            }
        });
        d89Var134.h = "tg://settings/power-saving";
        final byte b100 = 16;
        d89 d89Var135 = new d89(901, on6.L0(2131748532), on6.L0(2131746674), R.drawable.msg2_battery, new Runnable() { // from class: y79
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b100;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        m09 m09Var = new m09(eVar2, 0, false);
                        m09Var.A0();
                        eVar2.showDialog(m09Var);
                        break;
                    case 1:
                        m09 m09Var2 = new m09(eVar2, 11, false);
                        m09Var2.A0();
                        eVar2.showDialog(m09Var2);
                        break;
                    case 2:
                        m09 m09Var3 = new m09(eVar2, 1, false);
                        m09Var3.A0();
                        eVar2.showDialog(m09Var3);
                        break;
                    case 3:
                        m09 m09Var4 = new m09(eVar2, 2, false);
                        m09Var4.A0();
                        eVar2.showDialog(m09Var4);
                        break;
                    case 4:
                        m09 m09Var5 = new m09(eVar2, 8, false);
                        m09Var5.A0();
                        eVar2.showDialog(m09Var5);
                        break;
                    case 5:
                        m09 m09Var6 = new m09(eVar2, 3, false);
                        m09Var6.A0();
                        eVar2.showDialog(m09Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        m09 m09Var7 = new m09(eVar2, 4, false);
                        m09Var7.A0();
                        eVar2.showDialog(m09Var7);
                        break;
                    case 8:
                        m09 m09Var8 = new m09(eVar2, 5, false);
                        m09Var8.A0();
                        eVar2.showDialog(m09Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        m09 m09Var9 = new m09(eVar2, 9, false);
                        m09Var9.A0();
                        eVar2.showDialog(m09Var9);
                        break;
                    case 11:
                        m09 m09Var10 = new m09(eVar2, 6, false);
                        m09Var10.A0();
                        eVar2.showDialog(m09Var10);
                        break;
                    case 12:
                        m09 m09Var11 = new m09(eVar2, 7, false);
                        m09Var11.A0();
                        eVar2.showDialog(m09Var11);
                        break;
                    case 13:
                        m09 m09Var12 = new m09(eVar2, 10, false);
                        m09Var12.A0();
                        eVar2.showDialog(m09Var12);
                        break;
                    case 14:
                        m09 m09Var13 = new m09(eVar2, 12, false);
                        m09Var13.A0();
                        eVar2.showDialog(m09Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new nk6());
                        break;
                    case 16:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.h0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new ht(0));
                        break;
                    case 18:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(3);
                        nk6Var2.h0(1);
                        break;
                    case 19:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.i0(3);
                        nk6Var3.h0(2);
                        break;
                    case 20:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.i0(28700);
                        nk6Var5.h0(16388);
                        break;
                    case 23:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        nk6Var6.i0(28700);
                        nk6Var6.h0(8200);
                        break;
                    case 24:
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(28700);
                        nk6Var7.h0(4112);
                        break;
                    case 25:
                        nk6 nk6Var8 = new nk6();
                        eVar2.presentFragment(nk6Var8);
                        nk6Var8.h0(360928);
                        break;
                    case 26:
                        nk6 nk6Var9 = new nk6();
                        eVar2.presentFragment(nk6Var9);
                        nk6Var9.i0(360928);
                        nk6Var9.h0(32);
                        break;
                    case 27:
                        nk6 nk6Var10 = new nk6();
                        eVar2.presentFragment(nk6Var10);
                        nk6Var10.i0(360928);
                        nk6Var10.h0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new ht(1));
                        break;
                    default:
                        nk6 nk6Var11 = new nk6();
                        eVar2.presentFragment(nk6Var11);
                        nk6Var11.i0(360928);
                        nk6Var11.h0(128);
                        break;
                }
            }
        });
        d89Var135.h = "tg://settings/power-saving/stickers";
        final byte b101 = 18;
        d89 d89Var136 = new d89(902, on6.L0(2131748544), null, on6.L0(2131746674), on6.L0(2131748532), R.drawable.msg2_battery, new Runnable() { // from class: y79
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b101;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        m09 m09Var = new m09(eVar2, 0, false);
                        m09Var.A0();
                        eVar2.showDialog(m09Var);
                        break;
                    case 1:
                        m09 m09Var2 = new m09(eVar2, 11, false);
                        m09Var2.A0();
                        eVar2.showDialog(m09Var2);
                        break;
                    case 2:
                        m09 m09Var3 = new m09(eVar2, 1, false);
                        m09Var3.A0();
                        eVar2.showDialog(m09Var3);
                        break;
                    case 3:
                        m09 m09Var4 = new m09(eVar2, 2, false);
                        m09Var4.A0();
                        eVar2.showDialog(m09Var4);
                        break;
                    case 4:
                        m09 m09Var5 = new m09(eVar2, 8, false);
                        m09Var5.A0();
                        eVar2.showDialog(m09Var5);
                        break;
                    case 5:
                        m09 m09Var6 = new m09(eVar2, 3, false);
                        m09Var6.A0();
                        eVar2.showDialog(m09Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        m09 m09Var7 = new m09(eVar2, 4, false);
                        m09Var7.A0();
                        eVar2.showDialog(m09Var7);
                        break;
                    case 8:
                        m09 m09Var8 = new m09(eVar2, 5, false);
                        m09Var8.A0();
                        eVar2.showDialog(m09Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        m09 m09Var9 = new m09(eVar2, 9, false);
                        m09Var9.A0();
                        eVar2.showDialog(m09Var9);
                        break;
                    case 11:
                        m09 m09Var10 = new m09(eVar2, 6, false);
                        m09Var10.A0();
                        eVar2.showDialog(m09Var10);
                        break;
                    case 12:
                        m09 m09Var11 = new m09(eVar2, 7, false);
                        m09Var11.A0();
                        eVar2.showDialog(m09Var11);
                        break;
                    case 13:
                        m09 m09Var12 = new m09(eVar2, 10, false);
                        m09Var12.A0();
                        eVar2.showDialog(m09Var12);
                        break;
                    case 14:
                        m09 m09Var13 = new m09(eVar2, 12, false);
                        m09Var13.A0();
                        eVar2.showDialog(m09Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new nk6());
                        break;
                    case 16:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.h0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new ht(0));
                        break;
                    case 18:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(3);
                        nk6Var2.h0(1);
                        break;
                    case 19:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.i0(3);
                        nk6Var3.h0(2);
                        break;
                    case 20:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.i0(28700);
                        nk6Var5.h0(16388);
                        break;
                    case 23:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        nk6Var6.i0(28700);
                        nk6Var6.h0(8200);
                        break;
                    case 24:
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(28700);
                        nk6Var7.h0(4112);
                        break;
                    case 25:
                        nk6 nk6Var8 = new nk6();
                        eVar2.presentFragment(nk6Var8);
                        nk6Var8.h0(360928);
                        break;
                    case 26:
                        nk6 nk6Var9 = new nk6();
                        eVar2.presentFragment(nk6Var9);
                        nk6Var9.i0(360928);
                        nk6Var9.h0(32);
                        break;
                    case 27:
                        nk6 nk6Var10 = new nk6();
                        eVar2.presentFragment(nk6Var10);
                        nk6Var10.i0(360928);
                        nk6Var10.h0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new ht(1));
                        break;
                    default:
                        nk6 nk6Var11 = new nk6();
                        eVar2.presentFragment(nk6Var11);
                        nk6Var11.i0(360928);
                        nk6Var11.h0(128);
                        break;
                }
            }
        });
        final byte b102 = 19;
        d89 d89Var137 = new d89(903, on6.L0(2131748546), null, on6.L0(2131746674), on6.L0(2131748532), R.drawable.msg2_battery, new Runnable() { // from class: y79
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b102;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        m09 m09Var = new m09(eVar2, 0, false);
                        m09Var.A0();
                        eVar2.showDialog(m09Var);
                        break;
                    case 1:
                        m09 m09Var2 = new m09(eVar2, 11, false);
                        m09Var2.A0();
                        eVar2.showDialog(m09Var2);
                        break;
                    case 2:
                        m09 m09Var3 = new m09(eVar2, 1, false);
                        m09Var3.A0();
                        eVar2.showDialog(m09Var3);
                        break;
                    case 3:
                        m09 m09Var4 = new m09(eVar2, 2, false);
                        m09Var4.A0();
                        eVar2.showDialog(m09Var4);
                        break;
                    case 4:
                        m09 m09Var5 = new m09(eVar2, 8, false);
                        m09Var5.A0();
                        eVar2.showDialog(m09Var5);
                        break;
                    case 5:
                        m09 m09Var6 = new m09(eVar2, 3, false);
                        m09Var6.A0();
                        eVar2.showDialog(m09Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        m09 m09Var7 = new m09(eVar2, 4, false);
                        m09Var7.A0();
                        eVar2.showDialog(m09Var7);
                        break;
                    case 8:
                        m09 m09Var8 = new m09(eVar2, 5, false);
                        m09Var8.A0();
                        eVar2.showDialog(m09Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        m09 m09Var9 = new m09(eVar2, 9, false);
                        m09Var9.A0();
                        eVar2.showDialog(m09Var9);
                        break;
                    case 11:
                        m09 m09Var10 = new m09(eVar2, 6, false);
                        m09Var10.A0();
                        eVar2.showDialog(m09Var10);
                        break;
                    case 12:
                        m09 m09Var11 = new m09(eVar2, 7, false);
                        m09Var11.A0();
                        eVar2.showDialog(m09Var11);
                        break;
                    case 13:
                        m09 m09Var12 = new m09(eVar2, 10, false);
                        m09Var12.A0();
                        eVar2.showDialog(m09Var12);
                        break;
                    case 14:
                        m09 m09Var13 = new m09(eVar2, 12, false);
                        m09Var13.A0();
                        eVar2.showDialog(m09Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new nk6());
                        break;
                    case 16:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.h0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new ht(0));
                        break;
                    case 18:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(3);
                        nk6Var2.h0(1);
                        break;
                    case 19:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.i0(3);
                        nk6Var3.h0(2);
                        break;
                    case 20:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.i0(28700);
                        nk6Var5.h0(16388);
                        break;
                    case 23:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        nk6Var6.i0(28700);
                        nk6Var6.h0(8200);
                        break;
                    case 24:
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(28700);
                        nk6Var7.h0(4112);
                        break;
                    case 25:
                        nk6 nk6Var8 = new nk6();
                        eVar2.presentFragment(nk6Var8);
                        nk6Var8.h0(360928);
                        break;
                    case 26:
                        nk6 nk6Var9 = new nk6();
                        eVar2.presentFragment(nk6Var9);
                        nk6Var9.i0(360928);
                        nk6Var9.h0(32);
                        break;
                    case 27:
                        nk6 nk6Var10 = new nk6();
                        eVar2.presentFragment(nk6Var10);
                        nk6Var10.i0(360928);
                        nk6Var10.h0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new ht(1));
                        break;
                    default:
                        nk6 nk6Var11 = new nk6();
                        eVar2.presentFragment(nk6Var11);
                        nk6Var11.i0(360928);
                        nk6Var11.h0(128);
                        break;
                }
            }
        });
        final byte b103 = 20;
        d89 d89Var138 = new d89(904, on6.L0(2131748537), on6.L0(2131746674), R.drawable.msg2_battery, new Runnable() { // from class: y79
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b103;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        m09 m09Var = new m09(eVar2, 0, false);
                        m09Var.A0();
                        eVar2.showDialog(m09Var);
                        break;
                    case 1:
                        m09 m09Var2 = new m09(eVar2, 11, false);
                        m09Var2.A0();
                        eVar2.showDialog(m09Var2);
                        break;
                    case 2:
                        m09 m09Var3 = new m09(eVar2, 1, false);
                        m09Var3.A0();
                        eVar2.showDialog(m09Var3);
                        break;
                    case 3:
                        m09 m09Var4 = new m09(eVar2, 2, false);
                        m09Var4.A0();
                        eVar2.showDialog(m09Var4);
                        break;
                    case 4:
                        m09 m09Var5 = new m09(eVar2, 8, false);
                        m09Var5.A0();
                        eVar2.showDialog(m09Var5);
                        break;
                    case 5:
                        m09 m09Var6 = new m09(eVar2, 3, false);
                        m09Var6.A0();
                        eVar2.showDialog(m09Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        m09 m09Var7 = new m09(eVar2, 4, false);
                        m09Var7.A0();
                        eVar2.showDialog(m09Var7);
                        break;
                    case 8:
                        m09 m09Var8 = new m09(eVar2, 5, false);
                        m09Var8.A0();
                        eVar2.showDialog(m09Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        m09 m09Var9 = new m09(eVar2, 9, false);
                        m09Var9.A0();
                        eVar2.showDialog(m09Var9);
                        break;
                    case 11:
                        m09 m09Var10 = new m09(eVar2, 6, false);
                        m09Var10.A0();
                        eVar2.showDialog(m09Var10);
                        break;
                    case 12:
                        m09 m09Var11 = new m09(eVar2, 7, false);
                        m09Var11.A0();
                        eVar2.showDialog(m09Var11);
                        break;
                    case 13:
                        m09 m09Var12 = new m09(eVar2, 10, false);
                        m09Var12.A0();
                        eVar2.showDialog(m09Var12);
                        break;
                    case 14:
                        m09 m09Var13 = new m09(eVar2, 12, false);
                        m09Var13.A0();
                        eVar2.showDialog(m09Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new nk6());
                        break;
                    case 16:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.h0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new ht(0));
                        break;
                    case 18:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(3);
                        nk6Var2.h0(1);
                        break;
                    case 19:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.i0(3);
                        nk6Var3.h0(2);
                        break;
                    case 20:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.i0(28700);
                        nk6Var5.h0(16388);
                        break;
                    case 23:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        nk6Var6.i0(28700);
                        nk6Var6.h0(8200);
                        break;
                    case 24:
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(28700);
                        nk6Var7.h0(4112);
                        break;
                    case 25:
                        nk6 nk6Var8 = new nk6();
                        eVar2.presentFragment(nk6Var8);
                        nk6Var8.h0(360928);
                        break;
                    case 26:
                        nk6 nk6Var9 = new nk6();
                        eVar2.presentFragment(nk6Var9);
                        nk6Var9.i0(360928);
                        nk6Var9.h0(32);
                        break;
                    case 27:
                        nk6 nk6Var10 = new nk6();
                        eVar2.presentFragment(nk6Var10);
                        nk6Var10.i0(360928);
                        nk6Var10.h0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new ht(1));
                        break;
                    default:
                        nk6 nk6Var11 = new nk6();
                        eVar2.presentFragment(nk6Var11);
                        nk6Var11.i0(360928);
                        nk6Var11.h0(128);
                        break;
                }
            }
        });
        d89Var138.h = "tg://settings/power-saving/emoji";
        final byte b104 = 22;
        d89 d89Var139 = new d89(905, on6.L0(2131748544), null, on6.L0(2131746674), on6.L0(2131748537), R.drawable.msg2_battery, new Runnable() { // from class: y79
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b104;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        m09 m09Var = new m09(eVar2, 0, false);
                        m09Var.A0();
                        eVar2.showDialog(m09Var);
                        break;
                    case 1:
                        m09 m09Var2 = new m09(eVar2, 11, false);
                        m09Var2.A0();
                        eVar2.showDialog(m09Var2);
                        break;
                    case 2:
                        m09 m09Var3 = new m09(eVar2, 1, false);
                        m09Var3.A0();
                        eVar2.showDialog(m09Var3);
                        break;
                    case 3:
                        m09 m09Var4 = new m09(eVar2, 2, false);
                        m09Var4.A0();
                        eVar2.showDialog(m09Var4);
                        break;
                    case 4:
                        m09 m09Var5 = new m09(eVar2, 8, false);
                        m09Var5.A0();
                        eVar2.showDialog(m09Var5);
                        break;
                    case 5:
                        m09 m09Var6 = new m09(eVar2, 3, false);
                        m09Var6.A0();
                        eVar2.showDialog(m09Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        m09 m09Var7 = new m09(eVar2, 4, false);
                        m09Var7.A0();
                        eVar2.showDialog(m09Var7);
                        break;
                    case 8:
                        m09 m09Var8 = new m09(eVar2, 5, false);
                        m09Var8.A0();
                        eVar2.showDialog(m09Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        m09 m09Var9 = new m09(eVar2, 9, false);
                        m09Var9.A0();
                        eVar2.showDialog(m09Var9);
                        break;
                    case 11:
                        m09 m09Var10 = new m09(eVar2, 6, false);
                        m09Var10.A0();
                        eVar2.showDialog(m09Var10);
                        break;
                    case 12:
                        m09 m09Var11 = new m09(eVar2, 7, false);
                        m09Var11.A0();
                        eVar2.showDialog(m09Var11);
                        break;
                    case 13:
                        m09 m09Var12 = new m09(eVar2, 10, false);
                        m09Var12.A0();
                        eVar2.showDialog(m09Var12);
                        break;
                    case 14:
                        m09 m09Var13 = new m09(eVar2, 12, false);
                        m09Var13.A0();
                        eVar2.showDialog(m09Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new nk6());
                        break;
                    case 16:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.h0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new ht(0));
                        break;
                    case 18:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(3);
                        nk6Var2.h0(1);
                        break;
                    case 19:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.i0(3);
                        nk6Var3.h0(2);
                        break;
                    case 20:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.i0(28700);
                        nk6Var5.h0(16388);
                        break;
                    case 23:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        nk6Var6.i0(28700);
                        nk6Var6.h0(8200);
                        break;
                    case 24:
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(28700);
                        nk6Var7.h0(4112);
                        break;
                    case 25:
                        nk6 nk6Var8 = new nk6();
                        eVar2.presentFragment(nk6Var8);
                        nk6Var8.h0(360928);
                        break;
                    case 26:
                        nk6 nk6Var9 = new nk6();
                        eVar2.presentFragment(nk6Var9);
                        nk6Var9.i0(360928);
                        nk6Var9.h0(32);
                        break;
                    case 27:
                        nk6 nk6Var10 = new nk6();
                        eVar2.presentFragment(nk6Var10);
                        nk6Var10.i0(360928);
                        nk6Var10.h0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new ht(1));
                        break;
                    default:
                        nk6 nk6Var11 = new nk6();
                        eVar2.presentFragment(nk6Var11);
                        nk6Var11.i0(360928);
                        nk6Var11.h0(128);
                        break;
                }
            }
        });
        final byte b105 = 23;
        d89 d89Var140 = new d89(906, on6.L0(2131748543), null, on6.L0(2131746674), on6.L0(2131748537), R.drawable.msg2_battery, new Runnable() { // from class: y79
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b105;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        m09 m09Var = new m09(eVar2, 0, false);
                        m09Var.A0();
                        eVar2.showDialog(m09Var);
                        break;
                    case 1:
                        m09 m09Var2 = new m09(eVar2, 11, false);
                        m09Var2.A0();
                        eVar2.showDialog(m09Var2);
                        break;
                    case 2:
                        m09 m09Var3 = new m09(eVar2, 1, false);
                        m09Var3.A0();
                        eVar2.showDialog(m09Var3);
                        break;
                    case 3:
                        m09 m09Var4 = new m09(eVar2, 2, false);
                        m09Var4.A0();
                        eVar2.showDialog(m09Var4);
                        break;
                    case 4:
                        m09 m09Var5 = new m09(eVar2, 8, false);
                        m09Var5.A0();
                        eVar2.showDialog(m09Var5);
                        break;
                    case 5:
                        m09 m09Var6 = new m09(eVar2, 3, false);
                        m09Var6.A0();
                        eVar2.showDialog(m09Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        m09 m09Var7 = new m09(eVar2, 4, false);
                        m09Var7.A0();
                        eVar2.showDialog(m09Var7);
                        break;
                    case 8:
                        m09 m09Var8 = new m09(eVar2, 5, false);
                        m09Var8.A0();
                        eVar2.showDialog(m09Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        m09 m09Var9 = new m09(eVar2, 9, false);
                        m09Var9.A0();
                        eVar2.showDialog(m09Var9);
                        break;
                    case 11:
                        m09 m09Var10 = new m09(eVar2, 6, false);
                        m09Var10.A0();
                        eVar2.showDialog(m09Var10);
                        break;
                    case 12:
                        m09 m09Var11 = new m09(eVar2, 7, false);
                        m09Var11.A0();
                        eVar2.showDialog(m09Var11);
                        break;
                    case 13:
                        m09 m09Var12 = new m09(eVar2, 10, false);
                        m09Var12.A0();
                        eVar2.showDialog(m09Var12);
                        break;
                    case 14:
                        m09 m09Var13 = new m09(eVar2, 12, false);
                        m09Var13.A0();
                        eVar2.showDialog(m09Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new nk6());
                        break;
                    case 16:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.h0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new ht(0));
                        break;
                    case 18:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(3);
                        nk6Var2.h0(1);
                        break;
                    case 19:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.i0(3);
                        nk6Var3.h0(2);
                        break;
                    case 20:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.i0(28700);
                        nk6Var5.h0(16388);
                        break;
                    case 23:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        nk6Var6.i0(28700);
                        nk6Var6.h0(8200);
                        break;
                    case 24:
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(28700);
                        nk6Var7.h0(4112);
                        break;
                    case 25:
                        nk6 nk6Var8 = new nk6();
                        eVar2.presentFragment(nk6Var8);
                        nk6Var8.h0(360928);
                        break;
                    case 26:
                        nk6 nk6Var9 = new nk6();
                        eVar2.presentFragment(nk6Var9);
                        nk6Var9.i0(360928);
                        nk6Var9.h0(32);
                        break;
                    case 27:
                        nk6 nk6Var10 = new nk6();
                        eVar2.presentFragment(nk6Var10);
                        nk6Var10.i0(360928);
                        nk6Var10.h0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new ht(1));
                        break;
                    default:
                        nk6 nk6Var11 = new nk6();
                        eVar2.presentFragment(nk6Var11);
                        nk6Var11.i0(360928);
                        nk6Var11.h0(128);
                        break;
                }
            }
        });
        final byte b106 = 24;
        d89 d89Var141 = new d89(907, on6.L0(2131748546), null, on6.L0(2131746674), on6.L0(2131748537), R.drawable.msg2_battery, new Runnable() { // from class: y79
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b106;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        m09 m09Var = new m09(eVar2, 0, false);
                        m09Var.A0();
                        eVar2.showDialog(m09Var);
                        break;
                    case 1:
                        m09 m09Var2 = new m09(eVar2, 11, false);
                        m09Var2.A0();
                        eVar2.showDialog(m09Var2);
                        break;
                    case 2:
                        m09 m09Var3 = new m09(eVar2, 1, false);
                        m09Var3.A0();
                        eVar2.showDialog(m09Var3);
                        break;
                    case 3:
                        m09 m09Var4 = new m09(eVar2, 2, false);
                        m09Var4.A0();
                        eVar2.showDialog(m09Var4);
                        break;
                    case 4:
                        m09 m09Var5 = new m09(eVar2, 8, false);
                        m09Var5.A0();
                        eVar2.showDialog(m09Var5);
                        break;
                    case 5:
                        m09 m09Var6 = new m09(eVar2, 3, false);
                        m09Var6.A0();
                        eVar2.showDialog(m09Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        m09 m09Var7 = new m09(eVar2, 4, false);
                        m09Var7.A0();
                        eVar2.showDialog(m09Var7);
                        break;
                    case 8:
                        m09 m09Var8 = new m09(eVar2, 5, false);
                        m09Var8.A0();
                        eVar2.showDialog(m09Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        m09 m09Var9 = new m09(eVar2, 9, false);
                        m09Var9.A0();
                        eVar2.showDialog(m09Var9);
                        break;
                    case 11:
                        m09 m09Var10 = new m09(eVar2, 6, false);
                        m09Var10.A0();
                        eVar2.showDialog(m09Var10);
                        break;
                    case 12:
                        m09 m09Var11 = new m09(eVar2, 7, false);
                        m09Var11.A0();
                        eVar2.showDialog(m09Var11);
                        break;
                    case 13:
                        m09 m09Var12 = new m09(eVar2, 10, false);
                        m09Var12.A0();
                        eVar2.showDialog(m09Var12);
                        break;
                    case 14:
                        m09 m09Var13 = new m09(eVar2, 12, false);
                        m09Var13.A0();
                        eVar2.showDialog(m09Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new nk6());
                        break;
                    case 16:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.h0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new ht(0));
                        break;
                    case 18:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(3);
                        nk6Var2.h0(1);
                        break;
                    case 19:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.i0(3);
                        nk6Var3.h0(2);
                        break;
                    case 20:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.i0(28700);
                        nk6Var5.h0(16388);
                        break;
                    case 23:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        nk6Var6.i0(28700);
                        nk6Var6.h0(8200);
                        break;
                    case 24:
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(28700);
                        nk6Var7.h0(4112);
                        break;
                    case 25:
                        nk6 nk6Var8 = new nk6();
                        eVar2.presentFragment(nk6Var8);
                        nk6Var8.h0(360928);
                        break;
                    case 26:
                        nk6 nk6Var9 = new nk6();
                        eVar2.presentFragment(nk6Var9);
                        nk6Var9.i0(360928);
                        nk6Var9.h0(32);
                        break;
                    case 27:
                        nk6 nk6Var10 = new nk6();
                        eVar2.presentFragment(nk6Var10);
                        nk6Var10.i0(360928);
                        nk6Var10.h0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new ht(1));
                        break;
                    default:
                        nk6 nk6Var11 = new nk6();
                        eVar2.presentFragment(nk6Var11);
                        nk6Var11.i0(360928);
                        nk6Var11.h0(128);
                        break;
                }
            }
        });
        final byte b107 = 25;
        d89 d89Var142 = new d89(908, on6.L0(2131748538), on6.L0(2131746674), R.drawable.msg2_battery, new Runnable() { // from class: y79
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b107;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        m09 m09Var = new m09(eVar2, 0, false);
                        m09Var.A0();
                        eVar2.showDialog(m09Var);
                        break;
                    case 1:
                        m09 m09Var2 = new m09(eVar2, 11, false);
                        m09Var2.A0();
                        eVar2.showDialog(m09Var2);
                        break;
                    case 2:
                        m09 m09Var3 = new m09(eVar2, 1, false);
                        m09Var3.A0();
                        eVar2.showDialog(m09Var3);
                        break;
                    case 3:
                        m09 m09Var4 = new m09(eVar2, 2, false);
                        m09Var4.A0();
                        eVar2.showDialog(m09Var4);
                        break;
                    case 4:
                        m09 m09Var5 = new m09(eVar2, 8, false);
                        m09Var5.A0();
                        eVar2.showDialog(m09Var5);
                        break;
                    case 5:
                        m09 m09Var6 = new m09(eVar2, 3, false);
                        m09Var6.A0();
                        eVar2.showDialog(m09Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        m09 m09Var7 = new m09(eVar2, 4, false);
                        m09Var7.A0();
                        eVar2.showDialog(m09Var7);
                        break;
                    case 8:
                        m09 m09Var8 = new m09(eVar2, 5, false);
                        m09Var8.A0();
                        eVar2.showDialog(m09Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        m09 m09Var9 = new m09(eVar2, 9, false);
                        m09Var9.A0();
                        eVar2.showDialog(m09Var9);
                        break;
                    case 11:
                        m09 m09Var10 = new m09(eVar2, 6, false);
                        m09Var10.A0();
                        eVar2.showDialog(m09Var10);
                        break;
                    case 12:
                        m09 m09Var11 = new m09(eVar2, 7, false);
                        m09Var11.A0();
                        eVar2.showDialog(m09Var11);
                        break;
                    case 13:
                        m09 m09Var12 = new m09(eVar2, 10, false);
                        m09Var12.A0();
                        eVar2.showDialog(m09Var12);
                        break;
                    case 14:
                        m09 m09Var13 = new m09(eVar2, 12, false);
                        m09Var13.A0();
                        eVar2.showDialog(m09Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new nk6());
                        break;
                    case 16:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.h0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new ht(0));
                        break;
                    case 18:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(3);
                        nk6Var2.h0(1);
                        break;
                    case 19:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.i0(3);
                        nk6Var3.h0(2);
                        break;
                    case 20:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.i0(28700);
                        nk6Var5.h0(16388);
                        break;
                    case 23:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        nk6Var6.i0(28700);
                        nk6Var6.h0(8200);
                        break;
                    case 24:
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(28700);
                        nk6Var7.h0(4112);
                        break;
                    case 25:
                        nk6 nk6Var8 = new nk6();
                        eVar2.presentFragment(nk6Var8);
                        nk6Var8.h0(360928);
                        break;
                    case 26:
                        nk6 nk6Var9 = new nk6();
                        eVar2.presentFragment(nk6Var9);
                        nk6Var9.i0(360928);
                        nk6Var9.h0(32);
                        break;
                    case 27:
                        nk6 nk6Var10 = new nk6();
                        eVar2.presentFragment(nk6Var10);
                        nk6Var10.i0(360928);
                        nk6Var10.h0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new ht(1));
                        break;
                    default:
                        nk6 nk6Var11 = new nk6();
                        eVar2.presentFragment(nk6Var11);
                        nk6Var11.i0(360928);
                        nk6Var11.h0(128);
                        break;
                }
            }
        });
        d89Var142.h = "tg://settings/power-saving/effects";
        final byte b108 = 26;
        d89 d89Var143 = new d89(909, on6.L0(2131748541), null, on6.L0(2131746674), on6.L0(2131748538), R.drawable.msg2_battery, new Runnable() { // from class: y79
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b108;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        m09 m09Var = new m09(eVar2, 0, false);
                        m09Var.A0();
                        eVar2.showDialog(m09Var);
                        break;
                    case 1:
                        m09 m09Var2 = new m09(eVar2, 11, false);
                        m09Var2.A0();
                        eVar2.showDialog(m09Var2);
                        break;
                    case 2:
                        m09 m09Var3 = new m09(eVar2, 1, false);
                        m09Var3.A0();
                        eVar2.showDialog(m09Var3);
                        break;
                    case 3:
                        m09 m09Var4 = new m09(eVar2, 2, false);
                        m09Var4.A0();
                        eVar2.showDialog(m09Var4);
                        break;
                    case 4:
                        m09 m09Var5 = new m09(eVar2, 8, false);
                        m09Var5.A0();
                        eVar2.showDialog(m09Var5);
                        break;
                    case 5:
                        m09 m09Var6 = new m09(eVar2, 3, false);
                        m09Var6.A0();
                        eVar2.showDialog(m09Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        m09 m09Var7 = new m09(eVar2, 4, false);
                        m09Var7.A0();
                        eVar2.showDialog(m09Var7);
                        break;
                    case 8:
                        m09 m09Var8 = new m09(eVar2, 5, false);
                        m09Var8.A0();
                        eVar2.showDialog(m09Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        m09 m09Var9 = new m09(eVar2, 9, false);
                        m09Var9.A0();
                        eVar2.showDialog(m09Var9);
                        break;
                    case 11:
                        m09 m09Var10 = new m09(eVar2, 6, false);
                        m09Var10.A0();
                        eVar2.showDialog(m09Var10);
                        break;
                    case 12:
                        m09 m09Var11 = new m09(eVar2, 7, false);
                        m09Var11.A0();
                        eVar2.showDialog(m09Var11);
                        break;
                    case 13:
                        m09 m09Var12 = new m09(eVar2, 10, false);
                        m09Var12.A0();
                        eVar2.showDialog(m09Var12);
                        break;
                    case 14:
                        m09 m09Var13 = new m09(eVar2, 12, false);
                        m09Var13.A0();
                        eVar2.showDialog(m09Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new nk6());
                        break;
                    case 16:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.h0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new ht(0));
                        break;
                    case 18:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(3);
                        nk6Var2.h0(1);
                        break;
                    case 19:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.i0(3);
                        nk6Var3.h0(2);
                        break;
                    case 20:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.i0(28700);
                        nk6Var5.h0(16388);
                        break;
                    case 23:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        nk6Var6.i0(28700);
                        nk6Var6.h0(8200);
                        break;
                    case 24:
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(28700);
                        nk6Var7.h0(4112);
                        break;
                    case 25:
                        nk6 nk6Var8 = new nk6();
                        eVar2.presentFragment(nk6Var8);
                        nk6Var8.h0(360928);
                        break;
                    case 26:
                        nk6 nk6Var9 = new nk6();
                        eVar2.presentFragment(nk6Var9);
                        nk6Var9.i0(360928);
                        nk6Var9.h0(32);
                        break;
                    case 27:
                        nk6 nk6Var10 = new nk6();
                        eVar2.presentFragment(nk6Var10);
                        nk6Var10.i0(360928);
                        nk6Var10.h0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new ht(1));
                        break;
                    default:
                        nk6 nk6Var11 = new nk6();
                        eVar2.presentFragment(nk6Var11);
                        nk6Var11.i0(360928);
                        nk6Var11.h0(128);
                        break;
                }
            }
        });
        d89Var143.h = "tg://settings/power-saving/background";
        final byte b109 = 27;
        d89 d89Var144 = new d89(910, on6.L0(2131748529), null, on6.L0(2131746674), on6.L0(2131748538), R.drawable.msg2_battery, new Runnable() { // from class: y79
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b109;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        m09 m09Var = new m09(eVar2, 0, false);
                        m09Var.A0();
                        eVar2.showDialog(m09Var);
                        break;
                    case 1:
                        m09 m09Var2 = new m09(eVar2, 11, false);
                        m09Var2.A0();
                        eVar2.showDialog(m09Var2);
                        break;
                    case 2:
                        m09 m09Var3 = new m09(eVar2, 1, false);
                        m09Var3.A0();
                        eVar2.showDialog(m09Var3);
                        break;
                    case 3:
                        m09 m09Var4 = new m09(eVar2, 2, false);
                        m09Var4.A0();
                        eVar2.showDialog(m09Var4);
                        break;
                    case 4:
                        m09 m09Var5 = new m09(eVar2, 8, false);
                        m09Var5.A0();
                        eVar2.showDialog(m09Var5);
                        break;
                    case 5:
                        m09 m09Var6 = new m09(eVar2, 3, false);
                        m09Var6.A0();
                        eVar2.showDialog(m09Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        m09 m09Var7 = new m09(eVar2, 4, false);
                        m09Var7.A0();
                        eVar2.showDialog(m09Var7);
                        break;
                    case 8:
                        m09 m09Var8 = new m09(eVar2, 5, false);
                        m09Var8.A0();
                        eVar2.showDialog(m09Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        m09 m09Var9 = new m09(eVar2, 9, false);
                        m09Var9.A0();
                        eVar2.showDialog(m09Var9);
                        break;
                    case 11:
                        m09 m09Var10 = new m09(eVar2, 6, false);
                        m09Var10.A0();
                        eVar2.showDialog(m09Var10);
                        break;
                    case 12:
                        m09 m09Var11 = new m09(eVar2, 7, false);
                        m09Var11.A0();
                        eVar2.showDialog(m09Var11);
                        break;
                    case 13:
                        m09 m09Var12 = new m09(eVar2, 10, false);
                        m09Var12.A0();
                        eVar2.showDialog(m09Var12);
                        break;
                    case 14:
                        m09 m09Var13 = new m09(eVar2, 12, false);
                        m09Var13.A0();
                        eVar2.showDialog(m09Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new nk6());
                        break;
                    case 16:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.h0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new ht(0));
                        break;
                    case 18:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(3);
                        nk6Var2.h0(1);
                        break;
                    case 19:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.i0(3);
                        nk6Var3.h0(2);
                        break;
                    case 20:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.i0(28700);
                        nk6Var5.h0(16388);
                        break;
                    case 23:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        nk6Var6.i0(28700);
                        nk6Var6.h0(8200);
                        break;
                    case 24:
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(28700);
                        nk6Var7.h0(4112);
                        break;
                    case 25:
                        nk6 nk6Var8 = new nk6();
                        eVar2.presentFragment(nk6Var8);
                        nk6Var8.h0(360928);
                        break;
                    case 26:
                        nk6 nk6Var9 = new nk6();
                        eVar2.presentFragment(nk6Var9);
                        nk6Var9.i0(360928);
                        nk6Var9.h0(32);
                        break;
                    case 27:
                        nk6 nk6Var10 = new nk6();
                        eVar2.presentFragment(nk6Var10);
                        nk6Var10.i0(360928);
                        nk6Var10.h0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new ht(1));
                        break;
                    default:
                        nk6 nk6Var11 = new nk6();
                        eVar2.presentFragment(nk6Var11);
                        nk6Var11.i0(360928);
                        nk6Var11.h0(128);
                        break;
                }
            }
        });
        final byte b110 = 29;
        d89 d89Var145 = new d89(911, on6.L0(2131748533), null, on6.L0(2131746674), on6.L0(2131748538), R.drawable.msg2_battery, new Runnable() { // from class: y79
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b110;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        m09 m09Var = new m09(eVar2, 0, false);
                        m09Var.A0();
                        eVar2.showDialog(m09Var);
                        break;
                    case 1:
                        m09 m09Var2 = new m09(eVar2, 11, false);
                        m09Var2.A0();
                        eVar2.showDialog(m09Var2);
                        break;
                    case 2:
                        m09 m09Var3 = new m09(eVar2, 1, false);
                        m09Var3.A0();
                        eVar2.showDialog(m09Var3);
                        break;
                    case 3:
                        m09 m09Var4 = new m09(eVar2, 2, false);
                        m09Var4.A0();
                        eVar2.showDialog(m09Var4);
                        break;
                    case 4:
                        m09 m09Var5 = new m09(eVar2, 8, false);
                        m09Var5.A0();
                        eVar2.showDialog(m09Var5);
                        break;
                    case 5:
                        m09 m09Var6 = new m09(eVar2, 3, false);
                        m09Var6.A0();
                        eVar2.showDialog(m09Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        m09 m09Var7 = new m09(eVar2, 4, false);
                        m09Var7.A0();
                        eVar2.showDialog(m09Var7);
                        break;
                    case 8:
                        m09 m09Var8 = new m09(eVar2, 5, false);
                        m09Var8.A0();
                        eVar2.showDialog(m09Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        m09 m09Var9 = new m09(eVar2, 9, false);
                        m09Var9.A0();
                        eVar2.showDialog(m09Var9);
                        break;
                    case 11:
                        m09 m09Var10 = new m09(eVar2, 6, false);
                        m09Var10.A0();
                        eVar2.showDialog(m09Var10);
                        break;
                    case 12:
                        m09 m09Var11 = new m09(eVar2, 7, false);
                        m09Var11.A0();
                        eVar2.showDialog(m09Var11);
                        break;
                    case 13:
                        m09 m09Var12 = new m09(eVar2, 10, false);
                        m09Var12.A0();
                        eVar2.showDialog(m09Var12);
                        break;
                    case 14:
                        m09 m09Var13 = new m09(eVar2, 12, false);
                        m09Var13.A0();
                        eVar2.showDialog(m09Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new nk6());
                        break;
                    case 16:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.h0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new ht(0));
                        break;
                    case 18:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(3);
                        nk6Var2.h0(1);
                        break;
                    case 19:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.i0(3);
                        nk6Var3.h0(2);
                        break;
                    case 20:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.i0(28700);
                        nk6Var5.h0(16388);
                        break;
                    case 23:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        nk6Var6.i0(28700);
                        nk6Var6.h0(8200);
                        break;
                    case 24:
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(28700);
                        nk6Var7.h0(4112);
                        break;
                    case 25:
                        nk6 nk6Var8 = new nk6();
                        eVar2.presentFragment(nk6Var8);
                        nk6Var8.h0(360928);
                        break;
                    case 26:
                        nk6 nk6Var9 = new nk6();
                        eVar2.presentFragment(nk6Var9);
                        nk6Var9.i0(360928);
                        nk6Var9.h0(32);
                        break;
                    case 27:
                        nk6 nk6Var10 = new nk6();
                        eVar2.presentFragment(nk6Var10);
                        nk6Var10.i0(360928);
                        nk6Var10.h0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new ht(1));
                        break;
                    default:
                        nk6 nk6Var11 = new nk6();
                        eVar2.presentFragment(nk6Var11);
                        nk6Var11.i0(360928);
                        nk6Var11.h0(128);
                        break;
                }
            }
        });
        if (hwa.e()) {
            final byte b111 = 0;
            d89Var22 = new d89(v18.w5, on6.L0(2131748540), null, on6.L0(2131746674), on6.L0(2131748538), R.drawable.msg2_battery, new Runnable() { // from class: z79
                @Override // java.lang.Runnable
                public final void run() {
                    byte b522 = b111;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b522) {
                        case 0:
                            nk6 nk6Var = new nk6();
                            eVar2.presentFragment(nk6Var);
                            nk6Var.i0(360928);
                            nk6Var.h0(256);
                            break;
                        case 1:
                            nk6 nk6Var2 = new nk6();
                            eVar2.presentFragment(nk6Var2);
                            nk6Var2.i0(360928);
                            nk6Var2.h0(32768);
                            break;
                        case 2:
                            nk6 nk6Var3 = new nk6();
                            eVar2.presentFragment(nk6Var3);
                            nk6Var3.h0(512);
                            break;
                        case 3:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 4:
                            nk6 nk6Var4 = new nk6();
                            eVar2.presentFragment(nk6Var4);
                            nk6Var4.h0(1024);
                            break;
                        case 5:
                            nk6 nk6Var5 = new nk6();
                            eVar2.presentFragment(nk6Var5);
                            nk6Var5.h0(2048);
                            break;
                        case 6:
                            nk6 nk6Var6 = new nk6();
                            eVar2.presentFragment(nk6Var6);
                            while (true) {
                                ArrayList arrayList = nk6Var6.s;
                                if (i >= arrayList.size()) {
                                    break;
                                } else if (((hk6) arrayList.get(i)).f) {
                                    nk6Var6.b.j1(new rh(nk6Var6, i, (byte) 12));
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
                            eVar2.showDialog(ek.R(eVar2, null));
                            break;
                        case 12:
                            l21.u(eVar2.getParentActivity(), on6.M0(2131743760, null));
                            break;
                        case 13:
                            l21.u(eVar2.getParentActivity(), on6.M0(2131746389, null));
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
                            eVar2.presentFragment(PasscodeActivity.u0());
                            break;
                        case 19:
                            nk6 nk6Var7 = new nk6();
                            eVar2.presentFragment(nk6Var7);
                            nk6Var7.i0(3);
                            nk6Var7.h0(2);
                            break;
                        case 20:
                            eVar2.presentFragment(new x8(3));
                            break;
                        case 21:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            break;
                        case 22:
                            m39 m39Var = new m39();
                            m39Var.getMessagesController().F0(true);
                            eVar2.presentFragment(m39Var);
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
            d89Var22 = null;
        }
        final byte b112 = 1;
        d89 d89Var146 = new d89(912, on6.L0(2131748534), null, on6.L0(2131746674), on6.L0(2131748538), R.drawable.msg2_battery, new Runnable() { // from class: z79
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b112;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.i0(360928);
                        nk6Var.h0(256);
                        break;
                    case 1:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(360928);
                        nk6Var2.h0(32768);
                        break;
                    case 2:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.h0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(1024);
                        break;
                    case 5:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.h0(2048);
                        break;
                    case 6:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        while (true) {
                            ArrayList arrayList = nk6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((hk6) arrayList.get(i)).f) {
                                nk6Var6.b.j1(new rh(nk6Var6, i, (byte) 12));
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
                        eVar2.showDialog(ek.R(eVar2, null));
                        break;
                    case 12:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131743760, null));
                        break;
                    case 13:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131746389, null));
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
                        eVar2.presentFragment(PasscodeActivity.u0());
                        break;
                    case 19:
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(3);
                        nk6Var7.h0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        m39 m39Var = new m39();
                        m39Var.getMessagesController().F0(true);
                        eVar2.presentFragment(m39Var);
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
        d89 d89Var147 = new d89(913, on6.L0(2131748539), on6.L0(2131746674), R.drawable.msg2_battery, new Runnable() { // from class: z79
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b113;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.i0(360928);
                        nk6Var.h0(256);
                        break;
                    case 1:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(360928);
                        nk6Var2.h0(32768);
                        break;
                    case 2:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.h0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(1024);
                        break;
                    case 5:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.h0(2048);
                        break;
                    case 6:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        while (true) {
                            ArrayList arrayList = nk6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((hk6) arrayList.get(i)).f) {
                                nk6Var6.b.j1(new rh(nk6Var6, i, (byte) 12));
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
                        eVar2.showDialog(ek.R(eVar2, null));
                        break;
                    case 12:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131743760, null));
                        break;
                    case 13:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131746389, null));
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
                        eVar2.presentFragment(PasscodeActivity.u0());
                        break;
                    case 19:
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(3);
                        nk6Var7.h0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        m39 m39Var = new m39();
                        m39Var.getMessagesController().F0(true);
                        eVar2.presentFragment(m39Var);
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
        d89Var147.h = "tg://settings/power-saving/call-animations";
        final byte b114 = 4;
        d89 d89Var148 = new d89(v18.q3, on6.L0(2131748542), on6.L0(2131746674), R.drawable.msg2_battery, new Runnable() { // from class: z79
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b114;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.i0(360928);
                        nk6Var.h0(256);
                        break;
                    case 1:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(360928);
                        nk6Var2.h0(32768);
                        break;
                    case 2:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.h0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(1024);
                        break;
                    case 5:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.h0(2048);
                        break;
                    case 6:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        while (true) {
                            ArrayList arrayList = nk6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((hk6) arrayList.get(i)).f) {
                                nk6Var6.b.j1(new rh(nk6Var6, i, (byte) 12));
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
                        eVar2.showDialog(ek.R(eVar2, null));
                        break;
                    case 12:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131743760, null));
                        break;
                    case 13:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131746389, null));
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
                        eVar2.presentFragment(PasscodeActivity.u0());
                        break;
                    case 19:
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(3);
                        nk6Var7.h0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        m39 m39Var = new m39();
                        m39Var.getMessagesController().F0(true);
                        eVar2.presentFragment(m39Var);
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
        d89Var148.h = "tg://settings/power-saving/videos";
        final byte b115 = 5;
        d89 d89Var149 = new d89(v18.p3, on6.L0(2131748545), on6.L0(2131746674), R.drawable.msg2_battery, new Runnable() { // from class: z79
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b115;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.i0(360928);
                        nk6Var.h0(256);
                        break;
                    case 1:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(360928);
                        nk6Var2.h0(32768);
                        break;
                    case 2:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.h0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(1024);
                        break;
                    case 5:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.h0(2048);
                        break;
                    case 6:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        while (true) {
                            ArrayList arrayList = nk6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((hk6) arrayList.get(i)).f) {
                                nk6Var6.b.j1(new rh(nk6Var6, i, (byte) 12));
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
                        eVar2.showDialog(ek.R(eVar2, null));
                        break;
                    case 12:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131743760, null));
                        break;
                    case 13:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131746389, null));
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
                        eVar2.presentFragment(PasscodeActivity.u0());
                        break;
                    case 19:
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(3);
                        nk6Var7.h0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        m39 m39Var = new m39();
                        m39Var.getMessagesController().F0(true);
                        eVar2.presentFragment(m39Var);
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
        d89Var149.h = "tg://settings/power-saving/gifs";
        final byte b116 = 6;
        d89 d89Var150 = new d89(914, on6.L0(2131748528), on6.L0(2131746674), R.drawable.msg2_battery, new Runnable() { // from class: z79
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b116;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.i0(360928);
                        nk6Var.h0(256);
                        break;
                    case 1:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(360928);
                        nk6Var2.h0(32768);
                        break;
                    case 2:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.h0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(1024);
                        break;
                    case 5:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.h0(2048);
                        break;
                    case 6:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        while (true) {
                            ArrayList arrayList = nk6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((hk6) arrayList.get(i)).f) {
                                nk6Var6.b.j1(new rh(nk6Var6, i, (byte) 12));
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
                        eVar2.showDialog(ek.R(eVar2, null));
                        break;
                    case 12:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131743760, null));
                        break;
                    case 13:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131746389, null));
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
                        eVar2.presentFragment(PasscodeActivity.u0());
                        break;
                    case 19:
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(3);
                        nk6Var7.h0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        m39 m39Var = new m39();
                        m39Var.getMessagesController().F0(true);
                        eVar2.presentFragment(m39Var);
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
        d89Var150.h = "tg://settings/power-saving/transitions";
        final byte b117 = 7;
        d89 d89Var151 = new d89(400, on6.L0(2131748739), R.drawable.msg2_language, new Runnable() { // from class: z79
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b117;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.i0(360928);
                        nk6Var.h0(256);
                        break;
                    case 1:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(360928);
                        nk6Var2.h0(32768);
                        break;
                    case 2:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.h0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(1024);
                        break;
                    case 5:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.h0(2048);
                        break;
                    case 6:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        while (true) {
                            ArrayList arrayList = nk6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((hk6) arrayList.get(i)).f) {
                                nk6Var6.b.j1(new rh(nk6Var6, i, (byte) 12));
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
                        eVar2.showDialog(ek.R(eVar2, null));
                        break;
                    case 12:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131743760, null));
                        break;
                    case 13:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131746389, null));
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
                        eVar2.presentFragment(PasscodeActivity.u0());
                        break;
                    case 19:
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(3);
                        nk6Var7.h0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        m39 m39Var = new m39();
                        m39Var.getMessagesController().F0(true);
                        eVar2.presentFragment(m39Var);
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
        d89Var151.h = "tg://settings/language";
        final byte b118 = 8;
        d89 d89Var152 = new d89(405, on6.L0(2131744925), on6.L0(2131748739), R.drawable.msg2_language, new Runnable() { // from class: z79
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b118;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.i0(360928);
                        nk6Var.h0(256);
                        break;
                    case 1:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(360928);
                        nk6Var2.h0(32768);
                        break;
                    case 2:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.h0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(1024);
                        break;
                    case 5:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.h0(2048);
                        break;
                    case 6:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        while (true) {
                            ArrayList arrayList = nk6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((hk6) arrayList.get(i)).f) {
                                nk6Var6.b.j1(new rh(nk6Var6, i, (byte) 12));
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
                        eVar2.showDialog(ek.R(eVar2, null));
                        break;
                    case 12:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131743760, null));
                        break;
                    case 13:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131746389, null));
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
                        eVar2.presentFragment(PasscodeActivity.u0());
                        break;
                    case 19:
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(3);
                        nk6Var7.h0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        m39 m39Var = new m39();
                        m39Var.getMessagesController().F0(true);
                        eVar2.presentFragment(m39Var);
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
        d89Var152.h = "tg://settings/language/show-button";
        if (ep7.s1(currentAccount).o4.s()) {
            final byte b119 = 10;
            d89 d89Var153 = new d89(406, on6.L0(2131751317), on6.L0(2131748739), R.drawable.msg2_language, new Runnable() { // from class: z79
                @Override // java.lang.Runnable
                public final void run() {
                    byte b522 = b119;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b522) {
                        case 0:
                            nk6 nk6Var = new nk6();
                            eVar2.presentFragment(nk6Var);
                            nk6Var.i0(360928);
                            nk6Var.h0(256);
                            break;
                        case 1:
                            nk6 nk6Var2 = new nk6();
                            eVar2.presentFragment(nk6Var2);
                            nk6Var2.i0(360928);
                            nk6Var2.h0(32768);
                            break;
                        case 2:
                            nk6 nk6Var3 = new nk6();
                            eVar2.presentFragment(nk6Var3);
                            nk6Var3.h0(512);
                            break;
                        case 3:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 4:
                            nk6 nk6Var4 = new nk6();
                            eVar2.presentFragment(nk6Var4);
                            nk6Var4.h0(1024);
                            break;
                        case 5:
                            nk6 nk6Var5 = new nk6();
                            eVar2.presentFragment(nk6Var5);
                            nk6Var5.h0(2048);
                            break;
                        case 6:
                            nk6 nk6Var6 = new nk6();
                            eVar2.presentFragment(nk6Var6);
                            while (true) {
                                ArrayList arrayList = nk6Var6.s;
                                if (i >= arrayList.size()) {
                                    break;
                                } else if (((hk6) arrayList.get(i)).f) {
                                    nk6Var6.b.j1(new rh(nk6Var6, i, (byte) 12));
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
                            eVar2.showDialog(ek.R(eVar2, null));
                            break;
                        case 12:
                            l21.u(eVar2.getParentActivity(), on6.M0(2131743760, null));
                            break;
                        case 13:
                            l21.u(eVar2.getParentActivity(), on6.M0(2131746389, null));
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
                            eVar2.presentFragment(PasscodeActivity.u0());
                            break;
                        case 19:
                            nk6 nk6Var7 = new nk6();
                            eVar2.presentFragment(nk6Var7);
                            nk6Var7.i0(3);
                            nk6Var7.h0(2);
                            break;
                        case 20:
                            eVar2.presentFragment(new x8(3));
                            break;
                        case 21:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            break;
                        case 22:
                            m39 m39Var = new m39();
                            m39Var.getMessagesController().F0(true);
                            eVar2.presentFragment(m39Var);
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
            d89Var153.h = "tg://settings/language/do-not-translate";
            d89Var43 = d89Var153;
        }
        final byte b120 = 11;
        d89 d89Var154 = new d89(402, on6.L0(2131753971), on6.L0(2131745077), R.drawable.msg2_help, new Runnable() { // from class: z79
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b120;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.i0(360928);
                        nk6Var.h0(256);
                        break;
                    case 1:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(360928);
                        nk6Var2.h0(32768);
                        break;
                    case 2:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.h0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(1024);
                        break;
                    case 5:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.h0(2048);
                        break;
                    case 6:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        while (true) {
                            ArrayList arrayList = nk6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((hk6) arrayList.get(i)).f) {
                                nk6Var6.b.j1(new rh(nk6Var6, i, (byte) 12));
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
                        eVar2.showDialog(ek.R(eVar2, null));
                        break;
                    case 12:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131743760, null));
                        break;
                    case 13:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131746389, null));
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
                        eVar2.presentFragment(PasscodeActivity.u0());
                        break;
                    case 19:
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(3);
                        nk6Var7.h0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        m39 m39Var = new m39();
                        m39Var.getMessagesController().F0(true);
                        eVar2.presentFragment(m39Var);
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
        d89Var154.h = "tg://settings/ask-question";
        final byte b121 = 12;
        d89 d89Var155 = new d89(403, on6.L0(2131743762), on6.L0(2131745077), R.drawable.msg2_help, new Runnable() { // from class: z79
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b121;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.i0(360928);
                        nk6Var.h0(256);
                        break;
                    case 1:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(360928);
                        nk6Var2.h0(32768);
                        break;
                    case 2:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.h0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(1024);
                        break;
                    case 5:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.h0(2048);
                        break;
                    case 6:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        while (true) {
                            ArrayList arrayList = nk6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((hk6) arrayList.get(i)).f) {
                                nk6Var6.b.j1(new rh(nk6Var6, i, (byte) 12));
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
                        eVar2.showDialog(ek.R(eVar2, null));
                        break;
                    case 12:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131743760, null));
                        break;
                    case 13:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131746389, null));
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
                        eVar2.presentFragment(PasscodeActivity.u0());
                        break;
                    case 19:
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(3);
                        nk6Var7.h0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        m39 m39Var = new m39();
                        m39Var.getMessagesController().F0(true);
                        eVar2.presentFragment(m39Var);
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
        d89Var155.h = "tg://settings/faq";
        final byte b122 = 13;
        d89 d89Var156 = new d89(404, on6.L0(2131746391), on6.L0(2131745077), R.drawable.msg2_help, new Runnable() { // from class: z79
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b122;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        nk6 nk6Var = new nk6();
                        eVar2.presentFragment(nk6Var);
                        nk6Var.i0(360928);
                        nk6Var.h0(256);
                        break;
                    case 1:
                        nk6 nk6Var2 = new nk6();
                        eVar2.presentFragment(nk6Var2);
                        nk6Var2.i0(360928);
                        nk6Var2.h0(32768);
                        break;
                    case 2:
                        nk6 nk6Var3 = new nk6();
                        eVar2.presentFragment(nk6Var3);
                        nk6Var3.h0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        nk6 nk6Var4 = new nk6();
                        eVar2.presentFragment(nk6Var4);
                        nk6Var4.h0(1024);
                        break;
                    case 5:
                        nk6 nk6Var5 = new nk6();
                        eVar2.presentFragment(nk6Var5);
                        nk6Var5.h0(2048);
                        break;
                    case 6:
                        nk6 nk6Var6 = new nk6();
                        eVar2.presentFragment(nk6Var6);
                        while (true) {
                            ArrayList arrayList = nk6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((hk6) arrayList.get(i)).f) {
                                nk6Var6.b.j1(new rh(nk6Var6, i, (byte) 12));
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
                        eVar2.showDialog(ek.R(eVar2, null));
                        break;
                    case 12:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131743760, null));
                        break;
                    case 13:
                        l21.u(eVar2.getParentActivity(), on6.M0(2131746389, null));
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
                        eVar2.presentFragment(PasscodeActivity.u0());
                        break;
                    case 19:
                        nk6 nk6Var7 = new nk6();
                        eVar2.presentFragment(nk6Var7);
                        nk6Var7.i0(3);
                        nk6Var7.h0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        m39 m39Var = new m39();
                        m39Var.getMessagesController().F0(true);
                        eVar2.presentFragment(m39Var);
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
        d89Var156.h = "tg://settings/privacy-policy";
        return new d89[]{d89Var23, d89Var24, d89Var25, d89Var26, d89Var27, d89Var28, d89Var29, d89Var30, d89Var31, d89Var32, d89Var33, d89Var34, d89Var35, d89Var36, d89Var37, d89Var38, d89Var39, d89Var, d89Var41, d89Var42, d89Var2, d89Var44, d89Var45, d89Var46, d89Var47, d89Var48, d89Var49, d89Var50, d89Var51, d89Var52, d89Var3, d89Var4, d89Var54, d89Var55, d89Var56, d89Var57, d89Var58, d89Var59, d89Var60, d89Var61, d89Var62, d89Var63, d89Var64, d89Var65, d89Var66, d89Var67, d89Var68, d89Var69, d89Var70, d89Var71, d89Var72, d89Var73, d89Var74, d89Var75, d89Var76, d89Var77, d89Var78, d89Var79, d89Var80, d89Var81, d89Var82, d89Var83, d89Var84, d89Var85, d89Var86, d89Var87, d89Var88, d89Var89, d89Var90, d89Var91, d89Var92, d89Var93, d89Var94, d89Var95, d89Var96, d89Var97, d89Var98, d89Var99, d89Var100, d89Var101, d89Var102, d89Var103, d89Var104, d89Var105, d89Var106, d89Var107, d89Var108, d89Var109, d89Var110, d89Var111, d89Var112, d89Var113, d89Var114, d89Var115, d89Var116, d89Var117, d89Var118, d89Var119, d89Var120, d89Var121, d89Var122, d89Var6, d89Var124, d89Var7, d89Var126, d89Var8, d89Var128, d89Var129, d89Var130, d89Var131, d89Var5, d89Var9, d89Var133, d89Var10, d89Var11, d89Var12, d89Var13, d89Var14, d89Var15, d89Var16, d89Var17, d89Var18, d89Var19, d89Var20, d89Var21, d89Var134, d89Var135, d89Var136, d89Var137, d89Var138, d89Var139, d89Var140, d89Var141, d89Var142, d89Var143, d89Var144, d89Var145, d89Var22, d89Var146, d89Var147, d89Var148, d89Var149, d89Var150, d89Var151, d89Var152, d89Var43, d89Var154, d89Var155, d89Var156};
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        return co9Var.f == 0;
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
            nk4.v(1, arrayList);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Object obj2 = arrayList.get(i);
            if (obj2 instanceof d89) {
                ((d89) obj2).g = i;
            } else if (obj2 instanceof ro7) {
                ((ro7) obj2).d = i;
            }
            linkedHashSet.add(obj2.toString());
        }
        ep7.e1().edit().putStringSet("settingsSearchRecent2", linkedHashSet).commit();
    }

    public final void H() {
        int i = this.f;
        TLRPC.WebPage webPage = ep7.s1(i).o2;
        this.I = webPage;
        if (webPage != null) {
            this.d.addAll(ep7.s1(i).n2);
        }
        if (this.I != null || this.J) {
            return;
        }
        this.J = true;
        TLRPC.TL_messages_getWebPage tL_messages_getWebPage = new TLRPC.TL_messages_getWebPage();
        tL_messages_getWebPage.url = on6.M0(2131743760, null);
        tL_messages_getWebPage.hash = 0;
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_getWebPage, new ic5(this, (byte) 23));
    }

    public final void J(String str) {
        this.H = str;
        if (this.y != null) {
            Utilities.g.a(this.y);
            this.y = null;
        }
        if (!TextUtils.isEmpty(str)) {
            iu3 iu3Var = Utilities.g;
            k39 k39Var = new k39(this, str, (byte) 17);
            this.y = k39Var;
            iu3Var.c(k39Var, 300L);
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
                ((ProfileActivity) this.e).S.d.setText(on6.M0(2131745075, null));
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
        f();
    }

    public final void K() {
        String[] strArr;
        d89 d89Var;
        HashMap hashMap = new HashMap();
        int i = 0;
        while (true) {
            d89[] d89VarArr = this.c;
            if (i >= d89VarArr.length) {
                break;
            }
            d89 d89Var2 = d89VarArr[i];
            if (d89Var2 != null) {
                hashMap.put(Integer.valueOf(d89Var2.f), this.c[i]);
            }
            i++;
        }
        Set<String> stringSet = ep7.e1().getStringSet("settingsSearchRecent2", null);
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
                        ro7 ro7Var = new ro7(readString, strArr, serializedData.readString(false));
                        ro7Var.d = readInt32;
                        arrayList.add(ro7Var);
                    } else if (readInt322 == 1 && (d89Var = (d89) hashMap.get(Integer.valueOf(serializedData.readInt32(false)))) != null && G(this.f, d89Var.f)) {
                        d89Var.g = readInt32;
                        arrayList.add(d89Var);
                    }
                } catch (Exception unused) {
                }
            }
        }
        Collections.sort(arrayList, new ku7(this, (byte) 12));
    }

    @Override // gn9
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

    @Override // gn9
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

    @Override // gn9
    public final void t(co9 co9Var, int i) {
        int i2 = co9Var.f;
        View view = co9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                ((og5) view).setText(on6.M0(2131745080, null));
                return;
            } else {
                if (i2 == 2) {
                    ((qq5) view).setText(on6.M0(2131745067, null));
                    return;
                }
                return;
            }
        }
        lta ltaVar = (lta) view;
        if (this.x) {
            int size = this.r.size();
            ArrayList arrayList = this.r;
            if (i >= size) {
                int l = xv2.l(1, i, arrayList);
                ltaVar.a((CharSequence) this.n.get(this.r.size() + l), ((ro7) this.s.get(l)).b, true, l < this.r.size() - 1);
                return;
            } else {
                d89 d89Var = (d89) arrayList.get(i);
                d89 d89Var2 = i > 0 ? (d89) this.r.get(i - 1) : null;
                ltaVar.b((CharSequence) this.n.get(i), d89Var.d, (d89Var2 == null || d89Var2.e != d89Var.e) ? d89Var.e : 0, i < this.r.size() - 1);
                return;
            }
        }
        ArrayList arrayList2 = this.w;
        if (!arrayList2.isEmpty()) {
            i--;
        }
        if (i >= arrayList2.size()) {
            int l2 = xv2.l(1, i, arrayList2);
            ro7 ro7Var = (ro7) this.d.get(l2);
            ltaVar.a(ro7Var.a, ro7Var.b, true, l2 < arrayList2.size() - 1);
            return;
        }
        Object obj = arrayList2.get(i);
        if (obj instanceof d89) {
            d89 d89Var3 = (d89) obj;
            ltaVar.a(d89Var3.a, d89Var3.d, false, i < arrayList2.size() - 1);
        } else if (obj instanceof ro7) {
            ro7 ro7Var2 = (ro7) obj;
            ltaVar.a(ro7Var2.a, ro7Var2.b, true, i < arrayList2.size() - 1);
        }
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        Context context = this.h;
        View qq5Var = i != 0 ? i != 1 ? new qq5(context, 16) : new og5(context, null) : new lta(context);
        qq5Var.setLayoutParams(new on9(-1, -2));
        return new lm9(qq5Var);
    }
}
