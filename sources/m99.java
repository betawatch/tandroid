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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class m99 extends no9 {
    public String H;
    public TLRPC.WebPage I;
    public boolean J;
    public l99[] c;
    public final e e;
    public final int f;
    public final Context h;
    public boolean x;
    public g49 y;
    public final ArrayList d = new ArrayList();
    public ArrayList n = new ArrayList();
    public ArrayList r = new ArrayList();
    public ArrayList s = new ArrayList();
    public final ArrayList w = new ArrayList();

    public m99(e eVar, Context context) {
        this.e = eVar;
        this.f = eVar.getCurrentAccount();
        this.h = context;
        this.c = I(eVar);
        K();
    }

    public static boolean F(int i, int i2) {
        if (!kq7.w1(i).T3() || mfe.h(i).p()) {
            return i2 == -1 || kq7.w1(i).J0.get(i2, -1) != -1;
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

    public static l99[] I(final e eVar) {
        l99 l99Var;
        l99 l99Var2;
        l99 l99Var3;
        l99 l99Var4;
        l99 l99Var5;
        l99 l99Var6;
        l99 l99Var7;
        l99 l99Var8;
        l99 l99Var9;
        final byte b;
        l99 l99Var10;
        final byte b2;
        l99 l99Var11;
        l99 l99Var12;
        l99 l99Var13;
        l99 l99Var14;
        l99 l99Var15;
        l99 l99Var16;
        l99 l99Var17;
        l99 l99Var18;
        l99 l99Var19;
        l99 l99Var20;
        l99 l99Var21;
        l99 l99Var22;
        final int currentAccount = eVar.getCurrentAccount();
        l99 l99Var23 = new l99(500, qo6.L0(2131751187), 0, new g49(eVar, eVar.getResourceProvider(), (byte) 19));
        final byte b3 = 20;
        l99 l99Var24 = new l99(501, qo6.L0(2131752480), 0, new Runnable() { // from class: h99
            @Override // java.lang.Runnable
            public final void run() {
                byte b4 = b3;
                int i = 0;
                e eVar2 = eVar;
                switch (b4) {
                    case 0:
                        ql6 ql6Var = new ql6();
                        eVar2.presentFragment(ql6Var);
                        ql6Var.j0(360928);
                        ql6Var.i0(256);
                        break;
                    case 1:
                        ql6 ql6Var2 = new ql6();
                        eVar2.presentFragment(ql6Var2);
                        ql6Var2.j0(360928);
                        ql6Var2.i0(32768);
                        break;
                    case 2:
                        ql6 ql6Var3 = new ql6();
                        eVar2.presentFragment(ql6Var3);
                        ql6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        ql6 ql6Var4 = new ql6();
                        eVar2.presentFragment(ql6Var4);
                        ql6Var4.i0(1024);
                        break;
                    case 5:
                        ql6 ql6Var5 = new ql6();
                        eVar2.presentFragment(ql6Var5);
                        ql6Var5.i0(2048);
                        break;
                    case 6:
                        ql6 ql6Var6 = new ql6();
                        eVar2.presentFragment(ql6Var6);
                        while (true) {
                            ArrayList arrayList = ql6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((kl6) arrayList.get(i)).f) {
                                ql6Var6.b.k1(new qi(ql6Var6, i, (byte) 11));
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
                        g31.u(eVar2.getParentActivity(), qo6.M0(2131743689, null));
                        break;
                    case 13:
                        g31.u(eVar2.getParentActivity(), qo6.M0(2131746347, null));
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
                        ql6 ql6Var7 = new ql6();
                        eVar2.presentFragment(ql6Var7);
                        ql6Var7.j0(3);
                        ql6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        u49 u49Var = new u49();
                        u49Var.getMessagesController().H0(true);
                        eVar2.presentFragment(u49Var);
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
        l99Var24.h = "tg://settings/edit/change-number";
        final byte b4 = 2;
        l99 l99Var25 = new l99(502, qo6.L0(2131754461), 0, new Runnable() { // from class: j99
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
                        eVar2.presentFragment(new x91());
                        return;
                    case 20:
                        eVar2.presentFragment(new x91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new x91());
                        return;
                    case 23:
                        eVar2.presentFragment(new x91());
                        return;
                    case 24:
                        eVar2.presentFragment(new xd3());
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
                    } else if (mfe.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xu6(i));
                }
            }
        });
        l99Var25.h = "tg://settings/edit/add-account";
        final byte b5 = 13;
        l99 l99Var26 = new l99(1, qo6.L0(2131747487), R.drawable.msg_notifications, new Runnable() { // from class: j99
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
                        eVar2.presentFragment(new x91());
                        return;
                    case 20:
                        eVar2.presentFragment(new x91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new x91());
                        return;
                    case 23:
                        eVar2.presentFragment(new x91());
                        return;
                    case 24:
                        eVar2.presentFragment(new xd3());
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
                    } else if (mfe.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xu6(i));
                }
            }
        });
        l99Var26.h = "tg://settings/notifications";
        final byte b6 = 25;
        l99 l99Var27 = new l99(2, qo6.L0(2131747443), qo6.L0(2131747487), R.drawable.msg_notifications, new Runnable() { // from class: j99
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
                        eVar2.presentFragment(new x91());
                        return;
                    case 20:
                        eVar2.presentFragment(new x91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new x91());
                        return;
                    case 23:
                        eVar2.presentFragment(new x91());
                        return;
                    case 24:
                        eVar2.presentFragment(new xd3());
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
                    } else if (mfe.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xu6(i));
                }
            }
        });
        l99Var27.h = "tg://settings/notifications/private-chats";
        l99 l99Var28 = new l99(3, qo6.L0(2131747472), qo6.L0(2131747487), R.drawable.msg_notifications, new qi0(eVar, (byte) 11));
        l99Var28.h = "tg://settings/notifications/groups";
        l99 l99Var29 = new l99(4, qo6.L0(2131747486), qo6.L0(2131747487), R.drawable.msg_notifications, new qi0(eVar, (byte) 23));
        l99Var29.h = "tg://settings/notifications/channels";
        final byte b7 = 5;
        l99 l99Var30 = new l99(5, qo6.L0(2131742724), "callsSectionRow", qo6.L0(2131747487), R.drawable.msg_notifications, new Runnable() { // from class: f99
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
                        ayb.s(0, eVar2);
                        break;
                    case 3:
                        ayb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 15:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 16:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        z7b z7bVar = new z7b();
                        z7bVar.w = (byte) 6;
                        z7bVar.p0();
                        eVar2.presentFragment(z7bVar);
                        break;
                    case 19:
                        z7b z7bVar2 = new z7b();
                        z7bVar2.w = (byte) 2;
                        z7bVar2.p0();
                        eVar2.presentFragment(z7bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        z7b z7bVar3 = new z7b();
                        z7bVar3.w = (byte) 1;
                        z7bVar3.p0();
                        eVar2.presentFragment(z7bVar3);
                        break;
                    case 22:
                        z7b z7bVar4 = new z7b();
                        z7bVar4.w = (byte) 4;
                        z7bVar4.p0();
                        eVar2.presentFragment(z7bVar4);
                        break;
                    case 23:
                        z7b z7bVar5 = new z7b();
                        z7bVar5.w = (byte) 3;
                        z7bVar5.p0();
                        eVar2.presentFragment(z7bVar5);
                        break;
                    case 24:
                        z7b z7bVar6 = new z7b();
                        z7bVar6.w = (byte) 10;
                        z7bVar6.p0();
                        eVar2.presentFragment(z7bVar6);
                        break;
                    case 25:
                        z7b z7bVar7 = new z7b();
                        z7bVar7.w = (byte) 11;
                        z7bVar7.p0();
                        eVar2.presentFragment(z7bVar7);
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
        l99 l99Var31 = new l99(6, qo6.L0(2131753687), "badgeNumberSection", qo6.L0(2131747487), R.drawable.msg_notifications, new Runnable() { // from class: f99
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
                        ayb.s(0, eVar2);
                        break;
                    case 3:
                        ayb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 15:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 16:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        z7b z7bVar = new z7b();
                        z7bVar.w = (byte) 6;
                        z7bVar.p0();
                        eVar2.presentFragment(z7bVar);
                        break;
                    case 19:
                        z7b z7bVar2 = new z7b();
                        z7bVar2.w = (byte) 2;
                        z7bVar2.p0();
                        eVar2.presentFragment(z7bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        z7b z7bVar3 = new z7b();
                        z7bVar3.w = (byte) 1;
                        z7bVar3.p0();
                        eVar2.presentFragment(z7bVar3);
                        break;
                    case 22:
                        z7b z7bVar4 = new z7b();
                        z7bVar4.w = (byte) 4;
                        z7bVar4.p0();
                        eVar2.presentFragment(z7bVar4);
                        break;
                    case 23:
                        z7b z7bVar5 = new z7b();
                        z7bVar5.w = (byte) 3;
                        z7bVar5.p0();
                        eVar2.presentFragment(z7bVar5);
                        break;
                    case 24:
                        z7b z7bVar6 = new z7b();
                        z7bVar6.w = (byte) 10;
                        z7bVar6.p0();
                        eVar2.presentFragment(z7bVar6);
                        break;
                    case 25:
                        z7b z7bVar7 = new z7b();
                        z7bVar7.w = (byte) 11;
                        z7bVar7.p0();
                        eVar2.presentFragment(z7bVar7);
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
        l99 l99Var32 = new l99(7, qo6.L0(2131748861), "inappSectionRow", qo6.L0(2131747487), R.drawable.msg_notifications, new Runnable() { // from class: f99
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
                        ayb.s(0, eVar2);
                        break;
                    case 3:
                        ayb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 15:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 16:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        z7b z7bVar = new z7b();
                        z7bVar.w = (byte) 6;
                        z7bVar.p0();
                        eVar2.presentFragment(z7bVar);
                        break;
                    case 19:
                        z7b z7bVar2 = new z7b();
                        z7bVar2.w = (byte) 2;
                        z7bVar2.p0();
                        eVar2.presentFragment(z7bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        z7b z7bVar3 = new z7b();
                        z7bVar3.w = (byte) 1;
                        z7bVar3.p0();
                        eVar2.presentFragment(z7bVar3);
                        break;
                    case 22:
                        z7b z7bVar4 = new z7b();
                        z7bVar4.w = (byte) 4;
                        z7bVar4.p0();
                        eVar2.presentFragment(z7bVar4);
                        break;
                    case 23:
                        z7b z7bVar5 = new z7b();
                        z7bVar5.w = (byte) 3;
                        z7bVar5.p0();
                        eVar2.presentFragment(z7bVar5);
                        break;
                    case 24:
                        z7b z7bVar6 = new z7b();
                        z7bVar6.w = (byte) 10;
                        z7bVar6.p0();
                        eVar2.presentFragment(z7bVar6);
                        break;
                    case 25:
                        z7b z7bVar7 = new z7b();
                        z7bVar7.w = (byte) 11;
                        z7bVar7.p0();
                        eVar2.presentFragment(z7bVar7);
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
        l99 l99Var33 = new l99(8, qo6.L0(2131751713), "contactJoinedRow", qo6.L0(2131747487), R.drawable.msg_notifications, new qi0(eVar, (byte) 28));
        l99Var33.h = "tg://settings/notifications/new-contacts";
        final byte b10 = 9;
        l99 l99Var34 = new l99(9, qo6.L0(2131746792), "pinnedMessageRow", qo6.L0(2131747487), R.drawable.msg_notifications, new Runnable() { // from class: g99
            @Override // java.lang.Runnable
            public final void run() {
                byte b11 = b10;
                e eVar2 = eVar;
                switch (b11) {
                    case 0:
                        w19 w19Var = new w19(eVar2, 0, false);
                        w19Var.B0();
                        eVar2.showDialog(w19Var);
                        break;
                    case 1:
                        w19 w19Var2 = new w19(eVar2, 11, false);
                        w19Var2.B0();
                        eVar2.showDialog(w19Var2);
                        break;
                    case 2:
                        w19 w19Var3 = new w19(eVar2, 1, false);
                        w19Var3.B0();
                        eVar2.showDialog(w19Var3);
                        break;
                    case 3:
                        w19 w19Var4 = new w19(eVar2, 2, false);
                        w19Var4.B0();
                        eVar2.showDialog(w19Var4);
                        break;
                    case 4:
                        w19 w19Var5 = new w19(eVar2, 8, false);
                        w19Var5.B0();
                        eVar2.showDialog(w19Var5);
                        break;
                    case 5:
                        w19 w19Var6 = new w19(eVar2, 3, false);
                        w19Var6.B0();
                        eVar2.showDialog(w19Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        w19 w19Var7 = new w19(eVar2, 4, false);
                        w19Var7.B0();
                        eVar2.showDialog(w19Var7);
                        break;
                    case 8:
                        w19 w19Var8 = new w19(eVar2, 5, false);
                        w19Var8.B0();
                        eVar2.showDialog(w19Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        w19 w19Var9 = new w19(eVar2, 9, false);
                        w19Var9.B0();
                        eVar2.showDialog(w19Var9);
                        break;
                    case 11:
                        w19 w19Var10 = new w19(eVar2, 6, false);
                        w19Var10.B0();
                        eVar2.showDialog(w19Var10);
                        break;
                    case 12:
                        w19 w19Var11 = new w19(eVar2, 7, false);
                        w19Var11.B0();
                        eVar2.showDialog(w19Var11);
                        break;
                    case 13:
                        w19 w19Var12 = new w19(eVar2, 10, false);
                        w19Var12.B0();
                        eVar2.showDialog(w19Var12);
                        break;
                    case 14:
                        w19 w19Var13 = new w19(eVar2, 12, false);
                        w19Var13.B0();
                        eVar2.showDialog(w19Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new ql6());
                        break;
                    case 16:
                        ql6 ql6Var = new ql6();
                        eVar2.presentFragment(ql6Var);
                        ql6Var.i0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new gu(0));
                        break;
                    case 18:
                        ql6 ql6Var2 = new ql6();
                        eVar2.presentFragment(ql6Var2);
                        ql6Var2.j0(3);
                        ql6Var2.i0(1);
                        break;
                    case 19:
                        ql6 ql6Var3 = new ql6();
                        eVar2.presentFragment(ql6Var3);
                        ql6Var3.j0(3);
                        ql6Var3.i0(2);
                        break;
                    case 20:
                        ql6 ql6Var4 = new ql6();
                        eVar2.presentFragment(ql6Var4);
                        ql6Var4.i0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        ql6 ql6Var5 = new ql6();
                        eVar2.presentFragment(ql6Var5);
                        ql6Var5.j0(28700);
                        ql6Var5.i0(16388);
                        break;
                    case 23:
                        ql6 ql6Var6 = new ql6();
                        eVar2.presentFragment(ql6Var6);
                        ql6Var6.j0(28700);
                        ql6Var6.i0(8200);
                        break;
                    case 24:
                        ql6 ql6Var7 = new ql6();
                        eVar2.presentFragment(ql6Var7);
                        ql6Var7.j0(28700);
                        ql6Var7.i0(4112);
                        break;
                    case 25:
                        ql6 ql6Var8 = new ql6();
                        eVar2.presentFragment(ql6Var8);
                        ql6Var8.i0(360928);
                        break;
                    case 26:
                        ql6 ql6Var9 = new ql6();
                        eVar2.presentFragment(ql6Var9);
                        ql6Var9.j0(360928);
                        ql6Var9.i0(32);
                        break;
                    case 27:
                        ql6 ql6Var10 = new ql6();
                        eVar2.presentFragment(ql6Var10);
                        ql6Var10.j0(360928);
                        ql6Var10.i0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new gu(1));
                        break;
                    default:
                        ql6 ql6Var11 = new ql6();
                        eVar2.presentFragment(ql6Var11);
                        ql6Var11.j0(360928);
                        ql6Var11.i0(128);
                        break;
                }
            }
        });
        l99Var34.h = "tg://settings/notifications/pinned-messages";
        final byte b11 = 21;
        l99 l99Var35 = new l99(10, qo6.L0(2131745673), "resetNotificationsRow", qo6.L0(2131747487), R.drawable.msg_notifications, new Runnable() { // from class: g99
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b11;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        w19 w19Var = new w19(eVar2, 0, false);
                        w19Var.B0();
                        eVar2.showDialog(w19Var);
                        break;
                    case 1:
                        w19 w19Var2 = new w19(eVar2, 11, false);
                        w19Var2.B0();
                        eVar2.showDialog(w19Var2);
                        break;
                    case 2:
                        w19 w19Var3 = new w19(eVar2, 1, false);
                        w19Var3.B0();
                        eVar2.showDialog(w19Var3);
                        break;
                    case 3:
                        w19 w19Var4 = new w19(eVar2, 2, false);
                        w19Var4.B0();
                        eVar2.showDialog(w19Var4);
                        break;
                    case 4:
                        w19 w19Var5 = new w19(eVar2, 8, false);
                        w19Var5.B0();
                        eVar2.showDialog(w19Var5);
                        break;
                    case 5:
                        w19 w19Var6 = new w19(eVar2, 3, false);
                        w19Var6.B0();
                        eVar2.showDialog(w19Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        w19 w19Var7 = new w19(eVar2, 4, false);
                        w19Var7.B0();
                        eVar2.showDialog(w19Var7);
                        break;
                    case 8:
                        w19 w19Var8 = new w19(eVar2, 5, false);
                        w19Var8.B0();
                        eVar2.showDialog(w19Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        w19 w19Var9 = new w19(eVar2, 9, false);
                        w19Var9.B0();
                        eVar2.showDialog(w19Var9);
                        break;
                    case 11:
                        w19 w19Var10 = new w19(eVar2, 6, false);
                        w19Var10.B0();
                        eVar2.showDialog(w19Var10);
                        break;
                    case 12:
                        w19 w19Var11 = new w19(eVar2, 7, false);
                        w19Var11.B0();
                        eVar2.showDialog(w19Var11);
                        break;
                    case 13:
                        w19 w19Var12 = new w19(eVar2, 10, false);
                        w19Var12.B0();
                        eVar2.showDialog(w19Var12);
                        break;
                    case 14:
                        w19 w19Var13 = new w19(eVar2, 12, false);
                        w19Var13.B0();
                        eVar2.showDialog(w19Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new ql6());
                        break;
                    case 16:
                        ql6 ql6Var = new ql6();
                        eVar2.presentFragment(ql6Var);
                        ql6Var.i0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new gu(0));
                        break;
                    case 18:
                        ql6 ql6Var2 = new ql6();
                        eVar2.presentFragment(ql6Var2);
                        ql6Var2.j0(3);
                        ql6Var2.i0(1);
                        break;
                    case 19:
                        ql6 ql6Var3 = new ql6();
                        eVar2.presentFragment(ql6Var3);
                        ql6Var3.j0(3);
                        ql6Var3.i0(2);
                        break;
                    case 20:
                        ql6 ql6Var4 = new ql6();
                        eVar2.presentFragment(ql6Var4);
                        ql6Var4.i0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        ql6 ql6Var5 = new ql6();
                        eVar2.presentFragment(ql6Var5);
                        ql6Var5.j0(28700);
                        ql6Var5.i0(16388);
                        break;
                    case 23:
                        ql6 ql6Var6 = new ql6();
                        eVar2.presentFragment(ql6Var6);
                        ql6Var6.j0(28700);
                        ql6Var6.i0(8200);
                        break;
                    case 24:
                        ql6 ql6Var7 = new ql6();
                        eVar2.presentFragment(ql6Var7);
                        ql6Var7.j0(28700);
                        ql6Var7.i0(4112);
                        break;
                    case 25:
                        ql6 ql6Var8 = new ql6();
                        eVar2.presentFragment(ql6Var8);
                        ql6Var8.i0(360928);
                        break;
                    case 26:
                        ql6 ql6Var9 = new ql6();
                        eVar2.presentFragment(ql6Var9);
                        ql6Var9.j0(360928);
                        ql6Var9.i0(32);
                        break;
                    case 27:
                        ql6 ql6Var10 = new ql6();
                        eVar2.presentFragment(ql6Var10);
                        ql6Var10.j0(360928);
                        ql6Var10.i0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new gu(1));
                        break;
                    default:
                        ql6 ql6Var11 = new ql6();
                        eVar2.presentFragment(ql6Var11);
                        ql6Var11.j0(360928);
                        ql6Var11.i0(128);
                        break;
                }
            }
        });
        l99Var35.h = "tg://settings/notifications/reset";
        final byte b12 = 3;
        l99 l99Var36 = new l99(11, qo6.L0(2131747441), "notificationsServiceRow", qo6.L0(2131747487), R.drawable.msg_notifications, new Runnable() { // from class: h99
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b12;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        ql6 ql6Var = new ql6();
                        eVar2.presentFragment(ql6Var);
                        ql6Var.j0(360928);
                        ql6Var.i0(256);
                        break;
                    case 1:
                        ql6 ql6Var2 = new ql6();
                        eVar2.presentFragment(ql6Var2);
                        ql6Var2.j0(360928);
                        ql6Var2.i0(32768);
                        break;
                    case 2:
                        ql6 ql6Var3 = new ql6();
                        eVar2.presentFragment(ql6Var3);
                        ql6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        ql6 ql6Var4 = new ql6();
                        eVar2.presentFragment(ql6Var4);
                        ql6Var4.i0(1024);
                        break;
                    case 5:
                        ql6 ql6Var5 = new ql6();
                        eVar2.presentFragment(ql6Var5);
                        ql6Var5.i0(2048);
                        break;
                    case 6:
                        ql6 ql6Var6 = new ql6();
                        eVar2.presentFragment(ql6Var6);
                        while (true) {
                            ArrayList arrayList = ql6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((kl6) arrayList.get(i)).f) {
                                ql6Var6.b.k1(new qi(ql6Var6, i, (byte) 11));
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
                        g31.u(eVar2.getParentActivity(), qo6.M0(2131743689, null));
                        break;
                    case 13:
                        g31.u(eVar2.getParentActivity(), qo6.M0(2131746347, null));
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
                        ql6 ql6Var7 = new ql6();
                        eVar2.presentFragment(ql6Var7);
                        ql6Var7.j0(3);
                        ql6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        u49 u49Var = new u49();
                        u49Var.getMessagesController().H0(true);
                        eVar2.presentFragment(u49Var);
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
        l99 l99Var37 = new l99(12, qo6.L0(2131747440), "notificationsServiceConnectionRow", qo6.L0(2131747487), R.drawable.msg_notifications, new Runnable() { // from class: h99
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b13;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        ql6 ql6Var = new ql6();
                        eVar2.presentFragment(ql6Var);
                        ql6Var.j0(360928);
                        ql6Var.i0(256);
                        break;
                    case 1:
                        ql6 ql6Var2 = new ql6();
                        eVar2.presentFragment(ql6Var2);
                        ql6Var2.j0(360928);
                        ql6Var2.i0(32768);
                        break;
                    case 2:
                        ql6 ql6Var3 = new ql6();
                        eVar2.presentFragment(ql6Var3);
                        ql6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        ql6 ql6Var4 = new ql6();
                        eVar2.presentFragment(ql6Var4);
                        ql6Var4.i0(1024);
                        break;
                    case 5:
                        ql6 ql6Var5 = new ql6();
                        eVar2.presentFragment(ql6Var5);
                        ql6Var5.i0(2048);
                        break;
                    case 6:
                        ql6 ql6Var6 = new ql6();
                        eVar2.presentFragment(ql6Var6);
                        while (true) {
                            ArrayList arrayList = ql6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((kl6) arrayList.get(i)).f) {
                                ql6Var6.b.k1(new qi(ql6Var6, i, (byte) 11));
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
                        g31.u(eVar2.getParentActivity(), qo6.M0(2131743689, null));
                        break;
                    case 13:
                        g31.u(eVar2.getParentActivity(), qo6.M0(2131746347, null));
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
                        ql6 ql6Var7 = new ql6();
                        eVar2.presentFragment(ql6Var7);
                        ql6Var7.j0(3);
                        ql6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        u49 u49Var = new u49();
                        u49Var.getMessagesController().H0(true);
                        eVar2.presentFragment(u49Var);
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
        l99 l99Var38 = new l99(13, qo6.L0(2131745837), "repeatRow", qo6.L0(2131747487), R.drawable.msg_notifications, new Runnable() { // from class: h99
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b14;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        ql6 ql6Var = new ql6();
                        eVar2.presentFragment(ql6Var);
                        ql6Var.j0(360928);
                        ql6Var.i0(256);
                        break;
                    case 1:
                        ql6 ql6Var2 = new ql6();
                        eVar2.presentFragment(ql6Var2);
                        ql6Var2.j0(360928);
                        ql6Var2.i0(32768);
                        break;
                    case 2:
                        ql6 ql6Var3 = new ql6();
                        eVar2.presentFragment(ql6Var3);
                        ql6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        ql6 ql6Var4 = new ql6();
                        eVar2.presentFragment(ql6Var4);
                        ql6Var4.i0(1024);
                        break;
                    case 5:
                        ql6 ql6Var5 = new ql6();
                        eVar2.presentFragment(ql6Var5);
                        ql6Var5.i0(2048);
                        break;
                    case 6:
                        ql6 ql6Var6 = new ql6();
                        eVar2.presentFragment(ql6Var6);
                        while (true) {
                            ArrayList arrayList = ql6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((kl6) arrayList.get(i)).f) {
                                ql6Var6.b.k1(new qi(ql6Var6, i, (byte) 11));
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
                        g31.u(eVar2.getParentActivity(), qo6.M0(2131743689, null));
                        break;
                    case 13:
                        g31.u(eVar2.getParentActivity(), qo6.M0(2131746347, null));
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
                        ql6 ql6Var7 = new ql6();
                        eVar2.presentFragment(ql6Var7);
                        ql6Var7.j0(3);
                        ql6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        u49 u49Var = new u49();
                        u49Var.getMessagesController().H0(true);
                        eVar2.presentFragment(u49Var);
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
        l99 l99Var39 = new l99(100, qo6.L0(2131746337), R.drawable.msg_secret, new Runnable() { // from class: h99
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b15;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        ql6 ql6Var = new ql6();
                        eVar2.presentFragment(ql6Var);
                        ql6Var.j0(360928);
                        ql6Var.i0(256);
                        break;
                    case 1:
                        ql6 ql6Var2 = new ql6();
                        eVar2.presentFragment(ql6Var2);
                        ql6Var2.j0(360928);
                        ql6Var2.i0(32768);
                        break;
                    case 2:
                        ql6 ql6Var3 = new ql6();
                        eVar2.presentFragment(ql6Var3);
                        ql6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        ql6 ql6Var4 = new ql6();
                        eVar2.presentFragment(ql6Var4);
                        ql6Var4.i0(1024);
                        break;
                    case 5:
                        ql6 ql6Var5 = new ql6();
                        eVar2.presentFragment(ql6Var5);
                        ql6Var5.i0(2048);
                        break;
                    case 6:
                        ql6 ql6Var6 = new ql6();
                        eVar2.presentFragment(ql6Var6);
                        while (true) {
                            ArrayList arrayList = ql6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((kl6) arrayList.get(i)).f) {
                                ql6Var6.b.k1(new qi(ql6Var6, i, (byte) 11));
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
                        g31.u(eVar2.getParentActivity(), qo6.M0(2131743689, null));
                        break;
                    case 13:
                        g31.u(eVar2.getParentActivity(), qo6.M0(2131746347, null));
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
                        ql6 ql6Var7 = new ql6();
                        eVar2.presentFragment(ql6Var7);
                        ql6Var7.j0(3);
                        ql6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        u49 u49Var = new u49();
                        u49Var.getMessagesController().H0(true);
                        eVar2.presentFragment(u49Var);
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
        l99Var39.h = "tg://settings/privacy";
        final byte b16 = 17;
        l99 l99Var40 = new l99(e38.t1, qo6.L0(2131743387), qo6.L0(2131746337), R.drawable.msg2_secret, new Runnable() { // from class: h99
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b16;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        ql6 ql6Var = new ql6();
                        eVar2.presentFragment(ql6Var);
                        ql6Var.j0(360928);
                        ql6Var.i0(256);
                        break;
                    case 1:
                        ql6 ql6Var2 = new ql6();
                        eVar2.presentFragment(ql6Var2);
                        ql6Var2.j0(360928);
                        ql6Var2.i0(32768);
                        break;
                    case 2:
                        ql6 ql6Var3 = new ql6();
                        eVar2.presentFragment(ql6Var3);
                        ql6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        ql6 ql6Var4 = new ql6();
                        eVar2.presentFragment(ql6Var4);
                        ql6Var4.i0(1024);
                        break;
                    case 5:
                        ql6 ql6Var5 = new ql6();
                        eVar2.presentFragment(ql6Var5);
                        ql6Var5.i0(2048);
                        break;
                    case 6:
                        ql6 ql6Var6 = new ql6();
                        eVar2.presentFragment(ql6Var6);
                        while (true) {
                            ArrayList arrayList = ql6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((kl6) arrayList.get(i)).f) {
                                ql6Var6.b.k1(new qi(ql6Var6, i, (byte) 11));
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
                        g31.u(eVar2.getParentActivity(), qo6.M0(2131743689, null));
                        break;
                    case 13:
                        g31.u(eVar2.getParentActivity(), qo6.M0(2131746347, null));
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
                        ql6 ql6Var7 = new ql6();
                        eVar2.presentFragment(ql6Var7);
                        ql6Var7.j0(3);
                        ql6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        u49 u49Var = new u49();
                        u49Var.getMessagesController().H0(true);
                        eVar2.presentFragment(u49Var);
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
        l99Var40.h = "tg://settings/privacy/2sv";
        final byte b17 = 0;
        l99 l99Var41 = new l99(e38.H1, qo6.L0(2131753804), qo6.L0(2131746337), R.drawable.msg2_secret, new Runnable() { // from class: i99
            @Override // java.lang.Runnable
            public final void run() {
                byte b18 = b17;
                e eVar2 = eVar;
                int i = currentAccount;
                switch (b18) {
                    case 0:
                        if (mfe.h(i).t0 >= 0) {
                            eVar2.presentFragment(new o90());
                            break;
                        }
                        break;
                    default:
                        if (!mfe.h(i).p()) {
                            x51 b0 = x51.b0(eVar2);
                            b0.getClass();
                            x41 x41Var = new x41(b0.X(), null);
                            byte b19 = 0;
                            x41Var.h(R.raw.voip_muted, new String[0]);
                            String M0 = qo6.M0(2131746321, null);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                            int indexOf = M0.indexOf(42);
                            int lastIndexOf = M0.lastIndexOf(42);
                            if (indexOf >= 0) {
                                spannableStringBuilder.replace(indexOf, lastIndexOf + 1, (CharSequence) M0.substring(indexOf + 1, lastIndexOf));
                                spannableStringBuilder.setSpan(new u51(b0, b19), indexOf, lastIndexOf - 1, 33);
                            }
                            x41Var.b.setText(spannableStringBuilder);
                            x41Var.b.setSingleLine(false);
                            x41Var.b.setMaxLines(2);
                            b0.b(x41Var, 2750).j();
                            break;
                        } else {
                            eVar2.presentFragment(new PrivacyControlActivity(8, true));
                            break;
                        }
                }
            }
        });
        l99Var41.h = "tg://settings/privacy/auto-delete";
        final byte b18 = 18;
        l99 l99Var42 = new l99(e38.s1, qo6.L0(2131747222), qo6.L0(2131746337), R.drawable.msg2_secret, new Runnable() { // from class: h99
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b18;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        ql6 ql6Var = new ql6();
                        eVar2.presentFragment(ql6Var);
                        ql6Var.j0(360928);
                        ql6Var.i0(256);
                        break;
                    case 1:
                        ql6 ql6Var2 = new ql6();
                        eVar2.presentFragment(ql6Var2);
                        ql6Var2.j0(360928);
                        ql6Var2.i0(32768);
                        break;
                    case 2:
                        ql6 ql6Var3 = new ql6();
                        eVar2.presentFragment(ql6Var3);
                        ql6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        ql6 ql6Var4 = new ql6();
                        eVar2.presentFragment(ql6Var4);
                        ql6Var4.i0(1024);
                        break;
                    case 5:
                        ql6 ql6Var5 = new ql6();
                        eVar2.presentFragment(ql6Var5);
                        ql6Var5.i0(2048);
                        break;
                    case 6:
                        ql6 ql6Var6 = new ql6();
                        eVar2.presentFragment(ql6Var6);
                        while (true) {
                            ArrayList arrayList = ql6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((kl6) arrayList.get(i)).f) {
                                ql6Var6.b.k1(new qi(ql6Var6, i, (byte) 11));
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
                        g31.u(eVar2.getParentActivity(), qo6.M0(2131743689, null));
                        break;
                    case 13:
                        g31.u(eVar2.getParentActivity(), qo6.M0(2131746347, null));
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
                        ql6 ql6Var7 = new ql6();
                        eVar2.presentFragment(ql6Var7);
                        ql6Var7.j0(3);
                        ql6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        u49 u49Var = new u49();
                        u49Var.getMessagesController().H0(true);
                        eVar2.presentFragment(u49Var);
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
        l99Var42.h = "tg://settings/privacy/passcode";
        l99 l99Var43 = null;
        if (pxa.i1) {
            l99Var = l99Var40;
            final byte b19 = 21;
            l99Var2 = new l99(e38.I1, qo6.L0(2131751125), "emailLoginRow", qo6.L0(2131746337), R.drawable.msg2_secret, new Runnable() { // from class: h99
                @Override // java.lang.Runnable
                public final void run() {
                    byte b42 = b19;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b42) {
                        case 0:
                            ql6 ql6Var = new ql6();
                            eVar2.presentFragment(ql6Var);
                            ql6Var.j0(360928);
                            ql6Var.i0(256);
                            break;
                        case 1:
                            ql6 ql6Var2 = new ql6();
                            eVar2.presentFragment(ql6Var2);
                            ql6Var2.j0(360928);
                            ql6Var2.i0(32768);
                            break;
                        case 2:
                            ql6 ql6Var3 = new ql6();
                            eVar2.presentFragment(ql6Var3);
                            ql6Var3.i0(512);
                            break;
                        case 3:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 4:
                            ql6 ql6Var4 = new ql6();
                            eVar2.presentFragment(ql6Var4);
                            ql6Var4.i0(1024);
                            break;
                        case 5:
                            ql6 ql6Var5 = new ql6();
                            eVar2.presentFragment(ql6Var5);
                            ql6Var5.i0(2048);
                            break;
                        case 6:
                            ql6 ql6Var6 = new ql6();
                            eVar2.presentFragment(ql6Var6);
                            while (true) {
                                ArrayList arrayList = ql6Var6.s;
                                if (i >= arrayList.size()) {
                                    break;
                                } else if (((kl6) arrayList.get(i)).f) {
                                    ql6Var6.b.k1(new qi(ql6Var6, i, (byte) 11));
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
                            g31.u(eVar2.getParentActivity(), qo6.M0(2131743689, null));
                            break;
                        case 13:
                            g31.u(eVar2.getParentActivity(), qo6.M0(2131746347, null));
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
                            ql6 ql6Var7 = new ql6();
                            eVar2.presentFragment(ql6Var7);
                            ql6Var7.j0(3);
                            ql6Var7.i0(2);
                            break;
                        case 20:
                            eVar2.presentFragment(new x8(3));
                            break;
                        case 21:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            break;
                        case 22:
                            u49 u49Var = new u49();
                            u49Var.getMessagesController().H0(true);
                            eVar2.presentFragment(u49Var);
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
            l99Var2.h = "tg://settings/privacy/login-email";
        } else {
            l99Var = l99Var40;
            l99Var2 = null;
        }
        final byte b20 = 22;
        l99 l99Var44 = new l99(101, qo6.L0(2131753635), qo6.L0(2131746337), R.drawable.msg_secret, new Runnable() { // from class: h99
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b20;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        ql6 ql6Var = new ql6();
                        eVar2.presentFragment(ql6Var);
                        ql6Var.j0(360928);
                        ql6Var.i0(256);
                        break;
                    case 1:
                        ql6 ql6Var2 = new ql6();
                        eVar2.presentFragment(ql6Var2);
                        ql6Var2.j0(360928);
                        ql6Var2.i0(32768);
                        break;
                    case 2:
                        ql6 ql6Var3 = new ql6();
                        eVar2.presentFragment(ql6Var3);
                        ql6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        ql6 ql6Var4 = new ql6();
                        eVar2.presentFragment(ql6Var4);
                        ql6Var4.i0(1024);
                        break;
                    case 5:
                        ql6 ql6Var5 = new ql6();
                        eVar2.presentFragment(ql6Var5);
                        ql6Var5.i0(2048);
                        break;
                    case 6:
                        ql6 ql6Var6 = new ql6();
                        eVar2.presentFragment(ql6Var6);
                        while (true) {
                            ArrayList arrayList = ql6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((kl6) arrayList.get(i)).f) {
                                ql6Var6.b.k1(new qi(ql6Var6, i, (byte) 11));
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
                        g31.u(eVar2.getParentActivity(), qo6.M0(2131743689, null));
                        break;
                    case 13:
                        g31.u(eVar2.getParentActivity(), qo6.M0(2131746347, null));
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
                        ql6 ql6Var7 = new ql6();
                        eVar2.presentFragment(ql6Var7);
                        ql6Var7.j0(3);
                        ql6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        u49 u49Var = new u49();
                        u49Var.getMessagesController().H0(true);
                        eVar2.presentFragment(u49Var);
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
        l99Var44.h = "tg://settings/privacy/blocked";
        final byte b21 = 23;
        l99 l99Var45 = new l99(e38.u1, qo6.L0(2131745107), R.drawable.msg2_secret, new Runnable() { // from class: h99
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b21;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        ql6 ql6Var = new ql6();
                        eVar2.presentFragment(ql6Var);
                        ql6Var.j0(360928);
                        ql6Var.i0(256);
                        break;
                    case 1:
                        ql6 ql6Var2 = new ql6();
                        eVar2.presentFragment(ql6Var2);
                        ql6Var2.j0(360928);
                        ql6Var2.i0(32768);
                        break;
                    case 2:
                        ql6 ql6Var3 = new ql6();
                        eVar2.presentFragment(ql6Var3);
                        ql6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        ql6 ql6Var4 = new ql6();
                        eVar2.presentFragment(ql6Var4);
                        ql6Var4.i0(1024);
                        break;
                    case 5:
                        ql6 ql6Var5 = new ql6();
                        eVar2.presentFragment(ql6Var5);
                        ql6Var5.i0(2048);
                        break;
                    case 6:
                        ql6 ql6Var6 = new ql6();
                        eVar2.presentFragment(ql6Var6);
                        while (true) {
                            ArrayList arrayList = ql6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((kl6) arrayList.get(i)).f) {
                                ql6Var6.b.k1(new qi(ql6Var6, i, (byte) 11));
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
                        g31.u(eVar2.getParentActivity(), qo6.M0(2131743689, null));
                        break;
                    case 13:
                        g31.u(eVar2.getParentActivity(), qo6.M0(2131746347, null));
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
                        ql6 ql6Var7 = new ql6();
                        eVar2.presentFragment(ql6Var7);
                        ql6Var7.j0(3);
                        ql6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        u49 u49Var = new u49();
                        u49Var.getMessagesController().H0(true);
                        eVar2.presentFragment(u49Var);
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
        l99Var45.h = "tg://settings/devices";
        final byte b22 = 24;
        l99 l99Var46 = new l99(e38.p1, qo6.L0(2131746356), qo6.L0(2131746337), R.drawable.msg_secret, new Runnable() { // from class: h99
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b22;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        ql6 ql6Var = new ql6();
                        eVar2.presentFragment(ql6Var);
                        ql6Var.j0(360928);
                        ql6Var.i0(256);
                        break;
                    case 1:
                        ql6 ql6Var2 = new ql6();
                        eVar2.presentFragment(ql6Var2);
                        ql6Var2.j0(360928);
                        ql6Var2.i0(32768);
                        break;
                    case 2:
                        ql6 ql6Var3 = new ql6();
                        eVar2.presentFragment(ql6Var3);
                        ql6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        ql6 ql6Var4 = new ql6();
                        eVar2.presentFragment(ql6Var4);
                        ql6Var4.i0(1024);
                        break;
                    case 5:
                        ql6 ql6Var5 = new ql6();
                        eVar2.presentFragment(ql6Var5);
                        ql6Var5.i0(2048);
                        break;
                    case 6:
                        ql6 ql6Var6 = new ql6();
                        eVar2.presentFragment(ql6Var6);
                        while (true) {
                            ArrayList arrayList = ql6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((kl6) arrayList.get(i)).f) {
                                ql6Var6.b.k1(new qi(ql6Var6, i, (byte) 11));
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
                        g31.u(eVar2.getParentActivity(), qo6.M0(2131743689, null));
                        break;
                    case 13:
                        g31.u(eVar2.getParentActivity(), qo6.M0(2131746347, null));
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
                        ql6 ql6Var7 = new ql6();
                        eVar2.presentFragment(ql6Var7);
                        ql6Var7.j0(3);
                        ql6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        u49 u49Var = new u49();
                        u49Var.getMessagesController().H0(true);
                        eVar2.presentFragment(u49Var);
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
        l99Var46.h = "tg://settings/privacy/phone-number/";
        final byte b23 = 25;
        l99 l99Var47 = new l99(e38.m1, qo6.L0(2131746381), qo6.L0(2131746337), R.drawable.msg_secret, new Runnable() { // from class: h99
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b23;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        ql6 ql6Var = new ql6();
                        eVar2.presentFragment(ql6Var);
                        ql6Var.j0(360928);
                        ql6Var.i0(256);
                        break;
                    case 1:
                        ql6 ql6Var2 = new ql6();
                        eVar2.presentFragment(ql6Var2);
                        ql6Var2.j0(360928);
                        ql6Var2.i0(32768);
                        break;
                    case 2:
                        ql6 ql6Var3 = new ql6();
                        eVar2.presentFragment(ql6Var3);
                        ql6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        ql6 ql6Var4 = new ql6();
                        eVar2.presentFragment(ql6Var4);
                        ql6Var4.i0(1024);
                        break;
                    case 5:
                        ql6 ql6Var5 = new ql6();
                        eVar2.presentFragment(ql6Var5);
                        ql6Var5.i0(2048);
                        break;
                    case 6:
                        ql6 ql6Var6 = new ql6();
                        eVar2.presentFragment(ql6Var6);
                        while (true) {
                            ArrayList arrayList = ql6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((kl6) arrayList.get(i)).f) {
                                ql6Var6.b.k1(new qi(ql6Var6, i, (byte) 11));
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
                        g31.u(eVar2.getParentActivity(), qo6.M0(2131743689, null));
                        break;
                    case 13:
                        g31.u(eVar2.getParentActivity(), qo6.M0(2131746347, null));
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
                        ql6 ql6Var7 = new ql6();
                        eVar2.presentFragment(ql6Var7);
                        ql6Var7.j0(3);
                        ql6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        u49 u49Var = new u49();
                        u49Var.getMessagesController().H0(true);
                        eVar2.presentFragment(u49Var);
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
        l99Var47.h = "tg://settings/privacy/last-seen";
        final byte b24 = 26;
        l99 l99Var48 = new l99(e38.n1, qo6.L0(2131746343), qo6.L0(2131746337), R.drawable.msg_secret, new Runnable() { // from class: h99
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b24;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        ql6 ql6Var = new ql6();
                        eVar2.presentFragment(ql6Var);
                        ql6Var.j0(360928);
                        ql6Var.i0(256);
                        break;
                    case 1:
                        ql6 ql6Var2 = new ql6();
                        eVar2.presentFragment(ql6Var2);
                        ql6Var2.j0(360928);
                        ql6Var2.i0(32768);
                        break;
                    case 2:
                        ql6 ql6Var3 = new ql6();
                        eVar2.presentFragment(ql6Var3);
                        ql6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        ql6 ql6Var4 = new ql6();
                        eVar2.presentFragment(ql6Var4);
                        ql6Var4.i0(1024);
                        break;
                    case 5:
                        ql6 ql6Var5 = new ql6();
                        eVar2.presentFragment(ql6Var5);
                        ql6Var5.i0(2048);
                        break;
                    case 6:
                        ql6 ql6Var6 = new ql6();
                        eVar2.presentFragment(ql6Var6);
                        while (true) {
                            ArrayList arrayList = ql6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((kl6) arrayList.get(i)).f) {
                                ql6Var6.b.k1(new qi(ql6Var6, i, (byte) 11));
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
                        g31.u(eVar2.getParentActivity(), qo6.M0(2131743689, null));
                        break;
                    case 13:
                        g31.u(eVar2.getParentActivity(), qo6.M0(2131746347, null));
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
                        ql6 ql6Var7 = new ql6();
                        eVar2.presentFragment(ql6Var7);
                        ql6Var7.j0(3);
                        ql6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        u49 u49Var = new u49();
                        u49Var.getMessagesController().H0(true);
                        eVar2.presentFragment(u49Var);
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
        l99Var48.h = "tg://settings/privacy/profile-photos";
        final byte b25 = 27;
        l99 l99Var49 = new l99(e38.o1, qo6.L0(2131746403), qo6.L0(2131746337), R.drawable.msg_secret, new Runnable() { // from class: h99
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b25;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        ql6 ql6Var = new ql6();
                        eVar2.presentFragment(ql6Var);
                        ql6Var.j0(360928);
                        ql6Var.i0(256);
                        break;
                    case 1:
                        ql6 ql6Var2 = new ql6();
                        eVar2.presentFragment(ql6Var2);
                        ql6Var2.j0(360928);
                        ql6Var2.i0(32768);
                        break;
                    case 2:
                        ql6 ql6Var3 = new ql6();
                        eVar2.presentFragment(ql6Var3);
                        ql6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        ql6 ql6Var4 = new ql6();
                        eVar2.presentFragment(ql6Var4);
                        ql6Var4.i0(1024);
                        break;
                    case 5:
                        ql6 ql6Var5 = new ql6();
                        eVar2.presentFragment(ql6Var5);
                        ql6Var5.i0(2048);
                        break;
                    case 6:
                        ql6 ql6Var6 = new ql6();
                        eVar2.presentFragment(ql6Var6);
                        while (true) {
                            ArrayList arrayList = ql6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((kl6) arrayList.get(i)).f) {
                                ql6Var6.b.k1(new qi(ql6Var6, i, (byte) 11));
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
                        g31.u(eVar2.getParentActivity(), qo6.M0(2131743689, null));
                        break;
                    case 13:
                        g31.u(eVar2.getParentActivity(), qo6.M0(2131746347, null));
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
                        ql6 ql6Var7 = new ql6();
                        eVar2.presentFragment(ql6Var7);
                        ql6Var7.j0(3);
                        ql6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        u49 u49Var = new u49();
                        u49Var.getMessagesController().H0(true);
                        eVar2.presentFragment(u49Var);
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
        l99Var49.h = "tg://settings/privacy/forwards";
        final byte b26 = 28;
        l99 l99Var50 = new l99(e38.G1, qo6.L0(2131746366), qo6.L0(2131746337), R.drawable.msg_secret, new Runnable() { // from class: h99
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b26;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        ql6 ql6Var = new ql6();
                        eVar2.presentFragment(ql6Var);
                        ql6Var.j0(360928);
                        ql6Var.i0(256);
                        break;
                    case 1:
                        ql6 ql6Var2 = new ql6();
                        eVar2.presentFragment(ql6Var2);
                        ql6Var2.j0(360928);
                        ql6Var2.i0(32768);
                        break;
                    case 2:
                        ql6 ql6Var3 = new ql6();
                        eVar2.presentFragment(ql6Var3);
                        ql6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        ql6 ql6Var4 = new ql6();
                        eVar2.presentFragment(ql6Var4);
                        ql6Var4.i0(1024);
                        break;
                    case 5:
                        ql6 ql6Var5 = new ql6();
                        eVar2.presentFragment(ql6Var5);
                        ql6Var5.i0(2048);
                        break;
                    case 6:
                        ql6 ql6Var6 = new ql6();
                        eVar2.presentFragment(ql6Var6);
                        while (true) {
                            ArrayList arrayList = ql6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((kl6) arrayList.get(i)).f) {
                                ql6Var6.b.k1(new qi(ql6Var6, i, (byte) 11));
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
                        g31.u(eVar2.getParentActivity(), qo6.M0(2131743689, null));
                        break;
                    case 13:
                        g31.u(eVar2.getParentActivity(), qo6.M0(2131746347, null));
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
                        ql6 ql6Var7 = new ql6();
                        eVar2.presentFragment(ql6Var7);
                        ql6Var7.j0(3);
                        ql6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        u49 u49Var = new u49();
                        u49Var.getMessagesController().H0(true);
                        eVar2.presentFragment(u49Var);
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
        l99Var50.h = "tg://settings/privacy/calls/p2p";
        final byte b27 = 29;
        l99 l99Var51 = new l99(e38.q1, qo6.L0(2131752539), qo6.L0(2131746337), R.drawable.msg_secret, new Runnable() { // from class: h99
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b27;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        ql6 ql6Var = new ql6();
                        eVar2.presentFragment(ql6Var);
                        ql6Var.j0(360928);
                        ql6Var.i0(256);
                        break;
                    case 1:
                        ql6 ql6Var2 = new ql6();
                        eVar2.presentFragment(ql6Var2);
                        ql6Var2.j0(360928);
                        ql6Var2.i0(32768);
                        break;
                    case 2:
                        ql6 ql6Var3 = new ql6();
                        eVar2.presentFragment(ql6Var3);
                        ql6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        ql6 ql6Var4 = new ql6();
                        eVar2.presentFragment(ql6Var4);
                        ql6Var4.i0(1024);
                        break;
                    case 5:
                        ql6 ql6Var5 = new ql6();
                        eVar2.presentFragment(ql6Var5);
                        ql6Var5.i0(2048);
                        break;
                    case 6:
                        ql6 ql6Var6 = new ql6();
                        eVar2.presentFragment(ql6Var6);
                        while (true) {
                            ArrayList arrayList = ql6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((kl6) arrayList.get(i)).f) {
                                ql6Var6.b.k1(new qi(ql6Var6, i, (byte) 11));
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
                        g31.u(eVar2.getParentActivity(), qo6.M0(2131743689, null));
                        break;
                    case 13:
                        g31.u(eVar2.getParentActivity(), qo6.M0(2131746347, null));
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
                        ql6 ql6Var7 = new ql6();
                        eVar2.presentFragment(ql6Var7);
                        ql6Var7.j0(3);
                        ql6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        u49 u49Var = new u49();
                        u49Var.getMessagesController().H0(true);
                        eVar2.presentFragment(u49Var);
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
        l99Var51.h = "tg://settings/privacy/calls";
        final byte b28 = 1;
        l99 l99Var52 = new l99(e38.r1, qo6.L0(2131746383), qo6.L0(2131746337), R.drawable.msg_secret, new Runnable() { // from class: j99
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
                        eVar2.presentFragment(new x91());
                        return;
                    case 20:
                        eVar2.presentFragment(new x91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new x91());
                        return;
                    case 23:
                        eVar2.presentFragment(new x91());
                        return;
                    case 24:
                        eVar2.presentFragment(new xd3());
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
                    } else if (mfe.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xu6(i));
                }
            }
        });
        l99Var52.h = "tg://settings/privacy/invites";
        final byte b29 = 1;
        l99 l99Var53 = new l99(123, qo6.L0(2131746324), qo6.L0(2131746337), R.drawable.msg_secret, new Runnable() { // from class: i99
            @Override // java.lang.Runnable
            public final void run() {
                byte b182 = b29;
                e eVar2 = eVar;
                int i = currentAccount;
                switch (b182) {
                    case 0:
                        if (mfe.h(i).t0 >= 0) {
                            eVar2.presentFragment(new o90());
                            break;
                        }
                        break;
                    default:
                        if (!mfe.h(i).p()) {
                            x51 b0 = x51.b0(eVar2);
                            b0.getClass();
                            x41 x41Var = new x41(b0.X(), null);
                            byte b192 = 0;
                            x41Var.h(R.raw.voip_muted, new String[0]);
                            String M0 = qo6.M0(2131746321, null);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                            int indexOf = M0.indexOf(42);
                            int lastIndexOf = M0.lastIndexOf(42);
                            if (indexOf >= 0) {
                                spannableStringBuilder.replace(indexOf, lastIndexOf + 1, (CharSequence) M0.substring(indexOf + 1, lastIndexOf));
                                spannableStringBuilder.setSpan(new u51(b0, b192), indexOf, lastIndexOf - 1, 33);
                            }
                            x41Var.b.setText(spannableStringBuilder);
                            x41Var.b.setSingleLine(false);
                            x41Var.b.setMaxLines(2);
                            b0.b(x41Var, 2750).j();
                            break;
                        } else {
                            eVar2.presentFragment(new PrivacyControlActivity(8, true));
                            break;
                        }
                }
            }
        });
        l99Var53.h = "tg://settings/privacy/voice";
        if (kq7.w1(currentAccount).r4.c1.f()) {
            l99Var3 = l99Var53;
            final byte b30 = 3;
            l99Var4 = new l99(e38.F1, qo6.L0(2131754124), "newChatsRow", qo6.L0(2131746337), R.drawable.msg2_secret, new Runnable() { // from class: j99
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
                            eVar2.presentFragment(new x91());
                            return;
                        case 20:
                            eVar2.presentFragment(new x91());
                            return;
                        case 21:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            return;
                        case 22:
                            eVar2.presentFragment(new x91());
                            return;
                        case 23:
                            eVar2.presentFragment(new x91());
                            return;
                        case 24:
                            eVar2.presentFragment(new xd3());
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
                        } else if (mfe.h(i).o()) {
                            i++;
                        }
                    }
                    if (i >= 0) {
                        eVar2.presentFragment(new xu6(i));
                    }
                }
            });
            l99Var4.h = "tg://settings/privacy/archive-and-mute";
        } else {
            l99Var3 = l99Var53;
            l99Var4 = null;
        }
        final byte b31 = 4;
        l99 l99Var54 = new l99(e38.w1, qo6.L0(2131751519), "deleteAccountRow", qo6.L0(2131746337), R.drawable.msg2_secret, new Runnable() { // from class: j99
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
                        eVar2.presentFragment(new x91());
                        return;
                    case 20:
                        eVar2.presentFragment(new x91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new x91());
                        return;
                    case 23:
                        eVar2.presentFragment(new x91());
                        return;
                    case 24:
                        eVar2.presentFragment(new xd3());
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
                    } else if (mfe.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xu6(i));
                }
            }
        });
        l99Var54.h = "tg://settings/privacy/self-destruct";
        final byte b32 = 5;
        l99 l99Var55 = new l99(e38.x1, qo6.L0(2131746363), "paymentsClearRow", qo6.L0(2131746337), R.drawable.msg2_secret, new Runnable() { // from class: j99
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
                        eVar2.presentFragment(new x91());
                        return;
                    case 20:
                        eVar2.presentFragment(new x91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new x91());
                        return;
                    case 23:
                        eVar2.presentFragment(new x91());
                        return;
                    case 24:
                        eVar2.presentFragment(new xd3());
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
                    } else if (mfe.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xu6(i));
                }
            }
        });
        l99Var55.h = "tg://settings/privacy/data-settings/clear-payment-info";
        final byte b33 = 6;
        l99 l99Var56 = new l99(e38.y1, qo6.L0(2131742257), qo6.L0(2131746337), R.drawable.msg2_secret, new Runnable() { // from class: j99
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
                        eVar2.presentFragment(new x91());
                        return;
                    case 20:
                        eVar2.presentFragment(new x91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new x91());
                        return;
                    case 23:
                        eVar2.presentFragment(new x91());
                        return;
                    case 24:
                        eVar2.presentFragment(new xd3());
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
                    } else if (mfe.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xu6(i));
                }
            }
        });
        l99Var56.h = "tg://settings/privacy/active-websites";
        final byte b34 = 7;
        l99 l99Var57 = new l99(e38.z1, qo6.L0(2131743745), "contactsDeleteRow", qo6.L0(2131746337), R.drawable.msg2_secret, new Runnable() { // from class: j99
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
                        eVar2.presentFragment(new x91());
                        return;
                    case 20:
                        eVar2.presentFragment(new x91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new x91());
                        return;
                    case 23:
                        eVar2.presentFragment(new x91());
                        return;
                    case 24:
                        eVar2.presentFragment(new xd3());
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
                    } else if (mfe.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xu6(i));
                }
            }
        });
        l99Var57.h = "tg://settings/privacy/data-settings/delete-synced";
        final byte b35 = 8;
        l99 l99Var58 = new l99(e38.A1, qo6.L0(2131743747), "contactsSyncRow", qo6.L0(2131746337), R.drawable.msg2_secret, new Runnable() { // from class: j99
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
                        eVar2.presentFragment(new x91());
                        return;
                    case 20:
                        eVar2.presentFragment(new x91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new x91());
                        return;
                    case 23:
                        eVar2.presentFragment(new x91());
                        return;
                    case 24:
                        eVar2.presentFragment(new xd3());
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
                    } else if (mfe.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xu6(i));
                }
            }
        });
        l99Var58.h = "tg://settings/privacy/data-settings/sync-contacts";
        final byte b36 = 9;
        l99 l99Var59 = new l99(e38.B1, qo6.L0(2131743861), "contactsSuggestRow", qo6.L0(2131746337), R.drawable.msg2_secret, new Runnable() { // from class: j99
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
                        eVar2.presentFragment(new x91());
                        return;
                    case 20:
                        eVar2.presentFragment(new x91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new x91());
                        return;
                    case 23:
                        eVar2.presentFragment(new x91());
                        return;
                    case 24:
                        eVar2.presentFragment(new xd3());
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
                    } else if (mfe.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xu6(i));
                }
            }
        });
        l99Var59.h = "tg://settings/privacy/data-settings/suggest-contacts";
        final byte b37 = 11;
        l99 l99Var60 = new l99(e38.C1, qo6.L0(2131748328), "secretMapRow", qo6.L0(2131746337), R.drawable.msg2_secret, new Runnable() { // from class: j99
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
                        eVar2.presentFragment(new x91());
                        return;
                    case 20:
                        eVar2.presentFragment(new x91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new x91());
                        return;
                    case 23:
                        eVar2.presentFragment(new x91());
                        return;
                    case 24:
                        eVar2.presentFragment(new xd3());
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
                    } else if (mfe.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xu6(i));
                }
            }
        });
        l99Var60.h = "tg://settings/privacy/data-settings/map-provider";
        final byte b38 = 12;
        l99 l99Var61 = new l99(e38.D1, qo6.L0(2131745246), "secretWebpageRow", qo6.L0(2131746337), R.drawable.msg2_secret, new Runnable() { // from class: j99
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
                        eVar2.presentFragment(new x91());
                        return;
                    case 20:
                        eVar2.presentFragment(new x91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new x91());
                        return;
                    case 23:
                        eVar2.presentFragment(new x91());
                        return;
                    case 24:
                        eVar2.presentFragment(new xd3());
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
                    } else if (mfe.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xu6(i));
                }
            }
        });
        l99Var61.h = "tg://settings/privacy/data-settings/link-previews";
        final byte b39 = 14;
        l99 l99Var62 = new l99(e38.E1, qo6.L0(2131751378), R.drawable.msg2_devices, new Runnable() { // from class: j99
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
                        eVar2.presentFragment(new x91());
                        return;
                    case 20:
                        eVar2.presentFragment(new x91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new x91());
                        return;
                    case 23:
                        eVar2.presentFragment(new x91());
                        return;
                    case 24:
                        eVar2.presentFragment(new xd3());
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
                    } else if (mfe.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xu6(i));
                }
            }
        });
        l99Var62.h = "tg://settings/devices";
        final byte b40 = 15;
        l99 l99Var63 = new l99(e38.F1, qo6.L0(2131743657), "terminateAllSessionsRow", qo6.L0(2131751378), R.drawable.msg2_devices, new Runnable() { // from class: j99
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
                        eVar2.presentFragment(new x91());
                        return;
                    case 20:
                        eVar2.presentFragment(new x91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new x91());
                        return;
                    case 23:
                        eVar2.presentFragment(new x91());
                        return;
                    case 24:
                        eVar2.presentFragment(new xd3());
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
                    } else if (mfe.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xu6(i));
                }
            }
        });
        l99Var63.h = "tg://settings/devices/terminate-sessions";
        final byte b41 = 16;
        l99 l99Var64 = new l99(e38.G1, qo6.L0(2131748556), qo6.L0(2131751378), R.drawable.msg2_devices, new Runnable() { // from class: j99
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
                        eVar2.presentFragment(new x91());
                        return;
                    case 20:
                        eVar2.presentFragment(new x91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new x91());
                        return;
                    case 23:
                        eVar2.presentFragment(new x91());
                        return;
                    case 24:
                        eVar2.presentFragment(new xd3());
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
                    } else if (mfe.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xu6(i));
                }
            }
        });
        l99Var64.h = "tg://settings/devices/link-desktop";
        final byte b42 = 17;
        l99 l99Var65 = new l99(e38.d3, qo6.L0(2131751600), R.drawable.msg2_data, new Runnable() { // from class: j99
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
                        eVar2.presentFragment(new x91());
                        return;
                    case 20:
                        eVar2.presentFragment(new x91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new x91());
                        return;
                    case 23:
                        eVar2.presentFragment(new x91());
                        return;
                    case 24:
                        eVar2.presentFragment(new xd3());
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
                    } else if (mfe.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xu6(i));
                }
            }
        });
        l99Var65.h = "tg://settings/privacy/data-settings";
        final byte b43 = 18;
        l99 l99Var66 = new l99(e38.e3, qo6.L0(2131751599), "usageSectionRow", qo6.L0(2131751600), R.drawable.msg2_data, new Runnable() { // from class: j99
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
                        eVar2.presentFragment(new x91());
                        return;
                    case 20:
                        eVar2.presentFragment(new x91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new x91());
                        return;
                    case 23:
                        eVar2.presentFragment(new x91());
                        return;
                    case 24:
                        eVar2.presentFragment(new xd3());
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
                    } else if (mfe.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xu6(i));
                }
            }
        });
        final byte b44 = 19;
        l99 l99Var67 = new l99(e38.f3, qo6.L0(2131744269), qo6.L0(2131751600), R.drawable.msg2_data, new Runnable() { // from class: j99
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
                        eVar2.presentFragment(new x91());
                        return;
                    case 20:
                        eVar2.presentFragment(new x91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new x91());
                        return;
                    case 23:
                        eVar2.presentFragment(new x91());
                        return;
                    case 24:
                        eVar2.presentFragment(new xd3());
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
                    } else if (mfe.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xu6(i));
                }
            }
        });
        l99Var67.h = "tg://settings/data/storage";
        final byte b45 = 20;
        l99 l99Var68 = new l99(203, qo6.L0(2131748702), "keepMediaRow", qo6.L0(2131751600), qo6.L0(2131744269), R.drawable.msg2_data, new Runnable() { // from class: j99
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
                        eVar2.presentFragment(new x91());
                        return;
                    case 20:
                        eVar2.presentFragment(new x91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new x91());
                        return;
                    case 23:
                        eVar2.presentFragment(new x91());
                        return;
                    case 24:
                        eVar2.presentFragment(new xd3());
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
                    } else if (mfe.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xu6(i));
                }
            }
        });
        final byte b46 = 22;
        l99 l99Var69 = new l99(e38.h3, qo6.L0(2131751998), "cacheRow", qo6.L0(2131751600), qo6.L0(2131744269), R.drawable.msg2_data, new Runnable() { // from class: j99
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
                        eVar2.presentFragment(new x91());
                        return;
                    case 20:
                        eVar2.presentFragment(new x91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new x91());
                        return;
                    case 23:
                        eVar2.presentFragment(new x91());
                        return;
                    case 24:
                        eVar2.presentFragment(new xd3());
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
                    } else if (mfe.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xu6(i));
                }
            }
        });
        final byte b47 = 23;
        l99 l99Var70 = new l99(e38.i3, qo6.L0(2131748413), "databaseRow", qo6.L0(2131751600), qo6.L0(2131744269), R.drawable.msg2_data, new Runnable() { // from class: j99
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
                        eVar2.presentFragment(new x91());
                        return;
                    case 20:
                        eVar2.presentFragment(new x91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new x91());
                        return;
                    case 23:
                        eVar2.presentFragment(new x91());
                        return;
                    case 24:
                        eVar2.presentFragment(new xd3());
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
                    } else if (mfe.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xu6(i));
                }
            }
        });
        final byte b48 = 24;
        l99 l99Var71 = new l99(e38.j3, qo6.L0(2131747932), qo6.L0(2131751600), R.drawable.msg2_data, new Runnable() { // from class: j99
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
                        eVar2.presentFragment(new x91());
                        return;
                    case 20:
                        eVar2.presentFragment(new x91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new x91());
                        return;
                    case 23:
                        eVar2.presentFragment(new x91());
                        return;
                    case 24:
                        eVar2.presentFragment(new xd3());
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
                    } else if (mfe.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xu6(i));
                }
            }
        });
        l99Var71.h = "tg://settings/data/usage";
        final byte b49 = 26;
        l99 l99Var72 = new l99(e38.k3, qo6.L0(2131753721), "mediaDownloadSectionRow", qo6.L0(2131751600), R.drawable.msg2_data, new Runnable() { // from class: j99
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
                        eVar2.presentFragment(new x91());
                        return;
                    case 20:
                        eVar2.presentFragment(new x91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new x91());
                        return;
                    case 23:
                        eVar2.presentFragment(new x91());
                        return;
                    case 24:
                        eVar2.presentFragment(new xd3());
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
                    } else if (mfe.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xu6(i));
                }
            }
        });
        final byte b50 = 27;
        l99 l99Var73 = new l99(e38.l3, qo6.L0(2131742230), qo6.L0(2131751600), R.drawable.msg2_data, new Runnable() { // from class: j99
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
                        eVar2.presentFragment(new x91());
                        return;
                    case 20:
                        eVar2.presentFragment(new x91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new x91());
                        return;
                    case 23:
                        eVar2.presentFragment(new x91());
                        return;
                    case 24:
                        eVar2.presentFragment(new xd3());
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
                    } else if (mfe.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xu6(i));
                }
            }
        });
        final byte b51 = 28;
        l99 l99Var74 = new l99(e38.m3, qo6.L0(2131742232), qo6.L0(2131751600), R.drawable.msg2_data, new Runnable() { // from class: j99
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
                        eVar2.presentFragment(new x91());
                        return;
                    case 20:
                        eVar2.presentFragment(new x91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new x91());
                        return;
                    case 23:
                        eVar2.presentFragment(new x91());
                        return;
                    case 24:
                        eVar2.presentFragment(new xd3());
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
                    } else if (mfe.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xu6(i));
                }
            }
        });
        final byte b52 = 29;
        l99 l99Var75 = new l99(e38.n3, qo6.L0(2131742231), qo6.L0(2131751600), R.drawable.msg2_data, new Runnable() { // from class: j99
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
                        eVar2.presentFragment(new x91());
                        return;
                    case 20:
                        eVar2.presentFragment(new x91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new x91());
                        return;
                    case 23:
                        eVar2.presentFragment(new x91());
                        return;
                    case 24:
                        eVar2.presentFragment(new xd3());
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
                    } else if (mfe.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xu6(i));
                }
            }
        });
        l99 l99Var76 = new l99(e38.o3, qo6.L0(2131745672), "resetDownloadRow", qo6.L0(2131751600), R.drawable.msg2_data, new k99(eVar, (byte) 0));
        l99Var76.h = "tg://settings/data/auto-download/reset";
        l99 l99Var77 = new l99(215, qo6.L0(2131743887), "streamSectionRow", qo6.L0(2131751600), R.drawable.msg2_data, new k99(eVar, (byte) 1));
        l99 l99Var78 = new l99(e38.s3, qo6.L0(2131751067), "enableStreamRow", qo6.L0(2131751600), R.drawable.msg2_data, new qi0(eVar, (byte) 7));
        l99 l99Var79 = new l99(e38.t3, qo6.L0(2131752539), "callsSectionRow", qo6.L0(2131751600), R.drawable.msg2_data, new qi0(eVar, (byte) 8));
        l99 l99Var80 = new l99(e38.u3, qo6.L0(2131742674), "useLessDataForCallsRow", qo6.L0(2131751600), R.drawable.msg2_data, new qi0(eVar, (byte) 9));
        l99Var80.h = "tg://settings/data/use-less-data";
        l99 l99Var81 = new l99(e38.v3, qo6.L0(2131742703), "quickRepliesRow", qo6.L0(2131751600), R.drawable.msg2_data, new qi0(eVar, (byte) 10));
        l99 l99Var82 = new l99(e38.w3, qo6.L0(2131746165), qo6.L0(2131751600), R.drawable.msg2_data, new qi0(eVar, (byte) 12));
        l99Var82.h = "tg://settings/data/proxy";
        l99 l99Var83 = new l99(e38.v1, qo6.L0(2131746407), "clearDraftsRow", qo6.L0(2131751600), R.drawable.msg2_data, new qi0(eVar, (byte) 13));
        l99Var83.h = "tg://settings/privacy/data-settings/delete-cloud-drafts";
        l99 l99Var84 = new l99(e38.y3, qo6.L0(2131745491), "saveToGallerySectionRow", qo6.L0(2131751600), R.drawable.msg2_data, new qi0(eVar, (byte) 14));
        l99 l99Var85 = new l99(e38.z3, qo6.L0(2131745481), "saveToGalleryPeerRow", qo6.L0(2131751600), qo6.L0(2131745491), R.drawable.msg2_data, new qi0(eVar, (byte) 15));
        l99Var85.h = "tg://settings/data/save-to-photos/chats";
        l99 l99Var86 = new l99(e38.A3, qo6.L0(2131745488), "saveToGalleryGroupsRow", qo6.L0(2131751600), qo6.L0(2131745491), R.drawable.msg2_data, new qi0(eVar, (byte) 16));
        l99Var86.h = "tg://settings/data/save-to-photos/groups";
        l99 l99Var87 = new l99(e38.B3, qo6.L0(2131745490), "saveToGalleryChannelsRow", qo6.L0(2131751600), qo6.L0(2131745491), R.drawable.msg2_data, new qi0(eVar, (byte) 18));
        l99Var87.h = "tg://settings/data/save-to-photos/channels";
        l99 l99Var88 = new l99(e38.W4, qo6.L0(2131752134), R.drawable.msg2_discussion, new qi0(eVar, (byte) 19));
        l99Var88.h = "tg://settings/appearance/themes";
        l99 l99Var89 = new l99(e38.X4, qo6.L0(2131743640), "textSizeHeaderRow", qo6.L0(2131752134), R.drawable.msg2_discussion, new qi0(eVar, (byte) 20));
        l99Var89.h = "tg://settings/appearance/text-size";
        l99 l99Var90 = new l99(e38.Y4, qo6.L0(2131752493), qo6.L0(2131752134), R.drawable.msg2_discussion, new qi0(eVar, (byte) 21));
        l99Var90.h = "tg://settings/appearance/wallpapers";
        l99 l99Var91 = new l99(e38.Z4, qo6.L0(2131745094), null, qo6.L0(2131752134), qo6.L0(2131752168), R.drawable.msg2_discussion, new qi0(eVar, (byte) 22));
        l99 l99Var92 = new l99(e38.a5, qo6.L0(2131745669), "resetRow", qo6.L0(2131752134), qo6.L0(2131752168), R.drawable.msg2_discussion, new qi0(eVar, (byte) 24));
        l99 l99Var93 = new l99(e38.c5, qo6.L0(2131751934), "themeHeaderRow", qo6.L0(2131752134), R.drawable.msg2_discussion, new qi0(eVar, (byte) 25));
        l99 l99Var94 = new l99(e38.p5, qo6.L0(2131752821), null, qo6.L0(2131752134), R.drawable.msg2_discussion, new qi0(eVar, (byte) 26));
        l99 l99Var95 = new l99(e38.q5, qo6.L0(2131751635), "createNewThemeRow", qo6.L0(2131752134), qo6.L0(2131752821), R.drawable.msg2_discussion, new qi0(eVar, (byte) 27));
        l99Var95.h = "tg://settings/appearance/themes/create";
        l99 l99Var96 = new l99(e38.r5, qo6.L0(2131752783), "bubbleRadiusHeaderRow", qo6.L0(2131752134), R.drawable.msg2_discussion, new qi0(eVar, (byte) 29));
        l99Var96.h = "tg://settings/appearance/message-corners";
        final byte b53 = 0;
        l99 l99Var97 = new l99(e38.s5, qo6.L0(2131752149), "chatListHeaderRow", qo6.L0(2131752134), R.drawable.msg2_discussion, new Runnable() { // from class: f99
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
                        ayb.s(0, eVar2);
                        break;
                    case 3:
                        ayb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 15:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 16:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        z7b z7bVar = new z7b();
                        z7bVar.w = (byte) 6;
                        z7bVar.p0();
                        eVar2.presentFragment(z7bVar);
                        break;
                    case 19:
                        z7b z7bVar2 = new z7b();
                        z7bVar2.w = (byte) 2;
                        z7bVar2.p0();
                        eVar2.presentFragment(z7bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        z7b z7bVar3 = new z7b();
                        z7bVar3.w = (byte) 1;
                        z7bVar3.p0();
                        eVar2.presentFragment(z7bVar3);
                        break;
                    case 22:
                        z7b z7bVar4 = new z7b();
                        z7bVar4.w = (byte) 4;
                        z7bVar4.p0();
                        eVar2.presentFragment(z7bVar4);
                        break;
                    case 23:
                        z7b z7bVar5 = new z7b();
                        z7bVar5.w = (byte) 3;
                        z7bVar5.p0();
                        eVar2.presentFragment(z7bVar5);
                        break;
                    case 24:
                        z7b z7bVar6 = new z7b();
                        z7bVar6.w = (byte) 10;
                        z7bVar6.p0();
                        eVar2.presentFragment(z7bVar6);
                        break;
                    case 25:
                        z7b z7bVar7 = new z7b();
                        z7bVar7.w = (byte) 11;
                        z7bVar7.p0();
                        eVar2.presentFragment(z7bVar7);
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
        l99 l99Var98 = new l99(e38.t5, qo6.L0(2131752146), "swipeGestureHeaderRow", qo6.L0(2131752134), R.drawable.msg2_discussion, new Runnable() { // from class: f99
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
                        ayb.s(0, eVar2);
                        break;
                    case 3:
                        ayb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 15:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 16:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        z7b z7bVar = new z7b();
                        z7bVar.w = (byte) 6;
                        z7bVar.p0();
                        eVar2.presentFragment(z7bVar);
                        break;
                    case 19:
                        z7b z7bVar2 = new z7b();
                        z7bVar2.w = (byte) 2;
                        z7bVar2.p0();
                        eVar2.presentFragment(z7bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        z7b z7bVar3 = new z7b();
                        z7bVar3.w = (byte) 1;
                        z7bVar3.p0();
                        eVar2.presentFragment(z7bVar3);
                        break;
                    case 22:
                        z7b z7bVar4 = new z7b();
                        z7bVar4.w = (byte) 4;
                        z7bVar4.p0();
                        eVar2.presentFragment(z7bVar4);
                        break;
                    case 23:
                        z7b z7bVar5 = new z7b();
                        z7bVar5.w = (byte) 3;
                        z7bVar5.p0();
                        eVar2.presentFragment(z7bVar5);
                        break;
                    case 24:
                        z7b z7bVar6 = new z7b();
                        z7bVar6.w = (byte) 10;
                        z7bVar6.p0();
                        eVar2.presentFragment(z7bVar6);
                        break;
                    case 25:
                        z7b z7bVar7 = new z7b();
                        z7bVar7.w = (byte) 11;
                        z7bVar7.p0();
                        eVar2.presentFragment(z7bVar7);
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
        l99 l99Var99 = new l99(e38.u5, qo6.L0(2131754193), "appIconHeaderRow", qo6.L0(2131752134), R.drawable.msg2_discussion, new Runnable() { // from class: f99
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
                        ayb.s(0, eVar2);
                        break;
                    case 3:
                        ayb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 15:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 16:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        z7b z7bVar = new z7b();
                        z7bVar.w = (byte) 6;
                        z7bVar.p0();
                        eVar2.presentFragment(z7bVar);
                        break;
                    case 19:
                        z7b z7bVar2 = new z7b();
                        z7bVar2.w = (byte) 2;
                        z7bVar2.p0();
                        eVar2.presentFragment(z7bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        z7b z7bVar3 = new z7b();
                        z7bVar3.w = (byte) 1;
                        z7bVar3.p0();
                        eVar2.presentFragment(z7bVar3);
                        break;
                    case 22:
                        z7b z7bVar4 = new z7b();
                        z7bVar4.w = (byte) 4;
                        z7bVar4.p0();
                        eVar2.presentFragment(z7bVar4);
                        break;
                    case 23:
                        z7b z7bVar5 = new z7b();
                        z7bVar5.w = (byte) 3;
                        z7bVar5.p0();
                        eVar2.presentFragment(z7bVar5);
                        break;
                    case 24:
                        z7b z7bVar6 = new z7b();
                        z7bVar6.w = (byte) 10;
                        z7bVar6.p0();
                        eVar2.presentFragment(z7bVar6);
                        break;
                    case 25:
                        z7b z7bVar7 = new z7b();
                        z7bVar7.w = (byte) 11;
                        z7bVar7.p0();
                        eVar2.presentFragment(z7bVar7);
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
        l99Var99.h = "tg://settings/appearance/app-icon";
        final byte b56 = 3;
        l99 l99Var100 = new l99(e38.b5, qo6.L0(2131753738), qo6.L0(2131752134), R.drawable.msg2_discussion, new Runnable() { // from class: f99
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
                        ayb.s(0, eVar2);
                        break;
                    case 3:
                        ayb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 15:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 16:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        z7b z7bVar = new z7b();
                        z7bVar.w = (byte) 6;
                        z7bVar.p0();
                        eVar2.presentFragment(z7bVar);
                        break;
                    case 19:
                        z7b z7bVar2 = new z7b();
                        z7bVar2.w = (byte) 2;
                        z7bVar2.p0();
                        eVar2.presentFragment(z7bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        z7b z7bVar3 = new z7b();
                        z7bVar3.w = (byte) 1;
                        z7bVar3.p0();
                        eVar2.presentFragment(z7bVar3);
                        break;
                    case 22:
                        z7b z7bVar4 = new z7b();
                        z7bVar4.w = (byte) 4;
                        z7bVar4.p0();
                        eVar2.presentFragment(z7bVar4);
                        break;
                    case 23:
                        z7b z7bVar5 = new z7b();
                        z7bVar5.w = (byte) 3;
                        z7bVar5.p0();
                        eVar2.presentFragment(z7bVar5);
                        break;
                    case 24:
                        z7b z7bVar6 = new z7b();
                        z7bVar6.w = (byte) 10;
                        z7bVar6.p0();
                        eVar2.presentFragment(z7bVar6);
                        break;
                    case 25:
                        z7b z7bVar7 = new z7b();
                        z7bVar7.w = (byte) 11;
                        z7bVar7.p0();
                        eVar2.presentFragment(z7bVar7);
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
        l99 l99Var101 = new l99(e38.y5, qo6.L0(2131747818), "nextMediaTapRow", qo6.L0(2131752134), R.drawable.msg2_discussion, new Runnable() { // from class: f99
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
                        ayb.s(0, eVar2);
                        break;
                    case 3:
                        ayb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 15:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 16:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        z7b z7bVar = new z7b();
                        z7bVar.w = (byte) 6;
                        z7bVar.p0();
                        eVar2.presentFragment(z7bVar);
                        break;
                    case 19:
                        z7b z7bVar2 = new z7b();
                        z7bVar2.w = (byte) 2;
                        z7bVar2.p0();
                        eVar2.presentFragment(z7bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        z7b z7bVar3 = new z7b();
                        z7bVar3.w = (byte) 1;
                        z7bVar3.p0();
                        eVar2.presentFragment(z7bVar3);
                        break;
                    case 22:
                        z7b z7bVar4 = new z7b();
                        z7bVar4.w = (byte) 4;
                        z7bVar4.p0();
                        eVar2.presentFragment(z7bVar4);
                        break;
                    case 23:
                        z7b z7bVar5 = new z7b();
                        z7bVar5.w = (byte) 3;
                        z7bVar5.p0();
                        eVar2.presentFragment(z7bVar5);
                        break;
                    case 24:
                        z7b z7bVar6 = new z7b();
                        z7bVar6.w = (byte) 10;
                        z7bVar6.p0();
                        eVar2.presentFragment(z7bVar6);
                        break;
                    case 25:
                        z7b z7bVar7 = new z7b();
                        z7bVar7.w = (byte) 11;
                        z7bVar7.p0();
                        eVar2.presentFragment(z7bVar7);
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
        l99Var101.h = "tg://settings/appearance/tap-for-next-media";
        final byte b58 = 6;
        l99 l99Var102 = new l99(e38.x5, qo6.L0(2131745991), "raiseToListenRow", qo6.L0(2131752134), R.drawable.msg2_discussion, new Runnable() { // from class: f99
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
                        ayb.s(0, eVar2);
                        break;
                    case 3:
                        ayb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 15:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 16:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        z7b z7bVar = new z7b();
                        z7bVar.w = (byte) 6;
                        z7bVar.p0();
                        eVar2.presentFragment(z7bVar);
                        break;
                    case 19:
                        z7b z7bVar2 = new z7b();
                        z7bVar2.w = (byte) 2;
                        z7bVar2.p0();
                        eVar2.presentFragment(z7bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        z7b z7bVar3 = new z7b();
                        z7bVar3.w = (byte) 1;
                        z7bVar3.p0();
                        eVar2.presentFragment(z7bVar3);
                        break;
                    case 22:
                        z7b z7bVar4 = new z7b();
                        z7bVar4.w = (byte) 4;
                        z7bVar4.p0();
                        eVar2.presentFragment(z7bVar4);
                        break;
                    case 23:
                        z7b z7bVar5 = new z7b();
                        z7bVar5.w = (byte) 3;
                        z7bVar5.p0();
                        eVar2.presentFragment(z7bVar5);
                        break;
                    case 24:
                        z7b z7bVar6 = new z7b();
                        z7bVar6.w = (byte) 10;
                        z7bVar6.p0();
                        eVar2.presentFragment(z7bVar6);
                        break;
                    case 25:
                        z7b z7bVar7 = new z7b();
                        z7bVar7.w = (byte) 11;
                        z7bVar7.p0();
                        eVar2.presentFragment(z7bVar7);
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
        l99Var102.h = "tg://settings/data/raise-to-listen";
        final byte b59 = 7;
        l99 l99Var103 = new l99(e38.g5, qo6.L0(2131745989), "raiseToSpeakRow", qo6.L0(2131752134), R.drawable.msg2_discussion, new Runnable() { // from class: f99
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
                        ayb.s(0, eVar2);
                        break;
                    case 3:
                        ayb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 15:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 16:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        z7b z7bVar = new z7b();
                        z7bVar.w = (byte) 6;
                        z7bVar.p0();
                        eVar2.presentFragment(z7bVar);
                        break;
                    case 19:
                        z7b z7bVar2 = new z7b();
                        z7bVar2.w = (byte) 2;
                        z7bVar2.p0();
                        eVar2.presentFragment(z7bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        z7b z7bVar3 = new z7b();
                        z7bVar3.w = (byte) 1;
                        z7bVar3.p0();
                        eVar2.presentFragment(z7bVar3);
                        break;
                    case 22:
                        z7b z7bVar4 = new z7b();
                        z7bVar4.w = (byte) 4;
                        z7bVar4.p0();
                        eVar2.presentFragment(z7bVar4);
                        break;
                    case 23:
                        z7b z7bVar5 = new z7b();
                        z7bVar5.w = (byte) 3;
                        z7bVar5.p0();
                        eVar2.presentFragment(z7bVar5);
                        break;
                    case 24:
                        z7b z7bVar6 = new z7b();
                        z7bVar6.w = (byte) 10;
                        z7bVar6.p0();
                        eVar2.presentFragment(z7bVar6);
                        break;
                    case 25:
                        z7b z7bVar7 = new z7b();
                        z7bVar7.w = (byte) 11;
                        z7bVar7.p0();
                        eVar2.presentFragment(z7bVar7);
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
        l99Var103.h = "tg://settings/data/raise-to-speak";
        final byte b60 = 8;
        l99 l99Var104 = new l99(e38.w5, qo6.L0(2131746997), "pauseOnMediaRow", qo6.L0(2131752134), R.drawable.msg2_discussion, new Runnable() { // from class: f99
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
                        ayb.s(0, eVar2);
                        break;
                    case 3:
                        ayb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 15:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 16:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        z7b z7bVar = new z7b();
                        z7bVar.w = (byte) 6;
                        z7bVar.p0();
                        eVar2.presentFragment(z7bVar);
                        break;
                    case 19:
                        z7b z7bVar2 = new z7b();
                        z7bVar2.w = (byte) 2;
                        z7bVar2.p0();
                        eVar2.presentFragment(z7bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        z7b z7bVar3 = new z7b();
                        z7bVar3.w = (byte) 1;
                        z7bVar3.p0();
                        eVar2.presentFragment(z7bVar3);
                        break;
                    case 22:
                        z7b z7bVar4 = new z7b();
                        z7bVar4.w = (byte) 4;
                        z7bVar4.p0();
                        eVar2.presentFragment(z7bVar4);
                        break;
                    case 23:
                        z7b z7bVar5 = new z7b();
                        z7bVar5.w = (byte) 3;
                        z7bVar5.p0();
                        eVar2.presentFragment(z7bVar5);
                        break;
                    case 24:
                        z7b z7bVar6 = new z7b();
                        z7bVar6.w = (byte) 10;
                        z7bVar6.p0();
                        eVar2.presentFragment(z7bVar6);
                        break;
                    case 25:
                        z7b z7bVar7 = new z7b();
                        z7bVar7.w = (byte) 11;
                        z7bVar7.p0();
                        eVar2.presentFragment(z7bVar7);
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
        l99Var104.h = "tg://settings/data/pause-music";
        final byte b61 = 10;
        l99 l99Var105 = new l99(e38.v5, qo6.L0(2131748073), "bluetoothScoRow", qo6.L0(2131752134), R.drawable.msg2_discussion, new Runnable() { // from class: f99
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
                        ayb.s(0, eVar2);
                        break;
                    case 3:
                        ayb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 15:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 16:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        z7b z7bVar = new z7b();
                        z7bVar.w = (byte) 6;
                        z7bVar.p0();
                        eVar2.presentFragment(z7bVar);
                        break;
                    case 19:
                        z7b z7bVar2 = new z7b();
                        z7bVar2.w = (byte) 2;
                        z7bVar2.p0();
                        eVar2.presentFragment(z7bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        z7b z7bVar3 = new z7b();
                        z7bVar3.w = (byte) 1;
                        z7bVar3.p0();
                        eVar2.presentFragment(z7bVar3);
                        break;
                    case 22:
                        z7b z7bVar4 = new z7b();
                        z7bVar4.w = (byte) 4;
                        z7bVar4.p0();
                        eVar2.presentFragment(z7bVar4);
                        break;
                    case 23:
                        z7b z7bVar5 = new z7b();
                        z7bVar5.w = (byte) 3;
                        z7bVar5.p0();
                        eVar2.presentFragment(z7bVar5);
                        break;
                    case 24:
                        z7b z7bVar6 = new z7b();
                        z7bVar6.w = (byte) 10;
                        z7bVar6.p0();
                        eVar2.presentFragment(z7bVar6);
                        break;
                    case 25:
                        z7b z7bVar7 = new z7b();
                        z7bVar7.w = (byte) 11;
                        z7bVar7.p0();
                        eVar2.presentFragment(z7bVar7);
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
        l99 l99Var106 = new l99(e38.e5, qo6.L0(2131751361), "directShareRow", qo6.L0(2131752134), R.drawable.msg2_discussion, new Runnable() { // from class: f99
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
                        ayb.s(0, eVar2);
                        break;
                    case 3:
                        ayb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 15:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 16:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        z7b z7bVar = new z7b();
                        z7bVar.w = (byte) 6;
                        z7bVar.p0();
                        eVar2.presentFragment(z7bVar);
                        break;
                    case 19:
                        z7b z7bVar2 = new z7b();
                        z7bVar2.w = (byte) 2;
                        z7bVar2.p0();
                        eVar2.presentFragment(z7bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        z7b z7bVar3 = new z7b();
                        z7bVar3.w = (byte) 1;
                        z7bVar3.p0();
                        eVar2.presentFragment(z7bVar3);
                        break;
                    case 22:
                        z7b z7bVar4 = new z7b();
                        z7bVar4.w = (byte) 4;
                        z7bVar4.p0();
                        eVar2.presentFragment(z7bVar4);
                        break;
                    case 23:
                        z7b z7bVar5 = new z7b();
                        z7bVar5.w = (byte) 3;
                        z7bVar5.p0();
                        eVar2.presentFragment(z7bVar5);
                        break;
                    case 24:
                        z7b z7bVar6 = new z7b();
                        z7bVar6.w = (byte) 10;
                        z7bVar6.p0();
                        eVar2.presentFragment(z7bVar6);
                        break;
                    case 25:
                        z7b z7bVar7 = new z7b();
                        z7bVar7.w = (byte) 11;
                        z7bVar7.p0();
                        eVar2.presentFragment(z7bVar7);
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
        l99 l99Var107 = new l99(e38.h5, qo6.L0(2131745188), "sendByEnterRow", qo6.L0(2131752134), R.drawable.msg2_discussion, new Runnable() { // from class: f99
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
                        ayb.s(0, eVar2);
                        break;
                    case 3:
                        ayb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 15:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 16:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        z7b z7bVar = new z7b();
                        z7bVar.w = (byte) 6;
                        z7bVar.p0();
                        eVar2.presentFragment(z7bVar);
                        break;
                    case 19:
                        z7b z7bVar2 = new z7b();
                        z7bVar2.w = (byte) 2;
                        z7bVar2.p0();
                        eVar2.presentFragment(z7bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        z7b z7bVar3 = new z7b();
                        z7bVar3.w = (byte) 1;
                        z7bVar3.p0();
                        eVar2.presentFragment(z7bVar3);
                        break;
                    case 22:
                        z7b z7bVar4 = new z7b();
                        z7bVar4.w = (byte) 4;
                        z7bVar4.p0();
                        eVar2.presentFragment(z7bVar4);
                        break;
                    case 23:
                        z7b z7bVar5 = new z7b();
                        z7bVar5.w = (byte) 3;
                        z7bVar5.p0();
                        eVar2.presentFragment(z7bVar5);
                        break;
                    case 24:
                        z7b z7bVar6 = new z7b();
                        z7bVar6.w = (byte) 10;
                        z7bVar6.p0();
                        eVar2.presentFragment(z7bVar6);
                        break;
                    case 25:
                        z7b z7bVar7 = new z7b();
                        z7bVar7.w = (byte) 11;
                        z7bVar7.p0();
                        eVar2.presentFragment(z7bVar7);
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
        l99 l99Var108 = new l99(e38.o5, qo6.L0(2131751290), "distanceRow", qo6.L0(2131752134), R.drawable.msg2_discussion, new Runnable() { // from class: f99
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
                        ayb.s(0, eVar2);
                        break;
                    case 3:
                        ayb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 15:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 16:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        z7b z7bVar = new z7b();
                        z7bVar.w = (byte) 6;
                        z7bVar.p0();
                        eVar2.presentFragment(z7bVar);
                        break;
                    case 19:
                        z7b z7bVar2 = new z7b();
                        z7bVar2.w = (byte) 2;
                        z7bVar2.p0();
                        eVar2.presentFragment(z7bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        z7b z7bVar3 = new z7b();
                        z7bVar3.w = (byte) 1;
                        z7bVar3.p0();
                        eVar2.presentFragment(z7bVar3);
                        break;
                    case 22:
                        z7b z7bVar4 = new z7b();
                        z7bVar4.w = (byte) 4;
                        z7bVar4.p0();
                        eVar2.presentFragment(z7bVar4);
                        break;
                    case 23:
                        z7b z7bVar5 = new z7b();
                        z7bVar5.w = (byte) 3;
                        z7bVar5.p0();
                        eVar2.presentFragment(z7bVar5);
                        break;
                    case 24:
                        z7b z7bVar6 = new z7b();
                        z7bVar6.w = (byte) 10;
                        z7bVar6.p0();
                        eVar2.presentFragment(z7bVar6);
                        break;
                    case 25:
                        z7b z7bVar7 = new z7b();
                        z7bVar7.w = (byte) 11;
                        z7bVar7.p0();
                        eVar2.presentFragment(z7bVar7);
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
        l99 l99Var109 = new l99(1000, qo6.L0(2131744757), qo6.L0(2131752134), R.drawable.msg2_speech, new Runnable() { // from class: f99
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
                        ayb.s(0, eVar2);
                        break;
                    case 3:
                        ayb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 15:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 16:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        z7b z7bVar = new z7b();
                        z7bVar.w = (byte) 6;
                        z7bVar.p0();
                        eVar2.presentFragment(z7bVar);
                        break;
                    case 19:
                        z7b z7bVar2 = new z7b();
                        z7bVar2.w = (byte) 2;
                        z7bVar2.p0();
                        eVar2.presentFragment(z7bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        z7b z7bVar3 = new z7b();
                        z7bVar3.w = (byte) 1;
                        z7bVar3.p0();
                        eVar2.presentFragment(z7bVar3);
                        break;
                    case 22:
                        z7b z7bVar4 = new z7b();
                        z7bVar4.w = (byte) 4;
                        z7bVar4.p0();
                        eVar2.presentFragment(z7bVar4);
                        break;
                    case 23:
                        z7b z7bVar5 = new z7b();
                        z7bVar5.w = (byte) 3;
                        z7bVar5.p0();
                        eVar2.presentFragment(z7bVar5);
                        break;
                    case 24:
                        z7b z7bVar6 = new z7b();
                        z7bVar6.w = (byte) 10;
                        z7bVar6.p0();
                        eVar2.presentFragment(z7bVar6);
                        break;
                    case 25:
                        z7b z7bVar7 = new z7b();
                        z7bVar7.w = (byte) 11;
                        z7bVar7.p0();
                        eVar2.presentFragment(z7bVar7);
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
        l99 l99Var110 = new l99(1001, qo6.L0(2131744754), null, qo6.L0(2131752134), qo6.L0(2131744757), R.drawable.msg2_speech, new Runnable() { // from class: f99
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
                        ayb.s(0, eVar2);
                        break;
                    case 3:
                        ayb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 15:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 16:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        z7b z7bVar = new z7b();
                        z7bVar.w = (byte) 6;
                        z7bVar.p0();
                        eVar2.presentFragment(z7bVar);
                        break;
                    case 19:
                        z7b z7bVar2 = new z7b();
                        z7bVar2.w = (byte) 2;
                        z7bVar2.p0();
                        eVar2.presentFragment(z7bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        z7b z7bVar3 = new z7b();
                        z7bVar3.w = (byte) 1;
                        z7bVar3.p0();
                        eVar2.presentFragment(z7bVar3);
                        break;
                    case 22:
                        z7b z7bVar4 = new z7b();
                        z7bVar4.w = (byte) 4;
                        z7bVar4.p0();
                        eVar2.presentFragment(z7bVar4);
                        break;
                    case 23:
                        z7b z7bVar5 = new z7b();
                        z7bVar5.w = (byte) 3;
                        z7bVar5.p0();
                        eVar2.presentFragment(z7bVar5);
                        break;
                    case 24:
                        z7b z7bVar6 = new z7b();
                        z7bVar6.w = (byte) 10;
                        z7bVar6.p0();
                        eVar2.presentFragment(z7bVar6);
                        break;
                    case 25:
                        z7b z7bVar7 = new z7b();
                        z7bVar7.w = (byte) 11;
                        z7bVar7.p0();
                        eVar2.presentFragment(z7bVar7);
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
        l99 l99Var111 = new l99(1002, qo6.L0(2131744788), null, qo6.L0(2131752134), qo6.L0(2131744757), R.drawable.msg2_speech, new Runnable() { // from class: f99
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
                        ayb.s(0, eVar2);
                        break;
                    case 3:
                        ayb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 15:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 16:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        z7b z7bVar = new z7b();
                        z7bVar.w = (byte) 6;
                        z7bVar.p0();
                        eVar2.presentFragment(z7bVar);
                        break;
                    case 19:
                        z7b z7bVar2 = new z7b();
                        z7bVar2.w = (byte) 2;
                        z7bVar2.p0();
                        eVar2.presentFragment(z7bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        z7b z7bVar3 = new z7b();
                        z7bVar3.w = (byte) 1;
                        z7bVar3.p0();
                        eVar2.presentFragment(z7bVar3);
                        break;
                    case 22:
                        z7b z7bVar4 = new z7b();
                        z7bVar4.w = (byte) 4;
                        z7bVar4.p0();
                        eVar2.presentFragment(z7bVar4);
                        break;
                    case 23:
                        z7b z7bVar5 = new z7b();
                        z7bVar5.w = (byte) 3;
                        z7bVar5.p0();
                        eVar2.presentFragment(z7bVar5);
                        break;
                    case 24:
                        z7b z7bVar6 = new z7b();
                        z7bVar6.w = (byte) 10;
                        z7bVar6.p0();
                        eVar2.presentFragment(z7bVar6);
                        break;
                    case 25:
                        z7b z7bVar7 = new z7b();
                        z7bVar7.w = (byte) 11;
                        z7bVar7.p0();
                        eVar2.presentFragment(z7bVar7);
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
        l99 l99Var112 = new l99(1003, qo6.L0(2131744762), null, qo6.L0(2131752134), qo6.L0(2131744757), R.drawable.msg2_speech, new Runnable() { // from class: f99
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
                        ayb.s(0, eVar2);
                        break;
                    case 3:
                        ayb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 15:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 16:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        z7b z7bVar = new z7b();
                        z7bVar.w = (byte) 6;
                        z7bVar.p0();
                        eVar2.presentFragment(z7bVar);
                        break;
                    case 19:
                        z7b z7bVar2 = new z7b();
                        z7bVar2.w = (byte) 2;
                        z7bVar2.p0();
                        eVar2.presentFragment(z7bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        z7b z7bVar3 = new z7b();
                        z7bVar3.w = (byte) 1;
                        z7bVar3.p0();
                        eVar2.presentFragment(z7bVar3);
                        break;
                    case 22:
                        z7b z7bVar4 = new z7b();
                        z7bVar4.w = (byte) 4;
                        z7bVar4.p0();
                        eVar2.presentFragment(z7bVar4);
                        break;
                    case 23:
                        z7b z7bVar5 = new z7b();
                        z7bVar5.w = (byte) 3;
                        z7bVar5.p0();
                        eVar2.presentFragment(z7bVar5);
                        break;
                    case 24:
                        z7b z7bVar6 = new z7b();
                        z7bVar6.w = (byte) 10;
                        z7bVar6.p0();
                        eVar2.presentFragment(z7bVar6);
                        break;
                    case 25:
                        z7b z7bVar7 = new z7b();
                        z7bVar7.w = (byte) 11;
                        z7bVar7.p0();
                        eVar2.presentFragment(z7bVar7);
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
        l99 l99Var113 = new l99(1004, qo6.L0(2131744770), null, qo6.L0(2131752134), qo6.L0(2131744757), R.drawable.msg2_speech, new Runnable() { // from class: f99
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
                        ayb.s(0, eVar2);
                        break;
                    case 3:
                        ayb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 15:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 16:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        z7b z7bVar = new z7b();
                        z7bVar.w = (byte) 6;
                        z7bVar.p0();
                        eVar2.presentFragment(z7bVar);
                        break;
                    case 19:
                        z7b z7bVar2 = new z7b();
                        z7bVar2.w = (byte) 2;
                        z7bVar2.p0();
                        eVar2.presentFragment(z7bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        z7b z7bVar3 = new z7b();
                        z7bVar3.w = (byte) 1;
                        z7bVar3.p0();
                        eVar2.presentFragment(z7bVar3);
                        break;
                    case 22:
                        z7b z7bVar4 = new z7b();
                        z7bVar4.w = (byte) 4;
                        z7bVar4.p0();
                        eVar2.presentFragment(z7bVar4);
                        break;
                    case 23:
                        z7b z7bVar5 = new z7b();
                        z7bVar5.w = (byte) 3;
                        z7bVar5.p0();
                        eVar2.presentFragment(z7bVar5);
                        break;
                    case 24:
                        z7b z7bVar6 = new z7b();
                        z7bVar6.w = (byte) 10;
                        z7bVar6.p0();
                        eVar2.presentFragment(z7bVar6);
                        break;
                    case 25:
                        z7b z7bVar7 = new z7b();
                        z7bVar7.w = (byte) 11;
                        z7bVar7.p0();
                        eVar2.presentFragment(z7bVar7);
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
        l99 l99Var114 = new l99(1005, qo6.L0(2131744789), null, qo6.L0(2131752134), qo6.L0(2131744757), R.drawable.msg2_speech, new Runnable() { // from class: f99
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
                        ayb.s(0, eVar2);
                        break;
                    case 3:
                        ayb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 15:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 16:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        z7b z7bVar = new z7b();
                        z7bVar.w = (byte) 6;
                        z7bVar.p0();
                        eVar2.presentFragment(z7bVar);
                        break;
                    case 19:
                        z7b z7bVar2 = new z7b();
                        z7bVar2.w = (byte) 2;
                        z7bVar2.p0();
                        eVar2.presentFragment(z7bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        z7b z7bVar3 = new z7b();
                        z7bVar3.w = (byte) 1;
                        z7bVar3.p0();
                        eVar2.presentFragment(z7bVar3);
                        break;
                    case 22:
                        z7b z7bVar4 = new z7b();
                        z7bVar4.w = (byte) 4;
                        z7bVar4.p0();
                        eVar2.presentFragment(z7bVar4);
                        break;
                    case 23:
                        z7b z7bVar5 = new z7b();
                        z7bVar5.w = (byte) 3;
                        z7bVar5.p0();
                        eVar2.presentFragment(z7bVar5);
                        break;
                    case 24:
                        z7b z7bVar6 = new z7b();
                        z7bVar6.w = (byte) 10;
                        z7bVar6.p0();
                        eVar2.presentFragment(z7bVar6);
                        break;
                    case 25:
                        z7b z7bVar7 = new z7b();
                        z7bVar7.w = (byte) 11;
                        z7bVar7.p0();
                        eVar2.presentFragment(z7bVar7);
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
        l99 l99Var115 = new l99(1006, qo6.L0(2131744787), null, qo6.L0(2131752134), qo6.L0(2131744757), R.drawable.msg2_speech, new Runnable() { // from class: f99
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
                        ayb.s(0, eVar2);
                        break;
                    case 3:
                        ayb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 15:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 16:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        z7b z7bVar = new z7b();
                        z7bVar.w = (byte) 6;
                        z7bVar.p0();
                        eVar2.presentFragment(z7bVar);
                        break;
                    case 19:
                        z7b z7bVar2 = new z7b();
                        z7bVar2.w = (byte) 2;
                        z7bVar2.p0();
                        eVar2.presentFragment(z7bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        z7b z7bVar3 = new z7b();
                        z7bVar3.w = (byte) 1;
                        z7bVar3.p0();
                        eVar2.presentFragment(z7bVar3);
                        break;
                    case 22:
                        z7b z7bVar4 = new z7b();
                        z7bVar4.w = (byte) 4;
                        z7bVar4.p0();
                        eVar2.presentFragment(z7bVar4);
                        break;
                    case 23:
                        z7b z7bVar5 = new z7b();
                        z7bVar5.w = (byte) 3;
                        z7bVar5.p0();
                        eVar2.presentFragment(z7bVar5);
                        break;
                    case 24:
                        z7b z7bVar6 = new z7b();
                        z7bVar6.w = (byte) 10;
                        z7bVar6.p0();
                        eVar2.presentFragment(z7bVar6);
                        break;
                    case 25:
                        z7b z7bVar7 = new z7b();
                        z7bVar7.w = (byte) 11;
                        z7bVar7.p0();
                        eVar2.presentFragment(z7bVar7);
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
        l99 l99Var116 = new l99(1007, qo6.L0(2131744731), null, qo6.L0(2131752134), qo6.L0(2131744757), R.drawable.msg2_speech, new Runnable() { // from class: f99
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
                        ayb.s(0, eVar2);
                        break;
                    case 3:
                        ayb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 15:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 16:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        z7b z7bVar = new z7b();
                        z7bVar.w = (byte) 6;
                        z7bVar.p0();
                        eVar2.presentFragment(z7bVar);
                        break;
                    case 19:
                        z7b z7bVar2 = new z7b();
                        z7bVar2.w = (byte) 2;
                        z7bVar2.p0();
                        eVar2.presentFragment(z7bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        z7b z7bVar3 = new z7b();
                        z7bVar3.w = (byte) 1;
                        z7bVar3.p0();
                        eVar2.presentFragment(z7bVar3);
                        break;
                    case 22:
                        z7b z7bVar4 = new z7b();
                        z7bVar4.w = (byte) 4;
                        z7bVar4.p0();
                        eVar2.presentFragment(z7bVar4);
                        break;
                    case 23:
                        z7b z7bVar5 = new z7b();
                        z7bVar5.w = (byte) 3;
                        z7bVar5.p0();
                        eVar2.presentFragment(z7bVar5);
                        break;
                    case 24:
                        z7b z7bVar6 = new z7b();
                        z7bVar6.w = (byte) 10;
                        z7bVar6.p0();
                        eVar2.presentFragment(z7bVar6);
                        break;
                    case 25:
                        z7b z7bVar7 = new z7b();
                        z7bVar7.w = (byte) 11;
                        z7bVar7.p0();
                        eVar2.presentFragment(z7bVar7);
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
        l99 l99Var117 = new l99(1008, qo6.L0(2131744729), null, qo6.L0(2131752134), qo6.L0(2131744757), R.drawable.msg2_speech, new Runnable() { // from class: f99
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
                        ayb.s(0, eVar2);
                        break;
                    case 3:
                        ayb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 15:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 16:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        z7b z7bVar = new z7b();
                        z7bVar.w = (byte) 6;
                        z7bVar.p0();
                        eVar2.presentFragment(z7bVar);
                        break;
                    case 19:
                        z7b z7bVar2 = new z7b();
                        z7bVar2.w = (byte) 2;
                        z7bVar2.p0();
                        eVar2.presentFragment(z7bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        z7b z7bVar3 = new z7b();
                        z7bVar3.w = (byte) 1;
                        z7bVar3.p0();
                        eVar2.presentFragment(z7bVar3);
                        break;
                    case 22:
                        z7b z7bVar4 = new z7b();
                        z7bVar4.w = (byte) 4;
                        z7bVar4.p0();
                        eVar2.presentFragment(z7bVar4);
                        break;
                    case 23:
                        z7b z7bVar5 = new z7b();
                        z7bVar5.w = (byte) 3;
                        z7bVar5.p0();
                        eVar2.presentFragment(z7bVar5);
                        break;
                    case 24:
                        z7b z7bVar6 = new z7b();
                        z7bVar6.w = (byte) 10;
                        z7bVar6.p0();
                        eVar2.presentFragment(z7bVar6);
                        break;
                    case 25:
                        z7b z7bVar7 = new z7b();
                        z7bVar7.w = (byte) 11;
                        z7bVar7.p0();
                        eVar2.presentFragment(z7bVar7);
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
        l99 l99Var118 = new l99(1009, qo6.L0(2131744733), null, qo6.L0(2131752134), qo6.L0(2131744757), R.drawable.msg2_speech, new Runnable() { // from class: f99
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
                        ayb.s(0, eVar2);
                        break;
                    case 3:
                        ayb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 15:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 16:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        z7b z7bVar = new z7b();
                        z7bVar.w = (byte) 6;
                        z7bVar.p0();
                        eVar2.presentFragment(z7bVar);
                        break;
                    case 19:
                        z7b z7bVar2 = new z7b();
                        z7bVar2.w = (byte) 2;
                        z7bVar2.p0();
                        eVar2.presentFragment(z7bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        z7b z7bVar3 = new z7b();
                        z7bVar3.w = (byte) 1;
                        z7bVar3.p0();
                        eVar2.presentFragment(z7bVar3);
                        break;
                    case 22:
                        z7b z7bVar4 = new z7b();
                        z7bVar4.w = (byte) 4;
                        z7bVar4.p0();
                        eVar2.presentFragment(z7bVar4);
                        break;
                    case 23:
                        z7b z7bVar5 = new z7b();
                        z7bVar5.w = (byte) 3;
                        z7bVar5.p0();
                        eVar2.presentFragment(z7bVar5);
                        break;
                    case 24:
                        z7b z7bVar6 = new z7b();
                        z7bVar6.w = (byte) 10;
                        z7bVar6.p0();
                        eVar2.presentFragment(z7bVar6);
                        break;
                    case 25:
                        z7b z7bVar7 = new z7b();
                        z7bVar7.w = (byte) 11;
                        z7bVar7.p0();
                        eVar2.presentFragment(z7bVar7);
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
        l99 l99Var119 = new l99(600, qo6.L0(2131744310), R.drawable.msg2_sticker, new Runnable() { // from class: f99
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
                        ayb.s(0, eVar2);
                        break;
                    case 3:
                        ayb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 15:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 16:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        z7b z7bVar = new z7b();
                        z7bVar.w = (byte) 6;
                        z7bVar.p0();
                        eVar2.presentFragment(z7bVar);
                        break;
                    case 19:
                        z7b z7bVar2 = new z7b();
                        z7bVar2.w = (byte) 2;
                        z7bVar2.p0();
                        eVar2.presentFragment(z7bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        z7b z7bVar3 = new z7b();
                        z7bVar3.w = (byte) 1;
                        z7bVar3.p0();
                        eVar2.presentFragment(z7bVar3);
                        break;
                    case 22:
                        z7b z7bVar4 = new z7b();
                        z7bVar4.w = (byte) 4;
                        z7bVar4.p0();
                        eVar2.presentFragment(z7bVar4);
                        break;
                    case 23:
                        z7b z7bVar5 = new z7b();
                        z7bVar5.w = (byte) 3;
                        z7bVar5.p0();
                        eVar2.presentFragment(z7bVar5);
                        break;
                    case 24:
                        z7b z7bVar6 = new z7b();
                        z7bVar6.w = (byte) 10;
                        z7bVar6.p0();
                        eVar2.presentFragment(z7bVar6);
                        break;
                    case 25:
                        z7b z7bVar7 = new z7b();
                        z7bVar7.w = (byte) 11;
                        z7bVar7.p0();
                        eVar2.presentFragment(z7bVar7);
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
        l99Var119.h = "tg://settings/appearance/stickers-and-emoji";
        final byte b76 = 27;
        l99 l99Var120 = new l99(601, qo6.L0(2131743851), "suggestRow", qo6.L0(2131744310), R.drawable.msg2_sticker, new Runnable() { // from class: f99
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
                        ayb.s(0, eVar2);
                        break;
                    case 3:
                        ayb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 15:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 16:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        z7b z7bVar = new z7b();
                        z7bVar.w = (byte) 6;
                        z7bVar.p0();
                        eVar2.presentFragment(z7bVar);
                        break;
                    case 19:
                        z7b z7bVar2 = new z7b();
                        z7bVar2.w = (byte) 2;
                        z7bVar2.p0();
                        eVar2.presentFragment(z7bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        z7b z7bVar3 = new z7b();
                        z7bVar3.w = (byte) 1;
                        z7bVar3.p0();
                        eVar2.presentFragment(z7bVar3);
                        break;
                    case 22:
                        z7b z7bVar4 = new z7b();
                        z7bVar4.w = (byte) 4;
                        z7bVar4.p0();
                        eVar2.presentFragment(z7bVar4);
                        break;
                    case 23:
                        z7b z7bVar5 = new z7b();
                        z7bVar5.w = (byte) 3;
                        z7bVar5.p0();
                        eVar2.presentFragment(z7bVar5);
                        break;
                    case 24:
                        z7b z7bVar6 = new z7b();
                        z7bVar6.w = (byte) 10;
                        z7bVar6.p0();
                        eVar2.presentFragment(z7bVar6);
                        break;
                    case 25:
                        z7b z7bVar7 = new z7b();
                        z7bVar7.w = (byte) 11;
                        z7bVar7.p0();
                        eVar2.presentFragment(z7bVar7);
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
        l99 l99Var121 = new l99(602, qo6.L0(2131750756), "featuredStickersHeaderRow", qo6.L0(2131744310), R.drawable.msg2_sticker, new Runnable() { // from class: f99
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
                        ayb.s(0, eVar2);
                        break;
                    case 3:
                        ayb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 15:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 16:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        z7b z7bVar = new z7b();
                        z7bVar.w = (byte) 6;
                        z7bVar.p0();
                        eVar2.presentFragment(z7bVar);
                        break;
                    case 19:
                        z7b z7bVar2 = new z7b();
                        z7bVar2.w = (byte) 2;
                        z7bVar2.p0();
                        eVar2.presentFragment(z7bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        z7b z7bVar3 = new z7b();
                        z7bVar3.w = (byte) 1;
                        z7bVar3.p0();
                        eVar2.presentFragment(z7bVar3);
                        break;
                    case 22:
                        z7b z7bVar4 = new z7b();
                        z7bVar4.w = (byte) 4;
                        z7bVar4.p0();
                        eVar2.presentFragment(z7bVar4);
                        break;
                    case 23:
                        z7b z7bVar5 = new z7b();
                        z7bVar5.w = (byte) 3;
                        z7bVar5.p0();
                        eVar2.presentFragment(z7bVar5);
                        break;
                    case 24:
                        z7b z7bVar6 = new z7b();
                        z7bVar6.w = (byte) 10;
                        z7bVar6.p0();
                        eVar2.presentFragment(z7bVar6);
                        break;
                    case 25:
                        z7b z7bVar7 = new z7b();
                        z7bVar7.w = (byte) 11;
                        z7bVar7.p0();
                        eVar2.presentFragment(z7bVar7);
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
        l99 l99Var122 = new l99(603, qo6.L0(2131748318), null, qo6.L0(2131744310), R.drawable.msg2_sticker, new Runnable() { // from class: g99
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b78;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        w19 w19Var = new w19(eVar2, 0, false);
                        w19Var.B0();
                        eVar2.showDialog(w19Var);
                        break;
                    case 1:
                        w19 w19Var2 = new w19(eVar2, 11, false);
                        w19Var2.B0();
                        eVar2.showDialog(w19Var2);
                        break;
                    case 2:
                        w19 w19Var3 = new w19(eVar2, 1, false);
                        w19Var3.B0();
                        eVar2.showDialog(w19Var3);
                        break;
                    case 3:
                        w19 w19Var4 = new w19(eVar2, 2, false);
                        w19Var4.B0();
                        eVar2.showDialog(w19Var4);
                        break;
                    case 4:
                        w19 w19Var5 = new w19(eVar2, 8, false);
                        w19Var5.B0();
                        eVar2.showDialog(w19Var5);
                        break;
                    case 5:
                        w19 w19Var6 = new w19(eVar2, 3, false);
                        w19Var6.B0();
                        eVar2.showDialog(w19Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        w19 w19Var7 = new w19(eVar2, 4, false);
                        w19Var7.B0();
                        eVar2.showDialog(w19Var7);
                        break;
                    case 8:
                        w19 w19Var8 = new w19(eVar2, 5, false);
                        w19Var8.B0();
                        eVar2.showDialog(w19Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        w19 w19Var9 = new w19(eVar2, 9, false);
                        w19Var9.B0();
                        eVar2.showDialog(w19Var9);
                        break;
                    case 11:
                        w19 w19Var10 = new w19(eVar2, 6, false);
                        w19Var10.B0();
                        eVar2.showDialog(w19Var10);
                        break;
                    case 12:
                        w19 w19Var11 = new w19(eVar2, 7, false);
                        w19Var11.B0();
                        eVar2.showDialog(w19Var11);
                        break;
                    case 13:
                        w19 w19Var12 = new w19(eVar2, 10, false);
                        w19Var12.B0();
                        eVar2.showDialog(w19Var12);
                        break;
                    case 14:
                        w19 w19Var13 = new w19(eVar2, 12, false);
                        w19Var13.B0();
                        eVar2.showDialog(w19Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new ql6());
                        break;
                    case 16:
                        ql6 ql6Var = new ql6();
                        eVar2.presentFragment(ql6Var);
                        ql6Var.i0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new gu(0));
                        break;
                    case 18:
                        ql6 ql6Var2 = new ql6();
                        eVar2.presentFragment(ql6Var2);
                        ql6Var2.j0(3);
                        ql6Var2.i0(1);
                        break;
                    case 19:
                        ql6 ql6Var3 = new ql6();
                        eVar2.presentFragment(ql6Var3);
                        ql6Var3.j0(3);
                        ql6Var3.i0(2);
                        break;
                    case 20:
                        ql6 ql6Var4 = new ql6();
                        eVar2.presentFragment(ql6Var4);
                        ql6Var4.i0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        ql6 ql6Var5 = new ql6();
                        eVar2.presentFragment(ql6Var5);
                        ql6Var5.j0(28700);
                        ql6Var5.i0(16388);
                        break;
                    case 23:
                        ql6 ql6Var6 = new ql6();
                        eVar2.presentFragment(ql6Var6);
                        ql6Var6.j0(28700);
                        ql6Var6.i0(8200);
                        break;
                    case 24:
                        ql6 ql6Var7 = new ql6();
                        eVar2.presentFragment(ql6Var7);
                        ql6Var7.j0(28700);
                        ql6Var7.i0(4112);
                        break;
                    case 25:
                        ql6 ql6Var8 = new ql6();
                        eVar2.presentFragment(ql6Var8);
                        ql6Var8.i0(360928);
                        break;
                    case 26:
                        ql6 ql6Var9 = new ql6();
                        eVar2.presentFragment(ql6Var9);
                        ql6Var9.j0(360928);
                        ql6Var9.i0(32);
                        break;
                    case 27:
                        ql6 ql6Var10 = new ql6();
                        eVar2.presentFragment(ql6Var10);
                        ql6Var10.j0(360928);
                        ql6Var10.i0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new gu(1));
                        break;
                    default:
                        ql6 ql6Var11 = new ql6();
                        eVar2.presentFragment(ql6Var11);
                        ql6Var11.j0(360928);
                        ql6Var11.i0(128);
                        break;
                }
            }
        });
        final byte b79 = 17;
        l99 l99Var123 = new l99(604, qo6.L0(2131754081), null, qo6.L0(2131744310), R.drawable.msg2_sticker, new Runnable() { // from class: g99
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b79;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        w19 w19Var = new w19(eVar2, 0, false);
                        w19Var.B0();
                        eVar2.showDialog(w19Var);
                        break;
                    case 1:
                        w19 w19Var2 = new w19(eVar2, 11, false);
                        w19Var2.B0();
                        eVar2.showDialog(w19Var2);
                        break;
                    case 2:
                        w19 w19Var3 = new w19(eVar2, 1, false);
                        w19Var3.B0();
                        eVar2.showDialog(w19Var3);
                        break;
                    case 3:
                        w19 w19Var4 = new w19(eVar2, 2, false);
                        w19Var4.B0();
                        eVar2.showDialog(w19Var4);
                        break;
                    case 4:
                        w19 w19Var5 = new w19(eVar2, 8, false);
                        w19Var5.B0();
                        eVar2.showDialog(w19Var5);
                        break;
                    case 5:
                        w19 w19Var6 = new w19(eVar2, 3, false);
                        w19Var6.B0();
                        eVar2.showDialog(w19Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        w19 w19Var7 = new w19(eVar2, 4, false);
                        w19Var7.B0();
                        eVar2.showDialog(w19Var7);
                        break;
                    case 8:
                        w19 w19Var8 = new w19(eVar2, 5, false);
                        w19Var8.B0();
                        eVar2.showDialog(w19Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        w19 w19Var9 = new w19(eVar2, 9, false);
                        w19Var9.B0();
                        eVar2.showDialog(w19Var9);
                        break;
                    case 11:
                        w19 w19Var10 = new w19(eVar2, 6, false);
                        w19Var10.B0();
                        eVar2.showDialog(w19Var10);
                        break;
                    case 12:
                        w19 w19Var11 = new w19(eVar2, 7, false);
                        w19Var11.B0();
                        eVar2.showDialog(w19Var11);
                        break;
                    case 13:
                        w19 w19Var12 = new w19(eVar2, 10, false);
                        w19Var12.B0();
                        eVar2.showDialog(w19Var12);
                        break;
                    case 14:
                        w19 w19Var13 = new w19(eVar2, 12, false);
                        w19Var13.B0();
                        eVar2.showDialog(w19Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new ql6());
                        break;
                    case 16:
                        ql6 ql6Var = new ql6();
                        eVar2.presentFragment(ql6Var);
                        ql6Var.i0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new gu(0));
                        break;
                    case 18:
                        ql6 ql6Var2 = new ql6();
                        eVar2.presentFragment(ql6Var2);
                        ql6Var2.j0(3);
                        ql6Var2.i0(1);
                        break;
                    case 19:
                        ql6 ql6Var3 = new ql6();
                        eVar2.presentFragment(ql6Var3);
                        ql6Var3.j0(3);
                        ql6Var3.i0(2);
                        break;
                    case 20:
                        ql6 ql6Var4 = new ql6();
                        eVar2.presentFragment(ql6Var4);
                        ql6Var4.i0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        ql6 ql6Var5 = new ql6();
                        eVar2.presentFragment(ql6Var5);
                        ql6Var5.j0(28700);
                        ql6Var5.i0(16388);
                        break;
                    case 23:
                        ql6 ql6Var6 = new ql6();
                        eVar2.presentFragment(ql6Var6);
                        ql6Var6.j0(28700);
                        ql6Var6.i0(8200);
                        break;
                    case 24:
                        ql6 ql6Var7 = new ql6();
                        eVar2.presentFragment(ql6Var7);
                        ql6Var7.j0(28700);
                        ql6Var7.i0(4112);
                        break;
                    case 25:
                        ql6 ql6Var8 = new ql6();
                        eVar2.presentFragment(ql6Var8);
                        ql6Var8.i0(360928);
                        break;
                    case 26:
                        ql6 ql6Var9 = new ql6();
                        eVar2.presentFragment(ql6Var9);
                        ql6Var9.j0(360928);
                        ql6Var9.i0(32);
                        break;
                    case 27:
                        ql6 ql6Var10 = new ql6();
                        eVar2.presentFragment(ql6Var10);
                        ql6Var10.j0(360928);
                        ql6Var10.i0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new gu(1));
                        break;
                    default:
                        ql6 ql6Var11 = new ql6();
                        eVar2.presentFragment(ql6Var11);
                        ql6Var11.j0(360928);
                        ql6Var11.i0(128);
                        break;
                }
            }
        });
        l99Var123.h = "tg://settings/appearance/stickers-and-emoji/archived";
        final byte b80 = 28;
        l99 l99Var124 = new l99(605, qo6.L0(2131754086), null, qo6.L0(2131744310), R.drawable.msg2_sticker, new Runnable() { // from class: g99
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b80;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        w19 w19Var = new w19(eVar2, 0, false);
                        w19Var.B0();
                        eVar2.showDialog(w19Var);
                        break;
                    case 1:
                        w19 w19Var2 = new w19(eVar2, 11, false);
                        w19Var2.B0();
                        eVar2.showDialog(w19Var2);
                        break;
                    case 2:
                        w19 w19Var3 = new w19(eVar2, 1, false);
                        w19Var3.B0();
                        eVar2.showDialog(w19Var3);
                        break;
                    case 3:
                        w19 w19Var4 = new w19(eVar2, 2, false);
                        w19Var4.B0();
                        eVar2.showDialog(w19Var4);
                        break;
                    case 4:
                        w19 w19Var5 = new w19(eVar2, 8, false);
                        w19Var5.B0();
                        eVar2.showDialog(w19Var5);
                        break;
                    case 5:
                        w19 w19Var6 = new w19(eVar2, 3, false);
                        w19Var6.B0();
                        eVar2.showDialog(w19Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        w19 w19Var7 = new w19(eVar2, 4, false);
                        w19Var7.B0();
                        eVar2.showDialog(w19Var7);
                        break;
                    case 8:
                        w19 w19Var8 = new w19(eVar2, 5, false);
                        w19Var8.B0();
                        eVar2.showDialog(w19Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        w19 w19Var9 = new w19(eVar2, 9, false);
                        w19Var9.B0();
                        eVar2.showDialog(w19Var9);
                        break;
                    case 11:
                        w19 w19Var10 = new w19(eVar2, 6, false);
                        w19Var10.B0();
                        eVar2.showDialog(w19Var10);
                        break;
                    case 12:
                        w19 w19Var11 = new w19(eVar2, 7, false);
                        w19Var11.B0();
                        eVar2.showDialog(w19Var11);
                        break;
                    case 13:
                        w19 w19Var12 = new w19(eVar2, 10, false);
                        w19Var12.B0();
                        eVar2.showDialog(w19Var12);
                        break;
                    case 14:
                        w19 w19Var13 = new w19(eVar2, 12, false);
                        w19Var13.B0();
                        eVar2.showDialog(w19Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new ql6());
                        break;
                    case 16:
                        ql6 ql6Var = new ql6();
                        eVar2.presentFragment(ql6Var);
                        ql6Var.i0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new gu(0));
                        break;
                    case 18:
                        ql6 ql6Var2 = new ql6();
                        eVar2.presentFragment(ql6Var2);
                        ql6Var2.j0(3);
                        ql6Var2.i0(1);
                        break;
                    case 19:
                        ql6 ql6Var3 = new ql6();
                        eVar2.presentFragment(ql6Var3);
                        ql6Var3.j0(3);
                        ql6Var3.i0(2);
                        break;
                    case 20:
                        ql6 ql6Var4 = new ql6();
                        eVar2.presentFragment(ql6Var4);
                        ql6Var4.i0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        ql6 ql6Var5 = new ql6();
                        eVar2.presentFragment(ql6Var5);
                        ql6Var5.j0(28700);
                        ql6Var5.i0(16388);
                        break;
                    case 23:
                        ql6 ql6Var6 = new ql6();
                        eVar2.presentFragment(ql6Var6);
                        ql6Var6.j0(28700);
                        ql6Var6.i0(8200);
                        break;
                    case 24:
                        ql6 ql6Var7 = new ql6();
                        eVar2.presentFragment(ql6Var7);
                        ql6Var7.j0(28700);
                        ql6Var7.i0(4112);
                        break;
                    case 25:
                        ql6 ql6Var8 = new ql6();
                        eVar2.presentFragment(ql6Var8);
                        ql6Var8.i0(360928);
                        break;
                    case 26:
                        ql6 ql6Var9 = new ql6();
                        eVar2.presentFragment(ql6Var9);
                        ql6Var9.j0(360928);
                        ql6Var9.i0(32);
                        break;
                    case 27:
                        ql6 ql6Var10 = new ql6();
                        eVar2.presentFragment(ql6Var10);
                        ql6Var10.j0(360928);
                        ql6Var10.i0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new gu(1));
                        break;
                    default:
                        ql6 ql6Var11 = new ql6();
                        eVar2.presentFragment(ql6Var11);
                        ql6Var11.j0(360928);
                        ql6Var11.i0(128);
                        break;
                }
            }
        });
        final byte b81 = 9;
        l99 l99Var125 = new l99(606, qo6.L0(2131748673), "largeEmojiRow", qo6.L0(2131744310), R.drawable.msg2_sticker, new Runnable() { // from class: h99
            @Override // java.lang.Runnable
            public final void run() {
                byte b422 = b81;
                int i = 0;
                e eVar2 = eVar;
                switch (b422) {
                    case 0:
                        ql6 ql6Var = new ql6();
                        eVar2.presentFragment(ql6Var);
                        ql6Var.j0(360928);
                        ql6Var.i0(256);
                        break;
                    case 1:
                        ql6 ql6Var2 = new ql6();
                        eVar2.presentFragment(ql6Var2);
                        ql6Var2.j0(360928);
                        ql6Var2.i0(32768);
                        break;
                    case 2:
                        ql6 ql6Var3 = new ql6();
                        eVar2.presentFragment(ql6Var3);
                        ql6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        ql6 ql6Var4 = new ql6();
                        eVar2.presentFragment(ql6Var4);
                        ql6Var4.i0(1024);
                        break;
                    case 5:
                        ql6 ql6Var5 = new ql6();
                        eVar2.presentFragment(ql6Var5);
                        ql6Var5.i0(2048);
                        break;
                    case 6:
                        ql6 ql6Var6 = new ql6();
                        eVar2.presentFragment(ql6Var6);
                        while (true) {
                            ArrayList arrayList = ql6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((kl6) arrayList.get(i)).f) {
                                ql6Var6.b.k1(new qi(ql6Var6, i, (byte) 11));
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
                        g31.u(eVar2.getParentActivity(), qo6.M0(2131743689, null));
                        break;
                    case 13:
                        g31.u(eVar2.getParentActivity(), qo6.M0(2131746347, null));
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
                        ql6 ql6Var7 = new ql6();
                        eVar2.presentFragment(ql6Var7);
                        ql6Var7.j0(3);
                        ql6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        u49 u49Var = new u49();
                        u49Var.getMessagesController().H0(true);
                        eVar2.presentFragment(u49Var);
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
        l99Var125.h = "tg://settings/appearance/stickers-and-emoji/emoji/large";
        final byte b82 = 19;
        l99 l99Var126 = new l99(607, qo6.L0(2131748361), null, qo6.L0(2131746632), qo6.L0(2131748489), R.drawable.msg2_battery, new Runnable() { // from class: h99
            @Override // java.lang.Runnable
            public final void run() {
                byte b422 = b82;
                int i = 0;
                e eVar2 = eVar;
                switch (b422) {
                    case 0:
                        ql6 ql6Var = new ql6();
                        eVar2.presentFragment(ql6Var);
                        ql6Var.j0(360928);
                        ql6Var.i0(256);
                        break;
                    case 1:
                        ql6 ql6Var2 = new ql6();
                        eVar2.presentFragment(ql6Var2);
                        ql6Var2.j0(360928);
                        ql6Var2.i0(32768);
                        break;
                    case 2:
                        ql6 ql6Var3 = new ql6();
                        eVar2.presentFragment(ql6Var3);
                        ql6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        ql6 ql6Var4 = new ql6();
                        eVar2.presentFragment(ql6Var4);
                        ql6Var4.i0(1024);
                        break;
                    case 5:
                        ql6 ql6Var5 = new ql6();
                        eVar2.presentFragment(ql6Var5);
                        ql6Var5.i0(2048);
                        break;
                    case 6:
                        ql6 ql6Var6 = new ql6();
                        eVar2.presentFragment(ql6Var6);
                        while (true) {
                            ArrayList arrayList = ql6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((kl6) arrayList.get(i)).f) {
                                ql6Var6.b.k1(new qi(ql6Var6, i, (byte) 11));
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
                        g31.u(eVar2.getParentActivity(), qo6.M0(2131743689, null));
                        break;
                    case 13:
                        g31.u(eVar2.getParentActivity(), qo6.M0(2131746347, null));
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
                        ql6 ql6Var7 = new ql6();
                        eVar2.presentFragment(ql6Var7);
                        ql6Var7.j0(3);
                        ql6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        u49 u49Var = new u49();
                        u49Var.getMessagesController().H0(true);
                        eVar2.presentFragment(u49Var);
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
        l99 l99Var127 = new l99(608, qo6.L0(2131751119), null, qo6.L0(2131744310), R.drawable.input_smile, new Runnable() { // from class: j99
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
                        eVar2.presentFragment(new x91());
                        return;
                    case 20:
                        eVar2.presentFragment(new x91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new x91());
                        return;
                    case 23:
                        eVar2.presentFragment(new x91());
                        return;
                    case 24:
                        eVar2.presentFragment(new xd3());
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
                    } else if (mfe.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xu6(i));
                }
            }
        });
        l99Var127.h = "tg://settings/appearance/stickers-and-emoji/emoji";
        final byte b84 = 10;
        l99 l99Var128 = new l99(609, qo6.L0(2131743865), "suggestAnimatedEmojiRow", qo6.L0(2131744310), qo6.L0(2131751119), R.drawable.input_smile, new Runnable() { // from class: j99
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
                        eVar2.presentFragment(new x91());
                        return;
                    case 20:
                        eVar2.presentFragment(new x91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new x91());
                        return;
                    case 23:
                        eVar2.presentFragment(new x91());
                        return;
                    case 24:
                        eVar2.presentFragment(new xd3());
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
                    } else if (mfe.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xu6(i));
                }
            }
        });
        l99Var128.h = "tg://settings/appearance/stickers-and-emoji/emoji/suggest";
        final byte b85 = 21;
        l99 l99Var129 = new l99(610, qo6.L0(2131750758), "featuredStickersHeaderRow", qo6.L0(2131744310), qo6.L0(2131751119), R.drawable.input_smile, new Runnable() { // from class: j99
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
                        eVar2.presentFragment(new x91());
                        return;
                    case 20:
                        eVar2.presentFragment(new x91());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new x91());
                        return;
                    case 23:
                        eVar2.presentFragment(new x91());
                        return;
                    case 24:
                        eVar2.presentFragment(new xd3());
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
                    } else if (mfe.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xu6(i));
                }
            }
        });
        l99 l99Var130 = new l99(611, qo6.L0(2131751273), null, qo6.L0(2131744310), R.drawable.msg2_sticker, new k99(eVar, (byte) 2));
        l99Var130.h = "tg://settings/appearance/stickers-and-emoji/emoji/quick-reaction";
        l99 l99Var131 = new l99(700, qo6.L0(2131750614), null, R.drawable.msg2_folder, new qi0(eVar, (byte) 17));
        l99Var131.h = "tg://settings/folders";
        final byte b86 = 9;
        l99 l99Var132 = new l99(701, qo6.L0(2131751639), "createFilterRow", qo6.L0(2131750614), R.drawable.msg2_folder, new Runnable() { // from class: f99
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
                        ayb.s(0, eVar2);
                        break;
                    case 3:
                        ayb.s(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 15:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 16:
                        eVar2.presentFragment(new z7b());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        z7b z7bVar = new z7b();
                        z7bVar.w = (byte) 6;
                        z7bVar.p0();
                        eVar2.presentFragment(z7bVar);
                        break;
                    case 19:
                        z7b z7bVar2 = new z7b();
                        z7bVar2.w = (byte) 2;
                        z7bVar2.p0();
                        eVar2.presentFragment(z7bVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        z7b z7bVar3 = new z7b();
                        z7bVar3.w = (byte) 1;
                        z7bVar3.p0();
                        eVar2.presentFragment(z7bVar3);
                        break;
                    case 22:
                        z7b z7bVar4 = new z7b();
                        z7bVar4.w = (byte) 4;
                        z7bVar4.p0();
                        eVar2.presentFragment(z7bVar4);
                        break;
                    case 23:
                        z7b z7bVar5 = new z7b();
                        z7bVar5.w = (byte) 3;
                        z7bVar5.p0();
                        eVar2.presentFragment(z7bVar5);
                        break;
                    case 24:
                        z7b z7bVar6 = new z7b();
                        z7bVar6.w = (byte) 10;
                        z7bVar6.p0();
                        eVar2.presentFragment(z7bVar6);
                        break;
                    case 25:
                        z7b z7bVar7 = new z7b();
                        z7bVar7.w = (byte) 11;
                        z7bVar7.p0();
                        eVar2.presentFragment(z7bVar7);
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
        l99Var132.h = "tg://settings/folders/create";
        if (F(currentAccount, -1)) {
            l99Var5 = l99Var132;
            l99Var6 = l99Var123;
            l99Var7 = l99Var125;
            final byte b87 = 20;
            l99Var8 = l99Var127;
            l99Var9 = new l99(800, qo6.L0(2131743680), R.drawable.msg_settings_premium, new Runnable() { // from class: f99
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
                            ayb.s(0, eVar2);
                            break;
                        case 3:
                            ayb.s(1, eVar2);
                            break;
                        case 5:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 9:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 14:
                            eVar2.presentFragment(new z7b());
                            break;
                        case 15:
                            eVar2.presentFragment(new z7b());
                            break;
                        case 16:
                            eVar2.presentFragment(new z7b());
                            break;
                        case 17:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 18:
                            z7b z7bVar = new z7b();
                            z7bVar.w = (byte) 6;
                            z7bVar.p0();
                            eVar2.presentFragment(z7bVar);
                            break;
                        case 19:
                            z7b z7bVar2 = new z7b();
                            z7bVar2.w = (byte) 2;
                            z7bVar2.p0();
                            eVar2.presentFragment(z7bVar2);
                            break;
                        case 20:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            break;
                        case 21:
                            z7b z7bVar3 = new z7b();
                            z7bVar3.w = (byte) 1;
                            z7bVar3.p0();
                            eVar2.presentFragment(z7bVar3);
                            break;
                        case 22:
                            z7b z7bVar4 = new z7b();
                            z7bVar4.w = (byte) 4;
                            z7bVar4.p0();
                            eVar2.presentFragment(z7bVar4);
                            break;
                        case 23:
                            z7b z7bVar5 = new z7b();
                            z7bVar5.w = (byte) 3;
                            z7bVar5.p0();
                            eVar2.presentFragment(z7bVar5);
                            break;
                        case 24:
                            z7b z7bVar6 = new z7b();
                            z7bVar6.w = (byte) 10;
                            z7bVar6.p0();
                            eVar2.presentFragment(z7bVar6);
                            break;
                        case 25:
                            z7b z7bVar7 = new z7b();
                            z7bVar7.w = (byte) 11;
                            z7bVar7.p0();
                            eVar2.presentFragment(z7bVar7);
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
            l99Var5 = l99Var132;
            l99Var6 = l99Var123;
            l99Var7 = l99Var125;
            l99Var8 = l99Var127;
            l99Var9 = null;
        }
        final byte b88 = 0;
        l99 l99Var133 = F(currentAccount, 0) ? new l99(801, qo6.L0(2131746564), qo6.L0(2131743680), R.drawable.msg_settings_premium, new Runnable() { // from class: g99
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b88;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        w19 w19Var = new w19(eVar2, 0, false);
                        w19Var.B0();
                        eVar2.showDialog(w19Var);
                        break;
                    case 1:
                        w19 w19Var2 = new w19(eVar2, 11, false);
                        w19Var2.B0();
                        eVar2.showDialog(w19Var2);
                        break;
                    case 2:
                        w19 w19Var3 = new w19(eVar2, 1, false);
                        w19Var3.B0();
                        eVar2.showDialog(w19Var3);
                        break;
                    case 3:
                        w19 w19Var4 = new w19(eVar2, 2, false);
                        w19Var4.B0();
                        eVar2.showDialog(w19Var4);
                        break;
                    case 4:
                        w19 w19Var5 = new w19(eVar2, 8, false);
                        w19Var5.B0();
                        eVar2.showDialog(w19Var5);
                        break;
                    case 5:
                        w19 w19Var6 = new w19(eVar2, 3, false);
                        w19Var6.B0();
                        eVar2.showDialog(w19Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        w19 w19Var7 = new w19(eVar2, 4, false);
                        w19Var7.B0();
                        eVar2.showDialog(w19Var7);
                        break;
                    case 8:
                        w19 w19Var8 = new w19(eVar2, 5, false);
                        w19Var8.B0();
                        eVar2.showDialog(w19Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        w19 w19Var9 = new w19(eVar2, 9, false);
                        w19Var9.B0();
                        eVar2.showDialog(w19Var9);
                        break;
                    case 11:
                        w19 w19Var10 = new w19(eVar2, 6, false);
                        w19Var10.B0();
                        eVar2.showDialog(w19Var10);
                        break;
                    case 12:
                        w19 w19Var11 = new w19(eVar2, 7, false);
                        w19Var11.B0();
                        eVar2.showDialog(w19Var11);
                        break;
                    case 13:
                        w19 w19Var12 = new w19(eVar2, 10, false);
                        w19Var12.B0();
                        eVar2.showDialog(w19Var12);
                        break;
                    case 14:
                        w19 w19Var13 = new w19(eVar2, 12, false);
                        w19Var13.B0();
                        eVar2.showDialog(w19Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new ql6());
                        break;
                    case 16:
                        ql6 ql6Var = new ql6();
                        eVar2.presentFragment(ql6Var);
                        ql6Var.i0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new gu(0));
                        break;
                    case 18:
                        ql6 ql6Var2 = new ql6();
                        eVar2.presentFragment(ql6Var2);
                        ql6Var2.j0(3);
                        ql6Var2.i0(1);
                        break;
                    case 19:
                        ql6 ql6Var3 = new ql6();
                        eVar2.presentFragment(ql6Var3);
                        ql6Var3.j0(3);
                        ql6Var3.i0(2);
                        break;
                    case 20:
                        ql6 ql6Var4 = new ql6();
                        eVar2.presentFragment(ql6Var4);
                        ql6Var4.i0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        ql6 ql6Var5 = new ql6();
                        eVar2.presentFragment(ql6Var5);
                        ql6Var5.j0(28700);
                        ql6Var5.i0(16388);
                        break;
                    case 23:
                        ql6 ql6Var6 = new ql6();
                        eVar2.presentFragment(ql6Var6);
                        ql6Var6.j0(28700);
                        ql6Var6.i0(8200);
                        break;
                    case 24:
                        ql6 ql6Var7 = new ql6();
                        eVar2.presentFragment(ql6Var7);
                        ql6Var7.j0(28700);
                        ql6Var7.i0(4112);
                        break;
                    case 25:
                        ql6 ql6Var8 = new ql6();
                        eVar2.presentFragment(ql6Var8);
                        ql6Var8.i0(360928);
                        break;
                    case 26:
                        ql6 ql6Var9 = new ql6();
                        eVar2.presentFragment(ql6Var9);
                        ql6Var9.j0(360928);
                        ql6Var9.i0(32);
                        break;
                    case 27:
                        ql6 ql6Var10 = new ql6();
                        eVar2.presentFragment(ql6Var10);
                        ql6Var10.j0(360928);
                        ql6Var10.i0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new gu(1));
                        break;
                    default:
                        ql6 ql6Var11 = new ql6();
                        eVar2.presentFragment(ql6Var11);
                        ql6Var11.j0(360928);
                        ql6Var11.i0(128);
                        break;
                }
            }
        }) : null;
        if (F(currentAccount, 11)) {
            b = 1;
            l99Var10 = new l99(802, qo6.L0(2131746573), qo6.L0(2131743680), R.drawable.msg_settings_premium, new Runnable() { // from class: g99
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            w19 w19Var = new w19(eVar2, 0, false);
                            w19Var.B0();
                            eVar2.showDialog(w19Var);
                            break;
                        case 1:
                            w19 w19Var2 = new w19(eVar2, 11, false);
                            w19Var2.B0();
                            eVar2.showDialog(w19Var2);
                            break;
                        case 2:
                            w19 w19Var3 = new w19(eVar2, 1, false);
                            w19Var3.B0();
                            eVar2.showDialog(w19Var3);
                            break;
                        case 3:
                            w19 w19Var4 = new w19(eVar2, 2, false);
                            w19Var4.B0();
                            eVar2.showDialog(w19Var4);
                            break;
                        case 4:
                            w19 w19Var5 = new w19(eVar2, 8, false);
                            w19Var5.B0();
                            eVar2.showDialog(w19Var5);
                            break;
                        case 5:
                            w19 w19Var6 = new w19(eVar2, 3, false);
                            w19Var6.B0();
                            eVar2.showDialog(w19Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            w19 w19Var7 = new w19(eVar2, 4, false);
                            w19Var7.B0();
                            eVar2.showDialog(w19Var7);
                            break;
                        case 8:
                            w19 w19Var8 = new w19(eVar2, 5, false);
                            w19Var8.B0();
                            eVar2.showDialog(w19Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            w19 w19Var9 = new w19(eVar2, 9, false);
                            w19Var9.B0();
                            eVar2.showDialog(w19Var9);
                            break;
                        case 11:
                            w19 w19Var10 = new w19(eVar2, 6, false);
                            w19Var10.B0();
                            eVar2.showDialog(w19Var10);
                            break;
                        case 12:
                            w19 w19Var11 = new w19(eVar2, 7, false);
                            w19Var11.B0();
                            eVar2.showDialog(w19Var11);
                            break;
                        case 13:
                            w19 w19Var12 = new w19(eVar2, 10, false);
                            w19Var12.B0();
                            eVar2.showDialog(w19Var12);
                            break;
                        case 14:
                            w19 w19Var13 = new w19(eVar2, 12, false);
                            w19Var13.B0();
                            eVar2.showDialog(w19Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new ql6());
                            break;
                        case 16:
                            ql6 ql6Var = new ql6();
                            eVar2.presentFragment(ql6Var);
                            ql6Var.i0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new gu(0));
                            break;
                        case 18:
                            ql6 ql6Var2 = new ql6();
                            eVar2.presentFragment(ql6Var2);
                            ql6Var2.j0(3);
                            ql6Var2.i0(1);
                            break;
                        case 19:
                            ql6 ql6Var3 = new ql6();
                            eVar2.presentFragment(ql6Var3);
                            ql6Var3.j0(3);
                            ql6Var3.i0(2);
                            break;
                        case 20:
                            ql6 ql6Var4 = new ql6();
                            eVar2.presentFragment(ql6Var4);
                            ql6Var4.i0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            ql6 ql6Var5 = new ql6();
                            eVar2.presentFragment(ql6Var5);
                            ql6Var5.j0(28700);
                            ql6Var5.i0(16388);
                            break;
                        case 23:
                            ql6 ql6Var6 = new ql6();
                            eVar2.presentFragment(ql6Var6);
                            ql6Var6.j0(28700);
                            ql6Var6.i0(8200);
                            break;
                        case 24:
                            ql6 ql6Var7 = new ql6();
                            eVar2.presentFragment(ql6Var7);
                            ql6Var7.j0(28700);
                            ql6Var7.i0(4112);
                            break;
                        case 25:
                            ql6 ql6Var8 = new ql6();
                            eVar2.presentFragment(ql6Var8);
                            ql6Var8.i0(360928);
                            break;
                        case 26:
                            ql6 ql6Var9 = new ql6();
                            eVar2.presentFragment(ql6Var9);
                            ql6Var9.j0(360928);
                            ql6Var9.i0(32);
                            break;
                        case 27:
                            ql6 ql6Var10 = new ql6();
                            eVar2.presentFragment(ql6Var10);
                            ql6Var10.j0(360928);
                            ql6Var10.i0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new gu(1));
                            break;
                        default:
                            ql6 ql6Var11 = new ql6();
                            eVar2.presentFragment(ql6Var11);
                            ql6Var11.j0(360928);
                            ql6Var11.i0(128);
                            break;
                    }
                }
            });
        } else {
            b = 1;
            l99Var10 = null;
        }
        if (F(currentAccount, b)) {
            b2 = 2;
            l99Var11 = new l99(803, qo6.L0(2131746530), qo6.L0(2131743680), R.drawable.msg_settings_premium, new Runnable() { // from class: g99
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b2;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            w19 w19Var = new w19(eVar2, 0, false);
                            w19Var.B0();
                            eVar2.showDialog(w19Var);
                            break;
                        case 1:
                            w19 w19Var2 = new w19(eVar2, 11, false);
                            w19Var2.B0();
                            eVar2.showDialog(w19Var2);
                            break;
                        case 2:
                            w19 w19Var3 = new w19(eVar2, 1, false);
                            w19Var3.B0();
                            eVar2.showDialog(w19Var3);
                            break;
                        case 3:
                            w19 w19Var4 = new w19(eVar2, 2, false);
                            w19Var4.B0();
                            eVar2.showDialog(w19Var4);
                            break;
                        case 4:
                            w19 w19Var5 = new w19(eVar2, 8, false);
                            w19Var5.B0();
                            eVar2.showDialog(w19Var5);
                            break;
                        case 5:
                            w19 w19Var6 = new w19(eVar2, 3, false);
                            w19Var6.B0();
                            eVar2.showDialog(w19Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            w19 w19Var7 = new w19(eVar2, 4, false);
                            w19Var7.B0();
                            eVar2.showDialog(w19Var7);
                            break;
                        case 8:
                            w19 w19Var8 = new w19(eVar2, 5, false);
                            w19Var8.B0();
                            eVar2.showDialog(w19Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            w19 w19Var9 = new w19(eVar2, 9, false);
                            w19Var9.B0();
                            eVar2.showDialog(w19Var9);
                            break;
                        case 11:
                            w19 w19Var10 = new w19(eVar2, 6, false);
                            w19Var10.B0();
                            eVar2.showDialog(w19Var10);
                            break;
                        case 12:
                            w19 w19Var11 = new w19(eVar2, 7, false);
                            w19Var11.B0();
                            eVar2.showDialog(w19Var11);
                            break;
                        case 13:
                            w19 w19Var12 = new w19(eVar2, 10, false);
                            w19Var12.B0();
                            eVar2.showDialog(w19Var12);
                            break;
                        case 14:
                            w19 w19Var13 = new w19(eVar2, 12, false);
                            w19Var13.B0();
                            eVar2.showDialog(w19Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new ql6());
                            break;
                        case 16:
                            ql6 ql6Var = new ql6();
                            eVar2.presentFragment(ql6Var);
                            ql6Var.i0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new gu(0));
                            break;
                        case 18:
                            ql6 ql6Var2 = new ql6();
                            eVar2.presentFragment(ql6Var2);
                            ql6Var2.j0(3);
                            ql6Var2.i0(1);
                            break;
                        case 19:
                            ql6 ql6Var3 = new ql6();
                            eVar2.presentFragment(ql6Var3);
                            ql6Var3.j0(3);
                            ql6Var3.i0(2);
                            break;
                        case 20:
                            ql6 ql6Var4 = new ql6();
                            eVar2.presentFragment(ql6Var4);
                            ql6Var4.i0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            ql6 ql6Var5 = new ql6();
                            eVar2.presentFragment(ql6Var5);
                            ql6Var5.j0(28700);
                            ql6Var5.i0(16388);
                            break;
                        case 23:
                            ql6 ql6Var6 = new ql6();
                            eVar2.presentFragment(ql6Var6);
                            ql6Var6.j0(28700);
                            ql6Var6.i0(8200);
                            break;
                        case 24:
                            ql6 ql6Var7 = new ql6();
                            eVar2.presentFragment(ql6Var7);
                            ql6Var7.j0(28700);
                            ql6Var7.i0(4112);
                            break;
                        case 25:
                            ql6 ql6Var8 = new ql6();
                            eVar2.presentFragment(ql6Var8);
                            ql6Var8.i0(360928);
                            break;
                        case 26:
                            ql6 ql6Var9 = new ql6();
                            eVar2.presentFragment(ql6Var9);
                            ql6Var9.j0(360928);
                            ql6Var9.i0(32);
                            break;
                        case 27:
                            ql6 ql6Var10 = new ql6();
                            eVar2.presentFragment(ql6Var10);
                            ql6Var10.j0(360928);
                            ql6Var10.i0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new gu(1));
                            break;
                        default:
                            ql6 ql6Var11 = new ql6();
                            eVar2.presentFragment(ql6Var11);
                            ql6Var11.j0(360928);
                            ql6Var11.i0(128);
                            break;
                    }
                }
            });
        } else {
            b2 = 2;
            l99Var11 = null;
        }
        if (F(currentAccount, b2)) {
            final byte b89 = 3;
            l99Var12 = new l99(804, qo6.L0(2131746578), qo6.L0(2131743680), R.drawable.msg_settings_premium, new Runnable() { // from class: g99
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b89;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            w19 w19Var = new w19(eVar2, 0, false);
                            w19Var.B0();
                            eVar2.showDialog(w19Var);
                            break;
                        case 1:
                            w19 w19Var2 = new w19(eVar2, 11, false);
                            w19Var2.B0();
                            eVar2.showDialog(w19Var2);
                            break;
                        case 2:
                            w19 w19Var3 = new w19(eVar2, 1, false);
                            w19Var3.B0();
                            eVar2.showDialog(w19Var3);
                            break;
                        case 3:
                            w19 w19Var4 = new w19(eVar2, 2, false);
                            w19Var4.B0();
                            eVar2.showDialog(w19Var4);
                            break;
                        case 4:
                            w19 w19Var5 = new w19(eVar2, 8, false);
                            w19Var5.B0();
                            eVar2.showDialog(w19Var5);
                            break;
                        case 5:
                            w19 w19Var6 = new w19(eVar2, 3, false);
                            w19Var6.B0();
                            eVar2.showDialog(w19Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            w19 w19Var7 = new w19(eVar2, 4, false);
                            w19Var7.B0();
                            eVar2.showDialog(w19Var7);
                            break;
                        case 8:
                            w19 w19Var8 = new w19(eVar2, 5, false);
                            w19Var8.B0();
                            eVar2.showDialog(w19Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            w19 w19Var9 = new w19(eVar2, 9, false);
                            w19Var9.B0();
                            eVar2.showDialog(w19Var9);
                            break;
                        case 11:
                            w19 w19Var10 = new w19(eVar2, 6, false);
                            w19Var10.B0();
                            eVar2.showDialog(w19Var10);
                            break;
                        case 12:
                            w19 w19Var11 = new w19(eVar2, 7, false);
                            w19Var11.B0();
                            eVar2.showDialog(w19Var11);
                            break;
                        case 13:
                            w19 w19Var12 = new w19(eVar2, 10, false);
                            w19Var12.B0();
                            eVar2.showDialog(w19Var12);
                            break;
                        case 14:
                            w19 w19Var13 = new w19(eVar2, 12, false);
                            w19Var13.B0();
                            eVar2.showDialog(w19Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new ql6());
                            break;
                        case 16:
                            ql6 ql6Var = new ql6();
                            eVar2.presentFragment(ql6Var);
                            ql6Var.i0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new gu(0));
                            break;
                        case 18:
                            ql6 ql6Var2 = new ql6();
                            eVar2.presentFragment(ql6Var2);
                            ql6Var2.j0(3);
                            ql6Var2.i0(1);
                            break;
                        case 19:
                            ql6 ql6Var3 = new ql6();
                            eVar2.presentFragment(ql6Var3);
                            ql6Var3.j0(3);
                            ql6Var3.i0(2);
                            break;
                        case 20:
                            ql6 ql6Var4 = new ql6();
                            eVar2.presentFragment(ql6Var4);
                            ql6Var4.i0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            ql6 ql6Var5 = new ql6();
                            eVar2.presentFragment(ql6Var5);
                            ql6Var5.j0(28700);
                            ql6Var5.i0(16388);
                            break;
                        case 23:
                            ql6 ql6Var6 = new ql6();
                            eVar2.presentFragment(ql6Var6);
                            ql6Var6.j0(28700);
                            ql6Var6.i0(8200);
                            break;
                        case 24:
                            ql6 ql6Var7 = new ql6();
                            eVar2.presentFragment(ql6Var7);
                            ql6Var7.j0(28700);
                            ql6Var7.i0(4112);
                            break;
                        case 25:
                            ql6 ql6Var8 = new ql6();
                            eVar2.presentFragment(ql6Var8);
                            ql6Var8.i0(360928);
                            break;
                        case 26:
                            ql6 ql6Var9 = new ql6();
                            eVar2.presentFragment(ql6Var9);
                            ql6Var9.j0(360928);
                            ql6Var9.i0(32);
                            break;
                        case 27:
                            ql6 ql6Var10 = new ql6();
                            eVar2.presentFragment(ql6Var10);
                            ql6Var10.j0(360928);
                            ql6Var10.i0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new gu(1));
                            break;
                        default:
                            ql6 ql6Var11 = new ql6();
                            eVar2.presentFragment(ql6Var11);
                            ql6Var11.j0(360928);
                            ql6Var11.i0(128);
                            break;
                    }
                }
            });
        } else {
            l99Var12 = null;
        }
        if (F(currentAccount, 8)) {
            final byte b90 = 4;
            l99Var13 = new l99(805, qo6.L0(2131746528), qo6.L0(2131743680), R.drawable.msg_settings_premium, new Runnable() { // from class: g99
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b90;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            w19 w19Var = new w19(eVar2, 0, false);
                            w19Var.B0();
                            eVar2.showDialog(w19Var);
                            break;
                        case 1:
                            w19 w19Var2 = new w19(eVar2, 11, false);
                            w19Var2.B0();
                            eVar2.showDialog(w19Var2);
                            break;
                        case 2:
                            w19 w19Var3 = new w19(eVar2, 1, false);
                            w19Var3.B0();
                            eVar2.showDialog(w19Var3);
                            break;
                        case 3:
                            w19 w19Var4 = new w19(eVar2, 2, false);
                            w19Var4.B0();
                            eVar2.showDialog(w19Var4);
                            break;
                        case 4:
                            w19 w19Var5 = new w19(eVar2, 8, false);
                            w19Var5.B0();
                            eVar2.showDialog(w19Var5);
                            break;
                        case 5:
                            w19 w19Var6 = new w19(eVar2, 3, false);
                            w19Var6.B0();
                            eVar2.showDialog(w19Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            w19 w19Var7 = new w19(eVar2, 4, false);
                            w19Var7.B0();
                            eVar2.showDialog(w19Var7);
                            break;
                        case 8:
                            w19 w19Var8 = new w19(eVar2, 5, false);
                            w19Var8.B0();
                            eVar2.showDialog(w19Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            w19 w19Var9 = new w19(eVar2, 9, false);
                            w19Var9.B0();
                            eVar2.showDialog(w19Var9);
                            break;
                        case 11:
                            w19 w19Var10 = new w19(eVar2, 6, false);
                            w19Var10.B0();
                            eVar2.showDialog(w19Var10);
                            break;
                        case 12:
                            w19 w19Var11 = new w19(eVar2, 7, false);
                            w19Var11.B0();
                            eVar2.showDialog(w19Var11);
                            break;
                        case 13:
                            w19 w19Var12 = new w19(eVar2, 10, false);
                            w19Var12.B0();
                            eVar2.showDialog(w19Var12);
                            break;
                        case 14:
                            w19 w19Var13 = new w19(eVar2, 12, false);
                            w19Var13.B0();
                            eVar2.showDialog(w19Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new ql6());
                            break;
                        case 16:
                            ql6 ql6Var = new ql6();
                            eVar2.presentFragment(ql6Var);
                            ql6Var.i0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new gu(0));
                            break;
                        case 18:
                            ql6 ql6Var2 = new ql6();
                            eVar2.presentFragment(ql6Var2);
                            ql6Var2.j0(3);
                            ql6Var2.i0(1);
                            break;
                        case 19:
                            ql6 ql6Var3 = new ql6();
                            eVar2.presentFragment(ql6Var3);
                            ql6Var3.j0(3);
                            ql6Var3.i0(2);
                            break;
                        case 20:
                            ql6 ql6Var4 = new ql6();
                            eVar2.presentFragment(ql6Var4);
                            ql6Var4.i0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            ql6 ql6Var5 = new ql6();
                            eVar2.presentFragment(ql6Var5);
                            ql6Var5.j0(28700);
                            ql6Var5.i0(16388);
                            break;
                        case 23:
                            ql6 ql6Var6 = new ql6();
                            eVar2.presentFragment(ql6Var6);
                            ql6Var6.j0(28700);
                            ql6Var6.i0(8200);
                            break;
                        case 24:
                            ql6 ql6Var7 = new ql6();
                            eVar2.presentFragment(ql6Var7);
                            ql6Var7.j0(28700);
                            ql6Var7.i0(4112);
                            break;
                        case 25:
                            ql6 ql6Var8 = new ql6();
                            eVar2.presentFragment(ql6Var8);
                            ql6Var8.i0(360928);
                            break;
                        case 26:
                            ql6 ql6Var9 = new ql6();
                            eVar2.presentFragment(ql6Var9);
                            ql6Var9.j0(360928);
                            ql6Var9.i0(32);
                            break;
                        case 27:
                            ql6 ql6Var10 = new ql6();
                            eVar2.presentFragment(ql6Var10);
                            ql6Var10.j0(360928);
                            ql6Var10.i0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new gu(1));
                            break;
                        default:
                            ql6 ql6Var11 = new ql6();
                            eVar2.presentFragment(ql6Var11);
                            ql6Var11.j0(360928);
                            ql6Var11.i0(128);
                            break;
                    }
                }
            });
        } else {
            l99Var13 = null;
        }
        if (F(currentAccount, 3)) {
            final byte b91 = 5;
            l99Var14 = new l99(806, qo6.L0(2131746558), qo6.L0(2131743680), R.drawable.msg_settings_premium, new Runnable() { // from class: g99
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b91;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            w19 w19Var = new w19(eVar2, 0, false);
                            w19Var.B0();
                            eVar2.showDialog(w19Var);
                            break;
                        case 1:
                            w19 w19Var2 = new w19(eVar2, 11, false);
                            w19Var2.B0();
                            eVar2.showDialog(w19Var2);
                            break;
                        case 2:
                            w19 w19Var3 = new w19(eVar2, 1, false);
                            w19Var3.B0();
                            eVar2.showDialog(w19Var3);
                            break;
                        case 3:
                            w19 w19Var4 = new w19(eVar2, 2, false);
                            w19Var4.B0();
                            eVar2.showDialog(w19Var4);
                            break;
                        case 4:
                            w19 w19Var5 = new w19(eVar2, 8, false);
                            w19Var5.B0();
                            eVar2.showDialog(w19Var5);
                            break;
                        case 5:
                            w19 w19Var6 = new w19(eVar2, 3, false);
                            w19Var6.B0();
                            eVar2.showDialog(w19Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            w19 w19Var7 = new w19(eVar2, 4, false);
                            w19Var7.B0();
                            eVar2.showDialog(w19Var7);
                            break;
                        case 8:
                            w19 w19Var8 = new w19(eVar2, 5, false);
                            w19Var8.B0();
                            eVar2.showDialog(w19Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            w19 w19Var9 = new w19(eVar2, 9, false);
                            w19Var9.B0();
                            eVar2.showDialog(w19Var9);
                            break;
                        case 11:
                            w19 w19Var10 = new w19(eVar2, 6, false);
                            w19Var10.B0();
                            eVar2.showDialog(w19Var10);
                            break;
                        case 12:
                            w19 w19Var11 = new w19(eVar2, 7, false);
                            w19Var11.B0();
                            eVar2.showDialog(w19Var11);
                            break;
                        case 13:
                            w19 w19Var12 = new w19(eVar2, 10, false);
                            w19Var12.B0();
                            eVar2.showDialog(w19Var12);
                            break;
                        case 14:
                            w19 w19Var13 = new w19(eVar2, 12, false);
                            w19Var13.B0();
                            eVar2.showDialog(w19Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new ql6());
                            break;
                        case 16:
                            ql6 ql6Var = new ql6();
                            eVar2.presentFragment(ql6Var);
                            ql6Var.i0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new gu(0));
                            break;
                        case 18:
                            ql6 ql6Var2 = new ql6();
                            eVar2.presentFragment(ql6Var2);
                            ql6Var2.j0(3);
                            ql6Var2.i0(1);
                            break;
                        case 19:
                            ql6 ql6Var3 = new ql6();
                            eVar2.presentFragment(ql6Var3);
                            ql6Var3.j0(3);
                            ql6Var3.i0(2);
                            break;
                        case 20:
                            ql6 ql6Var4 = new ql6();
                            eVar2.presentFragment(ql6Var4);
                            ql6Var4.i0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            ql6 ql6Var5 = new ql6();
                            eVar2.presentFragment(ql6Var5);
                            ql6Var5.j0(28700);
                            ql6Var5.i0(16388);
                            break;
                        case 23:
                            ql6 ql6Var6 = new ql6();
                            eVar2.presentFragment(ql6Var6);
                            ql6Var6.j0(28700);
                            ql6Var6.i0(8200);
                            break;
                        case 24:
                            ql6 ql6Var7 = new ql6();
                            eVar2.presentFragment(ql6Var7);
                            ql6Var7.j0(28700);
                            ql6Var7.i0(4112);
                            break;
                        case 25:
                            ql6 ql6Var8 = new ql6();
                            eVar2.presentFragment(ql6Var8);
                            ql6Var8.i0(360928);
                            break;
                        case 26:
                            ql6 ql6Var9 = new ql6();
                            eVar2.presentFragment(ql6Var9);
                            ql6Var9.j0(360928);
                            ql6Var9.i0(32);
                            break;
                        case 27:
                            ql6 ql6Var10 = new ql6();
                            eVar2.presentFragment(ql6Var10);
                            ql6Var10.j0(360928);
                            ql6Var10.i0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new gu(1));
                            break;
                        default:
                            ql6 ql6Var11 = new ql6();
                            eVar2.presentFragment(ql6Var11);
                            ql6Var11.j0(360928);
                            ql6Var11.i0(128);
                            break;
                    }
                }
            });
        } else {
            l99Var14 = null;
        }
        if (F(currentAccount, 4)) {
            final byte b92 = 7;
            l99Var15 = new l99(807, qo6.L0(2131746549), qo6.L0(2131743680), R.drawable.msg_settings_premium, new Runnable() { // from class: g99
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b92;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            w19 w19Var = new w19(eVar2, 0, false);
                            w19Var.B0();
                            eVar2.showDialog(w19Var);
                            break;
                        case 1:
                            w19 w19Var2 = new w19(eVar2, 11, false);
                            w19Var2.B0();
                            eVar2.showDialog(w19Var2);
                            break;
                        case 2:
                            w19 w19Var3 = new w19(eVar2, 1, false);
                            w19Var3.B0();
                            eVar2.showDialog(w19Var3);
                            break;
                        case 3:
                            w19 w19Var4 = new w19(eVar2, 2, false);
                            w19Var4.B0();
                            eVar2.showDialog(w19Var4);
                            break;
                        case 4:
                            w19 w19Var5 = new w19(eVar2, 8, false);
                            w19Var5.B0();
                            eVar2.showDialog(w19Var5);
                            break;
                        case 5:
                            w19 w19Var6 = new w19(eVar2, 3, false);
                            w19Var6.B0();
                            eVar2.showDialog(w19Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            w19 w19Var7 = new w19(eVar2, 4, false);
                            w19Var7.B0();
                            eVar2.showDialog(w19Var7);
                            break;
                        case 8:
                            w19 w19Var8 = new w19(eVar2, 5, false);
                            w19Var8.B0();
                            eVar2.showDialog(w19Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            w19 w19Var9 = new w19(eVar2, 9, false);
                            w19Var9.B0();
                            eVar2.showDialog(w19Var9);
                            break;
                        case 11:
                            w19 w19Var10 = new w19(eVar2, 6, false);
                            w19Var10.B0();
                            eVar2.showDialog(w19Var10);
                            break;
                        case 12:
                            w19 w19Var11 = new w19(eVar2, 7, false);
                            w19Var11.B0();
                            eVar2.showDialog(w19Var11);
                            break;
                        case 13:
                            w19 w19Var12 = new w19(eVar2, 10, false);
                            w19Var12.B0();
                            eVar2.showDialog(w19Var12);
                            break;
                        case 14:
                            w19 w19Var13 = new w19(eVar2, 12, false);
                            w19Var13.B0();
                            eVar2.showDialog(w19Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new ql6());
                            break;
                        case 16:
                            ql6 ql6Var = new ql6();
                            eVar2.presentFragment(ql6Var);
                            ql6Var.i0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new gu(0));
                            break;
                        case 18:
                            ql6 ql6Var2 = new ql6();
                            eVar2.presentFragment(ql6Var2);
                            ql6Var2.j0(3);
                            ql6Var2.i0(1);
                            break;
                        case 19:
                            ql6 ql6Var3 = new ql6();
                            eVar2.presentFragment(ql6Var3);
                            ql6Var3.j0(3);
                            ql6Var3.i0(2);
                            break;
                        case 20:
                            ql6 ql6Var4 = new ql6();
                            eVar2.presentFragment(ql6Var4);
                            ql6Var4.i0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            ql6 ql6Var5 = new ql6();
                            eVar2.presentFragment(ql6Var5);
                            ql6Var5.j0(28700);
                            ql6Var5.i0(16388);
                            break;
                        case 23:
                            ql6 ql6Var6 = new ql6();
                            eVar2.presentFragment(ql6Var6);
                            ql6Var6.j0(28700);
                            ql6Var6.i0(8200);
                            break;
                        case 24:
                            ql6 ql6Var7 = new ql6();
                            eVar2.presentFragment(ql6Var7);
                            ql6Var7.j0(28700);
                            ql6Var7.i0(4112);
                            break;
                        case 25:
                            ql6 ql6Var8 = new ql6();
                            eVar2.presentFragment(ql6Var8);
                            ql6Var8.i0(360928);
                            break;
                        case 26:
                            ql6 ql6Var9 = new ql6();
                            eVar2.presentFragment(ql6Var9);
                            ql6Var9.j0(360928);
                            ql6Var9.i0(32);
                            break;
                        case 27:
                            ql6 ql6Var10 = new ql6();
                            eVar2.presentFragment(ql6Var10);
                            ql6Var10.j0(360928);
                            ql6Var10.i0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new gu(1));
                            break;
                        default:
                            ql6 ql6Var11 = new ql6();
                            eVar2.presentFragment(ql6Var11);
                            ql6Var11.j0(360928);
                            ql6Var11.i0(128);
                            break;
                    }
                }
            });
        } else {
            l99Var15 = null;
        }
        if (F(currentAccount, 5)) {
            final byte b93 = 8;
            l99Var16 = new l99(808, qo6.L0(2131746542), qo6.L0(2131743680), R.drawable.msg_settings_premium, new Runnable() { // from class: g99
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b93;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            w19 w19Var = new w19(eVar2, 0, false);
                            w19Var.B0();
                            eVar2.showDialog(w19Var);
                            break;
                        case 1:
                            w19 w19Var2 = new w19(eVar2, 11, false);
                            w19Var2.B0();
                            eVar2.showDialog(w19Var2);
                            break;
                        case 2:
                            w19 w19Var3 = new w19(eVar2, 1, false);
                            w19Var3.B0();
                            eVar2.showDialog(w19Var3);
                            break;
                        case 3:
                            w19 w19Var4 = new w19(eVar2, 2, false);
                            w19Var4.B0();
                            eVar2.showDialog(w19Var4);
                            break;
                        case 4:
                            w19 w19Var5 = new w19(eVar2, 8, false);
                            w19Var5.B0();
                            eVar2.showDialog(w19Var5);
                            break;
                        case 5:
                            w19 w19Var6 = new w19(eVar2, 3, false);
                            w19Var6.B0();
                            eVar2.showDialog(w19Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            w19 w19Var7 = new w19(eVar2, 4, false);
                            w19Var7.B0();
                            eVar2.showDialog(w19Var7);
                            break;
                        case 8:
                            w19 w19Var8 = new w19(eVar2, 5, false);
                            w19Var8.B0();
                            eVar2.showDialog(w19Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            w19 w19Var9 = new w19(eVar2, 9, false);
                            w19Var9.B0();
                            eVar2.showDialog(w19Var9);
                            break;
                        case 11:
                            w19 w19Var10 = new w19(eVar2, 6, false);
                            w19Var10.B0();
                            eVar2.showDialog(w19Var10);
                            break;
                        case 12:
                            w19 w19Var11 = new w19(eVar2, 7, false);
                            w19Var11.B0();
                            eVar2.showDialog(w19Var11);
                            break;
                        case 13:
                            w19 w19Var12 = new w19(eVar2, 10, false);
                            w19Var12.B0();
                            eVar2.showDialog(w19Var12);
                            break;
                        case 14:
                            w19 w19Var13 = new w19(eVar2, 12, false);
                            w19Var13.B0();
                            eVar2.showDialog(w19Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new ql6());
                            break;
                        case 16:
                            ql6 ql6Var = new ql6();
                            eVar2.presentFragment(ql6Var);
                            ql6Var.i0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new gu(0));
                            break;
                        case 18:
                            ql6 ql6Var2 = new ql6();
                            eVar2.presentFragment(ql6Var2);
                            ql6Var2.j0(3);
                            ql6Var2.i0(1);
                            break;
                        case 19:
                            ql6 ql6Var3 = new ql6();
                            eVar2.presentFragment(ql6Var3);
                            ql6Var3.j0(3);
                            ql6Var3.i0(2);
                            break;
                        case 20:
                            ql6 ql6Var4 = new ql6();
                            eVar2.presentFragment(ql6Var4);
                            ql6Var4.i0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            ql6 ql6Var5 = new ql6();
                            eVar2.presentFragment(ql6Var5);
                            ql6Var5.j0(28700);
                            ql6Var5.i0(16388);
                            break;
                        case 23:
                            ql6 ql6Var6 = new ql6();
                            eVar2.presentFragment(ql6Var6);
                            ql6Var6.j0(28700);
                            ql6Var6.i0(8200);
                            break;
                        case 24:
                            ql6 ql6Var7 = new ql6();
                            eVar2.presentFragment(ql6Var7);
                            ql6Var7.j0(28700);
                            ql6Var7.i0(4112);
                            break;
                        case 25:
                            ql6 ql6Var8 = new ql6();
                            eVar2.presentFragment(ql6Var8);
                            ql6Var8.i0(360928);
                            break;
                        case 26:
                            ql6 ql6Var9 = new ql6();
                            eVar2.presentFragment(ql6Var9);
                            ql6Var9.j0(360928);
                            ql6Var9.i0(32);
                            break;
                        case 27:
                            ql6 ql6Var10 = new ql6();
                            eVar2.presentFragment(ql6Var10);
                            ql6Var10.j0(360928);
                            ql6Var10.i0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new gu(1));
                            break;
                        default:
                            ql6 ql6Var11 = new ql6();
                            eVar2.presentFragment(ql6Var11);
                            ql6Var11.j0(360928);
                            ql6Var11.i0(128);
                            break;
                    }
                }
            });
        } else {
            l99Var16 = null;
        }
        if (F(currentAccount, 9)) {
            final byte b94 = 10;
            l99Var17 = new l99(809, qo6.L0(2131746591), qo6.L0(2131743680), R.drawable.msg_settings_premium, new Runnable() { // from class: g99
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b94;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            w19 w19Var = new w19(eVar2, 0, false);
                            w19Var.B0();
                            eVar2.showDialog(w19Var);
                            break;
                        case 1:
                            w19 w19Var2 = new w19(eVar2, 11, false);
                            w19Var2.B0();
                            eVar2.showDialog(w19Var2);
                            break;
                        case 2:
                            w19 w19Var3 = new w19(eVar2, 1, false);
                            w19Var3.B0();
                            eVar2.showDialog(w19Var3);
                            break;
                        case 3:
                            w19 w19Var4 = new w19(eVar2, 2, false);
                            w19Var4.B0();
                            eVar2.showDialog(w19Var4);
                            break;
                        case 4:
                            w19 w19Var5 = new w19(eVar2, 8, false);
                            w19Var5.B0();
                            eVar2.showDialog(w19Var5);
                            break;
                        case 5:
                            w19 w19Var6 = new w19(eVar2, 3, false);
                            w19Var6.B0();
                            eVar2.showDialog(w19Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            w19 w19Var7 = new w19(eVar2, 4, false);
                            w19Var7.B0();
                            eVar2.showDialog(w19Var7);
                            break;
                        case 8:
                            w19 w19Var8 = new w19(eVar2, 5, false);
                            w19Var8.B0();
                            eVar2.showDialog(w19Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            w19 w19Var9 = new w19(eVar2, 9, false);
                            w19Var9.B0();
                            eVar2.showDialog(w19Var9);
                            break;
                        case 11:
                            w19 w19Var10 = new w19(eVar2, 6, false);
                            w19Var10.B0();
                            eVar2.showDialog(w19Var10);
                            break;
                        case 12:
                            w19 w19Var11 = new w19(eVar2, 7, false);
                            w19Var11.B0();
                            eVar2.showDialog(w19Var11);
                            break;
                        case 13:
                            w19 w19Var12 = new w19(eVar2, 10, false);
                            w19Var12.B0();
                            eVar2.showDialog(w19Var12);
                            break;
                        case 14:
                            w19 w19Var13 = new w19(eVar2, 12, false);
                            w19Var13.B0();
                            eVar2.showDialog(w19Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new ql6());
                            break;
                        case 16:
                            ql6 ql6Var = new ql6();
                            eVar2.presentFragment(ql6Var);
                            ql6Var.i0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new gu(0));
                            break;
                        case 18:
                            ql6 ql6Var2 = new ql6();
                            eVar2.presentFragment(ql6Var2);
                            ql6Var2.j0(3);
                            ql6Var2.i0(1);
                            break;
                        case 19:
                            ql6 ql6Var3 = new ql6();
                            eVar2.presentFragment(ql6Var3);
                            ql6Var3.j0(3);
                            ql6Var3.i0(2);
                            break;
                        case 20:
                            ql6 ql6Var4 = new ql6();
                            eVar2.presentFragment(ql6Var4);
                            ql6Var4.i0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            ql6 ql6Var5 = new ql6();
                            eVar2.presentFragment(ql6Var5);
                            ql6Var5.j0(28700);
                            ql6Var5.i0(16388);
                            break;
                        case 23:
                            ql6 ql6Var6 = new ql6();
                            eVar2.presentFragment(ql6Var6);
                            ql6Var6.j0(28700);
                            ql6Var6.i0(8200);
                            break;
                        case 24:
                            ql6 ql6Var7 = new ql6();
                            eVar2.presentFragment(ql6Var7);
                            ql6Var7.j0(28700);
                            ql6Var7.i0(4112);
                            break;
                        case 25:
                            ql6 ql6Var8 = new ql6();
                            eVar2.presentFragment(ql6Var8);
                            ql6Var8.i0(360928);
                            break;
                        case 26:
                            ql6 ql6Var9 = new ql6();
                            eVar2.presentFragment(ql6Var9);
                            ql6Var9.j0(360928);
                            ql6Var9.i0(32);
                            break;
                        case 27:
                            ql6 ql6Var10 = new ql6();
                            eVar2.presentFragment(ql6Var10);
                            ql6Var10.j0(360928);
                            ql6Var10.i0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new gu(1));
                            break;
                        default:
                            ql6 ql6Var11 = new ql6();
                            eVar2.presentFragment(ql6Var11);
                            ql6Var11.j0(360928);
                            ql6Var11.i0(128);
                            break;
                    }
                }
            });
        } else {
            l99Var17 = null;
        }
        if (F(currentAccount, 6)) {
            final byte b95 = 11;
            l99Var18 = new l99(810, qo6.L0(2131746553), qo6.L0(2131743680), R.drawable.msg_settings_premium, new Runnable() { // from class: g99
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b95;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            w19 w19Var = new w19(eVar2, 0, false);
                            w19Var.B0();
                            eVar2.showDialog(w19Var);
                            break;
                        case 1:
                            w19 w19Var2 = new w19(eVar2, 11, false);
                            w19Var2.B0();
                            eVar2.showDialog(w19Var2);
                            break;
                        case 2:
                            w19 w19Var3 = new w19(eVar2, 1, false);
                            w19Var3.B0();
                            eVar2.showDialog(w19Var3);
                            break;
                        case 3:
                            w19 w19Var4 = new w19(eVar2, 2, false);
                            w19Var4.B0();
                            eVar2.showDialog(w19Var4);
                            break;
                        case 4:
                            w19 w19Var5 = new w19(eVar2, 8, false);
                            w19Var5.B0();
                            eVar2.showDialog(w19Var5);
                            break;
                        case 5:
                            w19 w19Var6 = new w19(eVar2, 3, false);
                            w19Var6.B0();
                            eVar2.showDialog(w19Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            w19 w19Var7 = new w19(eVar2, 4, false);
                            w19Var7.B0();
                            eVar2.showDialog(w19Var7);
                            break;
                        case 8:
                            w19 w19Var8 = new w19(eVar2, 5, false);
                            w19Var8.B0();
                            eVar2.showDialog(w19Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            w19 w19Var9 = new w19(eVar2, 9, false);
                            w19Var9.B0();
                            eVar2.showDialog(w19Var9);
                            break;
                        case 11:
                            w19 w19Var10 = new w19(eVar2, 6, false);
                            w19Var10.B0();
                            eVar2.showDialog(w19Var10);
                            break;
                        case 12:
                            w19 w19Var11 = new w19(eVar2, 7, false);
                            w19Var11.B0();
                            eVar2.showDialog(w19Var11);
                            break;
                        case 13:
                            w19 w19Var12 = new w19(eVar2, 10, false);
                            w19Var12.B0();
                            eVar2.showDialog(w19Var12);
                            break;
                        case 14:
                            w19 w19Var13 = new w19(eVar2, 12, false);
                            w19Var13.B0();
                            eVar2.showDialog(w19Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new ql6());
                            break;
                        case 16:
                            ql6 ql6Var = new ql6();
                            eVar2.presentFragment(ql6Var);
                            ql6Var.i0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new gu(0));
                            break;
                        case 18:
                            ql6 ql6Var2 = new ql6();
                            eVar2.presentFragment(ql6Var2);
                            ql6Var2.j0(3);
                            ql6Var2.i0(1);
                            break;
                        case 19:
                            ql6 ql6Var3 = new ql6();
                            eVar2.presentFragment(ql6Var3);
                            ql6Var3.j0(3);
                            ql6Var3.i0(2);
                            break;
                        case 20:
                            ql6 ql6Var4 = new ql6();
                            eVar2.presentFragment(ql6Var4);
                            ql6Var4.i0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            ql6 ql6Var5 = new ql6();
                            eVar2.presentFragment(ql6Var5);
                            ql6Var5.j0(28700);
                            ql6Var5.i0(16388);
                            break;
                        case 23:
                            ql6 ql6Var6 = new ql6();
                            eVar2.presentFragment(ql6Var6);
                            ql6Var6.j0(28700);
                            ql6Var6.i0(8200);
                            break;
                        case 24:
                            ql6 ql6Var7 = new ql6();
                            eVar2.presentFragment(ql6Var7);
                            ql6Var7.j0(28700);
                            ql6Var7.i0(4112);
                            break;
                        case 25:
                            ql6 ql6Var8 = new ql6();
                            eVar2.presentFragment(ql6Var8);
                            ql6Var8.i0(360928);
                            break;
                        case 26:
                            ql6 ql6Var9 = new ql6();
                            eVar2.presentFragment(ql6Var9);
                            ql6Var9.j0(360928);
                            ql6Var9.i0(32);
                            break;
                        case 27:
                            ql6 ql6Var10 = new ql6();
                            eVar2.presentFragment(ql6Var10);
                            ql6Var10.j0(360928);
                            ql6Var10.i0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new gu(1));
                            break;
                        default:
                            ql6 ql6Var11 = new ql6();
                            eVar2.presentFragment(ql6Var11);
                            ql6Var11.j0(360928);
                            ql6Var11.i0(128);
                            break;
                    }
                }
            });
        } else {
            l99Var18 = null;
        }
        if (F(currentAccount, 7)) {
            final byte b96 = 12;
            l99Var19 = new l99(811, qo6.L0(2131746588), qo6.L0(2131743680), R.drawable.msg_settings_premium, new Runnable() { // from class: g99
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b96;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            w19 w19Var = new w19(eVar2, 0, false);
                            w19Var.B0();
                            eVar2.showDialog(w19Var);
                            break;
                        case 1:
                            w19 w19Var2 = new w19(eVar2, 11, false);
                            w19Var2.B0();
                            eVar2.showDialog(w19Var2);
                            break;
                        case 2:
                            w19 w19Var3 = new w19(eVar2, 1, false);
                            w19Var3.B0();
                            eVar2.showDialog(w19Var3);
                            break;
                        case 3:
                            w19 w19Var4 = new w19(eVar2, 2, false);
                            w19Var4.B0();
                            eVar2.showDialog(w19Var4);
                            break;
                        case 4:
                            w19 w19Var5 = new w19(eVar2, 8, false);
                            w19Var5.B0();
                            eVar2.showDialog(w19Var5);
                            break;
                        case 5:
                            w19 w19Var6 = new w19(eVar2, 3, false);
                            w19Var6.B0();
                            eVar2.showDialog(w19Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            w19 w19Var7 = new w19(eVar2, 4, false);
                            w19Var7.B0();
                            eVar2.showDialog(w19Var7);
                            break;
                        case 8:
                            w19 w19Var8 = new w19(eVar2, 5, false);
                            w19Var8.B0();
                            eVar2.showDialog(w19Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            w19 w19Var9 = new w19(eVar2, 9, false);
                            w19Var9.B0();
                            eVar2.showDialog(w19Var9);
                            break;
                        case 11:
                            w19 w19Var10 = new w19(eVar2, 6, false);
                            w19Var10.B0();
                            eVar2.showDialog(w19Var10);
                            break;
                        case 12:
                            w19 w19Var11 = new w19(eVar2, 7, false);
                            w19Var11.B0();
                            eVar2.showDialog(w19Var11);
                            break;
                        case 13:
                            w19 w19Var12 = new w19(eVar2, 10, false);
                            w19Var12.B0();
                            eVar2.showDialog(w19Var12);
                            break;
                        case 14:
                            w19 w19Var13 = new w19(eVar2, 12, false);
                            w19Var13.B0();
                            eVar2.showDialog(w19Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new ql6());
                            break;
                        case 16:
                            ql6 ql6Var = new ql6();
                            eVar2.presentFragment(ql6Var);
                            ql6Var.i0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new gu(0));
                            break;
                        case 18:
                            ql6 ql6Var2 = new ql6();
                            eVar2.presentFragment(ql6Var2);
                            ql6Var2.j0(3);
                            ql6Var2.i0(1);
                            break;
                        case 19:
                            ql6 ql6Var3 = new ql6();
                            eVar2.presentFragment(ql6Var3);
                            ql6Var3.j0(3);
                            ql6Var3.i0(2);
                            break;
                        case 20:
                            ql6 ql6Var4 = new ql6();
                            eVar2.presentFragment(ql6Var4);
                            ql6Var4.i0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            ql6 ql6Var5 = new ql6();
                            eVar2.presentFragment(ql6Var5);
                            ql6Var5.j0(28700);
                            ql6Var5.i0(16388);
                            break;
                        case 23:
                            ql6 ql6Var6 = new ql6();
                            eVar2.presentFragment(ql6Var6);
                            ql6Var6.j0(28700);
                            ql6Var6.i0(8200);
                            break;
                        case 24:
                            ql6 ql6Var7 = new ql6();
                            eVar2.presentFragment(ql6Var7);
                            ql6Var7.j0(28700);
                            ql6Var7.i0(4112);
                            break;
                        case 25:
                            ql6 ql6Var8 = new ql6();
                            eVar2.presentFragment(ql6Var8);
                            ql6Var8.i0(360928);
                            break;
                        case 26:
                            ql6 ql6Var9 = new ql6();
                            eVar2.presentFragment(ql6Var9);
                            ql6Var9.j0(360928);
                            ql6Var9.i0(32);
                            break;
                        case 27:
                            ql6 ql6Var10 = new ql6();
                            eVar2.presentFragment(ql6Var10);
                            ql6Var10.j0(360928);
                            ql6Var10.i0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new gu(1));
                            break;
                        default:
                            ql6 ql6Var11 = new ql6();
                            eVar2.presentFragment(ql6Var11);
                            ql6Var11.j0(360928);
                            ql6Var11.i0(128);
                            break;
                    }
                }
            });
        } else {
            l99Var19 = null;
        }
        if (F(currentAccount, 10)) {
            final byte b97 = 13;
            l99Var20 = new l99(812, qo6.L0(2131746586), qo6.L0(2131743680), R.drawable.msg_settings_premium, new Runnable() { // from class: g99
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b97;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            w19 w19Var = new w19(eVar2, 0, false);
                            w19Var.B0();
                            eVar2.showDialog(w19Var);
                            break;
                        case 1:
                            w19 w19Var2 = new w19(eVar2, 11, false);
                            w19Var2.B0();
                            eVar2.showDialog(w19Var2);
                            break;
                        case 2:
                            w19 w19Var3 = new w19(eVar2, 1, false);
                            w19Var3.B0();
                            eVar2.showDialog(w19Var3);
                            break;
                        case 3:
                            w19 w19Var4 = new w19(eVar2, 2, false);
                            w19Var4.B0();
                            eVar2.showDialog(w19Var4);
                            break;
                        case 4:
                            w19 w19Var5 = new w19(eVar2, 8, false);
                            w19Var5.B0();
                            eVar2.showDialog(w19Var5);
                            break;
                        case 5:
                            w19 w19Var6 = new w19(eVar2, 3, false);
                            w19Var6.B0();
                            eVar2.showDialog(w19Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            w19 w19Var7 = new w19(eVar2, 4, false);
                            w19Var7.B0();
                            eVar2.showDialog(w19Var7);
                            break;
                        case 8:
                            w19 w19Var8 = new w19(eVar2, 5, false);
                            w19Var8.B0();
                            eVar2.showDialog(w19Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            w19 w19Var9 = new w19(eVar2, 9, false);
                            w19Var9.B0();
                            eVar2.showDialog(w19Var9);
                            break;
                        case 11:
                            w19 w19Var10 = new w19(eVar2, 6, false);
                            w19Var10.B0();
                            eVar2.showDialog(w19Var10);
                            break;
                        case 12:
                            w19 w19Var11 = new w19(eVar2, 7, false);
                            w19Var11.B0();
                            eVar2.showDialog(w19Var11);
                            break;
                        case 13:
                            w19 w19Var12 = new w19(eVar2, 10, false);
                            w19Var12.B0();
                            eVar2.showDialog(w19Var12);
                            break;
                        case 14:
                            w19 w19Var13 = new w19(eVar2, 12, false);
                            w19Var13.B0();
                            eVar2.showDialog(w19Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new ql6());
                            break;
                        case 16:
                            ql6 ql6Var = new ql6();
                            eVar2.presentFragment(ql6Var);
                            ql6Var.i0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new gu(0));
                            break;
                        case 18:
                            ql6 ql6Var2 = new ql6();
                            eVar2.presentFragment(ql6Var2);
                            ql6Var2.j0(3);
                            ql6Var2.i0(1);
                            break;
                        case 19:
                            ql6 ql6Var3 = new ql6();
                            eVar2.presentFragment(ql6Var3);
                            ql6Var3.j0(3);
                            ql6Var3.i0(2);
                            break;
                        case 20:
                            ql6 ql6Var4 = new ql6();
                            eVar2.presentFragment(ql6Var4);
                            ql6Var4.i0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            ql6 ql6Var5 = new ql6();
                            eVar2.presentFragment(ql6Var5);
                            ql6Var5.j0(28700);
                            ql6Var5.i0(16388);
                            break;
                        case 23:
                            ql6 ql6Var6 = new ql6();
                            eVar2.presentFragment(ql6Var6);
                            ql6Var6.j0(28700);
                            ql6Var6.i0(8200);
                            break;
                        case 24:
                            ql6 ql6Var7 = new ql6();
                            eVar2.presentFragment(ql6Var7);
                            ql6Var7.j0(28700);
                            ql6Var7.i0(4112);
                            break;
                        case 25:
                            ql6 ql6Var8 = new ql6();
                            eVar2.presentFragment(ql6Var8);
                            ql6Var8.i0(360928);
                            break;
                        case 26:
                            ql6 ql6Var9 = new ql6();
                            eVar2.presentFragment(ql6Var9);
                            ql6Var9.j0(360928);
                            ql6Var9.i0(32);
                            break;
                        case 27:
                            ql6 ql6Var10 = new ql6();
                            eVar2.presentFragment(ql6Var10);
                            ql6Var10.j0(360928);
                            ql6Var10.i0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new gu(1));
                            break;
                        default:
                            ql6 ql6Var11 = new ql6();
                            eVar2.presentFragment(ql6Var11);
                            ql6Var11.j0(360928);
                            ql6Var11.i0(128);
                            break;
                    }
                }
            });
        } else {
            l99Var20 = null;
        }
        if (F(currentAccount, 12)) {
            final byte b98 = 14;
            l99Var21 = new l99(813, qo6.L0(2131746570), qo6.L0(2131743680), R.drawable.msg_settings_premium, new Runnable() { // from class: g99
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b98;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            w19 w19Var = new w19(eVar2, 0, false);
                            w19Var.B0();
                            eVar2.showDialog(w19Var);
                            break;
                        case 1:
                            w19 w19Var2 = new w19(eVar2, 11, false);
                            w19Var2.B0();
                            eVar2.showDialog(w19Var2);
                            break;
                        case 2:
                            w19 w19Var3 = new w19(eVar2, 1, false);
                            w19Var3.B0();
                            eVar2.showDialog(w19Var3);
                            break;
                        case 3:
                            w19 w19Var4 = new w19(eVar2, 2, false);
                            w19Var4.B0();
                            eVar2.showDialog(w19Var4);
                            break;
                        case 4:
                            w19 w19Var5 = new w19(eVar2, 8, false);
                            w19Var5.B0();
                            eVar2.showDialog(w19Var5);
                            break;
                        case 5:
                            w19 w19Var6 = new w19(eVar2, 3, false);
                            w19Var6.B0();
                            eVar2.showDialog(w19Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            w19 w19Var7 = new w19(eVar2, 4, false);
                            w19Var7.B0();
                            eVar2.showDialog(w19Var7);
                            break;
                        case 8:
                            w19 w19Var8 = new w19(eVar2, 5, false);
                            w19Var8.B0();
                            eVar2.showDialog(w19Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            w19 w19Var9 = new w19(eVar2, 9, false);
                            w19Var9.B0();
                            eVar2.showDialog(w19Var9);
                            break;
                        case 11:
                            w19 w19Var10 = new w19(eVar2, 6, false);
                            w19Var10.B0();
                            eVar2.showDialog(w19Var10);
                            break;
                        case 12:
                            w19 w19Var11 = new w19(eVar2, 7, false);
                            w19Var11.B0();
                            eVar2.showDialog(w19Var11);
                            break;
                        case 13:
                            w19 w19Var12 = new w19(eVar2, 10, false);
                            w19Var12.B0();
                            eVar2.showDialog(w19Var12);
                            break;
                        case 14:
                            w19 w19Var13 = new w19(eVar2, 12, false);
                            w19Var13.B0();
                            eVar2.showDialog(w19Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new ql6());
                            break;
                        case 16:
                            ql6 ql6Var = new ql6();
                            eVar2.presentFragment(ql6Var);
                            ql6Var.i0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new gu(0));
                            break;
                        case 18:
                            ql6 ql6Var2 = new ql6();
                            eVar2.presentFragment(ql6Var2);
                            ql6Var2.j0(3);
                            ql6Var2.i0(1);
                            break;
                        case 19:
                            ql6 ql6Var3 = new ql6();
                            eVar2.presentFragment(ql6Var3);
                            ql6Var3.j0(3);
                            ql6Var3.i0(2);
                            break;
                        case 20:
                            ql6 ql6Var4 = new ql6();
                            eVar2.presentFragment(ql6Var4);
                            ql6Var4.i0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            ql6 ql6Var5 = new ql6();
                            eVar2.presentFragment(ql6Var5);
                            ql6Var5.j0(28700);
                            ql6Var5.i0(16388);
                            break;
                        case 23:
                            ql6 ql6Var6 = new ql6();
                            eVar2.presentFragment(ql6Var6);
                            ql6Var6.j0(28700);
                            ql6Var6.i0(8200);
                            break;
                        case 24:
                            ql6 ql6Var7 = new ql6();
                            eVar2.presentFragment(ql6Var7);
                            ql6Var7.j0(28700);
                            ql6Var7.i0(4112);
                            break;
                        case 25:
                            ql6 ql6Var8 = new ql6();
                            eVar2.presentFragment(ql6Var8);
                            ql6Var8.i0(360928);
                            break;
                        case 26:
                            ql6 ql6Var9 = new ql6();
                            eVar2.presentFragment(ql6Var9);
                            ql6Var9.j0(360928);
                            ql6Var9.i0(32);
                            break;
                        case 27:
                            ql6 ql6Var10 = new ql6();
                            eVar2.presentFragment(ql6Var10);
                            ql6Var10.j0(360928);
                            ql6Var10.i0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new gu(1));
                            break;
                        default:
                            ql6 ql6Var11 = new ql6();
                            eVar2.presentFragment(ql6Var11);
                            ql6Var11.j0(360928);
                            ql6Var11.i0(128);
                            break;
                    }
                }
            });
        } else {
            l99Var21 = null;
        }
        final byte b99 = 15;
        l99 l99Var134 = new l99(900, qo6.L0(2131746632), null, R.drawable.msg2_battery, new Runnable() { // from class: g99
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b99;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        w19 w19Var = new w19(eVar2, 0, false);
                        w19Var.B0();
                        eVar2.showDialog(w19Var);
                        break;
                    case 1:
                        w19 w19Var2 = new w19(eVar2, 11, false);
                        w19Var2.B0();
                        eVar2.showDialog(w19Var2);
                        break;
                    case 2:
                        w19 w19Var3 = new w19(eVar2, 1, false);
                        w19Var3.B0();
                        eVar2.showDialog(w19Var3);
                        break;
                    case 3:
                        w19 w19Var4 = new w19(eVar2, 2, false);
                        w19Var4.B0();
                        eVar2.showDialog(w19Var4);
                        break;
                    case 4:
                        w19 w19Var5 = new w19(eVar2, 8, false);
                        w19Var5.B0();
                        eVar2.showDialog(w19Var5);
                        break;
                    case 5:
                        w19 w19Var6 = new w19(eVar2, 3, false);
                        w19Var6.B0();
                        eVar2.showDialog(w19Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        w19 w19Var7 = new w19(eVar2, 4, false);
                        w19Var7.B0();
                        eVar2.showDialog(w19Var7);
                        break;
                    case 8:
                        w19 w19Var8 = new w19(eVar2, 5, false);
                        w19Var8.B0();
                        eVar2.showDialog(w19Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        w19 w19Var9 = new w19(eVar2, 9, false);
                        w19Var9.B0();
                        eVar2.showDialog(w19Var9);
                        break;
                    case 11:
                        w19 w19Var10 = new w19(eVar2, 6, false);
                        w19Var10.B0();
                        eVar2.showDialog(w19Var10);
                        break;
                    case 12:
                        w19 w19Var11 = new w19(eVar2, 7, false);
                        w19Var11.B0();
                        eVar2.showDialog(w19Var11);
                        break;
                    case 13:
                        w19 w19Var12 = new w19(eVar2, 10, false);
                        w19Var12.B0();
                        eVar2.showDialog(w19Var12);
                        break;
                    case 14:
                        w19 w19Var13 = new w19(eVar2, 12, false);
                        w19Var13.B0();
                        eVar2.showDialog(w19Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new ql6());
                        break;
                    case 16:
                        ql6 ql6Var = new ql6();
                        eVar2.presentFragment(ql6Var);
                        ql6Var.i0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new gu(0));
                        break;
                    case 18:
                        ql6 ql6Var2 = new ql6();
                        eVar2.presentFragment(ql6Var2);
                        ql6Var2.j0(3);
                        ql6Var2.i0(1);
                        break;
                    case 19:
                        ql6 ql6Var3 = new ql6();
                        eVar2.presentFragment(ql6Var3);
                        ql6Var3.j0(3);
                        ql6Var3.i0(2);
                        break;
                    case 20:
                        ql6 ql6Var4 = new ql6();
                        eVar2.presentFragment(ql6Var4);
                        ql6Var4.i0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        ql6 ql6Var5 = new ql6();
                        eVar2.presentFragment(ql6Var5);
                        ql6Var5.j0(28700);
                        ql6Var5.i0(16388);
                        break;
                    case 23:
                        ql6 ql6Var6 = new ql6();
                        eVar2.presentFragment(ql6Var6);
                        ql6Var6.j0(28700);
                        ql6Var6.i0(8200);
                        break;
                    case 24:
                        ql6 ql6Var7 = new ql6();
                        eVar2.presentFragment(ql6Var7);
                        ql6Var7.j0(28700);
                        ql6Var7.i0(4112);
                        break;
                    case 25:
                        ql6 ql6Var8 = new ql6();
                        eVar2.presentFragment(ql6Var8);
                        ql6Var8.i0(360928);
                        break;
                    case 26:
                        ql6 ql6Var9 = new ql6();
                        eVar2.presentFragment(ql6Var9);
                        ql6Var9.j0(360928);
                        ql6Var9.i0(32);
                        break;
                    case 27:
                        ql6 ql6Var10 = new ql6();
                        eVar2.presentFragment(ql6Var10);
                        ql6Var10.j0(360928);
                        ql6Var10.i0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new gu(1));
                        break;
                    default:
                        ql6 ql6Var11 = new ql6();
                        eVar2.presentFragment(ql6Var11);
                        ql6Var11.j0(360928);
                        ql6Var11.i0(128);
                        break;
                }
            }
        });
        l99Var134.h = "tg://settings/power-saving";
        final byte b100 = 16;
        l99 l99Var135 = new l99(901, qo6.L0(2131748489), qo6.L0(2131746632), R.drawable.msg2_battery, new Runnable() { // from class: g99
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b100;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        w19 w19Var = new w19(eVar2, 0, false);
                        w19Var.B0();
                        eVar2.showDialog(w19Var);
                        break;
                    case 1:
                        w19 w19Var2 = new w19(eVar2, 11, false);
                        w19Var2.B0();
                        eVar2.showDialog(w19Var2);
                        break;
                    case 2:
                        w19 w19Var3 = new w19(eVar2, 1, false);
                        w19Var3.B0();
                        eVar2.showDialog(w19Var3);
                        break;
                    case 3:
                        w19 w19Var4 = new w19(eVar2, 2, false);
                        w19Var4.B0();
                        eVar2.showDialog(w19Var4);
                        break;
                    case 4:
                        w19 w19Var5 = new w19(eVar2, 8, false);
                        w19Var5.B0();
                        eVar2.showDialog(w19Var5);
                        break;
                    case 5:
                        w19 w19Var6 = new w19(eVar2, 3, false);
                        w19Var6.B0();
                        eVar2.showDialog(w19Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        w19 w19Var7 = new w19(eVar2, 4, false);
                        w19Var7.B0();
                        eVar2.showDialog(w19Var7);
                        break;
                    case 8:
                        w19 w19Var8 = new w19(eVar2, 5, false);
                        w19Var8.B0();
                        eVar2.showDialog(w19Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        w19 w19Var9 = new w19(eVar2, 9, false);
                        w19Var9.B0();
                        eVar2.showDialog(w19Var9);
                        break;
                    case 11:
                        w19 w19Var10 = new w19(eVar2, 6, false);
                        w19Var10.B0();
                        eVar2.showDialog(w19Var10);
                        break;
                    case 12:
                        w19 w19Var11 = new w19(eVar2, 7, false);
                        w19Var11.B0();
                        eVar2.showDialog(w19Var11);
                        break;
                    case 13:
                        w19 w19Var12 = new w19(eVar2, 10, false);
                        w19Var12.B0();
                        eVar2.showDialog(w19Var12);
                        break;
                    case 14:
                        w19 w19Var13 = new w19(eVar2, 12, false);
                        w19Var13.B0();
                        eVar2.showDialog(w19Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new ql6());
                        break;
                    case 16:
                        ql6 ql6Var = new ql6();
                        eVar2.presentFragment(ql6Var);
                        ql6Var.i0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new gu(0));
                        break;
                    case 18:
                        ql6 ql6Var2 = new ql6();
                        eVar2.presentFragment(ql6Var2);
                        ql6Var2.j0(3);
                        ql6Var2.i0(1);
                        break;
                    case 19:
                        ql6 ql6Var3 = new ql6();
                        eVar2.presentFragment(ql6Var3);
                        ql6Var3.j0(3);
                        ql6Var3.i0(2);
                        break;
                    case 20:
                        ql6 ql6Var4 = new ql6();
                        eVar2.presentFragment(ql6Var4);
                        ql6Var4.i0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        ql6 ql6Var5 = new ql6();
                        eVar2.presentFragment(ql6Var5);
                        ql6Var5.j0(28700);
                        ql6Var5.i0(16388);
                        break;
                    case 23:
                        ql6 ql6Var6 = new ql6();
                        eVar2.presentFragment(ql6Var6);
                        ql6Var6.j0(28700);
                        ql6Var6.i0(8200);
                        break;
                    case 24:
                        ql6 ql6Var7 = new ql6();
                        eVar2.presentFragment(ql6Var7);
                        ql6Var7.j0(28700);
                        ql6Var7.i0(4112);
                        break;
                    case 25:
                        ql6 ql6Var8 = new ql6();
                        eVar2.presentFragment(ql6Var8);
                        ql6Var8.i0(360928);
                        break;
                    case 26:
                        ql6 ql6Var9 = new ql6();
                        eVar2.presentFragment(ql6Var9);
                        ql6Var9.j0(360928);
                        ql6Var9.i0(32);
                        break;
                    case 27:
                        ql6 ql6Var10 = new ql6();
                        eVar2.presentFragment(ql6Var10);
                        ql6Var10.j0(360928);
                        ql6Var10.i0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new gu(1));
                        break;
                    default:
                        ql6 ql6Var11 = new ql6();
                        eVar2.presentFragment(ql6Var11);
                        ql6Var11.j0(360928);
                        ql6Var11.i0(128);
                        break;
                }
            }
        });
        l99Var135.h = "tg://settings/power-saving/stickers";
        final byte b101 = 18;
        l99 l99Var136 = new l99(902, qo6.L0(2131748501), null, qo6.L0(2131746632), qo6.L0(2131748489), R.drawable.msg2_battery, new Runnable() { // from class: g99
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b101;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        w19 w19Var = new w19(eVar2, 0, false);
                        w19Var.B0();
                        eVar2.showDialog(w19Var);
                        break;
                    case 1:
                        w19 w19Var2 = new w19(eVar2, 11, false);
                        w19Var2.B0();
                        eVar2.showDialog(w19Var2);
                        break;
                    case 2:
                        w19 w19Var3 = new w19(eVar2, 1, false);
                        w19Var3.B0();
                        eVar2.showDialog(w19Var3);
                        break;
                    case 3:
                        w19 w19Var4 = new w19(eVar2, 2, false);
                        w19Var4.B0();
                        eVar2.showDialog(w19Var4);
                        break;
                    case 4:
                        w19 w19Var5 = new w19(eVar2, 8, false);
                        w19Var5.B0();
                        eVar2.showDialog(w19Var5);
                        break;
                    case 5:
                        w19 w19Var6 = new w19(eVar2, 3, false);
                        w19Var6.B0();
                        eVar2.showDialog(w19Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        w19 w19Var7 = new w19(eVar2, 4, false);
                        w19Var7.B0();
                        eVar2.showDialog(w19Var7);
                        break;
                    case 8:
                        w19 w19Var8 = new w19(eVar2, 5, false);
                        w19Var8.B0();
                        eVar2.showDialog(w19Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        w19 w19Var9 = new w19(eVar2, 9, false);
                        w19Var9.B0();
                        eVar2.showDialog(w19Var9);
                        break;
                    case 11:
                        w19 w19Var10 = new w19(eVar2, 6, false);
                        w19Var10.B0();
                        eVar2.showDialog(w19Var10);
                        break;
                    case 12:
                        w19 w19Var11 = new w19(eVar2, 7, false);
                        w19Var11.B0();
                        eVar2.showDialog(w19Var11);
                        break;
                    case 13:
                        w19 w19Var12 = new w19(eVar2, 10, false);
                        w19Var12.B0();
                        eVar2.showDialog(w19Var12);
                        break;
                    case 14:
                        w19 w19Var13 = new w19(eVar2, 12, false);
                        w19Var13.B0();
                        eVar2.showDialog(w19Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new ql6());
                        break;
                    case 16:
                        ql6 ql6Var = new ql6();
                        eVar2.presentFragment(ql6Var);
                        ql6Var.i0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new gu(0));
                        break;
                    case 18:
                        ql6 ql6Var2 = new ql6();
                        eVar2.presentFragment(ql6Var2);
                        ql6Var2.j0(3);
                        ql6Var2.i0(1);
                        break;
                    case 19:
                        ql6 ql6Var3 = new ql6();
                        eVar2.presentFragment(ql6Var3);
                        ql6Var3.j0(3);
                        ql6Var3.i0(2);
                        break;
                    case 20:
                        ql6 ql6Var4 = new ql6();
                        eVar2.presentFragment(ql6Var4);
                        ql6Var4.i0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        ql6 ql6Var5 = new ql6();
                        eVar2.presentFragment(ql6Var5);
                        ql6Var5.j0(28700);
                        ql6Var5.i0(16388);
                        break;
                    case 23:
                        ql6 ql6Var6 = new ql6();
                        eVar2.presentFragment(ql6Var6);
                        ql6Var6.j0(28700);
                        ql6Var6.i0(8200);
                        break;
                    case 24:
                        ql6 ql6Var7 = new ql6();
                        eVar2.presentFragment(ql6Var7);
                        ql6Var7.j0(28700);
                        ql6Var7.i0(4112);
                        break;
                    case 25:
                        ql6 ql6Var8 = new ql6();
                        eVar2.presentFragment(ql6Var8);
                        ql6Var8.i0(360928);
                        break;
                    case 26:
                        ql6 ql6Var9 = new ql6();
                        eVar2.presentFragment(ql6Var9);
                        ql6Var9.j0(360928);
                        ql6Var9.i0(32);
                        break;
                    case 27:
                        ql6 ql6Var10 = new ql6();
                        eVar2.presentFragment(ql6Var10);
                        ql6Var10.j0(360928);
                        ql6Var10.i0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new gu(1));
                        break;
                    default:
                        ql6 ql6Var11 = new ql6();
                        eVar2.presentFragment(ql6Var11);
                        ql6Var11.j0(360928);
                        ql6Var11.i0(128);
                        break;
                }
            }
        });
        final byte b102 = 19;
        l99 l99Var137 = new l99(903, qo6.L0(2131748503), null, qo6.L0(2131746632), qo6.L0(2131748489), R.drawable.msg2_battery, new Runnable() { // from class: g99
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b102;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        w19 w19Var = new w19(eVar2, 0, false);
                        w19Var.B0();
                        eVar2.showDialog(w19Var);
                        break;
                    case 1:
                        w19 w19Var2 = new w19(eVar2, 11, false);
                        w19Var2.B0();
                        eVar2.showDialog(w19Var2);
                        break;
                    case 2:
                        w19 w19Var3 = new w19(eVar2, 1, false);
                        w19Var3.B0();
                        eVar2.showDialog(w19Var3);
                        break;
                    case 3:
                        w19 w19Var4 = new w19(eVar2, 2, false);
                        w19Var4.B0();
                        eVar2.showDialog(w19Var4);
                        break;
                    case 4:
                        w19 w19Var5 = new w19(eVar2, 8, false);
                        w19Var5.B0();
                        eVar2.showDialog(w19Var5);
                        break;
                    case 5:
                        w19 w19Var6 = new w19(eVar2, 3, false);
                        w19Var6.B0();
                        eVar2.showDialog(w19Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        w19 w19Var7 = new w19(eVar2, 4, false);
                        w19Var7.B0();
                        eVar2.showDialog(w19Var7);
                        break;
                    case 8:
                        w19 w19Var8 = new w19(eVar2, 5, false);
                        w19Var8.B0();
                        eVar2.showDialog(w19Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        w19 w19Var9 = new w19(eVar2, 9, false);
                        w19Var9.B0();
                        eVar2.showDialog(w19Var9);
                        break;
                    case 11:
                        w19 w19Var10 = new w19(eVar2, 6, false);
                        w19Var10.B0();
                        eVar2.showDialog(w19Var10);
                        break;
                    case 12:
                        w19 w19Var11 = new w19(eVar2, 7, false);
                        w19Var11.B0();
                        eVar2.showDialog(w19Var11);
                        break;
                    case 13:
                        w19 w19Var12 = new w19(eVar2, 10, false);
                        w19Var12.B0();
                        eVar2.showDialog(w19Var12);
                        break;
                    case 14:
                        w19 w19Var13 = new w19(eVar2, 12, false);
                        w19Var13.B0();
                        eVar2.showDialog(w19Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new ql6());
                        break;
                    case 16:
                        ql6 ql6Var = new ql6();
                        eVar2.presentFragment(ql6Var);
                        ql6Var.i0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new gu(0));
                        break;
                    case 18:
                        ql6 ql6Var2 = new ql6();
                        eVar2.presentFragment(ql6Var2);
                        ql6Var2.j0(3);
                        ql6Var2.i0(1);
                        break;
                    case 19:
                        ql6 ql6Var3 = new ql6();
                        eVar2.presentFragment(ql6Var3);
                        ql6Var3.j0(3);
                        ql6Var3.i0(2);
                        break;
                    case 20:
                        ql6 ql6Var4 = new ql6();
                        eVar2.presentFragment(ql6Var4);
                        ql6Var4.i0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        ql6 ql6Var5 = new ql6();
                        eVar2.presentFragment(ql6Var5);
                        ql6Var5.j0(28700);
                        ql6Var5.i0(16388);
                        break;
                    case 23:
                        ql6 ql6Var6 = new ql6();
                        eVar2.presentFragment(ql6Var6);
                        ql6Var6.j0(28700);
                        ql6Var6.i0(8200);
                        break;
                    case 24:
                        ql6 ql6Var7 = new ql6();
                        eVar2.presentFragment(ql6Var7);
                        ql6Var7.j0(28700);
                        ql6Var7.i0(4112);
                        break;
                    case 25:
                        ql6 ql6Var8 = new ql6();
                        eVar2.presentFragment(ql6Var8);
                        ql6Var8.i0(360928);
                        break;
                    case 26:
                        ql6 ql6Var9 = new ql6();
                        eVar2.presentFragment(ql6Var9);
                        ql6Var9.j0(360928);
                        ql6Var9.i0(32);
                        break;
                    case 27:
                        ql6 ql6Var10 = new ql6();
                        eVar2.presentFragment(ql6Var10);
                        ql6Var10.j0(360928);
                        ql6Var10.i0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new gu(1));
                        break;
                    default:
                        ql6 ql6Var11 = new ql6();
                        eVar2.presentFragment(ql6Var11);
                        ql6Var11.j0(360928);
                        ql6Var11.i0(128);
                        break;
                }
            }
        });
        final byte b103 = 20;
        l99 l99Var138 = new l99(904, qo6.L0(2131748494), qo6.L0(2131746632), R.drawable.msg2_battery, new Runnable() { // from class: g99
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b103;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        w19 w19Var = new w19(eVar2, 0, false);
                        w19Var.B0();
                        eVar2.showDialog(w19Var);
                        break;
                    case 1:
                        w19 w19Var2 = new w19(eVar2, 11, false);
                        w19Var2.B0();
                        eVar2.showDialog(w19Var2);
                        break;
                    case 2:
                        w19 w19Var3 = new w19(eVar2, 1, false);
                        w19Var3.B0();
                        eVar2.showDialog(w19Var3);
                        break;
                    case 3:
                        w19 w19Var4 = new w19(eVar2, 2, false);
                        w19Var4.B0();
                        eVar2.showDialog(w19Var4);
                        break;
                    case 4:
                        w19 w19Var5 = new w19(eVar2, 8, false);
                        w19Var5.B0();
                        eVar2.showDialog(w19Var5);
                        break;
                    case 5:
                        w19 w19Var6 = new w19(eVar2, 3, false);
                        w19Var6.B0();
                        eVar2.showDialog(w19Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        w19 w19Var7 = new w19(eVar2, 4, false);
                        w19Var7.B0();
                        eVar2.showDialog(w19Var7);
                        break;
                    case 8:
                        w19 w19Var8 = new w19(eVar2, 5, false);
                        w19Var8.B0();
                        eVar2.showDialog(w19Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        w19 w19Var9 = new w19(eVar2, 9, false);
                        w19Var9.B0();
                        eVar2.showDialog(w19Var9);
                        break;
                    case 11:
                        w19 w19Var10 = new w19(eVar2, 6, false);
                        w19Var10.B0();
                        eVar2.showDialog(w19Var10);
                        break;
                    case 12:
                        w19 w19Var11 = new w19(eVar2, 7, false);
                        w19Var11.B0();
                        eVar2.showDialog(w19Var11);
                        break;
                    case 13:
                        w19 w19Var12 = new w19(eVar2, 10, false);
                        w19Var12.B0();
                        eVar2.showDialog(w19Var12);
                        break;
                    case 14:
                        w19 w19Var13 = new w19(eVar2, 12, false);
                        w19Var13.B0();
                        eVar2.showDialog(w19Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new ql6());
                        break;
                    case 16:
                        ql6 ql6Var = new ql6();
                        eVar2.presentFragment(ql6Var);
                        ql6Var.i0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new gu(0));
                        break;
                    case 18:
                        ql6 ql6Var2 = new ql6();
                        eVar2.presentFragment(ql6Var2);
                        ql6Var2.j0(3);
                        ql6Var2.i0(1);
                        break;
                    case 19:
                        ql6 ql6Var3 = new ql6();
                        eVar2.presentFragment(ql6Var3);
                        ql6Var3.j0(3);
                        ql6Var3.i0(2);
                        break;
                    case 20:
                        ql6 ql6Var4 = new ql6();
                        eVar2.presentFragment(ql6Var4);
                        ql6Var4.i0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        ql6 ql6Var5 = new ql6();
                        eVar2.presentFragment(ql6Var5);
                        ql6Var5.j0(28700);
                        ql6Var5.i0(16388);
                        break;
                    case 23:
                        ql6 ql6Var6 = new ql6();
                        eVar2.presentFragment(ql6Var6);
                        ql6Var6.j0(28700);
                        ql6Var6.i0(8200);
                        break;
                    case 24:
                        ql6 ql6Var7 = new ql6();
                        eVar2.presentFragment(ql6Var7);
                        ql6Var7.j0(28700);
                        ql6Var7.i0(4112);
                        break;
                    case 25:
                        ql6 ql6Var8 = new ql6();
                        eVar2.presentFragment(ql6Var8);
                        ql6Var8.i0(360928);
                        break;
                    case 26:
                        ql6 ql6Var9 = new ql6();
                        eVar2.presentFragment(ql6Var9);
                        ql6Var9.j0(360928);
                        ql6Var9.i0(32);
                        break;
                    case 27:
                        ql6 ql6Var10 = new ql6();
                        eVar2.presentFragment(ql6Var10);
                        ql6Var10.j0(360928);
                        ql6Var10.i0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new gu(1));
                        break;
                    default:
                        ql6 ql6Var11 = new ql6();
                        eVar2.presentFragment(ql6Var11);
                        ql6Var11.j0(360928);
                        ql6Var11.i0(128);
                        break;
                }
            }
        });
        l99Var138.h = "tg://settings/power-saving/emoji";
        final byte b104 = 22;
        l99 l99Var139 = new l99(905, qo6.L0(2131748501), null, qo6.L0(2131746632), qo6.L0(2131748494), R.drawable.msg2_battery, new Runnable() { // from class: g99
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b104;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        w19 w19Var = new w19(eVar2, 0, false);
                        w19Var.B0();
                        eVar2.showDialog(w19Var);
                        break;
                    case 1:
                        w19 w19Var2 = new w19(eVar2, 11, false);
                        w19Var2.B0();
                        eVar2.showDialog(w19Var2);
                        break;
                    case 2:
                        w19 w19Var3 = new w19(eVar2, 1, false);
                        w19Var3.B0();
                        eVar2.showDialog(w19Var3);
                        break;
                    case 3:
                        w19 w19Var4 = new w19(eVar2, 2, false);
                        w19Var4.B0();
                        eVar2.showDialog(w19Var4);
                        break;
                    case 4:
                        w19 w19Var5 = new w19(eVar2, 8, false);
                        w19Var5.B0();
                        eVar2.showDialog(w19Var5);
                        break;
                    case 5:
                        w19 w19Var6 = new w19(eVar2, 3, false);
                        w19Var6.B0();
                        eVar2.showDialog(w19Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        w19 w19Var7 = new w19(eVar2, 4, false);
                        w19Var7.B0();
                        eVar2.showDialog(w19Var7);
                        break;
                    case 8:
                        w19 w19Var8 = new w19(eVar2, 5, false);
                        w19Var8.B0();
                        eVar2.showDialog(w19Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        w19 w19Var9 = new w19(eVar2, 9, false);
                        w19Var9.B0();
                        eVar2.showDialog(w19Var9);
                        break;
                    case 11:
                        w19 w19Var10 = new w19(eVar2, 6, false);
                        w19Var10.B0();
                        eVar2.showDialog(w19Var10);
                        break;
                    case 12:
                        w19 w19Var11 = new w19(eVar2, 7, false);
                        w19Var11.B0();
                        eVar2.showDialog(w19Var11);
                        break;
                    case 13:
                        w19 w19Var12 = new w19(eVar2, 10, false);
                        w19Var12.B0();
                        eVar2.showDialog(w19Var12);
                        break;
                    case 14:
                        w19 w19Var13 = new w19(eVar2, 12, false);
                        w19Var13.B0();
                        eVar2.showDialog(w19Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new ql6());
                        break;
                    case 16:
                        ql6 ql6Var = new ql6();
                        eVar2.presentFragment(ql6Var);
                        ql6Var.i0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new gu(0));
                        break;
                    case 18:
                        ql6 ql6Var2 = new ql6();
                        eVar2.presentFragment(ql6Var2);
                        ql6Var2.j0(3);
                        ql6Var2.i0(1);
                        break;
                    case 19:
                        ql6 ql6Var3 = new ql6();
                        eVar2.presentFragment(ql6Var3);
                        ql6Var3.j0(3);
                        ql6Var3.i0(2);
                        break;
                    case 20:
                        ql6 ql6Var4 = new ql6();
                        eVar2.presentFragment(ql6Var4);
                        ql6Var4.i0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        ql6 ql6Var5 = new ql6();
                        eVar2.presentFragment(ql6Var5);
                        ql6Var5.j0(28700);
                        ql6Var5.i0(16388);
                        break;
                    case 23:
                        ql6 ql6Var6 = new ql6();
                        eVar2.presentFragment(ql6Var6);
                        ql6Var6.j0(28700);
                        ql6Var6.i0(8200);
                        break;
                    case 24:
                        ql6 ql6Var7 = new ql6();
                        eVar2.presentFragment(ql6Var7);
                        ql6Var7.j0(28700);
                        ql6Var7.i0(4112);
                        break;
                    case 25:
                        ql6 ql6Var8 = new ql6();
                        eVar2.presentFragment(ql6Var8);
                        ql6Var8.i0(360928);
                        break;
                    case 26:
                        ql6 ql6Var9 = new ql6();
                        eVar2.presentFragment(ql6Var9);
                        ql6Var9.j0(360928);
                        ql6Var9.i0(32);
                        break;
                    case 27:
                        ql6 ql6Var10 = new ql6();
                        eVar2.presentFragment(ql6Var10);
                        ql6Var10.j0(360928);
                        ql6Var10.i0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new gu(1));
                        break;
                    default:
                        ql6 ql6Var11 = new ql6();
                        eVar2.presentFragment(ql6Var11);
                        ql6Var11.j0(360928);
                        ql6Var11.i0(128);
                        break;
                }
            }
        });
        final byte b105 = 23;
        l99 l99Var140 = new l99(906, qo6.L0(2131748500), null, qo6.L0(2131746632), qo6.L0(2131748494), R.drawable.msg2_battery, new Runnable() { // from class: g99
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b105;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        w19 w19Var = new w19(eVar2, 0, false);
                        w19Var.B0();
                        eVar2.showDialog(w19Var);
                        break;
                    case 1:
                        w19 w19Var2 = new w19(eVar2, 11, false);
                        w19Var2.B0();
                        eVar2.showDialog(w19Var2);
                        break;
                    case 2:
                        w19 w19Var3 = new w19(eVar2, 1, false);
                        w19Var3.B0();
                        eVar2.showDialog(w19Var3);
                        break;
                    case 3:
                        w19 w19Var4 = new w19(eVar2, 2, false);
                        w19Var4.B0();
                        eVar2.showDialog(w19Var4);
                        break;
                    case 4:
                        w19 w19Var5 = new w19(eVar2, 8, false);
                        w19Var5.B0();
                        eVar2.showDialog(w19Var5);
                        break;
                    case 5:
                        w19 w19Var6 = new w19(eVar2, 3, false);
                        w19Var6.B0();
                        eVar2.showDialog(w19Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        w19 w19Var7 = new w19(eVar2, 4, false);
                        w19Var7.B0();
                        eVar2.showDialog(w19Var7);
                        break;
                    case 8:
                        w19 w19Var8 = new w19(eVar2, 5, false);
                        w19Var8.B0();
                        eVar2.showDialog(w19Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        w19 w19Var9 = new w19(eVar2, 9, false);
                        w19Var9.B0();
                        eVar2.showDialog(w19Var9);
                        break;
                    case 11:
                        w19 w19Var10 = new w19(eVar2, 6, false);
                        w19Var10.B0();
                        eVar2.showDialog(w19Var10);
                        break;
                    case 12:
                        w19 w19Var11 = new w19(eVar2, 7, false);
                        w19Var11.B0();
                        eVar2.showDialog(w19Var11);
                        break;
                    case 13:
                        w19 w19Var12 = new w19(eVar2, 10, false);
                        w19Var12.B0();
                        eVar2.showDialog(w19Var12);
                        break;
                    case 14:
                        w19 w19Var13 = new w19(eVar2, 12, false);
                        w19Var13.B0();
                        eVar2.showDialog(w19Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new ql6());
                        break;
                    case 16:
                        ql6 ql6Var = new ql6();
                        eVar2.presentFragment(ql6Var);
                        ql6Var.i0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new gu(0));
                        break;
                    case 18:
                        ql6 ql6Var2 = new ql6();
                        eVar2.presentFragment(ql6Var2);
                        ql6Var2.j0(3);
                        ql6Var2.i0(1);
                        break;
                    case 19:
                        ql6 ql6Var3 = new ql6();
                        eVar2.presentFragment(ql6Var3);
                        ql6Var3.j0(3);
                        ql6Var3.i0(2);
                        break;
                    case 20:
                        ql6 ql6Var4 = new ql6();
                        eVar2.presentFragment(ql6Var4);
                        ql6Var4.i0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        ql6 ql6Var5 = new ql6();
                        eVar2.presentFragment(ql6Var5);
                        ql6Var5.j0(28700);
                        ql6Var5.i0(16388);
                        break;
                    case 23:
                        ql6 ql6Var6 = new ql6();
                        eVar2.presentFragment(ql6Var6);
                        ql6Var6.j0(28700);
                        ql6Var6.i0(8200);
                        break;
                    case 24:
                        ql6 ql6Var7 = new ql6();
                        eVar2.presentFragment(ql6Var7);
                        ql6Var7.j0(28700);
                        ql6Var7.i0(4112);
                        break;
                    case 25:
                        ql6 ql6Var8 = new ql6();
                        eVar2.presentFragment(ql6Var8);
                        ql6Var8.i0(360928);
                        break;
                    case 26:
                        ql6 ql6Var9 = new ql6();
                        eVar2.presentFragment(ql6Var9);
                        ql6Var9.j0(360928);
                        ql6Var9.i0(32);
                        break;
                    case 27:
                        ql6 ql6Var10 = new ql6();
                        eVar2.presentFragment(ql6Var10);
                        ql6Var10.j0(360928);
                        ql6Var10.i0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new gu(1));
                        break;
                    default:
                        ql6 ql6Var11 = new ql6();
                        eVar2.presentFragment(ql6Var11);
                        ql6Var11.j0(360928);
                        ql6Var11.i0(128);
                        break;
                }
            }
        });
        final byte b106 = 24;
        l99 l99Var141 = new l99(907, qo6.L0(2131748503), null, qo6.L0(2131746632), qo6.L0(2131748494), R.drawable.msg2_battery, new Runnable() { // from class: g99
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b106;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        w19 w19Var = new w19(eVar2, 0, false);
                        w19Var.B0();
                        eVar2.showDialog(w19Var);
                        break;
                    case 1:
                        w19 w19Var2 = new w19(eVar2, 11, false);
                        w19Var2.B0();
                        eVar2.showDialog(w19Var2);
                        break;
                    case 2:
                        w19 w19Var3 = new w19(eVar2, 1, false);
                        w19Var3.B0();
                        eVar2.showDialog(w19Var3);
                        break;
                    case 3:
                        w19 w19Var4 = new w19(eVar2, 2, false);
                        w19Var4.B0();
                        eVar2.showDialog(w19Var4);
                        break;
                    case 4:
                        w19 w19Var5 = new w19(eVar2, 8, false);
                        w19Var5.B0();
                        eVar2.showDialog(w19Var5);
                        break;
                    case 5:
                        w19 w19Var6 = new w19(eVar2, 3, false);
                        w19Var6.B0();
                        eVar2.showDialog(w19Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        w19 w19Var7 = new w19(eVar2, 4, false);
                        w19Var7.B0();
                        eVar2.showDialog(w19Var7);
                        break;
                    case 8:
                        w19 w19Var8 = new w19(eVar2, 5, false);
                        w19Var8.B0();
                        eVar2.showDialog(w19Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        w19 w19Var9 = new w19(eVar2, 9, false);
                        w19Var9.B0();
                        eVar2.showDialog(w19Var9);
                        break;
                    case 11:
                        w19 w19Var10 = new w19(eVar2, 6, false);
                        w19Var10.B0();
                        eVar2.showDialog(w19Var10);
                        break;
                    case 12:
                        w19 w19Var11 = new w19(eVar2, 7, false);
                        w19Var11.B0();
                        eVar2.showDialog(w19Var11);
                        break;
                    case 13:
                        w19 w19Var12 = new w19(eVar2, 10, false);
                        w19Var12.B0();
                        eVar2.showDialog(w19Var12);
                        break;
                    case 14:
                        w19 w19Var13 = new w19(eVar2, 12, false);
                        w19Var13.B0();
                        eVar2.showDialog(w19Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new ql6());
                        break;
                    case 16:
                        ql6 ql6Var = new ql6();
                        eVar2.presentFragment(ql6Var);
                        ql6Var.i0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new gu(0));
                        break;
                    case 18:
                        ql6 ql6Var2 = new ql6();
                        eVar2.presentFragment(ql6Var2);
                        ql6Var2.j0(3);
                        ql6Var2.i0(1);
                        break;
                    case 19:
                        ql6 ql6Var3 = new ql6();
                        eVar2.presentFragment(ql6Var3);
                        ql6Var3.j0(3);
                        ql6Var3.i0(2);
                        break;
                    case 20:
                        ql6 ql6Var4 = new ql6();
                        eVar2.presentFragment(ql6Var4);
                        ql6Var4.i0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        ql6 ql6Var5 = new ql6();
                        eVar2.presentFragment(ql6Var5);
                        ql6Var5.j0(28700);
                        ql6Var5.i0(16388);
                        break;
                    case 23:
                        ql6 ql6Var6 = new ql6();
                        eVar2.presentFragment(ql6Var6);
                        ql6Var6.j0(28700);
                        ql6Var6.i0(8200);
                        break;
                    case 24:
                        ql6 ql6Var7 = new ql6();
                        eVar2.presentFragment(ql6Var7);
                        ql6Var7.j0(28700);
                        ql6Var7.i0(4112);
                        break;
                    case 25:
                        ql6 ql6Var8 = new ql6();
                        eVar2.presentFragment(ql6Var8);
                        ql6Var8.i0(360928);
                        break;
                    case 26:
                        ql6 ql6Var9 = new ql6();
                        eVar2.presentFragment(ql6Var9);
                        ql6Var9.j0(360928);
                        ql6Var9.i0(32);
                        break;
                    case 27:
                        ql6 ql6Var10 = new ql6();
                        eVar2.presentFragment(ql6Var10);
                        ql6Var10.j0(360928);
                        ql6Var10.i0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new gu(1));
                        break;
                    default:
                        ql6 ql6Var11 = new ql6();
                        eVar2.presentFragment(ql6Var11);
                        ql6Var11.j0(360928);
                        ql6Var11.i0(128);
                        break;
                }
            }
        });
        final byte b107 = 25;
        l99 l99Var142 = new l99(908, qo6.L0(2131748495), qo6.L0(2131746632), R.drawable.msg2_battery, new Runnable() { // from class: g99
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b107;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        w19 w19Var = new w19(eVar2, 0, false);
                        w19Var.B0();
                        eVar2.showDialog(w19Var);
                        break;
                    case 1:
                        w19 w19Var2 = new w19(eVar2, 11, false);
                        w19Var2.B0();
                        eVar2.showDialog(w19Var2);
                        break;
                    case 2:
                        w19 w19Var3 = new w19(eVar2, 1, false);
                        w19Var3.B0();
                        eVar2.showDialog(w19Var3);
                        break;
                    case 3:
                        w19 w19Var4 = new w19(eVar2, 2, false);
                        w19Var4.B0();
                        eVar2.showDialog(w19Var4);
                        break;
                    case 4:
                        w19 w19Var5 = new w19(eVar2, 8, false);
                        w19Var5.B0();
                        eVar2.showDialog(w19Var5);
                        break;
                    case 5:
                        w19 w19Var6 = new w19(eVar2, 3, false);
                        w19Var6.B0();
                        eVar2.showDialog(w19Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        w19 w19Var7 = new w19(eVar2, 4, false);
                        w19Var7.B0();
                        eVar2.showDialog(w19Var7);
                        break;
                    case 8:
                        w19 w19Var8 = new w19(eVar2, 5, false);
                        w19Var8.B0();
                        eVar2.showDialog(w19Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        w19 w19Var9 = new w19(eVar2, 9, false);
                        w19Var9.B0();
                        eVar2.showDialog(w19Var9);
                        break;
                    case 11:
                        w19 w19Var10 = new w19(eVar2, 6, false);
                        w19Var10.B0();
                        eVar2.showDialog(w19Var10);
                        break;
                    case 12:
                        w19 w19Var11 = new w19(eVar2, 7, false);
                        w19Var11.B0();
                        eVar2.showDialog(w19Var11);
                        break;
                    case 13:
                        w19 w19Var12 = new w19(eVar2, 10, false);
                        w19Var12.B0();
                        eVar2.showDialog(w19Var12);
                        break;
                    case 14:
                        w19 w19Var13 = new w19(eVar2, 12, false);
                        w19Var13.B0();
                        eVar2.showDialog(w19Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new ql6());
                        break;
                    case 16:
                        ql6 ql6Var = new ql6();
                        eVar2.presentFragment(ql6Var);
                        ql6Var.i0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new gu(0));
                        break;
                    case 18:
                        ql6 ql6Var2 = new ql6();
                        eVar2.presentFragment(ql6Var2);
                        ql6Var2.j0(3);
                        ql6Var2.i0(1);
                        break;
                    case 19:
                        ql6 ql6Var3 = new ql6();
                        eVar2.presentFragment(ql6Var3);
                        ql6Var3.j0(3);
                        ql6Var3.i0(2);
                        break;
                    case 20:
                        ql6 ql6Var4 = new ql6();
                        eVar2.presentFragment(ql6Var4);
                        ql6Var4.i0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        ql6 ql6Var5 = new ql6();
                        eVar2.presentFragment(ql6Var5);
                        ql6Var5.j0(28700);
                        ql6Var5.i0(16388);
                        break;
                    case 23:
                        ql6 ql6Var6 = new ql6();
                        eVar2.presentFragment(ql6Var6);
                        ql6Var6.j0(28700);
                        ql6Var6.i0(8200);
                        break;
                    case 24:
                        ql6 ql6Var7 = new ql6();
                        eVar2.presentFragment(ql6Var7);
                        ql6Var7.j0(28700);
                        ql6Var7.i0(4112);
                        break;
                    case 25:
                        ql6 ql6Var8 = new ql6();
                        eVar2.presentFragment(ql6Var8);
                        ql6Var8.i0(360928);
                        break;
                    case 26:
                        ql6 ql6Var9 = new ql6();
                        eVar2.presentFragment(ql6Var9);
                        ql6Var9.j0(360928);
                        ql6Var9.i0(32);
                        break;
                    case 27:
                        ql6 ql6Var10 = new ql6();
                        eVar2.presentFragment(ql6Var10);
                        ql6Var10.j0(360928);
                        ql6Var10.i0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new gu(1));
                        break;
                    default:
                        ql6 ql6Var11 = new ql6();
                        eVar2.presentFragment(ql6Var11);
                        ql6Var11.j0(360928);
                        ql6Var11.i0(128);
                        break;
                }
            }
        });
        l99Var142.h = "tg://settings/power-saving/effects";
        final byte b108 = 26;
        l99 l99Var143 = new l99(909, qo6.L0(2131748498), null, qo6.L0(2131746632), qo6.L0(2131748495), R.drawable.msg2_battery, new Runnable() { // from class: g99
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b108;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        w19 w19Var = new w19(eVar2, 0, false);
                        w19Var.B0();
                        eVar2.showDialog(w19Var);
                        break;
                    case 1:
                        w19 w19Var2 = new w19(eVar2, 11, false);
                        w19Var2.B0();
                        eVar2.showDialog(w19Var2);
                        break;
                    case 2:
                        w19 w19Var3 = new w19(eVar2, 1, false);
                        w19Var3.B0();
                        eVar2.showDialog(w19Var3);
                        break;
                    case 3:
                        w19 w19Var4 = new w19(eVar2, 2, false);
                        w19Var4.B0();
                        eVar2.showDialog(w19Var4);
                        break;
                    case 4:
                        w19 w19Var5 = new w19(eVar2, 8, false);
                        w19Var5.B0();
                        eVar2.showDialog(w19Var5);
                        break;
                    case 5:
                        w19 w19Var6 = new w19(eVar2, 3, false);
                        w19Var6.B0();
                        eVar2.showDialog(w19Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        w19 w19Var7 = new w19(eVar2, 4, false);
                        w19Var7.B0();
                        eVar2.showDialog(w19Var7);
                        break;
                    case 8:
                        w19 w19Var8 = new w19(eVar2, 5, false);
                        w19Var8.B0();
                        eVar2.showDialog(w19Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        w19 w19Var9 = new w19(eVar2, 9, false);
                        w19Var9.B0();
                        eVar2.showDialog(w19Var9);
                        break;
                    case 11:
                        w19 w19Var10 = new w19(eVar2, 6, false);
                        w19Var10.B0();
                        eVar2.showDialog(w19Var10);
                        break;
                    case 12:
                        w19 w19Var11 = new w19(eVar2, 7, false);
                        w19Var11.B0();
                        eVar2.showDialog(w19Var11);
                        break;
                    case 13:
                        w19 w19Var12 = new w19(eVar2, 10, false);
                        w19Var12.B0();
                        eVar2.showDialog(w19Var12);
                        break;
                    case 14:
                        w19 w19Var13 = new w19(eVar2, 12, false);
                        w19Var13.B0();
                        eVar2.showDialog(w19Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new ql6());
                        break;
                    case 16:
                        ql6 ql6Var = new ql6();
                        eVar2.presentFragment(ql6Var);
                        ql6Var.i0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new gu(0));
                        break;
                    case 18:
                        ql6 ql6Var2 = new ql6();
                        eVar2.presentFragment(ql6Var2);
                        ql6Var2.j0(3);
                        ql6Var2.i0(1);
                        break;
                    case 19:
                        ql6 ql6Var3 = new ql6();
                        eVar2.presentFragment(ql6Var3);
                        ql6Var3.j0(3);
                        ql6Var3.i0(2);
                        break;
                    case 20:
                        ql6 ql6Var4 = new ql6();
                        eVar2.presentFragment(ql6Var4);
                        ql6Var4.i0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        ql6 ql6Var5 = new ql6();
                        eVar2.presentFragment(ql6Var5);
                        ql6Var5.j0(28700);
                        ql6Var5.i0(16388);
                        break;
                    case 23:
                        ql6 ql6Var6 = new ql6();
                        eVar2.presentFragment(ql6Var6);
                        ql6Var6.j0(28700);
                        ql6Var6.i0(8200);
                        break;
                    case 24:
                        ql6 ql6Var7 = new ql6();
                        eVar2.presentFragment(ql6Var7);
                        ql6Var7.j0(28700);
                        ql6Var7.i0(4112);
                        break;
                    case 25:
                        ql6 ql6Var8 = new ql6();
                        eVar2.presentFragment(ql6Var8);
                        ql6Var8.i0(360928);
                        break;
                    case 26:
                        ql6 ql6Var9 = new ql6();
                        eVar2.presentFragment(ql6Var9);
                        ql6Var9.j0(360928);
                        ql6Var9.i0(32);
                        break;
                    case 27:
                        ql6 ql6Var10 = new ql6();
                        eVar2.presentFragment(ql6Var10);
                        ql6Var10.j0(360928);
                        ql6Var10.i0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new gu(1));
                        break;
                    default:
                        ql6 ql6Var11 = new ql6();
                        eVar2.presentFragment(ql6Var11);
                        ql6Var11.j0(360928);
                        ql6Var11.i0(128);
                        break;
                }
            }
        });
        l99Var143.h = "tg://settings/power-saving/background";
        final byte b109 = 27;
        l99 l99Var144 = new l99(910, qo6.L0(2131748486), null, qo6.L0(2131746632), qo6.L0(2131748495), R.drawable.msg2_battery, new Runnable() { // from class: g99
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b109;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        w19 w19Var = new w19(eVar2, 0, false);
                        w19Var.B0();
                        eVar2.showDialog(w19Var);
                        break;
                    case 1:
                        w19 w19Var2 = new w19(eVar2, 11, false);
                        w19Var2.B0();
                        eVar2.showDialog(w19Var2);
                        break;
                    case 2:
                        w19 w19Var3 = new w19(eVar2, 1, false);
                        w19Var3.B0();
                        eVar2.showDialog(w19Var3);
                        break;
                    case 3:
                        w19 w19Var4 = new w19(eVar2, 2, false);
                        w19Var4.B0();
                        eVar2.showDialog(w19Var4);
                        break;
                    case 4:
                        w19 w19Var5 = new w19(eVar2, 8, false);
                        w19Var5.B0();
                        eVar2.showDialog(w19Var5);
                        break;
                    case 5:
                        w19 w19Var6 = new w19(eVar2, 3, false);
                        w19Var6.B0();
                        eVar2.showDialog(w19Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        w19 w19Var7 = new w19(eVar2, 4, false);
                        w19Var7.B0();
                        eVar2.showDialog(w19Var7);
                        break;
                    case 8:
                        w19 w19Var8 = new w19(eVar2, 5, false);
                        w19Var8.B0();
                        eVar2.showDialog(w19Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        w19 w19Var9 = new w19(eVar2, 9, false);
                        w19Var9.B0();
                        eVar2.showDialog(w19Var9);
                        break;
                    case 11:
                        w19 w19Var10 = new w19(eVar2, 6, false);
                        w19Var10.B0();
                        eVar2.showDialog(w19Var10);
                        break;
                    case 12:
                        w19 w19Var11 = new w19(eVar2, 7, false);
                        w19Var11.B0();
                        eVar2.showDialog(w19Var11);
                        break;
                    case 13:
                        w19 w19Var12 = new w19(eVar2, 10, false);
                        w19Var12.B0();
                        eVar2.showDialog(w19Var12);
                        break;
                    case 14:
                        w19 w19Var13 = new w19(eVar2, 12, false);
                        w19Var13.B0();
                        eVar2.showDialog(w19Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new ql6());
                        break;
                    case 16:
                        ql6 ql6Var = new ql6();
                        eVar2.presentFragment(ql6Var);
                        ql6Var.i0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new gu(0));
                        break;
                    case 18:
                        ql6 ql6Var2 = new ql6();
                        eVar2.presentFragment(ql6Var2);
                        ql6Var2.j0(3);
                        ql6Var2.i0(1);
                        break;
                    case 19:
                        ql6 ql6Var3 = new ql6();
                        eVar2.presentFragment(ql6Var3);
                        ql6Var3.j0(3);
                        ql6Var3.i0(2);
                        break;
                    case 20:
                        ql6 ql6Var4 = new ql6();
                        eVar2.presentFragment(ql6Var4);
                        ql6Var4.i0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        ql6 ql6Var5 = new ql6();
                        eVar2.presentFragment(ql6Var5);
                        ql6Var5.j0(28700);
                        ql6Var5.i0(16388);
                        break;
                    case 23:
                        ql6 ql6Var6 = new ql6();
                        eVar2.presentFragment(ql6Var6);
                        ql6Var6.j0(28700);
                        ql6Var6.i0(8200);
                        break;
                    case 24:
                        ql6 ql6Var7 = new ql6();
                        eVar2.presentFragment(ql6Var7);
                        ql6Var7.j0(28700);
                        ql6Var7.i0(4112);
                        break;
                    case 25:
                        ql6 ql6Var8 = new ql6();
                        eVar2.presentFragment(ql6Var8);
                        ql6Var8.i0(360928);
                        break;
                    case 26:
                        ql6 ql6Var9 = new ql6();
                        eVar2.presentFragment(ql6Var9);
                        ql6Var9.j0(360928);
                        ql6Var9.i0(32);
                        break;
                    case 27:
                        ql6 ql6Var10 = new ql6();
                        eVar2.presentFragment(ql6Var10);
                        ql6Var10.j0(360928);
                        ql6Var10.i0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new gu(1));
                        break;
                    default:
                        ql6 ql6Var11 = new ql6();
                        eVar2.presentFragment(ql6Var11);
                        ql6Var11.j0(360928);
                        ql6Var11.i0(128);
                        break;
                }
            }
        });
        final byte b110 = 29;
        l99 l99Var145 = new l99(911, qo6.L0(2131748490), null, qo6.L0(2131746632), qo6.L0(2131748495), R.drawable.msg2_battery, new Runnable() { // from class: g99
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b110;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        w19 w19Var = new w19(eVar2, 0, false);
                        w19Var.B0();
                        eVar2.showDialog(w19Var);
                        break;
                    case 1:
                        w19 w19Var2 = new w19(eVar2, 11, false);
                        w19Var2.B0();
                        eVar2.showDialog(w19Var2);
                        break;
                    case 2:
                        w19 w19Var3 = new w19(eVar2, 1, false);
                        w19Var3.B0();
                        eVar2.showDialog(w19Var3);
                        break;
                    case 3:
                        w19 w19Var4 = new w19(eVar2, 2, false);
                        w19Var4.B0();
                        eVar2.showDialog(w19Var4);
                        break;
                    case 4:
                        w19 w19Var5 = new w19(eVar2, 8, false);
                        w19Var5.B0();
                        eVar2.showDialog(w19Var5);
                        break;
                    case 5:
                        w19 w19Var6 = new w19(eVar2, 3, false);
                        w19Var6.B0();
                        eVar2.showDialog(w19Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        w19 w19Var7 = new w19(eVar2, 4, false);
                        w19Var7.B0();
                        eVar2.showDialog(w19Var7);
                        break;
                    case 8:
                        w19 w19Var8 = new w19(eVar2, 5, false);
                        w19Var8.B0();
                        eVar2.showDialog(w19Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        w19 w19Var9 = new w19(eVar2, 9, false);
                        w19Var9.B0();
                        eVar2.showDialog(w19Var9);
                        break;
                    case 11:
                        w19 w19Var10 = new w19(eVar2, 6, false);
                        w19Var10.B0();
                        eVar2.showDialog(w19Var10);
                        break;
                    case 12:
                        w19 w19Var11 = new w19(eVar2, 7, false);
                        w19Var11.B0();
                        eVar2.showDialog(w19Var11);
                        break;
                    case 13:
                        w19 w19Var12 = new w19(eVar2, 10, false);
                        w19Var12.B0();
                        eVar2.showDialog(w19Var12);
                        break;
                    case 14:
                        w19 w19Var13 = new w19(eVar2, 12, false);
                        w19Var13.B0();
                        eVar2.showDialog(w19Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new ql6());
                        break;
                    case 16:
                        ql6 ql6Var = new ql6();
                        eVar2.presentFragment(ql6Var);
                        ql6Var.i0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new gu(0));
                        break;
                    case 18:
                        ql6 ql6Var2 = new ql6();
                        eVar2.presentFragment(ql6Var2);
                        ql6Var2.j0(3);
                        ql6Var2.i0(1);
                        break;
                    case 19:
                        ql6 ql6Var3 = new ql6();
                        eVar2.presentFragment(ql6Var3);
                        ql6Var3.j0(3);
                        ql6Var3.i0(2);
                        break;
                    case 20:
                        ql6 ql6Var4 = new ql6();
                        eVar2.presentFragment(ql6Var4);
                        ql6Var4.i0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        ql6 ql6Var5 = new ql6();
                        eVar2.presentFragment(ql6Var5);
                        ql6Var5.j0(28700);
                        ql6Var5.i0(16388);
                        break;
                    case 23:
                        ql6 ql6Var6 = new ql6();
                        eVar2.presentFragment(ql6Var6);
                        ql6Var6.j0(28700);
                        ql6Var6.i0(8200);
                        break;
                    case 24:
                        ql6 ql6Var7 = new ql6();
                        eVar2.presentFragment(ql6Var7);
                        ql6Var7.j0(28700);
                        ql6Var7.i0(4112);
                        break;
                    case 25:
                        ql6 ql6Var8 = new ql6();
                        eVar2.presentFragment(ql6Var8);
                        ql6Var8.i0(360928);
                        break;
                    case 26:
                        ql6 ql6Var9 = new ql6();
                        eVar2.presentFragment(ql6Var9);
                        ql6Var9.j0(360928);
                        ql6Var9.i0(32);
                        break;
                    case 27:
                        ql6 ql6Var10 = new ql6();
                        eVar2.presentFragment(ql6Var10);
                        ql6Var10.j0(360928);
                        ql6Var10.i0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new gu(1));
                        break;
                    default:
                        ql6 ql6Var11 = new ql6();
                        eVar2.presentFragment(ql6Var11);
                        ql6Var11.j0(360928);
                        ql6Var11.i0(128);
                        break;
                }
            }
        });
        if (pxa.e()) {
            final byte b111 = 0;
            l99Var22 = new l99(e38.w5, qo6.L0(2131748497), null, qo6.L0(2131746632), qo6.L0(2131748495), R.drawable.msg2_battery, new Runnable() { // from class: h99
                @Override // java.lang.Runnable
                public final void run() {
                    byte b422 = b111;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b422) {
                        case 0:
                            ql6 ql6Var = new ql6();
                            eVar2.presentFragment(ql6Var);
                            ql6Var.j0(360928);
                            ql6Var.i0(256);
                            break;
                        case 1:
                            ql6 ql6Var2 = new ql6();
                            eVar2.presentFragment(ql6Var2);
                            ql6Var2.j0(360928);
                            ql6Var2.i0(32768);
                            break;
                        case 2:
                            ql6 ql6Var3 = new ql6();
                            eVar2.presentFragment(ql6Var3);
                            ql6Var3.i0(512);
                            break;
                        case 3:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 4:
                            ql6 ql6Var4 = new ql6();
                            eVar2.presentFragment(ql6Var4);
                            ql6Var4.i0(1024);
                            break;
                        case 5:
                            ql6 ql6Var5 = new ql6();
                            eVar2.presentFragment(ql6Var5);
                            ql6Var5.i0(2048);
                            break;
                        case 6:
                            ql6 ql6Var6 = new ql6();
                            eVar2.presentFragment(ql6Var6);
                            while (true) {
                                ArrayList arrayList = ql6Var6.s;
                                if (i >= arrayList.size()) {
                                    break;
                                } else if (((kl6) arrayList.get(i)).f) {
                                    ql6Var6.b.k1(new qi(ql6Var6, i, (byte) 11));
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
                            g31.u(eVar2.getParentActivity(), qo6.M0(2131743689, null));
                            break;
                        case 13:
                            g31.u(eVar2.getParentActivity(), qo6.M0(2131746347, null));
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
                            ql6 ql6Var7 = new ql6();
                            eVar2.presentFragment(ql6Var7);
                            ql6Var7.j0(3);
                            ql6Var7.i0(2);
                            break;
                        case 20:
                            eVar2.presentFragment(new x8(3));
                            break;
                        case 21:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            break;
                        case 22:
                            u49 u49Var = new u49();
                            u49Var.getMessagesController().H0(true);
                            eVar2.presentFragment(u49Var);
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
            l99Var22 = null;
        }
        final byte b112 = 1;
        l99 l99Var146 = new l99(912, qo6.L0(2131748491), null, qo6.L0(2131746632), qo6.L0(2131748495), R.drawable.msg2_battery, new Runnable() { // from class: h99
            @Override // java.lang.Runnable
            public final void run() {
                byte b422 = b112;
                int i = 0;
                e eVar2 = eVar;
                switch (b422) {
                    case 0:
                        ql6 ql6Var = new ql6();
                        eVar2.presentFragment(ql6Var);
                        ql6Var.j0(360928);
                        ql6Var.i0(256);
                        break;
                    case 1:
                        ql6 ql6Var2 = new ql6();
                        eVar2.presentFragment(ql6Var2);
                        ql6Var2.j0(360928);
                        ql6Var2.i0(32768);
                        break;
                    case 2:
                        ql6 ql6Var3 = new ql6();
                        eVar2.presentFragment(ql6Var3);
                        ql6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        ql6 ql6Var4 = new ql6();
                        eVar2.presentFragment(ql6Var4);
                        ql6Var4.i0(1024);
                        break;
                    case 5:
                        ql6 ql6Var5 = new ql6();
                        eVar2.presentFragment(ql6Var5);
                        ql6Var5.i0(2048);
                        break;
                    case 6:
                        ql6 ql6Var6 = new ql6();
                        eVar2.presentFragment(ql6Var6);
                        while (true) {
                            ArrayList arrayList = ql6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((kl6) arrayList.get(i)).f) {
                                ql6Var6.b.k1(new qi(ql6Var6, i, (byte) 11));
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
                        g31.u(eVar2.getParentActivity(), qo6.M0(2131743689, null));
                        break;
                    case 13:
                        g31.u(eVar2.getParentActivity(), qo6.M0(2131746347, null));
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
                        ql6 ql6Var7 = new ql6();
                        eVar2.presentFragment(ql6Var7);
                        ql6Var7.j0(3);
                        ql6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        u49 u49Var = new u49();
                        u49Var.getMessagesController().H0(true);
                        eVar2.presentFragment(u49Var);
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
        l99 l99Var147 = new l99(913, qo6.L0(2131748496), qo6.L0(2131746632), R.drawable.msg2_battery, new Runnable() { // from class: h99
            @Override // java.lang.Runnable
            public final void run() {
                byte b422 = b113;
                int i = 0;
                e eVar2 = eVar;
                switch (b422) {
                    case 0:
                        ql6 ql6Var = new ql6();
                        eVar2.presentFragment(ql6Var);
                        ql6Var.j0(360928);
                        ql6Var.i0(256);
                        break;
                    case 1:
                        ql6 ql6Var2 = new ql6();
                        eVar2.presentFragment(ql6Var2);
                        ql6Var2.j0(360928);
                        ql6Var2.i0(32768);
                        break;
                    case 2:
                        ql6 ql6Var3 = new ql6();
                        eVar2.presentFragment(ql6Var3);
                        ql6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        ql6 ql6Var4 = new ql6();
                        eVar2.presentFragment(ql6Var4);
                        ql6Var4.i0(1024);
                        break;
                    case 5:
                        ql6 ql6Var5 = new ql6();
                        eVar2.presentFragment(ql6Var5);
                        ql6Var5.i0(2048);
                        break;
                    case 6:
                        ql6 ql6Var6 = new ql6();
                        eVar2.presentFragment(ql6Var6);
                        while (true) {
                            ArrayList arrayList = ql6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((kl6) arrayList.get(i)).f) {
                                ql6Var6.b.k1(new qi(ql6Var6, i, (byte) 11));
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
                        g31.u(eVar2.getParentActivity(), qo6.M0(2131743689, null));
                        break;
                    case 13:
                        g31.u(eVar2.getParentActivity(), qo6.M0(2131746347, null));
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
                        ql6 ql6Var7 = new ql6();
                        eVar2.presentFragment(ql6Var7);
                        ql6Var7.j0(3);
                        ql6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        u49 u49Var = new u49();
                        u49Var.getMessagesController().H0(true);
                        eVar2.presentFragment(u49Var);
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
        l99Var147.h = "tg://settings/power-saving/call-animations";
        final byte b114 = 4;
        l99 l99Var148 = new l99(e38.r3, qo6.L0(2131748499), qo6.L0(2131746632), R.drawable.msg2_battery, new Runnable() { // from class: h99
            @Override // java.lang.Runnable
            public final void run() {
                byte b422 = b114;
                int i = 0;
                e eVar2 = eVar;
                switch (b422) {
                    case 0:
                        ql6 ql6Var = new ql6();
                        eVar2.presentFragment(ql6Var);
                        ql6Var.j0(360928);
                        ql6Var.i0(256);
                        break;
                    case 1:
                        ql6 ql6Var2 = new ql6();
                        eVar2.presentFragment(ql6Var2);
                        ql6Var2.j0(360928);
                        ql6Var2.i0(32768);
                        break;
                    case 2:
                        ql6 ql6Var3 = new ql6();
                        eVar2.presentFragment(ql6Var3);
                        ql6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        ql6 ql6Var4 = new ql6();
                        eVar2.presentFragment(ql6Var4);
                        ql6Var4.i0(1024);
                        break;
                    case 5:
                        ql6 ql6Var5 = new ql6();
                        eVar2.presentFragment(ql6Var5);
                        ql6Var5.i0(2048);
                        break;
                    case 6:
                        ql6 ql6Var6 = new ql6();
                        eVar2.presentFragment(ql6Var6);
                        while (true) {
                            ArrayList arrayList = ql6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((kl6) arrayList.get(i)).f) {
                                ql6Var6.b.k1(new qi(ql6Var6, i, (byte) 11));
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
                        g31.u(eVar2.getParentActivity(), qo6.M0(2131743689, null));
                        break;
                    case 13:
                        g31.u(eVar2.getParentActivity(), qo6.M0(2131746347, null));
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
                        ql6 ql6Var7 = new ql6();
                        eVar2.presentFragment(ql6Var7);
                        ql6Var7.j0(3);
                        ql6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        u49 u49Var = new u49();
                        u49Var.getMessagesController().H0(true);
                        eVar2.presentFragment(u49Var);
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
        l99Var148.h = "tg://settings/power-saving/videos";
        final byte b115 = 5;
        l99 l99Var149 = new l99(e38.q3, qo6.L0(2131748502), qo6.L0(2131746632), R.drawable.msg2_battery, new Runnable() { // from class: h99
            @Override // java.lang.Runnable
            public final void run() {
                byte b422 = b115;
                int i = 0;
                e eVar2 = eVar;
                switch (b422) {
                    case 0:
                        ql6 ql6Var = new ql6();
                        eVar2.presentFragment(ql6Var);
                        ql6Var.j0(360928);
                        ql6Var.i0(256);
                        break;
                    case 1:
                        ql6 ql6Var2 = new ql6();
                        eVar2.presentFragment(ql6Var2);
                        ql6Var2.j0(360928);
                        ql6Var2.i0(32768);
                        break;
                    case 2:
                        ql6 ql6Var3 = new ql6();
                        eVar2.presentFragment(ql6Var3);
                        ql6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        ql6 ql6Var4 = new ql6();
                        eVar2.presentFragment(ql6Var4);
                        ql6Var4.i0(1024);
                        break;
                    case 5:
                        ql6 ql6Var5 = new ql6();
                        eVar2.presentFragment(ql6Var5);
                        ql6Var5.i0(2048);
                        break;
                    case 6:
                        ql6 ql6Var6 = new ql6();
                        eVar2.presentFragment(ql6Var6);
                        while (true) {
                            ArrayList arrayList = ql6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((kl6) arrayList.get(i)).f) {
                                ql6Var6.b.k1(new qi(ql6Var6, i, (byte) 11));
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
                        g31.u(eVar2.getParentActivity(), qo6.M0(2131743689, null));
                        break;
                    case 13:
                        g31.u(eVar2.getParentActivity(), qo6.M0(2131746347, null));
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
                        ql6 ql6Var7 = new ql6();
                        eVar2.presentFragment(ql6Var7);
                        ql6Var7.j0(3);
                        ql6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        u49 u49Var = new u49();
                        u49Var.getMessagesController().H0(true);
                        eVar2.presentFragment(u49Var);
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
        l99Var149.h = "tg://settings/power-saving/gifs";
        final byte b116 = 6;
        l99 l99Var150 = new l99(914, qo6.L0(2131748485), qo6.L0(2131746632), R.drawable.msg2_battery, new Runnable() { // from class: h99
            @Override // java.lang.Runnable
            public final void run() {
                byte b422 = b116;
                int i = 0;
                e eVar2 = eVar;
                switch (b422) {
                    case 0:
                        ql6 ql6Var = new ql6();
                        eVar2.presentFragment(ql6Var);
                        ql6Var.j0(360928);
                        ql6Var.i0(256);
                        break;
                    case 1:
                        ql6 ql6Var2 = new ql6();
                        eVar2.presentFragment(ql6Var2);
                        ql6Var2.j0(360928);
                        ql6Var2.i0(32768);
                        break;
                    case 2:
                        ql6 ql6Var3 = new ql6();
                        eVar2.presentFragment(ql6Var3);
                        ql6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        ql6 ql6Var4 = new ql6();
                        eVar2.presentFragment(ql6Var4);
                        ql6Var4.i0(1024);
                        break;
                    case 5:
                        ql6 ql6Var5 = new ql6();
                        eVar2.presentFragment(ql6Var5);
                        ql6Var5.i0(2048);
                        break;
                    case 6:
                        ql6 ql6Var6 = new ql6();
                        eVar2.presentFragment(ql6Var6);
                        while (true) {
                            ArrayList arrayList = ql6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((kl6) arrayList.get(i)).f) {
                                ql6Var6.b.k1(new qi(ql6Var6, i, (byte) 11));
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
                        g31.u(eVar2.getParentActivity(), qo6.M0(2131743689, null));
                        break;
                    case 13:
                        g31.u(eVar2.getParentActivity(), qo6.M0(2131746347, null));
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
                        ql6 ql6Var7 = new ql6();
                        eVar2.presentFragment(ql6Var7);
                        ql6Var7.j0(3);
                        ql6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        u49 u49Var = new u49();
                        u49Var.getMessagesController().H0(true);
                        eVar2.presentFragment(u49Var);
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
        l99Var150.h = "tg://settings/power-saving/transitions";
        final byte b117 = 7;
        l99 l99Var151 = new l99(400, qo6.L0(2131748696), R.drawable.msg2_language, new Runnable() { // from class: h99
            @Override // java.lang.Runnable
            public final void run() {
                byte b422 = b117;
                int i = 0;
                e eVar2 = eVar;
                switch (b422) {
                    case 0:
                        ql6 ql6Var = new ql6();
                        eVar2.presentFragment(ql6Var);
                        ql6Var.j0(360928);
                        ql6Var.i0(256);
                        break;
                    case 1:
                        ql6 ql6Var2 = new ql6();
                        eVar2.presentFragment(ql6Var2);
                        ql6Var2.j0(360928);
                        ql6Var2.i0(32768);
                        break;
                    case 2:
                        ql6 ql6Var3 = new ql6();
                        eVar2.presentFragment(ql6Var3);
                        ql6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        ql6 ql6Var4 = new ql6();
                        eVar2.presentFragment(ql6Var4);
                        ql6Var4.i0(1024);
                        break;
                    case 5:
                        ql6 ql6Var5 = new ql6();
                        eVar2.presentFragment(ql6Var5);
                        ql6Var5.i0(2048);
                        break;
                    case 6:
                        ql6 ql6Var6 = new ql6();
                        eVar2.presentFragment(ql6Var6);
                        while (true) {
                            ArrayList arrayList = ql6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((kl6) arrayList.get(i)).f) {
                                ql6Var6.b.k1(new qi(ql6Var6, i, (byte) 11));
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
                        g31.u(eVar2.getParentActivity(), qo6.M0(2131743689, null));
                        break;
                    case 13:
                        g31.u(eVar2.getParentActivity(), qo6.M0(2131746347, null));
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
                        ql6 ql6Var7 = new ql6();
                        eVar2.presentFragment(ql6Var7);
                        ql6Var7.j0(3);
                        ql6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        u49 u49Var = new u49();
                        u49Var.getMessagesController().H0(true);
                        eVar2.presentFragment(u49Var);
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
        l99Var151.h = "tg://settings/language";
        final byte b118 = 8;
        l99 l99Var152 = new l99(405, qo6.L0(2131744883), qo6.L0(2131748696), R.drawable.msg2_language, new Runnable() { // from class: h99
            @Override // java.lang.Runnable
            public final void run() {
                byte b422 = b118;
                int i = 0;
                e eVar2 = eVar;
                switch (b422) {
                    case 0:
                        ql6 ql6Var = new ql6();
                        eVar2.presentFragment(ql6Var);
                        ql6Var.j0(360928);
                        ql6Var.i0(256);
                        break;
                    case 1:
                        ql6 ql6Var2 = new ql6();
                        eVar2.presentFragment(ql6Var2);
                        ql6Var2.j0(360928);
                        ql6Var2.i0(32768);
                        break;
                    case 2:
                        ql6 ql6Var3 = new ql6();
                        eVar2.presentFragment(ql6Var3);
                        ql6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        ql6 ql6Var4 = new ql6();
                        eVar2.presentFragment(ql6Var4);
                        ql6Var4.i0(1024);
                        break;
                    case 5:
                        ql6 ql6Var5 = new ql6();
                        eVar2.presentFragment(ql6Var5);
                        ql6Var5.i0(2048);
                        break;
                    case 6:
                        ql6 ql6Var6 = new ql6();
                        eVar2.presentFragment(ql6Var6);
                        while (true) {
                            ArrayList arrayList = ql6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((kl6) arrayList.get(i)).f) {
                                ql6Var6.b.k1(new qi(ql6Var6, i, (byte) 11));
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
                        g31.u(eVar2.getParentActivity(), qo6.M0(2131743689, null));
                        break;
                    case 13:
                        g31.u(eVar2.getParentActivity(), qo6.M0(2131746347, null));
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
                        ql6 ql6Var7 = new ql6();
                        eVar2.presentFragment(ql6Var7);
                        ql6Var7.j0(3);
                        ql6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        u49 u49Var = new u49();
                        u49Var.getMessagesController().H0(true);
                        eVar2.presentFragment(u49Var);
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
        l99Var152.h = "tg://settings/language/show-button";
        if (kq7.w1(currentAccount).o4.t()) {
            final byte b119 = 10;
            l99 l99Var153 = new l99(406, qo6.L0(2131751281), qo6.L0(2131748696), R.drawable.msg2_language, new Runnable() { // from class: h99
                @Override // java.lang.Runnable
                public final void run() {
                    byte b422 = b119;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b422) {
                        case 0:
                            ql6 ql6Var = new ql6();
                            eVar2.presentFragment(ql6Var);
                            ql6Var.j0(360928);
                            ql6Var.i0(256);
                            break;
                        case 1:
                            ql6 ql6Var2 = new ql6();
                            eVar2.presentFragment(ql6Var2);
                            ql6Var2.j0(360928);
                            ql6Var2.i0(32768);
                            break;
                        case 2:
                            ql6 ql6Var3 = new ql6();
                            eVar2.presentFragment(ql6Var3);
                            ql6Var3.i0(512);
                            break;
                        case 3:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 4:
                            ql6 ql6Var4 = new ql6();
                            eVar2.presentFragment(ql6Var4);
                            ql6Var4.i0(1024);
                            break;
                        case 5:
                            ql6 ql6Var5 = new ql6();
                            eVar2.presentFragment(ql6Var5);
                            ql6Var5.i0(2048);
                            break;
                        case 6:
                            ql6 ql6Var6 = new ql6();
                            eVar2.presentFragment(ql6Var6);
                            while (true) {
                                ArrayList arrayList = ql6Var6.s;
                                if (i >= arrayList.size()) {
                                    break;
                                } else if (((kl6) arrayList.get(i)).f) {
                                    ql6Var6.b.k1(new qi(ql6Var6, i, (byte) 11));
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
                            g31.u(eVar2.getParentActivity(), qo6.M0(2131743689, null));
                            break;
                        case 13:
                            g31.u(eVar2.getParentActivity(), qo6.M0(2131746347, null));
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
                            ql6 ql6Var7 = new ql6();
                            eVar2.presentFragment(ql6Var7);
                            ql6Var7.j0(3);
                            ql6Var7.i0(2);
                            break;
                        case 20:
                            eVar2.presentFragment(new x8(3));
                            break;
                        case 21:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            break;
                        case 22:
                            u49 u49Var = new u49();
                            u49Var.getMessagesController().H0(true);
                            eVar2.presentFragment(u49Var);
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
            l99Var153.h = "tg://settings/language/do-not-translate";
            l99Var43 = l99Var153;
        }
        final byte b120 = 11;
        l99 l99Var154 = new l99(402, qo6.L0(2131753939), qo6.L0(2131745035), R.drawable.msg2_help, new Runnable() { // from class: h99
            @Override // java.lang.Runnable
            public final void run() {
                byte b422 = b120;
                int i = 0;
                e eVar2 = eVar;
                switch (b422) {
                    case 0:
                        ql6 ql6Var = new ql6();
                        eVar2.presentFragment(ql6Var);
                        ql6Var.j0(360928);
                        ql6Var.i0(256);
                        break;
                    case 1:
                        ql6 ql6Var2 = new ql6();
                        eVar2.presentFragment(ql6Var2);
                        ql6Var2.j0(360928);
                        ql6Var2.i0(32768);
                        break;
                    case 2:
                        ql6 ql6Var3 = new ql6();
                        eVar2.presentFragment(ql6Var3);
                        ql6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        ql6 ql6Var4 = new ql6();
                        eVar2.presentFragment(ql6Var4);
                        ql6Var4.i0(1024);
                        break;
                    case 5:
                        ql6 ql6Var5 = new ql6();
                        eVar2.presentFragment(ql6Var5);
                        ql6Var5.i0(2048);
                        break;
                    case 6:
                        ql6 ql6Var6 = new ql6();
                        eVar2.presentFragment(ql6Var6);
                        while (true) {
                            ArrayList arrayList = ql6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((kl6) arrayList.get(i)).f) {
                                ql6Var6.b.k1(new qi(ql6Var6, i, (byte) 11));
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
                        g31.u(eVar2.getParentActivity(), qo6.M0(2131743689, null));
                        break;
                    case 13:
                        g31.u(eVar2.getParentActivity(), qo6.M0(2131746347, null));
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
                        ql6 ql6Var7 = new ql6();
                        eVar2.presentFragment(ql6Var7);
                        ql6Var7.j0(3);
                        ql6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        u49 u49Var = new u49();
                        u49Var.getMessagesController().H0(true);
                        eVar2.presentFragment(u49Var);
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
        l99Var154.h = "tg://settings/ask-question";
        final byte b121 = 12;
        l99 l99Var155 = new l99(403, qo6.L0(2131743691), qo6.L0(2131745035), R.drawable.msg2_help, new Runnable() { // from class: h99
            @Override // java.lang.Runnable
            public final void run() {
                byte b422 = b121;
                int i = 0;
                e eVar2 = eVar;
                switch (b422) {
                    case 0:
                        ql6 ql6Var = new ql6();
                        eVar2.presentFragment(ql6Var);
                        ql6Var.j0(360928);
                        ql6Var.i0(256);
                        break;
                    case 1:
                        ql6 ql6Var2 = new ql6();
                        eVar2.presentFragment(ql6Var2);
                        ql6Var2.j0(360928);
                        ql6Var2.i0(32768);
                        break;
                    case 2:
                        ql6 ql6Var3 = new ql6();
                        eVar2.presentFragment(ql6Var3);
                        ql6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        ql6 ql6Var4 = new ql6();
                        eVar2.presentFragment(ql6Var4);
                        ql6Var4.i0(1024);
                        break;
                    case 5:
                        ql6 ql6Var5 = new ql6();
                        eVar2.presentFragment(ql6Var5);
                        ql6Var5.i0(2048);
                        break;
                    case 6:
                        ql6 ql6Var6 = new ql6();
                        eVar2.presentFragment(ql6Var6);
                        while (true) {
                            ArrayList arrayList = ql6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((kl6) arrayList.get(i)).f) {
                                ql6Var6.b.k1(new qi(ql6Var6, i, (byte) 11));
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
                        g31.u(eVar2.getParentActivity(), qo6.M0(2131743689, null));
                        break;
                    case 13:
                        g31.u(eVar2.getParentActivity(), qo6.M0(2131746347, null));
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
                        ql6 ql6Var7 = new ql6();
                        eVar2.presentFragment(ql6Var7);
                        ql6Var7.j0(3);
                        ql6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        u49 u49Var = new u49();
                        u49Var.getMessagesController().H0(true);
                        eVar2.presentFragment(u49Var);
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
        l99Var155.h = "tg://settings/faq";
        final byte b122 = 13;
        l99 l99Var156 = new l99(404, qo6.L0(2131746349), qo6.L0(2131745035), R.drawable.msg2_help, new Runnable() { // from class: h99
            @Override // java.lang.Runnable
            public final void run() {
                byte b422 = b122;
                int i = 0;
                e eVar2 = eVar;
                switch (b422) {
                    case 0:
                        ql6 ql6Var = new ql6();
                        eVar2.presentFragment(ql6Var);
                        ql6Var.j0(360928);
                        ql6Var.i0(256);
                        break;
                    case 1:
                        ql6 ql6Var2 = new ql6();
                        eVar2.presentFragment(ql6Var2);
                        ql6Var2.j0(360928);
                        ql6Var2.i0(32768);
                        break;
                    case 2:
                        ql6 ql6Var3 = new ql6();
                        eVar2.presentFragment(ql6Var3);
                        ql6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        ql6 ql6Var4 = new ql6();
                        eVar2.presentFragment(ql6Var4);
                        ql6Var4.i0(1024);
                        break;
                    case 5:
                        ql6 ql6Var5 = new ql6();
                        eVar2.presentFragment(ql6Var5);
                        ql6Var5.i0(2048);
                        break;
                    case 6:
                        ql6 ql6Var6 = new ql6();
                        eVar2.presentFragment(ql6Var6);
                        while (true) {
                            ArrayList arrayList = ql6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((kl6) arrayList.get(i)).f) {
                                ql6Var6.b.k1(new qi(ql6Var6, i, (byte) 11));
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
                        g31.u(eVar2.getParentActivity(), qo6.M0(2131743689, null));
                        break;
                    case 13:
                        g31.u(eVar2.getParentActivity(), qo6.M0(2131746347, null));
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
                        ql6 ql6Var7 = new ql6();
                        eVar2.presentFragment(ql6Var7);
                        ql6Var7.j0(3);
                        ql6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        u49 u49Var = new u49();
                        u49Var.getMessagesController().H0(true);
                        eVar2.presentFragment(u49Var);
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
        l99Var156.h = "tg://settings/privacy-policy";
        return new l99[]{l99Var23, l99Var24, l99Var25, l99Var26, l99Var27, l99Var28, l99Var29, l99Var30, l99Var31, l99Var32, l99Var33, l99Var34, l99Var35, l99Var36, l99Var37, l99Var38, l99Var39, l99Var, l99Var41, l99Var42, l99Var2, l99Var44, l99Var45, l99Var46, l99Var47, l99Var48, l99Var49, l99Var50, l99Var51, l99Var52, l99Var3, l99Var4, l99Var54, l99Var55, l99Var56, l99Var57, l99Var58, l99Var59, l99Var60, l99Var61, l99Var62, l99Var63, l99Var64, l99Var65, l99Var66, l99Var67, l99Var68, l99Var69, l99Var70, l99Var71, l99Var72, l99Var73, l99Var74, l99Var75, l99Var76, l99Var77, l99Var78, l99Var79, l99Var80, l99Var81, l99Var82, l99Var83, l99Var84, l99Var85, l99Var86, l99Var87, l99Var88, l99Var89, l99Var90, l99Var91, l99Var92, l99Var93, l99Var94, l99Var95, l99Var96, l99Var97, l99Var98, l99Var99, l99Var100, l99Var101, l99Var102, l99Var103, l99Var104, l99Var105, l99Var106, l99Var107, l99Var108, l99Var109, l99Var110, l99Var111, l99Var112, l99Var113, l99Var114, l99Var115, l99Var116, l99Var117, l99Var118, l99Var119, l99Var120, l99Var121, l99Var122, l99Var6, l99Var124, l99Var7, l99Var126, l99Var8, l99Var128, l99Var129, l99Var130, l99Var131, l99Var5, l99Var9, l99Var133, l99Var10, l99Var11, l99Var12, l99Var13, l99Var14, l99Var15, l99Var16, l99Var17, l99Var18, l99Var19, l99Var20, l99Var21, l99Var134, l99Var135, l99Var136, l99Var137, l99Var138, l99Var139, l99Var140, l99Var141, l99Var142, l99Var143, l99Var144, l99Var145, l99Var22, l99Var146, l99Var147, l99Var148, l99Var149, l99Var150, l99Var151, l99Var152, l99Var43, l99Var154, l99Var155, l99Var156};
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        return pp9Var.f == 0;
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
            kl4.v(1, arrayList);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Object obj2 = arrayList.get(i);
            if (obj2 instanceof l99) {
                ((l99) obj2).g = i;
            } else if (obj2 instanceof xp7) {
                ((xp7) obj2).d = i;
            }
            linkedHashSet.add(obj2.toString());
        }
        kq7.g1().edit().putStringSet("settingsSearchRecent2", linkedHashSet).commit();
    }

    public final void H() {
        int i = this.f;
        TLRPC.WebPage webPage = kq7.w1(i).o2;
        this.I = webPage;
        if (webPage != null) {
            this.d.addAll(kq7.w1(i).n2);
        }
        if (this.I != null || this.J) {
            return;
        }
        this.J = true;
        s8d s8dVar = new s8d();
        s8dVar.url = qo6.M0(2131743689, null);
        s8dVar.hash = 0;
        ConnectionsManager.getInstance(i).sendRequest(s8dVar, new lk5(this, (byte) 21));
    }

    public final void J(String str) {
        this.H = str;
        if (this.y != null) {
            Utilities.g.a(this.y);
            this.y = null;
        }
        if (!TextUtils.isEmpty(str)) {
            jv3 jv3Var = Utilities.g;
            g49 g49Var = new g49(this, str, (byte) 21);
            this.y = g49Var;
            jv3Var.c(g49Var, 300L);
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
                ((ProfileActivity) this.e).S.d.setText(qo6.M0(2131745033, null));
            } catch (Exception e) {
                mk4.g(e, true);
            }
        }
        f();
    }

    public final void K() {
        String[] strArr;
        l99 l99Var;
        HashMap hashMap = new HashMap();
        int i = 0;
        while (true) {
            l99[] l99VarArr = this.c;
            if (i >= l99VarArr.length) {
                break;
            }
            l99 l99Var2 = l99VarArr[i];
            if (l99Var2 != null) {
                hashMap.put(Integer.valueOf(l99Var2.f), this.c[i]);
            }
            i++;
        }
        Set<String> stringSet = kq7.g1().getStringSet("settingsSearchRecent2", null);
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
                        xp7 xp7Var = new xp7(readString, strArr, serializedData.readString(false));
                        xp7Var.d = readInt32;
                        arrayList.add(xp7Var);
                    } else if (readInt322 == 1 && (l99Var = (l99) hashMap.get(Integer.valueOf(serializedData.readInt32(false)))) != null && G(this.f, l99Var.f)) {
                        l99Var.g = readInt32;
                        arrayList.add(l99Var);
                    }
                } catch (Exception unused) {
                }
            }
        }
        Collections.sort(arrayList, new sv7(this, (byte) 12));
    }

    @Override // to9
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

    @Override // to9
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

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        int i2 = pp9Var.f;
        View view = pp9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                ((mh5) view).setText(qo6.M0(2131745038, null));
                return;
            } else {
                if (i2 == 2) {
                    ((or5) view).setText(qo6.M0(2131745025, null));
                    return;
                }
                return;
            }
        }
        uua uuaVar = (uua) view;
        if (this.x) {
            int size = this.r.size();
            ArrayList arrayList = this.r;
            if (i >= size) {
                int l = sw2.l(1, i, arrayList);
                uuaVar.a((CharSequence) this.n.get(this.r.size() + l), ((xp7) this.s.get(l)).b, true, l < this.r.size() - 1);
                return;
            } else {
                l99 l99Var = (l99) arrayList.get(i);
                l99 l99Var2 = i > 0 ? (l99) this.r.get(i - 1) : null;
                uuaVar.b((CharSequence) this.n.get(i), l99Var.d, (l99Var2 == null || l99Var2.e != l99Var.e) ? l99Var.e : 0, i < this.r.size() - 1);
                return;
            }
        }
        ArrayList arrayList2 = this.w;
        if (!arrayList2.isEmpty()) {
            i--;
        }
        if (i >= arrayList2.size()) {
            int l2 = sw2.l(1, i, arrayList2);
            xp7 xp7Var = (xp7) this.d.get(l2);
            uuaVar.a(xp7Var.a, xp7Var.b, true, l2 < arrayList2.size() - 1);
            return;
        }
        Object obj = arrayList2.get(i);
        if (obj instanceof l99) {
            l99 l99Var3 = (l99) obj;
            uuaVar.a(l99Var3.a, l99Var3.d, false, i < arrayList2.size() - 1);
        } else if (obj instanceof xp7) {
            xp7 xp7Var2 = (xp7) obj;
            uuaVar.a(xp7Var2.a, xp7Var2.b, true, i < arrayList2.size() - 1);
        }
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        Context context = this.h;
        View or5Var = i != 0 ? i != 1 ? new or5(context, 16) : new mh5(context, null) : new uua(context);
        or5Var.setLayoutParams(new bp9(-1, -2));
        return new yn9(or5Var);
    }
}
