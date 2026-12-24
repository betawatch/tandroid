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
import org.telegram.tlgen.TLMethod_messages_getWebPage;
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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class q99 extends to9 {
    public String H;
    public TLRPC.WebPage I;
    public boolean J;
    public p99[] c;
    public final e e;
    public final int f;
    public final Context h;
    public boolean x;
    public l49 y;
    public final ArrayList d = new ArrayList();
    public ArrayList n = new ArrayList();
    public ArrayList r = new ArrayList();
    public ArrayList s = new ArrayList();
    public final ArrayList w = new ArrayList();

    public q99(e eVar, Context context) {
        this.e = eVar;
        this.f = eVar.getCurrentAccount();
        this.h = context;
        this.c = I(eVar);
        K();
    }

    public static boolean F(int i, int i2) {
        if (!pq7.v1(i).R3() || hwc.h(i).p()) {
            return i2 == -1 || pq7.v1(i).J0.get(i2, -1) != -1;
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

    public static p99[] I(final e eVar) {
        p99 p99Var;
        p99 p99Var2;
        p99 p99Var3;
        p99 p99Var4;
        p99 p99Var5;
        p99 p99Var6;
        p99 p99Var7;
        p99 p99Var8;
        p99 p99Var9;
        final byte b;
        p99 p99Var10;
        final byte b2;
        p99 p99Var11;
        p99 p99Var12;
        p99 p99Var13;
        p99 p99Var14;
        p99 p99Var15;
        p99 p99Var16;
        p99 p99Var17;
        p99 p99Var18;
        p99 p99Var19;
        p99 p99Var20;
        p99 p99Var21;
        p99 p99Var22;
        final int currentAccount = eVar.getCurrentAccount();
        p99 p99Var23 = new p99(500, xo6.L0(2131751187), 0, new l49(eVar, eVar.getResourceProvider(), (byte) 19));
        final byte b3 = 20;
        p99 p99Var24 = new p99(501, xo6.L0(2131752480), 0, new Runnable() { // from class: l99
            @Override // java.lang.Runnable
            public final void run() {
                byte b4 = b3;
                int i = 0;
                e eVar2 = eVar;
                switch (b4) {
                    case 0:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.i0(360928);
                        wl6Var.h0(256);
                        break;
                    case 1:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(360928);
                        wl6Var2.h0(32768);
                        break;
                    case 2:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.h0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(1024);
                        break;
                    case 5:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.h0(2048);
                        break;
                    case 6:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        while (true) {
                            ArrayList arrayList = wl6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ql6) arrayList.get(i)).f) {
                                wl6Var6.b.k1(new ri(wl6Var6, i, (byte) 11));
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
                        eVar2.showDialog(el.R(eVar2, null));
                        break;
                    case 12:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131743686, null));
                        break;
                    case 13:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131746344, null));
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
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(3);
                        wl6Var7.h0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        z49 z49Var = new z49();
                        z49Var.getMessagesController().G0(true);
                        eVar2.presentFragment(z49Var);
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
        p99Var24.h = "tg://settings/edit/change-number";
        final byte b4 = 2;
        p99 p99Var25 = new p99(502, xo6.L0(2131754461), 0, new Runnable() { // from class: n99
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
                        eVar2.presentFragment(new da1());
                        return;
                    case 20:
                        eVar2.presentFragment(new da1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new da1());
                        return;
                    case 23:
                        eVar2.presentFragment(new da1());
                        return;
                    case 24:
                        eVar2.presentFragment(new fe3());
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
                    } else if (hwc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ev6(i));
                }
            }
        });
        p99Var25.h = "tg://settings/edit/add-account";
        final byte b5 = 13;
        p99 p99Var26 = new p99(1, xo6.L0(2131747484), R.drawable.msg_notifications, new Runnable() { // from class: n99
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
                        eVar2.presentFragment(new da1());
                        return;
                    case 20:
                        eVar2.presentFragment(new da1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new da1());
                        return;
                    case 23:
                        eVar2.presentFragment(new da1());
                        return;
                    case 24:
                        eVar2.presentFragment(new fe3());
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
                    } else if (hwc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ev6(i));
                }
            }
        });
        p99Var26.h = "tg://settings/notifications";
        final byte b6 = 25;
        p99 p99Var27 = new p99(2, xo6.L0(2131747440), xo6.L0(2131747484), R.drawable.msg_notifications, new Runnable() { // from class: n99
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
                        eVar2.presentFragment(new da1());
                        return;
                    case 20:
                        eVar2.presentFragment(new da1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new da1());
                        return;
                    case 23:
                        eVar2.presentFragment(new da1());
                        return;
                    case 24:
                        eVar2.presentFragment(new fe3());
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
                    } else if (hwc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ev6(i));
                }
            }
        });
        p99Var27.h = "tg://settings/notifications/private-chats";
        p99 p99Var28 = new p99(3, xo6.L0(2131747469), xo6.L0(2131747484), R.drawable.msg_notifications, new ti0(eVar, (byte) 11));
        p99Var28.h = "tg://settings/notifications/groups";
        p99 p99Var29 = new p99(4, xo6.L0(2131747483), xo6.L0(2131747484), R.drawable.msg_notifications, new ti0(eVar, (byte) 23));
        p99Var29.h = "tg://settings/notifications/channels";
        final byte b7 = 5;
        p99 p99Var30 = new p99(5, xo6.L0(2131742721), "callsSectionRow", xo6.L0(2131747484), R.drawable.msg_notifications, new Runnable() { // from class: j99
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
                        xyb.s(0, eVar2);
                        break;
                    case 3:
                        xyb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 15:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 16:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        g8b g8bVar = new g8b();
                        g8bVar.w = (byte) 6;
                        g8bVar.o0();
                        eVar2.presentFragment(g8bVar);
                        break;
                    case 19:
                        g8b g8bVar2 = new g8b();
                        g8bVar2.w = (byte) 2;
                        g8bVar2.o0();
                        eVar2.presentFragment(g8bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        g8b g8bVar3 = new g8b();
                        g8bVar3.w = (byte) 1;
                        g8bVar3.o0();
                        eVar2.presentFragment(g8bVar3);
                        break;
                    case 22:
                        g8b g8bVar4 = new g8b();
                        g8bVar4.w = (byte) 4;
                        g8bVar4.o0();
                        eVar2.presentFragment(g8bVar4);
                        break;
                    case 23:
                        g8b g8bVar5 = new g8b();
                        g8bVar5.w = (byte) 3;
                        g8bVar5.o0();
                        eVar2.presentFragment(g8bVar5);
                        break;
                    case 24:
                        g8b g8bVar6 = new g8b();
                        g8bVar6.w = (byte) 10;
                        g8bVar6.o0();
                        eVar2.presentFragment(g8bVar6);
                        break;
                    case 25:
                        g8b g8bVar7 = new g8b();
                        g8bVar7.w = (byte) 11;
                        g8bVar7.o0();
                        eVar2.presentFragment(g8bVar7);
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
        p99 p99Var31 = new p99(6, xo6.L0(2131753687), "badgeNumberSection", xo6.L0(2131747484), R.drawable.msg_notifications, new Runnable() { // from class: j99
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
                        xyb.s(0, eVar2);
                        break;
                    case 3:
                        xyb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 15:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 16:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        g8b g8bVar = new g8b();
                        g8bVar.w = (byte) 6;
                        g8bVar.o0();
                        eVar2.presentFragment(g8bVar);
                        break;
                    case 19:
                        g8b g8bVar2 = new g8b();
                        g8bVar2.w = (byte) 2;
                        g8bVar2.o0();
                        eVar2.presentFragment(g8bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        g8b g8bVar3 = new g8b();
                        g8bVar3.w = (byte) 1;
                        g8bVar3.o0();
                        eVar2.presentFragment(g8bVar3);
                        break;
                    case 22:
                        g8b g8bVar4 = new g8b();
                        g8bVar4.w = (byte) 4;
                        g8bVar4.o0();
                        eVar2.presentFragment(g8bVar4);
                        break;
                    case 23:
                        g8b g8bVar5 = new g8b();
                        g8bVar5.w = (byte) 3;
                        g8bVar5.o0();
                        eVar2.presentFragment(g8bVar5);
                        break;
                    case 24:
                        g8b g8bVar6 = new g8b();
                        g8bVar6.w = (byte) 10;
                        g8bVar6.o0();
                        eVar2.presentFragment(g8bVar6);
                        break;
                    case 25:
                        g8b g8bVar7 = new g8b();
                        g8bVar7.w = (byte) 11;
                        g8bVar7.o0();
                        eVar2.presentFragment(g8bVar7);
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
        p99 p99Var32 = new p99(7, xo6.L0(2131748858), "inappSectionRow", xo6.L0(2131747484), R.drawable.msg_notifications, new Runnable() { // from class: j99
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
                        xyb.s(0, eVar2);
                        break;
                    case 3:
                        xyb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 15:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 16:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        g8b g8bVar = new g8b();
                        g8bVar.w = (byte) 6;
                        g8bVar.o0();
                        eVar2.presentFragment(g8bVar);
                        break;
                    case 19:
                        g8b g8bVar2 = new g8b();
                        g8bVar2.w = (byte) 2;
                        g8bVar2.o0();
                        eVar2.presentFragment(g8bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        g8b g8bVar3 = new g8b();
                        g8bVar3.w = (byte) 1;
                        g8bVar3.o0();
                        eVar2.presentFragment(g8bVar3);
                        break;
                    case 22:
                        g8b g8bVar4 = new g8b();
                        g8bVar4.w = (byte) 4;
                        g8bVar4.o0();
                        eVar2.presentFragment(g8bVar4);
                        break;
                    case 23:
                        g8b g8bVar5 = new g8b();
                        g8bVar5.w = (byte) 3;
                        g8bVar5.o0();
                        eVar2.presentFragment(g8bVar5);
                        break;
                    case 24:
                        g8b g8bVar6 = new g8b();
                        g8bVar6.w = (byte) 10;
                        g8bVar6.o0();
                        eVar2.presentFragment(g8bVar6);
                        break;
                    case 25:
                        g8b g8bVar7 = new g8b();
                        g8bVar7.w = (byte) 11;
                        g8bVar7.o0();
                        eVar2.presentFragment(g8bVar7);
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
        p99 p99Var33 = new p99(8, xo6.L0(2131751713), "contactJoinedRow", xo6.L0(2131747484), R.drawable.msg_notifications, new ti0(eVar, (byte) 28));
        p99Var33.h = "tg://settings/notifications/new-contacts";
        final byte b10 = 9;
        p99 p99Var34 = new p99(9, xo6.L0(2131746789), "pinnedMessageRow", xo6.L0(2131747484), R.drawable.msg_notifications, new Runnable() { // from class: k99
            @Override // java.lang.Runnable
            public final void run() {
                byte b11 = b10;
                e eVar2 = eVar;
                switch (b11) {
                    case 0:
                        z19 z19Var = new z19(eVar2, 0, false);
                        z19Var.B0();
                        eVar2.showDialog(z19Var);
                        break;
                    case 1:
                        z19 z19Var2 = new z19(eVar2, 11, false);
                        z19Var2.B0();
                        eVar2.showDialog(z19Var2);
                        break;
                    case 2:
                        z19 z19Var3 = new z19(eVar2, 1, false);
                        z19Var3.B0();
                        eVar2.showDialog(z19Var3);
                        break;
                    case 3:
                        z19 z19Var4 = new z19(eVar2, 2, false);
                        z19Var4.B0();
                        eVar2.showDialog(z19Var4);
                        break;
                    case 4:
                        z19 z19Var5 = new z19(eVar2, 8, false);
                        z19Var5.B0();
                        eVar2.showDialog(z19Var5);
                        break;
                    case 5:
                        z19 z19Var6 = new z19(eVar2, 3, false);
                        z19Var6.B0();
                        eVar2.showDialog(z19Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        z19 z19Var7 = new z19(eVar2, 4, false);
                        z19Var7.B0();
                        eVar2.showDialog(z19Var7);
                        break;
                    case 8:
                        z19 z19Var8 = new z19(eVar2, 5, false);
                        z19Var8.B0();
                        eVar2.showDialog(z19Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        z19 z19Var9 = new z19(eVar2, 9, false);
                        z19Var9.B0();
                        eVar2.showDialog(z19Var9);
                        break;
                    case 11:
                        z19 z19Var10 = new z19(eVar2, 6, false);
                        z19Var10.B0();
                        eVar2.showDialog(z19Var10);
                        break;
                    case 12:
                        z19 z19Var11 = new z19(eVar2, 7, false);
                        z19Var11.B0();
                        eVar2.showDialog(z19Var11);
                        break;
                    case 13:
                        z19 z19Var12 = new z19(eVar2, 10, false);
                        z19Var12.B0();
                        eVar2.showDialog(z19Var12);
                        break;
                    case 14:
                        z19 z19Var13 = new z19(eVar2, 12, false);
                        z19Var13.B0();
                        eVar2.showDialog(z19Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new wl6());
                        break;
                    case 16:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.h0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new iu(0));
                        break;
                    case 18:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(3);
                        wl6Var2.h0(1);
                        break;
                    case 19:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.i0(3);
                        wl6Var3.h0(2);
                        break;
                    case 20:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.i0(28700);
                        wl6Var5.h0(16388);
                        break;
                    case 23:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        wl6Var6.i0(28700);
                        wl6Var6.h0(8200);
                        break;
                    case 24:
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(28700);
                        wl6Var7.h0(4112);
                        break;
                    case 25:
                        wl6 wl6Var8 = new wl6();
                        eVar2.presentFragment(wl6Var8);
                        wl6Var8.h0(360928);
                        break;
                    case 26:
                        wl6 wl6Var9 = new wl6();
                        eVar2.presentFragment(wl6Var9);
                        wl6Var9.i0(360928);
                        wl6Var9.h0(32);
                        break;
                    case 27:
                        wl6 wl6Var10 = new wl6();
                        eVar2.presentFragment(wl6Var10);
                        wl6Var10.i0(360928);
                        wl6Var10.h0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new iu(1));
                        break;
                    default:
                        wl6 wl6Var11 = new wl6();
                        eVar2.presentFragment(wl6Var11);
                        wl6Var11.i0(360928);
                        wl6Var11.h0(128);
                        break;
                }
            }
        });
        p99Var34.h = "tg://settings/notifications/pinned-messages";
        final byte b11 = 21;
        p99 p99Var35 = new p99(10, xo6.L0(2131745670), "resetNotificationsRow", xo6.L0(2131747484), R.drawable.msg_notifications, new Runnable() { // from class: k99
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b11;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        z19 z19Var = new z19(eVar2, 0, false);
                        z19Var.B0();
                        eVar2.showDialog(z19Var);
                        break;
                    case 1:
                        z19 z19Var2 = new z19(eVar2, 11, false);
                        z19Var2.B0();
                        eVar2.showDialog(z19Var2);
                        break;
                    case 2:
                        z19 z19Var3 = new z19(eVar2, 1, false);
                        z19Var3.B0();
                        eVar2.showDialog(z19Var3);
                        break;
                    case 3:
                        z19 z19Var4 = new z19(eVar2, 2, false);
                        z19Var4.B0();
                        eVar2.showDialog(z19Var4);
                        break;
                    case 4:
                        z19 z19Var5 = new z19(eVar2, 8, false);
                        z19Var5.B0();
                        eVar2.showDialog(z19Var5);
                        break;
                    case 5:
                        z19 z19Var6 = new z19(eVar2, 3, false);
                        z19Var6.B0();
                        eVar2.showDialog(z19Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        z19 z19Var7 = new z19(eVar2, 4, false);
                        z19Var7.B0();
                        eVar2.showDialog(z19Var7);
                        break;
                    case 8:
                        z19 z19Var8 = new z19(eVar2, 5, false);
                        z19Var8.B0();
                        eVar2.showDialog(z19Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        z19 z19Var9 = new z19(eVar2, 9, false);
                        z19Var9.B0();
                        eVar2.showDialog(z19Var9);
                        break;
                    case 11:
                        z19 z19Var10 = new z19(eVar2, 6, false);
                        z19Var10.B0();
                        eVar2.showDialog(z19Var10);
                        break;
                    case 12:
                        z19 z19Var11 = new z19(eVar2, 7, false);
                        z19Var11.B0();
                        eVar2.showDialog(z19Var11);
                        break;
                    case 13:
                        z19 z19Var12 = new z19(eVar2, 10, false);
                        z19Var12.B0();
                        eVar2.showDialog(z19Var12);
                        break;
                    case 14:
                        z19 z19Var13 = new z19(eVar2, 12, false);
                        z19Var13.B0();
                        eVar2.showDialog(z19Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new wl6());
                        break;
                    case 16:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.h0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new iu(0));
                        break;
                    case 18:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(3);
                        wl6Var2.h0(1);
                        break;
                    case 19:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.i0(3);
                        wl6Var3.h0(2);
                        break;
                    case 20:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.i0(28700);
                        wl6Var5.h0(16388);
                        break;
                    case 23:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        wl6Var6.i0(28700);
                        wl6Var6.h0(8200);
                        break;
                    case 24:
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(28700);
                        wl6Var7.h0(4112);
                        break;
                    case 25:
                        wl6 wl6Var8 = new wl6();
                        eVar2.presentFragment(wl6Var8);
                        wl6Var8.h0(360928);
                        break;
                    case 26:
                        wl6 wl6Var9 = new wl6();
                        eVar2.presentFragment(wl6Var9);
                        wl6Var9.i0(360928);
                        wl6Var9.h0(32);
                        break;
                    case 27:
                        wl6 wl6Var10 = new wl6();
                        eVar2.presentFragment(wl6Var10);
                        wl6Var10.i0(360928);
                        wl6Var10.h0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new iu(1));
                        break;
                    default:
                        wl6 wl6Var11 = new wl6();
                        eVar2.presentFragment(wl6Var11);
                        wl6Var11.i0(360928);
                        wl6Var11.h0(128);
                        break;
                }
            }
        });
        p99Var35.h = "tg://settings/notifications/reset";
        final byte b12 = 3;
        p99 p99Var36 = new p99(11, xo6.L0(2131747438), "notificationsServiceRow", xo6.L0(2131747484), R.drawable.msg_notifications, new Runnable() { // from class: l99
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b12;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.i0(360928);
                        wl6Var.h0(256);
                        break;
                    case 1:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(360928);
                        wl6Var2.h0(32768);
                        break;
                    case 2:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.h0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(1024);
                        break;
                    case 5:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.h0(2048);
                        break;
                    case 6:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        while (true) {
                            ArrayList arrayList = wl6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ql6) arrayList.get(i)).f) {
                                wl6Var6.b.k1(new ri(wl6Var6, i, (byte) 11));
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
                        eVar2.showDialog(el.R(eVar2, null));
                        break;
                    case 12:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131743686, null));
                        break;
                    case 13:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131746344, null));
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
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(3);
                        wl6Var7.h0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        z49 z49Var = new z49();
                        z49Var.getMessagesController().G0(true);
                        eVar2.presentFragment(z49Var);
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
        p99 p99Var37 = new p99(12, xo6.L0(2131747437), "notificationsServiceConnectionRow", xo6.L0(2131747484), R.drawable.msg_notifications, new Runnable() { // from class: l99
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b13;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.i0(360928);
                        wl6Var.h0(256);
                        break;
                    case 1:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(360928);
                        wl6Var2.h0(32768);
                        break;
                    case 2:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.h0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(1024);
                        break;
                    case 5:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.h0(2048);
                        break;
                    case 6:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        while (true) {
                            ArrayList arrayList = wl6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ql6) arrayList.get(i)).f) {
                                wl6Var6.b.k1(new ri(wl6Var6, i, (byte) 11));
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
                        eVar2.showDialog(el.R(eVar2, null));
                        break;
                    case 12:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131743686, null));
                        break;
                    case 13:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131746344, null));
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
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(3);
                        wl6Var7.h0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        z49 z49Var = new z49();
                        z49Var.getMessagesController().G0(true);
                        eVar2.presentFragment(z49Var);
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
        p99 p99Var38 = new p99(13, xo6.L0(2131745834), "repeatRow", xo6.L0(2131747484), R.drawable.msg_notifications, new Runnable() { // from class: l99
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b14;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.i0(360928);
                        wl6Var.h0(256);
                        break;
                    case 1:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(360928);
                        wl6Var2.h0(32768);
                        break;
                    case 2:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.h0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(1024);
                        break;
                    case 5:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.h0(2048);
                        break;
                    case 6:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        while (true) {
                            ArrayList arrayList = wl6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ql6) arrayList.get(i)).f) {
                                wl6Var6.b.k1(new ri(wl6Var6, i, (byte) 11));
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
                        eVar2.showDialog(el.R(eVar2, null));
                        break;
                    case 12:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131743686, null));
                        break;
                    case 13:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131746344, null));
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
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(3);
                        wl6Var7.h0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        z49 z49Var = new z49();
                        z49Var.getMessagesController().G0(true);
                        eVar2.presentFragment(z49Var);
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
        p99 p99Var39 = new p99(100, xo6.L0(2131746334), R.drawable.msg_secret, new Runnable() { // from class: l99
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b15;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.i0(360928);
                        wl6Var.h0(256);
                        break;
                    case 1:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(360928);
                        wl6Var2.h0(32768);
                        break;
                    case 2:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.h0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(1024);
                        break;
                    case 5:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.h0(2048);
                        break;
                    case 6:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        while (true) {
                            ArrayList arrayList = wl6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ql6) arrayList.get(i)).f) {
                                wl6Var6.b.k1(new ri(wl6Var6, i, (byte) 11));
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
                        eVar2.showDialog(el.R(eVar2, null));
                        break;
                    case 12:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131743686, null));
                        break;
                    case 13:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131746344, null));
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
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(3);
                        wl6Var7.h0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        z49 z49Var = new z49();
                        z49Var.getMessagesController().G0(true);
                        eVar2.presentFragment(z49Var);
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
        p99Var39.h = "tg://settings/privacy";
        final byte b16 = 17;
        p99 p99Var40 = new p99(j38.t1, xo6.L0(2131743384), xo6.L0(2131746334), R.drawable.msg2_secret, new Runnable() { // from class: l99
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b16;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.i0(360928);
                        wl6Var.h0(256);
                        break;
                    case 1:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(360928);
                        wl6Var2.h0(32768);
                        break;
                    case 2:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.h0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(1024);
                        break;
                    case 5:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.h0(2048);
                        break;
                    case 6:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        while (true) {
                            ArrayList arrayList = wl6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ql6) arrayList.get(i)).f) {
                                wl6Var6.b.k1(new ri(wl6Var6, i, (byte) 11));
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
                        eVar2.showDialog(el.R(eVar2, null));
                        break;
                    case 12:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131743686, null));
                        break;
                    case 13:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131746344, null));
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
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(3);
                        wl6Var7.h0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        z49 z49Var = new z49();
                        z49Var.getMessagesController().G0(true);
                        eVar2.presentFragment(z49Var);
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
        p99Var40.h = "tg://settings/privacy/2sv";
        final byte b17 = 0;
        p99 p99Var41 = new p99(j38.H1, xo6.L0(2131753804), xo6.L0(2131746334), R.drawable.msg2_secret, new Runnable() { // from class: m99
            @Override // java.lang.Runnable
            public final void run() {
                byte b18 = b17;
                e eVar2 = eVar;
                int i = currentAccount;
                switch (b18) {
                    case 0:
                        if (hwc.h(i).t0 >= 0) {
                            eVar2.presentFragment(new q90());
                            break;
                        }
                        break;
                    default:
                        if (!hwc.h(i).p()) {
                            d61 b0 = d61.b0(eVar2);
                            b0.getClass();
                            d51 d51Var = new d51(b0.X(), null);
                            byte b19 = 0;
                            d51Var.h(R.raw.voip_muted, new String[0]);
                            String M0 = xo6.M0(2131746318, null);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                            int indexOf = M0.indexOf(42);
                            int lastIndexOf = M0.lastIndexOf(42);
                            if (indexOf >= 0) {
                                spannableStringBuilder.replace(indexOf, lastIndexOf + 1, (CharSequence) M0.substring(indexOf + 1, lastIndexOf));
                                spannableStringBuilder.setSpan(new a61(b0, b19), indexOf, lastIndexOf - 1, 33);
                            }
                            d51Var.b.setText(spannableStringBuilder);
                            d51Var.b.setSingleLine(false);
                            d51Var.b.setMaxLines(2);
                            b0.b(d51Var, 2750).j();
                            break;
                        } else {
                            eVar2.presentFragment(new PrivacyControlActivity(8, true));
                            break;
                        }
                }
            }
        });
        p99Var41.h = "tg://settings/privacy/auto-delete";
        final byte b18 = 18;
        p99 p99Var42 = new p99(j38.s1, xo6.L0(2131747219), xo6.L0(2131746334), R.drawable.msg2_secret, new Runnable() { // from class: l99
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b18;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.i0(360928);
                        wl6Var.h0(256);
                        break;
                    case 1:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(360928);
                        wl6Var2.h0(32768);
                        break;
                    case 2:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.h0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(1024);
                        break;
                    case 5:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.h0(2048);
                        break;
                    case 6:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        while (true) {
                            ArrayList arrayList = wl6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ql6) arrayList.get(i)).f) {
                                wl6Var6.b.k1(new ri(wl6Var6, i, (byte) 11));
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
                        eVar2.showDialog(el.R(eVar2, null));
                        break;
                    case 12:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131743686, null));
                        break;
                    case 13:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131746344, null));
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
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(3);
                        wl6Var7.h0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        z49 z49Var = new z49();
                        z49Var.getMessagesController().G0(true);
                        eVar2.presentFragment(z49Var);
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
        p99Var42.h = "tg://settings/privacy/passcode";
        p99 p99Var43 = null;
        if (yxa.i1) {
            p99Var = p99Var40;
            final byte b19 = 21;
            p99Var2 = new p99(j38.I1, xo6.L0(2131751125), "emailLoginRow", xo6.L0(2131746334), R.drawable.msg2_secret, new Runnable() { // from class: l99
                @Override // java.lang.Runnable
                public final void run() {
                    byte b42 = b19;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b42) {
                        case 0:
                            wl6 wl6Var = new wl6();
                            eVar2.presentFragment(wl6Var);
                            wl6Var.i0(360928);
                            wl6Var.h0(256);
                            break;
                        case 1:
                            wl6 wl6Var2 = new wl6();
                            eVar2.presentFragment(wl6Var2);
                            wl6Var2.i0(360928);
                            wl6Var2.h0(32768);
                            break;
                        case 2:
                            wl6 wl6Var3 = new wl6();
                            eVar2.presentFragment(wl6Var3);
                            wl6Var3.h0(512);
                            break;
                        case 3:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 4:
                            wl6 wl6Var4 = new wl6();
                            eVar2.presentFragment(wl6Var4);
                            wl6Var4.h0(1024);
                            break;
                        case 5:
                            wl6 wl6Var5 = new wl6();
                            eVar2.presentFragment(wl6Var5);
                            wl6Var5.h0(2048);
                            break;
                        case 6:
                            wl6 wl6Var6 = new wl6();
                            eVar2.presentFragment(wl6Var6);
                            while (true) {
                                ArrayList arrayList = wl6Var6.s;
                                if (i >= arrayList.size()) {
                                    break;
                                } else if (((ql6) arrayList.get(i)).f) {
                                    wl6Var6.b.k1(new ri(wl6Var6, i, (byte) 11));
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
                            eVar2.showDialog(el.R(eVar2, null));
                            break;
                        case 12:
                            m31.u(eVar2.getParentActivity(), xo6.M0(2131743686, null));
                            break;
                        case 13:
                            m31.u(eVar2.getParentActivity(), xo6.M0(2131746344, null));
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
                            wl6 wl6Var7 = new wl6();
                            eVar2.presentFragment(wl6Var7);
                            wl6Var7.i0(3);
                            wl6Var7.h0(2);
                            break;
                        case 20:
                            eVar2.presentFragment(new x8(3));
                            break;
                        case 21:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            break;
                        case 22:
                            z49 z49Var = new z49();
                            z49Var.getMessagesController().G0(true);
                            eVar2.presentFragment(z49Var);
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
            p99Var2.h = "tg://settings/privacy/login-email";
        } else {
            p99Var = p99Var40;
            p99Var2 = null;
        }
        final byte b20 = 22;
        p99 p99Var44 = new p99(101, xo6.L0(2131753635), xo6.L0(2131746334), R.drawable.msg_secret, new Runnable() { // from class: l99
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b20;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.i0(360928);
                        wl6Var.h0(256);
                        break;
                    case 1:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(360928);
                        wl6Var2.h0(32768);
                        break;
                    case 2:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.h0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(1024);
                        break;
                    case 5:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.h0(2048);
                        break;
                    case 6:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        while (true) {
                            ArrayList arrayList = wl6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ql6) arrayList.get(i)).f) {
                                wl6Var6.b.k1(new ri(wl6Var6, i, (byte) 11));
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
                        eVar2.showDialog(el.R(eVar2, null));
                        break;
                    case 12:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131743686, null));
                        break;
                    case 13:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131746344, null));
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
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(3);
                        wl6Var7.h0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        z49 z49Var = new z49();
                        z49Var.getMessagesController().G0(true);
                        eVar2.presentFragment(z49Var);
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
        p99Var44.h = "tg://settings/privacy/blocked";
        final byte b21 = 23;
        p99 p99Var45 = new p99(j38.u1, xo6.L0(2131745104), R.drawable.msg2_secret, new Runnable() { // from class: l99
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b21;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.i0(360928);
                        wl6Var.h0(256);
                        break;
                    case 1:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(360928);
                        wl6Var2.h0(32768);
                        break;
                    case 2:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.h0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(1024);
                        break;
                    case 5:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.h0(2048);
                        break;
                    case 6:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        while (true) {
                            ArrayList arrayList = wl6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ql6) arrayList.get(i)).f) {
                                wl6Var6.b.k1(new ri(wl6Var6, i, (byte) 11));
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
                        eVar2.showDialog(el.R(eVar2, null));
                        break;
                    case 12:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131743686, null));
                        break;
                    case 13:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131746344, null));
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
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(3);
                        wl6Var7.h0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        z49 z49Var = new z49();
                        z49Var.getMessagesController().G0(true);
                        eVar2.presentFragment(z49Var);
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
        p99Var45.h = "tg://settings/devices";
        final byte b22 = 24;
        p99 p99Var46 = new p99(j38.p1, xo6.L0(2131746353), xo6.L0(2131746334), R.drawable.msg_secret, new Runnable() { // from class: l99
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b22;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.i0(360928);
                        wl6Var.h0(256);
                        break;
                    case 1:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(360928);
                        wl6Var2.h0(32768);
                        break;
                    case 2:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.h0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(1024);
                        break;
                    case 5:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.h0(2048);
                        break;
                    case 6:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        while (true) {
                            ArrayList arrayList = wl6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ql6) arrayList.get(i)).f) {
                                wl6Var6.b.k1(new ri(wl6Var6, i, (byte) 11));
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
                        eVar2.showDialog(el.R(eVar2, null));
                        break;
                    case 12:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131743686, null));
                        break;
                    case 13:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131746344, null));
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
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(3);
                        wl6Var7.h0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        z49 z49Var = new z49();
                        z49Var.getMessagesController().G0(true);
                        eVar2.presentFragment(z49Var);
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
        p99Var46.h = "tg://settings/privacy/phone-number/";
        final byte b23 = 25;
        p99 p99Var47 = new p99(j38.m1, xo6.L0(2131746378), xo6.L0(2131746334), R.drawable.msg_secret, new Runnable() { // from class: l99
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b23;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.i0(360928);
                        wl6Var.h0(256);
                        break;
                    case 1:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(360928);
                        wl6Var2.h0(32768);
                        break;
                    case 2:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.h0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(1024);
                        break;
                    case 5:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.h0(2048);
                        break;
                    case 6:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        while (true) {
                            ArrayList arrayList = wl6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ql6) arrayList.get(i)).f) {
                                wl6Var6.b.k1(new ri(wl6Var6, i, (byte) 11));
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
                        eVar2.showDialog(el.R(eVar2, null));
                        break;
                    case 12:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131743686, null));
                        break;
                    case 13:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131746344, null));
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
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(3);
                        wl6Var7.h0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        z49 z49Var = new z49();
                        z49Var.getMessagesController().G0(true);
                        eVar2.presentFragment(z49Var);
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
        p99Var47.h = "tg://settings/privacy/last-seen";
        final byte b24 = 26;
        p99 p99Var48 = new p99(j38.n1, xo6.L0(2131746340), xo6.L0(2131746334), R.drawable.msg_secret, new Runnable() { // from class: l99
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b24;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.i0(360928);
                        wl6Var.h0(256);
                        break;
                    case 1:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(360928);
                        wl6Var2.h0(32768);
                        break;
                    case 2:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.h0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(1024);
                        break;
                    case 5:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.h0(2048);
                        break;
                    case 6:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        while (true) {
                            ArrayList arrayList = wl6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ql6) arrayList.get(i)).f) {
                                wl6Var6.b.k1(new ri(wl6Var6, i, (byte) 11));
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
                        eVar2.showDialog(el.R(eVar2, null));
                        break;
                    case 12:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131743686, null));
                        break;
                    case 13:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131746344, null));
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
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(3);
                        wl6Var7.h0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        z49 z49Var = new z49();
                        z49Var.getMessagesController().G0(true);
                        eVar2.presentFragment(z49Var);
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
        p99Var48.h = "tg://settings/privacy/profile-photos";
        final byte b25 = 27;
        p99 p99Var49 = new p99(j38.o1, xo6.L0(2131746400), xo6.L0(2131746334), R.drawable.msg_secret, new Runnable() { // from class: l99
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b25;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.i0(360928);
                        wl6Var.h0(256);
                        break;
                    case 1:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(360928);
                        wl6Var2.h0(32768);
                        break;
                    case 2:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.h0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(1024);
                        break;
                    case 5:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.h0(2048);
                        break;
                    case 6:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        while (true) {
                            ArrayList arrayList = wl6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ql6) arrayList.get(i)).f) {
                                wl6Var6.b.k1(new ri(wl6Var6, i, (byte) 11));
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
                        eVar2.showDialog(el.R(eVar2, null));
                        break;
                    case 12:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131743686, null));
                        break;
                    case 13:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131746344, null));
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
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(3);
                        wl6Var7.h0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        z49 z49Var = new z49();
                        z49Var.getMessagesController().G0(true);
                        eVar2.presentFragment(z49Var);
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
        p99Var49.h = "tg://settings/privacy/forwards";
        final byte b26 = 28;
        p99 p99Var50 = new p99(j38.G1, xo6.L0(2131746363), xo6.L0(2131746334), R.drawable.msg_secret, new Runnable() { // from class: l99
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b26;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.i0(360928);
                        wl6Var.h0(256);
                        break;
                    case 1:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(360928);
                        wl6Var2.h0(32768);
                        break;
                    case 2:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.h0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(1024);
                        break;
                    case 5:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.h0(2048);
                        break;
                    case 6:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        while (true) {
                            ArrayList arrayList = wl6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ql6) arrayList.get(i)).f) {
                                wl6Var6.b.k1(new ri(wl6Var6, i, (byte) 11));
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
                        eVar2.showDialog(el.R(eVar2, null));
                        break;
                    case 12:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131743686, null));
                        break;
                    case 13:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131746344, null));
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
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(3);
                        wl6Var7.h0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        z49 z49Var = new z49();
                        z49Var.getMessagesController().G0(true);
                        eVar2.presentFragment(z49Var);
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
        p99Var50.h = "tg://settings/privacy/calls/p2p";
        final byte b27 = 29;
        p99 p99Var51 = new p99(j38.q1, xo6.L0(2131752539), xo6.L0(2131746334), R.drawable.msg_secret, new Runnable() { // from class: l99
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b27;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.i0(360928);
                        wl6Var.h0(256);
                        break;
                    case 1:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(360928);
                        wl6Var2.h0(32768);
                        break;
                    case 2:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.h0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(1024);
                        break;
                    case 5:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.h0(2048);
                        break;
                    case 6:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        while (true) {
                            ArrayList arrayList = wl6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ql6) arrayList.get(i)).f) {
                                wl6Var6.b.k1(new ri(wl6Var6, i, (byte) 11));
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
                        eVar2.showDialog(el.R(eVar2, null));
                        break;
                    case 12:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131743686, null));
                        break;
                    case 13:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131746344, null));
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
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(3);
                        wl6Var7.h0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        z49 z49Var = new z49();
                        z49Var.getMessagesController().G0(true);
                        eVar2.presentFragment(z49Var);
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
        p99Var51.h = "tg://settings/privacy/calls";
        final byte b28 = 1;
        p99 p99Var52 = new p99(j38.r1, xo6.L0(2131746380), xo6.L0(2131746334), R.drawable.msg_secret, new Runnable() { // from class: n99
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
                        eVar2.presentFragment(new da1());
                        return;
                    case 20:
                        eVar2.presentFragment(new da1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new da1());
                        return;
                    case 23:
                        eVar2.presentFragment(new da1());
                        return;
                    case 24:
                        eVar2.presentFragment(new fe3());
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
                    } else if (hwc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ev6(i));
                }
            }
        });
        p99Var52.h = "tg://settings/privacy/invites";
        final byte b29 = 1;
        p99 p99Var53 = new p99(123, xo6.L0(2131746321), xo6.L0(2131746334), R.drawable.msg_secret, new Runnable() { // from class: m99
            @Override // java.lang.Runnable
            public final void run() {
                byte b182 = b29;
                e eVar2 = eVar;
                int i = currentAccount;
                switch (b182) {
                    case 0:
                        if (hwc.h(i).t0 >= 0) {
                            eVar2.presentFragment(new q90());
                            break;
                        }
                        break;
                    default:
                        if (!hwc.h(i).p()) {
                            d61 b0 = d61.b0(eVar2);
                            b0.getClass();
                            d51 d51Var = new d51(b0.X(), null);
                            byte b192 = 0;
                            d51Var.h(R.raw.voip_muted, new String[0]);
                            String M0 = xo6.M0(2131746318, null);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                            int indexOf = M0.indexOf(42);
                            int lastIndexOf = M0.lastIndexOf(42);
                            if (indexOf >= 0) {
                                spannableStringBuilder.replace(indexOf, lastIndexOf + 1, (CharSequence) M0.substring(indexOf + 1, lastIndexOf));
                                spannableStringBuilder.setSpan(new a61(b0, b192), indexOf, lastIndexOf - 1, 33);
                            }
                            d51Var.b.setText(spannableStringBuilder);
                            d51Var.b.setSingleLine(false);
                            d51Var.b.setMaxLines(2);
                            b0.b(d51Var, 2750).j();
                            break;
                        } else {
                            eVar2.presentFragment(new PrivacyControlActivity(8, true));
                            break;
                        }
                }
            }
        });
        p99Var53.h = "tg://settings/privacy/voice";
        if (pq7.v1(currentAccount).r4.a1.f()) {
            p99Var3 = p99Var53;
            final byte b30 = 3;
            p99Var4 = new p99(j38.F1, xo6.L0(2131754124), "newChatsRow", xo6.L0(2131746334), R.drawable.msg2_secret, new Runnable() { // from class: n99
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
                            eVar2.presentFragment(new da1());
                            return;
                        case 20:
                            eVar2.presentFragment(new da1());
                            return;
                        case 21:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            return;
                        case 22:
                            eVar2.presentFragment(new da1());
                            return;
                        case 23:
                            eVar2.presentFragment(new da1());
                            return;
                        case 24:
                            eVar2.presentFragment(new fe3());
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
                        } else if (hwc.h(i).o()) {
                            i++;
                        }
                    }
                    if (i >= 0) {
                        eVar2.presentFragment(new ev6(i));
                    }
                }
            });
            p99Var4.h = "tg://settings/privacy/archive-and-mute";
        } else {
            p99Var3 = p99Var53;
            p99Var4 = null;
        }
        final byte b31 = 4;
        p99 p99Var54 = new p99(j38.w1, xo6.L0(2131751519), "deleteAccountRow", xo6.L0(2131746334), R.drawable.msg2_secret, new Runnable() { // from class: n99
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
                        eVar2.presentFragment(new da1());
                        return;
                    case 20:
                        eVar2.presentFragment(new da1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new da1());
                        return;
                    case 23:
                        eVar2.presentFragment(new da1());
                        return;
                    case 24:
                        eVar2.presentFragment(new fe3());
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
                    } else if (hwc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ev6(i));
                }
            }
        });
        p99Var54.h = "tg://settings/privacy/self-destruct";
        final byte b32 = 5;
        p99 p99Var55 = new p99(j38.x1, xo6.L0(2131746360), "paymentsClearRow", xo6.L0(2131746334), R.drawable.msg2_secret, new Runnable() { // from class: n99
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
                        eVar2.presentFragment(new da1());
                        return;
                    case 20:
                        eVar2.presentFragment(new da1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new da1());
                        return;
                    case 23:
                        eVar2.presentFragment(new da1());
                        return;
                    case 24:
                        eVar2.presentFragment(new fe3());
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
                    } else if (hwc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ev6(i));
                }
            }
        });
        p99Var55.h = "tg://settings/privacy/data-settings/clear-payment-info";
        final byte b33 = 6;
        p99 p99Var56 = new p99(j38.y1, xo6.L0(2131742254), xo6.L0(2131746334), R.drawable.msg2_secret, new Runnable() { // from class: n99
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
                        eVar2.presentFragment(new da1());
                        return;
                    case 20:
                        eVar2.presentFragment(new da1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new da1());
                        return;
                    case 23:
                        eVar2.presentFragment(new da1());
                        return;
                    case 24:
                        eVar2.presentFragment(new fe3());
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
                    } else if (hwc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ev6(i));
                }
            }
        });
        p99Var56.h = "tg://settings/privacy/active-websites";
        final byte b34 = 7;
        p99 p99Var57 = new p99(j38.z1, xo6.L0(2131743742), "contactsDeleteRow", xo6.L0(2131746334), R.drawable.msg2_secret, new Runnable() { // from class: n99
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
                        eVar2.presentFragment(new da1());
                        return;
                    case 20:
                        eVar2.presentFragment(new da1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new da1());
                        return;
                    case 23:
                        eVar2.presentFragment(new da1());
                        return;
                    case 24:
                        eVar2.presentFragment(new fe3());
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
                    } else if (hwc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ev6(i));
                }
            }
        });
        p99Var57.h = "tg://settings/privacy/data-settings/delete-synced";
        final byte b35 = 8;
        p99 p99Var58 = new p99(j38.A1, xo6.L0(2131743744), "contactsSyncRow", xo6.L0(2131746334), R.drawable.msg2_secret, new Runnable() { // from class: n99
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
                        eVar2.presentFragment(new da1());
                        return;
                    case 20:
                        eVar2.presentFragment(new da1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new da1());
                        return;
                    case 23:
                        eVar2.presentFragment(new da1());
                        return;
                    case 24:
                        eVar2.presentFragment(new fe3());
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
                    } else if (hwc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ev6(i));
                }
            }
        });
        p99Var58.h = "tg://settings/privacy/data-settings/sync-contacts";
        final byte b36 = 9;
        p99 p99Var59 = new p99(j38.B1, xo6.L0(2131743858), "contactsSuggestRow", xo6.L0(2131746334), R.drawable.msg2_secret, new Runnable() { // from class: n99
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
                        eVar2.presentFragment(new da1());
                        return;
                    case 20:
                        eVar2.presentFragment(new da1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new da1());
                        return;
                    case 23:
                        eVar2.presentFragment(new da1());
                        return;
                    case 24:
                        eVar2.presentFragment(new fe3());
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
                    } else if (hwc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ev6(i));
                }
            }
        });
        p99Var59.h = "tg://settings/privacy/data-settings/suggest-contacts";
        final byte b37 = 11;
        p99 p99Var60 = new p99(j38.C1, xo6.L0(2131748325), "secretMapRow", xo6.L0(2131746334), R.drawable.msg2_secret, new Runnable() { // from class: n99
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
                        eVar2.presentFragment(new da1());
                        return;
                    case 20:
                        eVar2.presentFragment(new da1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new da1());
                        return;
                    case 23:
                        eVar2.presentFragment(new da1());
                        return;
                    case 24:
                        eVar2.presentFragment(new fe3());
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
                    } else if (hwc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ev6(i));
                }
            }
        });
        p99Var60.h = "tg://settings/privacy/data-settings/map-provider";
        final byte b38 = 12;
        p99 p99Var61 = new p99(j38.D1, xo6.L0(2131745243), "secretWebpageRow", xo6.L0(2131746334), R.drawable.msg2_secret, new Runnable() { // from class: n99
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
                        eVar2.presentFragment(new da1());
                        return;
                    case 20:
                        eVar2.presentFragment(new da1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new da1());
                        return;
                    case 23:
                        eVar2.presentFragment(new da1());
                        return;
                    case 24:
                        eVar2.presentFragment(new fe3());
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
                    } else if (hwc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ev6(i));
                }
            }
        });
        p99Var61.h = "tg://settings/privacy/data-settings/link-previews";
        final byte b39 = 14;
        p99 p99Var62 = new p99(j38.E1, xo6.L0(2131751378), R.drawable.msg2_devices, new Runnable() { // from class: n99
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
                        eVar2.presentFragment(new da1());
                        return;
                    case 20:
                        eVar2.presentFragment(new da1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new da1());
                        return;
                    case 23:
                        eVar2.presentFragment(new da1());
                        return;
                    case 24:
                        eVar2.presentFragment(new fe3());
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
                    } else if (hwc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ev6(i));
                }
            }
        });
        p99Var62.h = "tg://settings/devices";
        final byte b40 = 15;
        p99 p99Var63 = new p99(j38.F1, xo6.L0(2131743654), "terminateAllSessionsRow", xo6.L0(2131751378), R.drawable.msg2_devices, new Runnable() { // from class: n99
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
                        eVar2.presentFragment(new da1());
                        return;
                    case 20:
                        eVar2.presentFragment(new da1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new da1());
                        return;
                    case 23:
                        eVar2.presentFragment(new da1());
                        return;
                    case 24:
                        eVar2.presentFragment(new fe3());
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
                    } else if (hwc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ev6(i));
                }
            }
        });
        p99Var63.h = "tg://settings/devices/terminate-sessions";
        final byte b41 = 16;
        p99 p99Var64 = new p99(j38.G1, xo6.L0(2131748553), xo6.L0(2131751378), R.drawable.msg2_devices, new Runnable() { // from class: n99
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
                        eVar2.presentFragment(new da1());
                        return;
                    case 20:
                        eVar2.presentFragment(new da1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new da1());
                        return;
                    case 23:
                        eVar2.presentFragment(new da1());
                        return;
                    case 24:
                        eVar2.presentFragment(new fe3());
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
                    } else if (hwc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ev6(i));
                }
            }
        });
        p99Var64.h = "tg://settings/devices/link-desktop";
        final byte b42 = 17;
        p99 p99Var65 = new p99(j38.d3, xo6.L0(2131751600), R.drawable.msg2_data, new Runnable() { // from class: n99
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
                        eVar2.presentFragment(new da1());
                        return;
                    case 20:
                        eVar2.presentFragment(new da1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new da1());
                        return;
                    case 23:
                        eVar2.presentFragment(new da1());
                        return;
                    case 24:
                        eVar2.presentFragment(new fe3());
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
                    } else if (hwc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ev6(i));
                }
            }
        });
        p99Var65.h = "tg://settings/privacy/data-settings";
        final byte b43 = 18;
        p99 p99Var66 = new p99(j38.e3, xo6.L0(2131751599), "usageSectionRow", xo6.L0(2131751600), R.drawable.msg2_data, new Runnable() { // from class: n99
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
                        eVar2.presentFragment(new da1());
                        return;
                    case 20:
                        eVar2.presentFragment(new da1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new da1());
                        return;
                    case 23:
                        eVar2.presentFragment(new da1());
                        return;
                    case 24:
                        eVar2.presentFragment(new fe3());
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
                    } else if (hwc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ev6(i));
                }
            }
        });
        final byte b44 = 19;
        p99 p99Var67 = new p99(j38.f3, xo6.L0(2131744266), xo6.L0(2131751600), R.drawable.msg2_data, new Runnable() { // from class: n99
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
                        eVar2.presentFragment(new da1());
                        return;
                    case 20:
                        eVar2.presentFragment(new da1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new da1());
                        return;
                    case 23:
                        eVar2.presentFragment(new da1());
                        return;
                    case 24:
                        eVar2.presentFragment(new fe3());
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
                    } else if (hwc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ev6(i));
                }
            }
        });
        p99Var67.h = "tg://settings/data/storage";
        final byte b45 = 20;
        p99 p99Var68 = new p99(203, xo6.L0(2131748699), "keepMediaRow", xo6.L0(2131751600), xo6.L0(2131744266), R.drawable.msg2_data, new Runnable() { // from class: n99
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
                        eVar2.presentFragment(new da1());
                        return;
                    case 20:
                        eVar2.presentFragment(new da1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new da1());
                        return;
                    case 23:
                        eVar2.presentFragment(new da1());
                        return;
                    case 24:
                        eVar2.presentFragment(new fe3());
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
                    } else if (hwc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ev6(i));
                }
            }
        });
        final byte b46 = 22;
        p99 p99Var69 = new p99(j38.h3, xo6.L0(2131751998), "cacheRow", xo6.L0(2131751600), xo6.L0(2131744266), R.drawable.msg2_data, new Runnable() { // from class: n99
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
                        eVar2.presentFragment(new da1());
                        return;
                    case 20:
                        eVar2.presentFragment(new da1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new da1());
                        return;
                    case 23:
                        eVar2.presentFragment(new da1());
                        return;
                    case 24:
                        eVar2.presentFragment(new fe3());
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
                    } else if (hwc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ev6(i));
                }
            }
        });
        final byte b47 = 23;
        p99 p99Var70 = new p99(j38.i3, xo6.L0(2131748410), "databaseRow", xo6.L0(2131751600), xo6.L0(2131744266), R.drawable.msg2_data, new Runnable() { // from class: n99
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
                        eVar2.presentFragment(new da1());
                        return;
                    case 20:
                        eVar2.presentFragment(new da1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new da1());
                        return;
                    case 23:
                        eVar2.presentFragment(new da1());
                        return;
                    case 24:
                        eVar2.presentFragment(new fe3());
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
                    } else if (hwc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ev6(i));
                }
            }
        });
        final byte b48 = 24;
        p99 p99Var71 = new p99(j38.j3, xo6.L0(2131747929), xo6.L0(2131751600), R.drawable.msg2_data, new Runnable() { // from class: n99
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
                        eVar2.presentFragment(new da1());
                        return;
                    case 20:
                        eVar2.presentFragment(new da1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new da1());
                        return;
                    case 23:
                        eVar2.presentFragment(new da1());
                        return;
                    case 24:
                        eVar2.presentFragment(new fe3());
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
                    } else if (hwc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ev6(i));
                }
            }
        });
        p99Var71.h = "tg://settings/data/usage";
        final byte b49 = 26;
        p99 p99Var72 = new p99(j38.k3, xo6.L0(2131753721), "mediaDownloadSectionRow", xo6.L0(2131751600), R.drawable.msg2_data, new Runnable() { // from class: n99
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
                        eVar2.presentFragment(new da1());
                        return;
                    case 20:
                        eVar2.presentFragment(new da1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new da1());
                        return;
                    case 23:
                        eVar2.presentFragment(new da1());
                        return;
                    case 24:
                        eVar2.presentFragment(new fe3());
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
                    } else if (hwc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ev6(i));
                }
            }
        });
        final byte b50 = 27;
        p99 p99Var73 = new p99(j38.l3, xo6.L0(2131742227), xo6.L0(2131751600), R.drawable.msg2_data, new Runnable() { // from class: n99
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
                        eVar2.presentFragment(new da1());
                        return;
                    case 20:
                        eVar2.presentFragment(new da1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new da1());
                        return;
                    case 23:
                        eVar2.presentFragment(new da1());
                        return;
                    case 24:
                        eVar2.presentFragment(new fe3());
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
                    } else if (hwc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ev6(i));
                }
            }
        });
        final byte b51 = 28;
        p99 p99Var74 = new p99(j38.m3, xo6.L0(2131742229), xo6.L0(2131751600), R.drawable.msg2_data, new Runnable() { // from class: n99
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
                        eVar2.presentFragment(new da1());
                        return;
                    case 20:
                        eVar2.presentFragment(new da1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new da1());
                        return;
                    case 23:
                        eVar2.presentFragment(new da1());
                        return;
                    case 24:
                        eVar2.presentFragment(new fe3());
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
                    } else if (hwc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ev6(i));
                }
            }
        });
        final byte b52 = 29;
        p99 p99Var75 = new p99(j38.n3, xo6.L0(2131742228), xo6.L0(2131751600), R.drawable.msg2_data, new Runnable() { // from class: n99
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
                        eVar2.presentFragment(new da1());
                        return;
                    case 20:
                        eVar2.presentFragment(new da1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new da1());
                        return;
                    case 23:
                        eVar2.presentFragment(new da1());
                        return;
                    case 24:
                        eVar2.presentFragment(new fe3());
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
                    } else if (hwc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ev6(i));
                }
            }
        });
        p99 p99Var76 = new p99(j38.o3, xo6.L0(2131745669), "resetDownloadRow", xo6.L0(2131751600), R.drawable.msg2_data, new o99(eVar, (byte) 0));
        p99Var76.h = "tg://settings/data/auto-download/reset";
        p99 p99Var77 = new p99(215, xo6.L0(2131743884), "streamSectionRow", xo6.L0(2131751600), R.drawable.msg2_data, new o99(eVar, (byte) 1));
        p99 p99Var78 = new p99(j38.s3, xo6.L0(2131751067), "enableStreamRow", xo6.L0(2131751600), R.drawable.msg2_data, new ti0(eVar, (byte) 7));
        p99 p99Var79 = new p99(j38.t3, xo6.L0(2131752539), "callsSectionRow", xo6.L0(2131751600), R.drawable.msg2_data, new ti0(eVar, (byte) 8));
        p99 p99Var80 = new p99(j38.u3, xo6.L0(2131742671), "useLessDataForCallsRow", xo6.L0(2131751600), R.drawable.msg2_data, new ti0(eVar, (byte) 9));
        p99Var80.h = "tg://settings/data/use-less-data";
        p99 p99Var81 = new p99(j38.v3, xo6.L0(2131742700), "quickRepliesRow", xo6.L0(2131751600), R.drawable.msg2_data, new ti0(eVar, (byte) 10));
        p99 p99Var82 = new p99(j38.w3, xo6.L0(2131746162), xo6.L0(2131751600), R.drawable.msg2_data, new ti0(eVar, (byte) 12));
        p99Var82.h = "tg://settings/data/proxy";
        p99 p99Var83 = new p99(j38.v1, xo6.L0(2131746404), "clearDraftsRow", xo6.L0(2131751600), R.drawable.msg2_data, new ti0(eVar, (byte) 13));
        p99Var83.h = "tg://settings/privacy/data-settings/delete-cloud-drafts";
        p99 p99Var84 = new p99(j38.y3, xo6.L0(2131745488), "saveToGallerySectionRow", xo6.L0(2131751600), R.drawable.msg2_data, new ti0(eVar, (byte) 14));
        p99 p99Var85 = new p99(j38.z3, xo6.L0(2131745478), "saveToGalleryPeerRow", xo6.L0(2131751600), xo6.L0(2131745488), R.drawable.msg2_data, new ti0(eVar, (byte) 15));
        p99Var85.h = "tg://settings/data/save-to-photos/chats";
        p99 p99Var86 = new p99(j38.A3, xo6.L0(2131745485), "saveToGalleryGroupsRow", xo6.L0(2131751600), xo6.L0(2131745488), R.drawable.msg2_data, new ti0(eVar, (byte) 16));
        p99Var86.h = "tg://settings/data/save-to-photos/groups";
        p99 p99Var87 = new p99(j38.B3, xo6.L0(2131745487), "saveToGalleryChannelsRow", xo6.L0(2131751600), xo6.L0(2131745488), R.drawable.msg2_data, new ti0(eVar, (byte) 18));
        p99Var87.h = "tg://settings/data/save-to-photos/channels";
        p99 p99Var88 = new p99(j38.W4, xo6.L0(2131752134), R.drawable.msg2_discussion, new ti0(eVar, (byte) 19));
        p99Var88.h = "tg://settings/appearance/themes";
        p99 p99Var89 = new p99(j38.X4, xo6.L0(2131743637), "textSizeHeaderRow", xo6.L0(2131752134), R.drawable.msg2_discussion, new ti0(eVar, (byte) 20));
        p99Var89.h = "tg://settings/appearance/text-size";
        p99 p99Var90 = new p99(j38.Y4, xo6.L0(2131752493), xo6.L0(2131752134), R.drawable.msg2_discussion, new ti0(eVar, (byte) 21));
        p99Var90.h = "tg://settings/appearance/wallpapers";
        p99 p99Var91 = new p99(j38.Z4, xo6.L0(2131745091), null, xo6.L0(2131752134), xo6.L0(2131752168), R.drawable.msg2_discussion, new ti0(eVar, (byte) 22));
        p99 p99Var92 = new p99(j38.a5, xo6.L0(2131745666), "resetRow", xo6.L0(2131752134), xo6.L0(2131752168), R.drawable.msg2_discussion, new ti0(eVar, (byte) 24));
        p99 p99Var93 = new p99(j38.c5, xo6.L0(2131751934), "themeHeaderRow", xo6.L0(2131752134), R.drawable.msg2_discussion, new ti0(eVar, (byte) 25));
        p99 p99Var94 = new p99(j38.p5, xo6.L0(2131752821), null, xo6.L0(2131752134), R.drawable.msg2_discussion, new ti0(eVar, (byte) 26));
        p99 p99Var95 = new p99(j38.q5, xo6.L0(2131751635), "createNewThemeRow", xo6.L0(2131752134), xo6.L0(2131752821), R.drawable.msg2_discussion, new ti0(eVar, (byte) 27));
        p99Var95.h = "tg://settings/appearance/themes/create";
        p99 p99Var96 = new p99(j38.r5, xo6.L0(2131752783), "bubbleRadiusHeaderRow", xo6.L0(2131752134), R.drawable.msg2_discussion, new ti0(eVar, (byte) 29));
        p99Var96.h = "tg://settings/appearance/message-corners";
        final byte b53 = 0;
        p99 p99Var97 = new p99(j38.s5, xo6.L0(2131752149), "chatListHeaderRow", xo6.L0(2131752134), R.drawable.msg2_discussion, new Runnable() { // from class: j99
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
                        xyb.s(0, eVar2);
                        break;
                    case 3:
                        xyb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 15:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 16:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        g8b g8bVar = new g8b();
                        g8bVar.w = (byte) 6;
                        g8bVar.o0();
                        eVar2.presentFragment(g8bVar);
                        break;
                    case 19:
                        g8b g8bVar2 = new g8b();
                        g8bVar2.w = (byte) 2;
                        g8bVar2.o0();
                        eVar2.presentFragment(g8bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        g8b g8bVar3 = new g8b();
                        g8bVar3.w = (byte) 1;
                        g8bVar3.o0();
                        eVar2.presentFragment(g8bVar3);
                        break;
                    case 22:
                        g8b g8bVar4 = new g8b();
                        g8bVar4.w = (byte) 4;
                        g8bVar4.o0();
                        eVar2.presentFragment(g8bVar4);
                        break;
                    case 23:
                        g8b g8bVar5 = new g8b();
                        g8bVar5.w = (byte) 3;
                        g8bVar5.o0();
                        eVar2.presentFragment(g8bVar5);
                        break;
                    case 24:
                        g8b g8bVar6 = new g8b();
                        g8bVar6.w = (byte) 10;
                        g8bVar6.o0();
                        eVar2.presentFragment(g8bVar6);
                        break;
                    case 25:
                        g8b g8bVar7 = new g8b();
                        g8bVar7.w = (byte) 11;
                        g8bVar7.o0();
                        eVar2.presentFragment(g8bVar7);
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
        p99 p99Var98 = new p99(j38.t5, xo6.L0(2131752146), "swipeGestureHeaderRow", xo6.L0(2131752134), R.drawable.msg2_discussion, new Runnable() { // from class: j99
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
                        xyb.s(0, eVar2);
                        break;
                    case 3:
                        xyb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 15:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 16:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        g8b g8bVar = new g8b();
                        g8bVar.w = (byte) 6;
                        g8bVar.o0();
                        eVar2.presentFragment(g8bVar);
                        break;
                    case 19:
                        g8b g8bVar2 = new g8b();
                        g8bVar2.w = (byte) 2;
                        g8bVar2.o0();
                        eVar2.presentFragment(g8bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        g8b g8bVar3 = new g8b();
                        g8bVar3.w = (byte) 1;
                        g8bVar3.o0();
                        eVar2.presentFragment(g8bVar3);
                        break;
                    case 22:
                        g8b g8bVar4 = new g8b();
                        g8bVar4.w = (byte) 4;
                        g8bVar4.o0();
                        eVar2.presentFragment(g8bVar4);
                        break;
                    case 23:
                        g8b g8bVar5 = new g8b();
                        g8bVar5.w = (byte) 3;
                        g8bVar5.o0();
                        eVar2.presentFragment(g8bVar5);
                        break;
                    case 24:
                        g8b g8bVar6 = new g8b();
                        g8bVar6.w = (byte) 10;
                        g8bVar6.o0();
                        eVar2.presentFragment(g8bVar6);
                        break;
                    case 25:
                        g8b g8bVar7 = new g8b();
                        g8bVar7.w = (byte) 11;
                        g8bVar7.o0();
                        eVar2.presentFragment(g8bVar7);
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
        p99 p99Var99 = new p99(j38.u5, xo6.L0(2131754193), "appIconHeaderRow", xo6.L0(2131752134), R.drawable.msg2_discussion, new Runnable() { // from class: j99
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
                        xyb.s(0, eVar2);
                        break;
                    case 3:
                        xyb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 15:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 16:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        g8b g8bVar = new g8b();
                        g8bVar.w = (byte) 6;
                        g8bVar.o0();
                        eVar2.presentFragment(g8bVar);
                        break;
                    case 19:
                        g8b g8bVar2 = new g8b();
                        g8bVar2.w = (byte) 2;
                        g8bVar2.o0();
                        eVar2.presentFragment(g8bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        g8b g8bVar3 = new g8b();
                        g8bVar3.w = (byte) 1;
                        g8bVar3.o0();
                        eVar2.presentFragment(g8bVar3);
                        break;
                    case 22:
                        g8b g8bVar4 = new g8b();
                        g8bVar4.w = (byte) 4;
                        g8bVar4.o0();
                        eVar2.presentFragment(g8bVar4);
                        break;
                    case 23:
                        g8b g8bVar5 = new g8b();
                        g8bVar5.w = (byte) 3;
                        g8bVar5.o0();
                        eVar2.presentFragment(g8bVar5);
                        break;
                    case 24:
                        g8b g8bVar6 = new g8b();
                        g8bVar6.w = (byte) 10;
                        g8bVar6.o0();
                        eVar2.presentFragment(g8bVar6);
                        break;
                    case 25:
                        g8b g8bVar7 = new g8b();
                        g8bVar7.w = (byte) 11;
                        g8bVar7.o0();
                        eVar2.presentFragment(g8bVar7);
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
        p99Var99.h = "tg://settings/appearance/app-icon";
        final byte b56 = 3;
        p99 p99Var100 = new p99(j38.b5, xo6.L0(2131753738), xo6.L0(2131752134), R.drawable.msg2_discussion, new Runnable() { // from class: j99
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
                        xyb.s(0, eVar2);
                        break;
                    case 3:
                        xyb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 15:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 16:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        g8b g8bVar = new g8b();
                        g8bVar.w = (byte) 6;
                        g8bVar.o0();
                        eVar2.presentFragment(g8bVar);
                        break;
                    case 19:
                        g8b g8bVar2 = new g8b();
                        g8bVar2.w = (byte) 2;
                        g8bVar2.o0();
                        eVar2.presentFragment(g8bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        g8b g8bVar3 = new g8b();
                        g8bVar3.w = (byte) 1;
                        g8bVar3.o0();
                        eVar2.presentFragment(g8bVar3);
                        break;
                    case 22:
                        g8b g8bVar4 = new g8b();
                        g8bVar4.w = (byte) 4;
                        g8bVar4.o0();
                        eVar2.presentFragment(g8bVar4);
                        break;
                    case 23:
                        g8b g8bVar5 = new g8b();
                        g8bVar5.w = (byte) 3;
                        g8bVar5.o0();
                        eVar2.presentFragment(g8bVar5);
                        break;
                    case 24:
                        g8b g8bVar6 = new g8b();
                        g8bVar6.w = (byte) 10;
                        g8bVar6.o0();
                        eVar2.presentFragment(g8bVar6);
                        break;
                    case 25:
                        g8b g8bVar7 = new g8b();
                        g8bVar7.w = (byte) 11;
                        g8bVar7.o0();
                        eVar2.presentFragment(g8bVar7);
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
        p99 p99Var101 = new p99(j38.y5, xo6.L0(2131747815), "nextMediaTapRow", xo6.L0(2131752134), R.drawable.msg2_discussion, new Runnable() { // from class: j99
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
                        xyb.s(0, eVar2);
                        break;
                    case 3:
                        xyb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 15:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 16:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        g8b g8bVar = new g8b();
                        g8bVar.w = (byte) 6;
                        g8bVar.o0();
                        eVar2.presentFragment(g8bVar);
                        break;
                    case 19:
                        g8b g8bVar2 = new g8b();
                        g8bVar2.w = (byte) 2;
                        g8bVar2.o0();
                        eVar2.presentFragment(g8bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        g8b g8bVar3 = new g8b();
                        g8bVar3.w = (byte) 1;
                        g8bVar3.o0();
                        eVar2.presentFragment(g8bVar3);
                        break;
                    case 22:
                        g8b g8bVar4 = new g8b();
                        g8bVar4.w = (byte) 4;
                        g8bVar4.o0();
                        eVar2.presentFragment(g8bVar4);
                        break;
                    case 23:
                        g8b g8bVar5 = new g8b();
                        g8bVar5.w = (byte) 3;
                        g8bVar5.o0();
                        eVar2.presentFragment(g8bVar5);
                        break;
                    case 24:
                        g8b g8bVar6 = new g8b();
                        g8bVar6.w = (byte) 10;
                        g8bVar6.o0();
                        eVar2.presentFragment(g8bVar6);
                        break;
                    case 25:
                        g8b g8bVar7 = new g8b();
                        g8bVar7.w = (byte) 11;
                        g8bVar7.o0();
                        eVar2.presentFragment(g8bVar7);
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
        p99Var101.h = "tg://settings/appearance/tap-for-next-media";
        final byte b58 = 6;
        p99 p99Var102 = new p99(j38.x5, xo6.L0(2131745988), "raiseToListenRow", xo6.L0(2131752134), R.drawable.msg2_discussion, new Runnable() { // from class: j99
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
                        xyb.s(0, eVar2);
                        break;
                    case 3:
                        xyb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 15:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 16:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        g8b g8bVar = new g8b();
                        g8bVar.w = (byte) 6;
                        g8bVar.o0();
                        eVar2.presentFragment(g8bVar);
                        break;
                    case 19:
                        g8b g8bVar2 = new g8b();
                        g8bVar2.w = (byte) 2;
                        g8bVar2.o0();
                        eVar2.presentFragment(g8bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        g8b g8bVar3 = new g8b();
                        g8bVar3.w = (byte) 1;
                        g8bVar3.o0();
                        eVar2.presentFragment(g8bVar3);
                        break;
                    case 22:
                        g8b g8bVar4 = new g8b();
                        g8bVar4.w = (byte) 4;
                        g8bVar4.o0();
                        eVar2.presentFragment(g8bVar4);
                        break;
                    case 23:
                        g8b g8bVar5 = new g8b();
                        g8bVar5.w = (byte) 3;
                        g8bVar5.o0();
                        eVar2.presentFragment(g8bVar5);
                        break;
                    case 24:
                        g8b g8bVar6 = new g8b();
                        g8bVar6.w = (byte) 10;
                        g8bVar6.o0();
                        eVar2.presentFragment(g8bVar6);
                        break;
                    case 25:
                        g8b g8bVar7 = new g8b();
                        g8bVar7.w = (byte) 11;
                        g8bVar7.o0();
                        eVar2.presentFragment(g8bVar7);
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
        p99Var102.h = "tg://settings/data/raise-to-listen";
        final byte b59 = 7;
        p99 p99Var103 = new p99(j38.g5, xo6.L0(2131745986), "raiseToSpeakRow", xo6.L0(2131752134), R.drawable.msg2_discussion, new Runnable() { // from class: j99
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
                        xyb.s(0, eVar2);
                        break;
                    case 3:
                        xyb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 15:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 16:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        g8b g8bVar = new g8b();
                        g8bVar.w = (byte) 6;
                        g8bVar.o0();
                        eVar2.presentFragment(g8bVar);
                        break;
                    case 19:
                        g8b g8bVar2 = new g8b();
                        g8bVar2.w = (byte) 2;
                        g8bVar2.o0();
                        eVar2.presentFragment(g8bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        g8b g8bVar3 = new g8b();
                        g8bVar3.w = (byte) 1;
                        g8bVar3.o0();
                        eVar2.presentFragment(g8bVar3);
                        break;
                    case 22:
                        g8b g8bVar4 = new g8b();
                        g8bVar4.w = (byte) 4;
                        g8bVar4.o0();
                        eVar2.presentFragment(g8bVar4);
                        break;
                    case 23:
                        g8b g8bVar5 = new g8b();
                        g8bVar5.w = (byte) 3;
                        g8bVar5.o0();
                        eVar2.presentFragment(g8bVar5);
                        break;
                    case 24:
                        g8b g8bVar6 = new g8b();
                        g8bVar6.w = (byte) 10;
                        g8bVar6.o0();
                        eVar2.presentFragment(g8bVar6);
                        break;
                    case 25:
                        g8b g8bVar7 = new g8b();
                        g8bVar7.w = (byte) 11;
                        g8bVar7.o0();
                        eVar2.presentFragment(g8bVar7);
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
        p99Var103.h = "tg://settings/data/raise-to-speak";
        final byte b60 = 8;
        p99 p99Var104 = new p99(j38.w5, xo6.L0(2131746994), "pauseOnMediaRow", xo6.L0(2131752134), R.drawable.msg2_discussion, new Runnable() { // from class: j99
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
                        xyb.s(0, eVar2);
                        break;
                    case 3:
                        xyb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 15:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 16:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        g8b g8bVar = new g8b();
                        g8bVar.w = (byte) 6;
                        g8bVar.o0();
                        eVar2.presentFragment(g8bVar);
                        break;
                    case 19:
                        g8b g8bVar2 = new g8b();
                        g8bVar2.w = (byte) 2;
                        g8bVar2.o0();
                        eVar2.presentFragment(g8bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        g8b g8bVar3 = new g8b();
                        g8bVar3.w = (byte) 1;
                        g8bVar3.o0();
                        eVar2.presentFragment(g8bVar3);
                        break;
                    case 22:
                        g8b g8bVar4 = new g8b();
                        g8bVar4.w = (byte) 4;
                        g8bVar4.o0();
                        eVar2.presentFragment(g8bVar4);
                        break;
                    case 23:
                        g8b g8bVar5 = new g8b();
                        g8bVar5.w = (byte) 3;
                        g8bVar5.o0();
                        eVar2.presentFragment(g8bVar5);
                        break;
                    case 24:
                        g8b g8bVar6 = new g8b();
                        g8bVar6.w = (byte) 10;
                        g8bVar6.o0();
                        eVar2.presentFragment(g8bVar6);
                        break;
                    case 25:
                        g8b g8bVar7 = new g8b();
                        g8bVar7.w = (byte) 11;
                        g8bVar7.o0();
                        eVar2.presentFragment(g8bVar7);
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
        p99Var104.h = "tg://settings/data/pause-music";
        final byte b61 = 10;
        p99 p99Var105 = new p99(j38.v5, xo6.L0(2131748070), "bluetoothScoRow", xo6.L0(2131752134), R.drawable.msg2_discussion, new Runnable() { // from class: j99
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
                        xyb.s(0, eVar2);
                        break;
                    case 3:
                        xyb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 15:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 16:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        g8b g8bVar = new g8b();
                        g8bVar.w = (byte) 6;
                        g8bVar.o0();
                        eVar2.presentFragment(g8bVar);
                        break;
                    case 19:
                        g8b g8bVar2 = new g8b();
                        g8bVar2.w = (byte) 2;
                        g8bVar2.o0();
                        eVar2.presentFragment(g8bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        g8b g8bVar3 = new g8b();
                        g8bVar3.w = (byte) 1;
                        g8bVar3.o0();
                        eVar2.presentFragment(g8bVar3);
                        break;
                    case 22:
                        g8b g8bVar4 = new g8b();
                        g8bVar4.w = (byte) 4;
                        g8bVar4.o0();
                        eVar2.presentFragment(g8bVar4);
                        break;
                    case 23:
                        g8b g8bVar5 = new g8b();
                        g8bVar5.w = (byte) 3;
                        g8bVar5.o0();
                        eVar2.presentFragment(g8bVar5);
                        break;
                    case 24:
                        g8b g8bVar6 = new g8b();
                        g8bVar6.w = (byte) 10;
                        g8bVar6.o0();
                        eVar2.presentFragment(g8bVar6);
                        break;
                    case 25:
                        g8b g8bVar7 = new g8b();
                        g8bVar7.w = (byte) 11;
                        g8bVar7.o0();
                        eVar2.presentFragment(g8bVar7);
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
        p99 p99Var106 = new p99(j38.e5, xo6.L0(2131751361), "directShareRow", xo6.L0(2131752134), R.drawable.msg2_discussion, new Runnable() { // from class: j99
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
                        xyb.s(0, eVar2);
                        break;
                    case 3:
                        xyb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 15:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 16:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        g8b g8bVar = new g8b();
                        g8bVar.w = (byte) 6;
                        g8bVar.o0();
                        eVar2.presentFragment(g8bVar);
                        break;
                    case 19:
                        g8b g8bVar2 = new g8b();
                        g8bVar2.w = (byte) 2;
                        g8bVar2.o0();
                        eVar2.presentFragment(g8bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        g8b g8bVar3 = new g8b();
                        g8bVar3.w = (byte) 1;
                        g8bVar3.o0();
                        eVar2.presentFragment(g8bVar3);
                        break;
                    case 22:
                        g8b g8bVar4 = new g8b();
                        g8bVar4.w = (byte) 4;
                        g8bVar4.o0();
                        eVar2.presentFragment(g8bVar4);
                        break;
                    case 23:
                        g8b g8bVar5 = new g8b();
                        g8bVar5.w = (byte) 3;
                        g8bVar5.o0();
                        eVar2.presentFragment(g8bVar5);
                        break;
                    case 24:
                        g8b g8bVar6 = new g8b();
                        g8bVar6.w = (byte) 10;
                        g8bVar6.o0();
                        eVar2.presentFragment(g8bVar6);
                        break;
                    case 25:
                        g8b g8bVar7 = new g8b();
                        g8bVar7.w = (byte) 11;
                        g8bVar7.o0();
                        eVar2.presentFragment(g8bVar7);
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
        p99 p99Var107 = new p99(j38.h5, xo6.L0(2131745185), "sendByEnterRow", xo6.L0(2131752134), R.drawable.msg2_discussion, new Runnable() { // from class: j99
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
                        xyb.s(0, eVar2);
                        break;
                    case 3:
                        xyb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 15:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 16:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        g8b g8bVar = new g8b();
                        g8bVar.w = (byte) 6;
                        g8bVar.o0();
                        eVar2.presentFragment(g8bVar);
                        break;
                    case 19:
                        g8b g8bVar2 = new g8b();
                        g8bVar2.w = (byte) 2;
                        g8bVar2.o0();
                        eVar2.presentFragment(g8bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        g8b g8bVar3 = new g8b();
                        g8bVar3.w = (byte) 1;
                        g8bVar3.o0();
                        eVar2.presentFragment(g8bVar3);
                        break;
                    case 22:
                        g8b g8bVar4 = new g8b();
                        g8bVar4.w = (byte) 4;
                        g8bVar4.o0();
                        eVar2.presentFragment(g8bVar4);
                        break;
                    case 23:
                        g8b g8bVar5 = new g8b();
                        g8bVar5.w = (byte) 3;
                        g8bVar5.o0();
                        eVar2.presentFragment(g8bVar5);
                        break;
                    case 24:
                        g8b g8bVar6 = new g8b();
                        g8bVar6.w = (byte) 10;
                        g8bVar6.o0();
                        eVar2.presentFragment(g8bVar6);
                        break;
                    case 25:
                        g8b g8bVar7 = new g8b();
                        g8bVar7.w = (byte) 11;
                        g8bVar7.o0();
                        eVar2.presentFragment(g8bVar7);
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
        p99 p99Var108 = new p99(j38.o5, xo6.L0(2131751290), "distanceRow", xo6.L0(2131752134), R.drawable.msg2_discussion, new Runnable() { // from class: j99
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
                        xyb.s(0, eVar2);
                        break;
                    case 3:
                        xyb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 15:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 16:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        g8b g8bVar = new g8b();
                        g8bVar.w = (byte) 6;
                        g8bVar.o0();
                        eVar2.presentFragment(g8bVar);
                        break;
                    case 19:
                        g8b g8bVar2 = new g8b();
                        g8bVar2.w = (byte) 2;
                        g8bVar2.o0();
                        eVar2.presentFragment(g8bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        g8b g8bVar3 = new g8b();
                        g8bVar3.w = (byte) 1;
                        g8bVar3.o0();
                        eVar2.presentFragment(g8bVar3);
                        break;
                    case 22:
                        g8b g8bVar4 = new g8b();
                        g8bVar4.w = (byte) 4;
                        g8bVar4.o0();
                        eVar2.presentFragment(g8bVar4);
                        break;
                    case 23:
                        g8b g8bVar5 = new g8b();
                        g8bVar5.w = (byte) 3;
                        g8bVar5.o0();
                        eVar2.presentFragment(g8bVar5);
                        break;
                    case 24:
                        g8b g8bVar6 = new g8b();
                        g8bVar6.w = (byte) 10;
                        g8bVar6.o0();
                        eVar2.presentFragment(g8bVar6);
                        break;
                    case 25:
                        g8b g8bVar7 = new g8b();
                        g8bVar7.w = (byte) 11;
                        g8bVar7.o0();
                        eVar2.presentFragment(g8bVar7);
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
        p99 p99Var109 = new p99(1000, xo6.L0(2131744754), xo6.L0(2131752134), R.drawable.msg2_speech, new Runnable() { // from class: j99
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
                        xyb.s(0, eVar2);
                        break;
                    case 3:
                        xyb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 15:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 16:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        g8b g8bVar = new g8b();
                        g8bVar.w = (byte) 6;
                        g8bVar.o0();
                        eVar2.presentFragment(g8bVar);
                        break;
                    case 19:
                        g8b g8bVar2 = new g8b();
                        g8bVar2.w = (byte) 2;
                        g8bVar2.o0();
                        eVar2.presentFragment(g8bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        g8b g8bVar3 = new g8b();
                        g8bVar3.w = (byte) 1;
                        g8bVar3.o0();
                        eVar2.presentFragment(g8bVar3);
                        break;
                    case 22:
                        g8b g8bVar4 = new g8b();
                        g8bVar4.w = (byte) 4;
                        g8bVar4.o0();
                        eVar2.presentFragment(g8bVar4);
                        break;
                    case 23:
                        g8b g8bVar5 = new g8b();
                        g8bVar5.w = (byte) 3;
                        g8bVar5.o0();
                        eVar2.presentFragment(g8bVar5);
                        break;
                    case 24:
                        g8b g8bVar6 = new g8b();
                        g8bVar6.w = (byte) 10;
                        g8bVar6.o0();
                        eVar2.presentFragment(g8bVar6);
                        break;
                    case 25:
                        g8b g8bVar7 = new g8b();
                        g8bVar7.w = (byte) 11;
                        g8bVar7.o0();
                        eVar2.presentFragment(g8bVar7);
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
        p99 p99Var110 = new p99(1001, xo6.L0(2131744751), null, xo6.L0(2131752134), xo6.L0(2131744754), R.drawable.msg2_speech, new Runnable() { // from class: j99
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
                        xyb.s(0, eVar2);
                        break;
                    case 3:
                        xyb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 15:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 16:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        g8b g8bVar = new g8b();
                        g8bVar.w = (byte) 6;
                        g8bVar.o0();
                        eVar2.presentFragment(g8bVar);
                        break;
                    case 19:
                        g8b g8bVar2 = new g8b();
                        g8bVar2.w = (byte) 2;
                        g8bVar2.o0();
                        eVar2.presentFragment(g8bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        g8b g8bVar3 = new g8b();
                        g8bVar3.w = (byte) 1;
                        g8bVar3.o0();
                        eVar2.presentFragment(g8bVar3);
                        break;
                    case 22:
                        g8b g8bVar4 = new g8b();
                        g8bVar4.w = (byte) 4;
                        g8bVar4.o0();
                        eVar2.presentFragment(g8bVar4);
                        break;
                    case 23:
                        g8b g8bVar5 = new g8b();
                        g8bVar5.w = (byte) 3;
                        g8bVar5.o0();
                        eVar2.presentFragment(g8bVar5);
                        break;
                    case 24:
                        g8b g8bVar6 = new g8b();
                        g8bVar6.w = (byte) 10;
                        g8bVar6.o0();
                        eVar2.presentFragment(g8bVar6);
                        break;
                    case 25:
                        g8b g8bVar7 = new g8b();
                        g8bVar7.w = (byte) 11;
                        g8bVar7.o0();
                        eVar2.presentFragment(g8bVar7);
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
        p99 p99Var111 = new p99(1002, xo6.L0(2131744785), null, xo6.L0(2131752134), xo6.L0(2131744754), R.drawable.msg2_speech, new Runnable() { // from class: j99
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
                        xyb.s(0, eVar2);
                        break;
                    case 3:
                        xyb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 15:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 16:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        g8b g8bVar = new g8b();
                        g8bVar.w = (byte) 6;
                        g8bVar.o0();
                        eVar2.presentFragment(g8bVar);
                        break;
                    case 19:
                        g8b g8bVar2 = new g8b();
                        g8bVar2.w = (byte) 2;
                        g8bVar2.o0();
                        eVar2.presentFragment(g8bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        g8b g8bVar3 = new g8b();
                        g8bVar3.w = (byte) 1;
                        g8bVar3.o0();
                        eVar2.presentFragment(g8bVar3);
                        break;
                    case 22:
                        g8b g8bVar4 = new g8b();
                        g8bVar4.w = (byte) 4;
                        g8bVar4.o0();
                        eVar2.presentFragment(g8bVar4);
                        break;
                    case 23:
                        g8b g8bVar5 = new g8b();
                        g8bVar5.w = (byte) 3;
                        g8bVar5.o0();
                        eVar2.presentFragment(g8bVar5);
                        break;
                    case 24:
                        g8b g8bVar6 = new g8b();
                        g8bVar6.w = (byte) 10;
                        g8bVar6.o0();
                        eVar2.presentFragment(g8bVar6);
                        break;
                    case 25:
                        g8b g8bVar7 = new g8b();
                        g8bVar7.w = (byte) 11;
                        g8bVar7.o0();
                        eVar2.presentFragment(g8bVar7);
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
        p99 p99Var112 = new p99(1003, xo6.L0(2131744759), null, xo6.L0(2131752134), xo6.L0(2131744754), R.drawable.msg2_speech, new Runnable() { // from class: j99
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
                        xyb.s(0, eVar2);
                        break;
                    case 3:
                        xyb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 15:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 16:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        g8b g8bVar = new g8b();
                        g8bVar.w = (byte) 6;
                        g8bVar.o0();
                        eVar2.presentFragment(g8bVar);
                        break;
                    case 19:
                        g8b g8bVar2 = new g8b();
                        g8bVar2.w = (byte) 2;
                        g8bVar2.o0();
                        eVar2.presentFragment(g8bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        g8b g8bVar3 = new g8b();
                        g8bVar3.w = (byte) 1;
                        g8bVar3.o0();
                        eVar2.presentFragment(g8bVar3);
                        break;
                    case 22:
                        g8b g8bVar4 = new g8b();
                        g8bVar4.w = (byte) 4;
                        g8bVar4.o0();
                        eVar2.presentFragment(g8bVar4);
                        break;
                    case 23:
                        g8b g8bVar5 = new g8b();
                        g8bVar5.w = (byte) 3;
                        g8bVar5.o0();
                        eVar2.presentFragment(g8bVar5);
                        break;
                    case 24:
                        g8b g8bVar6 = new g8b();
                        g8bVar6.w = (byte) 10;
                        g8bVar6.o0();
                        eVar2.presentFragment(g8bVar6);
                        break;
                    case 25:
                        g8b g8bVar7 = new g8b();
                        g8bVar7.w = (byte) 11;
                        g8bVar7.o0();
                        eVar2.presentFragment(g8bVar7);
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
        p99 p99Var113 = new p99(1004, xo6.L0(2131744767), null, xo6.L0(2131752134), xo6.L0(2131744754), R.drawable.msg2_speech, new Runnable() { // from class: j99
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
                        xyb.s(0, eVar2);
                        break;
                    case 3:
                        xyb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 15:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 16:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        g8b g8bVar = new g8b();
                        g8bVar.w = (byte) 6;
                        g8bVar.o0();
                        eVar2.presentFragment(g8bVar);
                        break;
                    case 19:
                        g8b g8bVar2 = new g8b();
                        g8bVar2.w = (byte) 2;
                        g8bVar2.o0();
                        eVar2.presentFragment(g8bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        g8b g8bVar3 = new g8b();
                        g8bVar3.w = (byte) 1;
                        g8bVar3.o0();
                        eVar2.presentFragment(g8bVar3);
                        break;
                    case 22:
                        g8b g8bVar4 = new g8b();
                        g8bVar4.w = (byte) 4;
                        g8bVar4.o0();
                        eVar2.presentFragment(g8bVar4);
                        break;
                    case 23:
                        g8b g8bVar5 = new g8b();
                        g8bVar5.w = (byte) 3;
                        g8bVar5.o0();
                        eVar2.presentFragment(g8bVar5);
                        break;
                    case 24:
                        g8b g8bVar6 = new g8b();
                        g8bVar6.w = (byte) 10;
                        g8bVar6.o0();
                        eVar2.presentFragment(g8bVar6);
                        break;
                    case 25:
                        g8b g8bVar7 = new g8b();
                        g8bVar7.w = (byte) 11;
                        g8bVar7.o0();
                        eVar2.presentFragment(g8bVar7);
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
        p99 p99Var114 = new p99(1005, xo6.L0(2131744786), null, xo6.L0(2131752134), xo6.L0(2131744754), R.drawable.msg2_speech, new Runnable() { // from class: j99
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
                        xyb.s(0, eVar2);
                        break;
                    case 3:
                        xyb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 15:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 16:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        g8b g8bVar = new g8b();
                        g8bVar.w = (byte) 6;
                        g8bVar.o0();
                        eVar2.presentFragment(g8bVar);
                        break;
                    case 19:
                        g8b g8bVar2 = new g8b();
                        g8bVar2.w = (byte) 2;
                        g8bVar2.o0();
                        eVar2.presentFragment(g8bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        g8b g8bVar3 = new g8b();
                        g8bVar3.w = (byte) 1;
                        g8bVar3.o0();
                        eVar2.presentFragment(g8bVar3);
                        break;
                    case 22:
                        g8b g8bVar4 = new g8b();
                        g8bVar4.w = (byte) 4;
                        g8bVar4.o0();
                        eVar2.presentFragment(g8bVar4);
                        break;
                    case 23:
                        g8b g8bVar5 = new g8b();
                        g8bVar5.w = (byte) 3;
                        g8bVar5.o0();
                        eVar2.presentFragment(g8bVar5);
                        break;
                    case 24:
                        g8b g8bVar6 = new g8b();
                        g8bVar6.w = (byte) 10;
                        g8bVar6.o0();
                        eVar2.presentFragment(g8bVar6);
                        break;
                    case 25:
                        g8b g8bVar7 = new g8b();
                        g8bVar7.w = (byte) 11;
                        g8bVar7.o0();
                        eVar2.presentFragment(g8bVar7);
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
        p99 p99Var115 = new p99(1006, xo6.L0(2131744784), null, xo6.L0(2131752134), xo6.L0(2131744754), R.drawable.msg2_speech, new Runnable() { // from class: j99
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
                        xyb.s(0, eVar2);
                        break;
                    case 3:
                        xyb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 15:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 16:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        g8b g8bVar = new g8b();
                        g8bVar.w = (byte) 6;
                        g8bVar.o0();
                        eVar2.presentFragment(g8bVar);
                        break;
                    case 19:
                        g8b g8bVar2 = new g8b();
                        g8bVar2.w = (byte) 2;
                        g8bVar2.o0();
                        eVar2.presentFragment(g8bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        g8b g8bVar3 = new g8b();
                        g8bVar3.w = (byte) 1;
                        g8bVar3.o0();
                        eVar2.presentFragment(g8bVar3);
                        break;
                    case 22:
                        g8b g8bVar4 = new g8b();
                        g8bVar4.w = (byte) 4;
                        g8bVar4.o0();
                        eVar2.presentFragment(g8bVar4);
                        break;
                    case 23:
                        g8b g8bVar5 = new g8b();
                        g8bVar5.w = (byte) 3;
                        g8bVar5.o0();
                        eVar2.presentFragment(g8bVar5);
                        break;
                    case 24:
                        g8b g8bVar6 = new g8b();
                        g8bVar6.w = (byte) 10;
                        g8bVar6.o0();
                        eVar2.presentFragment(g8bVar6);
                        break;
                    case 25:
                        g8b g8bVar7 = new g8b();
                        g8bVar7.w = (byte) 11;
                        g8bVar7.o0();
                        eVar2.presentFragment(g8bVar7);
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
        p99 p99Var116 = new p99(1007, xo6.L0(2131744728), null, xo6.L0(2131752134), xo6.L0(2131744754), R.drawable.msg2_speech, new Runnable() { // from class: j99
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
                        xyb.s(0, eVar2);
                        break;
                    case 3:
                        xyb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 15:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 16:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        g8b g8bVar = new g8b();
                        g8bVar.w = (byte) 6;
                        g8bVar.o0();
                        eVar2.presentFragment(g8bVar);
                        break;
                    case 19:
                        g8b g8bVar2 = new g8b();
                        g8bVar2.w = (byte) 2;
                        g8bVar2.o0();
                        eVar2.presentFragment(g8bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        g8b g8bVar3 = new g8b();
                        g8bVar3.w = (byte) 1;
                        g8bVar3.o0();
                        eVar2.presentFragment(g8bVar3);
                        break;
                    case 22:
                        g8b g8bVar4 = new g8b();
                        g8bVar4.w = (byte) 4;
                        g8bVar4.o0();
                        eVar2.presentFragment(g8bVar4);
                        break;
                    case 23:
                        g8b g8bVar5 = new g8b();
                        g8bVar5.w = (byte) 3;
                        g8bVar5.o0();
                        eVar2.presentFragment(g8bVar5);
                        break;
                    case 24:
                        g8b g8bVar6 = new g8b();
                        g8bVar6.w = (byte) 10;
                        g8bVar6.o0();
                        eVar2.presentFragment(g8bVar6);
                        break;
                    case 25:
                        g8b g8bVar7 = new g8b();
                        g8bVar7.w = (byte) 11;
                        g8bVar7.o0();
                        eVar2.presentFragment(g8bVar7);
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
        p99 p99Var117 = new p99(1008, xo6.L0(2131744726), null, xo6.L0(2131752134), xo6.L0(2131744754), R.drawable.msg2_speech, new Runnable() { // from class: j99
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
                        xyb.s(0, eVar2);
                        break;
                    case 3:
                        xyb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 15:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 16:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        g8b g8bVar = new g8b();
                        g8bVar.w = (byte) 6;
                        g8bVar.o0();
                        eVar2.presentFragment(g8bVar);
                        break;
                    case 19:
                        g8b g8bVar2 = new g8b();
                        g8bVar2.w = (byte) 2;
                        g8bVar2.o0();
                        eVar2.presentFragment(g8bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        g8b g8bVar3 = new g8b();
                        g8bVar3.w = (byte) 1;
                        g8bVar3.o0();
                        eVar2.presentFragment(g8bVar3);
                        break;
                    case 22:
                        g8b g8bVar4 = new g8b();
                        g8bVar4.w = (byte) 4;
                        g8bVar4.o0();
                        eVar2.presentFragment(g8bVar4);
                        break;
                    case 23:
                        g8b g8bVar5 = new g8b();
                        g8bVar5.w = (byte) 3;
                        g8bVar5.o0();
                        eVar2.presentFragment(g8bVar5);
                        break;
                    case 24:
                        g8b g8bVar6 = new g8b();
                        g8bVar6.w = (byte) 10;
                        g8bVar6.o0();
                        eVar2.presentFragment(g8bVar6);
                        break;
                    case 25:
                        g8b g8bVar7 = new g8b();
                        g8bVar7.w = (byte) 11;
                        g8bVar7.o0();
                        eVar2.presentFragment(g8bVar7);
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
        p99 p99Var118 = new p99(1009, xo6.L0(2131744730), null, xo6.L0(2131752134), xo6.L0(2131744754), R.drawable.msg2_speech, new Runnable() { // from class: j99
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
                        xyb.s(0, eVar2);
                        break;
                    case 3:
                        xyb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 15:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 16:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        g8b g8bVar = new g8b();
                        g8bVar.w = (byte) 6;
                        g8bVar.o0();
                        eVar2.presentFragment(g8bVar);
                        break;
                    case 19:
                        g8b g8bVar2 = new g8b();
                        g8bVar2.w = (byte) 2;
                        g8bVar2.o0();
                        eVar2.presentFragment(g8bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        g8b g8bVar3 = new g8b();
                        g8bVar3.w = (byte) 1;
                        g8bVar3.o0();
                        eVar2.presentFragment(g8bVar3);
                        break;
                    case 22:
                        g8b g8bVar4 = new g8b();
                        g8bVar4.w = (byte) 4;
                        g8bVar4.o0();
                        eVar2.presentFragment(g8bVar4);
                        break;
                    case 23:
                        g8b g8bVar5 = new g8b();
                        g8bVar5.w = (byte) 3;
                        g8bVar5.o0();
                        eVar2.presentFragment(g8bVar5);
                        break;
                    case 24:
                        g8b g8bVar6 = new g8b();
                        g8bVar6.w = (byte) 10;
                        g8bVar6.o0();
                        eVar2.presentFragment(g8bVar6);
                        break;
                    case 25:
                        g8b g8bVar7 = new g8b();
                        g8bVar7.w = (byte) 11;
                        g8bVar7.o0();
                        eVar2.presentFragment(g8bVar7);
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
        p99 p99Var119 = new p99(600, xo6.L0(2131744307), R.drawable.msg2_sticker, new Runnable() { // from class: j99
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
                        xyb.s(0, eVar2);
                        break;
                    case 3:
                        xyb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 15:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 16:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        g8b g8bVar = new g8b();
                        g8bVar.w = (byte) 6;
                        g8bVar.o0();
                        eVar2.presentFragment(g8bVar);
                        break;
                    case 19:
                        g8b g8bVar2 = new g8b();
                        g8bVar2.w = (byte) 2;
                        g8bVar2.o0();
                        eVar2.presentFragment(g8bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        g8b g8bVar3 = new g8b();
                        g8bVar3.w = (byte) 1;
                        g8bVar3.o0();
                        eVar2.presentFragment(g8bVar3);
                        break;
                    case 22:
                        g8b g8bVar4 = new g8b();
                        g8bVar4.w = (byte) 4;
                        g8bVar4.o0();
                        eVar2.presentFragment(g8bVar4);
                        break;
                    case 23:
                        g8b g8bVar5 = new g8b();
                        g8bVar5.w = (byte) 3;
                        g8bVar5.o0();
                        eVar2.presentFragment(g8bVar5);
                        break;
                    case 24:
                        g8b g8bVar6 = new g8b();
                        g8bVar6.w = (byte) 10;
                        g8bVar6.o0();
                        eVar2.presentFragment(g8bVar6);
                        break;
                    case 25:
                        g8b g8bVar7 = new g8b();
                        g8bVar7.w = (byte) 11;
                        g8bVar7.o0();
                        eVar2.presentFragment(g8bVar7);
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
        p99Var119.h = "tg://settings/appearance/stickers-and-emoji";
        final byte b76 = 27;
        p99 p99Var120 = new p99(601, xo6.L0(2131743848), "suggestRow", xo6.L0(2131744307), R.drawable.msg2_sticker, new Runnable() { // from class: j99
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
                        xyb.s(0, eVar2);
                        break;
                    case 3:
                        xyb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 15:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 16:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        g8b g8bVar = new g8b();
                        g8bVar.w = (byte) 6;
                        g8bVar.o0();
                        eVar2.presentFragment(g8bVar);
                        break;
                    case 19:
                        g8b g8bVar2 = new g8b();
                        g8bVar2.w = (byte) 2;
                        g8bVar2.o0();
                        eVar2.presentFragment(g8bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        g8b g8bVar3 = new g8b();
                        g8bVar3.w = (byte) 1;
                        g8bVar3.o0();
                        eVar2.presentFragment(g8bVar3);
                        break;
                    case 22:
                        g8b g8bVar4 = new g8b();
                        g8bVar4.w = (byte) 4;
                        g8bVar4.o0();
                        eVar2.presentFragment(g8bVar4);
                        break;
                    case 23:
                        g8b g8bVar5 = new g8b();
                        g8bVar5.w = (byte) 3;
                        g8bVar5.o0();
                        eVar2.presentFragment(g8bVar5);
                        break;
                    case 24:
                        g8b g8bVar6 = new g8b();
                        g8bVar6.w = (byte) 10;
                        g8bVar6.o0();
                        eVar2.presentFragment(g8bVar6);
                        break;
                    case 25:
                        g8b g8bVar7 = new g8b();
                        g8bVar7.w = (byte) 11;
                        g8bVar7.o0();
                        eVar2.presentFragment(g8bVar7);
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
        p99 p99Var121 = new p99(602, xo6.L0(2131750756), "featuredStickersHeaderRow", xo6.L0(2131744307), R.drawable.msg2_sticker, new Runnable() { // from class: j99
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
                        xyb.s(0, eVar2);
                        break;
                    case 3:
                        xyb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 15:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 16:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        g8b g8bVar = new g8b();
                        g8bVar.w = (byte) 6;
                        g8bVar.o0();
                        eVar2.presentFragment(g8bVar);
                        break;
                    case 19:
                        g8b g8bVar2 = new g8b();
                        g8bVar2.w = (byte) 2;
                        g8bVar2.o0();
                        eVar2.presentFragment(g8bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        g8b g8bVar3 = new g8b();
                        g8bVar3.w = (byte) 1;
                        g8bVar3.o0();
                        eVar2.presentFragment(g8bVar3);
                        break;
                    case 22:
                        g8b g8bVar4 = new g8b();
                        g8bVar4.w = (byte) 4;
                        g8bVar4.o0();
                        eVar2.presentFragment(g8bVar4);
                        break;
                    case 23:
                        g8b g8bVar5 = new g8b();
                        g8bVar5.w = (byte) 3;
                        g8bVar5.o0();
                        eVar2.presentFragment(g8bVar5);
                        break;
                    case 24:
                        g8b g8bVar6 = new g8b();
                        g8bVar6.w = (byte) 10;
                        g8bVar6.o0();
                        eVar2.presentFragment(g8bVar6);
                        break;
                    case 25:
                        g8b g8bVar7 = new g8b();
                        g8bVar7.w = (byte) 11;
                        g8bVar7.o0();
                        eVar2.presentFragment(g8bVar7);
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
        p99 p99Var122 = new p99(603, xo6.L0(2131748315), null, xo6.L0(2131744307), R.drawable.msg2_sticker, new Runnable() { // from class: k99
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b78;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        z19 z19Var = new z19(eVar2, 0, false);
                        z19Var.B0();
                        eVar2.showDialog(z19Var);
                        break;
                    case 1:
                        z19 z19Var2 = new z19(eVar2, 11, false);
                        z19Var2.B0();
                        eVar2.showDialog(z19Var2);
                        break;
                    case 2:
                        z19 z19Var3 = new z19(eVar2, 1, false);
                        z19Var3.B0();
                        eVar2.showDialog(z19Var3);
                        break;
                    case 3:
                        z19 z19Var4 = new z19(eVar2, 2, false);
                        z19Var4.B0();
                        eVar2.showDialog(z19Var4);
                        break;
                    case 4:
                        z19 z19Var5 = new z19(eVar2, 8, false);
                        z19Var5.B0();
                        eVar2.showDialog(z19Var5);
                        break;
                    case 5:
                        z19 z19Var6 = new z19(eVar2, 3, false);
                        z19Var6.B0();
                        eVar2.showDialog(z19Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        z19 z19Var7 = new z19(eVar2, 4, false);
                        z19Var7.B0();
                        eVar2.showDialog(z19Var7);
                        break;
                    case 8:
                        z19 z19Var8 = new z19(eVar2, 5, false);
                        z19Var8.B0();
                        eVar2.showDialog(z19Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        z19 z19Var9 = new z19(eVar2, 9, false);
                        z19Var9.B0();
                        eVar2.showDialog(z19Var9);
                        break;
                    case 11:
                        z19 z19Var10 = new z19(eVar2, 6, false);
                        z19Var10.B0();
                        eVar2.showDialog(z19Var10);
                        break;
                    case 12:
                        z19 z19Var11 = new z19(eVar2, 7, false);
                        z19Var11.B0();
                        eVar2.showDialog(z19Var11);
                        break;
                    case 13:
                        z19 z19Var12 = new z19(eVar2, 10, false);
                        z19Var12.B0();
                        eVar2.showDialog(z19Var12);
                        break;
                    case 14:
                        z19 z19Var13 = new z19(eVar2, 12, false);
                        z19Var13.B0();
                        eVar2.showDialog(z19Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new wl6());
                        break;
                    case 16:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.h0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new iu(0));
                        break;
                    case 18:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(3);
                        wl6Var2.h0(1);
                        break;
                    case 19:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.i0(3);
                        wl6Var3.h0(2);
                        break;
                    case 20:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.i0(28700);
                        wl6Var5.h0(16388);
                        break;
                    case 23:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        wl6Var6.i0(28700);
                        wl6Var6.h0(8200);
                        break;
                    case 24:
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(28700);
                        wl6Var7.h0(4112);
                        break;
                    case 25:
                        wl6 wl6Var8 = new wl6();
                        eVar2.presentFragment(wl6Var8);
                        wl6Var8.h0(360928);
                        break;
                    case 26:
                        wl6 wl6Var9 = new wl6();
                        eVar2.presentFragment(wl6Var9);
                        wl6Var9.i0(360928);
                        wl6Var9.h0(32);
                        break;
                    case 27:
                        wl6 wl6Var10 = new wl6();
                        eVar2.presentFragment(wl6Var10);
                        wl6Var10.i0(360928);
                        wl6Var10.h0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new iu(1));
                        break;
                    default:
                        wl6 wl6Var11 = new wl6();
                        eVar2.presentFragment(wl6Var11);
                        wl6Var11.i0(360928);
                        wl6Var11.h0(128);
                        break;
                }
            }
        });
        final byte b79 = 17;
        p99 p99Var123 = new p99(604, xo6.L0(2131754081), null, xo6.L0(2131744307), R.drawable.msg2_sticker, new Runnable() { // from class: k99
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b79;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        z19 z19Var = new z19(eVar2, 0, false);
                        z19Var.B0();
                        eVar2.showDialog(z19Var);
                        break;
                    case 1:
                        z19 z19Var2 = new z19(eVar2, 11, false);
                        z19Var2.B0();
                        eVar2.showDialog(z19Var2);
                        break;
                    case 2:
                        z19 z19Var3 = new z19(eVar2, 1, false);
                        z19Var3.B0();
                        eVar2.showDialog(z19Var3);
                        break;
                    case 3:
                        z19 z19Var4 = new z19(eVar2, 2, false);
                        z19Var4.B0();
                        eVar2.showDialog(z19Var4);
                        break;
                    case 4:
                        z19 z19Var5 = new z19(eVar2, 8, false);
                        z19Var5.B0();
                        eVar2.showDialog(z19Var5);
                        break;
                    case 5:
                        z19 z19Var6 = new z19(eVar2, 3, false);
                        z19Var6.B0();
                        eVar2.showDialog(z19Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        z19 z19Var7 = new z19(eVar2, 4, false);
                        z19Var7.B0();
                        eVar2.showDialog(z19Var7);
                        break;
                    case 8:
                        z19 z19Var8 = new z19(eVar2, 5, false);
                        z19Var8.B0();
                        eVar2.showDialog(z19Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        z19 z19Var9 = new z19(eVar2, 9, false);
                        z19Var9.B0();
                        eVar2.showDialog(z19Var9);
                        break;
                    case 11:
                        z19 z19Var10 = new z19(eVar2, 6, false);
                        z19Var10.B0();
                        eVar2.showDialog(z19Var10);
                        break;
                    case 12:
                        z19 z19Var11 = new z19(eVar2, 7, false);
                        z19Var11.B0();
                        eVar2.showDialog(z19Var11);
                        break;
                    case 13:
                        z19 z19Var12 = new z19(eVar2, 10, false);
                        z19Var12.B0();
                        eVar2.showDialog(z19Var12);
                        break;
                    case 14:
                        z19 z19Var13 = new z19(eVar2, 12, false);
                        z19Var13.B0();
                        eVar2.showDialog(z19Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new wl6());
                        break;
                    case 16:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.h0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new iu(0));
                        break;
                    case 18:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(3);
                        wl6Var2.h0(1);
                        break;
                    case 19:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.i0(3);
                        wl6Var3.h0(2);
                        break;
                    case 20:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.i0(28700);
                        wl6Var5.h0(16388);
                        break;
                    case 23:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        wl6Var6.i0(28700);
                        wl6Var6.h0(8200);
                        break;
                    case 24:
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(28700);
                        wl6Var7.h0(4112);
                        break;
                    case 25:
                        wl6 wl6Var8 = new wl6();
                        eVar2.presentFragment(wl6Var8);
                        wl6Var8.h0(360928);
                        break;
                    case 26:
                        wl6 wl6Var9 = new wl6();
                        eVar2.presentFragment(wl6Var9);
                        wl6Var9.i0(360928);
                        wl6Var9.h0(32);
                        break;
                    case 27:
                        wl6 wl6Var10 = new wl6();
                        eVar2.presentFragment(wl6Var10);
                        wl6Var10.i0(360928);
                        wl6Var10.h0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new iu(1));
                        break;
                    default:
                        wl6 wl6Var11 = new wl6();
                        eVar2.presentFragment(wl6Var11);
                        wl6Var11.i0(360928);
                        wl6Var11.h0(128);
                        break;
                }
            }
        });
        p99Var123.h = "tg://settings/appearance/stickers-and-emoji/archived";
        final byte b80 = 28;
        p99 p99Var124 = new p99(605, xo6.L0(2131754086), null, xo6.L0(2131744307), R.drawable.msg2_sticker, new Runnable() { // from class: k99
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b80;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        z19 z19Var = new z19(eVar2, 0, false);
                        z19Var.B0();
                        eVar2.showDialog(z19Var);
                        break;
                    case 1:
                        z19 z19Var2 = new z19(eVar2, 11, false);
                        z19Var2.B0();
                        eVar2.showDialog(z19Var2);
                        break;
                    case 2:
                        z19 z19Var3 = new z19(eVar2, 1, false);
                        z19Var3.B0();
                        eVar2.showDialog(z19Var3);
                        break;
                    case 3:
                        z19 z19Var4 = new z19(eVar2, 2, false);
                        z19Var4.B0();
                        eVar2.showDialog(z19Var4);
                        break;
                    case 4:
                        z19 z19Var5 = new z19(eVar2, 8, false);
                        z19Var5.B0();
                        eVar2.showDialog(z19Var5);
                        break;
                    case 5:
                        z19 z19Var6 = new z19(eVar2, 3, false);
                        z19Var6.B0();
                        eVar2.showDialog(z19Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        z19 z19Var7 = new z19(eVar2, 4, false);
                        z19Var7.B0();
                        eVar2.showDialog(z19Var7);
                        break;
                    case 8:
                        z19 z19Var8 = new z19(eVar2, 5, false);
                        z19Var8.B0();
                        eVar2.showDialog(z19Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        z19 z19Var9 = new z19(eVar2, 9, false);
                        z19Var9.B0();
                        eVar2.showDialog(z19Var9);
                        break;
                    case 11:
                        z19 z19Var10 = new z19(eVar2, 6, false);
                        z19Var10.B0();
                        eVar2.showDialog(z19Var10);
                        break;
                    case 12:
                        z19 z19Var11 = new z19(eVar2, 7, false);
                        z19Var11.B0();
                        eVar2.showDialog(z19Var11);
                        break;
                    case 13:
                        z19 z19Var12 = new z19(eVar2, 10, false);
                        z19Var12.B0();
                        eVar2.showDialog(z19Var12);
                        break;
                    case 14:
                        z19 z19Var13 = new z19(eVar2, 12, false);
                        z19Var13.B0();
                        eVar2.showDialog(z19Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new wl6());
                        break;
                    case 16:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.h0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new iu(0));
                        break;
                    case 18:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(3);
                        wl6Var2.h0(1);
                        break;
                    case 19:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.i0(3);
                        wl6Var3.h0(2);
                        break;
                    case 20:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.i0(28700);
                        wl6Var5.h0(16388);
                        break;
                    case 23:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        wl6Var6.i0(28700);
                        wl6Var6.h0(8200);
                        break;
                    case 24:
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(28700);
                        wl6Var7.h0(4112);
                        break;
                    case 25:
                        wl6 wl6Var8 = new wl6();
                        eVar2.presentFragment(wl6Var8);
                        wl6Var8.h0(360928);
                        break;
                    case 26:
                        wl6 wl6Var9 = new wl6();
                        eVar2.presentFragment(wl6Var9);
                        wl6Var9.i0(360928);
                        wl6Var9.h0(32);
                        break;
                    case 27:
                        wl6 wl6Var10 = new wl6();
                        eVar2.presentFragment(wl6Var10);
                        wl6Var10.i0(360928);
                        wl6Var10.h0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new iu(1));
                        break;
                    default:
                        wl6 wl6Var11 = new wl6();
                        eVar2.presentFragment(wl6Var11);
                        wl6Var11.i0(360928);
                        wl6Var11.h0(128);
                        break;
                }
            }
        });
        final byte b81 = 9;
        p99 p99Var125 = new p99(606, xo6.L0(2131748670), "largeEmojiRow", xo6.L0(2131744307), R.drawable.msg2_sticker, new Runnable() { // from class: l99
            @Override // java.lang.Runnable
            public final void run() {
                byte b422 = b81;
                int i = 0;
                e eVar2 = eVar;
                switch (b422) {
                    case 0:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.i0(360928);
                        wl6Var.h0(256);
                        break;
                    case 1:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(360928);
                        wl6Var2.h0(32768);
                        break;
                    case 2:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.h0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(1024);
                        break;
                    case 5:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.h0(2048);
                        break;
                    case 6:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        while (true) {
                            ArrayList arrayList = wl6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ql6) arrayList.get(i)).f) {
                                wl6Var6.b.k1(new ri(wl6Var6, i, (byte) 11));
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
                        eVar2.showDialog(el.R(eVar2, null));
                        break;
                    case 12:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131743686, null));
                        break;
                    case 13:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131746344, null));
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
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(3);
                        wl6Var7.h0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        z49 z49Var = new z49();
                        z49Var.getMessagesController().G0(true);
                        eVar2.presentFragment(z49Var);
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
        p99Var125.h = "tg://settings/appearance/stickers-and-emoji/emoji/large";
        final byte b82 = 19;
        p99 p99Var126 = new p99(607, xo6.L0(2131748358), null, xo6.L0(2131746629), xo6.L0(2131748486), R.drawable.msg2_battery, new Runnable() { // from class: l99
            @Override // java.lang.Runnable
            public final void run() {
                byte b422 = b82;
                int i = 0;
                e eVar2 = eVar;
                switch (b422) {
                    case 0:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.i0(360928);
                        wl6Var.h0(256);
                        break;
                    case 1:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(360928);
                        wl6Var2.h0(32768);
                        break;
                    case 2:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.h0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(1024);
                        break;
                    case 5:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.h0(2048);
                        break;
                    case 6:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        while (true) {
                            ArrayList arrayList = wl6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ql6) arrayList.get(i)).f) {
                                wl6Var6.b.k1(new ri(wl6Var6, i, (byte) 11));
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
                        eVar2.showDialog(el.R(eVar2, null));
                        break;
                    case 12:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131743686, null));
                        break;
                    case 13:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131746344, null));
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
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(3);
                        wl6Var7.h0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        z49 z49Var = new z49();
                        z49Var.getMessagesController().G0(true);
                        eVar2.presentFragment(z49Var);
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
        p99 p99Var127 = new p99(608, xo6.L0(2131751119), null, xo6.L0(2131744307), R.drawable.input_smile, new Runnable() { // from class: n99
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
                        eVar2.presentFragment(new da1());
                        return;
                    case 20:
                        eVar2.presentFragment(new da1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new da1());
                        return;
                    case 23:
                        eVar2.presentFragment(new da1());
                        return;
                    case 24:
                        eVar2.presentFragment(new fe3());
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
                    } else if (hwc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ev6(i));
                }
            }
        });
        p99Var127.h = "tg://settings/appearance/stickers-and-emoji/emoji";
        final byte b84 = 10;
        p99 p99Var128 = new p99(609, xo6.L0(2131743862), "suggestAnimatedEmojiRow", xo6.L0(2131744307), xo6.L0(2131751119), R.drawable.input_smile, new Runnable() { // from class: n99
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
                        eVar2.presentFragment(new da1());
                        return;
                    case 20:
                        eVar2.presentFragment(new da1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new da1());
                        return;
                    case 23:
                        eVar2.presentFragment(new da1());
                        return;
                    case 24:
                        eVar2.presentFragment(new fe3());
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
                    } else if (hwc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ev6(i));
                }
            }
        });
        p99Var128.h = "tg://settings/appearance/stickers-and-emoji/emoji/suggest";
        final byte b85 = 21;
        p99 p99Var129 = new p99(610, xo6.L0(2131750758), "featuredStickersHeaderRow", xo6.L0(2131744307), xo6.L0(2131751119), R.drawable.input_smile, new Runnable() { // from class: n99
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
                        eVar2.presentFragment(new da1());
                        return;
                    case 20:
                        eVar2.presentFragment(new da1());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new da1());
                        return;
                    case 23:
                        eVar2.presentFragment(new da1());
                        return;
                    case 24:
                        eVar2.presentFragment(new fe3());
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
                    } else if (hwc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new ev6(i));
                }
            }
        });
        p99 p99Var130 = new p99(611, xo6.L0(2131751273), null, xo6.L0(2131744307), R.drawable.msg2_sticker, new o99(eVar, (byte) 2));
        p99Var130.h = "tg://settings/appearance/stickers-and-emoji/emoji/quick-reaction";
        p99 p99Var131 = new p99(700, xo6.L0(2131750614), null, R.drawable.msg2_folder, new ti0(eVar, (byte) 17));
        p99Var131.h = "tg://settings/folders";
        final byte b86 = 9;
        p99 p99Var132 = new p99(701, xo6.L0(2131751639), "createFilterRow", xo6.L0(2131750614), R.drawable.msg2_folder, new Runnable() { // from class: j99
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
                        xyb.s(0, eVar2);
                        break;
                    case 3:
                        xyb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 15:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 16:
                        eVar2.presentFragment(new g8b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        g8b g8bVar = new g8b();
                        g8bVar.w = (byte) 6;
                        g8bVar.o0();
                        eVar2.presentFragment(g8bVar);
                        break;
                    case 19:
                        g8b g8bVar2 = new g8b();
                        g8bVar2.w = (byte) 2;
                        g8bVar2.o0();
                        eVar2.presentFragment(g8bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        g8b g8bVar3 = new g8b();
                        g8bVar3.w = (byte) 1;
                        g8bVar3.o0();
                        eVar2.presentFragment(g8bVar3);
                        break;
                    case 22:
                        g8b g8bVar4 = new g8b();
                        g8bVar4.w = (byte) 4;
                        g8bVar4.o0();
                        eVar2.presentFragment(g8bVar4);
                        break;
                    case 23:
                        g8b g8bVar5 = new g8b();
                        g8bVar5.w = (byte) 3;
                        g8bVar5.o0();
                        eVar2.presentFragment(g8bVar5);
                        break;
                    case 24:
                        g8b g8bVar6 = new g8b();
                        g8bVar6.w = (byte) 10;
                        g8bVar6.o0();
                        eVar2.presentFragment(g8bVar6);
                        break;
                    case 25:
                        g8b g8bVar7 = new g8b();
                        g8bVar7.w = (byte) 11;
                        g8bVar7.o0();
                        eVar2.presentFragment(g8bVar7);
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
        p99Var132.h = "tg://settings/folders/create";
        if (F(currentAccount, -1)) {
            p99Var5 = p99Var132;
            p99Var6 = p99Var123;
            p99Var7 = p99Var125;
            final byte b87 = 20;
            p99Var8 = p99Var127;
            p99Var9 = new p99(800, xo6.L0(2131743677), R.drawable.msg_settings_premium, new Runnable() { // from class: j99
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
                            xyb.s(0, eVar2);
                            break;
                        case 3:
                            xyb.s(1, eVar2);
                            break;
                        case 5:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 9:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 14:
                            eVar2.presentFragment(new g8b());
                            break;
                        case 15:
                            eVar2.presentFragment(new g8b());
                            break;
                        case 16:
                            eVar2.presentFragment(new g8b());
                            break;
                        case 17:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 18:
                            g8b g8bVar = new g8b();
                            g8bVar.w = (byte) 6;
                            g8bVar.o0();
                            eVar2.presentFragment(g8bVar);
                            break;
                        case 19:
                            g8b g8bVar2 = new g8b();
                            g8bVar2.w = (byte) 2;
                            g8bVar2.o0();
                            eVar2.presentFragment(g8bVar2);
                            break;
                        case 20:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            break;
                        case 21:
                            g8b g8bVar3 = new g8b();
                            g8bVar3.w = (byte) 1;
                            g8bVar3.o0();
                            eVar2.presentFragment(g8bVar3);
                            break;
                        case 22:
                            g8b g8bVar4 = new g8b();
                            g8bVar4.w = (byte) 4;
                            g8bVar4.o0();
                            eVar2.presentFragment(g8bVar4);
                            break;
                        case 23:
                            g8b g8bVar5 = new g8b();
                            g8bVar5.w = (byte) 3;
                            g8bVar5.o0();
                            eVar2.presentFragment(g8bVar5);
                            break;
                        case 24:
                            g8b g8bVar6 = new g8b();
                            g8bVar6.w = (byte) 10;
                            g8bVar6.o0();
                            eVar2.presentFragment(g8bVar6);
                            break;
                        case 25:
                            g8b g8bVar7 = new g8b();
                            g8bVar7.w = (byte) 11;
                            g8bVar7.o0();
                            eVar2.presentFragment(g8bVar7);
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
            p99Var5 = p99Var132;
            p99Var6 = p99Var123;
            p99Var7 = p99Var125;
            p99Var8 = p99Var127;
            p99Var9 = null;
        }
        final byte b88 = 0;
        p99 p99Var133 = F(currentAccount, 0) ? new p99(801, xo6.L0(2131746561), xo6.L0(2131743677), R.drawable.msg_settings_premium, new Runnable() { // from class: k99
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b88;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        z19 z19Var = new z19(eVar2, 0, false);
                        z19Var.B0();
                        eVar2.showDialog(z19Var);
                        break;
                    case 1:
                        z19 z19Var2 = new z19(eVar2, 11, false);
                        z19Var2.B0();
                        eVar2.showDialog(z19Var2);
                        break;
                    case 2:
                        z19 z19Var3 = new z19(eVar2, 1, false);
                        z19Var3.B0();
                        eVar2.showDialog(z19Var3);
                        break;
                    case 3:
                        z19 z19Var4 = new z19(eVar2, 2, false);
                        z19Var4.B0();
                        eVar2.showDialog(z19Var4);
                        break;
                    case 4:
                        z19 z19Var5 = new z19(eVar2, 8, false);
                        z19Var5.B0();
                        eVar2.showDialog(z19Var5);
                        break;
                    case 5:
                        z19 z19Var6 = new z19(eVar2, 3, false);
                        z19Var6.B0();
                        eVar2.showDialog(z19Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        z19 z19Var7 = new z19(eVar2, 4, false);
                        z19Var7.B0();
                        eVar2.showDialog(z19Var7);
                        break;
                    case 8:
                        z19 z19Var8 = new z19(eVar2, 5, false);
                        z19Var8.B0();
                        eVar2.showDialog(z19Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        z19 z19Var9 = new z19(eVar2, 9, false);
                        z19Var9.B0();
                        eVar2.showDialog(z19Var9);
                        break;
                    case 11:
                        z19 z19Var10 = new z19(eVar2, 6, false);
                        z19Var10.B0();
                        eVar2.showDialog(z19Var10);
                        break;
                    case 12:
                        z19 z19Var11 = new z19(eVar2, 7, false);
                        z19Var11.B0();
                        eVar2.showDialog(z19Var11);
                        break;
                    case 13:
                        z19 z19Var12 = new z19(eVar2, 10, false);
                        z19Var12.B0();
                        eVar2.showDialog(z19Var12);
                        break;
                    case 14:
                        z19 z19Var13 = new z19(eVar2, 12, false);
                        z19Var13.B0();
                        eVar2.showDialog(z19Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new wl6());
                        break;
                    case 16:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.h0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new iu(0));
                        break;
                    case 18:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(3);
                        wl6Var2.h0(1);
                        break;
                    case 19:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.i0(3);
                        wl6Var3.h0(2);
                        break;
                    case 20:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.i0(28700);
                        wl6Var5.h0(16388);
                        break;
                    case 23:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        wl6Var6.i0(28700);
                        wl6Var6.h0(8200);
                        break;
                    case 24:
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(28700);
                        wl6Var7.h0(4112);
                        break;
                    case 25:
                        wl6 wl6Var8 = new wl6();
                        eVar2.presentFragment(wl6Var8);
                        wl6Var8.h0(360928);
                        break;
                    case 26:
                        wl6 wl6Var9 = new wl6();
                        eVar2.presentFragment(wl6Var9);
                        wl6Var9.i0(360928);
                        wl6Var9.h0(32);
                        break;
                    case 27:
                        wl6 wl6Var10 = new wl6();
                        eVar2.presentFragment(wl6Var10);
                        wl6Var10.i0(360928);
                        wl6Var10.h0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new iu(1));
                        break;
                    default:
                        wl6 wl6Var11 = new wl6();
                        eVar2.presentFragment(wl6Var11);
                        wl6Var11.i0(360928);
                        wl6Var11.h0(128);
                        break;
                }
            }
        }) : null;
        if (F(currentAccount, 11)) {
            b = 1;
            p99Var10 = new p99(802, xo6.L0(2131746570), xo6.L0(2131743677), R.drawable.msg_settings_premium, new Runnable() { // from class: k99
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            z19 z19Var = new z19(eVar2, 0, false);
                            z19Var.B0();
                            eVar2.showDialog(z19Var);
                            break;
                        case 1:
                            z19 z19Var2 = new z19(eVar2, 11, false);
                            z19Var2.B0();
                            eVar2.showDialog(z19Var2);
                            break;
                        case 2:
                            z19 z19Var3 = new z19(eVar2, 1, false);
                            z19Var3.B0();
                            eVar2.showDialog(z19Var3);
                            break;
                        case 3:
                            z19 z19Var4 = new z19(eVar2, 2, false);
                            z19Var4.B0();
                            eVar2.showDialog(z19Var4);
                            break;
                        case 4:
                            z19 z19Var5 = new z19(eVar2, 8, false);
                            z19Var5.B0();
                            eVar2.showDialog(z19Var5);
                            break;
                        case 5:
                            z19 z19Var6 = new z19(eVar2, 3, false);
                            z19Var6.B0();
                            eVar2.showDialog(z19Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            z19 z19Var7 = new z19(eVar2, 4, false);
                            z19Var7.B0();
                            eVar2.showDialog(z19Var7);
                            break;
                        case 8:
                            z19 z19Var8 = new z19(eVar2, 5, false);
                            z19Var8.B0();
                            eVar2.showDialog(z19Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            z19 z19Var9 = new z19(eVar2, 9, false);
                            z19Var9.B0();
                            eVar2.showDialog(z19Var9);
                            break;
                        case 11:
                            z19 z19Var10 = new z19(eVar2, 6, false);
                            z19Var10.B0();
                            eVar2.showDialog(z19Var10);
                            break;
                        case 12:
                            z19 z19Var11 = new z19(eVar2, 7, false);
                            z19Var11.B0();
                            eVar2.showDialog(z19Var11);
                            break;
                        case 13:
                            z19 z19Var12 = new z19(eVar2, 10, false);
                            z19Var12.B0();
                            eVar2.showDialog(z19Var12);
                            break;
                        case 14:
                            z19 z19Var13 = new z19(eVar2, 12, false);
                            z19Var13.B0();
                            eVar2.showDialog(z19Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new wl6());
                            break;
                        case 16:
                            wl6 wl6Var = new wl6();
                            eVar2.presentFragment(wl6Var);
                            wl6Var.h0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new iu(0));
                            break;
                        case 18:
                            wl6 wl6Var2 = new wl6();
                            eVar2.presentFragment(wl6Var2);
                            wl6Var2.i0(3);
                            wl6Var2.h0(1);
                            break;
                        case 19:
                            wl6 wl6Var3 = new wl6();
                            eVar2.presentFragment(wl6Var3);
                            wl6Var3.i0(3);
                            wl6Var3.h0(2);
                            break;
                        case 20:
                            wl6 wl6Var4 = new wl6();
                            eVar2.presentFragment(wl6Var4);
                            wl6Var4.h0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            wl6 wl6Var5 = new wl6();
                            eVar2.presentFragment(wl6Var5);
                            wl6Var5.i0(28700);
                            wl6Var5.h0(16388);
                            break;
                        case 23:
                            wl6 wl6Var6 = new wl6();
                            eVar2.presentFragment(wl6Var6);
                            wl6Var6.i0(28700);
                            wl6Var6.h0(8200);
                            break;
                        case 24:
                            wl6 wl6Var7 = new wl6();
                            eVar2.presentFragment(wl6Var7);
                            wl6Var7.i0(28700);
                            wl6Var7.h0(4112);
                            break;
                        case 25:
                            wl6 wl6Var8 = new wl6();
                            eVar2.presentFragment(wl6Var8);
                            wl6Var8.h0(360928);
                            break;
                        case 26:
                            wl6 wl6Var9 = new wl6();
                            eVar2.presentFragment(wl6Var9);
                            wl6Var9.i0(360928);
                            wl6Var9.h0(32);
                            break;
                        case 27:
                            wl6 wl6Var10 = new wl6();
                            eVar2.presentFragment(wl6Var10);
                            wl6Var10.i0(360928);
                            wl6Var10.h0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new iu(1));
                            break;
                        default:
                            wl6 wl6Var11 = new wl6();
                            eVar2.presentFragment(wl6Var11);
                            wl6Var11.i0(360928);
                            wl6Var11.h0(128);
                            break;
                    }
                }
            });
        } else {
            b = 1;
            p99Var10 = null;
        }
        if (F(currentAccount, b)) {
            b2 = 2;
            p99Var11 = new p99(803, xo6.L0(2131746527), xo6.L0(2131743677), R.drawable.msg_settings_premium, new Runnable() { // from class: k99
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b2;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            z19 z19Var = new z19(eVar2, 0, false);
                            z19Var.B0();
                            eVar2.showDialog(z19Var);
                            break;
                        case 1:
                            z19 z19Var2 = new z19(eVar2, 11, false);
                            z19Var2.B0();
                            eVar2.showDialog(z19Var2);
                            break;
                        case 2:
                            z19 z19Var3 = new z19(eVar2, 1, false);
                            z19Var3.B0();
                            eVar2.showDialog(z19Var3);
                            break;
                        case 3:
                            z19 z19Var4 = new z19(eVar2, 2, false);
                            z19Var4.B0();
                            eVar2.showDialog(z19Var4);
                            break;
                        case 4:
                            z19 z19Var5 = new z19(eVar2, 8, false);
                            z19Var5.B0();
                            eVar2.showDialog(z19Var5);
                            break;
                        case 5:
                            z19 z19Var6 = new z19(eVar2, 3, false);
                            z19Var6.B0();
                            eVar2.showDialog(z19Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            z19 z19Var7 = new z19(eVar2, 4, false);
                            z19Var7.B0();
                            eVar2.showDialog(z19Var7);
                            break;
                        case 8:
                            z19 z19Var8 = new z19(eVar2, 5, false);
                            z19Var8.B0();
                            eVar2.showDialog(z19Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            z19 z19Var9 = new z19(eVar2, 9, false);
                            z19Var9.B0();
                            eVar2.showDialog(z19Var9);
                            break;
                        case 11:
                            z19 z19Var10 = new z19(eVar2, 6, false);
                            z19Var10.B0();
                            eVar2.showDialog(z19Var10);
                            break;
                        case 12:
                            z19 z19Var11 = new z19(eVar2, 7, false);
                            z19Var11.B0();
                            eVar2.showDialog(z19Var11);
                            break;
                        case 13:
                            z19 z19Var12 = new z19(eVar2, 10, false);
                            z19Var12.B0();
                            eVar2.showDialog(z19Var12);
                            break;
                        case 14:
                            z19 z19Var13 = new z19(eVar2, 12, false);
                            z19Var13.B0();
                            eVar2.showDialog(z19Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new wl6());
                            break;
                        case 16:
                            wl6 wl6Var = new wl6();
                            eVar2.presentFragment(wl6Var);
                            wl6Var.h0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new iu(0));
                            break;
                        case 18:
                            wl6 wl6Var2 = new wl6();
                            eVar2.presentFragment(wl6Var2);
                            wl6Var2.i0(3);
                            wl6Var2.h0(1);
                            break;
                        case 19:
                            wl6 wl6Var3 = new wl6();
                            eVar2.presentFragment(wl6Var3);
                            wl6Var3.i0(3);
                            wl6Var3.h0(2);
                            break;
                        case 20:
                            wl6 wl6Var4 = new wl6();
                            eVar2.presentFragment(wl6Var4);
                            wl6Var4.h0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            wl6 wl6Var5 = new wl6();
                            eVar2.presentFragment(wl6Var5);
                            wl6Var5.i0(28700);
                            wl6Var5.h0(16388);
                            break;
                        case 23:
                            wl6 wl6Var6 = new wl6();
                            eVar2.presentFragment(wl6Var6);
                            wl6Var6.i0(28700);
                            wl6Var6.h0(8200);
                            break;
                        case 24:
                            wl6 wl6Var7 = new wl6();
                            eVar2.presentFragment(wl6Var7);
                            wl6Var7.i0(28700);
                            wl6Var7.h0(4112);
                            break;
                        case 25:
                            wl6 wl6Var8 = new wl6();
                            eVar2.presentFragment(wl6Var8);
                            wl6Var8.h0(360928);
                            break;
                        case 26:
                            wl6 wl6Var9 = new wl6();
                            eVar2.presentFragment(wl6Var9);
                            wl6Var9.i0(360928);
                            wl6Var9.h0(32);
                            break;
                        case 27:
                            wl6 wl6Var10 = new wl6();
                            eVar2.presentFragment(wl6Var10);
                            wl6Var10.i0(360928);
                            wl6Var10.h0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new iu(1));
                            break;
                        default:
                            wl6 wl6Var11 = new wl6();
                            eVar2.presentFragment(wl6Var11);
                            wl6Var11.i0(360928);
                            wl6Var11.h0(128);
                            break;
                    }
                }
            });
        } else {
            b2 = 2;
            p99Var11 = null;
        }
        if (F(currentAccount, b2)) {
            final byte b89 = 3;
            p99Var12 = new p99(804, xo6.L0(2131746575), xo6.L0(2131743677), R.drawable.msg_settings_premium, new Runnable() { // from class: k99
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b89;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            z19 z19Var = new z19(eVar2, 0, false);
                            z19Var.B0();
                            eVar2.showDialog(z19Var);
                            break;
                        case 1:
                            z19 z19Var2 = new z19(eVar2, 11, false);
                            z19Var2.B0();
                            eVar2.showDialog(z19Var2);
                            break;
                        case 2:
                            z19 z19Var3 = new z19(eVar2, 1, false);
                            z19Var3.B0();
                            eVar2.showDialog(z19Var3);
                            break;
                        case 3:
                            z19 z19Var4 = new z19(eVar2, 2, false);
                            z19Var4.B0();
                            eVar2.showDialog(z19Var4);
                            break;
                        case 4:
                            z19 z19Var5 = new z19(eVar2, 8, false);
                            z19Var5.B0();
                            eVar2.showDialog(z19Var5);
                            break;
                        case 5:
                            z19 z19Var6 = new z19(eVar2, 3, false);
                            z19Var6.B0();
                            eVar2.showDialog(z19Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            z19 z19Var7 = new z19(eVar2, 4, false);
                            z19Var7.B0();
                            eVar2.showDialog(z19Var7);
                            break;
                        case 8:
                            z19 z19Var8 = new z19(eVar2, 5, false);
                            z19Var8.B0();
                            eVar2.showDialog(z19Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            z19 z19Var9 = new z19(eVar2, 9, false);
                            z19Var9.B0();
                            eVar2.showDialog(z19Var9);
                            break;
                        case 11:
                            z19 z19Var10 = new z19(eVar2, 6, false);
                            z19Var10.B0();
                            eVar2.showDialog(z19Var10);
                            break;
                        case 12:
                            z19 z19Var11 = new z19(eVar2, 7, false);
                            z19Var11.B0();
                            eVar2.showDialog(z19Var11);
                            break;
                        case 13:
                            z19 z19Var12 = new z19(eVar2, 10, false);
                            z19Var12.B0();
                            eVar2.showDialog(z19Var12);
                            break;
                        case 14:
                            z19 z19Var13 = new z19(eVar2, 12, false);
                            z19Var13.B0();
                            eVar2.showDialog(z19Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new wl6());
                            break;
                        case 16:
                            wl6 wl6Var = new wl6();
                            eVar2.presentFragment(wl6Var);
                            wl6Var.h0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new iu(0));
                            break;
                        case 18:
                            wl6 wl6Var2 = new wl6();
                            eVar2.presentFragment(wl6Var2);
                            wl6Var2.i0(3);
                            wl6Var2.h0(1);
                            break;
                        case 19:
                            wl6 wl6Var3 = new wl6();
                            eVar2.presentFragment(wl6Var3);
                            wl6Var3.i0(3);
                            wl6Var3.h0(2);
                            break;
                        case 20:
                            wl6 wl6Var4 = new wl6();
                            eVar2.presentFragment(wl6Var4);
                            wl6Var4.h0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            wl6 wl6Var5 = new wl6();
                            eVar2.presentFragment(wl6Var5);
                            wl6Var5.i0(28700);
                            wl6Var5.h0(16388);
                            break;
                        case 23:
                            wl6 wl6Var6 = new wl6();
                            eVar2.presentFragment(wl6Var6);
                            wl6Var6.i0(28700);
                            wl6Var6.h0(8200);
                            break;
                        case 24:
                            wl6 wl6Var7 = new wl6();
                            eVar2.presentFragment(wl6Var7);
                            wl6Var7.i0(28700);
                            wl6Var7.h0(4112);
                            break;
                        case 25:
                            wl6 wl6Var8 = new wl6();
                            eVar2.presentFragment(wl6Var8);
                            wl6Var8.h0(360928);
                            break;
                        case 26:
                            wl6 wl6Var9 = new wl6();
                            eVar2.presentFragment(wl6Var9);
                            wl6Var9.i0(360928);
                            wl6Var9.h0(32);
                            break;
                        case 27:
                            wl6 wl6Var10 = new wl6();
                            eVar2.presentFragment(wl6Var10);
                            wl6Var10.i0(360928);
                            wl6Var10.h0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new iu(1));
                            break;
                        default:
                            wl6 wl6Var11 = new wl6();
                            eVar2.presentFragment(wl6Var11);
                            wl6Var11.i0(360928);
                            wl6Var11.h0(128);
                            break;
                    }
                }
            });
        } else {
            p99Var12 = null;
        }
        if (F(currentAccount, 8)) {
            final byte b90 = 4;
            p99Var13 = new p99(805, xo6.L0(2131746525), xo6.L0(2131743677), R.drawable.msg_settings_premium, new Runnable() { // from class: k99
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b90;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            z19 z19Var = new z19(eVar2, 0, false);
                            z19Var.B0();
                            eVar2.showDialog(z19Var);
                            break;
                        case 1:
                            z19 z19Var2 = new z19(eVar2, 11, false);
                            z19Var2.B0();
                            eVar2.showDialog(z19Var2);
                            break;
                        case 2:
                            z19 z19Var3 = new z19(eVar2, 1, false);
                            z19Var3.B0();
                            eVar2.showDialog(z19Var3);
                            break;
                        case 3:
                            z19 z19Var4 = new z19(eVar2, 2, false);
                            z19Var4.B0();
                            eVar2.showDialog(z19Var4);
                            break;
                        case 4:
                            z19 z19Var5 = new z19(eVar2, 8, false);
                            z19Var5.B0();
                            eVar2.showDialog(z19Var5);
                            break;
                        case 5:
                            z19 z19Var6 = new z19(eVar2, 3, false);
                            z19Var6.B0();
                            eVar2.showDialog(z19Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            z19 z19Var7 = new z19(eVar2, 4, false);
                            z19Var7.B0();
                            eVar2.showDialog(z19Var7);
                            break;
                        case 8:
                            z19 z19Var8 = new z19(eVar2, 5, false);
                            z19Var8.B0();
                            eVar2.showDialog(z19Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            z19 z19Var9 = new z19(eVar2, 9, false);
                            z19Var9.B0();
                            eVar2.showDialog(z19Var9);
                            break;
                        case 11:
                            z19 z19Var10 = new z19(eVar2, 6, false);
                            z19Var10.B0();
                            eVar2.showDialog(z19Var10);
                            break;
                        case 12:
                            z19 z19Var11 = new z19(eVar2, 7, false);
                            z19Var11.B0();
                            eVar2.showDialog(z19Var11);
                            break;
                        case 13:
                            z19 z19Var12 = new z19(eVar2, 10, false);
                            z19Var12.B0();
                            eVar2.showDialog(z19Var12);
                            break;
                        case 14:
                            z19 z19Var13 = new z19(eVar2, 12, false);
                            z19Var13.B0();
                            eVar2.showDialog(z19Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new wl6());
                            break;
                        case 16:
                            wl6 wl6Var = new wl6();
                            eVar2.presentFragment(wl6Var);
                            wl6Var.h0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new iu(0));
                            break;
                        case 18:
                            wl6 wl6Var2 = new wl6();
                            eVar2.presentFragment(wl6Var2);
                            wl6Var2.i0(3);
                            wl6Var2.h0(1);
                            break;
                        case 19:
                            wl6 wl6Var3 = new wl6();
                            eVar2.presentFragment(wl6Var3);
                            wl6Var3.i0(3);
                            wl6Var3.h0(2);
                            break;
                        case 20:
                            wl6 wl6Var4 = new wl6();
                            eVar2.presentFragment(wl6Var4);
                            wl6Var4.h0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            wl6 wl6Var5 = new wl6();
                            eVar2.presentFragment(wl6Var5);
                            wl6Var5.i0(28700);
                            wl6Var5.h0(16388);
                            break;
                        case 23:
                            wl6 wl6Var6 = new wl6();
                            eVar2.presentFragment(wl6Var6);
                            wl6Var6.i0(28700);
                            wl6Var6.h0(8200);
                            break;
                        case 24:
                            wl6 wl6Var7 = new wl6();
                            eVar2.presentFragment(wl6Var7);
                            wl6Var7.i0(28700);
                            wl6Var7.h0(4112);
                            break;
                        case 25:
                            wl6 wl6Var8 = new wl6();
                            eVar2.presentFragment(wl6Var8);
                            wl6Var8.h0(360928);
                            break;
                        case 26:
                            wl6 wl6Var9 = new wl6();
                            eVar2.presentFragment(wl6Var9);
                            wl6Var9.i0(360928);
                            wl6Var9.h0(32);
                            break;
                        case 27:
                            wl6 wl6Var10 = new wl6();
                            eVar2.presentFragment(wl6Var10);
                            wl6Var10.i0(360928);
                            wl6Var10.h0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new iu(1));
                            break;
                        default:
                            wl6 wl6Var11 = new wl6();
                            eVar2.presentFragment(wl6Var11);
                            wl6Var11.i0(360928);
                            wl6Var11.h0(128);
                            break;
                    }
                }
            });
        } else {
            p99Var13 = null;
        }
        if (F(currentAccount, 3)) {
            final byte b91 = 5;
            p99Var14 = new p99(806, xo6.L0(2131746555), xo6.L0(2131743677), R.drawable.msg_settings_premium, new Runnable() { // from class: k99
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b91;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            z19 z19Var = new z19(eVar2, 0, false);
                            z19Var.B0();
                            eVar2.showDialog(z19Var);
                            break;
                        case 1:
                            z19 z19Var2 = new z19(eVar2, 11, false);
                            z19Var2.B0();
                            eVar2.showDialog(z19Var2);
                            break;
                        case 2:
                            z19 z19Var3 = new z19(eVar2, 1, false);
                            z19Var3.B0();
                            eVar2.showDialog(z19Var3);
                            break;
                        case 3:
                            z19 z19Var4 = new z19(eVar2, 2, false);
                            z19Var4.B0();
                            eVar2.showDialog(z19Var4);
                            break;
                        case 4:
                            z19 z19Var5 = new z19(eVar2, 8, false);
                            z19Var5.B0();
                            eVar2.showDialog(z19Var5);
                            break;
                        case 5:
                            z19 z19Var6 = new z19(eVar2, 3, false);
                            z19Var6.B0();
                            eVar2.showDialog(z19Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            z19 z19Var7 = new z19(eVar2, 4, false);
                            z19Var7.B0();
                            eVar2.showDialog(z19Var7);
                            break;
                        case 8:
                            z19 z19Var8 = new z19(eVar2, 5, false);
                            z19Var8.B0();
                            eVar2.showDialog(z19Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            z19 z19Var9 = new z19(eVar2, 9, false);
                            z19Var9.B0();
                            eVar2.showDialog(z19Var9);
                            break;
                        case 11:
                            z19 z19Var10 = new z19(eVar2, 6, false);
                            z19Var10.B0();
                            eVar2.showDialog(z19Var10);
                            break;
                        case 12:
                            z19 z19Var11 = new z19(eVar2, 7, false);
                            z19Var11.B0();
                            eVar2.showDialog(z19Var11);
                            break;
                        case 13:
                            z19 z19Var12 = new z19(eVar2, 10, false);
                            z19Var12.B0();
                            eVar2.showDialog(z19Var12);
                            break;
                        case 14:
                            z19 z19Var13 = new z19(eVar2, 12, false);
                            z19Var13.B0();
                            eVar2.showDialog(z19Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new wl6());
                            break;
                        case 16:
                            wl6 wl6Var = new wl6();
                            eVar2.presentFragment(wl6Var);
                            wl6Var.h0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new iu(0));
                            break;
                        case 18:
                            wl6 wl6Var2 = new wl6();
                            eVar2.presentFragment(wl6Var2);
                            wl6Var2.i0(3);
                            wl6Var2.h0(1);
                            break;
                        case 19:
                            wl6 wl6Var3 = new wl6();
                            eVar2.presentFragment(wl6Var3);
                            wl6Var3.i0(3);
                            wl6Var3.h0(2);
                            break;
                        case 20:
                            wl6 wl6Var4 = new wl6();
                            eVar2.presentFragment(wl6Var4);
                            wl6Var4.h0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            wl6 wl6Var5 = new wl6();
                            eVar2.presentFragment(wl6Var5);
                            wl6Var5.i0(28700);
                            wl6Var5.h0(16388);
                            break;
                        case 23:
                            wl6 wl6Var6 = new wl6();
                            eVar2.presentFragment(wl6Var6);
                            wl6Var6.i0(28700);
                            wl6Var6.h0(8200);
                            break;
                        case 24:
                            wl6 wl6Var7 = new wl6();
                            eVar2.presentFragment(wl6Var7);
                            wl6Var7.i0(28700);
                            wl6Var7.h0(4112);
                            break;
                        case 25:
                            wl6 wl6Var8 = new wl6();
                            eVar2.presentFragment(wl6Var8);
                            wl6Var8.h0(360928);
                            break;
                        case 26:
                            wl6 wl6Var9 = new wl6();
                            eVar2.presentFragment(wl6Var9);
                            wl6Var9.i0(360928);
                            wl6Var9.h0(32);
                            break;
                        case 27:
                            wl6 wl6Var10 = new wl6();
                            eVar2.presentFragment(wl6Var10);
                            wl6Var10.i0(360928);
                            wl6Var10.h0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new iu(1));
                            break;
                        default:
                            wl6 wl6Var11 = new wl6();
                            eVar2.presentFragment(wl6Var11);
                            wl6Var11.i0(360928);
                            wl6Var11.h0(128);
                            break;
                    }
                }
            });
        } else {
            p99Var14 = null;
        }
        if (F(currentAccount, 4)) {
            final byte b92 = 7;
            p99Var15 = new p99(807, xo6.L0(2131746546), xo6.L0(2131743677), R.drawable.msg_settings_premium, new Runnable() { // from class: k99
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b92;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            z19 z19Var = new z19(eVar2, 0, false);
                            z19Var.B0();
                            eVar2.showDialog(z19Var);
                            break;
                        case 1:
                            z19 z19Var2 = new z19(eVar2, 11, false);
                            z19Var2.B0();
                            eVar2.showDialog(z19Var2);
                            break;
                        case 2:
                            z19 z19Var3 = new z19(eVar2, 1, false);
                            z19Var3.B0();
                            eVar2.showDialog(z19Var3);
                            break;
                        case 3:
                            z19 z19Var4 = new z19(eVar2, 2, false);
                            z19Var4.B0();
                            eVar2.showDialog(z19Var4);
                            break;
                        case 4:
                            z19 z19Var5 = new z19(eVar2, 8, false);
                            z19Var5.B0();
                            eVar2.showDialog(z19Var5);
                            break;
                        case 5:
                            z19 z19Var6 = new z19(eVar2, 3, false);
                            z19Var6.B0();
                            eVar2.showDialog(z19Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            z19 z19Var7 = new z19(eVar2, 4, false);
                            z19Var7.B0();
                            eVar2.showDialog(z19Var7);
                            break;
                        case 8:
                            z19 z19Var8 = new z19(eVar2, 5, false);
                            z19Var8.B0();
                            eVar2.showDialog(z19Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            z19 z19Var9 = new z19(eVar2, 9, false);
                            z19Var9.B0();
                            eVar2.showDialog(z19Var9);
                            break;
                        case 11:
                            z19 z19Var10 = new z19(eVar2, 6, false);
                            z19Var10.B0();
                            eVar2.showDialog(z19Var10);
                            break;
                        case 12:
                            z19 z19Var11 = new z19(eVar2, 7, false);
                            z19Var11.B0();
                            eVar2.showDialog(z19Var11);
                            break;
                        case 13:
                            z19 z19Var12 = new z19(eVar2, 10, false);
                            z19Var12.B0();
                            eVar2.showDialog(z19Var12);
                            break;
                        case 14:
                            z19 z19Var13 = new z19(eVar2, 12, false);
                            z19Var13.B0();
                            eVar2.showDialog(z19Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new wl6());
                            break;
                        case 16:
                            wl6 wl6Var = new wl6();
                            eVar2.presentFragment(wl6Var);
                            wl6Var.h0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new iu(0));
                            break;
                        case 18:
                            wl6 wl6Var2 = new wl6();
                            eVar2.presentFragment(wl6Var2);
                            wl6Var2.i0(3);
                            wl6Var2.h0(1);
                            break;
                        case 19:
                            wl6 wl6Var3 = new wl6();
                            eVar2.presentFragment(wl6Var3);
                            wl6Var3.i0(3);
                            wl6Var3.h0(2);
                            break;
                        case 20:
                            wl6 wl6Var4 = new wl6();
                            eVar2.presentFragment(wl6Var4);
                            wl6Var4.h0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            wl6 wl6Var5 = new wl6();
                            eVar2.presentFragment(wl6Var5);
                            wl6Var5.i0(28700);
                            wl6Var5.h0(16388);
                            break;
                        case 23:
                            wl6 wl6Var6 = new wl6();
                            eVar2.presentFragment(wl6Var6);
                            wl6Var6.i0(28700);
                            wl6Var6.h0(8200);
                            break;
                        case 24:
                            wl6 wl6Var7 = new wl6();
                            eVar2.presentFragment(wl6Var7);
                            wl6Var7.i0(28700);
                            wl6Var7.h0(4112);
                            break;
                        case 25:
                            wl6 wl6Var8 = new wl6();
                            eVar2.presentFragment(wl6Var8);
                            wl6Var8.h0(360928);
                            break;
                        case 26:
                            wl6 wl6Var9 = new wl6();
                            eVar2.presentFragment(wl6Var9);
                            wl6Var9.i0(360928);
                            wl6Var9.h0(32);
                            break;
                        case 27:
                            wl6 wl6Var10 = new wl6();
                            eVar2.presentFragment(wl6Var10);
                            wl6Var10.i0(360928);
                            wl6Var10.h0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new iu(1));
                            break;
                        default:
                            wl6 wl6Var11 = new wl6();
                            eVar2.presentFragment(wl6Var11);
                            wl6Var11.i0(360928);
                            wl6Var11.h0(128);
                            break;
                    }
                }
            });
        } else {
            p99Var15 = null;
        }
        if (F(currentAccount, 5)) {
            final byte b93 = 8;
            p99Var16 = new p99(808, xo6.L0(2131746539), xo6.L0(2131743677), R.drawable.msg_settings_premium, new Runnable() { // from class: k99
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b93;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            z19 z19Var = new z19(eVar2, 0, false);
                            z19Var.B0();
                            eVar2.showDialog(z19Var);
                            break;
                        case 1:
                            z19 z19Var2 = new z19(eVar2, 11, false);
                            z19Var2.B0();
                            eVar2.showDialog(z19Var2);
                            break;
                        case 2:
                            z19 z19Var3 = new z19(eVar2, 1, false);
                            z19Var3.B0();
                            eVar2.showDialog(z19Var3);
                            break;
                        case 3:
                            z19 z19Var4 = new z19(eVar2, 2, false);
                            z19Var4.B0();
                            eVar2.showDialog(z19Var4);
                            break;
                        case 4:
                            z19 z19Var5 = new z19(eVar2, 8, false);
                            z19Var5.B0();
                            eVar2.showDialog(z19Var5);
                            break;
                        case 5:
                            z19 z19Var6 = new z19(eVar2, 3, false);
                            z19Var6.B0();
                            eVar2.showDialog(z19Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            z19 z19Var7 = new z19(eVar2, 4, false);
                            z19Var7.B0();
                            eVar2.showDialog(z19Var7);
                            break;
                        case 8:
                            z19 z19Var8 = new z19(eVar2, 5, false);
                            z19Var8.B0();
                            eVar2.showDialog(z19Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            z19 z19Var9 = new z19(eVar2, 9, false);
                            z19Var9.B0();
                            eVar2.showDialog(z19Var9);
                            break;
                        case 11:
                            z19 z19Var10 = new z19(eVar2, 6, false);
                            z19Var10.B0();
                            eVar2.showDialog(z19Var10);
                            break;
                        case 12:
                            z19 z19Var11 = new z19(eVar2, 7, false);
                            z19Var11.B0();
                            eVar2.showDialog(z19Var11);
                            break;
                        case 13:
                            z19 z19Var12 = new z19(eVar2, 10, false);
                            z19Var12.B0();
                            eVar2.showDialog(z19Var12);
                            break;
                        case 14:
                            z19 z19Var13 = new z19(eVar2, 12, false);
                            z19Var13.B0();
                            eVar2.showDialog(z19Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new wl6());
                            break;
                        case 16:
                            wl6 wl6Var = new wl6();
                            eVar2.presentFragment(wl6Var);
                            wl6Var.h0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new iu(0));
                            break;
                        case 18:
                            wl6 wl6Var2 = new wl6();
                            eVar2.presentFragment(wl6Var2);
                            wl6Var2.i0(3);
                            wl6Var2.h0(1);
                            break;
                        case 19:
                            wl6 wl6Var3 = new wl6();
                            eVar2.presentFragment(wl6Var3);
                            wl6Var3.i0(3);
                            wl6Var3.h0(2);
                            break;
                        case 20:
                            wl6 wl6Var4 = new wl6();
                            eVar2.presentFragment(wl6Var4);
                            wl6Var4.h0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            wl6 wl6Var5 = new wl6();
                            eVar2.presentFragment(wl6Var5);
                            wl6Var5.i0(28700);
                            wl6Var5.h0(16388);
                            break;
                        case 23:
                            wl6 wl6Var6 = new wl6();
                            eVar2.presentFragment(wl6Var6);
                            wl6Var6.i0(28700);
                            wl6Var6.h0(8200);
                            break;
                        case 24:
                            wl6 wl6Var7 = new wl6();
                            eVar2.presentFragment(wl6Var7);
                            wl6Var7.i0(28700);
                            wl6Var7.h0(4112);
                            break;
                        case 25:
                            wl6 wl6Var8 = new wl6();
                            eVar2.presentFragment(wl6Var8);
                            wl6Var8.h0(360928);
                            break;
                        case 26:
                            wl6 wl6Var9 = new wl6();
                            eVar2.presentFragment(wl6Var9);
                            wl6Var9.i0(360928);
                            wl6Var9.h0(32);
                            break;
                        case 27:
                            wl6 wl6Var10 = new wl6();
                            eVar2.presentFragment(wl6Var10);
                            wl6Var10.i0(360928);
                            wl6Var10.h0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new iu(1));
                            break;
                        default:
                            wl6 wl6Var11 = new wl6();
                            eVar2.presentFragment(wl6Var11);
                            wl6Var11.i0(360928);
                            wl6Var11.h0(128);
                            break;
                    }
                }
            });
        } else {
            p99Var16 = null;
        }
        if (F(currentAccount, 9)) {
            final byte b94 = 10;
            p99Var17 = new p99(809, xo6.L0(2131746588), xo6.L0(2131743677), R.drawable.msg_settings_premium, new Runnable() { // from class: k99
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b94;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            z19 z19Var = new z19(eVar2, 0, false);
                            z19Var.B0();
                            eVar2.showDialog(z19Var);
                            break;
                        case 1:
                            z19 z19Var2 = new z19(eVar2, 11, false);
                            z19Var2.B0();
                            eVar2.showDialog(z19Var2);
                            break;
                        case 2:
                            z19 z19Var3 = new z19(eVar2, 1, false);
                            z19Var3.B0();
                            eVar2.showDialog(z19Var3);
                            break;
                        case 3:
                            z19 z19Var4 = new z19(eVar2, 2, false);
                            z19Var4.B0();
                            eVar2.showDialog(z19Var4);
                            break;
                        case 4:
                            z19 z19Var5 = new z19(eVar2, 8, false);
                            z19Var5.B0();
                            eVar2.showDialog(z19Var5);
                            break;
                        case 5:
                            z19 z19Var6 = new z19(eVar2, 3, false);
                            z19Var6.B0();
                            eVar2.showDialog(z19Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            z19 z19Var7 = new z19(eVar2, 4, false);
                            z19Var7.B0();
                            eVar2.showDialog(z19Var7);
                            break;
                        case 8:
                            z19 z19Var8 = new z19(eVar2, 5, false);
                            z19Var8.B0();
                            eVar2.showDialog(z19Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            z19 z19Var9 = new z19(eVar2, 9, false);
                            z19Var9.B0();
                            eVar2.showDialog(z19Var9);
                            break;
                        case 11:
                            z19 z19Var10 = new z19(eVar2, 6, false);
                            z19Var10.B0();
                            eVar2.showDialog(z19Var10);
                            break;
                        case 12:
                            z19 z19Var11 = new z19(eVar2, 7, false);
                            z19Var11.B0();
                            eVar2.showDialog(z19Var11);
                            break;
                        case 13:
                            z19 z19Var12 = new z19(eVar2, 10, false);
                            z19Var12.B0();
                            eVar2.showDialog(z19Var12);
                            break;
                        case 14:
                            z19 z19Var13 = new z19(eVar2, 12, false);
                            z19Var13.B0();
                            eVar2.showDialog(z19Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new wl6());
                            break;
                        case 16:
                            wl6 wl6Var = new wl6();
                            eVar2.presentFragment(wl6Var);
                            wl6Var.h0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new iu(0));
                            break;
                        case 18:
                            wl6 wl6Var2 = new wl6();
                            eVar2.presentFragment(wl6Var2);
                            wl6Var2.i0(3);
                            wl6Var2.h0(1);
                            break;
                        case 19:
                            wl6 wl6Var3 = new wl6();
                            eVar2.presentFragment(wl6Var3);
                            wl6Var3.i0(3);
                            wl6Var3.h0(2);
                            break;
                        case 20:
                            wl6 wl6Var4 = new wl6();
                            eVar2.presentFragment(wl6Var4);
                            wl6Var4.h0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            wl6 wl6Var5 = new wl6();
                            eVar2.presentFragment(wl6Var5);
                            wl6Var5.i0(28700);
                            wl6Var5.h0(16388);
                            break;
                        case 23:
                            wl6 wl6Var6 = new wl6();
                            eVar2.presentFragment(wl6Var6);
                            wl6Var6.i0(28700);
                            wl6Var6.h0(8200);
                            break;
                        case 24:
                            wl6 wl6Var7 = new wl6();
                            eVar2.presentFragment(wl6Var7);
                            wl6Var7.i0(28700);
                            wl6Var7.h0(4112);
                            break;
                        case 25:
                            wl6 wl6Var8 = new wl6();
                            eVar2.presentFragment(wl6Var8);
                            wl6Var8.h0(360928);
                            break;
                        case 26:
                            wl6 wl6Var9 = new wl6();
                            eVar2.presentFragment(wl6Var9);
                            wl6Var9.i0(360928);
                            wl6Var9.h0(32);
                            break;
                        case 27:
                            wl6 wl6Var10 = new wl6();
                            eVar2.presentFragment(wl6Var10);
                            wl6Var10.i0(360928);
                            wl6Var10.h0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new iu(1));
                            break;
                        default:
                            wl6 wl6Var11 = new wl6();
                            eVar2.presentFragment(wl6Var11);
                            wl6Var11.i0(360928);
                            wl6Var11.h0(128);
                            break;
                    }
                }
            });
        } else {
            p99Var17 = null;
        }
        if (F(currentAccount, 6)) {
            final byte b95 = 11;
            p99Var18 = new p99(810, xo6.L0(2131746550), xo6.L0(2131743677), R.drawable.msg_settings_premium, new Runnable() { // from class: k99
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b95;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            z19 z19Var = new z19(eVar2, 0, false);
                            z19Var.B0();
                            eVar2.showDialog(z19Var);
                            break;
                        case 1:
                            z19 z19Var2 = new z19(eVar2, 11, false);
                            z19Var2.B0();
                            eVar2.showDialog(z19Var2);
                            break;
                        case 2:
                            z19 z19Var3 = new z19(eVar2, 1, false);
                            z19Var3.B0();
                            eVar2.showDialog(z19Var3);
                            break;
                        case 3:
                            z19 z19Var4 = new z19(eVar2, 2, false);
                            z19Var4.B0();
                            eVar2.showDialog(z19Var4);
                            break;
                        case 4:
                            z19 z19Var5 = new z19(eVar2, 8, false);
                            z19Var5.B0();
                            eVar2.showDialog(z19Var5);
                            break;
                        case 5:
                            z19 z19Var6 = new z19(eVar2, 3, false);
                            z19Var6.B0();
                            eVar2.showDialog(z19Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            z19 z19Var7 = new z19(eVar2, 4, false);
                            z19Var7.B0();
                            eVar2.showDialog(z19Var7);
                            break;
                        case 8:
                            z19 z19Var8 = new z19(eVar2, 5, false);
                            z19Var8.B0();
                            eVar2.showDialog(z19Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            z19 z19Var9 = new z19(eVar2, 9, false);
                            z19Var9.B0();
                            eVar2.showDialog(z19Var9);
                            break;
                        case 11:
                            z19 z19Var10 = new z19(eVar2, 6, false);
                            z19Var10.B0();
                            eVar2.showDialog(z19Var10);
                            break;
                        case 12:
                            z19 z19Var11 = new z19(eVar2, 7, false);
                            z19Var11.B0();
                            eVar2.showDialog(z19Var11);
                            break;
                        case 13:
                            z19 z19Var12 = new z19(eVar2, 10, false);
                            z19Var12.B0();
                            eVar2.showDialog(z19Var12);
                            break;
                        case 14:
                            z19 z19Var13 = new z19(eVar2, 12, false);
                            z19Var13.B0();
                            eVar2.showDialog(z19Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new wl6());
                            break;
                        case 16:
                            wl6 wl6Var = new wl6();
                            eVar2.presentFragment(wl6Var);
                            wl6Var.h0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new iu(0));
                            break;
                        case 18:
                            wl6 wl6Var2 = new wl6();
                            eVar2.presentFragment(wl6Var2);
                            wl6Var2.i0(3);
                            wl6Var2.h0(1);
                            break;
                        case 19:
                            wl6 wl6Var3 = new wl6();
                            eVar2.presentFragment(wl6Var3);
                            wl6Var3.i0(3);
                            wl6Var3.h0(2);
                            break;
                        case 20:
                            wl6 wl6Var4 = new wl6();
                            eVar2.presentFragment(wl6Var4);
                            wl6Var4.h0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            wl6 wl6Var5 = new wl6();
                            eVar2.presentFragment(wl6Var5);
                            wl6Var5.i0(28700);
                            wl6Var5.h0(16388);
                            break;
                        case 23:
                            wl6 wl6Var6 = new wl6();
                            eVar2.presentFragment(wl6Var6);
                            wl6Var6.i0(28700);
                            wl6Var6.h0(8200);
                            break;
                        case 24:
                            wl6 wl6Var7 = new wl6();
                            eVar2.presentFragment(wl6Var7);
                            wl6Var7.i0(28700);
                            wl6Var7.h0(4112);
                            break;
                        case 25:
                            wl6 wl6Var8 = new wl6();
                            eVar2.presentFragment(wl6Var8);
                            wl6Var8.h0(360928);
                            break;
                        case 26:
                            wl6 wl6Var9 = new wl6();
                            eVar2.presentFragment(wl6Var9);
                            wl6Var9.i0(360928);
                            wl6Var9.h0(32);
                            break;
                        case 27:
                            wl6 wl6Var10 = new wl6();
                            eVar2.presentFragment(wl6Var10);
                            wl6Var10.i0(360928);
                            wl6Var10.h0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new iu(1));
                            break;
                        default:
                            wl6 wl6Var11 = new wl6();
                            eVar2.presentFragment(wl6Var11);
                            wl6Var11.i0(360928);
                            wl6Var11.h0(128);
                            break;
                    }
                }
            });
        } else {
            p99Var18 = null;
        }
        if (F(currentAccount, 7)) {
            final byte b96 = 12;
            p99Var19 = new p99(811, xo6.L0(2131746585), xo6.L0(2131743677), R.drawable.msg_settings_premium, new Runnable() { // from class: k99
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b96;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            z19 z19Var = new z19(eVar2, 0, false);
                            z19Var.B0();
                            eVar2.showDialog(z19Var);
                            break;
                        case 1:
                            z19 z19Var2 = new z19(eVar2, 11, false);
                            z19Var2.B0();
                            eVar2.showDialog(z19Var2);
                            break;
                        case 2:
                            z19 z19Var3 = new z19(eVar2, 1, false);
                            z19Var3.B0();
                            eVar2.showDialog(z19Var3);
                            break;
                        case 3:
                            z19 z19Var4 = new z19(eVar2, 2, false);
                            z19Var4.B0();
                            eVar2.showDialog(z19Var4);
                            break;
                        case 4:
                            z19 z19Var5 = new z19(eVar2, 8, false);
                            z19Var5.B0();
                            eVar2.showDialog(z19Var5);
                            break;
                        case 5:
                            z19 z19Var6 = new z19(eVar2, 3, false);
                            z19Var6.B0();
                            eVar2.showDialog(z19Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            z19 z19Var7 = new z19(eVar2, 4, false);
                            z19Var7.B0();
                            eVar2.showDialog(z19Var7);
                            break;
                        case 8:
                            z19 z19Var8 = new z19(eVar2, 5, false);
                            z19Var8.B0();
                            eVar2.showDialog(z19Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            z19 z19Var9 = new z19(eVar2, 9, false);
                            z19Var9.B0();
                            eVar2.showDialog(z19Var9);
                            break;
                        case 11:
                            z19 z19Var10 = new z19(eVar2, 6, false);
                            z19Var10.B0();
                            eVar2.showDialog(z19Var10);
                            break;
                        case 12:
                            z19 z19Var11 = new z19(eVar2, 7, false);
                            z19Var11.B0();
                            eVar2.showDialog(z19Var11);
                            break;
                        case 13:
                            z19 z19Var12 = new z19(eVar2, 10, false);
                            z19Var12.B0();
                            eVar2.showDialog(z19Var12);
                            break;
                        case 14:
                            z19 z19Var13 = new z19(eVar2, 12, false);
                            z19Var13.B0();
                            eVar2.showDialog(z19Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new wl6());
                            break;
                        case 16:
                            wl6 wl6Var = new wl6();
                            eVar2.presentFragment(wl6Var);
                            wl6Var.h0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new iu(0));
                            break;
                        case 18:
                            wl6 wl6Var2 = new wl6();
                            eVar2.presentFragment(wl6Var2);
                            wl6Var2.i0(3);
                            wl6Var2.h0(1);
                            break;
                        case 19:
                            wl6 wl6Var3 = new wl6();
                            eVar2.presentFragment(wl6Var3);
                            wl6Var3.i0(3);
                            wl6Var3.h0(2);
                            break;
                        case 20:
                            wl6 wl6Var4 = new wl6();
                            eVar2.presentFragment(wl6Var4);
                            wl6Var4.h0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            wl6 wl6Var5 = new wl6();
                            eVar2.presentFragment(wl6Var5);
                            wl6Var5.i0(28700);
                            wl6Var5.h0(16388);
                            break;
                        case 23:
                            wl6 wl6Var6 = new wl6();
                            eVar2.presentFragment(wl6Var6);
                            wl6Var6.i0(28700);
                            wl6Var6.h0(8200);
                            break;
                        case 24:
                            wl6 wl6Var7 = new wl6();
                            eVar2.presentFragment(wl6Var7);
                            wl6Var7.i0(28700);
                            wl6Var7.h0(4112);
                            break;
                        case 25:
                            wl6 wl6Var8 = new wl6();
                            eVar2.presentFragment(wl6Var8);
                            wl6Var8.h0(360928);
                            break;
                        case 26:
                            wl6 wl6Var9 = new wl6();
                            eVar2.presentFragment(wl6Var9);
                            wl6Var9.i0(360928);
                            wl6Var9.h0(32);
                            break;
                        case 27:
                            wl6 wl6Var10 = new wl6();
                            eVar2.presentFragment(wl6Var10);
                            wl6Var10.i0(360928);
                            wl6Var10.h0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new iu(1));
                            break;
                        default:
                            wl6 wl6Var11 = new wl6();
                            eVar2.presentFragment(wl6Var11);
                            wl6Var11.i0(360928);
                            wl6Var11.h0(128);
                            break;
                    }
                }
            });
        } else {
            p99Var19 = null;
        }
        if (F(currentAccount, 10)) {
            final byte b97 = 13;
            p99Var20 = new p99(812, xo6.L0(2131746583), xo6.L0(2131743677), R.drawable.msg_settings_premium, new Runnable() { // from class: k99
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b97;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            z19 z19Var = new z19(eVar2, 0, false);
                            z19Var.B0();
                            eVar2.showDialog(z19Var);
                            break;
                        case 1:
                            z19 z19Var2 = new z19(eVar2, 11, false);
                            z19Var2.B0();
                            eVar2.showDialog(z19Var2);
                            break;
                        case 2:
                            z19 z19Var3 = new z19(eVar2, 1, false);
                            z19Var3.B0();
                            eVar2.showDialog(z19Var3);
                            break;
                        case 3:
                            z19 z19Var4 = new z19(eVar2, 2, false);
                            z19Var4.B0();
                            eVar2.showDialog(z19Var4);
                            break;
                        case 4:
                            z19 z19Var5 = new z19(eVar2, 8, false);
                            z19Var5.B0();
                            eVar2.showDialog(z19Var5);
                            break;
                        case 5:
                            z19 z19Var6 = new z19(eVar2, 3, false);
                            z19Var6.B0();
                            eVar2.showDialog(z19Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            z19 z19Var7 = new z19(eVar2, 4, false);
                            z19Var7.B0();
                            eVar2.showDialog(z19Var7);
                            break;
                        case 8:
                            z19 z19Var8 = new z19(eVar2, 5, false);
                            z19Var8.B0();
                            eVar2.showDialog(z19Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            z19 z19Var9 = new z19(eVar2, 9, false);
                            z19Var9.B0();
                            eVar2.showDialog(z19Var9);
                            break;
                        case 11:
                            z19 z19Var10 = new z19(eVar2, 6, false);
                            z19Var10.B0();
                            eVar2.showDialog(z19Var10);
                            break;
                        case 12:
                            z19 z19Var11 = new z19(eVar2, 7, false);
                            z19Var11.B0();
                            eVar2.showDialog(z19Var11);
                            break;
                        case 13:
                            z19 z19Var12 = new z19(eVar2, 10, false);
                            z19Var12.B0();
                            eVar2.showDialog(z19Var12);
                            break;
                        case 14:
                            z19 z19Var13 = new z19(eVar2, 12, false);
                            z19Var13.B0();
                            eVar2.showDialog(z19Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new wl6());
                            break;
                        case 16:
                            wl6 wl6Var = new wl6();
                            eVar2.presentFragment(wl6Var);
                            wl6Var.h0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new iu(0));
                            break;
                        case 18:
                            wl6 wl6Var2 = new wl6();
                            eVar2.presentFragment(wl6Var2);
                            wl6Var2.i0(3);
                            wl6Var2.h0(1);
                            break;
                        case 19:
                            wl6 wl6Var3 = new wl6();
                            eVar2.presentFragment(wl6Var3);
                            wl6Var3.i0(3);
                            wl6Var3.h0(2);
                            break;
                        case 20:
                            wl6 wl6Var4 = new wl6();
                            eVar2.presentFragment(wl6Var4);
                            wl6Var4.h0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            wl6 wl6Var5 = new wl6();
                            eVar2.presentFragment(wl6Var5);
                            wl6Var5.i0(28700);
                            wl6Var5.h0(16388);
                            break;
                        case 23:
                            wl6 wl6Var6 = new wl6();
                            eVar2.presentFragment(wl6Var6);
                            wl6Var6.i0(28700);
                            wl6Var6.h0(8200);
                            break;
                        case 24:
                            wl6 wl6Var7 = new wl6();
                            eVar2.presentFragment(wl6Var7);
                            wl6Var7.i0(28700);
                            wl6Var7.h0(4112);
                            break;
                        case 25:
                            wl6 wl6Var8 = new wl6();
                            eVar2.presentFragment(wl6Var8);
                            wl6Var8.h0(360928);
                            break;
                        case 26:
                            wl6 wl6Var9 = new wl6();
                            eVar2.presentFragment(wl6Var9);
                            wl6Var9.i0(360928);
                            wl6Var9.h0(32);
                            break;
                        case 27:
                            wl6 wl6Var10 = new wl6();
                            eVar2.presentFragment(wl6Var10);
                            wl6Var10.i0(360928);
                            wl6Var10.h0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new iu(1));
                            break;
                        default:
                            wl6 wl6Var11 = new wl6();
                            eVar2.presentFragment(wl6Var11);
                            wl6Var11.i0(360928);
                            wl6Var11.h0(128);
                            break;
                    }
                }
            });
        } else {
            p99Var20 = null;
        }
        if (F(currentAccount, 12)) {
            final byte b98 = 14;
            p99Var21 = new p99(813, xo6.L0(2131746567), xo6.L0(2131743677), R.drawable.msg_settings_premium, new Runnable() { // from class: k99
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b98;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            z19 z19Var = new z19(eVar2, 0, false);
                            z19Var.B0();
                            eVar2.showDialog(z19Var);
                            break;
                        case 1:
                            z19 z19Var2 = new z19(eVar2, 11, false);
                            z19Var2.B0();
                            eVar2.showDialog(z19Var2);
                            break;
                        case 2:
                            z19 z19Var3 = new z19(eVar2, 1, false);
                            z19Var3.B0();
                            eVar2.showDialog(z19Var3);
                            break;
                        case 3:
                            z19 z19Var4 = new z19(eVar2, 2, false);
                            z19Var4.B0();
                            eVar2.showDialog(z19Var4);
                            break;
                        case 4:
                            z19 z19Var5 = new z19(eVar2, 8, false);
                            z19Var5.B0();
                            eVar2.showDialog(z19Var5);
                            break;
                        case 5:
                            z19 z19Var6 = new z19(eVar2, 3, false);
                            z19Var6.B0();
                            eVar2.showDialog(z19Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            z19 z19Var7 = new z19(eVar2, 4, false);
                            z19Var7.B0();
                            eVar2.showDialog(z19Var7);
                            break;
                        case 8:
                            z19 z19Var8 = new z19(eVar2, 5, false);
                            z19Var8.B0();
                            eVar2.showDialog(z19Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            z19 z19Var9 = new z19(eVar2, 9, false);
                            z19Var9.B0();
                            eVar2.showDialog(z19Var9);
                            break;
                        case 11:
                            z19 z19Var10 = new z19(eVar2, 6, false);
                            z19Var10.B0();
                            eVar2.showDialog(z19Var10);
                            break;
                        case 12:
                            z19 z19Var11 = new z19(eVar2, 7, false);
                            z19Var11.B0();
                            eVar2.showDialog(z19Var11);
                            break;
                        case 13:
                            z19 z19Var12 = new z19(eVar2, 10, false);
                            z19Var12.B0();
                            eVar2.showDialog(z19Var12);
                            break;
                        case 14:
                            z19 z19Var13 = new z19(eVar2, 12, false);
                            z19Var13.B0();
                            eVar2.showDialog(z19Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new wl6());
                            break;
                        case 16:
                            wl6 wl6Var = new wl6();
                            eVar2.presentFragment(wl6Var);
                            wl6Var.h0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new iu(0));
                            break;
                        case 18:
                            wl6 wl6Var2 = new wl6();
                            eVar2.presentFragment(wl6Var2);
                            wl6Var2.i0(3);
                            wl6Var2.h0(1);
                            break;
                        case 19:
                            wl6 wl6Var3 = new wl6();
                            eVar2.presentFragment(wl6Var3);
                            wl6Var3.i0(3);
                            wl6Var3.h0(2);
                            break;
                        case 20:
                            wl6 wl6Var4 = new wl6();
                            eVar2.presentFragment(wl6Var4);
                            wl6Var4.h0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            wl6 wl6Var5 = new wl6();
                            eVar2.presentFragment(wl6Var5);
                            wl6Var5.i0(28700);
                            wl6Var5.h0(16388);
                            break;
                        case 23:
                            wl6 wl6Var6 = new wl6();
                            eVar2.presentFragment(wl6Var6);
                            wl6Var6.i0(28700);
                            wl6Var6.h0(8200);
                            break;
                        case 24:
                            wl6 wl6Var7 = new wl6();
                            eVar2.presentFragment(wl6Var7);
                            wl6Var7.i0(28700);
                            wl6Var7.h0(4112);
                            break;
                        case 25:
                            wl6 wl6Var8 = new wl6();
                            eVar2.presentFragment(wl6Var8);
                            wl6Var8.h0(360928);
                            break;
                        case 26:
                            wl6 wl6Var9 = new wl6();
                            eVar2.presentFragment(wl6Var9);
                            wl6Var9.i0(360928);
                            wl6Var9.h0(32);
                            break;
                        case 27:
                            wl6 wl6Var10 = new wl6();
                            eVar2.presentFragment(wl6Var10);
                            wl6Var10.i0(360928);
                            wl6Var10.h0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new iu(1));
                            break;
                        default:
                            wl6 wl6Var11 = new wl6();
                            eVar2.presentFragment(wl6Var11);
                            wl6Var11.i0(360928);
                            wl6Var11.h0(128);
                            break;
                    }
                }
            });
        } else {
            p99Var21 = null;
        }
        final byte b99 = 15;
        p99 p99Var134 = new p99(900, xo6.L0(2131746629), null, R.drawable.msg2_battery, new Runnable() { // from class: k99
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b99;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        z19 z19Var = new z19(eVar2, 0, false);
                        z19Var.B0();
                        eVar2.showDialog(z19Var);
                        break;
                    case 1:
                        z19 z19Var2 = new z19(eVar2, 11, false);
                        z19Var2.B0();
                        eVar2.showDialog(z19Var2);
                        break;
                    case 2:
                        z19 z19Var3 = new z19(eVar2, 1, false);
                        z19Var3.B0();
                        eVar2.showDialog(z19Var3);
                        break;
                    case 3:
                        z19 z19Var4 = new z19(eVar2, 2, false);
                        z19Var4.B0();
                        eVar2.showDialog(z19Var4);
                        break;
                    case 4:
                        z19 z19Var5 = new z19(eVar2, 8, false);
                        z19Var5.B0();
                        eVar2.showDialog(z19Var5);
                        break;
                    case 5:
                        z19 z19Var6 = new z19(eVar2, 3, false);
                        z19Var6.B0();
                        eVar2.showDialog(z19Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        z19 z19Var7 = new z19(eVar2, 4, false);
                        z19Var7.B0();
                        eVar2.showDialog(z19Var7);
                        break;
                    case 8:
                        z19 z19Var8 = new z19(eVar2, 5, false);
                        z19Var8.B0();
                        eVar2.showDialog(z19Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        z19 z19Var9 = new z19(eVar2, 9, false);
                        z19Var9.B0();
                        eVar2.showDialog(z19Var9);
                        break;
                    case 11:
                        z19 z19Var10 = new z19(eVar2, 6, false);
                        z19Var10.B0();
                        eVar2.showDialog(z19Var10);
                        break;
                    case 12:
                        z19 z19Var11 = new z19(eVar2, 7, false);
                        z19Var11.B0();
                        eVar2.showDialog(z19Var11);
                        break;
                    case 13:
                        z19 z19Var12 = new z19(eVar2, 10, false);
                        z19Var12.B0();
                        eVar2.showDialog(z19Var12);
                        break;
                    case 14:
                        z19 z19Var13 = new z19(eVar2, 12, false);
                        z19Var13.B0();
                        eVar2.showDialog(z19Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new wl6());
                        break;
                    case 16:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.h0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new iu(0));
                        break;
                    case 18:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(3);
                        wl6Var2.h0(1);
                        break;
                    case 19:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.i0(3);
                        wl6Var3.h0(2);
                        break;
                    case 20:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.i0(28700);
                        wl6Var5.h0(16388);
                        break;
                    case 23:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        wl6Var6.i0(28700);
                        wl6Var6.h0(8200);
                        break;
                    case 24:
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(28700);
                        wl6Var7.h0(4112);
                        break;
                    case 25:
                        wl6 wl6Var8 = new wl6();
                        eVar2.presentFragment(wl6Var8);
                        wl6Var8.h0(360928);
                        break;
                    case 26:
                        wl6 wl6Var9 = new wl6();
                        eVar2.presentFragment(wl6Var9);
                        wl6Var9.i0(360928);
                        wl6Var9.h0(32);
                        break;
                    case 27:
                        wl6 wl6Var10 = new wl6();
                        eVar2.presentFragment(wl6Var10);
                        wl6Var10.i0(360928);
                        wl6Var10.h0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new iu(1));
                        break;
                    default:
                        wl6 wl6Var11 = new wl6();
                        eVar2.presentFragment(wl6Var11);
                        wl6Var11.i0(360928);
                        wl6Var11.h0(128);
                        break;
                }
            }
        });
        p99Var134.h = "tg://settings/power-saving";
        final byte b100 = 16;
        p99 p99Var135 = new p99(901, xo6.L0(2131748486), xo6.L0(2131746629), R.drawable.msg2_battery, new Runnable() { // from class: k99
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b100;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        z19 z19Var = new z19(eVar2, 0, false);
                        z19Var.B0();
                        eVar2.showDialog(z19Var);
                        break;
                    case 1:
                        z19 z19Var2 = new z19(eVar2, 11, false);
                        z19Var2.B0();
                        eVar2.showDialog(z19Var2);
                        break;
                    case 2:
                        z19 z19Var3 = new z19(eVar2, 1, false);
                        z19Var3.B0();
                        eVar2.showDialog(z19Var3);
                        break;
                    case 3:
                        z19 z19Var4 = new z19(eVar2, 2, false);
                        z19Var4.B0();
                        eVar2.showDialog(z19Var4);
                        break;
                    case 4:
                        z19 z19Var5 = new z19(eVar2, 8, false);
                        z19Var5.B0();
                        eVar2.showDialog(z19Var5);
                        break;
                    case 5:
                        z19 z19Var6 = new z19(eVar2, 3, false);
                        z19Var6.B0();
                        eVar2.showDialog(z19Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        z19 z19Var7 = new z19(eVar2, 4, false);
                        z19Var7.B0();
                        eVar2.showDialog(z19Var7);
                        break;
                    case 8:
                        z19 z19Var8 = new z19(eVar2, 5, false);
                        z19Var8.B0();
                        eVar2.showDialog(z19Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        z19 z19Var9 = new z19(eVar2, 9, false);
                        z19Var9.B0();
                        eVar2.showDialog(z19Var9);
                        break;
                    case 11:
                        z19 z19Var10 = new z19(eVar2, 6, false);
                        z19Var10.B0();
                        eVar2.showDialog(z19Var10);
                        break;
                    case 12:
                        z19 z19Var11 = new z19(eVar2, 7, false);
                        z19Var11.B0();
                        eVar2.showDialog(z19Var11);
                        break;
                    case 13:
                        z19 z19Var12 = new z19(eVar2, 10, false);
                        z19Var12.B0();
                        eVar2.showDialog(z19Var12);
                        break;
                    case 14:
                        z19 z19Var13 = new z19(eVar2, 12, false);
                        z19Var13.B0();
                        eVar2.showDialog(z19Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new wl6());
                        break;
                    case 16:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.h0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new iu(0));
                        break;
                    case 18:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(3);
                        wl6Var2.h0(1);
                        break;
                    case 19:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.i0(3);
                        wl6Var3.h0(2);
                        break;
                    case 20:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.i0(28700);
                        wl6Var5.h0(16388);
                        break;
                    case 23:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        wl6Var6.i0(28700);
                        wl6Var6.h0(8200);
                        break;
                    case 24:
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(28700);
                        wl6Var7.h0(4112);
                        break;
                    case 25:
                        wl6 wl6Var8 = new wl6();
                        eVar2.presentFragment(wl6Var8);
                        wl6Var8.h0(360928);
                        break;
                    case 26:
                        wl6 wl6Var9 = new wl6();
                        eVar2.presentFragment(wl6Var9);
                        wl6Var9.i0(360928);
                        wl6Var9.h0(32);
                        break;
                    case 27:
                        wl6 wl6Var10 = new wl6();
                        eVar2.presentFragment(wl6Var10);
                        wl6Var10.i0(360928);
                        wl6Var10.h0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new iu(1));
                        break;
                    default:
                        wl6 wl6Var11 = new wl6();
                        eVar2.presentFragment(wl6Var11);
                        wl6Var11.i0(360928);
                        wl6Var11.h0(128);
                        break;
                }
            }
        });
        p99Var135.h = "tg://settings/power-saving/stickers";
        final byte b101 = 18;
        p99 p99Var136 = new p99(902, xo6.L0(2131748498), null, xo6.L0(2131746629), xo6.L0(2131748486), R.drawable.msg2_battery, new Runnable() { // from class: k99
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b101;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        z19 z19Var = new z19(eVar2, 0, false);
                        z19Var.B0();
                        eVar2.showDialog(z19Var);
                        break;
                    case 1:
                        z19 z19Var2 = new z19(eVar2, 11, false);
                        z19Var2.B0();
                        eVar2.showDialog(z19Var2);
                        break;
                    case 2:
                        z19 z19Var3 = new z19(eVar2, 1, false);
                        z19Var3.B0();
                        eVar2.showDialog(z19Var3);
                        break;
                    case 3:
                        z19 z19Var4 = new z19(eVar2, 2, false);
                        z19Var4.B0();
                        eVar2.showDialog(z19Var4);
                        break;
                    case 4:
                        z19 z19Var5 = new z19(eVar2, 8, false);
                        z19Var5.B0();
                        eVar2.showDialog(z19Var5);
                        break;
                    case 5:
                        z19 z19Var6 = new z19(eVar2, 3, false);
                        z19Var6.B0();
                        eVar2.showDialog(z19Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        z19 z19Var7 = new z19(eVar2, 4, false);
                        z19Var7.B0();
                        eVar2.showDialog(z19Var7);
                        break;
                    case 8:
                        z19 z19Var8 = new z19(eVar2, 5, false);
                        z19Var8.B0();
                        eVar2.showDialog(z19Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        z19 z19Var9 = new z19(eVar2, 9, false);
                        z19Var9.B0();
                        eVar2.showDialog(z19Var9);
                        break;
                    case 11:
                        z19 z19Var10 = new z19(eVar2, 6, false);
                        z19Var10.B0();
                        eVar2.showDialog(z19Var10);
                        break;
                    case 12:
                        z19 z19Var11 = new z19(eVar2, 7, false);
                        z19Var11.B0();
                        eVar2.showDialog(z19Var11);
                        break;
                    case 13:
                        z19 z19Var12 = new z19(eVar2, 10, false);
                        z19Var12.B0();
                        eVar2.showDialog(z19Var12);
                        break;
                    case 14:
                        z19 z19Var13 = new z19(eVar2, 12, false);
                        z19Var13.B0();
                        eVar2.showDialog(z19Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new wl6());
                        break;
                    case 16:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.h0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new iu(0));
                        break;
                    case 18:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(3);
                        wl6Var2.h0(1);
                        break;
                    case 19:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.i0(3);
                        wl6Var3.h0(2);
                        break;
                    case 20:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.i0(28700);
                        wl6Var5.h0(16388);
                        break;
                    case 23:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        wl6Var6.i0(28700);
                        wl6Var6.h0(8200);
                        break;
                    case 24:
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(28700);
                        wl6Var7.h0(4112);
                        break;
                    case 25:
                        wl6 wl6Var8 = new wl6();
                        eVar2.presentFragment(wl6Var8);
                        wl6Var8.h0(360928);
                        break;
                    case 26:
                        wl6 wl6Var9 = new wl6();
                        eVar2.presentFragment(wl6Var9);
                        wl6Var9.i0(360928);
                        wl6Var9.h0(32);
                        break;
                    case 27:
                        wl6 wl6Var10 = new wl6();
                        eVar2.presentFragment(wl6Var10);
                        wl6Var10.i0(360928);
                        wl6Var10.h0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new iu(1));
                        break;
                    default:
                        wl6 wl6Var11 = new wl6();
                        eVar2.presentFragment(wl6Var11);
                        wl6Var11.i0(360928);
                        wl6Var11.h0(128);
                        break;
                }
            }
        });
        final byte b102 = 19;
        p99 p99Var137 = new p99(903, xo6.L0(2131748500), null, xo6.L0(2131746629), xo6.L0(2131748486), R.drawable.msg2_battery, new Runnable() { // from class: k99
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b102;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        z19 z19Var = new z19(eVar2, 0, false);
                        z19Var.B0();
                        eVar2.showDialog(z19Var);
                        break;
                    case 1:
                        z19 z19Var2 = new z19(eVar2, 11, false);
                        z19Var2.B0();
                        eVar2.showDialog(z19Var2);
                        break;
                    case 2:
                        z19 z19Var3 = new z19(eVar2, 1, false);
                        z19Var3.B0();
                        eVar2.showDialog(z19Var3);
                        break;
                    case 3:
                        z19 z19Var4 = new z19(eVar2, 2, false);
                        z19Var4.B0();
                        eVar2.showDialog(z19Var4);
                        break;
                    case 4:
                        z19 z19Var5 = new z19(eVar2, 8, false);
                        z19Var5.B0();
                        eVar2.showDialog(z19Var5);
                        break;
                    case 5:
                        z19 z19Var6 = new z19(eVar2, 3, false);
                        z19Var6.B0();
                        eVar2.showDialog(z19Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        z19 z19Var7 = new z19(eVar2, 4, false);
                        z19Var7.B0();
                        eVar2.showDialog(z19Var7);
                        break;
                    case 8:
                        z19 z19Var8 = new z19(eVar2, 5, false);
                        z19Var8.B0();
                        eVar2.showDialog(z19Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        z19 z19Var9 = new z19(eVar2, 9, false);
                        z19Var9.B0();
                        eVar2.showDialog(z19Var9);
                        break;
                    case 11:
                        z19 z19Var10 = new z19(eVar2, 6, false);
                        z19Var10.B0();
                        eVar2.showDialog(z19Var10);
                        break;
                    case 12:
                        z19 z19Var11 = new z19(eVar2, 7, false);
                        z19Var11.B0();
                        eVar2.showDialog(z19Var11);
                        break;
                    case 13:
                        z19 z19Var12 = new z19(eVar2, 10, false);
                        z19Var12.B0();
                        eVar2.showDialog(z19Var12);
                        break;
                    case 14:
                        z19 z19Var13 = new z19(eVar2, 12, false);
                        z19Var13.B0();
                        eVar2.showDialog(z19Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new wl6());
                        break;
                    case 16:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.h0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new iu(0));
                        break;
                    case 18:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(3);
                        wl6Var2.h0(1);
                        break;
                    case 19:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.i0(3);
                        wl6Var3.h0(2);
                        break;
                    case 20:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.i0(28700);
                        wl6Var5.h0(16388);
                        break;
                    case 23:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        wl6Var6.i0(28700);
                        wl6Var6.h0(8200);
                        break;
                    case 24:
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(28700);
                        wl6Var7.h0(4112);
                        break;
                    case 25:
                        wl6 wl6Var8 = new wl6();
                        eVar2.presentFragment(wl6Var8);
                        wl6Var8.h0(360928);
                        break;
                    case 26:
                        wl6 wl6Var9 = new wl6();
                        eVar2.presentFragment(wl6Var9);
                        wl6Var9.i0(360928);
                        wl6Var9.h0(32);
                        break;
                    case 27:
                        wl6 wl6Var10 = new wl6();
                        eVar2.presentFragment(wl6Var10);
                        wl6Var10.i0(360928);
                        wl6Var10.h0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new iu(1));
                        break;
                    default:
                        wl6 wl6Var11 = new wl6();
                        eVar2.presentFragment(wl6Var11);
                        wl6Var11.i0(360928);
                        wl6Var11.h0(128);
                        break;
                }
            }
        });
        final byte b103 = 20;
        p99 p99Var138 = new p99(904, xo6.L0(2131748491), xo6.L0(2131746629), R.drawable.msg2_battery, new Runnable() { // from class: k99
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b103;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        z19 z19Var = new z19(eVar2, 0, false);
                        z19Var.B0();
                        eVar2.showDialog(z19Var);
                        break;
                    case 1:
                        z19 z19Var2 = new z19(eVar2, 11, false);
                        z19Var2.B0();
                        eVar2.showDialog(z19Var2);
                        break;
                    case 2:
                        z19 z19Var3 = new z19(eVar2, 1, false);
                        z19Var3.B0();
                        eVar2.showDialog(z19Var3);
                        break;
                    case 3:
                        z19 z19Var4 = new z19(eVar2, 2, false);
                        z19Var4.B0();
                        eVar2.showDialog(z19Var4);
                        break;
                    case 4:
                        z19 z19Var5 = new z19(eVar2, 8, false);
                        z19Var5.B0();
                        eVar2.showDialog(z19Var5);
                        break;
                    case 5:
                        z19 z19Var6 = new z19(eVar2, 3, false);
                        z19Var6.B0();
                        eVar2.showDialog(z19Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        z19 z19Var7 = new z19(eVar2, 4, false);
                        z19Var7.B0();
                        eVar2.showDialog(z19Var7);
                        break;
                    case 8:
                        z19 z19Var8 = new z19(eVar2, 5, false);
                        z19Var8.B0();
                        eVar2.showDialog(z19Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        z19 z19Var9 = new z19(eVar2, 9, false);
                        z19Var9.B0();
                        eVar2.showDialog(z19Var9);
                        break;
                    case 11:
                        z19 z19Var10 = new z19(eVar2, 6, false);
                        z19Var10.B0();
                        eVar2.showDialog(z19Var10);
                        break;
                    case 12:
                        z19 z19Var11 = new z19(eVar2, 7, false);
                        z19Var11.B0();
                        eVar2.showDialog(z19Var11);
                        break;
                    case 13:
                        z19 z19Var12 = new z19(eVar2, 10, false);
                        z19Var12.B0();
                        eVar2.showDialog(z19Var12);
                        break;
                    case 14:
                        z19 z19Var13 = new z19(eVar2, 12, false);
                        z19Var13.B0();
                        eVar2.showDialog(z19Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new wl6());
                        break;
                    case 16:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.h0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new iu(0));
                        break;
                    case 18:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(3);
                        wl6Var2.h0(1);
                        break;
                    case 19:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.i0(3);
                        wl6Var3.h0(2);
                        break;
                    case 20:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.i0(28700);
                        wl6Var5.h0(16388);
                        break;
                    case 23:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        wl6Var6.i0(28700);
                        wl6Var6.h0(8200);
                        break;
                    case 24:
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(28700);
                        wl6Var7.h0(4112);
                        break;
                    case 25:
                        wl6 wl6Var8 = new wl6();
                        eVar2.presentFragment(wl6Var8);
                        wl6Var8.h0(360928);
                        break;
                    case 26:
                        wl6 wl6Var9 = new wl6();
                        eVar2.presentFragment(wl6Var9);
                        wl6Var9.i0(360928);
                        wl6Var9.h0(32);
                        break;
                    case 27:
                        wl6 wl6Var10 = new wl6();
                        eVar2.presentFragment(wl6Var10);
                        wl6Var10.i0(360928);
                        wl6Var10.h0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new iu(1));
                        break;
                    default:
                        wl6 wl6Var11 = new wl6();
                        eVar2.presentFragment(wl6Var11);
                        wl6Var11.i0(360928);
                        wl6Var11.h0(128);
                        break;
                }
            }
        });
        p99Var138.h = "tg://settings/power-saving/emoji";
        final byte b104 = 22;
        p99 p99Var139 = new p99(905, xo6.L0(2131748498), null, xo6.L0(2131746629), xo6.L0(2131748491), R.drawable.msg2_battery, new Runnable() { // from class: k99
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b104;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        z19 z19Var = new z19(eVar2, 0, false);
                        z19Var.B0();
                        eVar2.showDialog(z19Var);
                        break;
                    case 1:
                        z19 z19Var2 = new z19(eVar2, 11, false);
                        z19Var2.B0();
                        eVar2.showDialog(z19Var2);
                        break;
                    case 2:
                        z19 z19Var3 = new z19(eVar2, 1, false);
                        z19Var3.B0();
                        eVar2.showDialog(z19Var3);
                        break;
                    case 3:
                        z19 z19Var4 = new z19(eVar2, 2, false);
                        z19Var4.B0();
                        eVar2.showDialog(z19Var4);
                        break;
                    case 4:
                        z19 z19Var5 = new z19(eVar2, 8, false);
                        z19Var5.B0();
                        eVar2.showDialog(z19Var5);
                        break;
                    case 5:
                        z19 z19Var6 = new z19(eVar2, 3, false);
                        z19Var6.B0();
                        eVar2.showDialog(z19Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        z19 z19Var7 = new z19(eVar2, 4, false);
                        z19Var7.B0();
                        eVar2.showDialog(z19Var7);
                        break;
                    case 8:
                        z19 z19Var8 = new z19(eVar2, 5, false);
                        z19Var8.B0();
                        eVar2.showDialog(z19Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        z19 z19Var9 = new z19(eVar2, 9, false);
                        z19Var9.B0();
                        eVar2.showDialog(z19Var9);
                        break;
                    case 11:
                        z19 z19Var10 = new z19(eVar2, 6, false);
                        z19Var10.B0();
                        eVar2.showDialog(z19Var10);
                        break;
                    case 12:
                        z19 z19Var11 = new z19(eVar2, 7, false);
                        z19Var11.B0();
                        eVar2.showDialog(z19Var11);
                        break;
                    case 13:
                        z19 z19Var12 = new z19(eVar2, 10, false);
                        z19Var12.B0();
                        eVar2.showDialog(z19Var12);
                        break;
                    case 14:
                        z19 z19Var13 = new z19(eVar2, 12, false);
                        z19Var13.B0();
                        eVar2.showDialog(z19Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new wl6());
                        break;
                    case 16:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.h0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new iu(0));
                        break;
                    case 18:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(3);
                        wl6Var2.h0(1);
                        break;
                    case 19:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.i0(3);
                        wl6Var3.h0(2);
                        break;
                    case 20:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.i0(28700);
                        wl6Var5.h0(16388);
                        break;
                    case 23:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        wl6Var6.i0(28700);
                        wl6Var6.h0(8200);
                        break;
                    case 24:
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(28700);
                        wl6Var7.h0(4112);
                        break;
                    case 25:
                        wl6 wl6Var8 = new wl6();
                        eVar2.presentFragment(wl6Var8);
                        wl6Var8.h0(360928);
                        break;
                    case 26:
                        wl6 wl6Var9 = new wl6();
                        eVar2.presentFragment(wl6Var9);
                        wl6Var9.i0(360928);
                        wl6Var9.h0(32);
                        break;
                    case 27:
                        wl6 wl6Var10 = new wl6();
                        eVar2.presentFragment(wl6Var10);
                        wl6Var10.i0(360928);
                        wl6Var10.h0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new iu(1));
                        break;
                    default:
                        wl6 wl6Var11 = new wl6();
                        eVar2.presentFragment(wl6Var11);
                        wl6Var11.i0(360928);
                        wl6Var11.h0(128);
                        break;
                }
            }
        });
        final byte b105 = 23;
        p99 p99Var140 = new p99(906, xo6.L0(2131748497), null, xo6.L0(2131746629), xo6.L0(2131748491), R.drawable.msg2_battery, new Runnable() { // from class: k99
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b105;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        z19 z19Var = new z19(eVar2, 0, false);
                        z19Var.B0();
                        eVar2.showDialog(z19Var);
                        break;
                    case 1:
                        z19 z19Var2 = new z19(eVar2, 11, false);
                        z19Var2.B0();
                        eVar2.showDialog(z19Var2);
                        break;
                    case 2:
                        z19 z19Var3 = new z19(eVar2, 1, false);
                        z19Var3.B0();
                        eVar2.showDialog(z19Var3);
                        break;
                    case 3:
                        z19 z19Var4 = new z19(eVar2, 2, false);
                        z19Var4.B0();
                        eVar2.showDialog(z19Var4);
                        break;
                    case 4:
                        z19 z19Var5 = new z19(eVar2, 8, false);
                        z19Var5.B0();
                        eVar2.showDialog(z19Var5);
                        break;
                    case 5:
                        z19 z19Var6 = new z19(eVar2, 3, false);
                        z19Var6.B0();
                        eVar2.showDialog(z19Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        z19 z19Var7 = new z19(eVar2, 4, false);
                        z19Var7.B0();
                        eVar2.showDialog(z19Var7);
                        break;
                    case 8:
                        z19 z19Var8 = new z19(eVar2, 5, false);
                        z19Var8.B0();
                        eVar2.showDialog(z19Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        z19 z19Var9 = new z19(eVar2, 9, false);
                        z19Var9.B0();
                        eVar2.showDialog(z19Var9);
                        break;
                    case 11:
                        z19 z19Var10 = new z19(eVar2, 6, false);
                        z19Var10.B0();
                        eVar2.showDialog(z19Var10);
                        break;
                    case 12:
                        z19 z19Var11 = new z19(eVar2, 7, false);
                        z19Var11.B0();
                        eVar2.showDialog(z19Var11);
                        break;
                    case 13:
                        z19 z19Var12 = new z19(eVar2, 10, false);
                        z19Var12.B0();
                        eVar2.showDialog(z19Var12);
                        break;
                    case 14:
                        z19 z19Var13 = new z19(eVar2, 12, false);
                        z19Var13.B0();
                        eVar2.showDialog(z19Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new wl6());
                        break;
                    case 16:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.h0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new iu(0));
                        break;
                    case 18:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(3);
                        wl6Var2.h0(1);
                        break;
                    case 19:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.i0(3);
                        wl6Var3.h0(2);
                        break;
                    case 20:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.i0(28700);
                        wl6Var5.h0(16388);
                        break;
                    case 23:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        wl6Var6.i0(28700);
                        wl6Var6.h0(8200);
                        break;
                    case 24:
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(28700);
                        wl6Var7.h0(4112);
                        break;
                    case 25:
                        wl6 wl6Var8 = new wl6();
                        eVar2.presentFragment(wl6Var8);
                        wl6Var8.h0(360928);
                        break;
                    case 26:
                        wl6 wl6Var9 = new wl6();
                        eVar2.presentFragment(wl6Var9);
                        wl6Var9.i0(360928);
                        wl6Var9.h0(32);
                        break;
                    case 27:
                        wl6 wl6Var10 = new wl6();
                        eVar2.presentFragment(wl6Var10);
                        wl6Var10.i0(360928);
                        wl6Var10.h0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new iu(1));
                        break;
                    default:
                        wl6 wl6Var11 = new wl6();
                        eVar2.presentFragment(wl6Var11);
                        wl6Var11.i0(360928);
                        wl6Var11.h0(128);
                        break;
                }
            }
        });
        final byte b106 = 24;
        p99 p99Var141 = new p99(907, xo6.L0(2131748500), null, xo6.L0(2131746629), xo6.L0(2131748491), R.drawable.msg2_battery, new Runnable() { // from class: k99
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b106;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        z19 z19Var = new z19(eVar2, 0, false);
                        z19Var.B0();
                        eVar2.showDialog(z19Var);
                        break;
                    case 1:
                        z19 z19Var2 = new z19(eVar2, 11, false);
                        z19Var2.B0();
                        eVar2.showDialog(z19Var2);
                        break;
                    case 2:
                        z19 z19Var3 = new z19(eVar2, 1, false);
                        z19Var3.B0();
                        eVar2.showDialog(z19Var3);
                        break;
                    case 3:
                        z19 z19Var4 = new z19(eVar2, 2, false);
                        z19Var4.B0();
                        eVar2.showDialog(z19Var4);
                        break;
                    case 4:
                        z19 z19Var5 = new z19(eVar2, 8, false);
                        z19Var5.B0();
                        eVar2.showDialog(z19Var5);
                        break;
                    case 5:
                        z19 z19Var6 = new z19(eVar2, 3, false);
                        z19Var6.B0();
                        eVar2.showDialog(z19Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        z19 z19Var7 = new z19(eVar2, 4, false);
                        z19Var7.B0();
                        eVar2.showDialog(z19Var7);
                        break;
                    case 8:
                        z19 z19Var8 = new z19(eVar2, 5, false);
                        z19Var8.B0();
                        eVar2.showDialog(z19Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        z19 z19Var9 = new z19(eVar2, 9, false);
                        z19Var9.B0();
                        eVar2.showDialog(z19Var9);
                        break;
                    case 11:
                        z19 z19Var10 = new z19(eVar2, 6, false);
                        z19Var10.B0();
                        eVar2.showDialog(z19Var10);
                        break;
                    case 12:
                        z19 z19Var11 = new z19(eVar2, 7, false);
                        z19Var11.B0();
                        eVar2.showDialog(z19Var11);
                        break;
                    case 13:
                        z19 z19Var12 = new z19(eVar2, 10, false);
                        z19Var12.B0();
                        eVar2.showDialog(z19Var12);
                        break;
                    case 14:
                        z19 z19Var13 = new z19(eVar2, 12, false);
                        z19Var13.B0();
                        eVar2.showDialog(z19Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new wl6());
                        break;
                    case 16:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.h0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new iu(0));
                        break;
                    case 18:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(3);
                        wl6Var2.h0(1);
                        break;
                    case 19:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.i0(3);
                        wl6Var3.h0(2);
                        break;
                    case 20:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.i0(28700);
                        wl6Var5.h0(16388);
                        break;
                    case 23:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        wl6Var6.i0(28700);
                        wl6Var6.h0(8200);
                        break;
                    case 24:
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(28700);
                        wl6Var7.h0(4112);
                        break;
                    case 25:
                        wl6 wl6Var8 = new wl6();
                        eVar2.presentFragment(wl6Var8);
                        wl6Var8.h0(360928);
                        break;
                    case 26:
                        wl6 wl6Var9 = new wl6();
                        eVar2.presentFragment(wl6Var9);
                        wl6Var9.i0(360928);
                        wl6Var9.h0(32);
                        break;
                    case 27:
                        wl6 wl6Var10 = new wl6();
                        eVar2.presentFragment(wl6Var10);
                        wl6Var10.i0(360928);
                        wl6Var10.h0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new iu(1));
                        break;
                    default:
                        wl6 wl6Var11 = new wl6();
                        eVar2.presentFragment(wl6Var11);
                        wl6Var11.i0(360928);
                        wl6Var11.h0(128);
                        break;
                }
            }
        });
        final byte b107 = 25;
        p99 p99Var142 = new p99(908, xo6.L0(2131748492), xo6.L0(2131746629), R.drawable.msg2_battery, new Runnable() { // from class: k99
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b107;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        z19 z19Var = new z19(eVar2, 0, false);
                        z19Var.B0();
                        eVar2.showDialog(z19Var);
                        break;
                    case 1:
                        z19 z19Var2 = new z19(eVar2, 11, false);
                        z19Var2.B0();
                        eVar2.showDialog(z19Var2);
                        break;
                    case 2:
                        z19 z19Var3 = new z19(eVar2, 1, false);
                        z19Var3.B0();
                        eVar2.showDialog(z19Var3);
                        break;
                    case 3:
                        z19 z19Var4 = new z19(eVar2, 2, false);
                        z19Var4.B0();
                        eVar2.showDialog(z19Var4);
                        break;
                    case 4:
                        z19 z19Var5 = new z19(eVar2, 8, false);
                        z19Var5.B0();
                        eVar2.showDialog(z19Var5);
                        break;
                    case 5:
                        z19 z19Var6 = new z19(eVar2, 3, false);
                        z19Var6.B0();
                        eVar2.showDialog(z19Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        z19 z19Var7 = new z19(eVar2, 4, false);
                        z19Var7.B0();
                        eVar2.showDialog(z19Var7);
                        break;
                    case 8:
                        z19 z19Var8 = new z19(eVar2, 5, false);
                        z19Var8.B0();
                        eVar2.showDialog(z19Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        z19 z19Var9 = new z19(eVar2, 9, false);
                        z19Var9.B0();
                        eVar2.showDialog(z19Var9);
                        break;
                    case 11:
                        z19 z19Var10 = new z19(eVar2, 6, false);
                        z19Var10.B0();
                        eVar2.showDialog(z19Var10);
                        break;
                    case 12:
                        z19 z19Var11 = new z19(eVar2, 7, false);
                        z19Var11.B0();
                        eVar2.showDialog(z19Var11);
                        break;
                    case 13:
                        z19 z19Var12 = new z19(eVar2, 10, false);
                        z19Var12.B0();
                        eVar2.showDialog(z19Var12);
                        break;
                    case 14:
                        z19 z19Var13 = new z19(eVar2, 12, false);
                        z19Var13.B0();
                        eVar2.showDialog(z19Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new wl6());
                        break;
                    case 16:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.h0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new iu(0));
                        break;
                    case 18:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(3);
                        wl6Var2.h0(1);
                        break;
                    case 19:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.i0(3);
                        wl6Var3.h0(2);
                        break;
                    case 20:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.i0(28700);
                        wl6Var5.h0(16388);
                        break;
                    case 23:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        wl6Var6.i0(28700);
                        wl6Var6.h0(8200);
                        break;
                    case 24:
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(28700);
                        wl6Var7.h0(4112);
                        break;
                    case 25:
                        wl6 wl6Var8 = new wl6();
                        eVar2.presentFragment(wl6Var8);
                        wl6Var8.h0(360928);
                        break;
                    case 26:
                        wl6 wl6Var9 = new wl6();
                        eVar2.presentFragment(wl6Var9);
                        wl6Var9.i0(360928);
                        wl6Var9.h0(32);
                        break;
                    case 27:
                        wl6 wl6Var10 = new wl6();
                        eVar2.presentFragment(wl6Var10);
                        wl6Var10.i0(360928);
                        wl6Var10.h0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new iu(1));
                        break;
                    default:
                        wl6 wl6Var11 = new wl6();
                        eVar2.presentFragment(wl6Var11);
                        wl6Var11.i0(360928);
                        wl6Var11.h0(128);
                        break;
                }
            }
        });
        p99Var142.h = "tg://settings/power-saving/effects";
        final byte b108 = 26;
        p99 p99Var143 = new p99(909, xo6.L0(2131748495), null, xo6.L0(2131746629), xo6.L0(2131748492), R.drawable.msg2_battery, new Runnable() { // from class: k99
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b108;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        z19 z19Var = new z19(eVar2, 0, false);
                        z19Var.B0();
                        eVar2.showDialog(z19Var);
                        break;
                    case 1:
                        z19 z19Var2 = new z19(eVar2, 11, false);
                        z19Var2.B0();
                        eVar2.showDialog(z19Var2);
                        break;
                    case 2:
                        z19 z19Var3 = new z19(eVar2, 1, false);
                        z19Var3.B0();
                        eVar2.showDialog(z19Var3);
                        break;
                    case 3:
                        z19 z19Var4 = new z19(eVar2, 2, false);
                        z19Var4.B0();
                        eVar2.showDialog(z19Var4);
                        break;
                    case 4:
                        z19 z19Var5 = new z19(eVar2, 8, false);
                        z19Var5.B0();
                        eVar2.showDialog(z19Var5);
                        break;
                    case 5:
                        z19 z19Var6 = new z19(eVar2, 3, false);
                        z19Var6.B0();
                        eVar2.showDialog(z19Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        z19 z19Var7 = new z19(eVar2, 4, false);
                        z19Var7.B0();
                        eVar2.showDialog(z19Var7);
                        break;
                    case 8:
                        z19 z19Var8 = new z19(eVar2, 5, false);
                        z19Var8.B0();
                        eVar2.showDialog(z19Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        z19 z19Var9 = new z19(eVar2, 9, false);
                        z19Var9.B0();
                        eVar2.showDialog(z19Var9);
                        break;
                    case 11:
                        z19 z19Var10 = new z19(eVar2, 6, false);
                        z19Var10.B0();
                        eVar2.showDialog(z19Var10);
                        break;
                    case 12:
                        z19 z19Var11 = new z19(eVar2, 7, false);
                        z19Var11.B0();
                        eVar2.showDialog(z19Var11);
                        break;
                    case 13:
                        z19 z19Var12 = new z19(eVar2, 10, false);
                        z19Var12.B0();
                        eVar2.showDialog(z19Var12);
                        break;
                    case 14:
                        z19 z19Var13 = new z19(eVar2, 12, false);
                        z19Var13.B0();
                        eVar2.showDialog(z19Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new wl6());
                        break;
                    case 16:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.h0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new iu(0));
                        break;
                    case 18:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(3);
                        wl6Var2.h0(1);
                        break;
                    case 19:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.i0(3);
                        wl6Var3.h0(2);
                        break;
                    case 20:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.i0(28700);
                        wl6Var5.h0(16388);
                        break;
                    case 23:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        wl6Var6.i0(28700);
                        wl6Var6.h0(8200);
                        break;
                    case 24:
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(28700);
                        wl6Var7.h0(4112);
                        break;
                    case 25:
                        wl6 wl6Var8 = new wl6();
                        eVar2.presentFragment(wl6Var8);
                        wl6Var8.h0(360928);
                        break;
                    case 26:
                        wl6 wl6Var9 = new wl6();
                        eVar2.presentFragment(wl6Var9);
                        wl6Var9.i0(360928);
                        wl6Var9.h0(32);
                        break;
                    case 27:
                        wl6 wl6Var10 = new wl6();
                        eVar2.presentFragment(wl6Var10);
                        wl6Var10.i0(360928);
                        wl6Var10.h0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new iu(1));
                        break;
                    default:
                        wl6 wl6Var11 = new wl6();
                        eVar2.presentFragment(wl6Var11);
                        wl6Var11.i0(360928);
                        wl6Var11.h0(128);
                        break;
                }
            }
        });
        p99Var143.h = "tg://settings/power-saving/background";
        final byte b109 = 27;
        p99 p99Var144 = new p99(910, xo6.L0(2131748483), null, xo6.L0(2131746629), xo6.L0(2131748492), R.drawable.msg2_battery, new Runnable() { // from class: k99
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b109;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        z19 z19Var = new z19(eVar2, 0, false);
                        z19Var.B0();
                        eVar2.showDialog(z19Var);
                        break;
                    case 1:
                        z19 z19Var2 = new z19(eVar2, 11, false);
                        z19Var2.B0();
                        eVar2.showDialog(z19Var2);
                        break;
                    case 2:
                        z19 z19Var3 = new z19(eVar2, 1, false);
                        z19Var3.B0();
                        eVar2.showDialog(z19Var3);
                        break;
                    case 3:
                        z19 z19Var4 = new z19(eVar2, 2, false);
                        z19Var4.B0();
                        eVar2.showDialog(z19Var4);
                        break;
                    case 4:
                        z19 z19Var5 = new z19(eVar2, 8, false);
                        z19Var5.B0();
                        eVar2.showDialog(z19Var5);
                        break;
                    case 5:
                        z19 z19Var6 = new z19(eVar2, 3, false);
                        z19Var6.B0();
                        eVar2.showDialog(z19Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        z19 z19Var7 = new z19(eVar2, 4, false);
                        z19Var7.B0();
                        eVar2.showDialog(z19Var7);
                        break;
                    case 8:
                        z19 z19Var8 = new z19(eVar2, 5, false);
                        z19Var8.B0();
                        eVar2.showDialog(z19Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        z19 z19Var9 = new z19(eVar2, 9, false);
                        z19Var9.B0();
                        eVar2.showDialog(z19Var9);
                        break;
                    case 11:
                        z19 z19Var10 = new z19(eVar2, 6, false);
                        z19Var10.B0();
                        eVar2.showDialog(z19Var10);
                        break;
                    case 12:
                        z19 z19Var11 = new z19(eVar2, 7, false);
                        z19Var11.B0();
                        eVar2.showDialog(z19Var11);
                        break;
                    case 13:
                        z19 z19Var12 = new z19(eVar2, 10, false);
                        z19Var12.B0();
                        eVar2.showDialog(z19Var12);
                        break;
                    case 14:
                        z19 z19Var13 = new z19(eVar2, 12, false);
                        z19Var13.B0();
                        eVar2.showDialog(z19Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new wl6());
                        break;
                    case 16:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.h0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new iu(0));
                        break;
                    case 18:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(3);
                        wl6Var2.h0(1);
                        break;
                    case 19:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.i0(3);
                        wl6Var3.h0(2);
                        break;
                    case 20:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.i0(28700);
                        wl6Var5.h0(16388);
                        break;
                    case 23:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        wl6Var6.i0(28700);
                        wl6Var6.h0(8200);
                        break;
                    case 24:
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(28700);
                        wl6Var7.h0(4112);
                        break;
                    case 25:
                        wl6 wl6Var8 = new wl6();
                        eVar2.presentFragment(wl6Var8);
                        wl6Var8.h0(360928);
                        break;
                    case 26:
                        wl6 wl6Var9 = new wl6();
                        eVar2.presentFragment(wl6Var9);
                        wl6Var9.i0(360928);
                        wl6Var9.h0(32);
                        break;
                    case 27:
                        wl6 wl6Var10 = new wl6();
                        eVar2.presentFragment(wl6Var10);
                        wl6Var10.i0(360928);
                        wl6Var10.h0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new iu(1));
                        break;
                    default:
                        wl6 wl6Var11 = new wl6();
                        eVar2.presentFragment(wl6Var11);
                        wl6Var11.i0(360928);
                        wl6Var11.h0(128);
                        break;
                }
            }
        });
        final byte b110 = 29;
        p99 p99Var145 = new p99(911, xo6.L0(2131748487), null, xo6.L0(2131746629), xo6.L0(2131748492), R.drawable.msg2_battery, new Runnable() { // from class: k99
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b110;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        z19 z19Var = new z19(eVar2, 0, false);
                        z19Var.B0();
                        eVar2.showDialog(z19Var);
                        break;
                    case 1:
                        z19 z19Var2 = new z19(eVar2, 11, false);
                        z19Var2.B0();
                        eVar2.showDialog(z19Var2);
                        break;
                    case 2:
                        z19 z19Var3 = new z19(eVar2, 1, false);
                        z19Var3.B0();
                        eVar2.showDialog(z19Var3);
                        break;
                    case 3:
                        z19 z19Var4 = new z19(eVar2, 2, false);
                        z19Var4.B0();
                        eVar2.showDialog(z19Var4);
                        break;
                    case 4:
                        z19 z19Var5 = new z19(eVar2, 8, false);
                        z19Var5.B0();
                        eVar2.showDialog(z19Var5);
                        break;
                    case 5:
                        z19 z19Var6 = new z19(eVar2, 3, false);
                        z19Var6.B0();
                        eVar2.showDialog(z19Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        z19 z19Var7 = new z19(eVar2, 4, false);
                        z19Var7.B0();
                        eVar2.showDialog(z19Var7);
                        break;
                    case 8:
                        z19 z19Var8 = new z19(eVar2, 5, false);
                        z19Var8.B0();
                        eVar2.showDialog(z19Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        z19 z19Var9 = new z19(eVar2, 9, false);
                        z19Var9.B0();
                        eVar2.showDialog(z19Var9);
                        break;
                    case 11:
                        z19 z19Var10 = new z19(eVar2, 6, false);
                        z19Var10.B0();
                        eVar2.showDialog(z19Var10);
                        break;
                    case 12:
                        z19 z19Var11 = new z19(eVar2, 7, false);
                        z19Var11.B0();
                        eVar2.showDialog(z19Var11);
                        break;
                    case 13:
                        z19 z19Var12 = new z19(eVar2, 10, false);
                        z19Var12.B0();
                        eVar2.showDialog(z19Var12);
                        break;
                    case 14:
                        z19 z19Var13 = new z19(eVar2, 12, false);
                        z19Var13.B0();
                        eVar2.showDialog(z19Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new wl6());
                        break;
                    case 16:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.h0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new iu(0));
                        break;
                    case 18:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(3);
                        wl6Var2.h0(1);
                        break;
                    case 19:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.i0(3);
                        wl6Var3.h0(2);
                        break;
                    case 20:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.i0(28700);
                        wl6Var5.h0(16388);
                        break;
                    case 23:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        wl6Var6.i0(28700);
                        wl6Var6.h0(8200);
                        break;
                    case 24:
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(28700);
                        wl6Var7.h0(4112);
                        break;
                    case 25:
                        wl6 wl6Var8 = new wl6();
                        eVar2.presentFragment(wl6Var8);
                        wl6Var8.h0(360928);
                        break;
                    case 26:
                        wl6 wl6Var9 = new wl6();
                        eVar2.presentFragment(wl6Var9);
                        wl6Var9.i0(360928);
                        wl6Var9.h0(32);
                        break;
                    case 27:
                        wl6 wl6Var10 = new wl6();
                        eVar2.presentFragment(wl6Var10);
                        wl6Var10.i0(360928);
                        wl6Var10.h0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new iu(1));
                        break;
                    default:
                        wl6 wl6Var11 = new wl6();
                        eVar2.presentFragment(wl6Var11);
                        wl6Var11.i0(360928);
                        wl6Var11.h0(128);
                        break;
                }
            }
        });
        if (yxa.e()) {
            final byte b111 = 0;
            p99Var22 = new p99(j38.w5, xo6.L0(2131748494), null, xo6.L0(2131746629), xo6.L0(2131748492), R.drawable.msg2_battery, new Runnable() { // from class: l99
                @Override // java.lang.Runnable
                public final void run() {
                    byte b422 = b111;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b422) {
                        case 0:
                            wl6 wl6Var = new wl6();
                            eVar2.presentFragment(wl6Var);
                            wl6Var.i0(360928);
                            wl6Var.h0(256);
                            break;
                        case 1:
                            wl6 wl6Var2 = new wl6();
                            eVar2.presentFragment(wl6Var2);
                            wl6Var2.i0(360928);
                            wl6Var2.h0(32768);
                            break;
                        case 2:
                            wl6 wl6Var3 = new wl6();
                            eVar2.presentFragment(wl6Var3);
                            wl6Var3.h0(512);
                            break;
                        case 3:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 4:
                            wl6 wl6Var4 = new wl6();
                            eVar2.presentFragment(wl6Var4);
                            wl6Var4.h0(1024);
                            break;
                        case 5:
                            wl6 wl6Var5 = new wl6();
                            eVar2.presentFragment(wl6Var5);
                            wl6Var5.h0(2048);
                            break;
                        case 6:
                            wl6 wl6Var6 = new wl6();
                            eVar2.presentFragment(wl6Var6);
                            while (true) {
                                ArrayList arrayList = wl6Var6.s;
                                if (i >= arrayList.size()) {
                                    break;
                                } else if (((ql6) arrayList.get(i)).f) {
                                    wl6Var6.b.k1(new ri(wl6Var6, i, (byte) 11));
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
                            eVar2.showDialog(el.R(eVar2, null));
                            break;
                        case 12:
                            m31.u(eVar2.getParentActivity(), xo6.M0(2131743686, null));
                            break;
                        case 13:
                            m31.u(eVar2.getParentActivity(), xo6.M0(2131746344, null));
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
                            wl6 wl6Var7 = new wl6();
                            eVar2.presentFragment(wl6Var7);
                            wl6Var7.i0(3);
                            wl6Var7.h0(2);
                            break;
                        case 20:
                            eVar2.presentFragment(new x8(3));
                            break;
                        case 21:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            break;
                        case 22:
                            z49 z49Var = new z49();
                            z49Var.getMessagesController().G0(true);
                            eVar2.presentFragment(z49Var);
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
            p99Var22 = null;
        }
        final byte b112 = 1;
        p99 p99Var146 = new p99(912, xo6.L0(2131748488), null, xo6.L0(2131746629), xo6.L0(2131748492), R.drawable.msg2_battery, new Runnable() { // from class: l99
            @Override // java.lang.Runnable
            public final void run() {
                byte b422 = b112;
                int i = 0;
                e eVar2 = eVar;
                switch (b422) {
                    case 0:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.i0(360928);
                        wl6Var.h0(256);
                        break;
                    case 1:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(360928);
                        wl6Var2.h0(32768);
                        break;
                    case 2:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.h0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(1024);
                        break;
                    case 5:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.h0(2048);
                        break;
                    case 6:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        while (true) {
                            ArrayList arrayList = wl6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ql6) arrayList.get(i)).f) {
                                wl6Var6.b.k1(new ri(wl6Var6, i, (byte) 11));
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
                        eVar2.showDialog(el.R(eVar2, null));
                        break;
                    case 12:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131743686, null));
                        break;
                    case 13:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131746344, null));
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
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(3);
                        wl6Var7.h0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        z49 z49Var = new z49();
                        z49Var.getMessagesController().G0(true);
                        eVar2.presentFragment(z49Var);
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
        p99 p99Var147 = new p99(913, xo6.L0(2131748493), xo6.L0(2131746629), R.drawable.msg2_battery, new Runnable() { // from class: l99
            @Override // java.lang.Runnable
            public final void run() {
                byte b422 = b113;
                int i = 0;
                e eVar2 = eVar;
                switch (b422) {
                    case 0:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.i0(360928);
                        wl6Var.h0(256);
                        break;
                    case 1:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(360928);
                        wl6Var2.h0(32768);
                        break;
                    case 2:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.h0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(1024);
                        break;
                    case 5:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.h0(2048);
                        break;
                    case 6:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        while (true) {
                            ArrayList arrayList = wl6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ql6) arrayList.get(i)).f) {
                                wl6Var6.b.k1(new ri(wl6Var6, i, (byte) 11));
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
                        eVar2.showDialog(el.R(eVar2, null));
                        break;
                    case 12:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131743686, null));
                        break;
                    case 13:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131746344, null));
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
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(3);
                        wl6Var7.h0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        z49 z49Var = new z49();
                        z49Var.getMessagesController().G0(true);
                        eVar2.presentFragment(z49Var);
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
        p99Var147.h = "tg://settings/power-saving/call-animations";
        final byte b114 = 4;
        p99 p99Var148 = new p99(j38.r3, xo6.L0(2131748496), xo6.L0(2131746629), R.drawable.msg2_battery, new Runnable() { // from class: l99
            @Override // java.lang.Runnable
            public final void run() {
                byte b422 = b114;
                int i = 0;
                e eVar2 = eVar;
                switch (b422) {
                    case 0:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.i0(360928);
                        wl6Var.h0(256);
                        break;
                    case 1:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(360928);
                        wl6Var2.h0(32768);
                        break;
                    case 2:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.h0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(1024);
                        break;
                    case 5:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.h0(2048);
                        break;
                    case 6:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        while (true) {
                            ArrayList arrayList = wl6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ql6) arrayList.get(i)).f) {
                                wl6Var6.b.k1(new ri(wl6Var6, i, (byte) 11));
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
                        eVar2.showDialog(el.R(eVar2, null));
                        break;
                    case 12:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131743686, null));
                        break;
                    case 13:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131746344, null));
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
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(3);
                        wl6Var7.h0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        z49 z49Var = new z49();
                        z49Var.getMessagesController().G0(true);
                        eVar2.presentFragment(z49Var);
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
        p99Var148.h = "tg://settings/power-saving/videos";
        final byte b115 = 5;
        p99 p99Var149 = new p99(j38.q3, xo6.L0(2131748499), xo6.L0(2131746629), R.drawable.msg2_battery, new Runnable() { // from class: l99
            @Override // java.lang.Runnable
            public final void run() {
                byte b422 = b115;
                int i = 0;
                e eVar2 = eVar;
                switch (b422) {
                    case 0:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.i0(360928);
                        wl6Var.h0(256);
                        break;
                    case 1:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(360928);
                        wl6Var2.h0(32768);
                        break;
                    case 2:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.h0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(1024);
                        break;
                    case 5:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.h0(2048);
                        break;
                    case 6:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        while (true) {
                            ArrayList arrayList = wl6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ql6) arrayList.get(i)).f) {
                                wl6Var6.b.k1(new ri(wl6Var6, i, (byte) 11));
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
                        eVar2.showDialog(el.R(eVar2, null));
                        break;
                    case 12:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131743686, null));
                        break;
                    case 13:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131746344, null));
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
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(3);
                        wl6Var7.h0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        z49 z49Var = new z49();
                        z49Var.getMessagesController().G0(true);
                        eVar2.presentFragment(z49Var);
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
        p99Var149.h = "tg://settings/power-saving/gifs";
        final byte b116 = 6;
        p99 p99Var150 = new p99(914, xo6.L0(2131748482), xo6.L0(2131746629), R.drawable.msg2_battery, new Runnable() { // from class: l99
            @Override // java.lang.Runnable
            public final void run() {
                byte b422 = b116;
                int i = 0;
                e eVar2 = eVar;
                switch (b422) {
                    case 0:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.i0(360928);
                        wl6Var.h0(256);
                        break;
                    case 1:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(360928);
                        wl6Var2.h0(32768);
                        break;
                    case 2:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.h0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(1024);
                        break;
                    case 5:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.h0(2048);
                        break;
                    case 6:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        while (true) {
                            ArrayList arrayList = wl6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ql6) arrayList.get(i)).f) {
                                wl6Var6.b.k1(new ri(wl6Var6, i, (byte) 11));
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
                        eVar2.showDialog(el.R(eVar2, null));
                        break;
                    case 12:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131743686, null));
                        break;
                    case 13:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131746344, null));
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
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(3);
                        wl6Var7.h0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        z49 z49Var = new z49();
                        z49Var.getMessagesController().G0(true);
                        eVar2.presentFragment(z49Var);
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
        p99Var150.h = "tg://settings/power-saving/transitions";
        final byte b117 = 7;
        p99 p99Var151 = new p99(400, xo6.L0(2131748693), R.drawable.msg2_language, new Runnable() { // from class: l99
            @Override // java.lang.Runnable
            public final void run() {
                byte b422 = b117;
                int i = 0;
                e eVar2 = eVar;
                switch (b422) {
                    case 0:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.i0(360928);
                        wl6Var.h0(256);
                        break;
                    case 1:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(360928);
                        wl6Var2.h0(32768);
                        break;
                    case 2:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.h0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(1024);
                        break;
                    case 5:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.h0(2048);
                        break;
                    case 6:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        while (true) {
                            ArrayList arrayList = wl6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ql6) arrayList.get(i)).f) {
                                wl6Var6.b.k1(new ri(wl6Var6, i, (byte) 11));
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
                        eVar2.showDialog(el.R(eVar2, null));
                        break;
                    case 12:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131743686, null));
                        break;
                    case 13:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131746344, null));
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
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(3);
                        wl6Var7.h0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        z49 z49Var = new z49();
                        z49Var.getMessagesController().G0(true);
                        eVar2.presentFragment(z49Var);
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
        p99Var151.h = "tg://settings/language";
        final byte b118 = 8;
        p99 p99Var152 = new p99(405, xo6.L0(2131744880), xo6.L0(2131748693), R.drawable.msg2_language, new Runnable() { // from class: l99
            @Override // java.lang.Runnable
            public final void run() {
                byte b422 = b118;
                int i = 0;
                e eVar2 = eVar;
                switch (b422) {
                    case 0:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.i0(360928);
                        wl6Var.h0(256);
                        break;
                    case 1:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(360928);
                        wl6Var2.h0(32768);
                        break;
                    case 2:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.h0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(1024);
                        break;
                    case 5:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.h0(2048);
                        break;
                    case 6:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        while (true) {
                            ArrayList arrayList = wl6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ql6) arrayList.get(i)).f) {
                                wl6Var6.b.k1(new ri(wl6Var6, i, (byte) 11));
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
                        eVar2.showDialog(el.R(eVar2, null));
                        break;
                    case 12:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131743686, null));
                        break;
                    case 13:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131746344, null));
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
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(3);
                        wl6Var7.h0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        z49 z49Var = new z49();
                        z49Var.getMessagesController().G0(true);
                        eVar2.presentFragment(z49Var);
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
        p99Var152.h = "tg://settings/language/show-button";
        if (pq7.v1(currentAccount).o4.s()) {
            final byte b119 = 10;
            p99 p99Var153 = new p99(406, xo6.L0(2131751281), xo6.L0(2131748693), R.drawable.msg2_language, new Runnable() { // from class: l99
                @Override // java.lang.Runnable
                public final void run() {
                    byte b422 = b119;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b422) {
                        case 0:
                            wl6 wl6Var = new wl6();
                            eVar2.presentFragment(wl6Var);
                            wl6Var.i0(360928);
                            wl6Var.h0(256);
                            break;
                        case 1:
                            wl6 wl6Var2 = new wl6();
                            eVar2.presentFragment(wl6Var2);
                            wl6Var2.i0(360928);
                            wl6Var2.h0(32768);
                            break;
                        case 2:
                            wl6 wl6Var3 = new wl6();
                            eVar2.presentFragment(wl6Var3);
                            wl6Var3.h0(512);
                            break;
                        case 3:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 4:
                            wl6 wl6Var4 = new wl6();
                            eVar2.presentFragment(wl6Var4);
                            wl6Var4.h0(1024);
                            break;
                        case 5:
                            wl6 wl6Var5 = new wl6();
                            eVar2.presentFragment(wl6Var5);
                            wl6Var5.h0(2048);
                            break;
                        case 6:
                            wl6 wl6Var6 = new wl6();
                            eVar2.presentFragment(wl6Var6);
                            while (true) {
                                ArrayList arrayList = wl6Var6.s;
                                if (i >= arrayList.size()) {
                                    break;
                                } else if (((ql6) arrayList.get(i)).f) {
                                    wl6Var6.b.k1(new ri(wl6Var6, i, (byte) 11));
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
                            eVar2.showDialog(el.R(eVar2, null));
                            break;
                        case 12:
                            m31.u(eVar2.getParentActivity(), xo6.M0(2131743686, null));
                            break;
                        case 13:
                            m31.u(eVar2.getParentActivity(), xo6.M0(2131746344, null));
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
                            wl6 wl6Var7 = new wl6();
                            eVar2.presentFragment(wl6Var7);
                            wl6Var7.i0(3);
                            wl6Var7.h0(2);
                            break;
                        case 20:
                            eVar2.presentFragment(new x8(3));
                            break;
                        case 21:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            break;
                        case 22:
                            z49 z49Var = new z49();
                            z49Var.getMessagesController().G0(true);
                            eVar2.presentFragment(z49Var);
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
            p99Var153.h = "tg://settings/language/do-not-translate";
            p99Var43 = p99Var153;
        }
        final byte b120 = 11;
        p99 p99Var154 = new p99(402, xo6.L0(2131753939), xo6.L0(2131745032), R.drawable.msg2_help, new Runnable() { // from class: l99
            @Override // java.lang.Runnable
            public final void run() {
                byte b422 = b120;
                int i = 0;
                e eVar2 = eVar;
                switch (b422) {
                    case 0:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.i0(360928);
                        wl6Var.h0(256);
                        break;
                    case 1:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(360928);
                        wl6Var2.h0(32768);
                        break;
                    case 2:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.h0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(1024);
                        break;
                    case 5:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.h0(2048);
                        break;
                    case 6:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        while (true) {
                            ArrayList arrayList = wl6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ql6) arrayList.get(i)).f) {
                                wl6Var6.b.k1(new ri(wl6Var6, i, (byte) 11));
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
                        eVar2.showDialog(el.R(eVar2, null));
                        break;
                    case 12:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131743686, null));
                        break;
                    case 13:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131746344, null));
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
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(3);
                        wl6Var7.h0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        z49 z49Var = new z49();
                        z49Var.getMessagesController().G0(true);
                        eVar2.presentFragment(z49Var);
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
        p99Var154.h = "tg://settings/ask-question";
        final byte b121 = 12;
        p99 p99Var155 = new p99(403, xo6.L0(2131743688), xo6.L0(2131745032), R.drawable.msg2_help, new Runnable() { // from class: l99
            @Override // java.lang.Runnable
            public final void run() {
                byte b422 = b121;
                int i = 0;
                e eVar2 = eVar;
                switch (b422) {
                    case 0:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.i0(360928);
                        wl6Var.h0(256);
                        break;
                    case 1:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(360928);
                        wl6Var2.h0(32768);
                        break;
                    case 2:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.h0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(1024);
                        break;
                    case 5:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.h0(2048);
                        break;
                    case 6:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        while (true) {
                            ArrayList arrayList = wl6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ql6) arrayList.get(i)).f) {
                                wl6Var6.b.k1(new ri(wl6Var6, i, (byte) 11));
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
                        eVar2.showDialog(el.R(eVar2, null));
                        break;
                    case 12:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131743686, null));
                        break;
                    case 13:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131746344, null));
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
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(3);
                        wl6Var7.h0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        z49 z49Var = new z49();
                        z49Var.getMessagesController().G0(true);
                        eVar2.presentFragment(z49Var);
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
        p99Var155.h = "tg://settings/faq";
        final byte b122 = 13;
        p99 p99Var156 = new p99(404, xo6.L0(2131746346), xo6.L0(2131745032), R.drawable.msg2_help, new Runnable() { // from class: l99
            @Override // java.lang.Runnable
            public final void run() {
                byte b422 = b122;
                int i = 0;
                e eVar2 = eVar;
                switch (b422) {
                    case 0:
                        wl6 wl6Var = new wl6();
                        eVar2.presentFragment(wl6Var);
                        wl6Var.i0(360928);
                        wl6Var.h0(256);
                        break;
                    case 1:
                        wl6 wl6Var2 = new wl6();
                        eVar2.presentFragment(wl6Var2);
                        wl6Var2.i0(360928);
                        wl6Var2.h0(32768);
                        break;
                    case 2:
                        wl6 wl6Var3 = new wl6();
                        eVar2.presentFragment(wl6Var3);
                        wl6Var3.h0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        wl6 wl6Var4 = new wl6();
                        eVar2.presentFragment(wl6Var4);
                        wl6Var4.h0(1024);
                        break;
                    case 5:
                        wl6 wl6Var5 = new wl6();
                        eVar2.presentFragment(wl6Var5);
                        wl6Var5.h0(2048);
                        break;
                    case 6:
                        wl6 wl6Var6 = new wl6();
                        eVar2.presentFragment(wl6Var6);
                        while (true) {
                            ArrayList arrayList = wl6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ql6) arrayList.get(i)).f) {
                                wl6Var6.b.k1(new ri(wl6Var6, i, (byte) 11));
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
                        eVar2.showDialog(el.R(eVar2, null));
                        break;
                    case 12:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131743686, null));
                        break;
                    case 13:
                        m31.u(eVar2.getParentActivity(), xo6.M0(2131746344, null));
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
                        wl6 wl6Var7 = new wl6();
                        eVar2.presentFragment(wl6Var7);
                        wl6Var7.i0(3);
                        wl6Var7.h0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        z49 z49Var = new z49();
                        z49Var.getMessagesController().G0(true);
                        eVar2.presentFragment(z49Var);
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
        p99Var156.h = "tg://settings/privacy-policy";
        return new p99[]{p99Var23, p99Var24, p99Var25, p99Var26, p99Var27, p99Var28, p99Var29, p99Var30, p99Var31, p99Var32, p99Var33, p99Var34, p99Var35, p99Var36, p99Var37, p99Var38, p99Var39, p99Var, p99Var41, p99Var42, p99Var2, p99Var44, p99Var45, p99Var46, p99Var47, p99Var48, p99Var49, p99Var50, p99Var51, p99Var52, p99Var3, p99Var4, p99Var54, p99Var55, p99Var56, p99Var57, p99Var58, p99Var59, p99Var60, p99Var61, p99Var62, p99Var63, p99Var64, p99Var65, p99Var66, p99Var67, p99Var68, p99Var69, p99Var70, p99Var71, p99Var72, p99Var73, p99Var74, p99Var75, p99Var76, p99Var77, p99Var78, p99Var79, p99Var80, p99Var81, p99Var82, p99Var83, p99Var84, p99Var85, p99Var86, p99Var87, p99Var88, p99Var89, p99Var90, p99Var91, p99Var92, p99Var93, p99Var94, p99Var95, p99Var96, p99Var97, p99Var98, p99Var99, p99Var100, p99Var101, p99Var102, p99Var103, p99Var104, p99Var105, p99Var106, p99Var107, p99Var108, p99Var109, p99Var110, p99Var111, p99Var112, p99Var113, p99Var114, p99Var115, p99Var116, p99Var117, p99Var118, p99Var119, p99Var120, p99Var121, p99Var122, p99Var6, p99Var124, p99Var7, p99Var126, p99Var8, p99Var128, p99Var129, p99Var130, p99Var131, p99Var5, p99Var9, p99Var133, p99Var10, p99Var11, p99Var12, p99Var13, p99Var14, p99Var15, p99Var16, p99Var17, p99Var18, p99Var19, p99Var20, p99Var21, p99Var134, p99Var135, p99Var136, p99Var137, p99Var138, p99Var139, p99Var140, p99Var141, p99Var142, p99Var143, p99Var144, p99Var145, p99Var22, p99Var146, p99Var147, p99Var148, p99Var149, p99Var150, p99Var151, p99Var152, p99Var43, p99Var154, p99Var155, p99Var156};
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        return vp9Var.f == 0;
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
            rl4.v(1, arrayList);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Object obj2 = arrayList.get(i);
            if (obj2 instanceof p99) {
                ((p99) obj2).g = i;
            } else if (obj2 instanceof cq7) {
                ((cq7) obj2).d = i;
            }
            linkedHashSet.add(obj2.toString());
        }
        pq7.f1().edit().putStringSet("settingsSearchRecent2", linkedHashSet).commit();
    }

    public final void H() {
        int i = this.f;
        TLRPC.WebPage webPage = pq7.v1(i).o2;
        this.I = webPage;
        if (webPage != null) {
            this.d.addAll(pq7.v1(i).n2);
        }
        if (this.I != null || this.J) {
            return;
        }
        this.J = true;
        TLMethod_messages_getWebPage tLMethod_messages_getWebPage = new TLMethod_messages_getWebPage();
        tLMethod_messages_getWebPage.url = xo6.M0(2131743686, null);
        tLMethod_messages_getWebPage.hash = 0;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_getWebPage, new uk5(this, (byte) 21));
    }

    public final void J(String str) {
        this.H = str;
        if (this.y != null) {
            Utilities.g.a(this.y);
            this.y = null;
        }
        if (!TextUtils.isEmpty(str)) {
            pv3 pv3Var = Utilities.g;
            l49 l49Var = new l49(this, str, (byte) 21);
            this.y = l49Var;
            pv3Var.c(l49Var, 300L);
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
                ((ProfileActivity) this.e).S.d.setText(xo6.M0(2131745030, null));
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
        f();
    }

    public final void K() {
        String[] strArr;
        p99 p99Var;
        HashMap hashMap = new HashMap();
        int i = 0;
        while (true) {
            p99[] p99VarArr = this.c;
            if (i >= p99VarArr.length) {
                break;
            }
            p99 p99Var2 = p99VarArr[i];
            if (p99Var2 != null) {
                hashMap.put(Integer.valueOf(p99Var2.f), this.c[i]);
            }
            i++;
        }
        Set<String> stringSet = pq7.f1().getStringSet("settingsSearchRecent2", null);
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
                        cq7 cq7Var = new cq7(readString, strArr, serializedData.readString(false));
                        cq7Var.d = readInt32;
                        arrayList.add(cq7Var);
                    } else if (readInt322 == 1 && (p99Var = (p99) hashMap.get(Integer.valueOf(serializedData.readInt32(false)))) != null && G(this.f, p99Var.f)) {
                        p99Var.g = readInt32;
                        arrayList.add(p99Var);
                    }
                } catch (Exception unused) {
                }
            }
        }
        Collections.sort(arrayList, new wv7(this, (byte) 12));
    }

    @Override // zo9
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

    @Override // zo9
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

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        int i2 = vp9Var.f;
        View view = vp9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                ((vh5) view).setText(xo6.M0(2131745035, null));
                return;
            } else {
                if (i2 == 2) {
                    ((xr5) view).setText(xo6.M0(2131745022, null));
                    return;
                }
                return;
            }
        }
        cva cvaVar = (cva) view;
        if (this.x) {
            int size = this.r.size();
            ArrayList arrayList = this.r;
            if (i >= size) {
                int l = ax2.l(1, i, arrayList);
                cvaVar.a((CharSequence) this.n.get(this.r.size() + l), ((cq7) this.s.get(l)).b, true, l < this.r.size() - 1);
                return;
            } else {
                p99 p99Var = (p99) arrayList.get(i);
                p99 p99Var2 = i > 0 ? (p99) this.r.get(i - 1) : null;
                cvaVar.b((CharSequence) this.n.get(i), p99Var.d, (p99Var2 == null || p99Var2.e != p99Var.e) ? p99Var.e : 0, i < this.r.size() - 1);
                return;
            }
        }
        ArrayList arrayList2 = this.w;
        if (!arrayList2.isEmpty()) {
            i--;
        }
        if (i >= arrayList2.size()) {
            int l2 = ax2.l(1, i, arrayList2);
            cq7 cq7Var = (cq7) this.d.get(l2);
            cvaVar.a(cq7Var.a, cq7Var.b, true, l2 < arrayList2.size() - 1);
            return;
        }
        Object obj = arrayList2.get(i);
        if (obj instanceof p99) {
            p99 p99Var3 = (p99) obj;
            cvaVar.a(p99Var3.a, p99Var3.d, false, i < arrayList2.size() - 1);
        } else if (obj instanceof cq7) {
            cq7 cq7Var2 = (cq7) obj;
            cvaVar.a(cq7Var2.a, cq7Var2.b, true, i < arrayList2.size() - 1);
        }
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        Context context = this.h;
        View xr5Var = i != 0 ? i != 1 ? new xr5(context, 16) : new vh5(context, null) : new cva(context);
        xr5Var.setLayoutParams(new hp9(-1, -2));
        return new eo9(xr5Var);
    }
}
