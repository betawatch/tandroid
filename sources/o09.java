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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public class o09 extends gf9 {
    public String E;
    public TLRPC.WebPage F;
    public boolean G;
    public n09[] c;
    public final e e;
    public final int f;
    public final Context h;
    public boolean x;
    public rz8 y;
    public final ArrayList d = new ArrayList();
    public ArrayList n = new ArrayList();
    public ArrayList r = new ArrayList();
    public ArrayList s = new ArrayList();
    public final ArrayList w = new ArrayList();

    public o09(e eVar, Context context) {
        this.e = eVar;
        this.f = eVar.getCurrentAccount();
        this.h = context;
        this.c = I(eVar);
        K();
    }

    public static boolean F(int i, int i2) {
        if (!xi7.s1(i).N3() || njc.h(i).p()) {
            return i2 == -1 || xi7.s1(i).G0.get(i2, -1) != -1;
        }
        return false;
    }

    public static boolean G(int i, int i2) {
        if (i2 < 1000 || i2 > 1009) {
            return true;
        }
        if (DictationAsr.H(i)) {
            return i2 != 1006 || DictationAsr.m();
        }
        return false;
    }

    public static n09[] I(final e eVar) {
        n09 n09Var;
        n09 n09Var2;
        n09 n09Var3;
        n09 n09Var4;
        n09 n09Var5;
        n09 n09Var6;
        n09 n09Var7;
        n09 n09Var8;
        n09 n09Var9;
        n09 n09Var10;
        n09 n09Var11;
        n09 n09Var12;
        final byte b;
        n09 n09Var13;
        n09 n09Var14;
        n09 n09Var15;
        n09 n09Var16;
        n09 n09Var17;
        n09 n09Var18;
        final byte b2;
        n09 n09Var19;
        n09 n09Var20;
        n09 n09Var21;
        final int currentAccount = eVar.getCurrentAccount();
        final byte b3 = 1;
        n09 n09Var22 = new n09(500, kh6.L0(2131751222), 0, new rz8(eVar, eVar.getResourceProvider(), b3));
        final byte b4 = 19;
        n09 n09Var23 = new n09(501, kh6.L0(2131752511), 0, new Runnable() { // from class: j09
            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b4;
                int i = 0;
                e eVar2 = eVar;
                switch (b5) {
                    case 0:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.b0(360928);
                        je6Var.a0(32768);
                        break;
                    case 1:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.a0(1024);
                        break;
                    case 4:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(2048);
                        break;
                    case 5:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        while (true) {
                            ArrayList arrayList = je6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((de6) arrayList.get(i)).f) {
                                je6Var5.b.j1(new qh(je6Var5, i, (byte) 11));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        break;
                    case 11:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131743826, null));
                        break;
                    case 12:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131746449, null));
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
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(3);
                        je6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        xv8 xv8Var = new xv8();
                        xv8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(xv8Var);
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
        n09Var23.h = "tg://settings/edit/change-number";
        n09 n09Var24 = new n09(502, kh6.L0(2131754461), 0, new Runnable() { // from class: l09
            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b3;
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
                        eVar2.presentFragment(new i81());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new i81());
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new jb3());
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
                    } else if (njc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new nn6(i));
                }
            }
        });
        n09Var24.h = "tg://settings/edit/add-account";
        final byte b5 = 12;
        n09 n09Var25 = new n09(1, kh6.L0(2131747588), R.drawable.msg_notifications, new Runnable() { // from class: l09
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
                        eVar2.presentFragment(new i81());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new i81());
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new jb3());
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
                    } else if (njc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new nn6(i));
                }
            }
        });
        n09Var25.h = "tg://settings/notifications";
        final byte b6 = 24;
        n09 n09Var26 = new n09(2, kh6.L0(2131747544), kh6.L0(2131747588), R.drawable.msg_notifications, new Runnable() { // from class: l09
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
                        eVar2.presentFragment(new i81());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new i81());
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new jb3());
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
                    } else if (njc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new nn6(i));
                }
            }
        });
        n09Var26.h = "tg://settings/notifications/private-chats";
        n09 n09Var27 = new n09(3, kh6.L0(2131747573), kh6.L0(2131747588), R.drawable.msg_notifications, new jx1(eVar, (byte) 10));
        n09Var27.h = "tg://settings/notifications/groups";
        n09 n09Var28 = new n09(4, kh6.L0(2131747587), kh6.L0(2131747588), R.drawable.msg_notifications, new jx1(eVar, (byte) 22));
        n09Var28.h = "tg://settings/notifications/channels";
        final byte b7 = 4;
        n09 n09Var29 = new n09(5, kh6.L0(2131742864), "callsSectionRow", kh6.L0(2131747588), R.drawable.msg_notifications, new Runnable() { // from class: h09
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
                        op9.o(0, eVar2);
                        break;
                    case 2:
                        op9.o(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 14:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 15:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        fxa fxaVar = new fxa();
                        fxaVar.s = (byte) 6;
                        fxaVar.g0();
                        eVar2.presentFragment(fxaVar);
                        break;
                    case 18:
                        fxa fxaVar2 = new fxa();
                        fxaVar2.s = (byte) 2;
                        fxaVar2.g0();
                        eVar2.presentFragment(fxaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        fxa fxaVar3 = new fxa();
                        fxaVar3.s = (byte) 1;
                        fxaVar3.g0();
                        eVar2.presentFragment(fxaVar3);
                        break;
                    case 21:
                        fxa fxaVar4 = new fxa();
                        fxaVar4.s = (byte) 4;
                        fxaVar4.g0();
                        eVar2.presentFragment(fxaVar4);
                        break;
                    case 22:
                        fxa fxaVar5 = new fxa();
                        fxaVar5.s = (byte) 3;
                        fxaVar5.g0();
                        eVar2.presentFragment(fxaVar5);
                        break;
                    case 23:
                        fxa fxaVar6 = new fxa();
                        fxaVar6.s = (byte) 10;
                        fxaVar6.g0();
                        eVar2.presentFragment(fxaVar6);
                        break;
                    case 24:
                        fxa fxaVar7 = new fxa();
                        fxaVar7.s = (byte) 11;
                        fxaVar7.g0();
                        eVar2.presentFragment(fxaVar7);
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
                        ys8 ys8Var = new ys8(eVar2, 0, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        break;
                }
            }
        });
        final byte b8 = 16;
        n09 n09Var30 = new n09(6, kh6.L0(2131753718), "badgeNumberSection", kh6.L0(2131747588), R.drawable.msg_notifications, new Runnable() { // from class: h09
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
                        op9.o(0, eVar2);
                        break;
                    case 2:
                        op9.o(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 14:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 15:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        fxa fxaVar = new fxa();
                        fxaVar.s = (byte) 6;
                        fxaVar.g0();
                        eVar2.presentFragment(fxaVar);
                        break;
                    case 18:
                        fxa fxaVar2 = new fxa();
                        fxaVar2.s = (byte) 2;
                        fxaVar2.g0();
                        eVar2.presentFragment(fxaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        fxa fxaVar3 = new fxa();
                        fxaVar3.s = (byte) 1;
                        fxaVar3.g0();
                        eVar2.presentFragment(fxaVar3);
                        break;
                    case 21:
                        fxa fxaVar4 = new fxa();
                        fxaVar4.s = (byte) 4;
                        fxaVar4.g0();
                        eVar2.presentFragment(fxaVar4);
                        break;
                    case 22:
                        fxa fxaVar5 = new fxa();
                        fxaVar5.s = (byte) 3;
                        fxaVar5.g0();
                        eVar2.presentFragment(fxaVar5);
                        break;
                    case 23:
                        fxa fxaVar6 = new fxa();
                        fxaVar6.s = (byte) 10;
                        fxaVar6.g0();
                        eVar2.presentFragment(fxaVar6);
                        break;
                    case 24:
                        fxa fxaVar7 = new fxa();
                        fxaVar7.s = (byte) 11;
                        fxaVar7.g0();
                        eVar2.presentFragment(fxaVar7);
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
                        ys8 ys8Var = new ys8(eVar2, 0, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        break;
                }
            }
        });
        final byte b9 = 28;
        n09 n09Var31 = new n09(7, kh6.L0(2131748957), "inappSectionRow", kh6.L0(2131747588), R.drawable.msg_notifications, new Runnable() { // from class: h09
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
                        op9.o(0, eVar2);
                        break;
                    case 2:
                        op9.o(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 14:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 15:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        fxa fxaVar = new fxa();
                        fxaVar.s = (byte) 6;
                        fxaVar.g0();
                        eVar2.presentFragment(fxaVar);
                        break;
                    case 18:
                        fxa fxaVar2 = new fxa();
                        fxaVar2.s = (byte) 2;
                        fxaVar2.g0();
                        eVar2.presentFragment(fxaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        fxa fxaVar3 = new fxa();
                        fxaVar3.s = (byte) 1;
                        fxaVar3.g0();
                        eVar2.presentFragment(fxaVar3);
                        break;
                    case 21:
                        fxa fxaVar4 = new fxa();
                        fxaVar4.s = (byte) 4;
                        fxaVar4.g0();
                        eVar2.presentFragment(fxaVar4);
                        break;
                    case 22:
                        fxa fxaVar5 = new fxa();
                        fxaVar5.s = (byte) 3;
                        fxaVar5.g0();
                        eVar2.presentFragment(fxaVar5);
                        break;
                    case 23:
                        fxa fxaVar6 = new fxa();
                        fxaVar6.s = (byte) 10;
                        fxaVar6.g0();
                        eVar2.presentFragment(fxaVar6);
                        break;
                    case 24:
                        fxa fxaVar7 = new fxa();
                        fxaVar7.s = (byte) 11;
                        fxaVar7.g0();
                        eVar2.presentFragment(fxaVar7);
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
                        ys8 ys8Var = new ys8(eVar2, 0, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        break;
                }
            }
        });
        n09 n09Var32 = new n09(8, kh6.L0(2131751748), "contactJoinedRow", kh6.L0(2131747588), R.drawable.msg_notifications, new jx1(eVar, (byte) 27));
        n09Var32.h = "tg://settings/notifications/new-contacts";
        final byte b10 = 8;
        n09 n09Var33 = new n09(9, kh6.L0(2131746894), "pinnedMessageRow", kh6.L0(2131747588), R.drawable.msg_notifications, new Runnable() { // from class: i09
            @Override // java.lang.Runnable
            public final void run() {
                byte b11 = b10;
                e eVar2 = eVar;
                switch (b11) {
                    case 0:
                        ys8 ys8Var = new ys8(eVar2, 11, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        break;
                    case 1:
                        ys8 ys8Var2 = new ys8(eVar2, 1, false);
                        ys8Var2.A0();
                        eVar2.showDialog(ys8Var2);
                        break;
                    case 2:
                        ys8 ys8Var3 = new ys8(eVar2, 2, false);
                        ys8Var3.A0();
                        eVar2.showDialog(ys8Var3);
                        break;
                    case 3:
                        ys8 ys8Var4 = new ys8(eVar2, 8, false);
                        ys8Var4.A0();
                        eVar2.showDialog(ys8Var4);
                        break;
                    case 4:
                        ys8 ys8Var5 = new ys8(eVar2, 3, false);
                        ys8Var5.A0();
                        eVar2.showDialog(ys8Var5);
                        break;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 6:
                        ys8 ys8Var6 = new ys8(eVar2, 4, false);
                        ys8Var6.A0();
                        eVar2.showDialog(ys8Var6);
                        break;
                    case 7:
                        ys8 ys8Var7 = new ys8(eVar2, 5, false);
                        ys8Var7.A0();
                        eVar2.showDialog(ys8Var7);
                        break;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        ys8 ys8Var8 = new ys8(eVar2, 9, false);
                        ys8Var8.A0();
                        eVar2.showDialog(ys8Var8);
                        break;
                    case 10:
                        ys8 ys8Var9 = new ys8(eVar2, 6, false);
                        ys8Var9.A0();
                        eVar2.showDialog(ys8Var9);
                        break;
                    case 11:
                        ys8 ys8Var10 = new ys8(eVar2, 7, false);
                        ys8Var10.A0();
                        eVar2.showDialog(ys8Var10);
                        break;
                    case 12:
                        ys8 ys8Var11 = new ys8(eVar2, 10, false);
                        ys8Var11.A0();
                        eVar2.showDialog(ys8Var11);
                        break;
                    case 13:
                        ys8 ys8Var12 = new ys8(eVar2, 12, false);
                        ys8Var12.A0();
                        eVar2.showDialog(ys8Var12);
                        break;
                    case 14:
                        eVar2.presentFragment(new je6());
                        break;
                    case 15:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.a0(3);
                        break;
                    case 16:
                        eVar2.presentFragment(new ft(0));
                        break;
                    case 17:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.b0(3);
                        je6Var2.a0(1);
                        break;
                    case 18:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.b0(3);
                        je6Var3.a0(2);
                        break;
                    case 19:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(28700);
                        break;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 21:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        je6Var5.b0(28700);
                        je6Var5.a0(16388);
                        break;
                    case 22:
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(28700);
                        je6Var6.a0(8200);
                        break;
                    case 23:
                        je6 je6Var7 = new je6();
                        eVar2.presentFragment(je6Var7);
                        je6Var7.b0(28700);
                        je6Var7.a0(4112);
                        break;
                    case 24:
                        je6 je6Var8 = new je6();
                        eVar2.presentFragment(je6Var8);
                        je6Var8.a0(360928);
                        break;
                    case 25:
                        je6 je6Var9 = new je6();
                        eVar2.presentFragment(je6Var9);
                        je6Var9.b0(360928);
                        je6Var9.a0(32);
                        break;
                    case 26:
                        je6 je6Var10 = new je6();
                        eVar2.presentFragment(je6Var10);
                        je6Var10.b0(360928);
                        je6Var10.a0(64);
                        break;
                    case 27:
                        eVar2.presentFragment(new ft(1));
                        break;
                    case 28:
                        je6 je6Var11 = new je6();
                        eVar2.presentFragment(je6Var11);
                        je6Var11.b0(360928);
                        je6Var11.a0(128);
                        break;
                    default:
                        je6 je6Var12 = new je6();
                        eVar2.presentFragment(je6Var12);
                        je6Var12.b0(360928);
                        je6Var12.a0(256);
                        break;
                }
            }
        });
        n09Var33.h = "tg://settings/notifications/pinned-messages";
        final byte b11 = 20;
        n09 n09Var34 = new n09(10, kh6.L0(2131745775), "resetNotificationsRow", kh6.L0(2131747588), R.drawable.msg_notifications, new Runnable() { // from class: i09
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b11;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        ys8 ys8Var = new ys8(eVar2, 11, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        break;
                    case 1:
                        ys8 ys8Var2 = new ys8(eVar2, 1, false);
                        ys8Var2.A0();
                        eVar2.showDialog(ys8Var2);
                        break;
                    case 2:
                        ys8 ys8Var3 = new ys8(eVar2, 2, false);
                        ys8Var3.A0();
                        eVar2.showDialog(ys8Var3);
                        break;
                    case 3:
                        ys8 ys8Var4 = new ys8(eVar2, 8, false);
                        ys8Var4.A0();
                        eVar2.showDialog(ys8Var4);
                        break;
                    case 4:
                        ys8 ys8Var5 = new ys8(eVar2, 3, false);
                        ys8Var5.A0();
                        eVar2.showDialog(ys8Var5);
                        break;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 6:
                        ys8 ys8Var6 = new ys8(eVar2, 4, false);
                        ys8Var6.A0();
                        eVar2.showDialog(ys8Var6);
                        break;
                    case 7:
                        ys8 ys8Var7 = new ys8(eVar2, 5, false);
                        ys8Var7.A0();
                        eVar2.showDialog(ys8Var7);
                        break;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        ys8 ys8Var8 = new ys8(eVar2, 9, false);
                        ys8Var8.A0();
                        eVar2.showDialog(ys8Var8);
                        break;
                    case 10:
                        ys8 ys8Var9 = new ys8(eVar2, 6, false);
                        ys8Var9.A0();
                        eVar2.showDialog(ys8Var9);
                        break;
                    case 11:
                        ys8 ys8Var10 = new ys8(eVar2, 7, false);
                        ys8Var10.A0();
                        eVar2.showDialog(ys8Var10);
                        break;
                    case 12:
                        ys8 ys8Var11 = new ys8(eVar2, 10, false);
                        ys8Var11.A0();
                        eVar2.showDialog(ys8Var11);
                        break;
                    case 13:
                        ys8 ys8Var12 = new ys8(eVar2, 12, false);
                        ys8Var12.A0();
                        eVar2.showDialog(ys8Var12);
                        break;
                    case 14:
                        eVar2.presentFragment(new je6());
                        break;
                    case 15:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.a0(3);
                        break;
                    case 16:
                        eVar2.presentFragment(new ft(0));
                        break;
                    case 17:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.b0(3);
                        je6Var2.a0(1);
                        break;
                    case 18:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.b0(3);
                        je6Var3.a0(2);
                        break;
                    case 19:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(28700);
                        break;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 21:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        je6Var5.b0(28700);
                        je6Var5.a0(16388);
                        break;
                    case 22:
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(28700);
                        je6Var6.a0(8200);
                        break;
                    case 23:
                        je6 je6Var7 = new je6();
                        eVar2.presentFragment(je6Var7);
                        je6Var7.b0(28700);
                        je6Var7.a0(4112);
                        break;
                    case 24:
                        je6 je6Var8 = new je6();
                        eVar2.presentFragment(je6Var8);
                        je6Var8.a0(360928);
                        break;
                    case 25:
                        je6 je6Var9 = new je6();
                        eVar2.presentFragment(je6Var9);
                        je6Var9.b0(360928);
                        je6Var9.a0(32);
                        break;
                    case 26:
                        je6 je6Var10 = new je6();
                        eVar2.presentFragment(je6Var10);
                        je6Var10.b0(360928);
                        je6Var10.a0(64);
                        break;
                    case 27:
                        eVar2.presentFragment(new ft(1));
                        break;
                    case 28:
                        je6 je6Var11 = new je6();
                        eVar2.presentFragment(je6Var11);
                        je6Var11.b0(360928);
                        je6Var11.a0(128);
                        break;
                    default:
                        je6 je6Var12 = new je6();
                        eVar2.presentFragment(je6Var12);
                        je6Var12.b0(360928);
                        je6Var12.a0(256);
                        break;
                }
            }
        });
        n09Var34.h = "tg://settings/notifications/reset";
        final byte b12 = 2;
        n09 n09Var35 = new n09(11, kh6.L0(2131747542), "notificationsServiceRow", kh6.L0(2131747588), R.drawable.msg_notifications, new Runnable() { // from class: j09
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b12;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.b0(360928);
                        je6Var.a0(32768);
                        break;
                    case 1:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.a0(1024);
                        break;
                    case 4:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(2048);
                        break;
                    case 5:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        while (true) {
                            ArrayList arrayList = je6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((de6) arrayList.get(i)).f) {
                                je6Var5.b.j1(new qh(je6Var5, i, (byte) 11));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        break;
                    case 11:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131743826, null));
                        break;
                    case 12:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131746449, null));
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
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(3);
                        je6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        xv8 xv8Var = new xv8();
                        xv8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(xv8Var);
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
        n09 n09Var36 = new n09(12, kh6.L0(2131747541), "notificationsServiceConnectionRow", kh6.L0(2131747588), R.drawable.msg_notifications, new Runnable() { // from class: j09
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b13;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.b0(360928);
                        je6Var.a0(32768);
                        break;
                    case 1:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.a0(1024);
                        break;
                    case 4:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(2048);
                        break;
                    case 5:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        while (true) {
                            ArrayList arrayList = je6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((de6) arrayList.get(i)).f) {
                                je6Var5.b.j1(new qh(je6Var5, i, (byte) 11));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        break;
                    case 11:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131743826, null));
                        break;
                    case 12:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131746449, null));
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
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(3);
                        je6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        xv8 xv8Var = new xv8();
                        xv8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(xv8Var);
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
        n09 n09Var37 = new n09(13, kh6.L0(2131745939), "repeatRow", kh6.L0(2131747588), R.drawable.msg_notifications, new Runnable() { // from class: j09
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b14;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.b0(360928);
                        je6Var.a0(32768);
                        break;
                    case 1:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.a0(1024);
                        break;
                    case 4:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(2048);
                        break;
                    case 5:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        while (true) {
                            ArrayList arrayList = je6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((de6) arrayList.get(i)).f) {
                                je6Var5.b.j1(new qh(je6Var5, i, (byte) 11));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        break;
                    case 11:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131743826, null));
                        break;
                    case 12:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131746449, null));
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
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(3);
                        je6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        xv8 xv8Var = new xv8();
                        xv8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(xv8Var);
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
        n09 n09Var38 = new n09(100, kh6.L0(2131746439), R.drawable.msg_secret, new Runnable() { // from class: j09
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b15;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.b0(360928);
                        je6Var.a0(32768);
                        break;
                    case 1:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.a0(1024);
                        break;
                    case 4:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(2048);
                        break;
                    case 5:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        while (true) {
                            ArrayList arrayList = je6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((de6) arrayList.get(i)).f) {
                                je6Var5.b.j1(new qh(je6Var5, i, (byte) 11));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        break;
                    case 11:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131743826, null));
                        break;
                    case 12:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131746449, null));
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
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(3);
                        je6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        xv8 xv8Var = new xv8();
                        xv8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(xv8Var);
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
        n09Var38.h = "tg://settings/privacy";
        final byte b16 = 16;
        n09 n09Var39 = new n09(dv7.t1, kh6.L0(2131743526), kh6.L0(2131746439), R.drawable.msg2_secret, new Runnable() { // from class: j09
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b16;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.b0(360928);
                        je6Var.a0(32768);
                        break;
                    case 1:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.a0(1024);
                        break;
                    case 4:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(2048);
                        break;
                    case 5:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        while (true) {
                            ArrayList arrayList = je6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((de6) arrayList.get(i)).f) {
                                je6Var5.b.j1(new qh(je6Var5, i, (byte) 11));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        break;
                    case 11:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131743826, null));
                        break;
                    case 12:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131746449, null));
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
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(3);
                        je6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        xv8 xv8Var = new xv8();
                        xv8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(xv8Var);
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
        n09Var39.h = "tg://settings/privacy/2sv";
        final byte b17 = 0;
        n09 n09Var40 = new n09(dv7.H1, kh6.L0(2131753835), kh6.L0(2131746439), R.drawable.msg2_secret, new Runnable() { // from class: k09
            @Override // java.lang.Runnable
            public final void run() {
                byte b18 = b17;
                e eVar2 = eVar;
                int i = currentAccount;
                switch (b18) {
                    case 0:
                        if (njc.h(i).q0 >= 0) {
                            eVar2.presentFragment(new e80());
                            break;
                        }
                        break;
                    default:
                        if (!njc.h(i).p()) {
                            m41 b0 = m41.b0(eVar2);
                            b0.getClass();
                            l31 l31Var = new l31(b0.X(), null);
                            byte b19 = 0;
                            l31Var.h(R.raw.voip_muted, new String[0]);
                            String M0 = kh6.M0(2131746423, null);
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
        n09Var40.h = "tg://settings/privacy/auto-delete";
        final byte b18 = 17;
        n09 n09Var41 = new n09(dv7.s1, kh6.L0(2131747323), kh6.L0(2131746439), R.drawable.msg2_secret, new Runnable() { // from class: j09
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b18;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.b0(360928);
                        je6Var.a0(32768);
                        break;
                    case 1:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.a0(1024);
                        break;
                    case 4:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(2048);
                        break;
                    case 5:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        while (true) {
                            ArrayList arrayList = je6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((de6) arrayList.get(i)).f) {
                                je6Var5.b.j1(new qh(je6Var5, i, (byte) 11));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        break;
                    case 11:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131743826, null));
                        break;
                    case 12:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131746449, null));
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
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(3);
                        je6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        xv8 xv8Var = new xv8();
                        xv8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(xv8Var);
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
        n09Var41.h = "tg://settings/privacy/passcode";
        n09 n09Var42 = null;
        if (bna.h1) {
            n09Var = n09Var39;
            final byte b19 = 20;
            n09Var2 = new n09(dv7.I1, kh6.L0(2131751160), "emailLoginRow", kh6.L0(2131746439), R.drawable.msg2_secret, new Runnable() { // from class: j09
                @Override // java.lang.Runnable
                public final void run() {
                    byte b52 = b19;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b52) {
                        case 0:
                            je6 je6Var = new je6();
                            eVar2.presentFragment(je6Var);
                            je6Var.b0(360928);
                            je6Var.a0(32768);
                            break;
                        case 1:
                            je6 je6Var2 = new je6();
                            eVar2.presentFragment(je6Var2);
                            je6Var2.a0(512);
                            break;
                        case 2:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 3:
                            je6 je6Var3 = new je6();
                            eVar2.presentFragment(je6Var3);
                            je6Var3.a0(1024);
                            break;
                        case 4:
                            je6 je6Var4 = new je6();
                            eVar2.presentFragment(je6Var4);
                            je6Var4.a0(2048);
                            break;
                        case 5:
                            je6 je6Var5 = new je6();
                            eVar2.presentFragment(je6Var5);
                            while (true) {
                                ArrayList arrayList = je6Var5.s;
                                if (i >= arrayList.size()) {
                                    break;
                                } else if (((de6) arrayList.get(i)).f) {
                                    je6Var5.b.j1(new qh(je6Var5, i, (byte) 11));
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
                            eVar2.showDialog(dk.R(eVar2, null));
                            break;
                        case 11:
                            v11.u(eVar2.getParentActivity(), kh6.M0(2131743826, null));
                            break;
                        case 12:
                            v11.u(eVar2.getParentActivity(), kh6.M0(2131746449, null));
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
                            je6 je6Var6 = new je6();
                            eVar2.presentFragment(je6Var6);
                            je6Var6.b0(3);
                            je6Var6.a0(2);
                            break;
                        case 19:
                            eVar2.presentFragment(new w8(3));
                            break;
                        case 20:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            break;
                        case 21:
                            xv8 xv8Var = new xv8();
                            xv8Var.getMessagesController().F0(true);
                            eVar2.presentFragment(xv8Var);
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
            n09Var2.h = "tg://settings/privacy/login-email";
        } else {
            n09Var = n09Var39;
            n09Var2 = null;
        }
        final byte b20 = 21;
        n09 n09Var43 = new n09(101, kh6.L0(2131753666), kh6.L0(2131746439), R.drawable.msg_secret, new Runnable() { // from class: j09
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b20;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.b0(360928);
                        je6Var.a0(32768);
                        break;
                    case 1:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.a0(1024);
                        break;
                    case 4:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(2048);
                        break;
                    case 5:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        while (true) {
                            ArrayList arrayList = je6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((de6) arrayList.get(i)).f) {
                                je6Var5.b.j1(new qh(je6Var5, i, (byte) 11));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        break;
                    case 11:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131743826, null));
                        break;
                    case 12:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131746449, null));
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
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(3);
                        je6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        xv8 xv8Var = new xv8();
                        xv8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(xv8Var);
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
        n09Var43.h = "tg://settings/privacy/blocked";
        final byte b21 = 22;
        n09 n09Var44 = new n09(dv7.u1, kh6.L0(2131745215), R.drawable.msg2_secret, new Runnable() { // from class: j09
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b21;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.b0(360928);
                        je6Var.a0(32768);
                        break;
                    case 1:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.a0(1024);
                        break;
                    case 4:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(2048);
                        break;
                    case 5:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        while (true) {
                            ArrayList arrayList = je6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((de6) arrayList.get(i)).f) {
                                je6Var5.b.j1(new qh(je6Var5, i, (byte) 11));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        break;
                    case 11:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131743826, null));
                        break;
                    case 12:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131746449, null));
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
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(3);
                        je6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        xv8 xv8Var = new xv8();
                        xv8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(xv8Var);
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
        n09Var44.h = "tg://settings/devices";
        final byte b22 = 23;
        n09 n09Var45 = new n09(dv7.p1, kh6.L0(2131746458), kh6.L0(2131746439), R.drawable.msg_secret, new Runnable() { // from class: j09
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b22;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.b0(360928);
                        je6Var.a0(32768);
                        break;
                    case 1:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.a0(1024);
                        break;
                    case 4:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(2048);
                        break;
                    case 5:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        while (true) {
                            ArrayList arrayList = je6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((de6) arrayList.get(i)).f) {
                                je6Var5.b.j1(new qh(je6Var5, i, (byte) 11));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        break;
                    case 11:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131743826, null));
                        break;
                    case 12:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131746449, null));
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
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(3);
                        je6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        xv8 xv8Var = new xv8();
                        xv8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(xv8Var);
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
        n09Var45.h = "tg://settings/privacy/phone-number/";
        final byte b23 = 24;
        n09 n09Var46 = new n09(dv7.m1, kh6.L0(2131746483), kh6.L0(2131746439), R.drawable.msg_secret, new Runnable() { // from class: j09
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b23;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.b0(360928);
                        je6Var.a0(32768);
                        break;
                    case 1:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.a0(1024);
                        break;
                    case 4:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(2048);
                        break;
                    case 5:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        while (true) {
                            ArrayList arrayList = je6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((de6) arrayList.get(i)).f) {
                                je6Var5.b.j1(new qh(je6Var5, i, (byte) 11));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        break;
                    case 11:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131743826, null));
                        break;
                    case 12:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131746449, null));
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
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(3);
                        je6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        xv8 xv8Var = new xv8();
                        xv8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(xv8Var);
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
        n09Var46.h = "tg://settings/privacy/last-seen";
        final byte b24 = 25;
        n09 n09Var47 = new n09(dv7.n1, kh6.L0(2131746445), kh6.L0(2131746439), R.drawable.msg_secret, new Runnable() { // from class: j09
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b24;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.b0(360928);
                        je6Var.a0(32768);
                        break;
                    case 1:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.a0(1024);
                        break;
                    case 4:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(2048);
                        break;
                    case 5:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        while (true) {
                            ArrayList arrayList = je6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((de6) arrayList.get(i)).f) {
                                je6Var5.b.j1(new qh(je6Var5, i, (byte) 11));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        break;
                    case 11:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131743826, null));
                        break;
                    case 12:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131746449, null));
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
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(3);
                        je6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        xv8 xv8Var = new xv8();
                        xv8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(xv8Var);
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
        n09Var47.h = "tg://settings/privacy/profile-photos";
        final byte b25 = 26;
        n09 n09Var48 = new n09(dv7.o1, kh6.L0(2131746505), kh6.L0(2131746439), R.drawable.msg_secret, new Runnable() { // from class: j09
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b25;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.b0(360928);
                        je6Var.a0(32768);
                        break;
                    case 1:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.a0(1024);
                        break;
                    case 4:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(2048);
                        break;
                    case 5:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        while (true) {
                            ArrayList arrayList = je6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((de6) arrayList.get(i)).f) {
                                je6Var5.b.j1(new qh(je6Var5, i, (byte) 11));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        break;
                    case 11:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131743826, null));
                        break;
                    case 12:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131746449, null));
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
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(3);
                        je6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        xv8 xv8Var = new xv8();
                        xv8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(xv8Var);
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
        n09Var48.h = "tg://settings/privacy/forwards";
        final byte b26 = 27;
        n09 n09Var49 = new n09(dv7.G1, kh6.L0(2131746468), kh6.L0(2131746439), R.drawable.msg_secret, new Runnable() { // from class: j09
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b26;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.b0(360928);
                        je6Var.a0(32768);
                        break;
                    case 1:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.a0(1024);
                        break;
                    case 4:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(2048);
                        break;
                    case 5:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        while (true) {
                            ArrayList arrayList = je6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((de6) arrayList.get(i)).f) {
                                je6Var5.b.j1(new qh(je6Var5, i, (byte) 11));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        break;
                    case 11:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131743826, null));
                        break;
                    case 12:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131746449, null));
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
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(3);
                        je6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        xv8 xv8Var = new xv8();
                        xv8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(xv8Var);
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
        n09Var49.h = "tg://settings/privacy/calls/p2p";
        final byte b27 = 28;
        n09 n09Var50 = new n09(dv7.q1, kh6.L0(2131752570), kh6.L0(2131746439), R.drawable.msg_secret, new Runnable() { // from class: j09
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b27;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.b0(360928);
                        je6Var.a0(32768);
                        break;
                    case 1:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.a0(1024);
                        break;
                    case 4:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(2048);
                        break;
                    case 5:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        while (true) {
                            ArrayList arrayList = je6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((de6) arrayList.get(i)).f) {
                                je6Var5.b.j1(new qh(je6Var5, i, (byte) 11));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        break;
                    case 11:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131743826, null));
                        break;
                    case 12:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131746449, null));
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
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(3);
                        je6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        xv8 xv8Var = new xv8();
                        xv8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(xv8Var);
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
        n09Var50.h = "tg://settings/privacy/calls";
        final byte b28 = 0;
        n09 n09Var51 = new n09(dv7.r1, kh6.L0(2131746485), kh6.L0(2131746439), R.drawable.msg_secret, new Runnable() { // from class: l09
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
                        eVar2.presentFragment(new i81());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new i81());
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new jb3());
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
                    } else if (njc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new nn6(i));
                }
            }
        });
        n09Var51.h = "tg://settings/privacy/invites";
        final byte b29 = 1;
        n09 n09Var52 = new n09(123, kh6.L0(2131746426), kh6.L0(2131746439), R.drawable.msg_secret, new Runnable() { // from class: k09
            @Override // java.lang.Runnable
            public final void run() {
                byte b182 = b29;
                e eVar2 = eVar;
                int i = currentAccount;
                switch (b182) {
                    case 0:
                        if (njc.h(i).q0 >= 0) {
                            eVar2.presentFragment(new e80());
                            break;
                        }
                        break;
                    default:
                        if (!njc.h(i).p()) {
                            m41 b0 = m41.b0(eVar2);
                            b0.getClass();
                            l31 l31Var = new l31(b0.X(), null);
                            byte b192 = 0;
                            l31Var.h(R.raw.voip_muted, new String[0]);
                            String M0 = kh6.M0(2131746423, null);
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
        n09Var52.h = "tg://settings/privacy/voice";
        if (xi7.s1(currentAccount).n4.W0.f()) {
            n09Var3 = n09Var52;
            final byte b30 = 2;
            n09Var4 = new n09(dv7.F1, kh6.L0(2131754156), "newChatsRow", kh6.L0(2131746439), R.drawable.msg2_secret, new Runnable() { // from class: l09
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
                            eVar2.presentFragment(new i81());
                            return;
                        case 19:
                            eVar2.presentFragment(new i81());
                            return;
                        case 20:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            return;
                        case 21:
                            eVar2.presentFragment(new i81());
                            return;
                        case 22:
                            eVar2.presentFragment(new i81());
                            return;
                        case 23:
                            eVar2.presentFragment(new jb3());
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
                        } else if (njc.h(i).o()) {
                            i++;
                        }
                    }
                    if (i >= 0) {
                        eVar2.presentFragment(new nn6(i));
                    }
                }
            });
            n09Var4.h = "tg://settings/privacy/archive-and-mute";
        } else {
            n09Var3 = n09Var52;
            n09Var4 = null;
        }
        final byte b31 = 3;
        n09 n09Var53 = new n09(dv7.w1, kh6.L0(2131751554), "deleteAccountRow", kh6.L0(2131746439), R.drawable.msg2_secret, new Runnable() { // from class: l09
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
                        eVar2.presentFragment(new i81());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new i81());
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new jb3());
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
                    } else if (njc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new nn6(i));
                }
            }
        });
        n09Var53.h = "tg://settings/privacy/self-destruct";
        final byte b32 = 4;
        n09 n09Var54 = new n09(dv7.x1, kh6.L0(2131746465), "paymentsClearRow", kh6.L0(2131746439), R.drawable.msg2_secret, new Runnable() { // from class: l09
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
                        eVar2.presentFragment(new i81());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new i81());
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new jb3());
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
                    } else if (njc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new nn6(i));
                }
            }
        });
        n09Var54.h = "tg://settings/privacy/data-settings/clear-payment-info";
        final byte b33 = 5;
        n09 n09Var55 = new n09(dv7.y1, kh6.L0(2131742402), kh6.L0(2131746439), R.drawable.msg2_secret, new Runnable() { // from class: l09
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
                        eVar2.presentFragment(new i81());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new i81());
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new jb3());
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
                    } else if (njc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new nn6(i));
                }
            }
        });
        n09Var55.h = "tg://settings/privacy/active-websites";
        final byte b34 = 6;
        n09 n09Var56 = new n09(dv7.z1, kh6.L0(2131743882), "contactsDeleteRow", kh6.L0(2131746439), R.drawable.msg2_secret, new Runnable() { // from class: l09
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
                        eVar2.presentFragment(new i81());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new i81());
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new jb3());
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
                    } else if (njc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new nn6(i));
                }
            }
        });
        n09Var56.h = "tg://settings/privacy/data-settings/delete-synced";
        final byte b35 = 7;
        n09 n09Var57 = new n09(dv7.A1, kh6.L0(2131743884), "contactsSyncRow", kh6.L0(2131746439), R.drawable.msg2_secret, new Runnable() { // from class: l09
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
                        eVar2.presentFragment(new i81());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new i81());
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new jb3());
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
                    } else if (njc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new nn6(i));
                }
            }
        });
        n09Var57.h = "tg://settings/privacy/data-settings/sync-contacts";
        final byte b36 = 8;
        n09 n09Var58 = new n09(dv7.B1, kh6.L0(2131743998), "contactsSuggestRow", kh6.L0(2131746439), R.drawable.msg2_secret, new Runnable() { // from class: l09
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
                        eVar2.presentFragment(new i81());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new i81());
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new jb3());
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
                    } else if (njc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new nn6(i));
                }
            }
        });
        n09Var58.h = "tg://settings/privacy/data-settings/suggest-contacts";
        final byte b37 = 10;
        n09 n09Var59 = new n09(dv7.C1, kh6.L0(2131748424), "secretMapRow", kh6.L0(2131746439), R.drawable.msg2_secret, new Runnable() { // from class: l09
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
                        eVar2.presentFragment(new i81());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new i81());
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new jb3());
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
                    } else if (njc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new nn6(i));
                }
            }
        });
        n09Var59.h = "tg://settings/privacy/data-settings/map-provider";
        final byte b38 = 11;
        n09 n09Var60 = new n09(dv7.D1, kh6.L0(2131745348), "secretWebpageRow", kh6.L0(2131746439), R.drawable.msg2_secret, new Runnable() { // from class: l09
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
                        eVar2.presentFragment(new i81());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new i81());
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new jb3());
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
                    } else if (njc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new nn6(i));
                }
            }
        });
        n09Var60.h = "tg://settings/privacy/data-settings/link-previews";
        final byte b39 = 13;
        n09 n09Var61 = new n09(dv7.E1, kh6.L0(2131751413), R.drawable.msg2_devices, new Runnable() { // from class: l09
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
                        eVar2.presentFragment(new i81());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new i81());
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new jb3());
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
                    } else if (njc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new nn6(i));
                }
            }
        });
        n09Var61.h = "tg://settings/devices";
        final byte b40 = 14;
        n09 n09Var62 = new n09(dv7.F1, kh6.L0(2131743794), "terminateAllSessionsRow", kh6.L0(2131751413), R.drawable.msg2_devices, new Runnable() { // from class: l09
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
                        eVar2.presentFragment(new i81());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new i81());
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new jb3());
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
                    } else if (njc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new nn6(i));
                }
            }
        });
        n09Var62.h = "tg://settings/devices/terminate-sessions";
        final byte b41 = 15;
        n09 n09Var63 = new n09(dv7.G1, kh6.L0(2131748652), kh6.L0(2131751413), R.drawable.msg2_devices, new Runnable() { // from class: l09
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
                        eVar2.presentFragment(new i81());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new i81());
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new jb3());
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
                    } else if (njc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new nn6(i));
                }
            }
        });
        n09Var63.h = "tg://settings/devices/link-desktop";
        final byte b42 = 16;
        n09 n09Var64 = new n09(dv7.d3, kh6.L0(2131751635), R.drawable.msg2_data, new Runnable() { // from class: l09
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
                        eVar2.presentFragment(new i81());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new i81());
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new jb3());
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
                    } else if (njc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new nn6(i));
                }
            }
        });
        n09Var64.h = "tg://settings/privacy/data-settings";
        final byte b43 = 17;
        n09 n09Var65 = new n09(dv7.e3, kh6.L0(2131751634), "usageSectionRow", kh6.L0(2131751635), R.drawable.msg2_data, new Runnable() { // from class: l09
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
                        eVar2.presentFragment(new i81());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new i81());
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new jb3());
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
                    } else if (njc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new nn6(i));
                }
            }
        });
        final byte b44 = 18;
        n09 n09Var66 = new n09(dv7.f3, kh6.L0(2131744406), kh6.L0(2131751635), R.drawable.msg2_data, new Runnable() { // from class: l09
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
                        eVar2.presentFragment(new i81());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new i81());
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new jb3());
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
                    } else if (njc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new nn6(i));
                }
            }
        });
        n09Var66.h = "tg://settings/data/storage";
        final byte b45 = 19;
        n09 n09Var67 = new n09(203, kh6.L0(2131748798), "keepMediaRow", kh6.L0(2131751635), kh6.L0(2131744406), R.drawable.msg2_data, new Runnable() { // from class: l09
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
                        eVar2.presentFragment(new i81());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new i81());
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new jb3());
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
                    } else if (njc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new nn6(i));
                }
            }
        });
        final byte b46 = 21;
        n09 n09Var68 = new n09(dv7.h3, kh6.L0(2131752033), "cacheRow", kh6.L0(2131751635), kh6.L0(2131744406), R.drawable.msg2_data, new Runnable() { // from class: l09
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
                        eVar2.presentFragment(new i81());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new i81());
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new jb3());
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
                    } else if (njc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new nn6(i));
                }
            }
        });
        final byte b47 = 22;
        n09 n09Var69 = new n09(dv7.i3, kh6.L0(2131748509), "databaseRow", kh6.L0(2131751635), kh6.L0(2131744406), R.drawable.msg2_data, new Runnable() { // from class: l09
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
                        eVar2.presentFragment(new i81());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new i81());
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new jb3());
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
                    } else if (njc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new nn6(i));
                }
            }
        });
        final byte b48 = 23;
        n09 n09Var70 = new n09(dv7.j3, kh6.L0(2131748033), kh6.L0(2131751635), R.drawable.msg2_data, new Runnable() { // from class: l09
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
                        eVar2.presentFragment(new i81());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new i81());
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new jb3());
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
                    } else if (njc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new nn6(i));
                }
            }
        });
        n09Var70.h = "tg://settings/data/usage";
        final byte b49 = 25;
        n09 n09Var71 = new n09(dv7.k3, kh6.L0(2131753752), "mediaDownloadSectionRow", kh6.L0(2131751635), R.drawable.msg2_data, new Runnable() { // from class: l09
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
                        eVar2.presentFragment(new i81());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new i81());
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new jb3());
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
                    } else if (njc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new nn6(i));
                }
            }
        });
        final byte b50 = 26;
        n09 n09Var72 = new n09(dv7.l3, kh6.L0(2131742375), kh6.L0(2131751635), R.drawable.msg2_data, new Runnable() { // from class: l09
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
                        eVar2.presentFragment(new i81());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new i81());
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new jb3());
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
                    } else if (njc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new nn6(i));
                }
            }
        });
        final byte b51 = 27;
        n09 n09Var73 = new n09(dv7.m3, kh6.L0(2131742377), kh6.L0(2131751635), R.drawable.msg2_data, new Runnable() { // from class: l09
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
                        eVar2.presentFragment(new i81());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new i81());
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new jb3());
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
                    } else if (njc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new nn6(i));
                }
            }
        });
        final byte b52 = 28;
        n09 n09Var74 = new n09(dv7.n3, kh6.L0(2131742376), kh6.L0(2131751635), R.drawable.msg2_data, new Runnable() { // from class: l09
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
                        eVar2.presentFragment(new i81());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new i81());
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new jb3());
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
                    } else if (njc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new nn6(i));
                }
            }
        });
        final byte b53 = 29;
        n09 n09Var75 = new n09(dv7.o3, kh6.L0(2131745774), "resetDownloadRow", kh6.L0(2131751635), R.drawable.msg2_data, new Runnable() { // from class: l09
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
                        eVar2.presentFragment(new i81());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new i81());
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new jb3());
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
                    } else if (njc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new nn6(i));
                }
            }
        });
        n09Var75.h = "tg://settings/data/auto-download/reset";
        n09 n09Var76 = new n09(dv7.r3, kh6.L0(2131744024), "streamSectionRow", kh6.L0(2131751635), R.drawable.msg2_data, new m09(eVar, (byte) 0));
        n09 n09Var77 = new n09(dv7.s3, kh6.L0(2131751102), "enableStreamRow", kh6.L0(2131751635), R.drawable.msg2_data, new jx1(eVar, (byte) 6));
        n09 n09Var78 = new n09(dv7.t3, kh6.L0(2131752570), "callsSectionRow", kh6.L0(2131751635), R.drawable.msg2_data, new jx1(eVar, (byte) 7));
        n09 n09Var79 = new n09(dv7.u3, kh6.L0(2131742814), "useLessDataForCallsRow", kh6.L0(2131751635), R.drawable.msg2_data, new jx1(eVar, (byte) 8));
        n09Var79.h = "tg://settings/data/use-less-data";
        n09 n09Var80 = new n09(dv7.v3, kh6.L0(2131742843), "quickRepliesRow", kh6.L0(2131751635), R.drawable.msg2_data, new jx1(eVar, (byte) 9));
        n09 n09Var81 = new n09(dv7.w3, kh6.L0(2131746267), kh6.L0(2131751635), R.drawable.msg2_data, new jx1(eVar, (byte) 11));
        n09Var81.h = "tg://settings/data/proxy";
        n09 n09Var82 = new n09(dv7.v1, kh6.L0(2131746509), "clearDraftsRow", kh6.L0(2131751635), R.drawable.msg2_data, new jx1(eVar, (byte) 12));
        n09Var82.h = "tg://settings/privacy/data-settings/delete-cloud-drafts";
        n09 n09Var83 = new n09(dv7.y3, kh6.L0(2131745593), "saveToGallerySectionRow", kh6.L0(2131751635), R.drawable.msg2_data, new jx1(eVar, (byte) 13));
        n09 n09Var84 = new n09(dv7.z3, kh6.L0(2131745583), "saveToGalleryPeerRow", kh6.L0(2131751635), kh6.L0(2131745593), R.drawable.msg2_data, new jx1(eVar, (byte) 14));
        n09Var84.h = "tg://settings/data/save-to-photos/chats";
        n09 n09Var85 = new n09(dv7.A3, kh6.L0(2131745590), "saveToGalleryGroupsRow", kh6.L0(2131751635), kh6.L0(2131745593), R.drawable.msg2_data, new jx1(eVar, (byte) 15));
        n09Var85.h = "tg://settings/data/save-to-photos/groups";
        n09 n09Var86 = new n09(dv7.B3, kh6.L0(2131745592), "saveToGalleryChannelsRow", kh6.L0(2131751635), kh6.L0(2131745593), R.drawable.msg2_data, new jx1(eVar, (byte) 17));
        n09Var86.h = "tg://settings/data/save-to-photos/channels";
        n09 n09Var87 = new n09(dv7.W4, kh6.L0(2131752168), R.drawable.msg2_discussion, new jx1(eVar, (byte) 18));
        n09Var87.h = "tg://settings/appearance/themes";
        n09 n09Var88 = new n09(dv7.X4, kh6.L0(2131743777), "textSizeHeaderRow", kh6.L0(2131752168), R.drawable.msg2_discussion, new jx1(eVar, (byte) 19));
        n09Var88.h = "tg://settings/appearance/text-size";
        n09 n09Var89 = new n09(dv7.Y4, kh6.L0(2131752524), kh6.L0(2131752168), R.drawable.msg2_discussion, new jx1(eVar, (byte) 20));
        n09Var89.h = "tg://settings/appearance/wallpapers";
        n09 n09Var90 = new n09(dv7.Z4, kh6.L0(2131745202), null, kh6.L0(2131752168), kh6.L0(2131752202), R.drawable.msg2_discussion, new jx1(eVar, (byte) 21));
        n09 n09Var91 = new n09(dv7.a5, kh6.L0(2131745771), "resetRow", kh6.L0(2131752168), kh6.L0(2131752202), R.drawable.msg2_discussion, new jx1(eVar, (byte) 23));
        n09 n09Var92 = new n09(dv7.c5, kh6.L0(2131751969), "themeHeaderRow", kh6.L0(2131752168), R.drawable.msg2_discussion, new jx1(eVar, (byte) 24));
        n09 n09Var93 = new n09(dv7.p5, kh6.L0(2131752852), null, kh6.L0(2131752168), R.drawable.msg2_discussion, new jx1(eVar, (byte) 25));
        n09 n09Var94 = new n09(dv7.q5, kh6.L0(2131751670), "createNewThemeRow", kh6.L0(2131752168), kh6.L0(2131752852), R.drawable.msg2_discussion, new jx1(eVar, (byte) 26));
        n09Var94.h = "tg://settings/appearance/themes/create";
        n09 n09Var95 = new n09(dv7.r5, kh6.L0(2131752814), "bubbleRadiusHeaderRow", kh6.L0(2131752168), R.drawable.msg2_discussion, new jx1(eVar, (byte) 28));
        n09Var95.h = "tg://settings/appearance/message-corners";
        n09 n09Var96 = new n09(dv7.s5, kh6.L0(2131752183), "chatListHeaderRow", kh6.L0(2131752168), R.drawable.msg2_discussion, new jx1(eVar, (byte) 29));
        final byte b54 = 0;
        n09 n09Var97 = new n09(dv7.t5, kh6.L0(2131752180), "swipeGestureHeaderRow", kh6.L0(2131752168), R.drawable.msg2_discussion, new Runnable() { // from class: h09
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
                        op9.o(0, eVar2);
                        break;
                    case 2:
                        op9.o(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 14:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 15:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        fxa fxaVar = new fxa();
                        fxaVar.s = (byte) 6;
                        fxaVar.g0();
                        eVar2.presentFragment(fxaVar);
                        break;
                    case 18:
                        fxa fxaVar2 = new fxa();
                        fxaVar2.s = (byte) 2;
                        fxaVar2.g0();
                        eVar2.presentFragment(fxaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        fxa fxaVar3 = new fxa();
                        fxaVar3.s = (byte) 1;
                        fxaVar3.g0();
                        eVar2.presentFragment(fxaVar3);
                        break;
                    case 21:
                        fxa fxaVar4 = new fxa();
                        fxaVar4.s = (byte) 4;
                        fxaVar4.g0();
                        eVar2.presentFragment(fxaVar4);
                        break;
                    case 22:
                        fxa fxaVar5 = new fxa();
                        fxaVar5.s = (byte) 3;
                        fxaVar5.g0();
                        eVar2.presentFragment(fxaVar5);
                        break;
                    case 23:
                        fxa fxaVar6 = new fxa();
                        fxaVar6.s = (byte) 10;
                        fxaVar6.g0();
                        eVar2.presentFragment(fxaVar6);
                        break;
                    case 24:
                        fxa fxaVar7 = new fxa();
                        fxaVar7.s = (byte) 11;
                        fxaVar7.g0();
                        eVar2.presentFragment(fxaVar7);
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
                        ys8 ys8Var = new ys8(eVar2, 0, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        break;
                }
            }
        });
        final byte b55 = 1;
        n09 n09Var98 = new n09(dv7.u5, kh6.L0(2131754225), "appIconHeaderRow", kh6.L0(2131752168), R.drawable.msg2_discussion, new Runnable() { // from class: h09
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
                        op9.o(0, eVar2);
                        break;
                    case 2:
                        op9.o(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 14:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 15:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        fxa fxaVar = new fxa();
                        fxaVar.s = (byte) 6;
                        fxaVar.g0();
                        eVar2.presentFragment(fxaVar);
                        break;
                    case 18:
                        fxa fxaVar2 = new fxa();
                        fxaVar2.s = (byte) 2;
                        fxaVar2.g0();
                        eVar2.presentFragment(fxaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        fxa fxaVar3 = new fxa();
                        fxaVar3.s = (byte) 1;
                        fxaVar3.g0();
                        eVar2.presentFragment(fxaVar3);
                        break;
                    case 21:
                        fxa fxaVar4 = new fxa();
                        fxaVar4.s = (byte) 4;
                        fxaVar4.g0();
                        eVar2.presentFragment(fxaVar4);
                        break;
                    case 22:
                        fxa fxaVar5 = new fxa();
                        fxaVar5.s = (byte) 3;
                        fxaVar5.g0();
                        eVar2.presentFragment(fxaVar5);
                        break;
                    case 23:
                        fxa fxaVar6 = new fxa();
                        fxaVar6.s = (byte) 10;
                        fxaVar6.g0();
                        eVar2.presentFragment(fxaVar6);
                        break;
                    case 24:
                        fxa fxaVar7 = new fxa();
                        fxaVar7.s = (byte) 11;
                        fxaVar7.g0();
                        eVar2.presentFragment(fxaVar7);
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
                        ys8 ys8Var = new ys8(eVar2, 0, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        break;
                }
            }
        });
        n09Var98.h = "tg://settings/appearance/app-icon";
        final byte b56 = 2;
        n09 n09Var99 = new n09(dv7.b5, kh6.L0(2131753769), kh6.L0(2131752168), R.drawable.msg2_discussion, new Runnable() { // from class: h09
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
                        op9.o(0, eVar2);
                        break;
                    case 2:
                        op9.o(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 14:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 15:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        fxa fxaVar = new fxa();
                        fxaVar.s = (byte) 6;
                        fxaVar.g0();
                        eVar2.presentFragment(fxaVar);
                        break;
                    case 18:
                        fxa fxaVar2 = new fxa();
                        fxaVar2.s = (byte) 2;
                        fxaVar2.g0();
                        eVar2.presentFragment(fxaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        fxa fxaVar3 = new fxa();
                        fxaVar3.s = (byte) 1;
                        fxaVar3.g0();
                        eVar2.presentFragment(fxaVar3);
                        break;
                    case 21:
                        fxa fxaVar4 = new fxa();
                        fxaVar4.s = (byte) 4;
                        fxaVar4.g0();
                        eVar2.presentFragment(fxaVar4);
                        break;
                    case 22:
                        fxa fxaVar5 = new fxa();
                        fxaVar5.s = (byte) 3;
                        fxaVar5.g0();
                        eVar2.presentFragment(fxaVar5);
                        break;
                    case 23:
                        fxa fxaVar6 = new fxa();
                        fxaVar6.s = (byte) 10;
                        fxaVar6.g0();
                        eVar2.presentFragment(fxaVar6);
                        break;
                    case 24:
                        fxa fxaVar7 = new fxa();
                        fxaVar7.s = (byte) 11;
                        fxaVar7.g0();
                        eVar2.presentFragment(fxaVar7);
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
                        ys8 ys8Var = new ys8(eVar2, 0, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        break;
                }
            }
        });
        final byte b57 = 3;
        n09 n09Var100 = new n09(dv7.y5, kh6.L0(2131747919), "nextMediaTapRow", kh6.L0(2131752168), R.drawable.msg2_discussion, new Runnable() { // from class: h09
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
                        op9.o(0, eVar2);
                        break;
                    case 2:
                        op9.o(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 14:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 15:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        fxa fxaVar = new fxa();
                        fxaVar.s = (byte) 6;
                        fxaVar.g0();
                        eVar2.presentFragment(fxaVar);
                        break;
                    case 18:
                        fxa fxaVar2 = new fxa();
                        fxaVar2.s = (byte) 2;
                        fxaVar2.g0();
                        eVar2.presentFragment(fxaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        fxa fxaVar3 = new fxa();
                        fxaVar3.s = (byte) 1;
                        fxaVar3.g0();
                        eVar2.presentFragment(fxaVar3);
                        break;
                    case 21:
                        fxa fxaVar4 = new fxa();
                        fxaVar4.s = (byte) 4;
                        fxaVar4.g0();
                        eVar2.presentFragment(fxaVar4);
                        break;
                    case 22:
                        fxa fxaVar5 = new fxa();
                        fxaVar5.s = (byte) 3;
                        fxaVar5.g0();
                        eVar2.presentFragment(fxaVar5);
                        break;
                    case 23:
                        fxa fxaVar6 = new fxa();
                        fxaVar6.s = (byte) 10;
                        fxaVar6.g0();
                        eVar2.presentFragment(fxaVar6);
                        break;
                    case 24:
                        fxa fxaVar7 = new fxa();
                        fxaVar7.s = (byte) 11;
                        fxaVar7.g0();
                        eVar2.presentFragment(fxaVar7);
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
                        ys8 ys8Var = new ys8(eVar2, 0, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        break;
                }
            }
        });
        n09Var100.h = "tg://settings/appearance/tap-for-next-media";
        final byte b58 = 5;
        n09 n09Var101 = new n09(dv7.x5, kh6.L0(2131746093), "raiseToListenRow", kh6.L0(2131752168), R.drawable.msg2_discussion, new Runnable() { // from class: h09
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
                        op9.o(0, eVar2);
                        break;
                    case 2:
                        op9.o(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 14:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 15:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        fxa fxaVar = new fxa();
                        fxaVar.s = (byte) 6;
                        fxaVar.g0();
                        eVar2.presentFragment(fxaVar);
                        break;
                    case 18:
                        fxa fxaVar2 = new fxa();
                        fxaVar2.s = (byte) 2;
                        fxaVar2.g0();
                        eVar2.presentFragment(fxaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        fxa fxaVar3 = new fxa();
                        fxaVar3.s = (byte) 1;
                        fxaVar3.g0();
                        eVar2.presentFragment(fxaVar3);
                        break;
                    case 21:
                        fxa fxaVar4 = new fxa();
                        fxaVar4.s = (byte) 4;
                        fxaVar4.g0();
                        eVar2.presentFragment(fxaVar4);
                        break;
                    case 22:
                        fxa fxaVar5 = new fxa();
                        fxaVar5.s = (byte) 3;
                        fxaVar5.g0();
                        eVar2.presentFragment(fxaVar5);
                        break;
                    case 23:
                        fxa fxaVar6 = new fxa();
                        fxaVar6.s = (byte) 10;
                        fxaVar6.g0();
                        eVar2.presentFragment(fxaVar6);
                        break;
                    case 24:
                        fxa fxaVar7 = new fxa();
                        fxaVar7.s = (byte) 11;
                        fxaVar7.g0();
                        eVar2.presentFragment(fxaVar7);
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
                        ys8 ys8Var = new ys8(eVar2, 0, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        break;
                }
            }
        });
        n09Var101.h = "tg://settings/data/raise-to-listen";
        final byte b59 = 6;
        n09 n09Var102 = new n09(dv7.g5, kh6.L0(2131746091), "raiseToSpeakRow", kh6.L0(2131752168), R.drawable.msg2_discussion, new Runnable() { // from class: h09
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
                        op9.o(0, eVar2);
                        break;
                    case 2:
                        op9.o(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 14:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 15:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        fxa fxaVar = new fxa();
                        fxaVar.s = (byte) 6;
                        fxaVar.g0();
                        eVar2.presentFragment(fxaVar);
                        break;
                    case 18:
                        fxa fxaVar2 = new fxa();
                        fxaVar2.s = (byte) 2;
                        fxaVar2.g0();
                        eVar2.presentFragment(fxaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        fxa fxaVar3 = new fxa();
                        fxaVar3.s = (byte) 1;
                        fxaVar3.g0();
                        eVar2.presentFragment(fxaVar3);
                        break;
                    case 21:
                        fxa fxaVar4 = new fxa();
                        fxaVar4.s = (byte) 4;
                        fxaVar4.g0();
                        eVar2.presentFragment(fxaVar4);
                        break;
                    case 22:
                        fxa fxaVar5 = new fxa();
                        fxaVar5.s = (byte) 3;
                        fxaVar5.g0();
                        eVar2.presentFragment(fxaVar5);
                        break;
                    case 23:
                        fxa fxaVar6 = new fxa();
                        fxaVar6.s = (byte) 10;
                        fxaVar6.g0();
                        eVar2.presentFragment(fxaVar6);
                        break;
                    case 24:
                        fxa fxaVar7 = new fxa();
                        fxaVar7.s = (byte) 11;
                        fxaVar7.g0();
                        eVar2.presentFragment(fxaVar7);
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
                        ys8 ys8Var = new ys8(eVar2, 0, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        break;
                }
            }
        });
        n09Var102.h = "tg://settings/data/raise-to-speak";
        final byte b60 = 7;
        n09 n09Var103 = new n09(dv7.w5, kh6.L0(2131747098), "pauseOnMediaRow", kh6.L0(2131752168), R.drawable.msg2_discussion, new Runnable() { // from class: h09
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
                        op9.o(0, eVar2);
                        break;
                    case 2:
                        op9.o(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 14:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 15:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        fxa fxaVar = new fxa();
                        fxaVar.s = (byte) 6;
                        fxaVar.g0();
                        eVar2.presentFragment(fxaVar);
                        break;
                    case 18:
                        fxa fxaVar2 = new fxa();
                        fxaVar2.s = (byte) 2;
                        fxaVar2.g0();
                        eVar2.presentFragment(fxaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        fxa fxaVar3 = new fxa();
                        fxaVar3.s = (byte) 1;
                        fxaVar3.g0();
                        eVar2.presentFragment(fxaVar3);
                        break;
                    case 21:
                        fxa fxaVar4 = new fxa();
                        fxaVar4.s = (byte) 4;
                        fxaVar4.g0();
                        eVar2.presentFragment(fxaVar4);
                        break;
                    case 22:
                        fxa fxaVar5 = new fxa();
                        fxaVar5.s = (byte) 3;
                        fxaVar5.g0();
                        eVar2.presentFragment(fxaVar5);
                        break;
                    case 23:
                        fxa fxaVar6 = new fxa();
                        fxaVar6.s = (byte) 10;
                        fxaVar6.g0();
                        eVar2.presentFragment(fxaVar6);
                        break;
                    case 24:
                        fxa fxaVar7 = new fxa();
                        fxaVar7.s = (byte) 11;
                        fxaVar7.g0();
                        eVar2.presentFragment(fxaVar7);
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
                        ys8 ys8Var = new ys8(eVar2, 0, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        break;
                }
            }
        });
        n09Var103.h = "tg://settings/data/pause-music";
        final byte b61 = 9;
        n09 n09Var104 = new n09(dv7.v5, kh6.L0(2131748174), "bluetoothScoRow", kh6.L0(2131752168), R.drawable.msg2_discussion, new Runnable() { // from class: h09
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
                        op9.o(0, eVar2);
                        break;
                    case 2:
                        op9.o(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 14:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 15:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        fxa fxaVar = new fxa();
                        fxaVar.s = (byte) 6;
                        fxaVar.g0();
                        eVar2.presentFragment(fxaVar);
                        break;
                    case 18:
                        fxa fxaVar2 = new fxa();
                        fxaVar2.s = (byte) 2;
                        fxaVar2.g0();
                        eVar2.presentFragment(fxaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        fxa fxaVar3 = new fxa();
                        fxaVar3.s = (byte) 1;
                        fxaVar3.g0();
                        eVar2.presentFragment(fxaVar3);
                        break;
                    case 21:
                        fxa fxaVar4 = new fxa();
                        fxaVar4.s = (byte) 4;
                        fxaVar4.g0();
                        eVar2.presentFragment(fxaVar4);
                        break;
                    case 22:
                        fxa fxaVar5 = new fxa();
                        fxaVar5.s = (byte) 3;
                        fxaVar5.g0();
                        eVar2.presentFragment(fxaVar5);
                        break;
                    case 23:
                        fxa fxaVar6 = new fxa();
                        fxaVar6.s = (byte) 10;
                        fxaVar6.g0();
                        eVar2.presentFragment(fxaVar6);
                        break;
                    case 24:
                        fxa fxaVar7 = new fxa();
                        fxaVar7.s = (byte) 11;
                        fxaVar7.g0();
                        eVar2.presentFragment(fxaVar7);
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
                        ys8 ys8Var = new ys8(eVar2, 0, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        break;
                }
            }
        });
        final byte b62 = 10;
        n09 n09Var105 = new n09(dv7.e5, kh6.L0(2131751396), "directShareRow", kh6.L0(2131752168), R.drawable.msg2_discussion, new Runnable() { // from class: h09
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
                        op9.o(0, eVar2);
                        break;
                    case 2:
                        op9.o(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 14:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 15:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        fxa fxaVar = new fxa();
                        fxaVar.s = (byte) 6;
                        fxaVar.g0();
                        eVar2.presentFragment(fxaVar);
                        break;
                    case 18:
                        fxa fxaVar2 = new fxa();
                        fxaVar2.s = (byte) 2;
                        fxaVar2.g0();
                        eVar2.presentFragment(fxaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        fxa fxaVar3 = new fxa();
                        fxaVar3.s = (byte) 1;
                        fxaVar3.g0();
                        eVar2.presentFragment(fxaVar3);
                        break;
                    case 21:
                        fxa fxaVar4 = new fxa();
                        fxaVar4.s = (byte) 4;
                        fxaVar4.g0();
                        eVar2.presentFragment(fxaVar4);
                        break;
                    case 22:
                        fxa fxaVar5 = new fxa();
                        fxaVar5.s = (byte) 3;
                        fxaVar5.g0();
                        eVar2.presentFragment(fxaVar5);
                        break;
                    case 23:
                        fxa fxaVar6 = new fxa();
                        fxaVar6.s = (byte) 10;
                        fxaVar6.g0();
                        eVar2.presentFragment(fxaVar6);
                        break;
                    case 24:
                        fxa fxaVar7 = new fxa();
                        fxaVar7.s = (byte) 11;
                        fxaVar7.g0();
                        eVar2.presentFragment(fxaVar7);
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
                        ys8 ys8Var = new ys8(eVar2, 0, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        break;
                }
            }
        });
        final byte b63 = 11;
        n09 n09Var106 = new n09(dv7.h5, kh6.L0(2131745296), "sendByEnterRow", kh6.L0(2131752168), R.drawable.msg2_discussion, new Runnable() { // from class: h09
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
                        op9.o(0, eVar2);
                        break;
                    case 2:
                        op9.o(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 14:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 15:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        fxa fxaVar = new fxa();
                        fxaVar.s = (byte) 6;
                        fxaVar.g0();
                        eVar2.presentFragment(fxaVar);
                        break;
                    case 18:
                        fxa fxaVar2 = new fxa();
                        fxaVar2.s = (byte) 2;
                        fxaVar2.g0();
                        eVar2.presentFragment(fxaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        fxa fxaVar3 = new fxa();
                        fxaVar3.s = (byte) 1;
                        fxaVar3.g0();
                        eVar2.presentFragment(fxaVar3);
                        break;
                    case 21:
                        fxa fxaVar4 = new fxa();
                        fxaVar4.s = (byte) 4;
                        fxaVar4.g0();
                        eVar2.presentFragment(fxaVar4);
                        break;
                    case 22:
                        fxa fxaVar5 = new fxa();
                        fxaVar5.s = (byte) 3;
                        fxaVar5.g0();
                        eVar2.presentFragment(fxaVar5);
                        break;
                    case 23:
                        fxa fxaVar6 = new fxa();
                        fxaVar6.s = (byte) 10;
                        fxaVar6.g0();
                        eVar2.presentFragment(fxaVar6);
                        break;
                    case 24:
                        fxa fxaVar7 = new fxa();
                        fxaVar7.s = (byte) 11;
                        fxaVar7.g0();
                        eVar2.presentFragment(fxaVar7);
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
                        ys8 ys8Var = new ys8(eVar2, 0, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        break;
                }
            }
        });
        final byte b64 = 12;
        n09 n09Var107 = new n09(dv7.o5, kh6.L0(2131751325), "distanceRow", kh6.L0(2131752168), R.drawable.msg2_discussion, new Runnable() { // from class: h09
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
                        op9.o(0, eVar2);
                        break;
                    case 2:
                        op9.o(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 14:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 15:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        fxa fxaVar = new fxa();
                        fxaVar.s = (byte) 6;
                        fxaVar.g0();
                        eVar2.presentFragment(fxaVar);
                        break;
                    case 18:
                        fxa fxaVar2 = new fxa();
                        fxaVar2.s = (byte) 2;
                        fxaVar2.g0();
                        eVar2.presentFragment(fxaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        fxa fxaVar3 = new fxa();
                        fxaVar3.s = (byte) 1;
                        fxaVar3.g0();
                        eVar2.presentFragment(fxaVar3);
                        break;
                    case 21:
                        fxa fxaVar4 = new fxa();
                        fxaVar4.s = (byte) 4;
                        fxaVar4.g0();
                        eVar2.presentFragment(fxaVar4);
                        break;
                    case 22:
                        fxa fxaVar5 = new fxa();
                        fxaVar5.s = (byte) 3;
                        fxaVar5.g0();
                        eVar2.presentFragment(fxaVar5);
                        break;
                    case 23:
                        fxa fxaVar6 = new fxa();
                        fxaVar6.s = (byte) 10;
                        fxaVar6.g0();
                        eVar2.presentFragment(fxaVar6);
                        break;
                    case 24:
                        fxa fxaVar7 = new fxa();
                        fxaVar7.s = (byte) 11;
                        fxaVar7.g0();
                        eVar2.presentFragment(fxaVar7);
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
                        ys8 ys8Var = new ys8(eVar2, 0, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        break;
                }
            }
        });
        final byte b65 = 13;
        n09 n09Var108 = new n09(1000, kh6.L0(2131744894), kh6.L0(2131752168), R.drawable.msg2_speech, new Runnable() { // from class: h09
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
                        op9.o(0, eVar2);
                        break;
                    case 2:
                        op9.o(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 14:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 15:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        fxa fxaVar = new fxa();
                        fxaVar.s = (byte) 6;
                        fxaVar.g0();
                        eVar2.presentFragment(fxaVar);
                        break;
                    case 18:
                        fxa fxaVar2 = new fxa();
                        fxaVar2.s = (byte) 2;
                        fxaVar2.g0();
                        eVar2.presentFragment(fxaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        fxa fxaVar3 = new fxa();
                        fxaVar3.s = (byte) 1;
                        fxaVar3.g0();
                        eVar2.presentFragment(fxaVar3);
                        break;
                    case 21:
                        fxa fxaVar4 = new fxa();
                        fxaVar4.s = (byte) 4;
                        fxaVar4.g0();
                        eVar2.presentFragment(fxaVar4);
                        break;
                    case 22:
                        fxa fxaVar5 = new fxa();
                        fxaVar5.s = (byte) 3;
                        fxaVar5.g0();
                        eVar2.presentFragment(fxaVar5);
                        break;
                    case 23:
                        fxa fxaVar6 = new fxa();
                        fxaVar6.s = (byte) 10;
                        fxaVar6.g0();
                        eVar2.presentFragment(fxaVar6);
                        break;
                    case 24:
                        fxa fxaVar7 = new fxa();
                        fxaVar7.s = (byte) 11;
                        fxaVar7.g0();
                        eVar2.presentFragment(fxaVar7);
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
                        ys8 ys8Var = new ys8(eVar2, 0, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        break;
                }
            }
        });
        final byte b66 = 14;
        n09 n09Var109 = new n09(1001, kh6.L0(2131744891), null, kh6.L0(2131752168), kh6.L0(2131744894), R.drawable.msg2_speech, new Runnable() { // from class: h09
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
                        op9.o(0, eVar2);
                        break;
                    case 2:
                        op9.o(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 14:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 15:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        fxa fxaVar = new fxa();
                        fxaVar.s = (byte) 6;
                        fxaVar.g0();
                        eVar2.presentFragment(fxaVar);
                        break;
                    case 18:
                        fxa fxaVar2 = new fxa();
                        fxaVar2.s = (byte) 2;
                        fxaVar2.g0();
                        eVar2.presentFragment(fxaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        fxa fxaVar3 = new fxa();
                        fxaVar3.s = (byte) 1;
                        fxaVar3.g0();
                        eVar2.presentFragment(fxaVar3);
                        break;
                    case 21:
                        fxa fxaVar4 = new fxa();
                        fxaVar4.s = (byte) 4;
                        fxaVar4.g0();
                        eVar2.presentFragment(fxaVar4);
                        break;
                    case 22:
                        fxa fxaVar5 = new fxa();
                        fxaVar5.s = (byte) 3;
                        fxaVar5.g0();
                        eVar2.presentFragment(fxaVar5);
                        break;
                    case 23:
                        fxa fxaVar6 = new fxa();
                        fxaVar6.s = (byte) 10;
                        fxaVar6.g0();
                        eVar2.presentFragment(fxaVar6);
                        break;
                    case 24:
                        fxa fxaVar7 = new fxa();
                        fxaVar7.s = (byte) 11;
                        fxaVar7.g0();
                        eVar2.presentFragment(fxaVar7);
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
                        ys8 ys8Var = new ys8(eVar2, 0, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        break;
                }
            }
        });
        final byte b67 = 15;
        n09 n09Var110 = new n09(1002, kh6.L0(2131744925), null, kh6.L0(2131752168), kh6.L0(2131744894), R.drawable.msg2_speech, new Runnable() { // from class: h09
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
                        op9.o(0, eVar2);
                        break;
                    case 2:
                        op9.o(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 14:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 15:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        fxa fxaVar = new fxa();
                        fxaVar.s = (byte) 6;
                        fxaVar.g0();
                        eVar2.presentFragment(fxaVar);
                        break;
                    case 18:
                        fxa fxaVar2 = new fxa();
                        fxaVar2.s = (byte) 2;
                        fxaVar2.g0();
                        eVar2.presentFragment(fxaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        fxa fxaVar3 = new fxa();
                        fxaVar3.s = (byte) 1;
                        fxaVar3.g0();
                        eVar2.presentFragment(fxaVar3);
                        break;
                    case 21:
                        fxa fxaVar4 = new fxa();
                        fxaVar4.s = (byte) 4;
                        fxaVar4.g0();
                        eVar2.presentFragment(fxaVar4);
                        break;
                    case 22:
                        fxa fxaVar5 = new fxa();
                        fxaVar5.s = (byte) 3;
                        fxaVar5.g0();
                        eVar2.presentFragment(fxaVar5);
                        break;
                    case 23:
                        fxa fxaVar6 = new fxa();
                        fxaVar6.s = (byte) 10;
                        fxaVar6.g0();
                        eVar2.presentFragment(fxaVar6);
                        break;
                    case 24:
                        fxa fxaVar7 = new fxa();
                        fxaVar7.s = (byte) 11;
                        fxaVar7.g0();
                        eVar2.presentFragment(fxaVar7);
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
                        ys8 ys8Var = new ys8(eVar2, 0, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        break;
                }
            }
        });
        final byte b68 = 17;
        n09 n09Var111 = new n09(1003, kh6.L0(2131744899), null, kh6.L0(2131752168), kh6.L0(2131744894), R.drawable.msg2_speech, new Runnable() { // from class: h09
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
                        op9.o(0, eVar2);
                        break;
                    case 2:
                        op9.o(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 14:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 15:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        fxa fxaVar = new fxa();
                        fxaVar.s = (byte) 6;
                        fxaVar.g0();
                        eVar2.presentFragment(fxaVar);
                        break;
                    case 18:
                        fxa fxaVar2 = new fxa();
                        fxaVar2.s = (byte) 2;
                        fxaVar2.g0();
                        eVar2.presentFragment(fxaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        fxa fxaVar3 = new fxa();
                        fxaVar3.s = (byte) 1;
                        fxaVar3.g0();
                        eVar2.presentFragment(fxaVar3);
                        break;
                    case 21:
                        fxa fxaVar4 = new fxa();
                        fxaVar4.s = (byte) 4;
                        fxaVar4.g0();
                        eVar2.presentFragment(fxaVar4);
                        break;
                    case 22:
                        fxa fxaVar5 = new fxa();
                        fxaVar5.s = (byte) 3;
                        fxaVar5.g0();
                        eVar2.presentFragment(fxaVar5);
                        break;
                    case 23:
                        fxa fxaVar6 = new fxa();
                        fxaVar6.s = (byte) 10;
                        fxaVar6.g0();
                        eVar2.presentFragment(fxaVar6);
                        break;
                    case 24:
                        fxa fxaVar7 = new fxa();
                        fxaVar7.s = (byte) 11;
                        fxaVar7.g0();
                        eVar2.presentFragment(fxaVar7);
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
                        ys8 ys8Var = new ys8(eVar2, 0, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        break;
                }
            }
        });
        final byte b69 = 18;
        n09 n09Var112 = new n09(1004, kh6.L0(2131744907), null, kh6.L0(2131752168), kh6.L0(2131744894), R.drawable.msg2_speech, new Runnable() { // from class: h09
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
                        op9.o(0, eVar2);
                        break;
                    case 2:
                        op9.o(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 14:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 15:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        fxa fxaVar = new fxa();
                        fxaVar.s = (byte) 6;
                        fxaVar.g0();
                        eVar2.presentFragment(fxaVar);
                        break;
                    case 18:
                        fxa fxaVar2 = new fxa();
                        fxaVar2.s = (byte) 2;
                        fxaVar2.g0();
                        eVar2.presentFragment(fxaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        fxa fxaVar3 = new fxa();
                        fxaVar3.s = (byte) 1;
                        fxaVar3.g0();
                        eVar2.presentFragment(fxaVar3);
                        break;
                    case 21:
                        fxa fxaVar4 = new fxa();
                        fxaVar4.s = (byte) 4;
                        fxaVar4.g0();
                        eVar2.presentFragment(fxaVar4);
                        break;
                    case 22:
                        fxa fxaVar5 = new fxa();
                        fxaVar5.s = (byte) 3;
                        fxaVar5.g0();
                        eVar2.presentFragment(fxaVar5);
                        break;
                    case 23:
                        fxa fxaVar6 = new fxa();
                        fxaVar6.s = (byte) 10;
                        fxaVar6.g0();
                        eVar2.presentFragment(fxaVar6);
                        break;
                    case 24:
                        fxa fxaVar7 = new fxa();
                        fxaVar7.s = (byte) 11;
                        fxaVar7.g0();
                        eVar2.presentFragment(fxaVar7);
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
                        ys8 ys8Var = new ys8(eVar2, 0, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        break;
                }
            }
        });
        final byte b70 = 20;
        n09 n09Var113 = new n09(1005, kh6.L0(2131744926), null, kh6.L0(2131752168), kh6.L0(2131744894), R.drawable.msg2_speech, new Runnable() { // from class: h09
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
                        op9.o(0, eVar2);
                        break;
                    case 2:
                        op9.o(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 14:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 15:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        fxa fxaVar = new fxa();
                        fxaVar.s = (byte) 6;
                        fxaVar.g0();
                        eVar2.presentFragment(fxaVar);
                        break;
                    case 18:
                        fxa fxaVar2 = new fxa();
                        fxaVar2.s = (byte) 2;
                        fxaVar2.g0();
                        eVar2.presentFragment(fxaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        fxa fxaVar3 = new fxa();
                        fxaVar3.s = (byte) 1;
                        fxaVar3.g0();
                        eVar2.presentFragment(fxaVar3);
                        break;
                    case 21:
                        fxa fxaVar4 = new fxa();
                        fxaVar4.s = (byte) 4;
                        fxaVar4.g0();
                        eVar2.presentFragment(fxaVar4);
                        break;
                    case 22:
                        fxa fxaVar5 = new fxa();
                        fxaVar5.s = (byte) 3;
                        fxaVar5.g0();
                        eVar2.presentFragment(fxaVar5);
                        break;
                    case 23:
                        fxa fxaVar6 = new fxa();
                        fxaVar6.s = (byte) 10;
                        fxaVar6.g0();
                        eVar2.presentFragment(fxaVar6);
                        break;
                    case 24:
                        fxa fxaVar7 = new fxa();
                        fxaVar7.s = (byte) 11;
                        fxaVar7.g0();
                        eVar2.presentFragment(fxaVar7);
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
                        ys8 ys8Var = new ys8(eVar2, 0, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        break;
                }
            }
        });
        final byte b71 = 21;
        n09 n09Var114 = new n09(1006, kh6.L0(2131744924), null, kh6.L0(2131752168), kh6.L0(2131744894), R.drawable.msg2_speech, new Runnable() { // from class: h09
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
                        op9.o(0, eVar2);
                        break;
                    case 2:
                        op9.o(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 14:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 15:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        fxa fxaVar = new fxa();
                        fxaVar.s = (byte) 6;
                        fxaVar.g0();
                        eVar2.presentFragment(fxaVar);
                        break;
                    case 18:
                        fxa fxaVar2 = new fxa();
                        fxaVar2.s = (byte) 2;
                        fxaVar2.g0();
                        eVar2.presentFragment(fxaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        fxa fxaVar3 = new fxa();
                        fxaVar3.s = (byte) 1;
                        fxaVar3.g0();
                        eVar2.presentFragment(fxaVar3);
                        break;
                    case 21:
                        fxa fxaVar4 = new fxa();
                        fxaVar4.s = (byte) 4;
                        fxaVar4.g0();
                        eVar2.presentFragment(fxaVar4);
                        break;
                    case 22:
                        fxa fxaVar5 = new fxa();
                        fxaVar5.s = (byte) 3;
                        fxaVar5.g0();
                        eVar2.presentFragment(fxaVar5);
                        break;
                    case 23:
                        fxa fxaVar6 = new fxa();
                        fxaVar6.s = (byte) 10;
                        fxaVar6.g0();
                        eVar2.presentFragment(fxaVar6);
                        break;
                    case 24:
                        fxa fxaVar7 = new fxa();
                        fxaVar7.s = (byte) 11;
                        fxaVar7.g0();
                        eVar2.presentFragment(fxaVar7);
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
                        ys8 ys8Var = new ys8(eVar2, 0, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        break;
                }
            }
        });
        final byte b72 = 22;
        n09 n09Var115 = new n09(1007, kh6.L0(2131744868), null, kh6.L0(2131752168), kh6.L0(2131744894), R.drawable.msg2_speech, new Runnable() { // from class: h09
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
                        op9.o(0, eVar2);
                        break;
                    case 2:
                        op9.o(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 14:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 15:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        fxa fxaVar = new fxa();
                        fxaVar.s = (byte) 6;
                        fxaVar.g0();
                        eVar2.presentFragment(fxaVar);
                        break;
                    case 18:
                        fxa fxaVar2 = new fxa();
                        fxaVar2.s = (byte) 2;
                        fxaVar2.g0();
                        eVar2.presentFragment(fxaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        fxa fxaVar3 = new fxa();
                        fxaVar3.s = (byte) 1;
                        fxaVar3.g0();
                        eVar2.presentFragment(fxaVar3);
                        break;
                    case 21:
                        fxa fxaVar4 = new fxa();
                        fxaVar4.s = (byte) 4;
                        fxaVar4.g0();
                        eVar2.presentFragment(fxaVar4);
                        break;
                    case 22:
                        fxa fxaVar5 = new fxa();
                        fxaVar5.s = (byte) 3;
                        fxaVar5.g0();
                        eVar2.presentFragment(fxaVar5);
                        break;
                    case 23:
                        fxa fxaVar6 = new fxa();
                        fxaVar6.s = (byte) 10;
                        fxaVar6.g0();
                        eVar2.presentFragment(fxaVar6);
                        break;
                    case 24:
                        fxa fxaVar7 = new fxa();
                        fxaVar7.s = (byte) 11;
                        fxaVar7.g0();
                        eVar2.presentFragment(fxaVar7);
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
                        ys8 ys8Var = new ys8(eVar2, 0, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        break;
                }
            }
        });
        final byte b73 = 23;
        n09 n09Var116 = new n09(1008, kh6.L0(2131744866), null, kh6.L0(2131752168), kh6.L0(2131744894), R.drawable.msg2_speech, new Runnable() { // from class: h09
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
                        op9.o(0, eVar2);
                        break;
                    case 2:
                        op9.o(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 14:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 15:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        fxa fxaVar = new fxa();
                        fxaVar.s = (byte) 6;
                        fxaVar.g0();
                        eVar2.presentFragment(fxaVar);
                        break;
                    case 18:
                        fxa fxaVar2 = new fxa();
                        fxaVar2.s = (byte) 2;
                        fxaVar2.g0();
                        eVar2.presentFragment(fxaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        fxa fxaVar3 = new fxa();
                        fxaVar3.s = (byte) 1;
                        fxaVar3.g0();
                        eVar2.presentFragment(fxaVar3);
                        break;
                    case 21:
                        fxa fxaVar4 = new fxa();
                        fxaVar4.s = (byte) 4;
                        fxaVar4.g0();
                        eVar2.presentFragment(fxaVar4);
                        break;
                    case 22:
                        fxa fxaVar5 = new fxa();
                        fxaVar5.s = (byte) 3;
                        fxaVar5.g0();
                        eVar2.presentFragment(fxaVar5);
                        break;
                    case 23:
                        fxa fxaVar6 = new fxa();
                        fxaVar6.s = (byte) 10;
                        fxaVar6.g0();
                        eVar2.presentFragment(fxaVar6);
                        break;
                    case 24:
                        fxa fxaVar7 = new fxa();
                        fxaVar7.s = (byte) 11;
                        fxaVar7.g0();
                        eVar2.presentFragment(fxaVar7);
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
                        ys8 ys8Var = new ys8(eVar2, 0, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        break;
                }
            }
        });
        final byte b74 = 24;
        n09 n09Var117 = new n09(1009, kh6.L0(2131744870), null, kh6.L0(2131752168), kh6.L0(2131744894), R.drawable.msg2_speech, new Runnable() { // from class: h09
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
                        op9.o(0, eVar2);
                        break;
                    case 2:
                        op9.o(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 14:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 15:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        fxa fxaVar = new fxa();
                        fxaVar.s = (byte) 6;
                        fxaVar.g0();
                        eVar2.presentFragment(fxaVar);
                        break;
                    case 18:
                        fxa fxaVar2 = new fxa();
                        fxaVar2.s = (byte) 2;
                        fxaVar2.g0();
                        eVar2.presentFragment(fxaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        fxa fxaVar3 = new fxa();
                        fxaVar3.s = (byte) 1;
                        fxaVar3.g0();
                        eVar2.presentFragment(fxaVar3);
                        break;
                    case 21:
                        fxa fxaVar4 = new fxa();
                        fxaVar4.s = (byte) 4;
                        fxaVar4.g0();
                        eVar2.presentFragment(fxaVar4);
                        break;
                    case 22:
                        fxa fxaVar5 = new fxa();
                        fxaVar5.s = (byte) 3;
                        fxaVar5.g0();
                        eVar2.presentFragment(fxaVar5);
                        break;
                    case 23:
                        fxa fxaVar6 = new fxa();
                        fxaVar6.s = (byte) 10;
                        fxaVar6.g0();
                        eVar2.presentFragment(fxaVar6);
                        break;
                    case 24:
                        fxa fxaVar7 = new fxa();
                        fxaVar7.s = (byte) 11;
                        fxaVar7.g0();
                        eVar2.presentFragment(fxaVar7);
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
                        ys8 ys8Var = new ys8(eVar2, 0, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        break;
                }
            }
        });
        final byte b75 = 25;
        n09 n09Var118 = new n09(600, kh6.L0(2131744447), R.drawable.msg2_sticker, new Runnable() { // from class: h09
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
                        op9.o(0, eVar2);
                        break;
                    case 2:
                        op9.o(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 14:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 15:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        fxa fxaVar = new fxa();
                        fxaVar.s = (byte) 6;
                        fxaVar.g0();
                        eVar2.presentFragment(fxaVar);
                        break;
                    case 18:
                        fxa fxaVar2 = new fxa();
                        fxaVar2.s = (byte) 2;
                        fxaVar2.g0();
                        eVar2.presentFragment(fxaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        fxa fxaVar3 = new fxa();
                        fxaVar3.s = (byte) 1;
                        fxaVar3.g0();
                        eVar2.presentFragment(fxaVar3);
                        break;
                    case 21:
                        fxa fxaVar4 = new fxa();
                        fxaVar4.s = (byte) 4;
                        fxaVar4.g0();
                        eVar2.presentFragment(fxaVar4);
                        break;
                    case 22:
                        fxa fxaVar5 = new fxa();
                        fxaVar5.s = (byte) 3;
                        fxaVar5.g0();
                        eVar2.presentFragment(fxaVar5);
                        break;
                    case 23:
                        fxa fxaVar6 = new fxa();
                        fxaVar6.s = (byte) 10;
                        fxaVar6.g0();
                        eVar2.presentFragment(fxaVar6);
                        break;
                    case 24:
                        fxa fxaVar7 = new fxa();
                        fxaVar7.s = (byte) 11;
                        fxaVar7.g0();
                        eVar2.presentFragment(fxaVar7);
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
                        ys8 ys8Var = new ys8(eVar2, 0, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        break;
                }
            }
        });
        n09Var118.h = "tg://settings/appearance/stickers-and-emoji";
        final byte b76 = 26;
        n09 n09Var119 = new n09(601, kh6.L0(2131743988), "suggestRow", kh6.L0(2131744447), R.drawable.msg2_sticker, new Runnable() { // from class: h09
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
                        op9.o(0, eVar2);
                        break;
                    case 2:
                        op9.o(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 14:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 15:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        fxa fxaVar = new fxa();
                        fxaVar.s = (byte) 6;
                        fxaVar.g0();
                        eVar2.presentFragment(fxaVar);
                        break;
                    case 18:
                        fxa fxaVar2 = new fxa();
                        fxaVar2.s = (byte) 2;
                        fxaVar2.g0();
                        eVar2.presentFragment(fxaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        fxa fxaVar3 = new fxa();
                        fxaVar3.s = (byte) 1;
                        fxaVar3.g0();
                        eVar2.presentFragment(fxaVar3);
                        break;
                    case 21:
                        fxa fxaVar4 = new fxa();
                        fxaVar4.s = (byte) 4;
                        fxaVar4.g0();
                        eVar2.presentFragment(fxaVar4);
                        break;
                    case 22:
                        fxa fxaVar5 = new fxa();
                        fxaVar5.s = (byte) 3;
                        fxaVar5.g0();
                        eVar2.presentFragment(fxaVar5);
                        break;
                    case 23:
                        fxa fxaVar6 = new fxa();
                        fxaVar6.s = (byte) 10;
                        fxaVar6.g0();
                        eVar2.presentFragment(fxaVar6);
                        break;
                    case 24:
                        fxa fxaVar7 = new fxa();
                        fxaVar7.s = (byte) 11;
                        fxaVar7.g0();
                        eVar2.presentFragment(fxaVar7);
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
                        ys8 ys8Var = new ys8(eVar2, 0, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        break;
                }
            }
        });
        final byte b77 = 27;
        n09 n09Var120 = new n09(602, kh6.L0(2131750791), "featuredStickersHeaderRow", kh6.L0(2131744447), R.drawable.msg2_sticker, new Runnable() { // from class: h09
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
                        op9.o(0, eVar2);
                        break;
                    case 2:
                        op9.o(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 14:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 15:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        fxa fxaVar = new fxa();
                        fxaVar.s = (byte) 6;
                        fxaVar.g0();
                        eVar2.presentFragment(fxaVar);
                        break;
                    case 18:
                        fxa fxaVar2 = new fxa();
                        fxaVar2.s = (byte) 2;
                        fxaVar2.g0();
                        eVar2.presentFragment(fxaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        fxa fxaVar3 = new fxa();
                        fxaVar3.s = (byte) 1;
                        fxaVar3.g0();
                        eVar2.presentFragment(fxaVar3);
                        break;
                    case 21:
                        fxa fxaVar4 = new fxa();
                        fxaVar4.s = (byte) 4;
                        fxaVar4.g0();
                        eVar2.presentFragment(fxaVar4);
                        break;
                    case 22:
                        fxa fxaVar5 = new fxa();
                        fxaVar5.s = (byte) 3;
                        fxaVar5.g0();
                        eVar2.presentFragment(fxaVar5);
                        break;
                    case 23:
                        fxa fxaVar6 = new fxa();
                        fxaVar6.s = (byte) 10;
                        fxaVar6.g0();
                        eVar2.presentFragment(fxaVar6);
                        break;
                    case 24:
                        fxa fxaVar7 = new fxa();
                        fxaVar7.s = (byte) 11;
                        fxaVar7.g0();
                        eVar2.presentFragment(fxaVar7);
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
                        ys8 ys8Var = new ys8(eVar2, 0, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        break;
                }
            }
        });
        final byte b78 = 5;
        n09 n09Var121 = new n09(603, kh6.L0(2131748414), null, kh6.L0(2131744447), R.drawable.msg2_sticker, new Runnable() { // from class: i09
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b78;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        ys8 ys8Var = new ys8(eVar2, 11, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        break;
                    case 1:
                        ys8 ys8Var2 = new ys8(eVar2, 1, false);
                        ys8Var2.A0();
                        eVar2.showDialog(ys8Var2);
                        break;
                    case 2:
                        ys8 ys8Var3 = new ys8(eVar2, 2, false);
                        ys8Var3.A0();
                        eVar2.showDialog(ys8Var3);
                        break;
                    case 3:
                        ys8 ys8Var4 = new ys8(eVar2, 8, false);
                        ys8Var4.A0();
                        eVar2.showDialog(ys8Var4);
                        break;
                    case 4:
                        ys8 ys8Var5 = new ys8(eVar2, 3, false);
                        ys8Var5.A0();
                        eVar2.showDialog(ys8Var5);
                        break;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 6:
                        ys8 ys8Var6 = new ys8(eVar2, 4, false);
                        ys8Var6.A0();
                        eVar2.showDialog(ys8Var6);
                        break;
                    case 7:
                        ys8 ys8Var7 = new ys8(eVar2, 5, false);
                        ys8Var7.A0();
                        eVar2.showDialog(ys8Var7);
                        break;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        ys8 ys8Var8 = new ys8(eVar2, 9, false);
                        ys8Var8.A0();
                        eVar2.showDialog(ys8Var8);
                        break;
                    case 10:
                        ys8 ys8Var9 = new ys8(eVar2, 6, false);
                        ys8Var9.A0();
                        eVar2.showDialog(ys8Var9);
                        break;
                    case 11:
                        ys8 ys8Var10 = new ys8(eVar2, 7, false);
                        ys8Var10.A0();
                        eVar2.showDialog(ys8Var10);
                        break;
                    case 12:
                        ys8 ys8Var11 = new ys8(eVar2, 10, false);
                        ys8Var11.A0();
                        eVar2.showDialog(ys8Var11);
                        break;
                    case 13:
                        ys8 ys8Var12 = new ys8(eVar2, 12, false);
                        ys8Var12.A0();
                        eVar2.showDialog(ys8Var12);
                        break;
                    case 14:
                        eVar2.presentFragment(new je6());
                        break;
                    case 15:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.a0(3);
                        break;
                    case 16:
                        eVar2.presentFragment(new ft(0));
                        break;
                    case 17:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.b0(3);
                        je6Var2.a0(1);
                        break;
                    case 18:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.b0(3);
                        je6Var3.a0(2);
                        break;
                    case 19:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(28700);
                        break;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 21:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        je6Var5.b0(28700);
                        je6Var5.a0(16388);
                        break;
                    case 22:
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(28700);
                        je6Var6.a0(8200);
                        break;
                    case 23:
                        je6 je6Var7 = new je6();
                        eVar2.presentFragment(je6Var7);
                        je6Var7.b0(28700);
                        je6Var7.a0(4112);
                        break;
                    case 24:
                        je6 je6Var8 = new je6();
                        eVar2.presentFragment(je6Var8);
                        je6Var8.a0(360928);
                        break;
                    case 25:
                        je6 je6Var9 = new je6();
                        eVar2.presentFragment(je6Var9);
                        je6Var9.b0(360928);
                        je6Var9.a0(32);
                        break;
                    case 26:
                        je6 je6Var10 = new je6();
                        eVar2.presentFragment(je6Var10);
                        je6Var10.b0(360928);
                        je6Var10.a0(64);
                        break;
                    case 27:
                        eVar2.presentFragment(new ft(1));
                        break;
                    case 28:
                        je6 je6Var11 = new je6();
                        eVar2.presentFragment(je6Var11);
                        je6Var11.b0(360928);
                        je6Var11.a0(128);
                        break;
                    default:
                        je6 je6Var12 = new je6();
                        eVar2.presentFragment(je6Var12);
                        je6Var12.b0(360928);
                        je6Var12.a0(256);
                        break;
                }
            }
        });
        final byte b79 = 16;
        n09 n09Var122 = new n09(604, kh6.L0(2131754113), null, kh6.L0(2131744447), R.drawable.msg2_sticker, new Runnable() { // from class: i09
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b79;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        ys8 ys8Var = new ys8(eVar2, 11, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        break;
                    case 1:
                        ys8 ys8Var2 = new ys8(eVar2, 1, false);
                        ys8Var2.A0();
                        eVar2.showDialog(ys8Var2);
                        break;
                    case 2:
                        ys8 ys8Var3 = new ys8(eVar2, 2, false);
                        ys8Var3.A0();
                        eVar2.showDialog(ys8Var3);
                        break;
                    case 3:
                        ys8 ys8Var4 = new ys8(eVar2, 8, false);
                        ys8Var4.A0();
                        eVar2.showDialog(ys8Var4);
                        break;
                    case 4:
                        ys8 ys8Var5 = new ys8(eVar2, 3, false);
                        ys8Var5.A0();
                        eVar2.showDialog(ys8Var5);
                        break;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 6:
                        ys8 ys8Var6 = new ys8(eVar2, 4, false);
                        ys8Var6.A0();
                        eVar2.showDialog(ys8Var6);
                        break;
                    case 7:
                        ys8 ys8Var7 = new ys8(eVar2, 5, false);
                        ys8Var7.A0();
                        eVar2.showDialog(ys8Var7);
                        break;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        ys8 ys8Var8 = new ys8(eVar2, 9, false);
                        ys8Var8.A0();
                        eVar2.showDialog(ys8Var8);
                        break;
                    case 10:
                        ys8 ys8Var9 = new ys8(eVar2, 6, false);
                        ys8Var9.A0();
                        eVar2.showDialog(ys8Var9);
                        break;
                    case 11:
                        ys8 ys8Var10 = new ys8(eVar2, 7, false);
                        ys8Var10.A0();
                        eVar2.showDialog(ys8Var10);
                        break;
                    case 12:
                        ys8 ys8Var11 = new ys8(eVar2, 10, false);
                        ys8Var11.A0();
                        eVar2.showDialog(ys8Var11);
                        break;
                    case 13:
                        ys8 ys8Var12 = new ys8(eVar2, 12, false);
                        ys8Var12.A0();
                        eVar2.showDialog(ys8Var12);
                        break;
                    case 14:
                        eVar2.presentFragment(new je6());
                        break;
                    case 15:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.a0(3);
                        break;
                    case 16:
                        eVar2.presentFragment(new ft(0));
                        break;
                    case 17:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.b0(3);
                        je6Var2.a0(1);
                        break;
                    case 18:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.b0(3);
                        je6Var3.a0(2);
                        break;
                    case 19:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(28700);
                        break;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 21:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        je6Var5.b0(28700);
                        je6Var5.a0(16388);
                        break;
                    case 22:
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(28700);
                        je6Var6.a0(8200);
                        break;
                    case 23:
                        je6 je6Var7 = new je6();
                        eVar2.presentFragment(je6Var7);
                        je6Var7.b0(28700);
                        je6Var7.a0(4112);
                        break;
                    case 24:
                        je6 je6Var8 = new je6();
                        eVar2.presentFragment(je6Var8);
                        je6Var8.a0(360928);
                        break;
                    case 25:
                        je6 je6Var9 = new je6();
                        eVar2.presentFragment(je6Var9);
                        je6Var9.b0(360928);
                        je6Var9.a0(32);
                        break;
                    case 26:
                        je6 je6Var10 = new je6();
                        eVar2.presentFragment(je6Var10);
                        je6Var10.b0(360928);
                        je6Var10.a0(64);
                        break;
                    case 27:
                        eVar2.presentFragment(new ft(1));
                        break;
                    case 28:
                        je6 je6Var11 = new je6();
                        eVar2.presentFragment(je6Var11);
                        je6Var11.b0(360928);
                        je6Var11.a0(128);
                        break;
                    default:
                        je6 je6Var12 = new je6();
                        eVar2.presentFragment(je6Var12);
                        je6Var12.b0(360928);
                        je6Var12.a0(256);
                        break;
                }
            }
        });
        n09Var122.h = "tg://settings/appearance/stickers-and-emoji/archived";
        final byte b80 = 27;
        n09 n09Var123 = new n09(605, kh6.L0(2131754118), null, kh6.L0(2131744447), R.drawable.msg2_sticker, new Runnable() { // from class: i09
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b80;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        ys8 ys8Var = new ys8(eVar2, 11, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        break;
                    case 1:
                        ys8 ys8Var2 = new ys8(eVar2, 1, false);
                        ys8Var2.A0();
                        eVar2.showDialog(ys8Var2);
                        break;
                    case 2:
                        ys8 ys8Var3 = new ys8(eVar2, 2, false);
                        ys8Var3.A0();
                        eVar2.showDialog(ys8Var3);
                        break;
                    case 3:
                        ys8 ys8Var4 = new ys8(eVar2, 8, false);
                        ys8Var4.A0();
                        eVar2.showDialog(ys8Var4);
                        break;
                    case 4:
                        ys8 ys8Var5 = new ys8(eVar2, 3, false);
                        ys8Var5.A0();
                        eVar2.showDialog(ys8Var5);
                        break;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 6:
                        ys8 ys8Var6 = new ys8(eVar2, 4, false);
                        ys8Var6.A0();
                        eVar2.showDialog(ys8Var6);
                        break;
                    case 7:
                        ys8 ys8Var7 = new ys8(eVar2, 5, false);
                        ys8Var7.A0();
                        eVar2.showDialog(ys8Var7);
                        break;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        ys8 ys8Var8 = new ys8(eVar2, 9, false);
                        ys8Var8.A0();
                        eVar2.showDialog(ys8Var8);
                        break;
                    case 10:
                        ys8 ys8Var9 = new ys8(eVar2, 6, false);
                        ys8Var9.A0();
                        eVar2.showDialog(ys8Var9);
                        break;
                    case 11:
                        ys8 ys8Var10 = new ys8(eVar2, 7, false);
                        ys8Var10.A0();
                        eVar2.showDialog(ys8Var10);
                        break;
                    case 12:
                        ys8 ys8Var11 = new ys8(eVar2, 10, false);
                        ys8Var11.A0();
                        eVar2.showDialog(ys8Var11);
                        break;
                    case 13:
                        ys8 ys8Var12 = new ys8(eVar2, 12, false);
                        ys8Var12.A0();
                        eVar2.showDialog(ys8Var12);
                        break;
                    case 14:
                        eVar2.presentFragment(new je6());
                        break;
                    case 15:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.a0(3);
                        break;
                    case 16:
                        eVar2.presentFragment(new ft(0));
                        break;
                    case 17:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.b0(3);
                        je6Var2.a0(1);
                        break;
                    case 18:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.b0(3);
                        je6Var3.a0(2);
                        break;
                    case 19:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(28700);
                        break;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 21:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        je6Var5.b0(28700);
                        je6Var5.a0(16388);
                        break;
                    case 22:
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(28700);
                        je6Var6.a0(8200);
                        break;
                    case 23:
                        je6 je6Var7 = new je6();
                        eVar2.presentFragment(je6Var7);
                        je6Var7.b0(28700);
                        je6Var7.a0(4112);
                        break;
                    case 24:
                        je6 je6Var8 = new je6();
                        eVar2.presentFragment(je6Var8);
                        je6Var8.a0(360928);
                        break;
                    case 25:
                        je6 je6Var9 = new je6();
                        eVar2.presentFragment(je6Var9);
                        je6Var9.b0(360928);
                        je6Var9.a0(32);
                        break;
                    case 26:
                        je6 je6Var10 = new je6();
                        eVar2.presentFragment(je6Var10);
                        je6Var10.b0(360928);
                        je6Var10.a0(64);
                        break;
                    case 27:
                        eVar2.presentFragment(new ft(1));
                        break;
                    case 28:
                        je6 je6Var11 = new je6();
                        eVar2.presentFragment(je6Var11);
                        je6Var11.b0(360928);
                        je6Var11.a0(128);
                        break;
                    default:
                        je6 je6Var12 = new je6();
                        eVar2.presentFragment(je6Var12);
                        je6Var12.b0(360928);
                        je6Var12.a0(256);
                        break;
                }
            }
        });
        final byte b81 = 8;
        n09 n09Var124 = new n09(606, kh6.L0(2131748769), "largeEmojiRow", kh6.L0(2131744447), R.drawable.msg2_sticker, new Runnable() { // from class: j09
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b81;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.b0(360928);
                        je6Var.a0(32768);
                        break;
                    case 1:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.a0(1024);
                        break;
                    case 4:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(2048);
                        break;
                    case 5:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        while (true) {
                            ArrayList arrayList = je6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((de6) arrayList.get(i)).f) {
                                je6Var5.b.j1(new qh(je6Var5, i, (byte) 11));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        break;
                    case 11:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131743826, null));
                        break;
                    case 12:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131746449, null));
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
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(3);
                        je6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        xv8 xv8Var = new xv8();
                        xv8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(xv8Var);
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
        n09Var124.h = "tg://settings/appearance/stickers-and-emoji/emoji/large";
        final byte b82 = 18;
        n09 n09Var125 = new n09(607, kh6.L0(2131748457), null, kh6.L0(2131746734), kh6.L0(2131748585), R.drawable.msg2_battery, new Runnable() { // from class: j09
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b82;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.b0(360928);
                        je6Var.a0(32768);
                        break;
                    case 1:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.a0(1024);
                        break;
                    case 4:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(2048);
                        break;
                    case 5:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        while (true) {
                            ArrayList arrayList = je6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((de6) arrayList.get(i)).f) {
                                je6Var5.b.j1(new qh(je6Var5, i, (byte) 11));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        break;
                    case 11:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131743826, null));
                        break;
                    case 12:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131746449, null));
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
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(3);
                        je6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        xv8 xv8Var = new xv8();
                        xv8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(xv8Var);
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
        n09 n09Var126 = new n09(608, kh6.L0(2131751154), null, kh6.L0(2131744447), R.drawable.input_smile, new Runnable() { // from class: j09
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b83;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.b0(360928);
                        je6Var.a0(32768);
                        break;
                    case 1:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.a0(1024);
                        break;
                    case 4:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(2048);
                        break;
                    case 5:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        while (true) {
                            ArrayList arrayList = je6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((de6) arrayList.get(i)).f) {
                                je6Var5.b.j1(new qh(je6Var5, i, (byte) 11));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        break;
                    case 11:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131743826, null));
                        break;
                    case 12:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131746449, null));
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
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(3);
                        je6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        xv8 xv8Var = new xv8();
                        xv8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(xv8Var);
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
        n09Var126.h = "tg://settings/appearance/stickers-and-emoji/emoji";
        final byte b84 = 9;
        n09 n09Var127 = new n09(609, kh6.L0(2131744002), "suggestAnimatedEmojiRow", kh6.L0(2131744447), kh6.L0(2131751154), R.drawable.input_smile, new Runnable() { // from class: l09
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
                        eVar2.presentFragment(new i81());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new i81());
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new jb3());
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
                    } else if (njc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new nn6(i));
                }
            }
        });
        n09Var127.h = "tg://settings/appearance/stickers-and-emoji/emoji/suggest";
        final byte b85 = 20;
        n09 n09Var128 = new n09(610, kh6.L0(2131750793), "featuredStickersHeaderRow", kh6.L0(2131744447), kh6.L0(2131751154), R.drawable.input_smile, new Runnable() { // from class: l09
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
                        eVar2.presentFragment(new i81());
                        return;
                    case 19:
                        eVar2.presentFragment(new i81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new i81());
                        return;
                    case 22:
                        eVar2.presentFragment(new i81());
                        return;
                    case 23:
                        eVar2.presentFragment(new jb3());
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
                    } else if (njc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new nn6(i));
                }
            }
        });
        n09 n09Var129 = new n09(611, kh6.L0(2131751308), null, kh6.L0(2131744447), R.drawable.msg2_sticker, new m09(eVar, (byte) 1));
        n09Var129.h = "tg://settings/appearance/stickers-and-emoji/emoji/quick-reaction";
        n09 n09Var130 = new n09(700, kh6.L0(2131750649), null, R.drawable.msg2_folder, new jx1(eVar, (byte) 16));
        n09Var130.h = "tg://settings/folders";
        final byte b86 = 8;
        n09 n09Var131 = new n09(701, kh6.L0(2131751674), "createFilterRow", kh6.L0(2131750649), R.drawable.msg2_folder, new Runnable() { // from class: h09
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
                        op9.o(0, eVar2);
                        break;
                    case 2:
                        op9.o(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 14:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 15:
                        eVar2.presentFragment(new fxa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        fxa fxaVar = new fxa();
                        fxaVar.s = (byte) 6;
                        fxaVar.g0();
                        eVar2.presentFragment(fxaVar);
                        break;
                    case 18:
                        fxa fxaVar2 = new fxa();
                        fxaVar2.s = (byte) 2;
                        fxaVar2.g0();
                        eVar2.presentFragment(fxaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        fxa fxaVar3 = new fxa();
                        fxaVar3.s = (byte) 1;
                        fxaVar3.g0();
                        eVar2.presentFragment(fxaVar3);
                        break;
                    case 21:
                        fxa fxaVar4 = new fxa();
                        fxaVar4.s = (byte) 4;
                        fxaVar4.g0();
                        eVar2.presentFragment(fxaVar4);
                        break;
                    case 22:
                        fxa fxaVar5 = new fxa();
                        fxaVar5.s = (byte) 3;
                        fxaVar5.g0();
                        eVar2.presentFragment(fxaVar5);
                        break;
                    case 23:
                        fxa fxaVar6 = new fxa();
                        fxaVar6.s = (byte) 10;
                        fxaVar6.g0();
                        eVar2.presentFragment(fxaVar6);
                        break;
                    case 24:
                        fxa fxaVar7 = new fxa();
                        fxaVar7.s = (byte) 11;
                        fxaVar7.g0();
                        eVar2.presentFragment(fxaVar7);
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
                        ys8 ys8Var = new ys8(eVar2, 0, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        break;
                }
            }
        });
        n09Var131.h = "tg://settings/folders/create";
        if (F(currentAccount, -1)) {
            n09Var5 = n09Var131;
            n09Var6 = n09Var122;
            n09Var7 = n09Var124;
            final byte b87 = 19;
            n09Var8 = n09Var126;
            n09Var9 = new n09(800, kh6.L0(2131743817), R.drawable.msg_settings_premium, new Runnable() { // from class: h09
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
                            op9.o(0, eVar2);
                            break;
                        case 2:
                            op9.o(1, eVar2);
                            break;
                        case 4:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 8:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 13:
                            eVar2.presentFragment(new fxa());
                            break;
                        case 14:
                            eVar2.presentFragment(new fxa());
                            break;
                        case 15:
                            eVar2.presentFragment(new fxa());
                            break;
                        case 16:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 17:
                            fxa fxaVar = new fxa();
                            fxaVar.s = (byte) 6;
                            fxaVar.g0();
                            eVar2.presentFragment(fxaVar);
                            break;
                        case 18:
                            fxa fxaVar2 = new fxa();
                            fxaVar2.s = (byte) 2;
                            fxaVar2.g0();
                            eVar2.presentFragment(fxaVar2);
                            break;
                        case 19:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            break;
                        case 20:
                            fxa fxaVar3 = new fxa();
                            fxaVar3.s = (byte) 1;
                            fxaVar3.g0();
                            eVar2.presentFragment(fxaVar3);
                            break;
                        case 21:
                            fxa fxaVar4 = new fxa();
                            fxaVar4.s = (byte) 4;
                            fxaVar4.g0();
                            eVar2.presentFragment(fxaVar4);
                            break;
                        case 22:
                            fxa fxaVar5 = new fxa();
                            fxaVar5.s = (byte) 3;
                            fxaVar5.g0();
                            eVar2.presentFragment(fxaVar5);
                            break;
                        case 23:
                            fxa fxaVar6 = new fxa();
                            fxaVar6.s = (byte) 10;
                            fxaVar6.g0();
                            eVar2.presentFragment(fxaVar6);
                            break;
                        case 24:
                            fxa fxaVar7 = new fxa();
                            fxaVar7.s = (byte) 11;
                            fxaVar7.g0();
                            eVar2.presentFragment(fxaVar7);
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
                            ys8 ys8Var = new ys8(eVar2, 0, false);
                            ys8Var.A0();
                            eVar2.showDialog(ys8Var);
                            break;
                    }
                }
            });
        } else {
            n09Var5 = n09Var131;
            n09Var6 = n09Var122;
            n09Var7 = n09Var124;
            n09Var8 = n09Var126;
            n09Var9 = null;
        }
        if (F(currentAccount, 0)) {
            final byte b88 = 29;
            n09Var10 = new n09(801, kh6.L0(2131746666), kh6.L0(2131743817), R.drawable.msg_settings_premium, new Runnable() { // from class: h09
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
                            op9.o(0, eVar2);
                            break;
                        case 2:
                            op9.o(1, eVar2);
                            break;
                        case 4:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 8:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 13:
                            eVar2.presentFragment(new fxa());
                            break;
                        case 14:
                            eVar2.presentFragment(new fxa());
                            break;
                        case 15:
                            eVar2.presentFragment(new fxa());
                            break;
                        case 16:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 17:
                            fxa fxaVar = new fxa();
                            fxaVar.s = (byte) 6;
                            fxaVar.g0();
                            eVar2.presentFragment(fxaVar);
                            break;
                        case 18:
                            fxa fxaVar2 = new fxa();
                            fxaVar2.s = (byte) 2;
                            fxaVar2.g0();
                            eVar2.presentFragment(fxaVar2);
                            break;
                        case 19:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            break;
                        case 20:
                            fxa fxaVar3 = new fxa();
                            fxaVar3.s = (byte) 1;
                            fxaVar3.g0();
                            eVar2.presentFragment(fxaVar3);
                            break;
                        case 21:
                            fxa fxaVar4 = new fxa();
                            fxaVar4.s = (byte) 4;
                            fxaVar4.g0();
                            eVar2.presentFragment(fxaVar4);
                            break;
                        case 22:
                            fxa fxaVar5 = new fxa();
                            fxaVar5.s = (byte) 3;
                            fxaVar5.g0();
                            eVar2.presentFragment(fxaVar5);
                            break;
                        case 23:
                            fxa fxaVar6 = new fxa();
                            fxaVar6.s = (byte) 10;
                            fxaVar6.g0();
                            eVar2.presentFragment(fxaVar6);
                            break;
                        case 24:
                            fxa fxaVar7 = new fxa();
                            fxaVar7.s = (byte) 11;
                            fxaVar7.g0();
                            eVar2.presentFragment(fxaVar7);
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
                            ys8 ys8Var = new ys8(eVar2, 0, false);
                            ys8Var.A0();
                            eVar2.showDialog(ys8Var);
                            break;
                    }
                }
            });
        } else {
            n09Var10 = null;
        }
        if (F(currentAccount, 11)) {
            final byte b89 = 0;
            n09Var11 = new n09(802, kh6.L0(2131746675), kh6.L0(2131743817), R.drawable.msg_settings_premium, new Runnable() { // from class: i09
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b89;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            ys8 ys8Var = new ys8(eVar2, 11, false);
                            ys8Var.A0();
                            eVar2.showDialog(ys8Var);
                            break;
                        case 1:
                            ys8 ys8Var2 = new ys8(eVar2, 1, false);
                            ys8Var2.A0();
                            eVar2.showDialog(ys8Var2);
                            break;
                        case 2:
                            ys8 ys8Var3 = new ys8(eVar2, 2, false);
                            ys8Var3.A0();
                            eVar2.showDialog(ys8Var3);
                            break;
                        case 3:
                            ys8 ys8Var4 = new ys8(eVar2, 8, false);
                            ys8Var4.A0();
                            eVar2.showDialog(ys8Var4);
                            break;
                        case 4:
                            ys8 ys8Var5 = new ys8(eVar2, 3, false);
                            ys8Var5.A0();
                            eVar2.showDialog(ys8Var5);
                            break;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 6:
                            ys8 ys8Var6 = new ys8(eVar2, 4, false);
                            ys8Var6.A0();
                            eVar2.showDialog(ys8Var6);
                            break;
                        case 7:
                            ys8 ys8Var7 = new ys8(eVar2, 5, false);
                            ys8Var7.A0();
                            eVar2.showDialog(ys8Var7);
                            break;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 9:
                            ys8 ys8Var8 = new ys8(eVar2, 9, false);
                            ys8Var8.A0();
                            eVar2.showDialog(ys8Var8);
                            break;
                        case 10:
                            ys8 ys8Var9 = new ys8(eVar2, 6, false);
                            ys8Var9.A0();
                            eVar2.showDialog(ys8Var9);
                            break;
                        case 11:
                            ys8 ys8Var10 = new ys8(eVar2, 7, false);
                            ys8Var10.A0();
                            eVar2.showDialog(ys8Var10);
                            break;
                        case 12:
                            ys8 ys8Var11 = new ys8(eVar2, 10, false);
                            ys8Var11.A0();
                            eVar2.showDialog(ys8Var11);
                            break;
                        case 13:
                            ys8 ys8Var12 = new ys8(eVar2, 12, false);
                            ys8Var12.A0();
                            eVar2.showDialog(ys8Var12);
                            break;
                        case 14:
                            eVar2.presentFragment(new je6());
                            break;
                        case 15:
                            je6 je6Var = new je6();
                            eVar2.presentFragment(je6Var);
                            je6Var.a0(3);
                            break;
                        case 16:
                            eVar2.presentFragment(new ft(0));
                            break;
                        case 17:
                            je6 je6Var2 = new je6();
                            eVar2.presentFragment(je6Var2);
                            je6Var2.b0(3);
                            je6Var2.a0(1);
                            break;
                        case 18:
                            je6 je6Var3 = new je6();
                            eVar2.presentFragment(je6Var3);
                            je6Var3.b0(3);
                            je6Var3.a0(2);
                            break;
                        case 19:
                            je6 je6Var4 = new je6();
                            eVar2.presentFragment(je6Var4);
                            je6Var4.a0(28700);
                            break;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 21:
                            je6 je6Var5 = new je6();
                            eVar2.presentFragment(je6Var5);
                            je6Var5.b0(28700);
                            je6Var5.a0(16388);
                            break;
                        case 22:
                            je6 je6Var6 = new je6();
                            eVar2.presentFragment(je6Var6);
                            je6Var6.b0(28700);
                            je6Var6.a0(8200);
                            break;
                        case 23:
                            je6 je6Var7 = new je6();
                            eVar2.presentFragment(je6Var7);
                            je6Var7.b0(28700);
                            je6Var7.a0(4112);
                            break;
                        case 24:
                            je6 je6Var8 = new je6();
                            eVar2.presentFragment(je6Var8);
                            je6Var8.a0(360928);
                            break;
                        case 25:
                            je6 je6Var9 = new je6();
                            eVar2.presentFragment(je6Var9);
                            je6Var9.b0(360928);
                            je6Var9.a0(32);
                            break;
                        case 26:
                            je6 je6Var10 = new je6();
                            eVar2.presentFragment(je6Var10);
                            je6Var10.b0(360928);
                            je6Var10.a0(64);
                            break;
                        case 27:
                            eVar2.presentFragment(new ft(1));
                            break;
                        case 28:
                            je6 je6Var11 = new je6();
                            eVar2.presentFragment(je6Var11);
                            je6Var11.b0(360928);
                            je6Var11.a0(128);
                            break;
                        default:
                            je6 je6Var12 = new je6();
                            eVar2.presentFragment(je6Var12);
                            je6Var12.b0(360928);
                            je6Var12.a0(256);
                            break;
                    }
                }
            });
        } else {
            n09Var11 = null;
        }
        final byte b90 = 1;
        n09 n09Var132 = F(currentAccount, 1) ? new n09(803, kh6.L0(2131746632), kh6.L0(2131743817), R.drawable.msg_settings_premium, new Runnable() { // from class: i09
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b90;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        ys8 ys8Var = new ys8(eVar2, 11, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        break;
                    case 1:
                        ys8 ys8Var2 = new ys8(eVar2, 1, false);
                        ys8Var2.A0();
                        eVar2.showDialog(ys8Var2);
                        break;
                    case 2:
                        ys8 ys8Var3 = new ys8(eVar2, 2, false);
                        ys8Var3.A0();
                        eVar2.showDialog(ys8Var3);
                        break;
                    case 3:
                        ys8 ys8Var4 = new ys8(eVar2, 8, false);
                        ys8Var4.A0();
                        eVar2.showDialog(ys8Var4);
                        break;
                    case 4:
                        ys8 ys8Var5 = new ys8(eVar2, 3, false);
                        ys8Var5.A0();
                        eVar2.showDialog(ys8Var5);
                        break;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 6:
                        ys8 ys8Var6 = new ys8(eVar2, 4, false);
                        ys8Var6.A0();
                        eVar2.showDialog(ys8Var6);
                        break;
                    case 7:
                        ys8 ys8Var7 = new ys8(eVar2, 5, false);
                        ys8Var7.A0();
                        eVar2.showDialog(ys8Var7);
                        break;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        ys8 ys8Var8 = new ys8(eVar2, 9, false);
                        ys8Var8.A0();
                        eVar2.showDialog(ys8Var8);
                        break;
                    case 10:
                        ys8 ys8Var9 = new ys8(eVar2, 6, false);
                        ys8Var9.A0();
                        eVar2.showDialog(ys8Var9);
                        break;
                    case 11:
                        ys8 ys8Var10 = new ys8(eVar2, 7, false);
                        ys8Var10.A0();
                        eVar2.showDialog(ys8Var10);
                        break;
                    case 12:
                        ys8 ys8Var11 = new ys8(eVar2, 10, false);
                        ys8Var11.A0();
                        eVar2.showDialog(ys8Var11);
                        break;
                    case 13:
                        ys8 ys8Var12 = new ys8(eVar2, 12, false);
                        ys8Var12.A0();
                        eVar2.showDialog(ys8Var12);
                        break;
                    case 14:
                        eVar2.presentFragment(new je6());
                        break;
                    case 15:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.a0(3);
                        break;
                    case 16:
                        eVar2.presentFragment(new ft(0));
                        break;
                    case 17:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.b0(3);
                        je6Var2.a0(1);
                        break;
                    case 18:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.b0(3);
                        je6Var3.a0(2);
                        break;
                    case 19:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(28700);
                        break;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 21:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        je6Var5.b0(28700);
                        je6Var5.a0(16388);
                        break;
                    case 22:
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(28700);
                        je6Var6.a0(8200);
                        break;
                    case 23:
                        je6 je6Var7 = new je6();
                        eVar2.presentFragment(je6Var7);
                        je6Var7.b0(28700);
                        je6Var7.a0(4112);
                        break;
                    case 24:
                        je6 je6Var8 = new je6();
                        eVar2.presentFragment(je6Var8);
                        je6Var8.a0(360928);
                        break;
                    case 25:
                        je6 je6Var9 = new je6();
                        eVar2.presentFragment(je6Var9);
                        je6Var9.b0(360928);
                        je6Var9.a0(32);
                        break;
                    case 26:
                        je6 je6Var10 = new je6();
                        eVar2.presentFragment(je6Var10);
                        je6Var10.b0(360928);
                        je6Var10.a0(64);
                        break;
                    case 27:
                        eVar2.presentFragment(new ft(1));
                        break;
                    case 28:
                        je6 je6Var11 = new je6();
                        eVar2.presentFragment(je6Var11);
                        je6Var11.b0(360928);
                        je6Var11.a0(128);
                        break;
                    default:
                        je6 je6Var12 = new je6();
                        eVar2.presentFragment(je6Var12);
                        je6Var12.b0(360928);
                        je6Var12.a0(256);
                        break;
                }
            }
        }) : null;
        final byte b91 = 2;
        n09 n09Var133 = F(currentAccount, 2) ? new n09(804, kh6.L0(2131746680), kh6.L0(2131743817), R.drawable.msg_settings_premium, new Runnable() { // from class: i09
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b91;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        ys8 ys8Var = new ys8(eVar2, 11, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        break;
                    case 1:
                        ys8 ys8Var2 = new ys8(eVar2, 1, false);
                        ys8Var2.A0();
                        eVar2.showDialog(ys8Var2);
                        break;
                    case 2:
                        ys8 ys8Var3 = new ys8(eVar2, 2, false);
                        ys8Var3.A0();
                        eVar2.showDialog(ys8Var3);
                        break;
                    case 3:
                        ys8 ys8Var4 = new ys8(eVar2, 8, false);
                        ys8Var4.A0();
                        eVar2.showDialog(ys8Var4);
                        break;
                    case 4:
                        ys8 ys8Var5 = new ys8(eVar2, 3, false);
                        ys8Var5.A0();
                        eVar2.showDialog(ys8Var5);
                        break;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 6:
                        ys8 ys8Var6 = new ys8(eVar2, 4, false);
                        ys8Var6.A0();
                        eVar2.showDialog(ys8Var6);
                        break;
                    case 7:
                        ys8 ys8Var7 = new ys8(eVar2, 5, false);
                        ys8Var7.A0();
                        eVar2.showDialog(ys8Var7);
                        break;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        ys8 ys8Var8 = new ys8(eVar2, 9, false);
                        ys8Var8.A0();
                        eVar2.showDialog(ys8Var8);
                        break;
                    case 10:
                        ys8 ys8Var9 = new ys8(eVar2, 6, false);
                        ys8Var9.A0();
                        eVar2.showDialog(ys8Var9);
                        break;
                    case 11:
                        ys8 ys8Var10 = new ys8(eVar2, 7, false);
                        ys8Var10.A0();
                        eVar2.showDialog(ys8Var10);
                        break;
                    case 12:
                        ys8 ys8Var11 = new ys8(eVar2, 10, false);
                        ys8Var11.A0();
                        eVar2.showDialog(ys8Var11);
                        break;
                    case 13:
                        ys8 ys8Var12 = new ys8(eVar2, 12, false);
                        ys8Var12.A0();
                        eVar2.showDialog(ys8Var12);
                        break;
                    case 14:
                        eVar2.presentFragment(new je6());
                        break;
                    case 15:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.a0(3);
                        break;
                    case 16:
                        eVar2.presentFragment(new ft(0));
                        break;
                    case 17:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.b0(3);
                        je6Var2.a0(1);
                        break;
                    case 18:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.b0(3);
                        je6Var3.a0(2);
                        break;
                    case 19:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(28700);
                        break;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 21:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        je6Var5.b0(28700);
                        je6Var5.a0(16388);
                        break;
                    case 22:
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(28700);
                        je6Var6.a0(8200);
                        break;
                    case 23:
                        je6 je6Var7 = new je6();
                        eVar2.presentFragment(je6Var7);
                        je6Var7.b0(28700);
                        je6Var7.a0(4112);
                        break;
                    case 24:
                        je6 je6Var8 = new je6();
                        eVar2.presentFragment(je6Var8);
                        je6Var8.a0(360928);
                        break;
                    case 25:
                        je6 je6Var9 = new je6();
                        eVar2.presentFragment(je6Var9);
                        je6Var9.b0(360928);
                        je6Var9.a0(32);
                        break;
                    case 26:
                        je6 je6Var10 = new je6();
                        eVar2.presentFragment(je6Var10);
                        je6Var10.b0(360928);
                        je6Var10.a0(64);
                        break;
                    case 27:
                        eVar2.presentFragment(new ft(1));
                        break;
                    case 28:
                        je6 je6Var11 = new je6();
                        eVar2.presentFragment(je6Var11);
                        je6Var11.b0(360928);
                        je6Var11.a0(128);
                        break;
                    default:
                        je6 je6Var12 = new je6();
                        eVar2.presentFragment(je6Var12);
                        je6Var12.b0(360928);
                        je6Var12.a0(256);
                        break;
                }
            }
        }) : null;
        if (F(currentAccount, 8)) {
            final byte b92 = 3;
            n09Var12 = new n09(805, kh6.L0(2131746630), kh6.L0(2131743817), R.drawable.msg_settings_premium, new Runnable() { // from class: i09
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b92;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            ys8 ys8Var = new ys8(eVar2, 11, false);
                            ys8Var.A0();
                            eVar2.showDialog(ys8Var);
                            break;
                        case 1:
                            ys8 ys8Var2 = new ys8(eVar2, 1, false);
                            ys8Var2.A0();
                            eVar2.showDialog(ys8Var2);
                            break;
                        case 2:
                            ys8 ys8Var3 = new ys8(eVar2, 2, false);
                            ys8Var3.A0();
                            eVar2.showDialog(ys8Var3);
                            break;
                        case 3:
                            ys8 ys8Var4 = new ys8(eVar2, 8, false);
                            ys8Var4.A0();
                            eVar2.showDialog(ys8Var4);
                            break;
                        case 4:
                            ys8 ys8Var5 = new ys8(eVar2, 3, false);
                            ys8Var5.A0();
                            eVar2.showDialog(ys8Var5);
                            break;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 6:
                            ys8 ys8Var6 = new ys8(eVar2, 4, false);
                            ys8Var6.A0();
                            eVar2.showDialog(ys8Var6);
                            break;
                        case 7:
                            ys8 ys8Var7 = new ys8(eVar2, 5, false);
                            ys8Var7.A0();
                            eVar2.showDialog(ys8Var7);
                            break;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 9:
                            ys8 ys8Var8 = new ys8(eVar2, 9, false);
                            ys8Var8.A0();
                            eVar2.showDialog(ys8Var8);
                            break;
                        case 10:
                            ys8 ys8Var9 = new ys8(eVar2, 6, false);
                            ys8Var9.A0();
                            eVar2.showDialog(ys8Var9);
                            break;
                        case 11:
                            ys8 ys8Var10 = new ys8(eVar2, 7, false);
                            ys8Var10.A0();
                            eVar2.showDialog(ys8Var10);
                            break;
                        case 12:
                            ys8 ys8Var11 = new ys8(eVar2, 10, false);
                            ys8Var11.A0();
                            eVar2.showDialog(ys8Var11);
                            break;
                        case 13:
                            ys8 ys8Var12 = new ys8(eVar2, 12, false);
                            ys8Var12.A0();
                            eVar2.showDialog(ys8Var12);
                            break;
                        case 14:
                            eVar2.presentFragment(new je6());
                            break;
                        case 15:
                            je6 je6Var = new je6();
                            eVar2.presentFragment(je6Var);
                            je6Var.a0(3);
                            break;
                        case 16:
                            eVar2.presentFragment(new ft(0));
                            break;
                        case 17:
                            je6 je6Var2 = new je6();
                            eVar2.presentFragment(je6Var2);
                            je6Var2.b0(3);
                            je6Var2.a0(1);
                            break;
                        case 18:
                            je6 je6Var3 = new je6();
                            eVar2.presentFragment(je6Var3);
                            je6Var3.b0(3);
                            je6Var3.a0(2);
                            break;
                        case 19:
                            je6 je6Var4 = new je6();
                            eVar2.presentFragment(je6Var4);
                            je6Var4.a0(28700);
                            break;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 21:
                            je6 je6Var5 = new je6();
                            eVar2.presentFragment(je6Var5);
                            je6Var5.b0(28700);
                            je6Var5.a0(16388);
                            break;
                        case 22:
                            je6 je6Var6 = new je6();
                            eVar2.presentFragment(je6Var6);
                            je6Var6.b0(28700);
                            je6Var6.a0(8200);
                            break;
                        case 23:
                            je6 je6Var7 = new je6();
                            eVar2.presentFragment(je6Var7);
                            je6Var7.b0(28700);
                            je6Var7.a0(4112);
                            break;
                        case 24:
                            je6 je6Var8 = new je6();
                            eVar2.presentFragment(je6Var8);
                            je6Var8.a0(360928);
                            break;
                        case 25:
                            je6 je6Var9 = new je6();
                            eVar2.presentFragment(je6Var9);
                            je6Var9.b0(360928);
                            je6Var9.a0(32);
                            break;
                        case 26:
                            je6 je6Var10 = new je6();
                            eVar2.presentFragment(je6Var10);
                            je6Var10.b0(360928);
                            je6Var10.a0(64);
                            break;
                        case 27:
                            eVar2.presentFragment(new ft(1));
                            break;
                        case 28:
                            je6 je6Var11 = new je6();
                            eVar2.presentFragment(je6Var11);
                            je6Var11.b0(360928);
                            je6Var11.a0(128);
                            break;
                        default:
                            je6 je6Var12 = new je6();
                            eVar2.presentFragment(je6Var12);
                            je6Var12.b0(360928);
                            je6Var12.a0(256);
                            break;
                    }
                }
            });
        } else {
            n09Var12 = null;
        }
        if (F(currentAccount, 3)) {
            b = 4;
            n09Var13 = new n09(806, kh6.L0(2131746660), kh6.L0(2131743817), R.drawable.msg_settings_premium, new Runnable() { // from class: i09
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            ys8 ys8Var = new ys8(eVar2, 11, false);
                            ys8Var.A0();
                            eVar2.showDialog(ys8Var);
                            break;
                        case 1:
                            ys8 ys8Var2 = new ys8(eVar2, 1, false);
                            ys8Var2.A0();
                            eVar2.showDialog(ys8Var2);
                            break;
                        case 2:
                            ys8 ys8Var3 = new ys8(eVar2, 2, false);
                            ys8Var3.A0();
                            eVar2.showDialog(ys8Var3);
                            break;
                        case 3:
                            ys8 ys8Var4 = new ys8(eVar2, 8, false);
                            ys8Var4.A0();
                            eVar2.showDialog(ys8Var4);
                            break;
                        case 4:
                            ys8 ys8Var5 = new ys8(eVar2, 3, false);
                            ys8Var5.A0();
                            eVar2.showDialog(ys8Var5);
                            break;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 6:
                            ys8 ys8Var6 = new ys8(eVar2, 4, false);
                            ys8Var6.A0();
                            eVar2.showDialog(ys8Var6);
                            break;
                        case 7:
                            ys8 ys8Var7 = new ys8(eVar2, 5, false);
                            ys8Var7.A0();
                            eVar2.showDialog(ys8Var7);
                            break;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 9:
                            ys8 ys8Var8 = new ys8(eVar2, 9, false);
                            ys8Var8.A0();
                            eVar2.showDialog(ys8Var8);
                            break;
                        case 10:
                            ys8 ys8Var9 = new ys8(eVar2, 6, false);
                            ys8Var9.A0();
                            eVar2.showDialog(ys8Var9);
                            break;
                        case 11:
                            ys8 ys8Var10 = new ys8(eVar2, 7, false);
                            ys8Var10.A0();
                            eVar2.showDialog(ys8Var10);
                            break;
                        case 12:
                            ys8 ys8Var11 = new ys8(eVar2, 10, false);
                            ys8Var11.A0();
                            eVar2.showDialog(ys8Var11);
                            break;
                        case 13:
                            ys8 ys8Var12 = new ys8(eVar2, 12, false);
                            ys8Var12.A0();
                            eVar2.showDialog(ys8Var12);
                            break;
                        case 14:
                            eVar2.presentFragment(new je6());
                            break;
                        case 15:
                            je6 je6Var = new je6();
                            eVar2.presentFragment(je6Var);
                            je6Var.a0(3);
                            break;
                        case 16:
                            eVar2.presentFragment(new ft(0));
                            break;
                        case 17:
                            je6 je6Var2 = new je6();
                            eVar2.presentFragment(je6Var2);
                            je6Var2.b0(3);
                            je6Var2.a0(1);
                            break;
                        case 18:
                            je6 je6Var3 = new je6();
                            eVar2.presentFragment(je6Var3);
                            je6Var3.b0(3);
                            je6Var3.a0(2);
                            break;
                        case 19:
                            je6 je6Var4 = new je6();
                            eVar2.presentFragment(je6Var4);
                            je6Var4.a0(28700);
                            break;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 21:
                            je6 je6Var5 = new je6();
                            eVar2.presentFragment(je6Var5);
                            je6Var5.b0(28700);
                            je6Var5.a0(16388);
                            break;
                        case 22:
                            je6 je6Var6 = new je6();
                            eVar2.presentFragment(je6Var6);
                            je6Var6.b0(28700);
                            je6Var6.a0(8200);
                            break;
                        case 23:
                            je6 je6Var7 = new je6();
                            eVar2.presentFragment(je6Var7);
                            je6Var7.b0(28700);
                            je6Var7.a0(4112);
                            break;
                        case 24:
                            je6 je6Var8 = new je6();
                            eVar2.presentFragment(je6Var8);
                            je6Var8.a0(360928);
                            break;
                        case 25:
                            je6 je6Var9 = new je6();
                            eVar2.presentFragment(je6Var9);
                            je6Var9.b0(360928);
                            je6Var9.a0(32);
                            break;
                        case 26:
                            je6 je6Var10 = new je6();
                            eVar2.presentFragment(je6Var10);
                            je6Var10.b0(360928);
                            je6Var10.a0(64);
                            break;
                        case 27:
                            eVar2.presentFragment(new ft(1));
                            break;
                        case 28:
                            je6 je6Var11 = new je6();
                            eVar2.presentFragment(je6Var11);
                            je6Var11.b0(360928);
                            je6Var11.a0(128);
                            break;
                        default:
                            je6 je6Var12 = new je6();
                            eVar2.presentFragment(je6Var12);
                            je6Var12.b0(360928);
                            je6Var12.a0(256);
                            break;
                    }
                }
            });
        } else {
            b = 4;
            n09Var13 = null;
        }
        if (F(currentAccount, b)) {
            final byte b93 = 6;
            n09Var14 = new n09(807, kh6.L0(2131746651), kh6.L0(2131743817), R.drawable.msg_settings_premium, new Runnable() { // from class: i09
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b93;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            ys8 ys8Var = new ys8(eVar2, 11, false);
                            ys8Var.A0();
                            eVar2.showDialog(ys8Var);
                            break;
                        case 1:
                            ys8 ys8Var2 = new ys8(eVar2, 1, false);
                            ys8Var2.A0();
                            eVar2.showDialog(ys8Var2);
                            break;
                        case 2:
                            ys8 ys8Var3 = new ys8(eVar2, 2, false);
                            ys8Var3.A0();
                            eVar2.showDialog(ys8Var3);
                            break;
                        case 3:
                            ys8 ys8Var4 = new ys8(eVar2, 8, false);
                            ys8Var4.A0();
                            eVar2.showDialog(ys8Var4);
                            break;
                        case 4:
                            ys8 ys8Var5 = new ys8(eVar2, 3, false);
                            ys8Var5.A0();
                            eVar2.showDialog(ys8Var5);
                            break;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 6:
                            ys8 ys8Var6 = new ys8(eVar2, 4, false);
                            ys8Var6.A0();
                            eVar2.showDialog(ys8Var6);
                            break;
                        case 7:
                            ys8 ys8Var7 = new ys8(eVar2, 5, false);
                            ys8Var7.A0();
                            eVar2.showDialog(ys8Var7);
                            break;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 9:
                            ys8 ys8Var8 = new ys8(eVar2, 9, false);
                            ys8Var8.A0();
                            eVar2.showDialog(ys8Var8);
                            break;
                        case 10:
                            ys8 ys8Var9 = new ys8(eVar2, 6, false);
                            ys8Var9.A0();
                            eVar2.showDialog(ys8Var9);
                            break;
                        case 11:
                            ys8 ys8Var10 = new ys8(eVar2, 7, false);
                            ys8Var10.A0();
                            eVar2.showDialog(ys8Var10);
                            break;
                        case 12:
                            ys8 ys8Var11 = new ys8(eVar2, 10, false);
                            ys8Var11.A0();
                            eVar2.showDialog(ys8Var11);
                            break;
                        case 13:
                            ys8 ys8Var12 = new ys8(eVar2, 12, false);
                            ys8Var12.A0();
                            eVar2.showDialog(ys8Var12);
                            break;
                        case 14:
                            eVar2.presentFragment(new je6());
                            break;
                        case 15:
                            je6 je6Var = new je6();
                            eVar2.presentFragment(je6Var);
                            je6Var.a0(3);
                            break;
                        case 16:
                            eVar2.presentFragment(new ft(0));
                            break;
                        case 17:
                            je6 je6Var2 = new je6();
                            eVar2.presentFragment(je6Var2);
                            je6Var2.b0(3);
                            je6Var2.a0(1);
                            break;
                        case 18:
                            je6 je6Var3 = new je6();
                            eVar2.presentFragment(je6Var3);
                            je6Var3.b0(3);
                            je6Var3.a0(2);
                            break;
                        case 19:
                            je6 je6Var4 = new je6();
                            eVar2.presentFragment(je6Var4);
                            je6Var4.a0(28700);
                            break;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 21:
                            je6 je6Var5 = new je6();
                            eVar2.presentFragment(je6Var5);
                            je6Var5.b0(28700);
                            je6Var5.a0(16388);
                            break;
                        case 22:
                            je6 je6Var6 = new je6();
                            eVar2.presentFragment(je6Var6);
                            je6Var6.b0(28700);
                            je6Var6.a0(8200);
                            break;
                        case 23:
                            je6 je6Var7 = new je6();
                            eVar2.presentFragment(je6Var7);
                            je6Var7.b0(28700);
                            je6Var7.a0(4112);
                            break;
                        case 24:
                            je6 je6Var8 = new je6();
                            eVar2.presentFragment(je6Var8);
                            je6Var8.a0(360928);
                            break;
                        case 25:
                            je6 je6Var9 = new je6();
                            eVar2.presentFragment(je6Var9);
                            je6Var9.b0(360928);
                            je6Var9.a0(32);
                            break;
                        case 26:
                            je6 je6Var10 = new je6();
                            eVar2.presentFragment(je6Var10);
                            je6Var10.b0(360928);
                            je6Var10.a0(64);
                            break;
                        case 27:
                            eVar2.presentFragment(new ft(1));
                            break;
                        case 28:
                            je6 je6Var11 = new je6();
                            eVar2.presentFragment(je6Var11);
                            je6Var11.b0(360928);
                            je6Var11.a0(128);
                            break;
                        default:
                            je6 je6Var12 = new je6();
                            eVar2.presentFragment(je6Var12);
                            je6Var12.b0(360928);
                            je6Var12.a0(256);
                            break;
                    }
                }
            });
        } else {
            n09Var14 = null;
        }
        if (F(currentAccount, 5)) {
            final byte b94 = 7;
            n09Var15 = new n09(808, kh6.L0(2131746644), kh6.L0(2131743817), R.drawable.msg_settings_premium, new Runnable() { // from class: i09
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b94;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            ys8 ys8Var = new ys8(eVar2, 11, false);
                            ys8Var.A0();
                            eVar2.showDialog(ys8Var);
                            break;
                        case 1:
                            ys8 ys8Var2 = new ys8(eVar2, 1, false);
                            ys8Var2.A0();
                            eVar2.showDialog(ys8Var2);
                            break;
                        case 2:
                            ys8 ys8Var3 = new ys8(eVar2, 2, false);
                            ys8Var3.A0();
                            eVar2.showDialog(ys8Var3);
                            break;
                        case 3:
                            ys8 ys8Var4 = new ys8(eVar2, 8, false);
                            ys8Var4.A0();
                            eVar2.showDialog(ys8Var4);
                            break;
                        case 4:
                            ys8 ys8Var5 = new ys8(eVar2, 3, false);
                            ys8Var5.A0();
                            eVar2.showDialog(ys8Var5);
                            break;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 6:
                            ys8 ys8Var6 = new ys8(eVar2, 4, false);
                            ys8Var6.A0();
                            eVar2.showDialog(ys8Var6);
                            break;
                        case 7:
                            ys8 ys8Var7 = new ys8(eVar2, 5, false);
                            ys8Var7.A0();
                            eVar2.showDialog(ys8Var7);
                            break;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 9:
                            ys8 ys8Var8 = new ys8(eVar2, 9, false);
                            ys8Var8.A0();
                            eVar2.showDialog(ys8Var8);
                            break;
                        case 10:
                            ys8 ys8Var9 = new ys8(eVar2, 6, false);
                            ys8Var9.A0();
                            eVar2.showDialog(ys8Var9);
                            break;
                        case 11:
                            ys8 ys8Var10 = new ys8(eVar2, 7, false);
                            ys8Var10.A0();
                            eVar2.showDialog(ys8Var10);
                            break;
                        case 12:
                            ys8 ys8Var11 = new ys8(eVar2, 10, false);
                            ys8Var11.A0();
                            eVar2.showDialog(ys8Var11);
                            break;
                        case 13:
                            ys8 ys8Var12 = new ys8(eVar2, 12, false);
                            ys8Var12.A0();
                            eVar2.showDialog(ys8Var12);
                            break;
                        case 14:
                            eVar2.presentFragment(new je6());
                            break;
                        case 15:
                            je6 je6Var = new je6();
                            eVar2.presentFragment(je6Var);
                            je6Var.a0(3);
                            break;
                        case 16:
                            eVar2.presentFragment(new ft(0));
                            break;
                        case 17:
                            je6 je6Var2 = new je6();
                            eVar2.presentFragment(je6Var2);
                            je6Var2.b0(3);
                            je6Var2.a0(1);
                            break;
                        case 18:
                            je6 je6Var3 = new je6();
                            eVar2.presentFragment(je6Var3);
                            je6Var3.b0(3);
                            je6Var3.a0(2);
                            break;
                        case 19:
                            je6 je6Var4 = new je6();
                            eVar2.presentFragment(je6Var4);
                            je6Var4.a0(28700);
                            break;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 21:
                            je6 je6Var5 = new je6();
                            eVar2.presentFragment(je6Var5);
                            je6Var5.b0(28700);
                            je6Var5.a0(16388);
                            break;
                        case 22:
                            je6 je6Var6 = new je6();
                            eVar2.presentFragment(je6Var6);
                            je6Var6.b0(28700);
                            je6Var6.a0(8200);
                            break;
                        case 23:
                            je6 je6Var7 = new je6();
                            eVar2.presentFragment(je6Var7);
                            je6Var7.b0(28700);
                            je6Var7.a0(4112);
                            break;
                        case 24:
                            je6 je6Var8 = new je6();
                            eVar2.presentFragment(je6Var8);
                            je6Var8.a0(360928);
                            break;
                        case 25:
                            je6 je6Var9 = new je6();
                            eVar2.presentFragment(je6Var9);
                            je6Var9.b0(360928);
                            je6Var9.a0(32);
                            break;
                        case 26:
                            je6 je6Var10 = new je6();
                            eVar2.presentFragment(je6Var10);
                            je6Var10.b0(360928);
                            je6Var10.a0(64);
                            break;
                        case 27:
                            eVar2.presentFragment(new ft(1));
                            break;
                        case 28:
                            je6 je6Var11 = new je6();
                            eVar2.presentFragment(je6Var11);
                            je6Var11.b0(360928);
                            je6Var11.a0(128);
                            break;
                        default:
                            je6 je6Var12 = new je6();
                            eVar2.presentFragment(je6Var12);
                            je6Var12.b0(360928);
                            je6Var12.a0(256);
                            break;
                    }
                }
            });
        } else {
            n09Var15 = null;
        }
        if (F(currentAccount, 9)) {
            final byte b95 = 9;
            n09Var16 = new n09(809, kh6.L0(2131746693), kh6.L0(2131743817), R.drawable.msg_settings_premium, new Runnable() { // from class: i09
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b95;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            ys8 ys8Var = new ys8(eVar2, 11, false);
                            ys8Var.A0();
                            eVar2.showDialog(ys8Var);
                            break;
                        case 1:
                            ys8 ys8Var2 = new ys8(eVar2, 1, false);
                            ys8Var2.A0();
                            eVar2.showDialog(ys8Var2);
                            break;
                        case 2:
                            ys8 ys8Var3 = new ys8(eVar2, 2, false);
                            ys8Var3.A0();
                            eVar2.showDialog(ys8Var3);
                            break;
                        case 3:
                            ys8 ys8Var4 = new ys8(eVar2, 8, false);
                            ys8Var4.A0();
                            eVar2.showDialog(ys8Var4);
                            break;
                        case 4:
                            ys8 ys8Var5 = new ys8(eVar2, 3, false);
                            ys8Var5.A0();
                            eVar2.showDialog(ys8Var5);
                            break;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 6:
                            ys8 ys8Var6 = new ys8(eVar2, 4, false);
                            ys8Var6.A0();
                            eVar2.showDialog(ys8Var6);
                            break;
                        case 7:
                            ys8 ys8Var7 = new ys8(eVar2, 5, false);
                            ys8Var7.A0();
                            eVar2.showDialog(ys8Var7);
                            break;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 9:
                            ys8 ys8Var8 = new ys8(eVar2, 9, false);
                            ys8Var8.A0();
                            eVar2.showDialog(ys8Var8);
                            break;
                        case 10:
                            ys8 ys8Var9 = new ys8(eVar2, 6, false);
                            ys8Var9.A0();
                            eVar2.showDialog(ys8Var9);
                            break;
                        case 11:
                            ys8 ys8Var10 = new ys8(eVar2, 7, false);
                            ys8Var10.A0();
                            eVar2.showDialog(ys8Var10);
                            break;
                        case 12:
                            ys8 ys8Var11 = new ys8(eVar2, 10, false);
                            ys8Var11.A0();
                            eVar2.showDialog(ys8Var11);
                            break;
                        case 13:
                            ys8 ys8Var12 = new ys8(eVar2, 12, false);
                            ys8Var12.A0();
                            eVar2.showDialog(ys8Var12);
                            break;
                        case 14:
                            eVar2.presentFragment(new je6());
                            break;
                        case 15:
                            je6 je6Var = new je6();
                            eVar2.presentFragment(je6Var);
                            je6Var.a0(3);
                            break;
                        case 16:
                            eVar2.presentFragment(new ft(0));
                            break;
                        case 17:
                            je6 je6Var2 = new je6();
                            eVar2.presentFragment(je6Var2);
                            je6Var2.b0(3);
                            je6Var2.a0(1);
                            break;
                        case 18:
                            je6 je6Var3 = new je6();
                            eVar2.presentFragment(je6Var3);
                            je6Var3.b0(3);
                            je6Var3.a0(2);
                            break;
                        case 19:
                            je6 je6Var4 = new je6();
                            eVar2.presentFragment(je6Var4);
                            je6Var4.a0(28700);
                            break;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 21:
                            je6 je6Var5 = new je6();
                            eVar2.presentFragment(je6Var5);
                            je6Var5.b0(28700);
                            je6Var5.a0(16388);
                            break;
                        case 22:
                            je6 je6Var6 = new je6();
                            eVar2.presentFragment(je6Var6);
                            je6Var6.b0(28700);
                            je6Var6.a0(8200);
                            break;
                        case 23:
                            je6 je6Var7 = new je6();
                            eVar2.presentFragment(je6Var7);
                            je6Var7.b0(28700);
                            je6Var7.a0(4112);
                            break;
                        case 24:
                            je6 je6Var8 = new je6();
                            eVar2.presentFragment(je6Var8);
                            je6Var8.a0(360928);
                            break;
                        case 25:
                            je6 je6Var9 = new je6();
                            eVar2.presentFragment(je6Var9);
                            je6Var9.b0(360928);
                            je6Var9.a0(32);
                            break;
                        case 26:
                            je6 je6Var10 = new je6();
                            eVar2.presentFragment(je6Var10);
                            je6Var10.b0(360928);
                            je6Var10.a0(64);
                            break;
                        case 27:
                            eVar2.presentFragment(new ft(1));
                            break;
                        case 28:
                            je6 je6Var11 = new je6();
                            eVar2.presentFragment(je6Var11);
                            je6Var11.b0(360928);
                            je6Var11.a0(128);
                            break;
                        default:
                            je6 je6Var12 = new je6();
                            eVar2.presentFragment(je6Var12);
                            je6Var12.b0(360928);
                            je6Var12.a0(256);
                            break;
                    }
                }
            });
        } else {
            n09Var16 = null;
        }
        if (F(currentAccount, 6)) {
            final byte b96 = 10;
            n09Var17 = new n09(810, kh6.L0(2131746655), kh6.L0(2131743817), R.drawable.msg_settings_premium, new Runnable() { // from class: i09
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b96;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            ys8 ys8Var = new ys8(eVar2, 11, false);
                            ys8Var.A0();
                            eVar2.showDialog(ys8Var);
                            break;
                        case 1:
                            ys8 ys8Var2 = new ys8(eVar2, 1, false);
                            ys8Var2.A0();
                            eVar2.showDialog(ys8Var2);
                            break;
                        case 2:
                            ys8 ys8Var3 = new ys8(eVar2, 2, false);
                            ys8Var3.A0();
                            eVar2.showDialog(ys8Var3);
                            break;
                        case 3:
                            ys8 ys8Var4 = new ys8(eVar2, 8, false);
                            ys8Var4.A0();
                            eVar2.showDialog(ys8Var4);
                            break;
                        case 4:
                            ys8 ys8Var5 = new ys8(eVar2, 3, false);
                            ys8Var5.A0();
                            eVar2.showDialog(ys8Var5);
                            break;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 6:
                            ys8 ys8Var6 = new ys8(eVar2, 4, false);
                            ys8Var6.A0();
                            eVar2.showDialog(ys8Var6);
                            break;
                        case 7:
                            ys8 ys8Var7 = new ys8(eVar2, 5, false);
                            ys8Var7.A0();
                            eVar2.showDialog(ys8Var7);
                            break;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 9:
                            ys8 ys8Var8 = new ys8(eVar2, 9, false);
                            ys8Var8.A0();
                            eVar2.showDialog(ys8Var8);
                            break;
                        case 10:
                            ys8 ys8Var9 = new ys8(eVar2, 6, false);
                            ys8Var9.A0();
                            eVar2.showDialog(ys8Var9);
                            break;
                        case 11:
                            ys8 ys8Var10 = new ys8(eVar2, 7, false);
                            ys8Var10.A0();
                            eVar2.showDialog(ys8Var10);
                            break;
                        case 12:
                            ys8 ys8Var11 = new ys8(eVar2, 10, false);
                            ys8Var11.A0();
                            eVar2.showDialog(ys8Var11);
                            break;
                        case 13:
                            ys8 ys8Var12 = new ys8(eVar2, 12, false);
                            ys8Var12.A0();
                            eVar2.showDialog(ys8Var12);
                            break;
                        case 14:
                            eVar2.presentFragment(new je6());
                            break;
                        case 15:
                            je6 je6Var = new je6();
                            eVar2.presentFragment(je6Var);
                            je6Var.a0(3);
                            break;
                        case 16:
                            eVar2.presentFragment(new ft(0));
                            break;
                        case 17:
                            je6 je6Var2 = new je6();
                            eVar2.presentFragment(je6Var2);
                            je6Var2.b0(3);
                            je6Var2.a0(1);
                            break;
                        case 18:
                            je6 je6Var3 = new je6();
                            eVar2.presentFragment(je6Var3);
                            je6Var3.b0(3);
                            je6Var3.a0(2);
                            break;
                        case 19:
                            je6 je6Var4 = new je6();
                            eVar2.presentFragment(je6Var4);
                            je6Var4.a0(28700);
                            break;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 21:
                            je6 je6Var5 = new je6();
                            eVar2.presentFragment(je6Var5);
                            je6Var5.b0(28700);
                            je6Var5.a0(16388);
                            break;
                        case 22:
                            je6 je6Var6 = new je6();
                            eVar2.presentFragment(je6Var6);
                            je6Var6.b0(28700);
                            je6Var6.a0(8200);
                            break;
                        case 23:
                            je6 je6Var7 = new je6();
                            eVar2.presentFragment(je6Var7);
                            je6Var7.b0(28700);
                            je6Var7.a0(4112);
                            break;
                        case 24:
                            je6 je6Var8 = new je6();
                            eVar2.presentFragment(je6Var8);
                            je6Var8.a0(360928);
                            break;
                        case 25:
                            je6 je6Var9 = new je6();
                            eVar2.presentFragment(je6Var9);
                            je6Var9.b0(360928);
                            je6Var9.a0(32);
                            break;
                        case 26:
                            je6 je6Var10 = new je6();
                            eVar2.presentFragment(je6Var10);
                            je6Var10.b0(360928);
                            je6Var10.a0(64);
                            break;
                        case 27:
                            eVar2.presentFragment(new ft(1));
                            break;
                        case 28:
                            je6 je6Var11 = new je6();
                            eVar2.presentFragment(je6Var11);
                            je6Var11.b0(360928);
                            je6Var11.a0(128);
                            break;
                        default:
                            je6 je6Var12 = new je6();
                            eVar2.presentFragment(je6Var12);
                            je6Var12.b0(360928);
                            je6Var12.a0(256);
                            break;
                    }
                }
            });
        } else {
            n09Var17 = null;
        }
        if (F(currentAccount, 7)) {
            final byte b97 = 11;
            n09Var18 = new n09(811, kh6.L0(2131746690), kh6.L0(2131743817), R.drawable.msg_settings_premium, new Runnable() { // from class: i09
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b97;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            ys8 ys8Var = new ys8(eVar2, 11, false);
                            ys8Var.A0();
                            eVar2.showDialog(ys8Var);
                            break;
                        case 1:
                            ys8 ys8Var2 = new ys8(eVar2, 1, false);
                            ys8Var2.A0();
                            eVar2.showDialog(ys8Var2);
                            break;
                        case 2:
                            ys8 ys8Var3 = new ys8(eVar2, 2, false);
                            ys8Var3.A0();
                            eVar2.showDialog(ys8Var3);
                            break;
                        case 3:
                            ys8 ys8Var4 = new ys8(eVar2, 8, false);
                            ys8Var4.A0();
                            eVar2.showDialog(ys8Var4);
                            break;
                        case 4:
                            ys8 ys8Var5 = new ys8(eVar2, 3, false);
                            ys8Var5.A0();
                            eVar2.showDialog(ys8Var5);
                            break;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 6:
                            ys8 ys8Var6 = new ys8(eVar2, 4, false);
                            ys8Var6.A0();
                            eVar2.showDialog(ys8Var6);
                            break;
                        case 7:
                            ys8 ys8Var7 = new ys8(eVar2, 5, false);
                            ys8Var7.A0();
                            eVar2.showDialog(ys8Var7);
                            break;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 9:
                            ys8 ys8Var8 = new ys8(eVar2, 9, false);
                            ys8Var8.A0();
                            eVar2.showDialog(ys8Var8);
                            break;
                        case 10:
                            ys8 ys8Var9 = new ys8(eVar2, 6, false);
                            ys8Var9.A0();
                            eVar2.showDialog(ys8Var9);
                            break;
                        case 11:
                            ys8 ys8Var10 = new ys8(eVar2, 7, false);
                            ys8Var10.A0();
                            eVar2.showDialog(ys8Var10);
                            break;
                        case 12:
                            ys8 ys8Var11 = new ys8(eVar2, 10, false);
                            ys8Var11.A0();
                            eVar2.showDialog(ys8Var11);
                            break;
                        case 13:
                            ys8 ys8Var12 = new ys8(eVar2, 12, false);
                            ys8Var12.A0();
                            eVar2.showDialog(ys8Var12);
                            break;
                        case 14:
                            eVar2.presentFragment(new je6());
                            break;
                        case 15:
                            je6 je6Var = new je6();
                            eVar2.presentFragment(je6Var);
                            je6Var.a0(3);
                            break;
                        case 16:
                            eVar2.presentFragment(new ft(0));
                            break;
                        case 17:
                            je6 je6Var2 = new je6();
                            eVar2.presentFragment(je6Var2);
                            je6Var2.b0(3);
                            je6Var2.a0(1);
                            break;
                        case 18:
                            je6 je6Var3 = new je6();
                            eVar2.presentFragment(je6Var3);
                            je6Var3.b0(3);
                            je6Var3.a0(2);
                            break;
                        case 19:
                            je6 je6Var4 = new je6();
                            eVar2.presentFragment(je6Var4);
                            je6Var4.a0(28700);
                            break;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 21:
                            je6 je6Var5 = new je6();
                            eVar2.presentFragment(je6Var5);
                            je6Var5.b0(28700);
                            je6Var5.a0(16388);
                            break;
                        case 22:
                            je6 je6Var6 = new je6();
                            eVar2.presentFragment(je6Var6);
                            je6Var6.b0(28700);
                            je6Var6.a0(8200);
                            break;
                        case 23:
                            je6 je6Var7 = new je6();
                            eVar2.presentFragment(je6Var7);
                            je6Var7.b0(28700);
                            je6Var7.a0(4112);
                            break;
                        case 24:
                            je6 je6Var8 = new je6();
                            eVar2.presentFragment(je6Var8);
                            je6Var8.a0(360928);
                            break;
                        case 25:
                            je6 je6Var9 = new je6();
                            eVar2.presentFragment(je6Var9);
                            je6Var9.b0(360928);
                            je6Var9.a0(32);
                            break;
                        case 26:
                            je6 je6Var10 = new je6();
                            eVar2.presentFragment(je6Var10);
                            je6Var10.b0(360928);
                            je6Var10.a0(64);
                            break;
                        case 27:
                            eVar2.presentFragment(new ft(1));
                            break;
                        case 28:
                            je6 je6Var11 = new je6();
                            eVar2.presentFragment(je6Var11);
                            je6Var11.b0(360928);
                            je6Var11.a0(128);
                            break;
                        default:
                            je6 je6Var12 = new je6();
                            eVar2.presentFragment(je6Var12);
                            je6Var12.b0(360928);
                            je6Var12.a0(256);
                            break;
                    }
                }
            });
        } else {
            n09Var18 = null;
        }
        if (F(currentAccount, 10)) {
            b2 = 12;
            n09Var19 = new n09(812, kh6.L0(2131746688), kh6.L0(2131743817), R.drawable.msg_settings_premium, new Runnable() { // from class: i09
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b2;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            ys8 ys8Var = new ys8(eVar2, 11, false);
                            ys8Var.A0();
                            eVar2.showDialog(ys8Var);
                            break;
                        case 1:
                            ys8 ys8Var2 = new ys8(eVar2, 1, false);
                            ys8Var2.A0();
                            eVar2.showDialog(ys8Var2);
                            break;
                        case 2:
                            ys8 ys8Var3 = new ys8(eVar2, 2, false);
                            ys8Var3.A0();
                            eVar2.showDialog(ys8Var3);
                            break;
                        case 3:
                            ys8 ys8Var4 = new ys8(eVar2, 8, false);
                            ys8Var4.A0();
                            eVar2.showDialog(ys8Var4);
                            break;
                        case 4:
                            ys8 ys8Var5 = new ys8(eVar2, 3, false);
                            ys8Var5.A0();
                            eVar2.showDialog(ys8Var5);
                            break;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 6:
                            ys8 ys8Var6 = new ys8(eVar2, 4, false);
                            ys8Var6.A0();
                            eVar2.showDialog(ys8Var6);
                            break;
                        case 7:
                            ys8 ys8Var7 = new ys8(eVar2, 5, false);
                            ys8Var7.A0();
                            eVar2.showDialog(ys8Var7);
                            break;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 9:
                            ys8 ys8Var8 = new ys8(eVar2, 9, false);
                            ys8Var8.A0();
                            eVar2.showDialog(ys8Var8);
                            break;
                        case 10:
                            ys8 ys8Var9 = new ys8(eVar2, 6, false);
                            ys8Var9.A0();
                            eVar2.showDialog(ys8Var9);
                            break;
                        case 11:
                            ys8 ys8Var10 = new ys8(eVar2, 7, false);
                            ys8Var10.A0();
                            eVar2.showDialog(ys8Var10);
                            break;
                        case 12:
                            ys8 ys8Var11 = new ys8(eVar2, 10, false);
                            ys8Var11.A0();
                            eVar2.showDialog(ys8Var11);
                            break;
                        case 13:
                            ys8 ys8Var12 = new ys8(eVar2, 12, false);
                            ys8Var12.A0();
                            eVar2.showDialog(ys8Var12);
                            break;
                        case 14:
                            eVar2.presentFragment(new je6());
                            break;
                        case 15:
                            je6 je6Var = new je6();
                            eVar2.presentFragment(je6Var);
                            je6Var.a0(3);
                            break;
                        case 16:
                            eVar2.presentFragment(new ft(0));
                            break;
                        case 17:
                            je6 je6Var2 = new je6();
                            eVar2.presentFragment(je6Var2);
                            je6Var2.b0(3);
                            je6Var2.a0(1);
                            break;
                        case 18:
                            je6 je6Var3 = new je6();
                            eVar2.presentFragment(je6Var3);
                            je6Var3.b0(3);
                            je6Var3.a0(2);
                            break;
                        case 19:
                            je6 je6Var4 = new je6();
                            eVar2.presentFragment(je6Var4);
                            je6Var4.a0(28700);
                            break;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 21:
                            je6 je6Var5 = new je6();
                            eVar2.presentFragment(je6Var5);
                            je6Var5.b0(28700);
                            je6Var5.a0(16388);
                            break;
                        case 22:
                            je6 je6Var6 = new je6();
                            eVar2.presentFragment(je6Var6);
                            je6Var6.b0(28700);
                            je6Var6.a0(8200);
                            break;
                        case 23:
                            je6 je6Var7 = new je6();
                            eVar2.presentFragment(je6Var7);
                            je6Var7.b0(28700);
                            je6Var7.a0(4112);
                            break;
                        case 24:
                            je6 je6Var8 = new je6();
                            eVar2.presentFragment(je6Var8);
                            je6Var8.a0(360928);
                            break;
                        case 25:
                            je6 je6Var9 = new je6();
                            eVar2.presentFragment(je6Var9);
                            je6Var9.b0(360928);
                            je6Var9.a0(32);
                            break;
                        case 26:
                            je6 je6Var10 = new je6();
                            eVar2.presentFragment(je6Var10);
                            je6Var10.b0(360928);
                            je6Var10.a0(64);
                            break;
                        case 27:
                            eVar2.presentFragment(new ft(1));
                            break;
                        case 28:
                            je6 je6Var11 = new je6();
                            eVar2.presentFragment(je6Var11);
                            je6Var11.b0(360928);
                            je6Var11.a0(128);
                            break;
                        default:
                            je6 je6Var12 = new je6();
                            eVar2.presentFragment(je6Var12);
                            je6Var12.b0(360928);
                            je6Var12.a0(256);
                            break;
                    }
                }
            });
        } else {
            b2 = 12;
            n09Var19 = null;
        }
        if (F(currentAccount, b2)) {
            final byte b98 = 13;
            n09Var20 = new n09(813, kh6.L0(2131746672), kh6.L0(2131743817), R.drawable.msg_settings_premium, new Runnable() { // from class: i09
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b98;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            ys8 ys8Var = new ys8(eVar2, 11, false);
                            ys8Var.A0();
                            eVar2.showDialog(ys8Var);
                            break;
                        case 1:
                            ys8 ys8Var2 = new ys8(eVar2, 1, false);
                            ys8Var2.A0();
                            eVar2.showDialog(ys8Var2);
                            break;
                        case 2:
                            ys8 ys8Var3 = new ys8(eVar2, 2, false);
                            ys8Var3.A0();
                            eVar2.showDialog(ys8Var3);
                            break;
                        case 3:
                            ys8 ys8Var4 = new ys8(eVar2, 8, false);
                            ys8Var4.A0();
                            eVar2.showDialog(ys8Var4);
                            break;
                        case 4:
                            ys8 ys8Var5 = new ys8(eVar2, 3, false);
                            ys8Var5.A0();
                            eVar2.showDialog(ys8Var5);
                            break;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 6:
                            ys8 ys8Var6 = new ys8(eVar2, 4, false);
                            ys8Var6.A0();
                            eVar2.showDialog(ys8Var6);
                            break;
                        case 7:
                            ys8 ys8Var7 = new ys8(eVar2, 5, false);
                            ys8Var7.A0();
                            eVar2.showDialog(ys8Var7);
                            break;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 9:
                            ys8 ys8Var8 = new ys8(eVar2, 9, false);
                            ys8Var8.A0();
                            eVar2.showDialog(ys8Var8);
                            break;
                        case 10:
                            ys8 ys8Var9 = new ys8(eVar2, 6, false);
                            ys8Var9.A0();
                            eVar2.showDialog(ys8Var9);
                            break;
                        case 11:
                            ys8 ys8Var10 = new ys8(eVar2, 7, false);
                            ys8Var10.A0();
                            eVar2.showDialog(ys8Var10);
                            break;
                        case 12:
                            ys8 ys8Var11 = new ys8(eVar2, 10, false);
                            ys8Var11.A0();
                            eVar2.showDialog(ys8Var11);
                            break;
                        case 13:
                            ys8 ys8Var12 = new ys8(eVar2, 12, false);
                            ys8Var12.A0();
                            eVar2.showDialog(ys8Var12);
                            break;
                        case 14:
                            eVar2.presentFragment(new je6());
                            break;
                        case 15:
                            je6 je6Var = new je6();
                            eVar2.presentFragment(je6Var);
                            je6Var.a0(3);
                            break;
                        case 16:
                            eVar2.presentFragment(new ft(0));
                            break;
                        case 17:
                            je6 je6Var2 = new je6();
                            eVar2.presentFragment(je6Var2);
                            je6Var2.b0(3);
                            je6Var2.a0(1);
                            break;
                        case 18:
                            je6 je6Var3 = new je6();
                            eVar2.presentFragment(je6Var3);
                            je6Var3.b0(3);
                            je6Var3.a0(2);
                            break;
                        case 19:
                            je6 je6Var4 = new je6();
                            eVar2.presentFragment(je6Var4);
                            je6Var4.a0(28700);
                            break;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 21:
                            je6 je6Var5 = new je6();
                            eVar2.presentFragment(je6Var5);
                            je6Var5.b0(28700);
                            je6Var5.a0(16388);
                            break;
                        case 22:
                            je6 je6Var6 = new je6();
                            eVar2.presentFragment(je6Var6);
                            je6Var6.b0(28700);
                            je6Var6.a0(8200);
                            break;
                        case 23:
                            je6 je6Var7 = new je6();
                            eVar2.presentFragment(je6Var7);
                            je6Var7.b0(28700);
                            je6Var7.a0(4112);
                            break;
                        case 24:
                            je6 je6Var8 = new je6();
                            eVar2.presentFragment(je6Var8);
                            je6Var8.a0(360928);
                            break;
                        case 25:
                            je6 je6Var9 = new je6();
                            eVar2.presentFragment(je6Var9);
                            je6Var9.b0(360928);
                            je6Var9.a0(32);
                            break;
                        case 26:
                            je6 je6Var10 = new je6();
                            eVar2.presentFragment(je6Var10);
                            je6Var10.b0(360928);
                            je6Var10.a0(64);
                            break;
                        case 27:
                            eVar2.presentFragment(new ft(1));
                            break;
                        case 28:
                            je6 je6Var11 = new je6();
                            eVar2.presentFragment(je6Var11);
                            je6Var11.b0(360928);
                            je6Var11.a0(128);
                            break;
                        default:
                            je6 je6Var12 = new je6();
                            eVar2.presentFragment(je6Var12);
                            je6Var12.b0(360928);
                            je6Var12.a0(256);
                            break;
                    }
                }
            });
        } else {
            n09Var20 = null;
        }
        final byte b99 = 14;
        n09 n09Var134 = new n09(900, kh6.L0(2131746734), null, R.drawable.msg2_battery, new Runnable() { // from class: i09
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b99;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        ys8 ys8Var = new ys8(eVar2, 11, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        break;
                    case 1:
                        ys8 ys8Var2 = new ys8(eVar2, 1, false);
                        ys8Var2.A0();
                        eVar2.showDialog(ys8Var2);
                        break;
                    case 2:
                        ys8 ys8Var3 = new ys8(eVar2, 2, false);
                        ys8Var3.A0();
                        eVar2.showDialog(ys8Var3);
                        break;
                    case 3:
                        ys8 ys8Var4 = new ys8(eVar2, 8, false);
                        ys8Var4.A0();
                        eVar2.showDialog(ys8Var4);
                        break;
                    case 4:
                        ys8 ys8Var5 = new ys8(eVar2, 3, false);
                        ys8Var5.A0();
                        eVar2.showDialog(ys8Var5);
                        break;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 6:
                        ys8 ys8Var6 = new ys8(eVar2, 4, false);
                        ys8Var6.A0();
                        eVar2.showDialog(ys8Var6);
                        break;
                    case 7:
                        ys8 ys8Var7 = new ys8(eVar2, 5, false);
                        ys8Var7.A0();
                        eVar2.showDialog(ys8Var7);
                        break;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        ys8 ys8Var8 = new ys8(eVar2, 9, false);
                        ys8Var8.A0();
                        eVar2.showDialog(ys8Var8);
                        break;
                    case 10:
                        ys8 ys8Var9 = new ys8(eVar2, 6, false);
                        ys8Var9.A0();
                        eVar2.showDialog(ys8Var9);
                        break;
                    case 11:
                        ys8 ys8Var10 = new ys8(eVar2, 7, false);
                        ys8Var10.A0();
                        eVar2.showDialog(ys8Var10);
                        break;
                    case 12:
                        ys8 ys8Var11 = new ys8(eVar2, 10, false);
                        ys8Var11.A0();
                        eVar2.showDialog(ys8Var11);
                        break;
                    case 13:
                        ys8 ys8Var12 = new ys8(eVar2, 12, false);
                        ys8Var12.A0();
                        eVar2.showDialog(ys8Var12);
                        break;
                    case 14:
                        eVar2.presentFragment(new je6());
                        break;
                    case 15:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.a0(3);
                        break;
                    case 16:
                        eVar2.presentFragment(new ft(0));
                        break;
                    case 17:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.b0(3);
                        je6Var2.a0(1);
                        break;
                    case 18:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.b0(3);
                        je6Var3.a0(2);
                        break;
                    case 19:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(28700);
                        break;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 21:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        je6Var5.b0(28700);
                        je6Var5.a0(16388);
                        break;
                    case 22:
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(28700);
                        je6Var6.a0(8200);
                        break;
                    case 23:
                        je6 je6Var7 = new je6();
                        eVar2.presentFragment(je6Var7);
                        je6Var7.b0(28700);
                        je6Var7.a0(4112);
                        break;
                    case 24:
                        je6 je6Var8 = new je6();
                        eVar2.presentFragment(je6Var8);
                        je6Var8.a0(360928);
                        break;
                    case 25:
                        je6 je6Var9 = new je6();
                        eVar2.presentFragment(je6Var9);
                        je6Var9.b0(360928);
                        je6Var9.a0(32);
                        break;
                    case 26:
                        je6 je6Var10 = new je6();
                        eVar2.presentFragment(je6Var10);
                        je6Var10.b0(360928);
                        je6Var10.a0(64);
                        break;
                    case 27:
                        eVar2.presentFragment(new ft(1));
                        break;
                    case 28:
                        je6 je6Var11 = new je6();
                        eVar2.presentFragment(je6Var11);
                        je6Var11.b0(360928);
                        je6Var11.a0(128);
                        break;
                    default:
                        je6 je6Var12 = new je6();
                        eVar2.presentFragment(je6Var12);
                        je6Var12.b0(360928);
                        je6Var12.a0(256);
                        break;
                }
            }
        });
        n09Var134.h = "tg://settings/power-saving";
        final byte b100 = 15;
        n09 n09Var135 = new n09(901, kh6.L0(2131748585), kh6.L0(2131746734), R.drawable.msg2_battery, new Runnable() { // from class: i09
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b100;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        ys8 ys8Var = new ys8(eVar2, 11, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        break;
                    case 1:
                        ys8 ys8Var2 = new ys8(eVar2, 1, false);
                        ys8Var2.A0();
                        eVar2.showDialog(ys8Var2);
                        break;
                    case 2:
                        ys8 ys8Var3 = new ys8(eVar2, 2, false);
                        ys8Var3.A0();
                        eVar2.showDialog(ys8Var3);
                        break;
                    case 3:
                        ys8 ys8Var4 = new ys8(eVar2, 8, false);
                        ys8Var4.A0();
                        eVar2.showDialog(ys8Var4);
                        break;
                    case 4:
                        ys8 ys8Var5 = new ys8(eVar2, 3, false);
                        ys8Var5.A0();
                        eVar2.showDialog(ys8Var5);
                        break;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 6:
                        ys8 ys8Var6 = new ys8(eVar2, 4, false);
                        ys8Var6.A0();
                        eVar2.showDialog(ys8Var6);
                        break;
                    case 7:
                        ys8 ys8Var7 = new ys8(eVar2, 5, false);
                        ys8Var7.A0();
                        eVar2.showDialog(ys8Var7);
                        break;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        ys8 ys8Var8 = new ys8(eVar2, 9, false);
                        ys8Var8.A0();
                        eVar2.showDialog(ys8Var8);
                        break;
                    case 10:
                        ys8 ys8Var9 = new ys8(eVar2, 6, false);
                        ys8Var9.A0();
                        eVar2.showDialog(ys8Var9);
                        break;
                    case 11:
                        ys8 ys8Var10 = new ys8(eVar2, 7, false);
                        ys8Var10.A0();
                        eVar2.showDialog(ys8Var10);
                        break;
                    case 12:
                        ys8 ys8Var11 = new ys8(eVar2, 10, false);
                        ys8Var11.A0();
                        eVar2.showDialog(ys8Var11);
                        break;
                    case 13:
                        ys8 ys8Var12 = new ys8(eVar2, 12, false);
                        ys8Var12.A0();
                        eVar2.showDialog(ys8Var12);
                        break;
                    case 14:
                        eVar2.presentFragment(new je6());
                        break;
                    case 15:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.a0(3);
                        break;
                    case 16:
                        eVar2.presentFragment(new ft(0));
                        break;
                    case 17:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.b0(3);
                        je6Var2.a0(1);
                        break;
                    case 18:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.b0(3);
                        je6Var3.a0(2);
                        break;
                    case 19:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(28700);
                        break;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 21:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        je6Var5.b0(28700);
                        je6Var5.a0(16388);
                        break;
                    case 22:
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(28700);
                        je6Var6.a0(8200);
                        break;
                    case 23:
                        je6 je6Var7 = new je6();
                        eVar2.presentFragment(je6Var7);
                        je6Var7.b0(28700);
                        je6Var7.a0(4112);
                        break;
                    case 24:
                        je6 je6Var8 = new je6();
                        eVar2.presentFragment(je6Var8);
                        je6Var8.a0(360928);
                        break;
                    case 25:
                        je6 je6Var9 = new je6();
                        eVar2.presentFragment(je6Var9);
                        je6Var9.b0(360928);
                        je6Var9.a0(32);
                        break;
                    case 26:
                        je6 je6Var10 = new je6();
                        eVar2.presentFragment(je6Var10);
                        je6Var10.b0(360928);
                        je6Var10.a0(64);
                        break;
                    case 27:
                        eVar2.presentFragment(new ft(1));
                        break;
                    case 28:
                        je6 je6Var11 = new je6();
                        eVar2.presentFragment(je6Var11);
                        je6Var11.b0(360928);
                        je6Var11.a0(128);
                        break;
                    default:
                        je6 je6Var12 = new je6();
                        eVar2.presentFragment(je6Var12);
                        je6Var12.b0(360928);
                        je6Var12.a0(256);
                        break;
                }
            }
        });
        n09Var135.h = "tg://settings/power-saving/stickers";
        final byte b101 = 17;
        n09 n09Var136 = new n09(902, kh6.L0(2131748597), null, kh6.L0(2131746734), kh6.L0(2131748585), R.drawable.msg2_battery, new Runnable() { // from class: i09
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b101;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        ys8 ys8Var = new ys8(eVar2, 11, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        break;
                    case 1:
                        ys8 ys8Var2 = new ys8(eVar2, 1, false);
                        ys8Var2.A0();
                        eVar2.showDialog(ys8Var2);
                        break;
                    case 2:
                        ys8 ys8Var3 = new ys8(eVar2, 2, false);
                        ys8Var3.A0();
                        eVar2.showDialog(ys8Var3);
                        break;
                    case 3:
                        ys8 ys8Var4 = new ys8(eVar2, 8, false);
                        ys8Var4.A0();
                        eVar2.showDialog(ys8Var4);
                        break;
                    case 4:
                        ys8 ys8Var5 = new ys8(eVar2, 3, false);
                        ys8Var5.A0();
                        eVar2.showDialog(ys8Var5);
                        break;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 6:
                        ys8 ys8Var6 = new ys8(eVar2, 4, false);
                        ys8Var6.A0();
                        eVar2.showDialog(ys8Var6);
                        break;
                    case 7:
                        ys8 ys8Var7 = new ys8(eVar2, 5, false);
                        ys8Var7.A0();
                        eVar2.showDialog(ys8Var7);
                        break;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        ys8 ys8Var8 = new ys8(eVar2, 9, false);
                        ys8Var8.A0();
                        eVar2.showDialog(ys8Var8);
                        break;
                    case 10:
                        ys8 ys8Var9 = new ys8(eVar2, 6, false);
                        ys8Var9.A0();
                        eVar2.showDialog(ys8Var9);
                        break;
                    case 11:
                        ys8 ys8Var10 = new ys8(eVar2, 7, false);
                        ys8Var10.A0();
                        eVar2.showDialog(ys8Var10);
                        break;
                    case 12:
                        ys8 ys8Var11 = new ys8(eVar2, 10, false);
                        ys8Var11.A0();
                        eVar2.showDialog(ys8Var11);
                        break;
                    case 13:
                        ys8 ys8Var12 = new ys8(eVar2, 12, false);
                        ys8Var12.A0();
                        eVar2.showDialog(ys8Var12);
                        break;
                    case 14:
                        eVar2.presentFragment(new je6());
                        break;
                    case 15:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.a0(3);
                        break;
                    case 16:
                        eVar2.presentFragment(new ft(0));
                        break;
                    case 17:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.b0(3);
                        je6Var2.a0(1);
                        break;
                    case 18:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.b0(3);
                        je6Var3.a0(2);
                        break;
                    case 19:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(28700);
                        break;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 21:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        je6Var5.b0(28700);
                        je6Var5.a0(16388);
                        break;
                    case 22:
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(28700);
                        je6Var6.a0(8200);
                        break;
                    case 23:
                        je6 je6Var7 = new je6();
                        eVar2.presentFragment(je6Var7);
                        je6Var7.b0(28700);
                        je6Var7.a0(4112);
                        break;
                    case 24:
                        je6 je6Var8 = new je6();
                        eVar2.presentFragment(je6Var8);
                        je6Var8.a0(360928);
                        break;
                    case 25:
                        je6 je6Var9 = new je6();
                        eVar2.presentFragment(je6Var9);
                        je6Var9.b0(360928);
                        je6Var9.a0(32);
                        break;
                    case 26:
                        je6 je6Var10 = new je6();
                        eVar2.presentFragment(je6Var10);
                        je6Var10.b0(360928);
                        je6Var10.a0(64);
                        break;
                    case 27:
                        eVar2.presentFragment(new ft(1));
                        break;
                    case 28:
                        je6 je6Var11 = new je6();
                        eVar2.presentFragment(je6Var11);
                        je6Var11.b0(360928);
                        je6Var11.a0(128);
                        break;
                    default:
                        je6 je6Var12 = new je6();
                        eVar2.presentFragment(je6Var12);
                        je6Var12.b0(360928);
                        je6Var12.a0(256);
                        break;
                }
            }
        });
        final byte b102 = 18;
        n09 n09Var137 = new n09(903, kh6.L0(2131748599), null, kh6.L0(2131746734), kh6.L0(2131748585), R.drawable.msg2_battery, new Runnable() { // from class: i09
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b102;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        ys8 ys8Var = new ys8(eVar2, 11, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        break;
                    case 1:
                        ys8 ys8Var2 = new ys8(eVar2, 1, false);
                        ys8Var2.A0();
                        eVar2.showDialog(ys8Var2);
                        break;
                    case 2:
                        ys8 ys8Var3 = new ys8(eVar2, 2, false);
                        ys8Var3.A0();
                        eVar2.showDialog(ys8Var3);
                        break;
                    case 3:
                        ys8 ys8Var4 = new ys8(eVar2, 8, false);
                        ys8Var4.A0();
                        eVar2.showDialog(ys8Var4);
                        break;
                    case 4:
                        ys8 ys8Var5 = new ys8(eVar2, 3, false);
                        ys8Var5.A0();
                        eVar2.showDialog(ys8Var5);
                        break;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 6:
                        ys8 ys8Var6 = new ys8(eVar2, 4, false);
                        ys8Var6.A0();
                        eVar2.showDialog(ys8Var6);
                        break;
                    case 7:
                        ys8 ys8Var7 = new ys8(eVar2, 5, false);
                        ys8Var7.A0();
                        eVar2.showDialog(ys8Var7);
                        break;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        ys8 ys8Var8 = new ys8(eVar2, 9, false);
                        ys8Var8.A0();
                        eVar2.showDialog(ys8Var8);
                        break;
                    case 10:
                        ys8 ys8Var9 = new ys8(eVar2, 6, false);
                        ys8Var9.A0();
                        eVar2.showDialog(ys8Var9);
                        break;
                    case 11:
                        ys8 ys8Var10 = new ys8(eVar2, 7, false);
                        ys8Var10.A0();
                        eVar2.showDialog(ys8Var10);
                        break;
                    case 12:
                        ys8 ys8Var11 = new ys8(eVar2, 10, false);
                        ys8Var11.A0();
                        eVar2.showDialog(ys8Var11);
                        break;
                    case 13:
                        ys8 ys8Var12 = new ys8(eVar2, 12, false);
                        ys8Var12.A0();
                        eVar2.showDialog(ys8Var12);
                        break;
                    case 14:
                        eVar2.presentFragment(new je6());
                        break;
                    case 15:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.a0(3);
                        break;
                    case 16:
                        eVar2.presentFragment(new ft(0));
                        break;
                    case 17:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.b0(3);
                        je6Var2.a0(1);
                        break;
                    case 18:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.b0(3);
                        je6Var3.a0(2);
                        break;
                    case 19:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(28700);
                        break;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 21:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        je6Var5.b0(28700);
                        je6Var5.a0(16388);
                        break;
                    case 22:
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(28700);
                        je6Var6.a0(8200);
                        break;
                    case 23:
                        je6 je6Var7 = new je6();
                        eVar2.presentFragment(je6Var7);
                        je6Var7.b0(28700);
                        je6Var7.a0(4112);
                        break;
                    case 24:
                        je6 je6Var8 = new je6();
                        eVar2.presentFragment(je6Var8);
                        je6Var8.a0(360928);
                        break;
                    case 25:
                        je6 je6Var9 = new je6();
                        eVar2.presentFragment(je6Var9);
                        je6Var9.b0(360928);
                        je6Var9.a0(32);
                        break;
                    case 26:
                        je6 je6Var10 = new je6();
                        eVar2.presentFragment(je6Var10);
                        je6Var10.b0(360928);
                        je6Var10.a0(64);
                        break;
                    case 27:
                        eVar2.presentFragment(new ft(1));
                        break;
                    case 28:
                        je6 je6Var11 = new je6();
                        eVar2.presentFragment(je6Var11);
                        je6Var11.b0(360928);
                        je6Var11.a0(128);
                        break;
                    default:
                        je6 je6Var12 = new je6();
                        eVar2.presentFragment(je6Var12);
                        je6Var12.b0(360928);
                        je6Var12.a0(256);
                        break;
                }
            }
        });
        final byte b103 = 19;
        n09 n09Var138 = new n09(904, kh6.L0(2131748590), kh6.L0(2131746734), R.drawable.msg2_battery, new Runnable() { // from class: i09
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b103;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        ys8 ys8Var = new ys8(eVar2, 11, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        break;
                    case 1:
                        ys8 ys8Var2 = new ys8(eVar2, 1, false);
                        ys8Var2.A0();
                        eVar2.showDialog(ys8Var2);
                        break;
                    case 2:
                        ys8 ys8Var3 = new ys8(eVar2, 2, false);
                        ys8Var3.A0();
                        eVar2.showDialog(ys8Var3);
                        break;
                    case 3:
                        ys8 ys8Var4 = new ys8(eVar2, 8, false);
                        ys8Var4.A0();
                        eVar2.showDialog(ys8Var4);
                        break;
                    case 4:
                        ys8 ys8Var5 = new ys8(eVar2, 3, false);
                        ys8Var5.A0();
                        eVar2.showDialog(ys8Var5);
                        break;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 6:
                        ys8 ys8Var6 = new ys8(eVar2, 4, false);
                        ys8Var6.A0();
                        eVar2.showDialog(ys8Var6);
                        break;
                    case 7:
                        ys8 ys8Var7 = new ys8(eVar2, 5, false);
                        ys8Var7.A0();
                        eVar2.showDialog(ys8Var7);
                        break;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        ys8 ys8Var8 = new ys8(eVar2, 9, false);
                        ys8Var8.A0();
                        eVar2.showDialog(ys8Var8);
                        break;
                    case 10:
                        ys8 ys8Var9 = new ys8(eVar2, 6, false);
                        ys8Var9.A0();
                        eVar2.showDialog(ys8Var9);
                        break;
                    case 11:
                        ys8 ys8Var10 = new ys8(eVar2, 7, false);
                        ys8Var10.A0();
                        eVar2.showDialog(ys8Var10);
                        break;
                    case 12:
                        ys8 ys8Var11 = new ys8(eVar2, 10, false);
                        ys8Var11.A0();
                        eVar2.showDialog(ys8Var11);
                        break;
                    case 13:
                        ys8 ys8Var12 = new ys8(eVar2, 12, false);
                        ys8Var12.A0();
                        eVar2.showDialog(ys8Var12);
                        break;
                    case 14:
                        eVar2.presentFragment(new je6());
                        break;
                    case 15:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.a0(3);
                        break;
                    case 16:
                        eVar2.presentFragment(new ft(0));
                        break;
                    case 17:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.b0(3);
                        je6Var2.a0(1);
                        break;
                    case 18:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.b0(3);
                        je6Var3.a0(2);
                        break;
                    case 19:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(28700);
                        break;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 21:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        je6Var5.b0(28700);
                        je6Var5.a0(16388);
                        break;
                    case 22:
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(28700);
                        je6Var6.a0(8200);
                        break;
                    case 23:
                        je6 je6Var7 = new je6();
                        eVar2.presentFragment(je6Var7);
                        je6Var7.b0(28700);
                        je6Var7.a0(4112);
                        break;
                    case 24:
                        je6 je6Var8 = new je6();
                        eVar2.presentFragment(je6Var8);
                        je6Var8.a0(360928);
                        break;
                    case 25:
                        je6 je6Var9 = new je6();
                        eVar2.presentFragment(je6Var9);
                        je6Var9.b0(360928);
                        je6Var9.a0(32);
                        break;
                    case 26:
                        je6 je6Var10 = new je6();
                        eVar2.presentFragment(je6Var10);
                        je6Var10.b0(360928);
                        je6Var10.a0(64);
                        break;
                    case 27:
                        eVar2.presentFragment(new ft(1));
                        break;
                    case 28:
                        je6 je6Var11 = new je6();
                        eVar2.presentFragment(je6Var11);
                        je6Var11.b0(360928);
                        je6Var11.a0(128);
                        break;
                    default:
                        je6 je6Var12 = new je6();
                        eVar2.presentFragment(je6Var12);
                        je6Var12.b0(360928);
                        je6Var12.a0(256);
                        break;
                }
            }
        });
        n09Var138.h = "tg://settings/power-saving/emoji";
        final byte b104 = 21;
        n09 n09Var139 = new n09(905, kh6.L0(2131748597), null, kh6.L0(2131746734), kh6.L0(2131748590), R.drawable.msg2_battery, new Runnable() { // from class: i09
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b104;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        ys8 ys8Var = new ys8(eVar2, 11, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        break;
                    case 1:
                        ys8 ys8Var2 = new ys8(eVar2, 1, false);
                        ys8Var2.A0();
                        eVar2.showDialog(ys8Var2);
                        break;
                    case 2:
                        ys8 ys8Var3 = new ys8(eVar2, 2, false);
                        ys8Var3.A0();
                        eVar2.showDialog(ys8Var3);
                        break;
                    case 3:
                        ys8 ys8Var4 = new ys8(eVar2, 8, false);
                        ys8Var4.A0();
                        eVar2.showDialog(ys8Var4);
                        break;
                    case 4:
                        ys8 ys8Var5 = new ys8(eVar2, 3, false);
                        ys8Var5.A0();
                        eVar2.showDialog(ys8Var5);
                        break;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 6:
                        ys8 ys8Var6 = new ys8(eVar2, 4, false);
                        ys8Var6.A0();
                        eVar2.showDialog(ys8Var6);
                        break;
                    case 7:
                        ys8 ys8Var7 = new ys8(eVar2, 5, false);
                        ys8Var7.A0();
                        eVar2.showDialog(ys8Var7);
                        break;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        ys8 ys8Var8 = new ys8(eVar2, 9, false);
                        ys8Var8.A0();
                        eVar2.showDialog(ys8Var8);
                        break;
                    case 10:
                        ys8 ys8Var9 = new ys8(eVar2, 6, false);
                        ys8Var9.A0();
                        eVar2.showDialog(ys8Var9);
                        break;
                    case 11:
                        ys8 ys8Var10 = new ys8(eVar2, 7, false);
                        ys8Var10.A0();
                        eVar2.showDialog(ys8Var10);
                        break;
                    case 12:
                        ys8 ys8Var11 = new ys8(eVar2, 10, false);
                        ys8Var11.A0();
                        eVar2.showDialog(ys8Var11);
                        break;
                    case 13:
                        ys8 ys8Var12 = new ys8(eVar2, 12, false);
                        ys8Var12.A0();
                        eVar2.showDialog(ys8Var12);
                        break;
                    case 14:
                        eVar2.presentFragment(new je6());
                        break;
                    case 15:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.a0(3);
                        break;
                    case 16:
                        eVar2.presentFragment(new ft(0));
                        break;
                    case 17:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.b0(3);
                        je6Var2.a0(1);
                        break;
                    case 18:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.b0(3);
                        je6Var3.a0(2);
                        break;
                    case 19:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(28700);
                        break;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 21:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        je6Var5.b0(28700);
                        je6Var5.a0(16388);
                        break;
                    case 22:
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(28700);
                        je6Var6.a0(8200);
                        break;
                    case 23:
                        je6 je6Var7 = new je6();
                        eVar2.presentFragment(je6Var7);
                        je6Var7.b0(28700);
                        je6Var7.a0(4112);
                        break;
                    case 24:
                        je6 je6Var8 = new je6();
                        eVar2.presentFragment(je6Var8);
                        je6Var8.a0(360928);
                        break;
                    case 25:
                        je6 je6Var9 = new je6();
                        eVar2.presentFragment(je6Var9);
                        je6Var9.b0(360928);
                        je6Var9.a0(32);
                        break;
                    case 26:
                        je6 je6Var10 = new je6();
                        eVar2.presentFragment(je6Var10);
                        je6Var10.b0(360928);
                        je6Var10.a0(64);
                        break;
                    case 27:
                        eVar2.presentFragment(new ft(1));
                        break;
                    case 28:
                        je6 je6Var11 = new je6();
                        eVar2.presentFragment(je6Var11);
                        je6Var11.b0(360928);
                        je6Var11.a0(128);
                        break;
                    default:
                        je6 je6Var12 = new je6();
                        eVar2.presentFragment(je6Var12);
                        je6Var12.b0(360928);
                        je6Var12.a0(256);
                        break;
                }
            }
        });
        final byte b105 = 22;
        n09 n09Var140 = new n09(906, kh6.L0(2131748596), null, kh6.L0(2131746734), kh6.L0(2131748590), R.drawable.msg2_battery, new Runnable() { // from class: i09
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b105;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        ys8 ys8Var = new ys8(eVar2, 11, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        break;
                    case 1:
                        ys8 ys8Var2 = new ys8(eVar2, 1, false);
                        ys8Var2.A0();
                        eVar2.showDialog(ys8Var2);
                        break;
                    case 2:
                        ys8 ys8Var3 = new ys8(eVar2, 2, false);
                        ys8Var3.A0();
                        eVar2.showDialog(ys8Var3);
                        break;
                    case 3:
                        ys8 ys8Var4 = new ys8(eVar2, 8, false);
                        ys8Var4.A0();
                        eVar2.showDialog(ys8Var4);
                        break;
                    case 4:
                        ys8 ys8Var5 = new ys8(eVar2, 3, false);
                        ys8Var5.A0();
                        eVar2.showDialog(ys8Var5);
                        break;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 6:
                        ys8 ys8Var6 = new ys8(eVar2, 4, false);
                        ys8Var6.A0();
                        eVar2.showDialog(ys8Var6);
                        break;
                    case 7:
                        ys8 ys8Var7 = new ys8(eVar2, 5, false);
                        ys8Var7.A0();
                        eVar2.showDialog(ys8Var7);
                        break;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        ys8 ys8Var8 = new ys8(eVar2, 9, false);
                        ys8Var8.A0();
                        eVar2.showDialog(ys8Var8);
                        break;
                    case 10:
                        ys8 ys8Var9 = new ys8(eVar2, 6, false);
                        ys8Var9.A0();
                        eVar2.showDialog(ys8Var9);
                        break;
                    case 11:
                        ys8 ys8Var10 = new ys8(eVar2, 7, false);
                        ys8Var10.A0();
                        eVar2.showDialog(ys8Var10);
                        break;
                    case 12:
                        ys8 ys8Var11 = new ys8(eVar2, 10, false);
                        ys8Var11.A0();
                        eVar2.showDialog(ys8Var11);
                        break;
                    case 13:
                        ys8 ys8Var12 = new ys8(eVar2, 12, false);
                        ys8Var12.A0();
                        eVar2.showDialog(ys8Var12);
                        break;
                    case 14:
                        eVar2.presentFragment(new je6());
                        break;
                    case 15:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.a0(3);
                        break;
                    case 16:
                        eVar2.presentFragment(new ft(0));
                        break;
                    case 17:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.b0(3);
                        je6Var2.a0(1);
                        break;
                    case 18:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.b0(3);
                        je6Var3.a0(2);
                        break;
                    case 19:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(28700);
                        break;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 21:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        je6Var5.b0(28700);
                        je6Var5.a0(16388);
                        break;
                    case 22:
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(28700);
                        je6Var6.a0(8200);
                        break;
                    case 23:
                        je6 je6Var7 = new je6();
                        eVar2.presentFragment(je6Var7);
                        je6Var7.b0(28700);
                        je6Var7.a0(4112);
                        break;
                    case 24:
                        je6 je6Var8 = new je6();
                        eVar2.presentFragment(je6Var8);
                        je6Var8.a0(360928);
                        break;
                    case 25:
                        je6 je6Var9 = new je6();
                        eVar2.presentFragment(je6Var9);
                        je6Var9.b0(360928);
                        je6Var9.a0(32);
                        break;
                    case 26:
                        je6 je6Var10 = new je6();
                        eVar2.presentFragment(je6Var10);
                        je6Var10.b0(360928);
                        je6Var10.a0(64);
                        break;
                    case 27:
                        eVar2.presentFragment(new ft(1));
                        break;
                    case 28:
                        je6 je6Var11 = new je6();
                        eVar2.presentFragment(je6Var11);
                        je6Var11.b0(360928);
                        je6Var11.a0(128);
                        break;
                    default:
                        je6 je6Var12 = new je6();
                        eVar2.presentFragment(je6Var12);
                        je6Var12.b0(360928);
                        je6Var12.a0(256);
                        break;
                }
            }
        });
        final byte b106 = 23;
        n09 n09Var141 = new n09(907, kh6.L0(2131748599), null, kh6.L0(2131746734), kh6.L0(2131748590), R.drawable.msg2_battery, new Runnable() { // from class: i09
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b106;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        ys8 ys8Var = new ys8(eVar2, 11, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        break;
                    case 1:
                        ys8 ys8Var2 = new ys8(eVar2, 1, false);
                        ys8Var2.A0();
                        eVar2.showDialog(ys8Var2);
                        break;
                    case 2:
                        ys8 ys8Var3 = new ys8(eVar2, 2, false);
                        ys8Var3.A0();
                        eVar2.showDialog(ys8Var3);
                        break;
                    case 3:
                        ys8 ys8Var4 = new ys8(eVar2, 8, false);
                        ys8Var4.A0();
                        eVar2.showDialog(ys8Var4);
                        break;
                    case 4:
                        ys8 ys8Var5 = new ys8(eVar2, 3, false);
                        ys8Var5.A0();
                        eVar2.showDialog(ys8Var5);
                        break;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 6:
                        ys8 ys8Var6 = new ys8(eVar2, 4, false);
                        ys8Var6.A0();
                        eVar2.showDialog(ys8Var6);
                        break;
                    case 7:
                        ys8 ys8Var7 = new ys8(eVar2, 5, false);
                        ys8Var7.A0();
                        eVar2.showDialog(ys8Var7);
                        break;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        ys8 ys8Var8 = new ys8(eVar2, 9, false);
                        ys8Var8.A0();
                        eVar2.showDialog(ys8Var8);
                        break;
                    case 10:
                        ys8 ys8Var9 = new ys8(eVar2, 6, false);
                        ys8Var9.A0();
                        eVar2.showDialog(ys8Var9);
                        break;
                    case 11:
                        ys8 ys8Var10 = new ys8(eVar2, 7, false);
                        ys8Var10.A0();
                        eVar2.showDialog(ys8Var10);
                        break;
                    case 12:
                        ys8 ys8Var11 = new ys8(eVar2, 10, false);
                        ys8Var11.A0();
                        eVar2.showDialog(ys8Var11);
                        break;
                    case 13:
                        ys8 ys8Var12 = new ys8(eVar2, 12, false);
                        ys8Var12.A0();
                        eVar2.showDialog(ys8Var12);
                        break;
                    case 14:
                        eVar2.presentFragment(new je6());
                        break;
                    case 15:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.a0(3);
                        break;
                    case 16:
                        eVar2.presentFragment(new ft(0));
                        break;
                    case 17:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.b0(3);
                        je6Var2.a0(1);
                        break;
                    case 18:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.b0(3);
                        je6Var3.a0(2);
                        break;
                    case 19:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(28700);
                        break;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 21:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        je6Var5.b0(28700);
                        je6Var5.a0(16388);
                        break;
                    case 22:
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(28700);
                        je6Var6.a0(8200);
                        break;
                    case 23:
                        je6 je6Var7 = new je6();
                        eVar2.presentFragment(je6Var7);
                        je6Var7.b0(28700);
                        je6Var7.a0(4112);
                        break;
                    case 24:
                        je6 je6Var8 = new je6();
                        eVar2.presentFragment(je6Var8);
                        je6Var8.a0(360928);
                        break;
                    case 25:
                        je6 je6Var9 = new je6();
                        eVar2.presentFragment(je6Var9);
                        je6Var9.b0(360928);
                        je6Var9.a0(32);
                        break;
                    case 26:
                        je6 je6Var10 = new je6();
                        eVar2.presentFragment(je6Var10);
                        je6Var10.b0(360928);
                        je6Var10.a0(64);
                        break;
                    case 27:
                        eVar2.presentFragment(new ft(1));
                        break;
                    case 28:
                        je6 je6Var11 = new je6();
                        eVar2.presentFragment(je6Var11);
                        je6Var11.b0(360928);
                        je6Var11.a0(128);
                        break;
                    default:
                        je6 je6Var12 = new je6();
                        eVar2.presentFragment(je6Var12);
                        je6Var12.b0(360928);
                        je6Var12.a0(256);
                        break;
                }
            }
        });
        final byte b107 = 24;
        n09 n09Var142 = new n09(908, kh6.L0(2131748591), kh6.L0(2131746734), R.drawable.msg2_battery, new Runnable() { // from class: i09
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b107;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        ys8 ys8Var = new ys8(eVar2, 11, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        break;
                    case 1:
                        ys8 ys8Var2 = new ys8(eVar2, 1, false);
                        ys8Var2.A0();
                        eVar2.showDialog(ys8Var2);
                        break;
                    case 2:
                        ys8 ys8Var3 = new ys8(eVar2, 2, false);
                        ys8Var3.A0();
                        eVar2.showDialog(ys8Var3);
                        break;
                    case 3:
                        ys8 ys8Var4 = new ys8(eVar2, 8, false);
                        ys8Var4.A0();
                        eVar2.showDialog(ys8Var4);
                        break;
                    case 4:
                        ys8 ys8Var5 = new ys8(eVar2, 3, false);
                        ys8Var5.A0();
                        eVar2.showDialog(ys8Var5);
                        break;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 6:
                        ys8 ys8Var6 = new ys8(eVar2, 4, false);
                        ys8Var6.A0();
                        eVar2.showDialog(ys8Var6);
                        break;
                    case 7:
                        ys8 ys8Var7 = new ys8(eVar2, 5, false);
                        ys8Var7.A0();
                        eVar2.showDialog(ys8Var7);
                        break;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        ys8 ys8Var8 = new ys8(eVar2, 9, false);
                        ys8Var8.A0();
                        eVar2.showDialog(ys8Var8);
                        break;
                    case 10:
                        ys8 ys8Var9 = new ys8(eVar2, 6, false);
                        ys8Var9.A0();
                        eVar2.showDialog(ys8Var9);
                        break;
                    case 11:
                        ys8 ys8Var10 = new ys8(eVar2, 7, false);
                        ys8Var10.A0();
                        eVar2.showDialog(ys8Var10);
                        break;
                    case 12:
                        ys8 ys8Var11 = new ys8(eVar2, 10, false);
                        ys8Var11.A0();
                        eVar2.showDialog(ys8Var11);
                        break;
                    case 13:
                        ys8 ys8Var12 = new ys8(eVar2, 12, false);
                        ys8Var12.A0();
                        eVar2.showDialog(ys8Var12);
                        break;
                    case 14:
                        eVar2.presentFragment(new je6());
                        break;
                    case 15:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.a0(3);
                        break;
                    case 16:
                        eVar2.presentFragment(new ft(0));
                        break;
                    case 17:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.b0(3);
                        je6Var2.a0(1);
                        break;
                    case 18:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.b0(3);
                        je6Var3.a0(2);
                        break;
                    case 19:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(28700);
                        break;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 21:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        je6Var5.b0(28700);
                        je6Var5.a0(16388);
                        break;
                    case 22:
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(28700);
                        je6Var6.a0(8200);
                        break;
                    case 23:
                        je6 je6Var7 = new je6();
                        eVar2.presentFragment(je6Var7);
                        je6Var7.b0(28700);
                        je6Var7.a0(4112);
                        break;
                    case 24:
                        je6 je6Var8 = new je6();
                        eVar2.presentFragment(je6Var8);
                        je6Var8.a0(360928);
                        break;
                    case 25:
                        je6 je6Var9 = new je6();
                        eVar2.presentFragment(je6Var9);
                        je6Var9.b0(360928);
                        je6Var9.a0(32);
                        break;
                    case 26:
                        je6 je6Var10 = new je6();
                        eVar2.presentFragment(je6Var10);
                        je6Var10.b0(360928);
                        je6Var10.a0(64);
                        break;
                    case 27:
                        eVar2.presentFragment(new ft(1));
                        break;
                    case 28:
                        je6 je6Var11 = new je6();
                        eVar2.presentFragment(je6Var11);
                        je6Var11.b0(360928);
                        je6Var11.a0(128);
                        break;
                    default:
                        je6 je6Var12 = new je6();
                        eVar2.presentFragment(je6Var12);
                        je6Var12.b0(360928);
                        je6Var12.a0(256);
                        break;
                }
            }
        });
        n09Var142.h = "tg://settings/power-saving/effects";
        final byte b108 = 25;
        n09 n09Var143 = new n09(909, kh6.L0(2131748594), null, kh6.L0(2131746734), kh6.L0(2131748591), R.drawable.msg2_battery, new Runnable() { // from class: i09
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b108;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        ys8 ys8Var = new ys8(eVar2, 11, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        break;
                    case 1:
                        ys8 ys8Var2 = new ys8(eVar2, 1, false);
                        ys8Var2.A0();
                        eVar2.showDialog(ys8Var2);
                        break;
                    case 2:
                        ys8 ys8Var3 = new ys8(eVar2, 2, false);
                        ys8Var3.A0();
                        eVar2.showDialog(ys8Var3);
                        break;
                    case 3:
                        ys8 ys8Var4 = new ys8(eVar2, 8, false);
                        ys8Var4.A0();
                        eVar2.showDialog(ys8Var4);
                        break;
                    case 4:
                        ys8 ys8Var5 = new ys8(eVar2, 3, false);
                        ys8Var5.A0();
                        eVar2.showDialog(ys8Var5);
                        break;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 6:
                        ys8 ys8Var6 = new ys8(eVar2, 4, false);
                        ys8Var6.A0();
                        eVar2.showDialog(ys8Var6);
                        break;
                    case 7:
                        ys8 ys8Var7 = new ys8(eVar2, 5, false);
                        ys8Var7.A0();
                        eVar2.showDialog(ys8Var7);
                        break;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        ys8 ys8Var8 = new ys8(eVar2, 9, false);
                        ys8Var8.A0();
                        eVar2.showDialog(ys8Var8);
                        break;
                    case 10:
                        ys8 ys8Var9 = new ys8(eVar2, 6, false);
                        ys8Var9.A0();
                        eVar2.showDialog(ys8Var9);
                        break;
                    case 11:
                        ys8 ys8Var10 = new ys8(eVar2, 7, false);
                        ys8Var10.A0();
                        eVar2.showDialog(ys8Var10);
                        break;
                    case 12:
                        ys8 ys8Var11 = new ys8(eVar2, 10, false);
                        ys8Var11.A0();
                        eVar2.showDialog(ys8Var11);
                        break;
                    case 13:
                        ys8 ys8Var12 = new ys8(eVar2, 12, false);
                        ys8Var12.A0();
                        eVar2.showDialog(ys8Var12);
                        break;
                    case 14:
                        eVar2.presentFragment(new je6());
                        break;
                    case 15:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.a0(3);
                        break;
                    case 16:
                        eVar2.presentFragment(new ft(0));
                        break;
                    case 17:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.b0(3);
                        je6Var2.a0(1);
                        break;
                    case 18:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.b0(3);
                        je6Var3.a0(2);
                        break;
                    case 19:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(28700);
                        break;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 21:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        je6Var5.b0(28700);
                        je6Var5.a0(16388);
                        break;
                    case 22:
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(28700);
                        je6Var6.a0(8200);
                        break;
                    case 23:
                        je6 je6Var7 = new je6();
                        eVar2.presentFragment(je6Var7);
                        je6Var7.b0(28700);
                        je6Var7.a0(4112);
                        break;
                    case 24:
                        je6 je6Var8 = new je6();
                        eVar2.presentFragment(je6Var8);
                        je6Var8.a0(360928);
                        break;
                    case 25:
                        je6 je6Var9 = new je6();
                        eVar2.presentFragment(je6Var9);
                        je6Var9.b0(360928);
                        je6Var9.a0(32);
                        break;
                    case 26:
                        je6 je6Var10 = new je6();
                        eVar2.presentFragment(je6Var10);
                        je6Var10.b0(360928);
                        je6Var10.a0(64);
                        break;
                    case 27:
                        eVar2.presentFragment(new ft(1));
                        break;
                    case 28:
                        je6 je6Var11 = new je6();
                        eVar2.presentFragment(je6Var11);
                        je6Var11.b0(360928);
                        je6Var11.a0(128);
                        break;
                    default:
                        je6 je6Var12 = new je6();
                        eVar2.presentFragment(je6Var12);
                        je6Var12.b0(360928);
                        je6Var12.a0(256);
                        break;
                }
            }
        });
        n09Var143.h = "tg://settings/power-saving/background";
        final byte b109 = 26;
        n09 n09Var144 = new n09(910, kh6.L0(2131748582), null, kh6.L0(2131746734), kh6.L0(2131748591), R.drawable.msg2_battery, new Runnable() { // from class: i09
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b109;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        ys8 ys8Var = new ys8(eVar2, 11, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        break;
                    case 1:
                        ys8 ys8Var2 = new ys8(eVar2, 1, false);
                        ys8Var2.A0();
                        eVar2.showDialog(ys8Var2);
                        break;
                    case 2:
                        ys8 ys8Var3 = new ys8(eVar2, 2, false);
                        ys8Var3.A0();
                        eVar2.showDialog(ys8Var3);
                        break;
                    case 3:
                        ys8 ys8Var4 = new ys8(eVar2, 8, false);
                        ys8Var4.A0();
                        eVar2.showDialog(ys8Var4);
                        break;
                    case 4:
                        ys8 ys8Var5 = new ys8(eVar2, 3, false);
                        ys8Var5.A0();
                        eVar2.showDialog(ys8Var5);
                        break;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 6:
                        ys8 ys8Var6 = new ys8(eVar2, 4, false);
                        ys8Var6.A0();
                        eVar2.showDialog(ys8Var6);
                        break;
                    case 7:
                        ys8 ys8Var7 = new ys8(eVar2, 5, false);
                        ys8Var7.A0();
                        eVar2.showDialog(ys8Var7);
                        break;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        ys8 ys8Var8 = new ys8(eVar2, 9, false);
                        ys8Var8.A0();
                        eVar2.showDialog(ys8Var8);
                        break;
                    case 10:
                        ys8 ys8Var9 = new ys8(eVar2, 6, false);
                        ys8Var9.A0();
                        eVar2.showDialog(ys8Var9);
                        break;
                    case 11:
                        ys8 ys8Var10 = new ys8(eVar2, 7, false);
                        ys8Var10.A0();
                        eVar2.showDialog(ys8Var10);
                        break;
                    case 12:
                        ys8 ys8Var11 = new ys8(eVar2, 10, false);
                        ys8Var11.A0();
                        eVar2.showDialog(ys8Var11);
                        break;
                    case 13:
                        ys8 ys8Var12 = new ys8(eVar2, 12, false);
                        ys8Var12.A0();
                        eVar2.showDialog(ys8Var12);
                        break;
                    case 14:
                        eVar2.presentFragment(new je6());
                        break;
                    case 15:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.a0(3);
                        break;
                    case 16:
                        eVar2.presentFragment(new ft(0));
                        break;
                    case 17:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.b0(3);
                        je6Var2.a0(1);
                        break;
                    case 18:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.b0(3);
                        je6Var3.a0(2);
                        break;
                    case 19:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(28700);
                        break;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 21:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        je6Var5.b0(28700);
                        je6Var5.a0(16388);
                        break;
                    case 22:
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(28700);
                        je6Var6.a0(8200);
                        break;
                    case 23:
                        je6 je6Var7 = new je6();
                        eVar2.presentFragment(je6Var7);
                        je6Var7.b0(28700);
                        je6Var7.a0(4112);
                        break;
                    case 24:
                        je6 je6Var8 = new je6();
                        eVar2.presentFragment(je6Var8);
                        je6Var8.a0(360928);
                        break;
                    case 25:
                        je6 je6Var9 = new je6();
                        eVar2.presentFragment(je6Var9);
                        je6Var9.b0(360928);
                        je6Var9.a0(32);
                        break;
                    case 26:
                        je6 je6Var10 = new je6();
                        eVar2.presentFragment(je6Var10);
                        je6Var10.b0(360928);
                        je6Var10.a0(64);
                        break;
                    case 27:
                        eVar2.presentFragment(new ft(1));
                        break;
                    case 28:
                        je6 je6Var11 = new je6();
                        eVar2.presentFragment(je6Var11);
                        je6Var11.b0(360928);
                        je6Var11.a0(128);
                        break;
                    default:
                        je6 je6Var12 = new je6();
                        eVar2.presentFragment(je6Var12);
                        je6Var12.b0(360928);
                        je6Var12.a0(256);
                        break;
                }
            }
        });
        final byte b110 = 28;
        n09 n09Var145 = new n09(911, kh6.L0(2131748586), null, kh6.L0(2131746734), kh6.L0(2131748591), R.drawable.msg2_battery, new Runnable() { // from class: i09
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b110;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        ys8 ys8Var = new ys8(eVar2, 11, false);
                        ys8Var.A0();
                        eVar2.showDialog(ys8Var);
                        break;
                    case 1:
                        ys8 ys8Var2 = new ys8(eVar2, 1, false);
                        ys8Var2.A0();
                        eVar2.showDialog(ys8Var2);
                        break;
                    case 2:
                        ys8 ys8Var3 = new ys8(eVar2, 2, false);
                        ys8Var3.A0();
                        eVar2.showDialog(ys8Var3);
                        break;
                    case 3:
                        ys8 ys8Var4 = new ys8(eVar2, 8, false);
                        ys8Var4.A0();
                        eVar2.showDialog(ys8Var4);
                        break;
                    case 4:
                        ys8 ys8Var5 = new ys8(eVar2, 3, false);
                        ys8Var5.A0();
                        eVar2.showDialog(ys8Var5);
                        break;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 6:
                        ys8 ys8Var6 = new ys8(eVar2, 4, false);
                        ys8Var6.A0();
                        eVar2.showDialog(ys8Var6);
                        break;
                    case 7:
                        ys8 ys8Var7 = new ys8(eVar2, 5, false);
                        ys8Var7.A0();
                        eVar2.showDialog(ys8Var7);
                        break;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        ys8 ys8Var8 = new ys8(eVar2, 9, false);
                        ys8Var8.A0();
                        eVar2.showDialog(ys8Var8);
                        break;
                    case 10:
                        ys8 ys8Var9 = new ys8(eVar2, 6, false);
                        ys8Var9.A0();
                        eVar2.showDialog(ys8Var9);
                        break;
                    case 11:
                        ys8 ys8Var10 = new ys8(eVar2, 7, false);
                        ys8Var10.A0();
                        eVar2.showDialog(ys8Var10);
                        break;
                    case 12:
                        ys8 ys8Var11 = new ys8(eVar2, 10, false);
                        ys8Var11.A0();
                        eVar2.showDialog(ys8Var11);
                        break;
                    case 13:
                        ys8 ys8Var12 = new ys8(eVar2, 12, false);
                        ys8Var12.A0();
                        eVar2.showDialog(ys8Var12);
                        break;
                    case 14:
                        eVar2.presentFragment(new je6());
                        break;
                    case 15:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.a0(3);
                        break;
                    case 16:
                        eVar2.presentFragment(new ft(0));
                        break;
                    case 17:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.b0(3);
                        je6Var2.a0(1);
                        break;
                    case 18:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.b0(3);
                        je6Var3.a0(2);
                        break;
                    case 19:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(28700);
                        break;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 21:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        je6Var5.b0(28700);
                        je6Var5.a0(16388);
                        break;
                    case 22:
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(28700);
                        je6Var6.a0(8200);
                        break;
                    case 23:
                        je6 je6Var7 = new je6();
                        eVar2.presentFragment(je6Var7);
                        je6Var7.b0(28700);
                        je6Var7.a0(4112);
                        break;
                    case 24:
                        je6 je6Var8 = new je6();
                        eVar2.presentFragment(je6Var8);
                        je6Var8.a0(360928);
                        break;
                    case 25:
                        je6 je6Var9 = new je6();
                        eVar2.presentFragment(je6Var9);
                        je6Var9.b0(360928);
                        je6Var9.a0(32);
                        break;
                    case 26:
                        je6 je6Var10 = new je6();
                        eVar2.presentFragment(je6Var10);
                        je6Var10.b0(360928);
                        je6Var10.a0(64);
                        break;
                    case 27:
                        eVar2.presentFragment(new ft(1));
                        break;
                    case 28:
                        je6 je6Var11 = new je6();
                        eVar2.presentFragment(je6Var11);
                        je6Var11.b0(360928);
                        je6Var11.a0(128);
                        break;
                    default:
                        je6 je6Var12 = new je6();
                        eVar2.presentFragment(je6Var12);
                        je6Var12.b0(360928);
                        je6Var12.a0(256);
                        break;
                }
            }
        });
        if (bna.e()) {
            final byte b111 = 29;
            n09Var21 = new n09(dv7.w5, kh6.L0(2131748593), null, kh6.L0(2131746734), kh6.L0(2131748591), R.drawable.msg2_battery, new Runnable() { // from class: i09
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b111;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            ys8 ys8Var = new ys8(eVar2, 11, false);
                            ys8Var.A0();
                            eVar2.showDialog(ys8Var);
                            break;
                        case 1:
                            ys8 ys8Var2 = new ys8(eVar2, 1, false);
                            ys8Var2.A0();
                            eVar2.showDialog(ys8Var2);
                            break;
                        case 2:
                            ys8 ys8Var3 = new ys8(eVar2, 2, false);
                            ys8Var3.A0();
                            eVar2.showDialog(ys8Var3);
                            break;
                        case 3:
                            ys8 ys8Var4 = new ys8(eVar2, 8, false);
                            ys8Var4.A0();
                            eVar2.showDialog(ys8Var4);
                            break;
                        case 4:
                            ys8 ys8Var5 = new ys8(eVar2, 3, false);
                            ys8Var5.A0();
                            eVar2.showDialog(ys8Var5);
                            break;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 6:
                            ys8 ys8Var6 = new ys8(eVar2, 4, false);
                            ys8Var6.A0();
                            eVar2.showDialog(ys8Var6);
                            break;
                        case 7:
                            ys8 ys8Var7 = new ys8(eVar2, 5, false);
                            ys8Var7.A0();
                            eVar2.showDialog(ys8Var7);
                            break;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 9:
                            ys8 ys8Var8 = new ys8(eVar2, 9, false);
                            ys8Var8.A0();
                            eVar2.showDialog(ys8Var8);
                            break;
                        case 10:
                            ys8 ys8Var9 = new ys8(eVar2, 6, false);
                            ys8Var9.A0();
                            eVar2.showDialog(ys8Var9);
                            break;
                        case 11:
                            ys8 ys8Var10 = new ys8(eVar2, 7, false);
                            ys8Var10.A0();
                            eVar2.showDialog(ys8Var10);
                            break;
                        case 12:
                            ys8 ys8Var11 = new ys8(eVar2, 10, false);
                            ys8Var11.A0();
                            eVar2.showDialog(ys8Var11);
                            break;
                        case 13:
                            ys8 ys8Var12 = new ys8(eVar2, 12, false);
                            ys8Var12.A0();
                            eVar2.showDialog(ys8Var12);
                            break;
                        case 14:
                            eVar2.presentFragment(new je6());
                            break;
                        case 15:
                            je6 je6Var = new je6();
                            eVar2.presentFragment(je6Var);
                            je6Var.a0(3);
                            break;
                        case 16:
                            eVar2.presentFragment(new ft(0));
                            break;
                        case 17:
                            je6 je6Var2 = new je6();
                            eVar2.presentFragment(je6Var2);
                            je6Var2.b0(3);
                            je6Var2.a0(1);
                            break;
                        case 18:
                            je6 je6Var3 = new je6();
                            eVar2.presentFragment(je6Var3);
                            je6Var3.b0(3);
                            je6Var3.a0(2);
                            break;
                        case 19:
                            je6 je6Var4 = new je6();
                            eVar2.presentFragment(je6Var4);
                            je6Var4.a0(28700);
                            break;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 21:
                            je6 je6Var5 = new je6();
                            eVar2.presentFragment(je6Var5);
                            je6Var5.b0(28700);
                            je6Var5.a0(16388);
                            break;
                        case 22:
                            je6 je6Var6 = new je6();
                            eVar2.presentFragment(je6Var6);
                            je6Var6.b0(28700);
                            je6Var6.a0(8200);
                            break;
                        case 23:
                            je6 je6Var7 = new je6();
                            eVar2.presentFragment(je6Var7);
                            je6Var7.b0(28700);
                            je6Var7.a0(4112);
                            break;
                        case 24:
                            je6 je6Var8 = new je6();
                            eVar2.presentFragment(je6Var8);
                            je6Var8.a0(360928);
                            break;
                        case 25:
                            je6 je6Var9 = new je6();
                            eVar2.presentFragment(je6Var9);
                            je6Var9.b0(360928);
                            je6Var9.a0(32);
                            break;
                        case 26:
                            je6 je6Var10 = new je6();
                            eVar2.presentFragment(je6Var10);
                            je6Var10.b0(360928);
                            je6Var10.a0(64);
                            break;
                        case 27:
                            eVar2.presentFragment(new ft(1));
                            break;
                        case 28:
                            je6 je6Var11 = new je6();
                            eVar2.presentFragment(je6Var11);
                            je6Var11.b0(360928);
                            je6Var11.a0(128);
                            break;
                        default:
                            je6 je6Var12 = new je6();
                            eVar2.presentFragment(je6Var12);
                            je6Var12.b0(360928);
                            je6Var12.a0(256);
                            break;
                    }
                }
            });
        } else {
            n09Var21 = null;
        }
        final byte b112 = 0;
        n09 n09Var146 = new n09(912, kh6.L0(2131748587), null, kh6.L0(2131746734), kh6.L0(2131748591), R.drawable.msg2_battery, new Runnable() { // from class: j09
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b112;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.b0(360928);
                        je6Var.a0(32768);
                        break;
                    case 1:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.a0(1024);
                        break;
                    case 4:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(2048);
                        break;
                    case 5:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        while (true) {
                            ArrayList arrayList = je6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((de6) arrayList.get(i)).f) {
                                je6Var5.b.j1(new qh(je6Var5, i, (byte) 11));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        break;
                    case 11:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131743826, null));
                        break;
                    case 12:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131746449, null));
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
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(3);
                        je6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        xv8 xv8Var = new xv8();
                        xv8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(xv8Var);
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
        n09 n09Var147 = new n09(913, kh6.L0(2131748592), kh6.L0(2131746734), R.drawable.msg2_battery, new Runnable() { // from class: j09
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b113;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.b0(360928);
                        je6Var.a0(32768);
                        break;
                    case 1:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.a0(1024);
                        break;
                    case 4:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(2048);
                        break;
                    case 5:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        while (true) {
                            ArrayList arrayList = je6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((de6) arrayList.get(i)).f) {
                                je6Var5.b.j1(new qh(je6Var5, i, (byte) 11));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        break;
                    case 11:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131743826, null));
                        break;
                    case 12:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131746449, null));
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
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(3);
                        je6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        xv8 xv8Var = new xv8();
                        xv8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(xv8Var);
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
        n09Var147.h = "tg://settings/power-saving/call-animations";
        final byte b114 = 3;
        n09 n09Var148 = new n09(dv7.q3, kh6.L0(2131748595), kh6.L0(2131746734), R.drawable.msg2_battery, new Runnable() { // from class: j09
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b114;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.b0(360928);
                        je6Var.a0(32768);
                        break;
                    case 1:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.a0(1024);
                        break;
                    case 4:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(2048);
                        break;
                    case 5:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        while (true) {
                            ArrayList arrayList = je6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((de6) arrayList.get(i)).f) {
                                je6Var5.b.j1(new qh(je6Var5, i, (byte) 11));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        break;
                    case 11:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131743826, null));
                        break;
                    case 12:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131746449, null));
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
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(3);
                        je6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        xv8 xv8Var = new xv8();
                        xv8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(xv8Var);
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
        n09Var148.h = "tg://settings/power-saving/videos";
        final byte b115 = 4;
        n09 n09Var149 = new n09(dv7.p3, kh6.L0(2131748598), kh6.L0(2131746734), R.drawable.msg2_battery, new Runnable() { // from class: j09
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b115;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.b0(360928);
                        je6Var.a0(32768);
                        break;
                    case 1:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.a0(1024);
                        break;
                    case 4:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(2048);
                        break;
                    case 5:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        while (true) {
                            ArrayList arrayList = je6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((de6) arrayList.get(i)).f) {
                                je6Var5.b.j1(new qh(je6Var5, i, (byte) 11));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        break;
                    case 11:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131743826, null));
                        break;
                    case 12:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131746449, null));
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
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(3);
                        je6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        xv8 xv8Var = new xv8();
                        xv8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(xv8Var);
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
        n09Var149.h = "tg://settings/power-saving/gifs";
        final byte b116 = 5;
        n09 n09Var150 = new n09(914, kh6.L0(2131748581), kh6.L0(2131746734), R.drawable.msg2_battery, new Runnable() { // from class: j09
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b116;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.b0(360928);
                        je6Var.a0(32768);
                        break;
                    case 1:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.a0(1024);
                        break;
                    case 4:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(2048);
                        break;
                    case 5:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        while (true) {
                            ArrayList arrayList = je6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((de6) arrayList.get(i)).f) {
                                je6Var5.b.j1(new qh(je6Var5, i, (byte) 11));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        break;
                    case 11:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131743826, null));
                        break;
                    case 12:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131746449, null));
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
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(3);
                        je6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        xv8 xv8Var = new xv8();
                        xv8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(xv8Var);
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
        n09Var150.h = "tg://settings/power-saving/transitions";
        final byte b117 = 6;
        n09 n09Var151 = new n09(400, kh6.L0(2131748792), R.drawable.msg2_language, new Runnable() { // from class: j09
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b117;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.b0(360928);
                        je6Var.a0(32768);
                        break;
                    case 1:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.a0(1024);
                        break;
                    case 4:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(2048);
                        break;
                    case 5:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        while (true) {
                            ArrayList arrayList = je6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((de6) arrayList.get(i)).f) {
                                je6Var5.b.j1(new qh(je6Var5, i, (byte) 11));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        break;
                    case 11:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131743826, null));
                        break;
                    case 12:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131746449, null));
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
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(3);
                        je6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        xv8 xv8Var = new xv8();
                        xv8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(xv8Var);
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
        n09Var151.h = "tg://settings/language";
        final byte b118 = 7;
        n09 n09Var152 = new n09(405, kh6.L0(2131744991), kh6.L0(2131748792), R.drawable.msg2_language, new Runnable() { // from class: j09
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b118;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.b0(360928);
                        je6Var.a0(32768);
                        break;
                    case 1:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.a0(1024);
                        break;
                    case 4:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(2048);
                        break;
                    case 5:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        while (true) {
                            ArrayList arrayList = je6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((de6) arrayList.get(i)).f) {
                                je6Var5.b.j1(new qh(je6Var5, i, (byte) 11));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        break;
                    case 11:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131743826, null));
                        break;
                    case 12:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131746449, null));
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
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(3);
                        je6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        xv8 xv8Var = new xv8();
                        xv8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(xv8Var);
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
        n09Var152.h = "tg://settings/language/show-button";
        if (xi7.s1(currentAccount).l4.s()) {
            final byte b119 = 9;
            n09 n09Var153 = new n09(406, kh6.L0(2131751316), kh6.L0(2131748792), R.drawable.msg2_language, new Runnable() { // from class: j09
                @Override // java.lang.Runnable
                public final void run() {
                    byte b522 = b119;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b522) {
                        case 0:
                            je6 je6Var = new je6();
                            eVar2.presentFragment(je6Var);
                            je6Var.b0(360928);
                            je6Var.a0(32768);
                            break;
                        case 1:
                            je6 je6Var2 = new je6();
                            eVar2.presentFragment(je6Var2);
                            je6Var2.a0(512);
                            break;
                        case 2:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 3:
                            je6 je6Var3 = new je6();
                            eVar2.presentFragment(je6Var3);
                            je6Var3.a0(1024);
                            break;
                        case 4:
                            je6 je6Var4 = new je6();
                            eVar2.presentFragment(je6Var4);
                            je6Var4.a0(2048);
                            break;
                        case 5:
                            je6 je6Var5 = new je6();
                            eVar2.presentFragment(je6Var5);
                            while (true) {
                                ArrayList arrayList = je6Var5.s;
                                if (i >= arrayList.size()) {
                                    break;
                                } else if (((de6) arrayList.get(i)).f) {
                                    je6Var5.b.j1(new qh(je6Var5, i, (byte) 11));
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
                            eVar2.showDialog(dk.R(eVar2, null));
                            break;
                        case 11:
                            v11.u(eVar2.getParentActivity(), kh6.M0(2131743826, null));
                            break;
                        case 12:
                            v11.u(eVar2.getParentActivity(), kh6.M0(2131746449, null));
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
                            je6 je6Var6 = new je6();
                            eVar2.presentFragment(je6Var6);
                            je6Var6.b0(3);
                            je6Var6.a0(2);
                            break;
                        case 19:
                            eVar2.presentFragment(new w8(3));
                            break;
                        case 20:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            break;
                        case 21:
                            xv8 xv8Var = new xv8();
                            xv8Var.getMessagesController().F0(true);
                            eVar2.presentFragment(xv8Var);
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
            n09Var153.h = "tg://settings/language/do-not-translate";
            n09Var42 = n09Var153;
        }
        final byte b120 = 10;
        n09 n09Var154 = new n09(402, kh6.L0(2131753971), kh6.L0(2131745143), R.drawable.msg2_help, new Runnable() { // from class: j09
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b120;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.b0(360928);
                        je6Var.a0(32768);
                        break;
                    case 1:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.a0(1024);
                        break;
                    case 4:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(2048);
                        break;
                    case 5:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        while (true) {
                            ArrayList arrayList = je6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((de6) arrayList.get(i)).f) {
                                je6Var5.b.j1(new qh(je6Var5, i, (byte) 11));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        break;
                    case 11:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131743826, null));
                        break;
                    case 12:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131746449, null));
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
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(3);
                        je6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        xv8 xv8Var = new xv8();
                        xv8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(xv8Var);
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
        n09Var154.h = "tg://settings/ask-question";
        final byte b121 = 11;
        n09 n09Var155 = new n09(403, kh6.L0(2131743828), kh6.L0(2131745143), R.drawable.msg2_help, new Runnable() { // from class: j09
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b121;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.b0(360928);
                        je6Var.a0(32768);
                        break;
                    case 1:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.a0(1024);
                        break;
                    case 4:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(2048);
                        break;
                    case 5:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        while (true) {
                            ArrayList arrayList = je6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((de6) arrayList.get(i)).f) {
                                je6Var5.b.j1(new qh(je6Var5, i, (byte) 11));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        break;
                    case 11:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131743826, null));
                        break;
                    case 12:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131746449, null));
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
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(3);
                        je6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        xv8 xv8Var = new xv8();
                        xv8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(xv8Var);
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
        n09Var155.h = "tg://settings/faq";
        final byte b122 = 12;
        n09 n09Var156 = new n09(404, kh6.L0(2131746451), kh6.L0(2131745143), R.drawable.msg2_help, new Runnable() { // from class: j09
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b122;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        je6 je6Var = new je6();
                        eVar2.presentFragment(je6Var);
                        je6Var.b0(360928);
                        je6Var.a0(32768);
                        break;
                    case 1:
                        je6 je6Var2 = new je6();
                        eVar2.presentFragment(je6Var2);
                        je6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        je6 je6Var3 = new je6();
                        eVar2.presentFragment(je6Var3);
                        je6Var3.a0(1024);
                        break;
                    case 4:
                        je6 je6Var4 = new je6();
                        eVar2.presentFragment(je6Var4);
                        je6Var4.a0(2048);
                        break;
                    case 5:
                        je6 je6Var5 = new je6();
                        eVar2.presentFragment(je6Var5);
                        while (true) {
                            ArrayList arrayList = je6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((de6) arrayList.get(i)).f) {
                                je6Var5.b.j1(new qh(je6Var5, i, (byte) 11));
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
                        eVar2.showDialog(dk.R(eVar2, null));
                        break;
                    case 11:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131743826, null));
                        break;
                    case 12:
                        v11.u(eVar2.getParentActivity(), kh6.M0(2131746449, null));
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
                        je6 je6Var6 = new je6();
                        eVar2.presentFragment(je6Var6);
                        je6Var6.b0(3);
                        je6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        xv8 xv8Var = new xv8();
                        xv8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(xv8Var);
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
        n09Var156.h = "tg://settings/privacy-policy";
        return new n09[]{n09Var22, n09Var23, n09Var24, n09Var25, n09Var26, n09Var27, n09Var28, n09Var29, n09Var30, n09Var31, n09Var32, n09Var33, n09Var34, n09Var35, n09Var36, n09Var37, n09Var38, n09Var, n09Var40, n09Var41, n09Var2, n09Var43, n09Var44, n09Var45, n09Var46, n09Var47, n09Var48, n09Var49, n09Var50, n09Var51, n09Var3, n09Var4, n09Var53, n09Var54, n09Var55, n09Var56, n09Var57, n09Var58, n09Var59, n09Var60, n09Var61, n09Var62, n09Var63, n09Var64, n09Var65, n09Var66, n09Var67, n09Var68, n09Var69, n09Var70, n09Var71, n09Var72, n09Var73, n09Var74, n09Var75, n09Var76, n09Var77, n09Var78, n09Var79, n09Var80, n09Var81, n09Var82, n09Var83, n09Var84, n09Var85, n09Var86, n09Var87, n09Var88, n09Var89, n09Var90, n09Var91, n09Var92, n09Var93, n09Var94, n09Var95, n09Var96, n09Var97, n09Var98, n09Var99, n09Var100, n09Var101, n09Var102, n09Var103, n09Var104, n09Var105, n09Var106, n09Var107, n09Var108, n09Var109, n09Var110, n09Var111, n09Var112, n09Var113, n09Var114, n09Var115, n09Var116, n09Var117, n09Var118, n09Var119, n09Var120, n09Var121, n09Var6, n09Var123, n09Var7, n09Var125, n09Var8, n09Var127, n09Var128, n09Var129, n09Var130, n09Var5, n09Var9, n09Var10, n09Var11, n09Var132, n09Var133, n09Var12, n09Var13, n09Var14, n09Var15, n09Var16, n09Var17, n09Var18, n09Var19, n09Var20, n09Var134, n09Var135, n09Var136, n09Var137, n09Var138, n09Var139, n09Var140, n09Var141, n09Var142, n09Var143, n09Var144, n09Var145, n09Var21, n09Var146, n09Var147, n09Var148, n09Var149, n09Var150, n09Var151, n09Var152, n09Var42, n09Var154, n09Var155, n09Var156};
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        return ig9Var.f == 0;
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
            bh4.v(1, arrayList);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Object obj2 = arrayList.get(i);
            if (obj2 instanceof n09) {
                ((n09) obj2).g = i;
            } else if (obj2 instanceof ki7) {
                ((ki7) obj2).d = i;
            }
            linkedHashSet.add(obj2.toString());
        }
        xi7.e1().edit().putStringSet("settingsSearchRecent2", linkedHashSet).commit();
    }

    public final void H() {
        int i = this.f;
        TLRPC.WebPage webPage = xi7.s1(i).l2;
        this.F = webPage;
        if (webPage != null) {
            this.d.addAll(xi7.s1(i).k2);
        }
        if (this.F != null || this.G) {
            return;
        }
        this.G = true;
        TLRPC.TL_messages_getWebPage tL_messages_getWebPage = new TLRPC.TL_messages_getWebPage();
        tL_messages_getWebPage.url = kh6.M0(2131743826, null);
        tL_messages_getWebPage.hash = 0;
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_getWebPage, new z65(this, (byte) 23));
    }

    public final void J(String str) {
        this.E = str;
        if (this.y != null) {
            Utilities.g.a(this.y);
            this.y = null;
        }
        if (!TextUtils.isEmpty(str)) {
            dr3 dr3Var = Utilities.g;
            rz8 rz8Var = new rz8(this, str, (byte) 3);
            this.y = rz8Var;
            dr3Var.c(rz8Var, 300L);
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
                ((ProfileActivity) this.e).P.d.setText(kh6.M0(2131745141, null));
            } catch (Exception e) {
                mf4.g(e, true);
            }
        }
        f();
    }

    public final void K() {
        String[] strArr;
        n09 n09Var;
        HashMap hashMap = new HashMap();
        int i = 0;
        while (true) {
            n09[] n09VarArr = this.c;
            if (i >= n09VarArr.length) {
                break;
            }
            n09 n09Var2 = n09VarArr[i];
            if (n09Var2 != null) {
                hashMap.put(Integer.valueOf(n09Var2.f), this.c[i]);
            }
            i++;
        }
        Set<String> stringSet = xi7.e1().getStringSet("settingsSearchRecent2", null);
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
                        ki7 ki7Var = new ki7(readString, strArr, serializedData.readString(false));
                        ki7Var.d = readInt32;
                        arrayList.add(ki7Var);
                    } else if (readInt322 == 1 && (n09Var = (n09) hashMap.get(Integer.valueOf(serializedData.readInt32(false)))) != null && G(this.f, n09Var.f)) {
                        n09Var.g = readInt32;
                        arrayList.add(n09Var);
                    }
                } catch (Exception unused) {
                }
            }
        }
        Collections.sort(arrayList, new bs7(this, (byte) 11));
    }

    @Override // mf9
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

    @Override // mf9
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

    @Override // mf9
    public final void t(ig9 ig9Var, int i) {
        int i2 = ig9Var.f;
        View view = ig9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                ((bb5) view).setText(kh6.M0(2131745146, null));
                return;
            } else {
                if (i2 == 2) {
                    ((zk5) view).setText(kh6.M0(2131745133, null));
                    return;
                }
                return;
            }
        }
        eka ekaVar = (eka) view;
        if (this.x) {
            int size = this.r.size();
            ArrayList arrayList = this.r;
            if (i >= size) {
                int j = lu2.j(1, i, arrayList);
                ekaVar.a((CharSequence) this.n.get(this.r.size() + j), ((ki7) this.s.get(j)).b, true, j < this.r.size() - 1);
                return;
            } else {
                n09 n09Var = (n09) arrayList.get(i);
                n09 n09Var2 = i > 0 ? (n09) this.r.get(i - 1) : null;
                ekaVar.b((CharSequence) this.n.get(i), n09Var.d, (n09Var2 == null || n09Var2.e != n09Var.e) ? n09Var.e : 0, i < this.r.size() - 1);
                return;
            }
        }
        ArrayList arrayList2 = this.w;
        if (!arrayList2.isEmpty()) {
            i--;
        }
        if (i >= arrayList2.size()) {
            int j2 = lu2.j(1, i, arrayList2);
            ki7 ki7Var = (ki7) this.d.get(j2);
            ekaVar.a(ki7Var.a, ki7Var.b, true, j2 < arrayList2.size() - 1);
            return;
        }
        Object obj = arrayList2.get(i);
        if (obj instanceof n09) {
            n09 n09Var3 = (n09) obj;
            ekaVar.a(n09Var3.a, n09Var3.d, false, i < arrayList2.size() - 1);
        } else if (obj instanceof ki7) {
            ki7 ki7Var2 = (ki7) obj;
            ekaVar.a(ki7Var2.a, ki7Var2.b, true, i < arrayList2.size() - 1);
        }
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        Context context = this.h;
        View zk5Var = i != 0 ? i != 1 ? new zk5(context, 16) : new bb5(context, null) : new eka(context);
        zk5Var.setLayoutParams(new uf9(-1, -2));
        return new re9(zk5Var);
    }
}
