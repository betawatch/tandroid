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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class au8 extends z79 {
    public String H;
    public xcd I;
    public boolean J;
    public zt8[] c;
    public final e e;
    public final int f;
    public final Context h;
    public boolean x;
    public xo8 y;
    public final ArrayList d = new ArrayList();
    public ArrayList n = new ArrayList();
    public ArrayList r = new ArrayList();
    public ArrayList s = new ArrayList();
    public final ArrayList w = new ArrayList();

    public au8(e eVar, Context context) {
        this.e = eVar;
        this.f = eVar.getCurrentAccount();
        this.h = context;
        this.c = I(eVar);
        K();
    }

    public static boolean F(int i, int i2) {
        if (!rd7.w1(i).R3() || yhf.h(i).p()) {
            return i2 == -1 || rd7.w1(i).J0.get(i2, -1) != -1;
        }
        return false;
    }

    public static boolean G(int i, int i2) {
        if (i2 < 1000 || i2 > 1009) {
            return true;
        }
        if (DictationAsr.T(i)) {
            return i2 != 1006 || DictationAsr.s();
        }
        return false;
    }

    public static zt8[] I(final e eVar) {
        zt8 zt8Var;
        zt8 zt8Var2;
        zt8 zt8Var3;
        zt8 zt8Var4;
        zt8 zt8Var5;
        zt8 zt8Var6;
        zt8 zt8Var7;
        zt8 zt8Var8;
        zt8 zt8Var9;
        final byte b;
        zt8 zt8Var10;
        final byte b2;
        zt8 zt8Var11;
        zt8 zt8Var12;
        zt8 zt8Var13;
        zt8 zt8Var14;
        zt8 zt8Var15;
        zt8 zt8Var16;
        zt8 zt8Var17;
        zt8 zt8Var18;
        zt8 zt8Var19;
        zt8 zt8Var20;
        zt8 zt8Var21;
        zt8 zt8Var22;
        final int currentAccount = eVar.getCurrentAccount();
        final byte b3 = 21;
        zt8 zt8Var23 = new zt8(500, md6.L0(2131751187), 0, new xo8(eVar, eVar.getResourceProvider(), b3));
        final byte b4 = 20;
        zt8 zt8Var24 = new zt8(501, md6.L0(2131752480), 0, new Runnable() { // from class: vt8
            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b4;
                int i = 0;
                e eVar2 = eVar;
                switch (b5) {
                    case 0:
                        x96 x96Var = new x96();
                        eVar2.presentFragment(x96Var);
                        x96Var.h0(360928);
                        x96Var.g0(256);
                        break;
                    case 1:
                        x96 x96Var2 = new x96();
                        eVar2.presentFragment(x96Var2);
                        x96Var2.h0(360928);
                        x96Var2.g0(32768);
                        break;
                    case 2:
                        x96 x96Var3 = new x96();
                        eVar2.presentFragment(x96Var3);
                        x96Var3.g0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        x96 x96Var4 = new x96();
                        eVar2.presentFragment(x96Var4);
                        x96Var4.g0(1024);
                        break;
                    case 5:
                        x96 x96Var5 = new x96();
                        eVar2.presentFragment(x96Var5);
                        x96Var5.g0(2048);
                        break;
                    case 6:
                        x96 x96Var6 = new x96();
                        eVar2.presentFragment(x96Var6);
                        while (true) {
                            ArrayList arrayList = x96Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((r96) arrayList.get(i)).f) {
                                x96Var6.b.k1(new ri(x96Var6, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        yte yteVar = new yte();
                        yteVar.n = (byte) 4;
                        yteVar.j0();
                        eVar2.presentFragment(yteVar);
                        break;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 11:
                        eVar2.showDialog(sk.R(eVar2, null));
                        break;
                    case 12:
                        i4h.u(eVar2.getParentActivity(), md6.M0(2131743591, null));
                        break;
                    case 13:
                        i4h.u(eVar2.getParentActivity(), md6.M0(2131746314, null));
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
                        x96 x96Var7 = new x96();
                        eVar2.presentFragment(x96Var7);
                        x96Var7.h0(3);
                        x96Var7.g0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        up8 up8Var = new up8();
                        up8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(up8Var);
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
        zt8Var24.h = "tg://settings/edit/change-number";
        final byte b5 = 2;
        zt8 zt8Var25 = new zt8(502, md6.L0(2131754461), 0, new Runnable() { // from class: xt8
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
                        eVar2.presentFragment(new b81());
                        return;
                    case 20:
                        eVar2.presentFragment(new b81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new b81());
                        return;
                    case 23:
                        eVar2.presentFragment(new b81());
                        return;
                    case 24:
                        eVar2.presentFragment(new i83());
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
                    } else if (yhf.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new pj6(i));
                }
            }
        });
        zt8Var25.h = "tg://settings/edit/add-account";
        final byte b6 = 13;
        zt8 zt8Var26 = new zt8(1, md6.L0(2131747454), R.drawable.msg_notifications, new Runnable() { // from class: xt8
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
                        eVar2.presentFragment(new b81());
                        return;
                    case 20:
                        eVar2.presentFragment(new b81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new b81());
                        return;
                    case 23:
                        eVar2.presentFragment(new b81());
                        return;
                    case 24:
                        eVar2.presentFragment(new i83());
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
                    } else if (yhf.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new pj6(i));
                }
            }
        });
        zt8Var26.h = "tg://settings/notifications";
        final byte b7 = 25;
        zt8 zt8Var27 = new zt8(2, md6.L0(2131747410), md6.L0(2131747454), R.drawable.msg_notifications, new Runnable() { // from class: xt8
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
                        eVar2.presentFragment(new b81());
                        return;
                    case 20:
                        eVar2.presentFragment(new b81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new b81());
                        return;
                    case 23:
                        eVar2.presentFragment(new b81());
                        return;
                    case 24:
                        eVar2.presentFragment(new i83());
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
                    } else if (yhf.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new pj6(i));
                }
            }
        });
        zt8Var27.h = "tg://settings/notifications/private-chats";
        zt8 zt8Var28 = new zt8(3, md6.L0(2131747439), md6.L0(2131747454), R.drawable.msg_notifications, new qh0(eVar, (byte) 11));
        zt8Var28.h = "tg://settings/notifications/groups";
        zt8 zt8Var29 = new zt8(4, md6.L0(2131747453), md6.L0(2131747454), R.drawable.msg_notifications, new qh0(eVar, (byte) 23));
        zt8Var29.h = "tg://settings/notifications/channels";
        final byte b8 = 5;
        zt8 zt8Var30 = new zt8(5, md6.L0(2131742625), "callsSectionRow", md6.L0(2131747454), R.drawable.msg_notifications, new Runnable() { // from class: tt8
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
                        dja.r(0, eVar2);
                        break;
                    case 3:
                        dja.r(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new ena());
                        break;
                    case 15:
                        eVar2.presentFragment(new ena());
                        break;
                    case 16:
                        eVar2.presentFragment(new ena());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        ena enaVar = new ena();
                        enaVar.w = (byte) 6;
                        enaVar.n0();
                        eVar2.presentFragment(enaVar);
                        break;
                    case 19:
                        ena enaVar2 = new ena();
                        enaVar2.w = (byte) 2;
                        enaVar2.n0();
                        eVar2.presentFragment(enaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        ena enaVar3 = new ena();
                        enaVar3.w = (byte) 1;
                        enaVar3.n0();
                        eVar2.presentFragment(enaVar3);
                        break;
                    case 22:
                        ena enaVar4 = new ena();
                        enaVar4.w = (byte) 4;
                        enaVar4.n0();
                        eVar2.presentFragment(enaVar4);
                        break;
                    case 23:
                        ena enaVar5 = new ena();
                        enaVar5.w = (byte) 3;
                        enaVar5.n0();
                        eVar2.presentFragment(enaVar5);
                        break;
                    case 24:
                        ena enaVar6 = new ena();
                        enaVar6.w = (byte) 10;
                        enaVar6.n0();
                        eVar2.presentFragment(enaVar6);
                        break;
                    case 25:
                        ena enaVar7 = new ena();
                        enaVar7.w = (byte) 11;
                        enaVar7.n0();
                        eVar2.presentFragment(enaVar7);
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
        zt8 zt8Var31 = new zt8(6, md6.L0(2131753687), "badgeNumberSection", md6.L0(2131747454), R.drawable.msg_notifications, new Runnable() { // from class: tt8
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
                        dja.r(0, eVar2);
                        break;
                    case 3:
                        dja.r(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new ena());
                        break;
                    case 15:
                        eVar2.presentFragment(new ena());
                        break;
                    case 16:
                        eVar2.presentFragment(new ena());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        ena enaVar = new ena();
                        enaVar.w = (byte) 6;
                        enaVar.n0();
                        eVar2.presentFragment(enaVar);
                        break;
                    case 19:
                        ena enaVar2 = new ena();
                        enaVar2.w = (byte) 2;
                        enaVar2.n0();
                        eVar2.presentFragment(enaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        ena enaVar3 = new ena();
                        enaVar3.w = (byte) 1;
                        enaVar3.n0();
                        eVar2.presentFragment(enaVar3);
                        break;
                    case 22:
                        ena enaVar4 = new ena();
                        enaVar4.w = (byte) 4;
                        enaVar4.n0();
                        eVar2.presentFragment(enaVar4);
                        break;
                    case 23:
                        ena enaVar5 = new ena();
                        enaVar5.w = (byte) 3;
                        enaVar5.n0();
                        eVar2.presentFragment(enaVar5);
                        break;
                    case 24:
                        ena enaVar6 = new ena();
                        enaVar6.w = (byte) 10;
                        enaVar6.n0();
                        eVar2.presentFragment(enaVar6);
                        break;
                    case 25:
                        ena enaVar7 = new ena();
                        enaVar7.w = (byte) 11;
                        enaVar7.n0();
                        eVar2.presentFragment(enaVar7);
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
        zt8 zt8Var32 = new zt8(7, md6.L0(2131748861), "inappSectionRow", md6.L0(2131747454), R.drawable.msg_notifications, new Runnable() { // from class: tt8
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
                        dja.r(0, eVar2);
                        break;
                    case 3:
                        dja.r(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new ena());
                        break;
                    case 15:
                        eVar2.presentFragment(new ena());
                        break;
                    case 16:
                        eVar2.presentFragment(new ena());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        ena enaVar = new ena();
                        enaVar.w = (byte) 6;
                        enaVar.n0();
                        eVar2.presentFragment(enaVar);
                        break;
                    case 19:
                        ena enaVar2 = new ena();
                        enaVar2.w = (byte) 2;
                        enaVar2.n0();
                        eVar2.presentFragment(enaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        ena enaVar3 = new ena();
                        enaVar3.w = (byte) 1;
                        enaVar3.n0();
                        eVar2.presentFragment(enaVar3);
                        break;
                    case 22:
                        ena enaVar4 = new ena();
                        enaVar4.w = (byte) 4;
                        enaVar4.n0();
                        eVar2.presentFragment(enaVar4);
                        break;
                    case 23:
                        ena enaVar5 = new ena();
                        enaVar5.w = (byte) 3;
                        enaVar5.n0();
                        eVar2.presentFragment(enaVar5);
                        break;
                    case 24:
                        ena enaVar6 = new ena();
                        enaVar6.w = (byte) 10;
                        enaVar6.n0();
                        eVar2.presentFragment(enaVar6);
                        break;
                    case 25:
                        ena enaVar7 = new ena();
                        enaVar7.w = (byte) 11;
                        enaVar7.n0();
                        eVar2.presentFragment(enaVar7);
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
        zt8 zt8Var33 = new zt8(8, md6.L0(2131751713), "contactJoinedRow", md6.L0(2131747454), R.drawable.msg_notifications, new qh0(eVar, (byte) 28));
        zt8Var33.h = "tg://settings/notifications/new-contacts";
        final byte b11 = 9;
        zt8 zt8Var34 = new zt8(9, md6.L0(2131746759), "pinnedMessageRow", md6.L0(2131747454), R.drawable.msg_notifications, new Runnable() { // from class: ut8
            @Override // java.lang.Runnable
            public final void run() {
                byte b12 = b11;
                e eVar2 = eVar;
                switch (b12) {
                    case 0:
                        gn8 gn8Var = new gn8(eVar2, 0, false);
                        gn8Var.B0();
                        eVar2.showDialog(gn8Var);
                        break;
                    case 1:
                        gn8 gn8Var2 = new gn8(eVar2, 11, false);
                        gn8Var2.B0();
                        eVar2.showDialog(gn8Var2);
                        break;
                    case 2:
                        gn8 gn8Var3 = new gn8(eVar2, 1, false);
                        gn8Var3.B0();
                        eVar2.showDialog(gn8Var3);
                        break;
                    case 3:
                        gn8 gn8Var4 = new gn8(eVar2, 2, false);
                        gn8Var4.B0();
                        eVar2.showDialog(gn8Var4);
                        break;
                    case 4:
                        gn8 gn8Var5 = new gn8(eVar2, 8, false);
                        gn8Var5.B0();
                        eVar2.showDialog(gn8Var5);
                        break;
                    case 5:
                        gn8 gn8Var6 = new gn8(eVar2, 3, false);
                        gn8Var6.B0();
                        eVar2.showDialog(gn8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        gn8 gn8Var7 = new gn8(eVar2, 4, false);
                        gn8Var7.B0();
                        eVar2.showDialog(gn8Var7);
                        break;
                    case 8:
                        gn8 gn8Var8 = new gn8(eVar2, 5, false);
                        gn8Var8.B0();
                        eVar2.showDialog(gn8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        gn8 gn8Var9 = new gn8(eVar2, 9, false);
                        gn8Var9.B0();
                        eVar2.showDialog(gn8Var9);
                        break;
                    case 11:
                        gn8 gn8Var10 = new gn8(eVar2, 6, false);
                        gn8Var10.B0();
                        eVar2.showDialog(gn8Var10);
                        break;
                    case 12:
                        gn8 gn8Var11 = new gn8(eVar2, 7, false);
                        gn8Var11.B0();
                        eVar2.showDialog(gn8Var11);
                        break;
                    case 13:
                        gn8 gn8Var12 = new gn8(eVar2, 10, false);
                        gn8Var12.B0();
                        eVar2.showDialog(gn8Var12);
                        break;
                    case 14:
                        gn8 gn8Var13 = new gn8(eVar2, 12, false);
                        gn8Var13.B0();
                        eVar2.showDialog(gn8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new x96());
                        break;
                    case 16:
                        x96 x96Var = new x96();
                        eVar2.presentFragment(x96Var);
                        x96Var.g0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new tt(0));
                        break;
                    case 18:
                        x96 x96Var2 = new x96();
                        eVar2.presentFragment(x96Var2);
                        x96Var2.h0(3);
                        x96Var2.g0(1);
                        break;
                    case 19:
                        x96 x96Var3 = new x96();
                        eVar2.presentFragment(x96Var3);
                        x96Var3.h0(3);
                        x96Var3.g0(2);
                        break;
                    case 20:
                        x96 x96Var4 = new x96();
                        eVar2.presentFragment(x96Var4);
                        x96Var4.g0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        x96 x96Var5 = new x96();
                        eVar2.presentFragment(x96Var5);
                        x96Var5.h0(28700);
                        x96Var5.g0(16388);
                        break;
                    case 23:
                        x96 x96Var6 = new x96();
                        eVar2.presentFragment(x96Var6);
                        x96Var6.h0(28700);
                        x96Var6.g0(8200);
                        break;
                    case 24:
                        x96 x96Var7 = new x96();
                        eVar2.presentFragment(x96Var7);
                        x96Var7.h0(28700);
                        x96Var7.g0(4112);
                        break;
                    case 25:
                        x96 x96Var8 = new x96();
                        eVar2.presentFragment(x96Var8);
                        x96Var8.g0(360928);
                        break;
                    case 26:
                        x96 x96Var9 = new x96();
                        eVar2.presentFragment(x96Var9);
                        x96Var9.h0(360928);
                        x96Var9.g0(32);
                        break;
                    case 27:
                        x96 x96Var10 = new x96();
                        eVar2.presentFragment(x96Var10);
                        x96Var10.h0(360928);
                        x96Var10.g0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new tt(1));
                        break;
                    default:
                        x96 x96Var11 = new x96();
                        eVar2.presentFragment(x96Var11);
                        x96Var11.h0(360928);
                        x96Var11.g0(128);
                        break;
                }
            }
        });
        zt8Var34.h = "tg://settings/notifications/pinned-messages";
        zt8 zt8Var35 = new zt8(10, md6.L0(2131745640), "resetNotificationsRow", md6.L0(2131747454), R.drawable.msg_notifications, new Runnable() { // from class: ut8
            @Override // java.lang.Runnable
            public final void run() {
                byte b12 = b3;
                e eVar2 = eVar;
                switch (b12) {
                    case 0:
                        gn8 gn8Var = new gn8(eVar2, 0, false);
                        gn8Var.B0();
                        eVar2.showDialog(gn8Var);
                        break;
                    case 1:
                        gn8 gn8Var2 = new gn8(eVar2, 11, false);
                        gn8Var2.B0();
                        eVar2.showDialog(gn8Var2);
                        break;
                    case 2:
                        gn8 gn8Var3 = new gn8(eVar2, 1, false);
                        gn8Var3.B0();
                        eVar2.showDialog(gn8Var3);
                        break;
                    case 3:
                        gn8 gn8Var4 = new gn8(eVar2, 2, false);
                        gn8Var4.B0();
                        eVar2.showDialog(gn8Var4);
                        break;
                    case 4:
                        gn8 gn8Var5 = new gn8(eVar2, 8, false);
                        gn8Var5.B0();
                        eVar2.showDialog(gn8Var5);
                        break;
                    case 5:
                        gn8 gn8Var6 = new gn8(eVar2, 3, false);
                        gn8Var6.B0();
                        eVar2.showDialog(gn8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        gn8 gn8Var7 = new gn8(eVar2, 4, false);
                        gn8Var7.B0();
                        eVar2.showDialog(gn8Var7);
                        break;
                    case 8:
                        gn8 gn8Var8 = new gn8(eVar2, 5, false);
                        gn8Var8.B0();
                        eVar2.showDialog(gn8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        gn8 gn8Var9 = new gn8(eVar2, 9, false);
                        gn8Var9.B0();
                        eVar2.showDialog(gn8Var9);
                        break;
                    case 11:
                        gn8 gn8Var10 = new gn8(eVar2, 6, false);
                        gn8Var10.B0();
                        eVar2.showDialog(gn8Var10);
                        break;
                    case 12:
                        gn8 gn8Var11 = new gn8(eVar2, 7, false);
                        gn8Var11.B0();
                        eVar2.showDialog(gn8Var11);
                        break;
                    case 13:
                        gn8 gn8Var12 = new gn8(eVar2, 10, false);
                        gn8Var12.B0();
                        eVar2.showDialog(gn8Var12);
                        break;
                    case 14:
                        gn8 gn8Var13 = new gn8(eVar2, 12, false);
                        gn8Var13.B0();
                        eVar2.showDialog(gn8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new x96());
                        break;
                    case 16:
                        x96 x96Var = new x96();
                        eVar2.presentFragment(x96Var);
                        x96Var.g0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new tt(0));
                        break;
                    case 18:
                        x96 x96Var2 = new x96();
                        eVar2.presentFragment(x96Var2);
                        x96Var2.h0(3);
                        x96Var2.g0(1);
                        break;
                    case 19:
                        x96 x96Var3 = new x96();
                        eVar2.presentFragment(x96Var3);
                        x96Var3.h0(3);
                        x96Var3.g0(2);
                        break;
                    case 20:
                        x96 x96Var4 = new x96();
                        eVar2.presentFragment(x96Var4);
                        x96Var4.g0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        x96 x96Var5 = new x96();
                        eVar2.presentFragment(x96Var5);
                        x96Var5.h0(28700);
                        x96Var5.g0(16388);
                        break;
                    case 23:
                        x96 x96Var6 = new x96();
                        eVar2.presentFragment(x96Var6);
                        x96Var6.h0(28700);
                        x96Var6.g0(8200);
                        break;
                    case 24:
                        x96 x96Var7 = new x96();
                        eVar2.presentFragment(x96Var7);
                        x96Var7.h0(28700);
                        x96Var7.g0(4112);
                        break;
                    case 25:
                        x96 x96Var8 = new x96();
                        eVar2.presentFragment(x96Var8);
                        x96Var8.g0(360928);
                        break;
                    case 26:
                        x96 x96Var9 = new x96();
                        eVar2.presentFragment(x96Var9);
                        x96Var9.h0(360928);
                        x96Var9.g0(32);
                        break;
                    case 27:
                        x96 x96Var10 = new x96();
                        eVar2.presentFragment(x96Var10);
                        x96Var10.h0(360928);
                        x96Var10.g0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new tt(1));
                        break;
                    default:
                        x96 x96Var11 = new x96();
                        eVar2.presentFragment(x96Var11);
                        x96Var11.h0(360928);
                        x96Var11.g0(128);
                        break;
                }
            }
        });
        zt8Var35.h = "tg://settings/notifications/reset";
        final byte b12 = 3;
        zt8 zt8Var36 = new zt8(11, md6.L0(2131747408), "notificationsServiceRow", md6.L0(2131747454), R.drawable.msg_notifications, new Runnable() { // from class: vt8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b12;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        x96 x96Var = new x96();
                        eVar2.presentFragment(x96Var);
                        x96Var.h0(360928);
                        x96Var.g0(256);
                        break;
                    case 1:
                        x96 x96Var2 = new x96();
                        eVar2.presentFragment(x96Var2);
                        x96Var2.h0(360928);
                        x96Var2.g0(32768);
                        break;
                    case 2:
                        x96 x96Var3 = new x96();
                        eVar2.presentFragment(x96Var3);
                        x96Var3.g0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        x96 x96Var4 = new x96();
                        eVar2.presentFragment(x96Var4);
                        x96Var4.g0(1024);
                        break;
                    case 5:
                        x96 x96Var5 = new x96();
                        eVar2.presentFragment(x96Var5);
                        x96Var5.g0(2048);
                        break;
                    case 6:
                        x96 x96Var6 = new x96();
                        eVar2.presentFragment(x96Var6);
                        while (true) {
                            ArrayList arrayList = x96Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((r96) arrayList.get(i)).f) {
                                x96Var6.b.k1(new ri(x96Var6, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        yte yteVar = new yte();
                        yteVar.n = (byte) 4;
                        yteVar.j0();
                        eVar2.presentFragment(yteVar);
                        break;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 11:
                        eVar2.showDialog(sk.R(eVar2, null));
                        break;
                    case 12:
                        i4h.u(eVar2.getParentActivity(), md6.M0(2131743591, null));
                        break;
                    case 13:
                        i4h.u(eVar2.getParentActivity(), md6.M0(2131746314, null));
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
                        x96 x96Var7 = new x96();
                        eVar2.presentFragment(x96Var7);
                        x96Var7.h0(3);
                        x96Var7.g0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        up8 up8Var = new up8();
                        up8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(up8Var);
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
        zt8 zt8Var37 = new zt8(12, md6.L0(2131747407), "notificationsServiceConnectionRow", md6.L0(2131747454), R.drawable.msg_notifications, new Runnable() { // from class: vt8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b13;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        x96 x96Var = new x96();
                        eVar2.presentFragment(x96Var);
                        x96Var.h0(360928);
                        x96Var.g0(256);
                        break;
                    case 1:
                        x96 x96Var2 = new x96();
                        eVar2.presentFragment(x96Var2);
                        x96Var2.h0(360928);
                        x96Var2.g0(32768);
                        break;
                    case 2:
                        x96 x96Var3 = new x96();
                        eVar2.presentFragment(x96Var3);
                        x96Var3.g0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        x96 x96Var4 = new x96();
                        eVar2.presentFragment(x96Var4);
                        x96Var4.g0(1024);
                        break;
                    case 5:
                        x96 x96Var5 = new x96();
                        eVar2.presentFragment(x96Var5);
                        x96Var5.g0(2048);
                        break;
                    case 6:
                        x96 x96Var6 = new x96();
                        eVar2.presentFragment(x96Var6);
                        while (true) {
                            ArrayList arrayList = x96Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((r96) arrayList.get(i)).f) {
                                x96Var6.b.k1(new ri(x96Var6, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        yte yteVar = new yte();
                        yteVar.n = (byte) 4;
                        yteVar.j0();
                        eVar2.presentFragment(yteVar);
                        break;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 11:
                        eVar2.showDialog(sk.R(eVar2, null));
                        break;
                    case 12:
                        i4h.u(eVar2.getParentActivity(), md6.M0(2131743591, null));
                        break;
                    case 13:
                        i4h.u(eVar2.getParentActivity(), md6.M0(2131746314, null));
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
                        x96 x96Var7 = new x96();
                        eVar2.presentFragment(x96Var7);
                        x96Var7.h0(3);
                        x96Var7.g0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        up8 up8Var = new up8();
                        up8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(up8Var);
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
        zt8 zt8Var38 = new zt8(13, md6.L0(2131745804), "repeatRow", md6.L0(2131747454), R.drawable.msg_notifications, new Runnable() { // from class: vt8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b14;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        x96 x96Var = new x96();
                        eVar2.presentFragment(x96Var);
                        x96Var.h0(360928);
                        x96Var.g0(256);
                        break;
                    case 1:
                        x96 x96Var2 = new x96();
                        eVar2.presentFragment(x96Var2);
                        x96Var2.h0(360928);
                        x96Var2.g0(32768);
                        break;
                    case 2:
                        x96 x96Var3 = new x96();
                        eVar2.presentFragment(x96Var3);
                        x96Var3.g0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        x96 x96Var4 = new x96();
                        eVar2.presentFragment(x96Var4);
                        x96Var4.g0(1024);
                        break;
                    case 5:
                        x96 x96Var5 = new x96();
                        eVar2.presentFragment(x96Var5);
                        x96Var5.g0(2048);
                        break;
                    case 6:
                        x96 x96Var6 = new x96();
                        eVar2.presentFragment(x96Var6);
                        while (true) {
                            ArrayList arrayList = x96Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((r96) arrayList.get(i)).f) {
                                x96Var6.b.k1(new ri(x96Var6, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        yte yteVar = new yte();
                        yteVar.n = (byte) 4;
                        yteVar.j0();
                        eVar2.presentFragment(yteVar);
                        break;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 11:
                        eVar2.showDialog(sk.R(eVar2, null));
                        break;
                    case 12:
                        i4h.u(eVar2.getParentActivity(), md6.M0(2131743591, null));
                        break;
                    case 13:
                        i4h.u(eVar2.getParentActivity(), md6.M0(2131746314, null));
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
                        x96 x96Var7 = new x96();
                        eVar2.presentFragment(x96Var7);
                        x96Var7.h0(3);
                        x96Var7.g0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        up8 up8Var = new up8();
                        up8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(up8Var);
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
        zt8 zt8Var39 = new zt8(100, md6.L0(2131746304), R.drawable.msg_secret, new Runnable() { // from class: vt8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b15;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        x96 x96Var = new x96();
                        eVar2.presentFragment(x96Var);
                        x96Var.h0(360928);
                        x96Var.g0(256);
                        break;
                    case 1:
                        x96 x96Var2 = new x96();
                        eVar2.presentFragment(x96Var2);
                        x96Var2.h0(360928);
                        x96Var2.g0(32768);
                        break;
                    case 2:
                        x96 x96Var3 = new x96();
                        eVar2.presentFragment(x96Var3);
                        x96Var3.g0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        x96 x96Var4 = new x96();
                        eVar2.presentFragment(x96Var4);
                        x96Var4.g0(1024);
                        break;
                    case 5:
                        x96 x96Var5 = new x96();
                        eVar2.presentFragment(x96Var5);
                        x96Var5.g0(2048);
                        break;
                    case 6:
                        x96 x96Var6 = new x96();
                        eVar2.presentFragment(x96Var6);
                        while (true) {
                            ArrayList arrayList = x96Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((r96) arrayList.get(i)).f) {
                                x96Var6.b.k1(new ri(x96Var6, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        yte yteVar = new yte();
                        yteVar.n = (byte) 4;
                        yteVar.j0();
                        eVar2.presentFragment(yteVar);
                        break;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 11:
                        eVar2.showDialog(sk.R(eVar2, null));
                        break;
                    case 12:
                        i4h.u(eVar2.getParentActivity(), md6.M0(2131743591, null));
                        break;
                    case 13:
                        i4h.u(eVar2.getParentActivity(), md6.M0(2131746314, null));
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
                        x96 x96Var7 = new x96();
                        eVar2.presentFragment(x96Var7);
                        x96Var7.h0(3);
                        x96Var7.g0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        up8 up8Var = new up8();
                        up8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(up8Var);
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
        zt8Var39.h = "tg://settings/privacy";
        final byte b16 = 17;
        zt8 zt8Var40 = new zt8(jq7.t1, md6.L0(2131743289), md6.L0(2131746304), R.drawable.msg2_secret, new Runnable() { // from class: vt8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b16;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        x96 x96Var = new x96();
                        eVar2.presentFragment(x96Var);
                        x96Var.h0(360928);
                        x96Var.g0(256);
                        break;
                    case 1:
                        x96 x96Var2 = new x96();
                        eVar2.presentFragment(x96Var2);
                        x96Var2.h0(360928);
                        x96Var2.g0(32768);
                        break;
                    case 2:
                        x96 x96Var3 = new x96();
                        eVar2.presentFragment(x96Var3);
                        x96Var3.g0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        x96 x96Var4 = new x96();
                        eVar2.presentFragment(x96Var4);
                        x96Var4.g0(1024);
                        break;
                    case 5:
                        x96 x96Var5 = new x96();
                        eVar2.presentFragment(x96Var5);
                        x96Var5.g0(2048);
                        break;
                    case 6:
                        x96 x96Var6 = new x96();
                        eVar2.presentFragment(x96Var6);
                        while (true) {
                            ArrayList arrayList = x96Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((r96) arrayList.get(i)).f) {
                                x96Var6.b.k1(new ri(x96Var6, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        yte yteVar = new yte();
                        yteVar.n = (byte) 4;
                        yteVar.j0();
                        eVar2.presentFragment(yteVar);
                        break;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 11:
                        eVar2.showDialog(sk.R(eVar2, null));
                        break;
                    case 12:
                        i4h.u(eVar2.getParentActivity(), md6.M0(2131743591, null));
                        break;
                    case 13:
                        i4h.u(eVar2.getParentActivity(), md6.M0(2131746314, null));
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
                        x96 x96Var7 = new x96();
                        eVar2.presentFragment(x96Var7);
                        x96Var7.h0(3);
                        x96Var7.g0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        up8 up8Var = new up8();
                        up8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(up8Var);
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
        zt8Var40.h = "tg://settings/privacy/2sv";
        final byte b17 = 0;
        zt8 zt8Var41 = new zt8(jq7.H1, md6.L0(2131753804), md6.L0(2131746304), R.drawable.msg2_secret, new Runnable() { // from class: wt8
            @Override // java.lang.Runnable
            public final void run() {
                byte b18 = b17;
                e eVar2 = eVar;
                int i = currentAccount;
                switch (b18) {
                    case 0:
                        if (yhf.h(i).t0 >= 0) {
                            eVar2.presentFragment(new s80());
                            break;
                        }
                        break;
                    default:
                        if (!yhf.h(i).p()) {
                            d41 b0 = d41.b0(eVar2);
                            b0.getClass();
                            e31 e31Var = new e31(b0.X(), null);
                            byte b19 = 0;
                            e31Var.h(R.raw.voip_muted, new String[0]);
                            String M0 = md6.M0(2131746288, null);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                            int indexOf = M0.indexOf(42);
                            int lastIndexOf = M0.lastIndexOf(42);
                            if (indexOf >= 0) {
                                spannableStringBuilder.replace(indexOf, lastIndexOf + 1, (CharSequence) M0.substring(indexOf + 1, lastIndexOf));
                                spannableStringBuilder.setSpan(new a41(b0, b19), indexOf, lastIndexOf - 1, 33);
                            }
                            e31Var.b.setText(spannableStringBuilder);
                            e31Var.b.setSingleLine(false);
                            e31Var.b.setMaxLines(2);
                            b0.b(e31Var, 2750).j();
                            break;
                        } else {
                            eVar2.presentFragment(new PrivacyControlActivity(8, true));
                            break;
                        }
                }
            }
        });
        zt8Var41.h = "tg://settings/privacy/auto-delete";
        final byte b18 = 18;
        zt8 zt8Var42 = new zt8(jq7.s1, md6.L0(2131747189), md6.L0(2131746304), R.drawable.msg2_secret, new Runnable() { // from class: vt8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b18;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        x96 x96Var = new x96();
                        eVar2.presentFragment(x96Var);
                        x96Var.h0(360928);
                        x96Var.g0(256);
                        break;
                    case 1:
                        x96 x96Var2 = new x96();
                        eVar2.presentFragment(x96Var2);
                        x96Var2.h0(360928);
                        x96Var2.g0(32768);
                        break;
                    case 2:
                        x96 x96Var3 = new x96();
                        eVar2.presentFragment(x96Var3);
                        x96Var3.g0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        x96 x96Var4 = new x96();
                        eVar2.presentFragment(x96Var4);
                        x96Var4.g0(1024);
                        break;
                    case 5:
                        x96 x96Var5 = new x96();
                        eVar2.presentFragment(x96Var5);
                        x96Var5.g0(2048);
                        break;
                    case 6:
                        x96 x96Var6 = new x96();
                        eVar2.presentFragment(x96Var6);
                        while (true) {
                            ArrayList arrayList = x96Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((r96) arrayList.get(i)).f) {
                                x96Var6.b.k1(new ri(x96Var6, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        yte yteVar = new yte();
                        yteVar.n = (byte) 4;
                        yteVar.j0();
                        eVar2.presentFragment(yteVar);
                        break;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 11:
                        eVar2.showDialog(sk.R(eVar2, null));
                        break;
                    case 12:
                        i4h.u(eVar2.getParentActivity(), md6.M0(2131743591, null));
                        break;
                    case 13:
                        i4h.u(eVar2.getParentActivity(), md6.M0(2131746314, null));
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
                        x96 x96Var7 = new x96();
                        eVar2.presentFragment(x96Var7);
                        x96Var7.h0(3);
                        x96Var7.g0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        up8 up8Var = new up8();
                        up8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(up8Var);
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
        zt8Var42.h = "tg://settings/privacy/passcode";
        zt8 zt8Var43 = null;
        if (yda.i1) {
            zt8Var = zt8Var40;
            final byte b19 = 21;
            zt8Var2 = new zt8(jq7.I1, md6.L0(2131751125), "emailLoginRow", md6.L0(2131746304), R.drawable.msg2_secret, new Runnable() { // from class: vt8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b52 = b19;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b52) {
                        case 0:
                            x96 x96Var = new x96();
                            eVar2.presentFragment(x96Var);
                            x96Var.h0(360928);
                            x96Var.g0(256);
                            break;
                        case 1:
                            x96 x96Var2 = new x96();
                            eVar2.presentFragment(x96Var2);
                            x96Var2.h0(360928);
                            x96Var2.g0(32768);
                            break;
                        case 2:
                            x96 x96Var3 = new x96();
                            eVar2.presentFragment(x96Var3);
                            x96Var3.g0(512);
                            break;
                        case 3:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 4:
                            x96 x96Var4 = new x96();
                            eVar2.presentFragment(x96Var4);
                            x96Var4.g0(1024);
                            break;
                        case 5:
                            x96 x96Var5 = new x96();
                            eVar2.presentFragment(x96Var5);
                            x96Var5.g0(2048);
                            break;
                        case 6:
                            x96 x96Var6 = new x96();
                            eVar2.presentFragment(x96Var6);
                            while (true) {
                                ArrayList arrayList = x96Var6.s;
                                if (i >= arrayList.size()) {
                                    break;
                                } else if (((r96) arrayList.get(i)).f) {
                                    x96Var6.b.k1(new ri(x96Var6, i, (byte) 11));
                                    break;
                                } else {
                                    i++;
                                }
                            }
                        case 7:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            break;
                        case 8:
                            yte yteVar = new yte();
                            yteVar.n = (byte) 4;
                            yteVar.j0();
                            eVar2.presentFragment(yteVar);
                            break;
                        case 9:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 10:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            break;
                        case 11:
                            eVar2.showDialog(sk.R(eVar2, null));
                            break;
                        case 12:
                            i4h.u(eVar2.getParentActivity(), md6.M0(2131743591, null));
                            break;
                        case 13:
                            i4h.u(eVar2.getParentActivity(), md6.M0(2131746314, null));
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
                            x96 x96Var7 = new x96();
                            eVar2.presentFragment(x96Var7);
                            x96Var7.h0(3);
                            x96Var7.g0(2);
                            break;
                        case 20:
                            eVar2.presentFragment(new x8(3));
                            break;
                        case 21:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            break;
                        case 22:
                            up8 up8Var = new up8();
                            up8Var.getMessagesController().H0(true);
                            eVar2.presentFragment(up8Var);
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
            zt8Var2.h = "tg://settings/privacy/login-email";
        } else {
            zt8Var = zt8Var40;
            zt8Var2 = null;
        }
        final byte b20 = 22;
        zt8 zt8Var44 = new zt8(101, md6.L0(2131753635), md6.L0(2131746304), R.drawable.msg_secret, new Runnable() { // from class: vt8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b20;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        x96 x96Var = new x96();
                        eVar2.presentFragment(x96Var);
                        x96Var.h0(360928);
                        x96Var.g0(256);
                        break;
                    case 1:
                        x96 x96Var2 = new x96();
                        eVar2.presentFragment(x96Var2);
                        x96Var2.h0(360928);
                        x96Var2.g0(32768);
                        break;
                    case 2:
                        x96 x96Var3 = new x96();
                        eVar2.presentFragment(x96Var3);
                        x96Var3.g0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        x96 x96Var4 = new x96();
                        eVar2.presentFragment(x96Var4);
                        x96Var4.g0(1024);
                        break;
                    case 5:
                        x96 x96Var5 = new x96();
                        eVar2.presentFragment(x96Var5);
                        x96Var5.g0(2048);
                        break;
                    case 6:
                        x96 x96Var6 = new x96();
                        eVar2.presentFragment(x96Var6);
                        while (true) {
                            ArrayList arrayList = x96Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((r96) arrayList.get(i)).f) {
                                x96Var6.b.k1(new ri(x96Var6, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        yte yteVar = new yte();
                        yteVar.n = (byte) 4;
                        yteVar.j0();
                        eVar2.presentFragment(yteVar);
                        break;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 11:
                        eVar2.showDialog(sk.R(eVar2, null));
                        break;
                    case 12:
                        i4h.u(eVar2.getParentActivity(), md6.M0(2131743591, null));
                        break;
                    case 13:
                        i4h.u(eVar2.getParentActivity(), md6.M0(2131746314, null));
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
                        x96 x96Var7 = new x96();
                        eVar2.presentFragment(x96Var7);
                        x96Var7.h0(3);
                        x96Var7.g0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        up8 up8Var = new up8();
                        up8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(up8Var);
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
        zt8Var44.h = "tg://settings/privacy/blocked";
        final byte b21 = 23;
        zt8 zt8Var45 = new zt8(jq7.u1, md6.L0(2131745074), R.drawable.msg2_secret, new Runnable() { // from class: vt8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b21;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        x96 x96Var = new x96();
                        eVar2.presentFragment(x96Var);
                        x96Var.h0(360928);
                        x96Var.g0(256);
                        break;
                    case 1:
                        x96 x96Var2 = new x96();
                        eVar2.presentFragment(x96Var2);
                        x96Var2.h0(360928);
                        x96Var2.g0(32768);
                        break;
                    case 2:
                        x96 x96Var3 = new x96();
                        eVar2.presentFragment(x96Var3);
                        x96Var3.g0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        x96 x96Var4 = new x96();
                        eVar2.presentFragment(x96Var4);
                        x96Var4.g0(1024);
                        break;
                    case 5:
                        x96 x96Var5 = new x96();
                        eVar2.presentFragment(x96Var5);
                        x96Var5.g0(2048);
                        break;
                    case 6:
                        x96 x96Var6 = new x96();
                        eVar2.presentFragment(x96Var6);
                        while (true) {
                            ArrayList arrayList = x96Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((r96) arrayList.get(i)).f) {
                                x96Var6.b.k1(new ri(x96Var6, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        yte yteVar = new yte();
                        yteVar.n = (byte) 4;
                        yteVar.j0();
                        eVar2.presentFragment(yteVar);
                        break;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 11:
                        eVar2.showDialog(sk.R(eVar2, null));
                        break;
                    case 12:
                        i4h.u(eVar2.getParentActivity(), md6.M0(2131743591, null));
                        break;
                    case 13:
                        i4h.u(eVar2.getParentActivity(), md6.M0(2131746314, null));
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
                        x96 x96Var7 = new x96();
                        eVar2.presentFragment(x96Var7);
                        x96Var7.h0(3);
                        x96Var7.g0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        up8 up8Var = new up8();
                        up8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(up8Var);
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
        zt8Var45.h = "tg://settings/devices";
        final byte b22 = 24;
        zt8 zt8Var46 = new zt8(jq7.p1, md6.L0(2131746323), md6.L0(2131746304), R.drawable.msg_secret, new Runnable() { // from class: vt8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b22;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        x96 x96Var = new x96();
                        eVar2.presentFragment(x96Var);
                        x96Var.h0(360928);
                        x96Var.g0(256);
                        break;
                    case 1:
                        x96 x96Var2 = new x96();
                        eVar2.presentFragment(x96Var2);
                        x96Var2.h0(360928);
                        x96Var2.g0(32768);
                        break;
                    case 2:
                        x96 x96Var3 = new x96();
                        eVar2.presentFragment(x96Var3);
                        x96Var3.g0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        x96 x96Var4 = new x96();
                        eVar2.presentFragment(x96Var4);
                        x96Var4.g0(1024);
                        break;
                    case 5:
                        x96 x96Var5 = new x96();
                        eVar2.presentFragment(x96Var5);
                        x96Var5.g0(2048);
                        break;
                    case 6:
                        x96 x96Var6 = new x96();
                        eVar2.presentFragment(x96Var6);
                        while (true) {
                            ArrayList arrayList = x96Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((r96) arrayList.get(i)).f) {
                                x96Var6.b.k1(new ri(x96Var6, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        yte yteVar = new yte();
                        yteVar.n = (byte) 4;
                        yteVar.j0();
                        eVar2.presentFragment(yteVar);
                        break;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 11:
                        eVar2.showDialog(sk.R(eVar2, null));
                        break;
                    case 12:
                        i4h.u(eVar2.getParentActivity(), md6.M0(2131743591, null));
                        break;
                    case 13:
                        i4h.u(eVar2.getParentActivity(), md6.M0(2131746314, null));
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
                        x96 x96Var7 = new x96();
                        eVar2.presentFragment(x96Var7);
                        x96Var7.h0(3);
                        x96Var7.g0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        up8 up8Var = new up8();
                        up8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(up8Var);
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
        zt8Var46.h = "tg://settings/privacy/phone-number/";
        final byte b23 = 25;
        zt8 zt8Var47 = new zt8(jq7.m1, md6.L0(2131746348), md6.L0(2131746304), R.drawable.msg_secret, new Runnable() { // from class: vt8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b23;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        x96 x96Var = new x96();
                        eVar2.presentFragment(x96Var);
                        x96Var.h0(360928);
                        x96Var.g0(256);
                        break;
                    case 1:
                        x96 x96Var2 = new x96();
                        eVar2.presentFragment(x96Var2);
                        x96Var2.h0(360928);
                        x96Var2.g0(32768);
                        break;
                    case 2:
                        x96 x96Var3 = new x96();
                        eVar2.presentFragment(x96Var3);
                        x96Var3.g0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        x96 x96Var4 = new x96();
                        eVar2.presentFragment(x96Var4);
                        x96Var4.g0(1024);
                        break;
                    case 5:
                        x96 x96Var5 = new x96();
                        eVar2.presentFragment(x96Var5);
                        x96Var5.g0(2048);
                        break;
                    case 6:
                        x96 x96Var6 = new x96();
                        eVar2.presentFragment(x96Var6);
                        while (true) {
                            ArrayList arrayList = x96Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((r96) arrayList.get(i)).f) {
                                x96Var6.b.k1(new ri(x96Var6, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        yte yteVar = new yte();
                        yteVar.n = (byte) 4;
                        yteVar.j0();
                        eVar2.presentFragment(yteVar);
                        break;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 11:
                        eVar2.showDialog(sk.R(eVar2, null));
                        break;
                    case 12:
                        i4h.u(eVar2.getParentActivity(), md6.M0(2131743591, null));
                        break;
                    case 13:
                        i4h.u(eVar2.getParentActivity(), md6.M0(2131746314, null));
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
                        x96 x96Var7 = new x96();
                        eVar2.presentFragment(x96Var7);
                        x96Var7.h0(3);
                        x96Var7.g0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        up8 up8Var = new up8();
                        up8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(up8Var);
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
        zt8Var47.h = "tg://settings/privacy/last-seen";
        final byte b24 = 26;
        zt8 zt8Var48 = new zt8(jq7.n1, md6.L0(2131746310), md6.L0(2131746304), R.drawable.msg_secret, new Runnable() { // from class: vt8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b24;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        x96 x96Var = new x96();
                        eVar2.presentFragment(x96Var);
                        x96Var.h0(360928);
                        x96Var.g0(256);
                        break;
                    case 1:
                        x96 x96Var2 = new x96();
                        eVar2.presentFragment(x96Var2);
                        x96Var2.h0(360928);
                        x96Var2.g0(32768);
                        break;
                    case 2:
                        x96 x96Var3 = new x96();
                        eVar2.presentFragment(x96Var3);
                        x96Var3.g0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        x96 x96Var4 = new x96();
                        eVar2.presentFragment(x96Var4);
                        x96Var4.g0(1024);
                        break;
                    case 5:
                        x96 x96Var5 = new x96();
                        eVar2.presentFragment(x96Var5);
                        x96Var5.g0(2048);
                        break;
                    case 6:
                        x96 x96Var6 = new x96();
                        eVar2.presentFragment(x96Var6);
                        while (true) {
                            ArrayList arrayList = x96Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((r96) arrayList.get(i)).f) {
                                x96Var6.b.k1(new ri(x96Var6, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        yte yteVar = new yte();
                        yteVar.n = (byte) 4;
                        yteVar.j0();
                        eVar2.presentFragment(yteVar);
                        break;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 11:
                        eVar2.showDialog(sk.R(eVar2, null));
                        break;
                    case 12:
                        i4h.u(eVar2.getParentActivity(), md6.M0(2131743591, null));
                        break;
                    case 13:
                        i4h.u(eVar2.getParentActivity(), md6.M0(2131746314, null));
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
                        x96 x96Var7 = new x96();
                        eVar2.presentFragment(x96Var7);
                        x96Var7.h0(3);
                        x96Var7.g0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        up8 up8Var = new up8();
                        up8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(up8Var);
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
        zt8Var48.h = "tg://settings/privacy/profile-photos";
        final byte b25 = 27;
        zt8 zt8Var49 = new zt8(jq7.o1, md6.L0(2131746370), md6.L0(2131746304), R.drawable.msg_secret, new Runnable() { // from class: vt8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b25;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        x96 x96Var = new x96();
                        eVar2.presentFragment(x96Var);
                        x96Var.h0(360928);
                        x96Var.g0(256);
                        break;
                    case 1:
                        x96 x96Var2 = new x96();
                        eVar2.presentFragment(x96Var2);
                        x96Var2.h0(360928);
                        x96Var2.g0(32768);
                        break;
                    case 2:
                        x96 x96Var3 = new x96();
                        eVar2.presentFragment(x96Var3);
                        x96Var3.g0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        x96 x96Var4 = new x96();
                        eVar2.presentFragment(x96Var4);
                        x96Var4.g0(1024);
                        break;
                    case 5:
                        x96 x96Var5 = new x96();
                        eVar2.presentFragment(x96Var5);
                        x96Var5.g0(2048);
                        break;
                    case 6:
                        x96 x96Var6 = new x96();
                        eVar2.presentFragment(x96Var6);
                        while (true) {
                            ArrayList arrayList = x96Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((r96) arrayList.get(i)).f) {
                                x96Var6.b.k1(new ri(x96Var6, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        yte yteVar = new yte();
                        yteVar.n = (byte) 4;
                        yteVar.j0();
                        eVar2.presentFragment(yteVar);
                        break;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 11:
                        eVar2.showDialog(sk.R(eVar2, null));
                        break;
                    case 12:
                        i4h.u(eVar2.getParentActivity(), md6.M0(2131743591, null));
                        break;
                    case 13:
                        i4h.u(eVar2.getParentActivity(), md6.M0(2131746314, null));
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
                        x96 x96Var7 = new x96();
                        eVar2.presentFragment(x96Var7);
                        x96Var7.h0(3);
                        x96Var7.g0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        up8 up8Var = new up8();
                        up8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(up8Var);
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
        zt8Var49.h = "tg://settings/privacy/forwards";
        final byte b26 = 28;
        zt8 zt8Var50 = new zt8(jq7.G1, md6.L0(2131746333), md6.L0(2131746304), R.drawable.msg_secret, new Runnable() { // from class: vt8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b26;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        x96 x96Var = new x96();
                        eVar2.presentFragment(x96Var);
                        x96Var.h0(360928);
                        x96Var.g0(256);
                        break;
                    case 1:
                        x96 x96Var2 = new x96();
                        eVar2.presentFragment(x96Var2);
                        x96Var2.h0(360928);
                        x96Var2.g0(32768);
                        break;
                    case 2:
                        x96 x96Var3 = new x96();
                        eVar2.presentFragment(x96Var3);
                        x96Var3.g0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        x96 x96Var4 = new x96();
                        eVar2.presentFragment(x96Var4);
                        x96Var4.g0(1024);
                        break;
                    case 5:
                        x96 x96Var5 = new x96();
                        eVar2.presentFragment(x96Var5);
                        x96Var5.g0(2048);
                        break;
                    case 6:
                        x96 x96Var6 = new x96();
                        eVar2.presentFragment(x96Var6);
                        while (true) {
                            ArrayList arrayList = x96Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((r96) arrayList.get(i)).f) {
                                x96Var6.b.k1(new ri(x96Var6, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        yte yteVar = new yte();
                        yteVar.n = (byte) 4;
                        yteVar.j0();
                        eVar2.presentFragment(yteVar);
                        break;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 11:
                        eVar2.showDialog(sk.R(eVar2, null));
                        break;
                    case 12:
                        i4h.u(eVar2.getParentActivity(), md6.M0(2131743591, null));
                        break;
                    case 13:
                        i4h.u(eVar2.getParentActivity(), md6.M0(2131746314, null));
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
                        x96 x96Var7 = new x96();
                        eVar2.presentFragment(x96Var7);
                        x96Var7.h0(3);
                        x96Var7.g0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        up8 up8Var = new up8();
                        up8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(up8Var);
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
        zt8Var50.h = "tg://settings/privacy/calls/p2p";
        final byte b27 = 29;
        zt8 zt8Var51 = new zt8(jq7.q1, md6.L0(2131752539), md6.L0(2131746304), R.drawable.msg_secret, new Runnable() { // from class: vt8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b27;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        x96 x96Var = new x96();
                        eVar2.presentFragment(x96Var);
                        x96Var.h0(360928);
                        x96Var.g0(256);
                        break;
                    case 1:
                        x96 x96Var2 = new x96();
                        eVar2.presentFragment(x96Var2);
                        x96Var2.h0(360928);
                        x96Var2.g0(32768);
                        break;
                    case 2:
                        x96 x96Var3 = new x96();
                        eVar2.presentFragment(x96Var3);
                        x96Var3.g0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        x96 x96Var4 = new x96();
                        eVar2.presentFragment(x96Var4);
                        x96Var4.g0(1024);
                        break;
                    case 5:
                        x96 x96Var5 = new x96();
                        eVar2.presentFragment(x96Var5);
                        x96Var5.g0(2048);
                        break;
                    case 6:
                        x96 x96Var6 = new x96();
                        eVar2.presentFragment(x96Var6);
                        while (true) {
                            ArrayList arrayList = x96Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((r96) arrayList.get(i)).f) {
                                x96Var6.b.k1(new ri(x96Var6, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        yte yteVar = new yte();
                        yteVar.n = (byte) 4;
                        yteVar.j0();
                        eVar2.presentFragment(yteVar);
                        break;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 11:
                        eVar2.showDialog(sk.R(eVar2, null));
                        break;
                    case 12:
                        i4h.u(eVar2.getParentActivity(), md6.M0(2131743591, null));
                        break;
                    case 13:
                        i4h.u(eVar2.getParentActivity(), md6.M0(2131746314, null));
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
                        x96 x96Var7 = new x96();
                        eVar2.presentFragment(x96Var7);
                        x96Var7.h0(3);
                        x96Var7.g0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        up8 up8Var = new up8();
                        up8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(up8Var);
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
        zt8Var51.h = "tg://settings/privacy/calls";
        final byte b28 = 1;
        zt8 zt8Var52 = new zt8(jq7.r1, md6.L0(2131746350), md6.L0(2131746304), R.drawable.msg_secret, new Runnable() { // from class: xt8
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
                        eVar2.presentFragment(new b81());
                        return;
                    case 20:
                        eVar2.presentFragment(new b81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new b81());
                        return;
                    case 23:
                        eVar2.presentFragment(new b81());
                        return;
                    case 24:
                        eVar2.presentFragment(new i83());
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
                    } else if (yhf.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new pj6(i));
                }
            }
        });
        zt8Var52.h = "tg://settings/privacy/invites";
        final byte b29 = 1;
        zt8 zt8Var53 = new zt8(123, md6.L0(2131746291), md6.L0(2131746304), R.drawable.msg_secret, new Runnable() { // from class: wt8
            @Override // java.lang.Runnable
            public final void run() {
                byte b182 = b29;
                e eVar2 = eVar;
                int i = currentAccount;
                switch (b182) {
                    case 0:
                        if (yhf.h(i).t0 >= 0) {
                            eVar2.presentFragment(new s80());
                            break;
                        }
                        break;
                    default:
                        if (!yhf.h(i).p()) {
                            d41 b0 = d41.b0(eVar2);
                            b0.getClass();
                            e31 e31Var = new e31(b0.X(), null);
                            byte b192 = 0;
                            e31Var.h(R.raw.voip_muted, new String[0]);
                            String M0 = md6.M0(2131746288, null);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                            int indexOf = M0.indexOf(42);
                            int lastIndexOf = M0.lastIndexOf(42);
                            if (indexOf >= 0) {
                                spannableStringBuilder.replace(indexOf, lastIndexOf + 1, (CharSequence) M0.substring(indexOf + 1, lastIndexOf));
                                spannableStringBuilder.setSpan(new a41(b0, b192), indexOf, lastIndexOf - 1, 33);
                            }
                            e31Var.b.setText(spannableStringBuilder);
                            e31Var.b.setSingleLine(false);
                            e31Var.b.setMaxLines(2);
                            b0.b(e31Var, 2750).j();
                            break;
                        } else {
                            eVar2.presentFragment(new PrivacyControlActivity(8, true));
                            break;
                        }
                }
            }
        });
        zt8Var53.h = "tg://settings/privacy/voice";
        if (rd7.w1(currentAccount).r4.d1.f()) {
            zt8Var3 = zt8Var53;
            final byte b30 = 3;
            zt8Var4 = new zt8(jq7.F1, md6.L0(2131754124), "newChatsRow", md6.L0(2131746304), R.drawable.msg2_secret, new Runnable() { // from class: xt8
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
                            eVar2.presentFragment(new b81());
                            return;
                        case 20:
                            eVar2.presentFragment(new b81());
                            return;
                        case 21:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            return;
                        case 22:
                            eVar2.presentFragment(new b81());
                            return;
                        case 23:
                            eVar2.presentFragment(new b81());
                            return;
                        case 24:
                            eVar2.presentFragment(new i83());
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
                        } else if (yhf.h(i).o()) {
                            i++;
                        }
                    }
                    if (i >= 0) {
                        eVar2.presentFragment(new pj6(i));
                    }
                }
            });
            zt8Var4.h = "tg://settings/privacy/archive-and-mute";
        } else {
            zt8Var3 = zt8Var53;
            zt8Var4 = null;
        }
        final byte b31 = 4;
        zt8 zt8Var54 = new zt8(jq7.w1, md6.L0(2131751519), "deleteAccountRow", md6.L0(2131746304), R.drawable.msg2_secret, new Runnable() { // from class: xt8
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
                        eVar2.presentFragment(new b81());
                        return;
                    case 20:
                        eVar2.presentFragment(new b81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new b81());
                        return;
                    case 23:
                        eVar2.presentFragment(new b81());
                        return;
                    case 24:
                        eVar2.presentFragment(new i83());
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
                    } else if (yhf.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new pj6(i));
                }
            }
        });
        zt8Var54.h = "tg://settings/privacy/self-destruct";
        final byte b32 = 5;
        zt8 zt8Var55 = new zt8(jq7.x1, md6.L0(2131746330), "paymentsClearRow", md6.L0(2131746304), R.drawable.msg2_secret, new Runnable() { // from class: xt8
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
                        eVar2.presentFragment(new b81());
                        return;
                    case 20:
                        eVar2.presentFragment(new b81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new b81());
                        return;
                    case 23:
                        eVar2.presentFragment(new b81());
                        return;
                    case 24:
                        eVar2.presentFragment(new i83());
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
                    } else if (yhf.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new pj6(i));
                }
            }
        });
        zt8Var55.h = "tg://settings/privacy/data-settings/clear-payment-info";
        final byte b33 = 6;
        zt8 zt8Var56 = new zt8(jq7.y1, md6.L0(2131742158), md6.L0(2131746304), R.drawable.msg2_secret, new Runnable() { // from class: xt8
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
                        eVar2.presentFragment(new b81());
                        return;
                    case 20:
                        eVar2.presentFragment(new b81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new b81());
                        return;
                    case 23:
                        eVar2.presentFragment(new b81());
                        return;
                    case 24:
                        eVar2.presentFragment(new i83());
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
                    } else if (yhf.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new pj6(i));
                }
            }
        });
        zt8Var56.h = "tg://settings/privacy/active-websites";
        final byte b34 = 7;
        zt8 zt8Var57 = new zt8(jq7.z1, md6.L0(2131743647), "contactsDeleteRow", md6.L0(2131746304), R.drawable.msg2_secret, new Runnable() { // from class: xt8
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
                        eVar2.presentFragment(new b81());
                        return;
                    case 20:
                        eVar2.presentFragment(new b81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new b81());
                        return;
                    case 23:
                        eVar2.presentFragment(new b81());
                        return;
                    case 24:
                        eVar2.presentFragment(new i83());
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
                    } else if (yhf.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new pj6(i));
                }
            }
        });
        zt8Var57.h = "tg://settings/privacy/data-settings/delete-synced";
        final byte b35 = 8;
        zt8 zt8Var58 = new zt8(jq7.A1, md6.L0(2131743649), "contactsSyncRow", md6.L0(2131746304), R.drawable.msg2_secret, new Runnable() { // from class: xt8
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
                        eVar2.presentFragment(new b81());
                        return;
                    case 20:
                        eVar2.presentFragment(new b81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new b81());
                        return;
                    case 23:
                        eVar2.presentFragment(new b81());
                        return;
                    case 24:
                        eVar2.presentFragment(new i83());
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
                    } else if (yhf.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new pj6(i));
                }
            }
        });
        zt8Var58.h = "tg://settings/privacy/data-settings/sync-contacts";
        final byte b36 = 9;
        zt8 zt8Var59 = new zt8(jq7.B1, md6.L0(2131743763), "contactsSuggestRow", md6.L0(2131746304), R.drawable.msg2_secret, new Runnable() { // from class: xt8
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
                        eVar2.presentFragment(new b81());
                        return;
                    case 20:
                        eVar2.presentFragment(new b81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new b81());
                        return;
                    case 23:
                        eVar2.presentFragment(new b81());
                        return;
                    case 24:
                        eVar2.presentFragment(new i83());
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
                    } else if (yhf.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new pj6(i));
                }
            }
        });
        zt8Var59.h = "tg://settings/privacy/data-settings/suggest-contacts";
        final byte b37 = 11;
        zt8 zt8Var60 = new zt8(jq7.C1, md6.L0(2131748295), "secretMapRow", md6.L0(2131746304), R.drawable.msg2_secret, new Runnable() { // from class: xt8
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
                        eVar2.presentFragment(new b81());
                        return;
                    case 20:
                        eVar2.presentFragment(new b81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new b81());
                        return;
                    case 23:
                        eVar2.presentFragment(new b81());
                        return;
                    case 24:
                        eVar2.presentFragment(new i83());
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
                    } else if (yhf.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new pj6(i));
                }
            }
        });
        zt8Var60.h = "tg://settings/privacy/data-settings/map-provider";
        final byte b38 = 12;
        zt8 zt8Var61 = new zt8(jq7.D1, md6.L0(2131745213), "secretWebpageRow", md6.L0(2131746304), R.drawable.msg2_secret, new Runnable() { // from class: xt8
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
                        eVar2.presentFragment(new b81());
                        return;
                    case 20:
                        eVar2.presentFragment(new b81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new b81());
                        return;
                    case 23:
                        eVar2.presentFragment(new b81());
                        return;
                    case 24:
                        eVar2.presentFragment(new i83());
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
                    } else if (yhf.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new pj6(i));
                }
            }
        });
        zt8Var61.h = "tg://settings/privacy/data-settings/link-previews";
        final byte b39 = 14;
        zt8 zt8Var62 = new zt8(jq7.E1, md6.L0(2131751378), R.drawable.msg2_devices, new Runnable() { // from class: xt8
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
                        eVar2.presentFragment(new b81());
                        return;
                    case 20:
                        eVar2.presentFragment(new b81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new b81());
                        return;
                    case 23:
                        eVar2.presentFragment(new b81());
                        return;
                    case 24:
                        eVar2.presentFragment(new i83());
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
                    } else if (yhf.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new pj6(i));
                }
            }
        });
        zt8Var62.h = "tg://settings/devices";
        final byte b40 = 15;
        zt8 zt8Var63 = new zt8(jq7.F1, md6.L0(2131743559), "terminateAllSessionsRow", md6.L0(2131751378), R.drawable.msg2_devices, new Runnable() { // from class: xt8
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
                        eVar2.presentFragment(new b81());
                        return;
                    case 20:
                        eVar2.presentFragment(new b81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new b81());
                        return;
                    case 23:
                        eVar2.presentFragment(new b81());
                        return;
                    case 24:
                        eVar2.presentFragment(new i83());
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
                    } else if (yhf.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new pj6(i));
                }
            }
        });
        zt8Var63.h = "tg://settings/devices/terminate-sessions";
        final byte b41 = 16;
        zt8 zt8Var64 = new zt8(jq7.G1, md6.L0(2131748553), md6.L0(2131751378), R.drawable.msg2_devices, new Runnable() { // from class: xt8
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
                        eVar2.presentFragment(new b81());
                        return;
                    case 20:
                        eVar2.presentFragment(new b81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new b81());
                        return;
                    case 23:
                        eVar2.presentFragment(new b81());
                        return;
                    case 24:
                        eVar2.presentFragment(new i83());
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
                    } else if (yhf.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new pj6(i));
                }
            }
        });
        zt8Var64.h = "tg://settings/devices/link-desktop";
        final byte b42 = 17;
        zt8 zt8Var65 = new zt8(jq7.d3, md6.L0(2131751600), R.drawable.msg2_data, new Runnable() { // from class: xt8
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
                        eVar2.presentFragment(new b81());
                        return;
                    case 20:
                        eVar2.presentFragment(new b81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new b81());
                        return;
                    case 23:
                        eVar2.presentFragment(new b81());
                        return;
                    case 24:
                        eVar2.presentFragment(new i83());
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
                    } else if (yhf.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new pj6(i));
                }
            }
        });
        zt8Var65.h = "tg://settings/privacy/data-settings";
        final byte b43 = 18;
        zt8 zt8Var66 = new zt8(jq7.e3, md6.L0(2131751599), "usageSectionRow", md6.L0(2131751600), R.drawable.msg2_data, new Runnable() { // from class: xt8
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
                        eVar2.presentFragment(new b81());
                        return;
                    case 20:
                        eVar2.presentFragment(new b81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new b81());
                        return;
                    case 23:
                        eVar2.presentFragment(new b81());
                        return;
                    case 24:
                        eVar2.presentFragment(new i83());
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
                    } else if (yhf.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new pj6(i));
                }
            }
        });
        final byte b44 = 19;
        zt8 zt8Var67 = new zt8(jq7.f3, md6.L0(2131744199), md6.L0(2131751600), R.drawable.msg2_data, new Runnable() { // from class: xt8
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
                        eVar2.presentFragment(new b81());
                        return;
                    case 20:
                        eVar2.presentFragment(new b81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new b81());
                        return;
                    case 23:
                        eVar2.presentFragment(new b81());
                        return;
                    case 24:
                        eVar2.presentFragment(new i83());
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
                    } else if (yhf.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new pj6(i));
                }
            }
        });
        zt8Var67.h = "tg://settings/data/storage";
        final byte b45 = 20;
        zt8 zt8Var68 = new zt8(203, md6.L0(2131748702), "keepMediaRow", md6.L0(2131751600), md6.L0(2131744199), R.drawable.msg2_data, new Runnable() { // from class: xt8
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
                        eVar2.presentFragment(new b81());
                        return;
                    case 20:
                        eVar2.presentFragment(new b81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new b81());
                        return;
                    case 23:
                        eVar2.presentFragment(new b81());
                        return;
                    case 24:
                        eVar2.presentFragment(new i83());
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
                    } else if (yhf.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new pj6(i));
                }
            }
        });
        final byte b46 = 22;
        zt8 zt8Var69 = new zt8(jq7.h3, md6.L0(2131751998), "cacheRow", md6.L0(2131751600), md6.L0(2131744199), R.drawable.msg2_data, new Runnable() { // from class: xt8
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
                        eVar2.presentFragment(new b81());
                        return;
                    case 20:
                        eVar2.presentFragment(new b81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new b81());
                        return;
                    case 23:
                        eVar2.presentFragment(new b81());
                        return;
                    case 24:
                        eVar2.presentFragment(new i83());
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
                    } else if (yhf.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new pj6(i));
                }
            }
        });
        final byte b47 = 23;
        zt8 zt8Var70 = new zt8(jq7.i3, md6.L0(2131748410), "databaseRow", md6.L0(2131751600), md6.L0(2131744199), R.drawable.msg2_data, new Runnable() { // from class: xt8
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
                        eVar2.presentFragment(new b81());
                        return;
                    case 20:
                        eVar2.presentFragment(new b81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new b81());
                        return;
                    case 23:
                        eVar2.presentFragment(new b81());
                        return;
                    case 24:
                        eVar2.presentFragment(new i83());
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
                    } else if (yhf.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new pj6(i));
                }
            }
        });
        final byte b48 = 24;
        zt8 zt8Var71 = new zt8(jq7.j3, md6.L0(2131747899), md6.L0(2131751600), R.drawable.msg2_data, new Runnable() { // from class: xt8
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
                        eVar2.presentFragment(new b81());
                        return;
                    case 20:
                        eVar2.presentFragment(new b81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new b81());
                        return;
                    case 23:
                        eVar2.presentFragment(new b81());
                        return;
                    case 24:
                        eVar2.presentFragment(new i83());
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
                    } else if (yhf.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new pj6(i));
                }
            }
        });
        zt8Var71.h = "tg://settings/data/usage";
        final byte b49 = 26;
        zt8 zt8Var72 = new zt8(jq7.k3, md6.L0(2131753721), "mediaDownloadSectionRow", md6.L0(2131751600), R.drawable.msg2_data, new Runnable() { // from class: xt8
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
                        eVar2.presentFragment(new b81());
                        return;
                    case 20:
                        eVar2.presentFragment(new b81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new b81());
                        return;
                    case 23:
                        eVar2.presentFragment(new b81());
                        return;
                    case 24:
                        eVar2.presentFragment(new i83());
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
                    } else if (yhf.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new pj6(i));
                }
            }
        });
        final byte b50 = 27;
        zt8 zt8Var73 = new zt8(jq7.l3, md6.L0(2131742131), md6.L0(2131751600), R.drawable.msg2_data, new Runnable() { // from class: xt8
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
                        eVar2.presentFragment(new b81());
                        return;
                    case 20:
                        eVar2.presentFragment(new b81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new b81());
                        return;
                    case 23:
                        eVar2.presentFragment(new b81());
                        return;
                    case 24:
                        eVar2.presentFragment(new i83());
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
                    } else if (yhf.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new pj6(i));
                }
            }
        });
        final byte b51 = 28;
        zt8 zt8Var74 = new zt8(jq7.m3, md6.L0(2131742133), md6.L0(2131751600), R.drawable.msg2_data, new Runnable() { // from class: xt8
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
                        eVar2.presentFragment(new b81());
                        return;
                    case 20:
                        eVar2.presentFragment(new b81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new b81());
                        return;
                    case 23:
                        eVar2.presentFragment(new b81());
                        return;
                    case 24:
                        eVar2.presentFragment(new i83());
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
                    } else if (yhf.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new pj6(i));
                }
            }
        });
        final byte b52 = 29;
        zt8 zt8Var75 = new zt8(jq7.n3, md6.L0(2131742132), md6.L0(2131751600), R.drawable.msg2_data, new Runnable() { // from class: xt8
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
                        eVar2.presentFragment(new b81());
                        return;
                    case 20:
                        eVar2.presentFragment(new b81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new b81());
                        return;
                    case 23:
                        eVar2.presentFragment(new b81());
                        return;
                    case 24:
                        eVar2.presentFragment(new i83());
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
                    } else if (yhf.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new pj6(i));
                }
            }
        });
        zt8 zt8Var76 = new zt8(jq7.o3, md6.L0(2131745639), "resetDownloadRow", md6.L0(2131751600), R.drawable.msg2_data, new yt8(eVar, (byte) 0));
        zt8Var76.h = "tg://settings/data/auto-download/reset";
        zt8 zt8Var77 = new zt8(215, md6.L0(2131743789), "streamSectionRow", md6.L0(2131751600), R.drawable.msg2_data, new yt8(eVar, (byte) 1));
        zt8 zt8Var78 = new zt8(jq7.s3, md6.L0(2131751067), "enableStreamRow", md6.L0(2131751600), R.drawable.msg2_data, new qh0(eVar, (byte) 7));
        zt8 zt8Var79 = new zt8(jq7.t3, md6.L0(2131752539), "callsSectionRow", md6.L0(2131751600), R.drawable.msg2_data, new qh0(eVar, (byte) 8));
        zt8 zt8Var80 = new zt8(jq7.u3, md6.L0(2131742575), "useLessDataForCallsRow", md6.L0(2131751600), R.drawable.msg2_data, new qh0(eVar, (byte) 9));
        zt8Var80.h = "tg://settings/data/use-less-data";
        zt8 zt8Var81 = new zt8(jq7.v3, md6.L0(2131742604), "quickRepliesRow", md6.L0(2131751600), R.drawable.msg2_data, new qh0(eVar, (byte) 10));
        zt8 zt8Var82 = new zt8(jq7.w3, md6.L0(2131746132), md6.L0(2131751600), R.drawable.msg2_data, new qh0(eVar, (byte) 12));
        zt8Var82.h = "tg://settings/data/proxy";
        zt8 zt8Var83 = new zt8(jq7.v1, md6.L0(2131746374), "clearDraftsRow", md6.L0(2131751600), R.drawable.msg2_data, new qh0(eVar, (byte) 13));
        zt8Var83.h = "tg://settings/privacy/data-settings/delete-cloud-drafts";
        zt8 zt8Var84 = new zt8(jq7.y3, md6.L0(2131745458), "saveToGallerySectionRow", md6.L0(2131751600), R.drawable.msg2_data, new qh0(eVar, (byte) 14));
        zt8 zt8Var85 = new zt8(jq7.z3, md6.L0(2131745448), "saveToGalleryPeerRow", md6.L0(2131751600), md6.L0(2131745458), R.drawable.msg2_data, new qh0(eVar, (byte) 15));
        zt8Var85.h = "tg://settings/data/save-to-photos/chats";
        zt8 zt8Var86 = new zt8(jq7.A3, md6.L0(2131745455), "saveToGalleryGroupsRow", md6.L0(2131751600), md6.L0(2131745458), R.drawable.msg2_data, new qh0(eVar, (byte) 16));
        zt8Var86.h = "tg://settings/data/save-to-photos/groups";
        zt8 zt8Var87 = new zt8(jq7.B3, md6.L0(2131745457), "saveToGalleryChannelsRow", md6.L0(2131751600), md6.L0(2131745458), R.drawable.msg2_data, new qh0(eVar, (byte) 18));
        zt8Var87.h = "tg://settings/data/save-to-photos/channels";
        zt8 zt8Var88 = new zt8(jq7.W4, md6.L0(2131752134), R.drawable.msg2_discussion, new qh0(eVar, (byte) 19));
        zt8Var88.h = "tg://settings/appearance/themes";
        zt8 zt8Var89 = new zt8(jq7.X4, md6.L0(2131743542), "textSizeHeaderRow", md6.L0(2131752134), R.drawable.msg2_discussion, new qh0(eVar, (byte) 20));
        zt8Var89.h = "tg://settings/appearance/text-size";
        zt8 zt8Var90 = new zt8(jq7.Y4, md6.L0(2131752493), md6.L0(2131752134), R.drawable.msg2_discussion, new qh0(eVar, (byte) 21));
        zt8Var90.h = "tg://settings/appearance/wallpapers";
        zt8 zt8Var91 = new zt8(jq7.Z4, md6.L0(2131745061), null, md6.L0(2131752134), md6.L0(2131752168), R.drawable.msg2_discussion, new qh0(eVar, (byte) 22));
        zt8 zt8Var92 = new zt8(jq7.a5, md6.L0(2131745636), "resetRow", md6.L0(2131752134), md6.L0(2131752168), R.drawable.msg2_discussion, new qh0(eVar, (byte) 24));
        zt8 zt8Var93 = new zt8(jq7.c5, md6.L0(2131751934), "themeHeaderRow", md6.L0(2131752134), R.drawable.msg2_discussion, new qh0(eVar, (byte) 25));
        zt8 zt8Var94 = new zt8(jq7.p5, md6.L0(2131752821), null, md6.L0(2131752134), R.drawable.msg2_discussion, new qh0(eVar, (byte) 26));
        zt8 zt8Var95 = new zt8(jq7.q5, md6.L0(2131751635), "createNewThemeRow", md6.L0(2131752134), md6.L0(2131752821), R.drawable.msg2_discussion, new qh0(eVar, (byte) 27));
        zt8Var95.h = "tg://settings/appearance/themes/create";
        zt8 zt8Var96 = new zt8(jq7.r5, md6.L0(2131752783), "bubbleRadiusHeaderRow", md6.L0(2131752134), R.drawable.msg2_discussion, new qh0(eVar, (byte) 29));
        zt8Var96.h = "tg://settings/appearance/message-corners";
        final byte b53 = 0;
        zt8 zt8Var97 = new zt8(jq7.s5, md6.L0(2131752149), "chatListHeaderRow", md6.L0(2131752134), R.drawable.msg2_discussion, new Runnable() { // from class: tt8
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
                        dja.r(0, eVar2);
                        break;
                    case 3:
                        dja.r(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new ena());
                        break;
                    case 15:
                        eVar2.presentFragment(new ena());
                        break;
                    case 16:
                        eVar2.presentFragment(new ena());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        ena enaVar = new ena();
                        enaVar.w = (byte) 6;
                        enaVar.n0();
                        eVar2.presentFragment(enaVar);
                        break;
                    case 19:
                        ena enaVar2 = new ena();
                        enaVar2.w = (byte) 2;
                        enaVar2.n0();
                        eVar2.presentFragment(enaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        ena enaVar3 = new ena();
                        enaVar3.w = (byte) 1;
                        enaVar3.n0();
                        eVar2.presentFragment(enaVar3);
                        break;
                    case 22:
                        ena enaVar4 = new ena();
                        enaVar4.w = (byte) 4;
                        enaVar4.n0();
                        eVar2.presentFragment(enaVar4);
                        break;
                    case 23:
                        ena enaVar5 = new ena();
                        enaVar5.w = (byte) 3;
                        enaVar5.n0();
                        eVar2.presentFragment(enaVar5);
                        break;
                    case 24:
                        ena enaVar6 = new ena();
                        enaVar6.w = (byte) 10;
                        enaVar6.n0();
                        eVar2.presentFragment(enaVar6);
                        break;
                    case 25:
                        ena enaVar7 = new ena();
                        enaVar7.w = (byte) 11;
                        enaVar7.n0();
                        eVar2.presentFragment(enaVar7);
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
        zt8 zt8Var98 = new zt8(jq7.t5, md6.L0(2131752146), "swipeGestureHeaderRow", md6.L0(2131752134), R.drawable.msg2_discussion, new Runnable() { // from class: tt8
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
                        dja.r(0, eVar2);
                        break;
                    case 3:
                        dja.r(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new ena());
                        break;
                    case 15:
                        eVar2.presentFragment(new ena());
                        break;
                    case 16:
                        eVar2.presentFragment(new ena());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        ena enaVar = new ena();
                        enaVar.w = (byte) 6;
                        enaVar.n0();
                        eVar2.presentFragment(enaVar);
                        break;
                    case 19:
                        ena enaVar2 = new ena();
                        enaVar2.w = (byte) 2;
                        enaVar2.n0();
                        eVar2.presentFragment(enaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        ena enaVar3 = new ena();
                        enaVar3.w = (byte) 1;
                        enaVar3.n0();
                        eVar2.presentFragment(enaVar3);
                        break;
                    case 22:
                        ena enaVar4 = new ena();
                        enaVar4.w = (byte) 4;
                        enaVar4.n0();
                        eVar2.presentFragment(enaVar4);
                        break;
                    case 23:
                        ena enaVar5 = new ena();
                        enaVar5.w = (byte) 3;
                        enaVar5.n0();
                        eVar2.presentFragment(enaVar5);
                        break;
                    case 24:
                        ena enaVar6 = new ena();
                        enaVar6.w = (byte) 10;
                        enaVar6.n0();
                        eVar2.presentFragment(enaVar6);
                        break;
                    case 25:
                        ena enaVar7 = new ena();
                        enaVar7.w = (byte) 11;
                        enaVar7.n0();
                        eVar2.presentFragment(enaVar7);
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
        zt8 zt8Var99 = new zt8(jq7.u5, md6.L0(2131754193), "appIconHeaderRow", md6.L0(2131752134), R.drawable.msg2_discussion, new Runnable() { // from class: tt8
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
                        dja.r(0, eVar2);
                        break;
                    case 3:
                        dja.r(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new ena());
                        break;
                    case 15:
                        eVar2.presentFragment(new ena());
                        break;
                    case 16:
                        eVar2.presentFragment(new ena());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        ena enaVar = new ena();
                        enaVar.w = (byte) 6;
                        enaVar.n0();
                        eVar2.presentFragment(enaVar);
                        break;
                    case 19:
                        ena enaVar2 = new ena();
                        enaVar2.w = (byte) 2;
                        enaVar2.n0();
                        eVar2.presentFragment(enaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        ena enaVar3 = new ena();
                        enaVar3.w = (byte) 1;
                        enaVar3.n0();
                        eVar2.presentFragment(enaVar3);
                        break;
                    case 22:
                        ena enaVar4 = new ena();
                        enaVar4.w = (byte) 4;
                        enaVar4.n0();
                        eVar2.presentFragment(enaVar4);
                        break;
                    case 23:
                        ena enaVar5 = new ena();
                        enaVar5.w = (byte) 3;
                        enaVar5.n0();
                        eVar2.presentFragment(enaVar5);
                        break;
                    case 24:
                        ena enaVar6 = new ena();
                        enaVar6.w = (byte) 10;
                        enaVar6.n0();
                        eVar2.presentFragment(enaVar6);
                        break;
                    case 25:
                        ena enaVar7 = new ena();
                        enaVar7.w = (byte) 11;
                        enaVar7.n0();
                        eVar2.presentFragment(enaVar7);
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
        zt8Var99.h = "tg://settings/appearance/app-icon";
        final byte b56 = 3;
        zt8 zt8Var100 = new zt8(jq7.b5, md6.L0(2131753738), md6.L0(2131752134), R.drawable.msg2_discussion, new Runnable() { // from class: tt8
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
                        dja.r(0, eVar2);
                        break;
                    case 3:
                        dja.r(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new ena());
                        break;
                    case 15:
                        eVar2.presentFragment(new ena());
                        break;
                    case 16:
                        eVar2.presentFragment(new ena());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        ena enaVar = new ena();
                        enaVar.w = (byte) 6;
                        enaVar.n0();
                        eVar2.presentFragment(enaVar);
                        break;
                    case 19:
                        ena enaVar2 = new ena();
                        enaVar2.w = (byte) 2;
                        enaVar2.n0();
                        eVar2.presentFragment(enaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        ena enaVar3 = new ena();
                        enaVar3.w = (byte) 1;
                        enaVar3.n0();
                        eVar2.presentFragment(enaVar3);
                        break;
                    case 22:
                        ena enaVar4 = new ena();
                        enaVar4.w = (byte) 4;
                        enaVar4.n0();
                        eVar2.presentFragment(enaVar4);
                        break;
                    case 23:
                        ena enaVar5 = new ena();
                        enaVar5.w = (byte) 3;
                        enaVar5.n0();
                        eVar2.presentFragment(enaVar5);
                        break;
                    case 24:
                        ena enaVar6 = new ena();
                        enaVar6.w = (byte) 10;
                        enaVar6.n0();
                        eVar2.presentFragment(enaVar6);
                        break;
                    case 25:
                        ena enaVar7 = new ena();
                        enaVar7.w = (byte) 11;
                        enaVar7.n0();
                        eVar2.presentFragment(enaVar7);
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
        zt8 zt8Var101 = new zt8(jq7.y5, md6.L0(2131747785), "nextMediaTapRow", md6.L0(2131752134), R.drawable.msg2_discussion, new Runnable() { // from class: tt8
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
                        dja.r(0, eVar2);
                        break;
                    case 3:
                        dja.r(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new ena());
                        break;
                    case 15:
                        eVar2.presentFragment(new ena());
                        break;
                    case 16:
                        eVar2.presentFragment(new ena());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        ena enaVar = new ena();
                        enaVar.w = (byte) 6;
                        enaVar.n0();
                        eVar2.presentFragment(enaVar);
                        break;
                    case 19:
                        ena enaVar2 = new ena();
                        enaVar2.w = (byte) 2;
                        enaVar2.n0();
                        eVar2.presentFragment(enaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        ena enaVar3 = new ena();
                        enaVar3.w = (byte) 1;
                        enaVar3.n0();
                        eVar2.presentFragment(enaVar3);
                        break;
                    case 22:
                        ena enaVar4 = new ena();
                        enaVar4.w = (byte) 4;
                        enaVar4.n0();
                        eVar2.presentFragment(enaVar4);
                        break;
                    case 23:
                        ena enaVar5 = new ena();
                        enaVar5.w = (byte) 3;
                        enaVar5.n0();
                        eVar2.presentFragment(enaVar5);
                        break;
                    case 24:
                        ena enaVar6 = new ena();
                        enaVar6.w = (byte) 10;
                        enaVar6.n0();
                        eVar2.presentFragment(enaVar6);
                        break;
                    case 25:
                        ena enaVar7 = new ena();
                        enaVar7.w = (byte) 11;
                        enaVar7.n0();
                        eVar2.presentFragment(enaVar7);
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
        zt8Var101.h = "tg://settings/appearance/tap-for-next-media";
        final byte b58 = 6;
        zt8 zt8Var102 = new zt8(jq7.x5, md6.L0(2131745958), "raiseToListenRow", md6.L0(2131752134), R.drawable.msg2_discussion, new Runnable() { // from class: tt8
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
                        dja.r(0, eVar2);
                        break;
                    case 3:
                        dja.r(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new ena());
                        break;
                    case 15:
                        eVar2.presentFragment(new ena());
                        break;
                    case 16:
                        eVar2.presentFragment(new ena());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        ena enaVar = new ena();
                        enaVar.w = (byte) 6;
                        enaVar.n0();
                        eVar2.presentFragment(enaVar);
                        break;
                    case 19:
                        ena enaVar2 = new ena();
                        enaVar2.w = (byte) 2;
                        enaVar2.n0();
                        eVar2.presentFragment(enaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        ena enaVar3 = new ena();
                        enaVar3.w = (byte) 1;
                        enaVar3.n0();
                        eVar2.presentFragment(enaVar3);
                        break;
                    case 22:
                        ena enaVar4 = new ena();
                        enaVar4.w = (byte) 4;
                        enaVar4.n0();
                        eVar2.presentFragment(enaVar4);
                        break;
                    case 23:
                        ena enaVar5 = new ena();
                        enaVar5.w = (byte) 3;
                        enaVar5.n0();
                        eVar2.presentFragment(enaVar5);
                        break;
                    case 24:
                        ena enaVar6 = new ena();
                        enaVar6.w = (byte) 10;
                        enaVar6.n0();
                        eVar2.presentFragment(enaVar6);
                        break;
                    case 25:
                        ena enaVar7 = new ena();
                        enaVar7.w = (byte) 11;
                        enaVar7.n0();
                        eVar2.presentFragment(enaVar7);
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
        zt8Var102.h = "tg://settings/data/raise-to-listen";
        final byte b59 = 7;
        zt8 zt8Var103 = new zt8(jq7.g5, md6.L0(2131745956), "raiseToSpeakRow", md6.L0(2131752134), R.drawable.msg2_discussion, new Runnable() { // from class: tt8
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
                        dja.r(0, eVar2);
                        break;
                    case 3:
                        dja.r(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new ena());
                        break;
                    case 15:
                        eVar2.presentFragment(new ena());
                        break;
                    case 16:
                        eVar2.presentFragment(new ena());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        ena enaVar = new ena();
                        enaVar.w = (byte) 6;
                        enaVar.n0();
                        eVar2.presentFragment(enaVar);
                        break;
                    case 19:
                        ena enaVar2 = new ena();
                        enaVar2.w = (byte) 2;
                        enaVar2.n0();
                        eVar2.presentFragment(enaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        ena enaVar3 = new ena();
                        enaVar3.w = (byte) 1;
                        enaVar3.n0();
                        eVar2.presentFragment(enaVar3);
                        break;
                    case 22:
                        ena enaVar4 = new ena();
                        enaVar4.w = (byte) 4;
                        enaVar4.n0();
                        eVar2.presentFragment(enaVar4);
                        break;
                    case 23:
                        ena enaVar5 = new ena();
                        enaVar5.w = (byte) 3;
                        enaVar5.n0();
                        eVar2.presentFragment(enaVar5);
                        break;
                    case 24:
                        ena enaVar6 = new ena();
                        enaVar6.w = (byte) 10;
                        enaVar6.n0();
                        eVar2.presentFragment(enaVar6);
                        break;
                    case 25:
                        ena enaVar7 = new ena();
                        enaVar7.w = (byte) 11;
                        enaVar7.n0();
                        eVar2.presentFragment(enaVar7);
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
        zt8Var103.h = "tg://settings/data/raise-to-speak";
        final byte b60 = 8;
        zt8 zt8Var104 = new zt8(jq7.w5, md6.L0(2131746964), "pauseOnMediaRow", md6.L0(2131752134), R.drawable.msg2_discussion, new Runnable() { // from class: tt8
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
                        dja.r(0, eVar2);
                        break;
                    case 3:
                        dja.r(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new ena());
                        break;
                    case 15:
                        eVar2.presentFragment(new ena());
                        break;
                    case 16:
                        eVar2.presentFragment(new ena());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        ena enaVar = new ena();
                        enaVar.w = (byte) 6;
                        enaVar.n0();
                        eVar2.presentFragment(enaVar);
                        break;
                    case 19:
                        ena enaVar2 = new ena();
                        enaVar2.w = (byte) 2;
                        enaVar2.n0();
                        eVar2.presentFragment(enaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        ena enaVar3 = new ena();
                        enaVar3.w = (byte) 1;
                        enaVar3.n0();
                        eVar2.presentFragment(enaVar3);
                        break;
                    case 22:
                        ena enaVar4 = new ena();
                        enaVar4.w = (byte) 4;
                        enaVar4.n0();
                        eVar2.presentFragment(enaVar4);
                        break;
                    case 23:
                        ena enaVar5 = new ena();
                        enaVar5.w = (byte) 3;
                        enaVar5.n0();
                        eVar2.presentFragment(enaVar5);
                        break;
                    case 24:
                        ena enaVar6 = new ena();
                        enaVar6.w = (byte) 10;
                        enaVar6.n0();
                        eVar2.presentFragment(enaVar6);
                        break;
                    case 25:
                        ena enaVar7 = new ena();
                        enaVar7.w = (byte) 11;
                        enaVar7.n0();
                        eVar2.presentFragment(enaVar7);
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
        zt8Var104.h = "tg://settings/data/pause-music";
        final byte b61 = 10;
        zt8 zt8Var105 = new zt8(jq7.v5, md6.L0(2131748040), "bluetoothScoRow", md6.L0(2131752134), R.drawable.msg2_discussion, new Runnable() { // from class: tt8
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
                        dja.r(0, eVar2);
                        break;
                    case 3:
                        dja.r(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new ena());
                        break;
                    case 15:
                        eVar2.presentFragment(new ena());
                        break;
                    case 16:
                        eVar2.presentFragment(new ena());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        ena enaVar = new ena();
                        enaVar.w = (byte) 6;
                        enaVar.n0();
                        eVar2.presentFragment(enaVar);
                        break;
                    case 19:
                        ena enaVar2 = new ena();
                        enaVar2.w = (byte) 2;
                        enaVar2.n0();
                        eVar2.presentFragment(enaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        ena enaVar3 = new ena();
                        enaVar3.w = (byte) 1;
                        enaVar3.n0();
                        eVar2.presentFragment(enaVar3);
                        break;
                    case 22:
                        ena enaVar4 = new ena();
                        enaVar4.w = (byte) 4;
                        enaVar4.n0();
                        eVar2.presentFragment(enaVar4);
                        break;
                    case 23:
                        ena enaVar5 = new ena();
                        enaVar5.w = (byte) 3;
                        enaVar5.n0();
                        eVar2.presentFragment(enaVar5);
                        break;
                    case 24:
                        ena enaVar6 = new ena();
                        enaVar6.w = (byte) 10;
                        enaVar6.n0();
                        eVar2.presentFragment(enaVar6);
                        break;
                    case 25:
                        ena enaVar7 = new ena();
                        enaVar7.w = (byte) 11;
                        enaVar7.n0();
                        eVar2.presentFragment(enaVar7);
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
        zt8 zt8Var106 = new zt8(jq7.e5, md6.L0(2131751361), "directShareRow", md6.L0(2131752134), R.drawable.msg2_discussion, new Runnable() { // from class: tt8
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
                        dja.r(0, eVar2);
                        break;
                    case 3:
                        dja.r(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new ena());
                        break;
                    case 15:
                        eVar2.presentFragment(new ena());
                        break;
                    case 16:
                        eVar2.presentFragment(new ena());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        ena enaVar = new ena();
                        enaVar.w = (byte) 6;
                        enaVar.n0();
                        eVar2.presentFragment(enaVar);
                        break;
                    case 19:
                        ena enaVar2 = new ena();
                        enaVar2.w = (byte) 2;
                        enaVar2.n0();
                        eVar2.presentFragment(enaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        ena enaVar3 = new ena();
                        enaVar3.w = (byte) 1;
                        enaVar3.n0();
                        eVar2.presentFragment(enaVar3);
                        break;
                    case 22:
                        ena enaVar4 = new ena();
                        enaVar4.w = (byte) 4;
                        enaVar4.n0();
                        eVar2.presentFragment(enaVar4);
                        break;
                    case 23:
                        ena enaVar5 = new ena();
                        enaVar5.w = (byte) 3;
                        enaVar5.n0();
                        eVar2.presentFragment(enaVar5);
                        break;
                    case 24:
                        ena enaVar6 = new ena();
                        enaVar6.w = (byte) 10;
                        enaVar6.n0();
                        eVar2.presentFragment(enaVar6);
                        break;
                    case 25:
                        ena enaVar7 = new ena();
                        enaVar7.w = (byte) 11;
                        enaVar7.n0();
                        eVar2.presentFragment(enaVar7);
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
        zt8 zt8Var107 = new zt8(jq7.h5, md6.L0(2131745155), "sendByEnterRow", md6.L0(2131752134), R.drawable.msg2_discussion, new Runnable() { // from class: tt8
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
                        dja.r(0, eVar2);
                        break;
                    case 3:
                        dja.r(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new ena());
                        break;
                    case 15:
                        eVar2.presentFragment(new ena());
                        break;
                    case 16:
                        eVar2.presentFragment(new ena());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        ena enaVar = new ena();
                        enaVar.w = (byte) 6;
                        enaVar.n0();
                        eVar2.presentFragment(enaVar);
                        break;
                    case 19:
                        ena enaVar2 = new ena();
                        enaVar2.w = (byte) 2;
                        enaVar2.n0();
                        eVar2.presentFragment(enaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        ena enaVar3 = new ena();
                        enaVar3.w = (byte) 1;
                        enaVar3.n0();
                        eVar2.presentFragment(enaVar3);
                        break;
                    case 22:
                        ena enaVar4 = new ena();
                        enaVar4.w = (byte) 4;
                        enaVar4.n0();
                        eVar2.presentFragment(enaVar4);
                        break;
                    case 23:
                        ena enaVar5 = new ena();
                        enaVar5.w = (byte) 3;
                        enaVar5.n0();
                        eVar2.presentFragment(enaVar5);
                        break;
                    case 24:
                        ena enaVar6 = new ena();
                        enaVar6.w = (byte) 10;
                        enaVar6.n0();
                        eVar2.presentFragment(enaVar6);
                        break;
                    case 25:
                        ena enaVar7 = new ena();
                        enaVar7.w = (byte) 11;
                        enaVar7.n0();
                        eVar2.presentFragment(enaVar7);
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
        zt8 zt8Var108 = new zt8(jq7.o5, md6.L0(2131751290), "distanceRow", md6.L0(2131752134), R.drawable.msg2_discussion, new Runnable() { // from class: tt8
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
                        dja.r(0, eVar2);
                        break;
                    case 3:
                        dja.r(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new ena());
                        break;
                    case 15:
                        eVar2.presentFragment(new ena());
                        break;
                    case 16:
                        eVar2.presentFragment(new ena());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        ena enaVar = new ena();
                        enaVar.w = (byte) 6;
                        enaVar.n0();
                        eVar2.presentFragment(enaVar);
                        break;
                    case 19:
                        ena enaVar2 = new ena();
                        enaVar2.w = (byte) 2;
                        enaVar2.n0();
                        eVar2.presentFragment(enaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        ena enaVar3 = new ena();
                        enaVar3.w = (byte) 1;
                        enaVar3.n0();
                        eVar2.presentFragment(enaVar3);
                        break;
                    case 22:
                        ena enaVar4 = new ena();
                        enaVar4.w = (byte) 4;
                        enaVar4.n0();
                        eVar2.presentFragment(enaVar4);
                        break;
                    case 23:
                        ena enaVar5 = new ena();
                        enaVar5.w = (byte) 3;
                        enaVar5.n0();
                        eVar2.presentFragment(enaVar5);
                        break;
                    case 24:
                        ena enaVar6 = new ena();
                        enaVar6.w = (byte) 10;
                        enaVar6.n0();
                        eVar2.presentFragment(enaVar6);
                        break;
                    case 25:
                        ena enaVar7 = new ena();
                        enaVar7.w = (byte) 11;
                        enaVar7.n0();
                        eVar2.presentFragment(enaVar7);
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
        zt8 zt8Var109 = new zt8(1000, md6.L0(2131744721), md6.L0(2131752134), R.drawable.msg2_speech, new Runnable() { // from class: tt8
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
                        dja.r(0, eVar2);
                        break;
                    case 3:
                        dja.r(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new ena());
                        break;
                    case 15:
                        eVar2.presentFragment(new ena());
                        break;
                    case 16:
                        eVar2.presentFragment(new ena());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        ena enaVar = new ena();
                        enaVar.w = (byte) 6;
                        enaVar.n0();
                        eVar2.presentFragment(enaVar);
                        break;
                    case 19:
                        ena enaVar2 = new ena();
                        enaVar2.w = (byte) 2;
                        enaVar2.n0();
                        eVar2.presentFragment(enaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        ena enaVar3 = new ena();
                        enaVar3.w = (byte) 1;
                        enaVar3.n0();
                        eVar2.presentFragment(enaVar3);
                        break;
                    case 22:
                        ena enaVar4 = new ena();
                        enaVar4.w = (byte) 4;
                        enaVar4.n0();
                        eVar2.presentFragment(enaVar4);
                        break;
                    case 23:
                        ena enaVar5 = new ena();
                        enaVar5.w = (byte) 3;
                        enaVar5.n0();
                        eVar2.presentFragment(enaVar5);
                        break;
                    case 24:
                        ena enaVar6 = new ena();
                        enaVar6.w = (byte) 10;
                        enaVar6.n0();
                        eVar2.presentFragment(enaVar6);
                        break;
                    case 25:
                        ena enaVar7 = new ena();
                        enaVar7.w = (byte) 11;
                        enaVar7.n0();
                        eVar2.presentFragment(enaVar7);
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
        zt8 zt8Var110 = new zt8(1001, md6.L0(2131744718), null, md6.L0(2131752134), md6.L0(2131744721), R.drawable.msg2_speech, new Runnable() { // from class: tt8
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
                        dja.r(0, eVar2);
                        break;
                    case 3:
                        dja.r(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new ena());
                        break;
                    case 15:
                        eVar2.presentFragment(new ena());
                        break;
                    case 16:
                        eVar2.presentFragment(new ena());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        ena enaVar = new ena();
                        enaVar.w = (byte) 6;
                        enaVar.n0();
                        eVar2.presentFragment(enaVar);
                        break;
                    case 19:
                        ena enaVar2 = new ena();
                        enaVar2.w = (byte) 2;
                        enaVar2.n0();
                        eVar2.presentFragment(enaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        ena enaVar3 = new ena();
                        enaVar3.w = (byte) 1;
                        enaVar3.n0();
                        eVar2.presentFragment(enaVar3);
                        break;
                    case 22:
                        ena enaVar4 = new ena();
                        enaVar4.w = (byte) 4;
                        enaVar4.n0();
                        eVar2.presentFragment(enaVar4);
                        break;
                    case 23:
                        ena enaVar5 = new ena();
                        enaVar5.w = (byte) 3;
                        enaVar5.n0();
                        eVar2.presentFragment(enaVar5);
                        break;
                    case 24:
                        ena enaVar6 = new ena();
                        enaVar6.w = (byte) 10;
                        enaVar6.n0();
                        eVar2.presentFragment(enaVar6);
                        break;
                    case 25:
                        ena enaVar7 = new ena();
                        enaVar7.w = (byte) 11;
                        enaVar7.n0();
                        eVar2.presentFragment(enaVar7);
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
        zt8 zt8Var111 = new zt8(1002, md6.L0(2131744752), null, md6.L0(2131752134), md6.L0(2131744721), R.drawable.msg2_speech, new Runnable() { // from class: tt8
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
                        dja.r(0, eVar2);
                        break;
                    case 3:
                        dja.r(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new ena());
                        break;
                    case 15:
                        eVar2.presentFragment(new ena());
                        break;
                    case 16:
                        eVar2.presentFragment(new ena());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        ena enaVar = new ena();
                        enaVar.w = (byte) 6;
                        enaVar.n0();
                        eVar2.presentFragment(enaVar);
                        break;
                    case 19:
                        ena enaVar2 = new ena();
                        enaVar2.w = (byte) 2;
                        enaVar2.n0();
                        eVar2.presentFragment(enaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        ena enaVar3 = new ena();
                        enaVar3.w = (byte) 1;
                        enaVar3.n0();
                        eVar2.presentFragment(enaVar3);
                        break;
                    case 22:
                        ena enaVar4 = new ena();
                        enaVar4.w = (byte) 4;
                        enaVar4.n0();
                        eVar2.presentFragment(enaVar4);
                        break;
                    case 23:
                        ena enaVar5 = new ena();
                        enaVar5.w = (byte) 3;
                        enaVar5.n0();
                        eVar2.presentFragment(enaVar5);
                        break;
                    case 24:
                        ena enaVar6 = new ena();
                        enaVar6.w = (byte) 10;
                        enaVar6.n0();
                        eVar2.presentFragment(enaVar6);
                        break;
                    case 25:
                        ena enaVar7 = new ena();
                        enaVar7.w = (byte) 11;
                        enaVar7.n0();
                        eVar2.presentFragment(enaVar7);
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
        zt8 zt8Var112 = new zt8(1003, md6.L0(2131744726), null, md6.L0(2131752134), md6.L0(2131744721), R.drawable.msg2_speech, new Runnable() { // from class: tt8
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
                        dja.r(0, eVar2);
                        break;
                    case 3:
                        dja.r(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new ena());
                        break;
                    case 15:
                        eVar2.presentFragment(new ena());
                        break;
                    case 16:
                        eVar2.presentFragment(new ena());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        ena enaVar = new ena();
                        enaVar.w = (byte) 6;
                        enaVar.n0();
                        eVar2.presentFragment(enaVar);
                        break;
                    case 19:
                        ena enaVar2 = new ena();
                        enaVar2.w = (byte) 2;
                        enaVar2.n0();
                        eVar2.presentFragment(enaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        ena enaVar3 = new ena();
                        enaVar3.w = (byte) 1;
                        enaVar3.n0();
                        eVar2.presentFragment(enaVar3);
                        break;
                    case 22:
                        ena enaVar4 = new ena();
                        enaVar4.w = (byte) 4;
                        enaVar4.n0();
                        eVar2.presentFragment(enaVar4);
                        break;
                    case 23:
                        ena enaVar5 = new ena();
                        enaVar5.w = (byte) 3;
                        enaVar5.n0();
                        eVar2.presentFragment(enaVar5);
                        break;
                    case 24:
                        ena enaVar6 = new ena();
                        enaVar6.w = (byte) 10;
                        enaVar6.n0();
                        eVar2.presentFragment(enaVar6);
                        break;
                    case 25:
                        ena enaVar7 = new ena();
                        enaVar7.w = (byte) 11;
                        enaVar7.n0();
                        eVar2.presentFragment(enaVar7);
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
        zt8 zt8Var113 = new zt8(1004, md6.L0(2131744734), null, md6.L0(2131752134), md6.L0(2131744721), R.drawable.msg2_speech, new Runnable() { // from class: tt8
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
                        dja.r(0, eVar2);
                        break;
                    case 3:
                        dja.r(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new ena());
                        break;
                    case 15:
                        eVar2.presentFragment(new ena());
                        break;
                    case 16:
                        eVar2.presentFragment(new ena());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        ena enaVar = new ena();
                        enaVar.w = (byte) 6;
                        enaVar.n0();
                        eVar2.presentFragment(enaVar);
                        break;
                    case 19:
                        ena enaVar2 = new ena();
                        enaVar2.w = (byte) 2;
                        enaVar2.n0();
                        eVar2.presentFragment(enaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        ena enaVar3 = new ena();
                        enaVar3.w = (byte) 1;
                        enaVar3.n0();
                        eVar2.presentFragment(enaVar3);
                        break;
                    case 22:
                        ena enaVar4 = new ena();
                        enaVar4.w = (byte) 4;
                        enaVar4.n0();
                        eVar2.presentFragment(enaVar4);
                        break;
                    case 23:
                        ena enaVar5 = new ena();
                        enaVar5.w = (byte) 3;
                        enaVar5.n0();
                        eVar2.presentFragment(enaVar5);
                        break;
                    case 24:
                        ena enaVar6 = new ena();
                        enaVar6.w = (byte) 10;
                        enaVar6.n0();
                        eVar2.presentFragment(enaVar6);
                        break;
                    case 25:
                        ena enaVar7 = new ena();
                        enaVar7.w = (byte) 11;
                        enaVar7.n0();
                        eVar2.presentFragment(enaVar7);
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
        zt8 zt8Var114 = new zt8(1005, md6.L0(2131744753), null, md6.L0(2131752134), md6.L0(2131744721), R.drawable.msg2_speech, new Runnable() { // from class: tt8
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
                        dja.r(0, eVar2);
                        break;
                    case 3:
                        dja.r(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new ena());
                        break;
                    case 15:
                        eVar2.presentFragment(new ena());
                        break;
                    case 16:
                        eVar2.presentFragment(new ena());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        ena enaVar = new ena();
                        enaVar.w = (byte) 6;
                        enaVar.n0();
                        eVar2.presentFragment(enaVar);
                        break;
                    case 19:
                        ena enaVar2 = new ena();
                        enaVar2.w = (byte) 2;
                        enaVar2.n0();
                        eVar2.presentFragment(enaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        ena enaVar3 = new ena();
                        enaVar3.w = (byte) 1;
                        enaVar3.n0();
                        eVar2.presentFragment(enaVar3);
                        break;
                    case 22:
                        ena enaVar4 = new ena();
                        enaVar4.w = (byte) 4;
                        enaVar4.n0();
                        eVar2.presentFragment(enaVar4);
                        break;
                    case 23:
                        ena enaVar5 = new ena();
                        enaVar5.w = (byte) 3;
                        enaVar5.n0();
                        eVar2.presentFragment(enaVar5);
                        break;
                    case 24:
                        ena enaVar6 = new ena();
                        enaVar6.w = (byte) 10;
                        enaVar6.n0();
                        eVar2.presentFragment(enaVar6);
                        break;
                    case 25:
                        ena enaVar7 = new ena();
                        enaVar7.w = (byte) 11;
                        enaVar7.n0();
                        eVar2.presentFragment(enaVar7);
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
        zt8 zt8Var115 = new zt8(1006, md6.L0(2131744751), null, md6.L0(2131752134), md6.L0(2131744721), R.drawable.msg2_speech, new Runnable() { // from class: tt8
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
                        dja.r(0, eVar2);
                        break;
                    case 3:
                        dja.r(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new ena());
                        break;
                    case 15:
                        eVar2.presentFragment(new ena());
                        break;
                    case 16:
                        eVar2.presentFragment(new ena());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        ena enaVar = new ena();
                        enaVar.w = (byte) 6;
                        enaVar.n0();
                        eVar2.presentFragment(enaVar);
                        break;
                    case 19:
                        ena enaVar2 = new ena();
                        enaVar2.w = (byte) 2;
                        enaVar2.n0();
                        eVar2.presentFragment(enaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        ena enaVar3 = new ena();
                        enaVar3.w = (byte) 1;
                        enaVar3.n0();
                        eVar2.presentFragment(enaVar3);
                        break;
                    case 22:
                        ena enaVar4 = new ena();
                        enaVar4.w = (byte) 4;
                        enaVar4.n0();
                        eVar2.presentFragment(enaVar4);
                        break;
                    case 23:
                        ena enaVar5 = new ena();
                        enaVar5.w = (byte) 3;
                        enaVar5.n0();
                        eVar2.presentFragment(enaVar5);
                        break;
                    case 24:
                        ena enaVar6 = new ena();
                        enaVar6.w = (byte) 10;
                        enaVar6.n0();
                        eVar2.presentFragment(enaVar6);
                        break;
                    case 25:
                        ena enaVar7 = new ena();
                        enaVar7.w = (byte) 11;
                        enaVar7.n0();
                        eVar2.presentFragment(enaVar7);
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
        zt8 zt8Var116 = new zt8(1007, md6.L0(2131744695), null, md6.L0(2131752134), md6.L0(2131744721), R.drawable.msg2_speech, new Runnable() { // from class: tt8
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
                        dja.r(0, eVar2);
                        break;
                    case 3:
                        dja.r(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new ena());
                        break;
                    case 15:
                        eVar2.presentFragment(new ena());
                        break;
                    case 16:
                        eVar2.presentFragment(new ena());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        ena enaVar = new ena();
                        enaVar.w = (byte) 6;
                        enaVar.n0();
                        eVar2.presentFragment(enaVar);
                        break;
                    case 19:
                        ena enaVar2 = new ena();
                        enaVar2.w = (byte) 2;
                        enaVar2.n0();
                        eVar2.presentFragment(enaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        ena enaVar3 = new ena();
                        enaVar3.w = (byte) 1;
                        enaVar3.n0();
                        eVar2.presentFragment(enaVar3);
                        break;
                    case 22:
                        ena enaVar4 = new ena();
                        enaVar4.w = (byte) 4;
                        enaVar4.n0();
                        eVar2.presentFragment(enaVar4);
                        break;
                    case 23:
                        ena enaVar5 = new ena();
                        enaVar5.w = (byte) 3;
                        enaVar5.n0();
                        eVar2.presentFragment(enaVar5);
                        break;
                    case 24:
                        ena enaVar6 = new ena();
                        enaVar6.w = (byte) 10;
                        enaVar6.n0();
                        eVar2.presentFragment(enaVar6);
                        break;
                    case 25:
                        ena enaVar7 = new ena();
                        enaVar7.w = (byte) 11;
                        enaVar7.n0();
                        eVar2.presentFragment(enaVar7);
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
        zt8 zt8Var117 = new zt8(1008, md6.L0(2131744693), null, md6.L0(2131752134), md6.L0(2131744721), R.drawable.msg2_speech, new Runnable() { // from class: tt8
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
                        dja.r(0, eVar2);
                        break;
                    case 3:
                        dja.r(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new ena());
                        break;
                    case 15:
                        eVar2.presentFragment(new ena());
                        break;
                    case 16:
                        eVar2.presentFragment(new ena());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        ena enaVar = new ena();
                        enaVar.w = (byte) 6;
                        enaVar.n0();
                        eVar2.presentFragment(enaVar);
                        break;
                    case 19:
                        ena enaVar2 = new ena();
                        enaVar2.w = (byte) 2;
                        enaVar2.n0();
                        eVar2.presentFragment(enaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        ena enaVar3 = new ena();
                        enaVar3.w = (byte) 1;
                        enaVar3.n0();
                        eVar2.presentFragment(enaVar3);
                        break;
                    case 22:
                        ena enaVar4 = new ena();
                        enaVar4.w = (byte) 4;
                        enaVar4.n0();
                        eVar2.presentFragment(enaVar4);
                        break;
                    case 23:
                        ena enaVar5 = new ena();
                        enaVar5.w = (byte) 3;
                        enaVar5.n0();
                        eVar2.presentFragment(enaVar5);
                        break;
                    case 24:
                        ena enaVar6 = new ena();
                        enaVar6.w = (byte) 10;
                        enaVar6.n0();
                        eVar2.presentFragment(enaVar6);
                        break;
                    case 25:
                        ena enaVar7 = new ena();
                        enaVar7.w = (byte) 11;
                        enaVar7.n0();
                        eVar2.presentFragment(enaVar7);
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
        zt8 zt8Var118 = new zt8(1009, md6.L0(2131744697), null, md6.L0(2131752134), md6.L0(2131744721), R.drawable.msg2_speech, new Runnable() { // from class: tt8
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
                        dja.r(0, eVar2);
                        break;
                    case 3:
                        dja.r(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new ena());
                        break;
                    case 15:
                        eVar2.presentFragment(new ena());
                        break;
                    case 16:
                        eVar2.presentFragment(new ena());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        ena enaVar = new ena();
                        enaVar.w = (byte) 6;
                        enaVar.n0();
                        eVar2.presentFragment(enaVar);
                        break;
                    case 19:
                        ena enaVar2 = new ena();
                        enaVar2.w = (byte) 2;
                        enaVar2.n0();
                        eVar2.presentFragment(enaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        ena enaVar3 = new ena();
                        enaVar3.w = (byte) 1;
                        enaVar3.n0();
                        eVar2.presentFragment(enaVar3);
                        break;
                    case 22:
                        ena enaVar4 = new ena();
                        enaVar4.w = (byte) 4;
                        enaVar4.n0();
                        eVar2.presentFragment(enaVar4);
                        break;
                    case 23:
                        ena enaVar5 = new ena();
                        enaVar5.w = (byte) 3;
                        enaVar5.n0();
                        eVar2.presentFragment(enaVar5);
                        break;
                    case 24:
                        ena enaVar6 = new ena();
                        enaVar6.w = (byte) 10;
                        enaVar6.n0();
                        eVar2.presentFragment(enaVar6);
                        break;
                    case 25:
                        ena enaVar7 = new ena();
                        enaVar7.w = (byte) 11;
                        enaVar7.n0();
                        eVar2.presentFragment(enaVar7);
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
        zt8 zt8Var119 = new zt8(600, md6.L0(2131744240), R.drawable.msg2_sticker, new Runnable() { // from class: tt8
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
                        dja.r(0, eVar2);
                        break;
                    case 3:
                        dja.r(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new ena());
                        break;
                    case 15:
                        eVar2.presentFragment(new ena());
                        break;
                    case 16:
                        eVar2.presentFragment(new ena());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        ena enaVar = new ena();
                        enaVar.w = (byte) 6;
                        enaVar.n0();
                        eVar2.presentFragment(enaVar);
                        break;
                    case 19:
                        ena enaVar2 = new ena();
                        enaVar2.w = (byte) 2;
                        enaVar2.n0();
                        eVar2.presentFragment(enaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        ena enaVar3 = new ena();
                        enaVar3.w = (byte) 1;
                        enaVar3.n0();
                        eVar2.presentFragment(enaVar3);
                        break;
                    case 22:
                        ena enaVar4 = new ena();
                        enaVar4.w = (byte) 4;
                        enaVar4.n0();
                        eVar2.presentFragment(enaVar4);
                        break;
                    case 23:
                        ena enaVar5 = new ena();
                        enaVar5.w = (byte) 3;
                        enaVar5.n0();
                        eVar2.presentFragment(enaVar5);
                        break;
                    case 24:
                        ena enaVar6 = new ena();
                        enaVar6.w = (byte) 10;
                        enaVar6.n0();
                        eVar2.presentFragment(enaVar6);
                        break;
                    case 25:
                        ena enaVar7 = new ena();
                        enaVar7.w = (byte) 11;
                        enaVar7.n0();
                        eVar2.presentFragment(enaVar7);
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
        zt8Var119.h = "tg://settings/appearance/stickers-and-emoji";
        final byte b76 = 27;
        zt8 zt8Var120 = new zt8(601, md6.L0(2131743753), "suggestRow", md6.L0(2131744240), R.drawable.msg2_sticker, new Runnable() { // from class: tt8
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
                        dja.r(0, eVar2);
                        break;
                    case 3:
                        dja.r(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new ena());
                        break;
                    case 15:
                        eVar2.presentFragment(new ena());
                        break;
                    case 16:
                        eVar2.presentFragment(new ena());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        ena enaVar = new ena();
                        enaVar.w = (byte) 6;
                        enaVar.n0();
                        eVar2.presentFragment(enaVar);
                        break;
                    case 19:
                        ena enaVar2 = new ena();
                        enaVar2.w = (byte) 2;
                        enaVar2.n0();
                        eVar2.presentFragment(enaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        ena enaVar3 = new ena();
                        enaVar3.w = (byte) 1;
                        enaVar3.n0();
                        eVar2.presentFragment(enaVar3);
                        break;
                    case 22:
                        ena enaVar4 = new ena();
                        enaVar4.w = (byte) 4;
                        enaVar4.n0();
                        eVar2.presentFragment(enaVar4);
                        break;
                    case 23:
                        ena enaVar5 = new ena();
                        enaVar5.w = (byte) 3;
                        enaVar5.n0();
                        eVar2.presentFragment(enaVar5);
                        break;
                    case 24:
                        ena enaVar6 = new ena();
                        enaVar6.w = (byte) 10;
                        enaVar6.n0();
                        eVar2.presentFragment(enaVar6);
                        break;
                    case 25:
                        ena enaVar7 = new ena();
                        enaVar7.w = (byte) 11;
                        enaVar7.n0();
                        eVar2.presentFragment(enaVar7);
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
        zt8 zt8Var121 = new zt8(602, md6.L0(2131750756), "featuredStickersHeaderRow", md6.L0(2131744240), R.drawable.msg2_sticker, new Runnable() { // from class: tt8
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
                        dja.r(0, eVar2);
                        break;
                    case 3:
                        dja.r(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new ena());
                        break;
                    case 15:
                        eVar2.presentFragment(new ena());
                        break;
                    case 16:
                        eVar2.presentFragment(new ena());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        ena enaVar = new ena();
                        enaVar.w = (byte) 6;
                        enaVar.n0();
                        eVar2.presentFragment(enaVar);
                        break;
                    case 19:
                        ena enaVar2 = new ena();
                        enaVar2.w = (byte) 2;
                        enaVar2.n0();
                        eVar2.presentFragment(enaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        ena enaVar3 = new ena();
                        enaVar3.w = (byte) 1;
                        enaVar3.n0();
                        eVar2.presentFragment(enaVar3);
                        break;
                    case 22:
                        ena enaVar4 = new ena();
                        enaVar4.w = (byte) 4;
                        enaVar4.n0();
                        eVar2.presentFragment(enaVar4);
                        break;
                    case 23:
                        ena enaVar5 = new ena();
                        enaVar5.w = (byte) 3;
                        enaVar5.n0();
                        eVar2.presentFragment(enaVar5);
                        break;
                    case 24:
                        ena enaVar6 = new ena();
                        enaVar6.w = (byte) 10;
                        enaVar6.n0();
                        eVar2.presentFragment(enaVar6);
                        break;
                    case 25:
                        ena enaVar7 = new ena();
                        enaVar7.w = (byte) 11;
                        enaVar7.n0();
                        eVar2.presentFragment(enaVar7);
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
        zt8 zt8Var122 = new zt8(603, md6.L0(2131748285), null, md6.L0(2131744240), R.drawable.msg2_sticker, new Runnable() { // from class: ut8
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b78;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        gn8 gn8Var = new gn8(eVar2, 0, false);
                        gn8Var.B0();
                        eVar2.showDialog(gn8Var);
                        break;
                    case 1:
                        gn8 gn8Var2 = new gn8(eVar2, 11, false);
                        gn8Var2.B0();
                        eVar2.showDialog(gn8Var2);
                        break;
                    case 2:
                        gn8 gn8Var3 = new gn8(eVar2, 1, false);
                        gn8Var3.B0();
                        eVar2.showDialog(gn8Var3);
                        break;
                    case 3:
                        gn8 gn8Var4 = new gn8(eVar2, 2, false);
                        gn8Var4.B0();
                        eVar2.showDialog(gn8Var4);
                        break;
                    case 4:
                        gn8 gn8Var5 = new gn8(eVar2, 8, false);
                        gn8Var5.B0();
                        eVar2.showDialog(gn8Var5);
                        break;
                    case 5:
                        gn8 gn8Var6 = new gn8(eVar2, 3, false);
                        gn8Var6.B0();
                        eVar2.showDialog(gn8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        gn8 gn8Var7 = new gn8(eVar2, 4, false);
                        gn8Var7.B0();
                        eVar2.showDialog(gn8Var7);
                        break;
                    case 8:
                        gn8 gn8Var8 = new gn8(eVar2, 5, false);
                        gn8Var8.B0();
                        eVar2.showDialog(gn8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        gn8 gn8Var9 = new gn8(eVar2, 9, false);
                        gn8Var9.B0();
                        eVar2.showDialog(gn8Var9);
                        break;
                    case 11:
                        gn8 gn8Var10 = new gn8(eVar2, 6, false);
                        gn8Var10.B0();
                        eVar2.showDialog(gn8Var10);
                        break;
                    case 12:
                        gn8 gn8Var11 = new gn8(eVar2, 7, false);
                        gn8Var11.B0();
                        eVar2.showDialog(gn8Var11);
                        break;
                    case 13:
                        gn8 gn8Var12 = new gn8(eVar2, 10, false);
                        gn8Var12.B0();
                        eVar2.showDialog(gn8Var12);
                        break;
                    case 14:
                        gn8 gn8Var13 = new gn8(eVar2, 12, false);
                        gn8Var13.B0();
                        eVar2.showDialog(gn8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new x96());
                        break;
                    case 16:
                        x96 x96Var = new x96();
                        eVar2.presentFragment(x96Var);
                        x96Var.g0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new tt(0));
                        break;
                    case 18:
                        x96 x96Var2 = new x96();
                        eVar2.presentFragment(x96Var2);
                        x96Var2.h0(3);
                        x96Var2.g0(1);
                        break;
                    case 19:
                        x96 x96Var3 = new x96();
                        eVar2.presentFragment(x96Var3);
                        x96Var3.h0(3);
                        x96Var3.g0(2);
                        break;
                    case 20:
                        x96 x96Var4 = new x96();
                        eVar2.presentFragment(x96Var4);
                        x96Var4.g0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        x96 x96Var5 = new x96();
                        eVar2.presentFragment(x96Var5);
                        x96Var5.h0(28700);
                        x96Var5.g0(16388);
                        break;
                    case 23:
                        x96 x96Var6 = new x96();
                        eVar2.presentFragment(x96Var6);
                        x96Var6.h0(28700);
                        x96Var6.g0(8200);
                        break;
                    case 24:
                        x96 x96Var7 = new x96();
                        eVar2.presentFragment(x96Var7);
                        x96Var7.h0(28700);
                        x96Var7.g0(4112);
                        break;
                    case 25:
                        x96 x96Var8 = new x96();
                        eVar2.presentFragment(x96Var8);
                        x96Var8.g0(360928);
                        break;
                    case 26:
                        x96 x96Var9 = new x96();
                        eVar2.presentFragment(x96Var9);
                        x96Var9.h0(360928);
                        x96Var9.g0(32);
                        break;
                    case 27:
                        x96 x96Var10 = new x96();
                        eVar2.presentFragment(x96Var10);
                        x96Var10.h0(360928);
                        x96Var10.g0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new tt(1));
                        break;
                    default:
                        x96 x96Var11 = new x96();
                        eVar2.presentFragment(x96Var11);
                        x96Var11.h0(360928);
                        x96Var11.g0(128);
                        break;
                }
            }
        });
        final byte b79 = 17;
        zt8 zt8Var123 = new zt8(604, md6.L0(2131754081), null, md6.L0(2131744240), R.drawable.msg2_sticker, new Runnable() { // from class: ut8
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b79;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        gn8 gn8Var = new gn8(eVar2, 0, false);
                        gn8Var.B0();
                        eVar2.showDialog(gn8Var);
                        break;
                    case 1:
                        gn8 gn8Var2 = new gn8(eVar2, 11, false);
                        gn8Var2.B0();
                        eVar2.showDialog(gn8Var2);
                        break;
                    case 2:
                        gn8 gn8Var3 = new gn8(eVar2, 1, false);
                        gn8Var3.B0();
                        eVar2.showDialog(gn8Var3);
                        break;
                    case 3:
                        gn8 gn8Var4 = new gn8(eVar2, 2, false);
                        gn8Var4.B0();
                        eVar2.showDialog(gn8Var4);
                        break;
                    case 4:
                        gn8 gn8Var5 = new gn8(eVar2, 8, false);
                        gn8Var5.B0();
                        eVar2.showDialog(gn8Var5);
                        break;
                    case 5:
                        gn8 gn8Var6 = new gn8(eVar2, 3, false);
                        gn8Var6.B0();
                        eVar2.showDialog(gn8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        gn8 gn8Var7 = new gn8(eVar2, 4, false);
                        gn8Var7.B0();
                        eVar2.showDialog(gn8Var7);
                        break;
                    case 8:
                        gn8 gn8Var8 = new gn8(eVar2, 5, false);
                        gn8Var8.B0();
                        eVar2.showDialog(gn8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        gn8 gn8Var9 = new gn8(eVar2, 9, false);
                        gn8Var9.B0();
                        eVar2.showDialog(gn8Var9);
                        break;
                    case 11:
                        gn8 gn8Var10 = new gn8(eVar2, 6, false);
                        gn8Var10.B0();
                        eVar2.showDialog(gn8Var10);
                        break;
                    case 12:
                        gn8 gn8Var11 = new gn8(eVar2, 7, false);
                        gn8Var11.B0();
                        eVar2.showDialog(gn8Var11);
                        break;
                    case 13:
                        gn8 gn8Var12 = new gn8(eVar2, 10, false);
                        gn8Var12.B0();
                        eVar2.showDialog(gn8Var12);
                        break;
                    case 14:
                        gn8 gn8Var13 = new gn8(eVar2, 12, false);
                        gn8Var13.B0();
                        eVar2.showDialog(gn8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new x96());
                        break;
                    case 16:
                        x96 x96Var = new x96();
                        eVar2.presentFragment(x96Var);
                        x96Var.g0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new tt(0));
                        break;
                    case 18:
                        x96 x96Var2 = new x96();
                        eVar2.presentFragment(x96Var2);
                        x96Var2.h0(3);
                        x96Var2.g0(1);
                        break;
                    case 19:
                        x96 x96Var3 = new x96();
                        eVar2.presentFragment(x96Var3);
                        x96Var3.h0(3);
                        x96Var3.g0(2);
                        break;
                    case 20:
                        x96 x96Var4 = new x96();
                        eVar2.presentFragment(x96Var4);
                        x96Var4.g0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        x96 x96Var5 = new x96();
                        eVar2.presentFragment(x96Var5);
                        x96Var5.h0(28700);
                        x96Var5.g0(16388);
                        break;
                    case 23:
                        x96 x96Var6 = new x96();
                        eVar2.presentFragment(x96Var6);
                        x96Var6.h0(28700);
                        x96Var6.g0(8200);
                        break;
                    case 24:
                        x96 x96Var7 = new x96();
                        eVar2.presentFragment(x96Var7);
                        x96Var7.h0(28700);
                        x96Var7.g0(4112);
                        break;
                    case 25:
                        x96 x96Var8 = new x96();
                        eVar2.presentFragment(x96Var8);
                        x96Var8.g0(360928);
                        break;
                    case 26:
                        x96 x96Var9 = new x96();
                        eVar2.presentFragment(x96Var9);
                        x96Var9.h0(360928);
                        x96Var9.g0(32);
                        break;
                    case 27:
                        x96 x96Var10 = new x96();
                        eVar2.presentFragment(x96Var10);
                        x96Var10.h0(360928);
                        x96Var10.g0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new tt(1));
                        break;
                    default:
                        x96 x96Var11 = new x96();
                        eVar2.presentFragment(x96Var11);
                        x96Var11.h0(360928);
                        x96Var11.g0(128);
                        break;
                }
            }
        });
        zt8Var123.h = "tg://settings/appearance/stickers-and-emoji/archived";
        final byte b80 = 28;
        zt8 zt8Var124 = new zt8(605, md6.L0(2131754086), null, md6.L0(2131744240), R.drawable.msg2_sticker, new Runnable() { // from class: ut8
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b80;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        gn8 gn8Var = new gn8(eVar2, 0, false);
                        gn8Var.B0();
                        eVar2.showDialog(gn8Var);
                        break;
                    case 1:
                        gn8 gn8Var2 = new gn8(eVar2, 11, false);
                        gn8Var2.B0();
                        eVar2.showDialog(gn8Var2);
                        break;
                    case 2:
                        gn8 gn8Var3 = new gn8(eVar2, 1, false);
                        gn8Var3.B0();
                        eVar2.showDialog(gn8Var3);
                        break;
                    case 3:
                        gn8 gn8Var4 = new gn8(eVar2, 2, false);
                        gn8Var4.B0();
                        eVar2.showDialog(gn8Var4);
                        break;
                    case 4:
                        gn8 gn8Var5 = new gn8(eVar2, 8, false);
                        gn8Var5.B0();
                        eVar2.showDialog(gn8Var5);
                        break;
                    case 5:
                        gn8 gn8Var6 = new gn8(eVar2, 3, false);
                        gn8Var6.B0();
                        eVar2.showDialog(gn8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        gn8 gn8Var7 = new gn8(eVar2, 4, false);
                        gn8Var7.B0();
                        eVar2.showDialog(gn8Var7);
                        break;
                    case 8:
                        gn8 gn8Var8 = new gn8(eVar2, 5, false);
                        gn8Var8.B0();
                        eVar2.showDialog(gn8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        gn8 gn8Var9 = new gn8(eVar2, 9, false);
                        gn8Var9.B0();
                        eVar2.showDialog(gn8Var9);
                        break;
                    case 11:
                        gn8 gn8Var10 = new gn8(eVar2, 6, false);
                        gn8Var10.B0();
                        eVar2.showDialog(gn8Var10);
                        break;
                    case 12:
                        gn8 gn8Var11 = new gn8(eVar2, 7, false);
                        gn8Var11.B0();
                        eVar2.showDialog(gn8Var11);
                        break;
                    case 13:
                        gn8 gn8Var12 = new gn8(eVar2, 10, false);
                        gn8Var12.B0();
                        eVar2.showDialog(gn8Var12);
                        break;
                    case 14:
                        gn8 gn8Var13 = new gn8(eVar2, 12, false);
                        gn8Var13.B0();
                        eVar2.showDialog(gn8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new x96());
                        break;
                    case 16:
                        x96 x96Var = new x96();
                        eVar2.presentFragment(x96Var);
                        x96Var.g0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new tt(0));
                        break;
                    case 18:
                        x96 x96Var2 = new x96();
                        eVar2.presentFragment(x96Var2);
                        x96Var2.h0(3);
                        x96Var2.g0(1);
                        break;
                    case 19:
                        x96 x96Var3 = new x96();
                        eVar2.presentFragment(x96Var3);
                        x96Var3.h0(3);
                        x96Var3.g0(2);
                        break;
                    case 20:
                        x96 x96Var4 = new x96();
                        eVar2.presentFragment(x96Var4);
                        x96Var4.g0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        x96 x96Var5 = new x96();
                        eVar2.presentFragment(x96Var5);
                        x96Var5.h0(28700);
                        x96Var5.g0(16388);
                        break;
                    case 23:
                        x96 x96Var6 = new x96();
                        eVar2.presentFragment(x96Var6);
                        x96Var6.h0(28700);
                        x96Var6.g0(8200);
                        break;
                    case 24:
                        x96 x96Var7 = new x96();
                        eVar2.presentFragment(x96Var7);
                        x96Var7.h0(28700);
                        x96Var7.g0(4112);
                        break;
                    case 25:
                        x96 x96Var8 = new x96();
                        eVar2.presentFragment(x96Var8);
                        x96Var8.g0(360928);
                        break;
                    case 26:
                        x96 x96Var9 = new x96();
                        eVar2.presentFragment(x96Var9);
                        x96Var9.h0(360928);
                        x96Var9.g0(32);
                        break;
                    case 27:
                        x96 x96Var10 = new x96();
                        eVar2.presentFragment(x96Var10);
                        x96Var10.h0(360928);
                        x96Var10.g0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new tt(1));
                        break;
                    default:
                        x96 x96Var11 = new x96();
                        eVar2.presentFragment(x96Var11);
                        x96Var11.h0(360928);
                        x96Var11.g0(128);
                        break;
                }
            }
        });
        final byte b81 = 9;
        zt8 zt8Var125 = new zt8(606, md6.L0(2131748670), "largeEmojiRow", md6.L0(2131744240), R.drawable.msg2_sticker, new Runnable() { // from class: vt8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b81;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        x96 x96Var = new x96();
                        eVar2.presentFragment(x96Var);
                        x96Var.h0(360928);
                        x96Var.g0(256);
                        break;
                    case 1:
                        x96 x96Var2 = new x96();
                        eVar2.presentFragment(x96Var2);
                        x96Var2.h0(360928);
                        x96Var2.g0(32768);
                        break;
                    case 2:
                        x96 x96Var3 = new x96();
                        eVar2.presentFragment(x96Var3);
                        x96Var3.g0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        x96 x96Var4 = new x96();
                        eVar2.presentFragment(x96Var4);
                        x96Var4.g0(1024);
                        break;
                    case 5:
                        x96 x96Var5 = new x96();
                        eVar2.presentFragment(x96Var5);
                        x96Var5.g0(2048);
                        break;
                    case 6:
                        x96 x96Var6 = new x96();
                        eVar2.presentFragment(x96Var6);
                        while (true) {
                            ArrayList arrayList = x96Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((r96) arrayList.get(i)).f) {
                                x96Var6.b.k1(new ri(x96Var6, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        yte yteVar = new yte();
                        yteVar.n = (byte) 4;
                        yteVar.j0();
                        eVar2.presentFragment(yteVar);
                        break;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 11:
                        eVar2.showDialog(sk.R(eVar2, null));
                        break;
                    case 12:
                        i4h.u(eVar2.getParentActivity(), md6.M0(2131743591, null));
                        break;
                    case 13:
                        i4h.u(eVar2.getParentActivity(), md6.M0(2131746314, null));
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
                        x96 x96Var7 = new x96();
                        eVar2.presentFragment(x96Var7);
                        x96Var7.h0(3);
                        x96Var7.g0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        up8 up8Var = new up8();
                        up8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(up8Var);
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
        zt8Var125.h = "tg://settings/appearance/stickers-and-emoji/emoji/large";
        final byte b82 = 19;
        zt8 zt8Var126 = new zt8(607, md6.L0(2131748328), null, md6.L0(2131746599), md6.L0(2131748486), R.drawable.msg2_battery, new Runnable() { // from class: vt8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b82;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        x96 x96Var = new x96();
                        eVar2.presentFragment(x96Var);
                        x96Var.h0(360928);
                        x96Var.g0(256);
                        break;
                    case 1:
                        x96 x96Var2 = new x96();
                        eVar2.presentFragment(x96Var2);
                        x96Var2.h0(360928);
                        x96Var2.g0(32768);
                        break;
                    case 2:
                        x96 x96Var3 = new x96();
                        eVar2.presentFragment(x96Var3);
                        x96Var3.g0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        x96 x96Var4 = new x96();
                        eVar2.presentFragment(x96Var4);
                        x96Var4.g0(1024);
                        break;
                    case 5:
                        x96 x96Var5 = new x96();
                        eVar2.presentFragment(x96Var5);
                        x96Var5.g0(2048);
                        break;
                    case 6:
                        x96 x96Var6 = new x96();
                        eVar2.presentFragment(x96Var6);
                        while (true) {
                            ArrayList arrayList = x96Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((r96) arrayList.get(i)).f) {
                                x96Var6.b.k1(new ri(x96Var6, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        yte yteVar = new yte();
                        yteVar.n = (byte) 4;
                        yteVar.j0();
                        eVar2.presentFragment(yteVar);
                        break;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 11:
                        eVar2.showDialog(sk.R(eVar2, null));
                        break;
                    case 12:
                        i4h.u(eVar2.getParentActivity(), md6.M0(2131743591, null));
                        break;
                    case 13:
                        i4h.u(eVar2.getParentActivity(), md6.M0(2131746314, null));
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
                        x96 x96Var7 = new x96();
                        eVar2.presentFragment(x96Var7);
                        x96Var7.h0(3);
                        x96Var7.g0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        up8 up8Var = new up8();
                        up8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(up8Var);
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
        zt8 zt8Var127 = new zt8(608, md6.L0(2131751119), null, md6.L0(2131744240), R.drawable.input_smile, new Runnable() { // from class: xt8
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
                        eVar2.presentFragment(new b81());
                        return;
                    case 20:
                        eVar2.presentFragment(new b81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new b81());
                        return;
                    case 23:
                        eVar2.presentFragment(new b81());
                        return;
                    case 24:
                        eVar2.presentFragment(new i83());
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
                    } else if (yhf.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new pj6(i));
                }
            }
        });
        zt8Var127.h = "tg://settings/appearance/stickers-and-emoji/emoji";
        final byte b84 = 10;
        zt8 zt8Var128 = new zt8(609, md6.L0(2131743767), "suggestAnimatedEmojiRow", md6.L0(2131744240), md6.L0(2131751119), R.drawable.input_smile, new Runnable() { // from class: xt8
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
                        eVar2.presentFragment(new b81());
                        return;
                    case 20:
                        eVar2.presentFragment(new b81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new b81());
                        return;
                    case 23:
                        eVar2.presentFragment(new b81());
                        return;
                    case 24:
                        eVar2.presentFragment(new i83());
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
                    } else if (yhf.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new pj6(i));
                }
            }
        });
        zt8Var128.h = "tg://settings/appearance/stickers-and-emoji/emoji/suggest";
        final byte b85 = 21;
        zt8 zt8Var129 = new zt8(610, md6.L0(2131750758), "featuredStickersHeaderRow", md6.L0(2131744240), md6.L0(2131751119), R.drawable.input_smile, new Runnable() { // from class: xt8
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
                        eVar2.presentFragment(new b81());
                        return;
                    case 20:
                        eVar2.presentFragment(new b81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new b81());
                        return;
                    case 23:
                        eVar2.presentFragment(new b81());
                        return;
                    case 24:
                        eVar2.presentFragment(new i83());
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
                    } else if (yhf.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new pj6(i));
                }
            }
        });
        zt8 zt8Var130 = new zt8(611, md6.L0(2131751273), null, md6.L0(2131744240), R.drawable.msg2_sticker, new yt8(eVar, (byte) 2));
        zt8Var130.h = "tg://settings/appearance/stickers-and-emoji/emoji/quick-reaction";
        zt8 zt8Var131 = new zt8(700, md6.L0(2131750614), null, R.drawable.msg2_folder, new qh0(eVar, (byte) 17));
        zt8Var131.h = "tg://settings/folders";
        final byte b86 = 9;
        zt8 zt8Var132 = new zt8(701, md6.L0(2131751639), "createFilterRow", md6.L0(2131750614), R.drawable.msg2_folder, new Runnable() { // from class: tt8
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
                        dja.r(0, eVar2);
                        break;
                    case 3:
                        dja.r(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new ena());
                        break;
                    case 15:
                        eVar2.presentFragment(new ena());
                        break;
                    case 16:
                        eVar2.presentFragment(new ena());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        ena enaVar = new ena();
                        enaVar.w = (byte) 6;
                        enaVar.n0();
                        eVar2.presentFragment(enaVar);
                        break;
                    case 19:
                        ena enaVar2 = new ena();
                        enaVar2.w = (byte) 2;
                        enaVar2.n0();
                        eVar2.presentFragment(enaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        ena enaVar3 = new ena();
                        enaVar3.w = (byte) 1;
                        enaVar3.n0();
                        eVar2.presentFragment(enaVar3);
                        break;
                    case 22:
                        ena enaVar4 = new ena();
                        enaVar4.w = (byte) 4;
                        enaVar4.n0();
                        eVar2.presentFragment(enaVar4);
                        break;
                    case 23:
                        ena enaVar5 = new ena();
                        enaVar5.w = (byte) 3;
                        enaVar5.n0();
                        eVar2.presentFragment(enaVar5);
                        break;
                    case 24:
                        ena enaVar6 = new ena();
                        enaVar6.w = (byte) 10;
                        enaVar6.n0();
                        eVar2.presentFragment(enaVar6);
                        break;
                    case 25:
                        ena enaVar7 = new ena();
                        enaVar7.w = (byte) 11;
                        enaVar7.n0();
                        eVar2.presentFragment(enaVar7);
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
        zt8Var132.h = "tg://settings/folders/create";
        if (F(currentAccount, -1)) {
            zt8Var5 = zt8Var132;
            zt8Var6 = zt8Var123;
            zt8Var7 = zt8Var125;
            final byte b87 = 20;
            zt8Var8 = zt8Var127;
            zt8Var9 = new zt8(800, md6.L0(2131743582), R.drawable.msg_settings_premium, new Runnable() { // from class: tt8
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
                            dja.r(0, eVar2);
                            break;
                        case 3:
                            dja.r(1, eVar2);
                            break;
                        case 5:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 9:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 14:
                            eVar2.presentFragment(new ena());
                            break;
                        case 15:
                            eVar2.presentFragment(new ena());
                            break;
                        case 16:
                            eVar2.presentFragment(new ena());
                            break;
                        case 17:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 18:
                            ena enaVar = new ena();
                            enaVar.w = (byte) 6;
                            enaVar.n0();
                            eVar2.presentFragment(enaVar);
                            break;
                        case 19:
                            ena enaVar2 = new ena();
                            enaVar2.w = (byte) 2;
                            enaVar2.n0();
                            eVar2.presentFragment(enaVar2);
                            break;
                        case 20:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            break;
                        case 21:
                            ena enaVar3 = new ena();
                            enaVar3.w = (byte) 1;
                            enaVar3.n0();
                            eVar2.presentFragment(enaVar3);
                            break;
                        case 22:
                            ena enaVar4 = new ena();
                            enaVar4.w = (byte) 4;
                            enaVar4.n0();
                            eVar2.presentFragment(enaVar4);
                            break;
                        case 23:
                            ena enaVar5 = new ena();
                            enaVar5.w = (byte) 3;
                            enaVar5.n0();
                            eVar2.presentFragment(enaVar5);
                            break;
                        case 24:
                            ena enaVar6 = new ena();
                            enaVar6.w = (byte) 10;
                            enaVar6.n0();
                            eVar2.presentFragment(enaVar6);
                            break;
                        case 25:
                            ena enaVar7 = new ena();
                            enaVar7.w = (byte) 11;
                            enaVar7.n0();
                            eVar2.presentFragment(enaVar7);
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
            zt8Var5 = zt8Var132;
            zt8Var6 = zt8Var123;
            zt8Var7 = zt8Var125;
            zt8Var8 = zt8Var127;
            zt8Var9 = null;
        }
        final byte b88 = 0;
        zt8 zt8Var133 = F(currentAccount, 0) ? new zt8(801, md6.L0(2131746531), md6.L0(2131743582), R.drawable.msg_settings_premium, new Runnable() { // from class: ut8
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b88;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        gn8 gn8Var = new gn8(eVar2, 0, false);
                        gn8Var.B0();
                        eVar2.showDialog(gn8Var);
                        break;
                    case 1:
                        gn8 gn8Var2 = new gn8(eVar2, 11, false);
                        gn8Var2.B0();
                        eVar2.showDialog(gn8Var2);
                        break;
                    case 2:
                        gn8 gn8Var3 = new gn8(eVar2, 1, false);
                        gn8Var3.B0();
                        eVar2.showDialog(gn8Var3);
                        break;
                    case 3:
                        gn8 gn8Var4 = new gn8(eVar2, 2, false);
                        gn8Var4.B0();
                        eVar2.showDialog(gn8Var4);
                        break;
                    case 4:
                        gn8 gn8Var5 = new gn8(eVar2, 8, false);
                        gn8Var5.B0();
                        eVar2.showDialog(gn8Var5);
                        break;
                    case 5:
                        gn8 gn8Var6 = new gn8(eVar2, 3, false);
                        gn8Var6.B0();
                        eVar2.showDialog(gn8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        gn8 gn8Var7 = new gn8(eVar2, 4, false);
                        gn8Var7.B0();
                        eVar2.showDialog(gn8Var7);
                        break;
                    case 8:
                        gn8 gn8Var8 = new gn8(eVar2, 5, false);
                        gn8Var8.B0();
                        eVar2.showDialog(gn8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        gn8 gn8Var9 = new gn8(eVar2, 9, false);
                        gn8Var9.B0();
                        eVar2.showDialog(gn8Var9);
                        break;
                    case 11:
                        gn8 gn8Var10 = new gn8(eVar2, 6, false);
                        gn8Var10.B0();
                        eVar2.showDialog(gn8Var10);
                        break;
                    case 12:
                        gn8 gn8Var11 = new gn8(eVar2, 7, false);
                        gn8Var11.B0();
                        eVar2.showDialog(gn8Var11);
                        break;
                    case 13:
                        gn8 gn8Var12 = new gn8(eVar2, 10, false);
                        gn8Var12.B0();
                        eVar2.showDialog(gn8Var12);
                        break;
                    case 14:
                        gn8 gn8Var13 = new gn8(eVar2, 12, false);
                        gn8Var13.B0();
                        eVar2.showDialog(gn8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new x96());
                        break;
                    case 16:
                        x96 x96Var = new x96();
                        eVar2.presentFragment(x96Var);
                        x96Var.g0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new tt(0));
                        break;
                    case 18:
                        x96 x96Var2 = new x96();
                        eVar2.presentFragment(x96Var2);
                        x96Var2.h0(3);
                        x96Var2.g0(1);
                        break;
                    case 19:
                        x96 x96Var3 = new x96();
                        eVar2.presentFragment(x96Var3);
                        x96Var3.h0(3);
                        x96Var3.g0(2);
                        break;
                    case 20:
                        x96 x96Var4 = new x96();
                        eVar2.presentFragment(x96Var4);
                        x96Var4.g0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        x96 x96Var5 = new x96();
                        eVar2.presentFragment(x96Var5);
                        x96Var5.h0(28700);
                        x96Var5.g0(16388);
                        break;
                    case 23:
                        x96 x96Var6 = new x96();
                        eVar2.presentFragment(x96Var6);
                        x96Var6.h0(28700);
                        x96Var6.g0(8200);
                        break;
                    case 24:
                        x96 x96Var7 = new x96();
                        eVar2.presentFragment(x96Var7);
                        x96Var7.h0(28700);
                        x96Var7.g0(4112);
                        break;
                    case 25:
                        x96 x96Var8 = new x96();
                        eVar2.presentFragment(x96Var8);
                        x96Var8.g0(360928);
                        break;
                    case 26:
                        x96 x96Var9 = new x96();
                        eVar2.presentFragment(x96Var9);
                        x96Var9.h0(360928);
                        x96Var9.g0(32);
                        break;
                    case 27:
                        x96 x96Var10 = new x96();
                        eVar2.presentFragment(x96Var10);
                        x96Var10.h0(360928);
                        x96Var10.g0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new tt(1));
                        break;
                    default:
                        x96 x96Var11 = new x96();
                        eVar2.presentFragment(x96Var11);
                        x96Var11.h0(360928);
                        x96Var11.g0(128);
                        break;
                }
            }
        }) : null;
        if (F(currentAccount, 11)) {
            b = 1;
            zt8Var10 = new zt8(802, md6.L0(2131746540), md6.L0(2131743582), R.drawable.msg_settings_premium, new Runnable() { // from class: ut8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b122 = b;
                    e eVar2 = eVar;
                    switch (b122) {
                        case 0:
                            gn8 gn8Var = new gn8(eVar2, 0, false);
                            gn8Var.B0();
                            eVar2.showDialog(gn8Var);
                            break;
                        case 1:
                            gn8 gn8Var2 = new gn8(eVar2, 11, false);
                            gn8Var2.B0();
                            eVar2.showDialog(gn8Var2);
                            break;
                        case 2:
                            gn8 gn8Var3 = new gn8(eVar2, 1, false);
                            gn8Var3.B0();
                            eVar2.showDialog(gn8Var3);
                            break;
                        case 3:
                            gn8 gn8Var4 = new gn8(eVar2, 2, false);
                            gn8Var4.B0();
                            eVar2.showDialog(gn8Var4);
                            break;
                        case 4:
                            gn8 gn8Var5 = new gn8(eVar2, 8, false);
                            gn8Var5.B0();
                            eVar2.showDialog(gn8Var5);
                            break;
                        case 5:
                            gn8 gn8Var6 = new gn8(eVar2, 3, false);
                            gn8Var6.B0();
                            eVar2.showDialog(gn8Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            gn8 gn8Var7 = new gn8(eVar2, 4, false);
                            gn8Var7.B0();
                            eVar2.showDialog(gn8Var7);
                            break;
                        case 8:
                            gn8 gn8Var8 = new gn8(eVar2, 5, false);
                            gn8Var8.B0();
                            eVar2.showDialog(gn8Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            gn8 gn8Var9 = new gn8(eVar2, 9, false);
                            gn8Var9.B0();
                            eVar2.showDialog(gn8Var9);
                            break;
                        case 11:
                            gn8 gn8Var10 = new gn8(eVar2, 6, false);
                            gn8Var10.B0();
                            eVar2.showDialog(gn8Var10);
                            break;
                        case 12:
                            gn8 gn8Var11 = new gn8(eVar2, 7, false);
                            gn8Var11.B0();
                            eVar2.showDialog(gn8Var11);
                            break;
                        case 13:
                            gn8 gn8Var12 = new gn8(eVar2, 10, false);
                            gn8Var12.B0();
                            eVar2.showDialog(gn8Var12);
                            break;
                        case 14:
                            gn8 gn8Var13 = new gn8(eVar2, 12, false);
                            gn8Var13.B0();
                            eVar2.showDialog(gn8Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new x96());
                            break;
                        case 16:
                            x96 x96Var = new x96();
                            eVar2.presentFragment(x96Var);
                            x96Var.g0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new tt(0));
                            break;
                        case 18:
                            x96 x96Var2 = new x96();
                            eVar2.presentFragment(x96Var2);
                            x96Var2.h0(3);
                            x96Var2.g0(1);
                            break;
                        case 19:
                            x96 x96Var3 = new x96();
                            eVar2.presentFragment(x96Var3);
                            x96Var3.h0(3);
                            x96Var3.g0(2);
                            break;
                        case 20:
                            x96 x96Var4 = new x96();
                            eVar2.presentFragment(x96Var4);
                            x96Var4.g0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            x96 x96Var5 = new x96();
                            eVar2.presentFragment(x96Var5);
                            x96Var5.h0(28700);
                            x96Var5.g0(16388);
                            break;
                        case 23:
                            x96 x96Var6 = new x96();
                            eVar2.presentFragment(x96Var6);
                            x96Var6.h0(28700);
                            x96Var6.g0(8200);
                            break;
                        case 24:
                            x96 x96Var7 = new x96();
                            eVar2.presentFragment(x96Var7);
                            x96Var7.h0(28700);
                            x96Var7.g0(4112);
                            break;
                        case 25:
                            x96 x96Var8 = new x96();
                            eVar2.presentFragment(x96Var8);
                            x96Var8.g0(360928);
                            break;
                        case 26:
                            x96 x96Var9 = new x96();
                            eVar2.presentFragment(x96Var9);
                            x96Var9.h0(360928);
                            x96Var9.g0(32);
                            break;
                        case 27:
                            x96 x96Var10 = new x96();
                            eVar2.presentFragment(x96Var10);
                            x96Var10.h0(360928);
                            x96Var10.g0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new tt(1));
                            break;
                        default:
                            x96 x96Var11 = new x96();
                            eVar2.presentFragment(x96Var11);
                            x96Var11.h0(360928);
                            x96Var11.g0(128);
                            break;
                    }
                }
            });
        } else {
            b = 1;
            zt8Var10 = null;
        }
        if (F(currentAccount, b)) {
            b2 = 2;
            zt8Var11 = new zt8(803, md6.L0(2131746497), md6.L0(2131743582), R.drawable.msg_settings_premium, new Runnable() { // from class: ut8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b122 = b2;
                    e eVar2 = eVar;
                    switch (b122) {
                        case 0:
                            gn8 gn8Var = new gn8(eVar2, 0, false);
                            gn8Var.B0();
                            eVar2.showDialog(gn8Var);
                            break;
                        case 1:
                            gn8 gn8Var2 = new gn8(eVar2, 11, false);
                            gn8Var2.B0();
                            eVar2.showDialog(gn8Var2);
                            break;
                        case 2:
                            gn8 gn8Var3 = new gn8(eVar2, 1, false);
                            gn8Var3.B0();
                            eVar2.showDialog(gn8Var3);
                            break;
                        case 3:
                            gn8 gn8Var4 = new gn8(eVar2, 2, false);
                            gn8Var4.B0();
                            eVar2.showDialog(gn8Var4);
                            break;
                        case 4:
                            gn8 gn8Var5 = new gn8(eVar2, 8, false);
                            gn8Var5.B0();
                            eVar2.showDialog(gn8Var5);
                            break;
                        case 5:
                            gn8 gn8Var6 = new gn8(eVar2, 3, false);
                            gn8Var6.B0();
                            eVar2.showDialog(gn8Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            gn8 gn8Var7 = new gn8(eVar2, 4, false);
                            gn8Var7.B0();
                            eVar2.showDialog(gn8Var7);
                            break;
                        case 8:
                            gn8 gn8Var8 = new gn8(eVar2, 5, false);
                            gn8Var8.B0();
                            eVar2.showDialog(gn8Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            gn8 gn8Var9 = new gn8(eVar2, 9, false);
                            gn8Var9.B0();
                            eVar2.showDialog(gn8Var9);
                            break;
                        case 11:
                            gn8 gn8Var10 = new gn8(eVar2, 6, false);
                            gn8Var10.B0();
                            eVar2.showDialog(gn8Var10);
                            break;
                        case 12:
                            gn8 gn8Var11 = new gn8(eVar2, 7, false);
                            gn8Var11.B0();
                            eVar2.showDialog(gn8Var11);
                            break;
                        case 13:
                            gn8 gn8Var12 = new gn8(eVar2, 10, false);
                            gn8Var12.B0();
                            eVar2.showDialog(gn8Var12);
                            break;
                        case 14:
                            gn8 gn8Var13 = new gn8(eVar2, 12, false);
                            gn8Var13.B0();
                            eVar2.showDialog(gn8Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new x96());
                            break;
                        case 16:
                            x96 x96Var = new x96();
                            eVar2.presentFragment(x96Var);
                            x96Var.g0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new tt(0));
                            break;
                        case 18:
                            x96 x96Var2 = new x96();
                            eVar2.presentFragment(x96Var2);
                            x96Var2.h0(3);
                            x96Var2.g0(1);
                            break;
                        case 19:
                            x96 x96Var3 = new x96();
                            eVar2.presentFragment(x96Var3);
                            x96Var3.h0(3);
                            x96Var3.g0(2);
                            break;
                        case 20:
                            x96 x96Var4 = new x96();
                            eVar2.presentFragment(x96Var4);
                            x96Var4.g0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            x96 x96Var5 = new x96();
                            eVar2.presentFragment(x96Var5);
                            x96Var5.h0(28700);
                            x96Var5.g0(16388);
                            break;
                        case 23:
                            x96 x96Var6 = new x96();
                            eVar2.presentFragment(x96Var6);
                            x96Var6.h0(28700);
                            x96Var6.g0(8200);
                            break;
                        case 24:
                            x96 x96Var7 = new x96();
                            eVar2.presentFragment(x96Var7);
                            x96Var7.h0(28700);
                            x96Var7.g0(4112);
                            break;
                        case 25:
                            x96 x96Var8 = new x96();
                            eVar2.presentFragment(x96Var8);
                            x96Var8.g0(360928);
                            break;
                        case 26:
                            x96 x96Var9 = new x96();
                            eVar2.presentFragment(x96Var9);
                            x96Var9.h0(360928);
                            x96Var9.g0(32);
                            break;
                        case 27:
                            x96 x96Var10 = new x96();
                            eVar2.presentFragment(x96Var10);
                            x96Var10.h0(360928);
                            x96Var10.g0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new tt(1));
                            break;
                        default:
                            x96 x96Var11 = new x96();
                            eVar2.presentFragment(x96Var11);
                            x96Var11.h0(360928);
                            x96Var11.g0(128);
                            break;
                    }
                }
            });
        } else {
            b2 = 2;
            zt8Var11 = null;
        }
        if (F(currentAccount, b2)) {
            final byte b89 = 3;
            zt8Var12 = new zt8(804, md6.L0(2131746545), md6.L0(2131743582), R.drawable.msg_settings_premium, new Runnable() { // from class: ut8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b122 = b89;
                    e eVar2 = eVar;
                    switch (b122) {
                        case 0:
                            gn8 gn8Var = new gn8(eVar2, 0, false);
                            gn8Var.B0();
                            eVar2.showDialog(gn8Var);
                            break;
                        case 1:
                            gn8 gn8Var2 = new gn8(eVar2, 11, false);
                            gn8Var2.B0();
                            eVar2.showDialog(gn8Var2);
                            break;
                        case 2:
                            gn8 gn8Var3 = new gn8(eVar2, 1, false);
                            gn8Var3.B0();
                            eVar2.showDialog(gn8Var3);
                            break;
                        case 3:
                            gn8 gn8Var4 = new gn8(eVar2, 2, false);
                            gn8Var4.B0();
                            eVar2.showDialog(gn8Var4);
                            break;
                        case 4:
                            gn8 gn8Var5 = new gn8(eVar2, 8, false);
                            gn8Var5.B0();
                            eVar2.showDialog(gn8Var5);
                            break;
                        case 5:
                            gn8 gn8Var6 = new gn8(eVar2, 3, false);
                            gn8Var6.B0();
                            eVar2.showDialog(gn8Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            gn8 gn8Var7 = new gn8(eVar2, 4, false);
                            gn8Var7.B0();
                            eVar2.showDialog(gn8Var7);
                            break;
                        case 8:
                            gn8 gn8Var8 = new gn8(eVar2, 5, false);
                            gn8Var8.B0();
                            eVar2.showDialog(gn8Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            gn8 gn8Var9 = new gn8(eVar2, 9, false);
                            gn8Var9.B0();
                            eVar2.showDialog(gn8Var9);
                            break;
                        case 11:
                            gn8 gn8Var10 = new gn8(eVar2, 6, false);
                            gn8Var10.B0();
                            eVar2.showDialog(gn8Var10);
                            break;
                        case 12:
                            gn8 gn8Var11 = new gn8(eVar2, 7, false);
                            gn8Var11.B0();
                            eVar2.showDialog(gn8Var11);
                            break;
                        case 13:
                            gn8 gn8Var12 = new gn8(eVar2, 10, false);
                            gn8Var12.B0();
                            eVar2.showDialog(gn8Var12);
                            break;
                        case 14:
                            gn8 gn8Var13 = new gn8(eVar2, 12, false);
                            gn8Var13.B0();
                            eVar2.showDialog(gn8Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new x96());
                            break;
                        case 16:
                            x96 x96Var = new x96();
                            eVar2.presentFragment(x96Var);
                            x96Var.g0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new tt(0));
                            break;
                        case 18:
                            x96 x96Var2 = new x96();
                            eVar2.presentFragment(x96Var2);
                            x96Var2.h0(3);
                            x96Var2.g0(1);
                            break;
                        case 19:
                            x96 x96Var3 = new x96();
                            eVar2.presentFragment(x96Var3);
                            x96Var3.h0(3);
                            x96Var3.g0(2);
                            break;
                        case 20:
                            x96 x96Var4 = new x96();
                            eVar2.presentFragment(x96Var4);
                            x96Var4.g0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            x96 x96Var5 = new x96();
                            eVar2.presentFragment(x96Var5);
                            x96Var5.h0(28700);
                            x96Var5.g0(16388);
                            break;
                        case 23:
                            x96 x96Var6 = new x96();
                            eVar2.presentFragment(x96Var6);
                            x96Var6.h0(28700);
                            x96Var6.g0(8200);
                            break;
                        case 24:
                            x96 x96Var7 = new x96();
                            eVar2.presentFragment(x96Var7);
                            x96Var7.h0(28700);
                            x96Var7.g0(4112);
                            break;
                        case 25:
                            x96 x96Var8 = new x96();
                            eVar2.presentFragment(x96Var8);
                            x96Var8.g0(360928);
                            break;
                        case 26:
                            x96 x96Var9 = new x96();
                            eVar2.presentFragment(x96Var9);
                            x96Var9.h0(360928);
                            x96Var9.g0(32);
                            break;
                        case 27:
                            x96 x96Var10 = new x96();
                            eVar2.presentFragment(x96Var10);
                            x96Var10.h0(360928);
                            x96Var10.g0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new tt(1));
                            break;
                        default:
                            x96 x96Var11 = new x96();
                            eVar2.presentFragment(x96Var11);
                            x96Var11.h0(360928);
                            x96Var11.g0(128);
                            break;
                    }
                }
            });
        } else {
            zt8Var12 = null;
        }
        if (F(currentAccount, 8)) {
            final byte b90 = 4;
            zt8Var13 = new zt8(805, md6.L0(2131746495), md6.L0(2131743582), R.drawable.msg_settings_premium, new Runnable() { // from class: ut8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b122 = b90;
                    e eVar2 = eVar;
                    switch (b122) {
                        case 0:
                            gn8 gn8Var = new gn8(eVar2, 0, false);
                            gn8Var.B0();
                            eVar2.showDialog(gn8Var);
                            break;
                        case 1:
                            gn8 gn8Var2 = new gn8(eVar2, 11, false);
                            gn8Var2.B0();
                            eVar2.showDialog(gn8Var2);
                            break;
                        case 2:
                            gn8 gn8Var3 = new gn8(eVar2, 1, false);
                            gn8Var3.B0();
                            eVar2.showDialog(gn8Var3);
                            break;
                        case 3:
                            gn8 gn8Var4 = new gn8(eVar2, 2, false);
                            gn8Var4.B0();
                            eVar2.showDialog(gn8Var4);
                            break;
                        case 4:
                            gn8 gn8Var5 = new gn8(eVar2, 8, false);
                            gn8Var5.B0();
                            eVar2.showDialog(gn8Var5);
                            break;
                        case 5:
                            gn8 gn8Var6 = new gn8(eVar2, 3, false);
                            gn8Var6.B0();
                            eVar2.showDialog(gn8Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            gn8 gn8Var7 = new gn8(eVar2, 4, false);
                            gn8Var7.B0();
                            eVar2.showDialog(gn8Var7);
                            break;
                        case 8:
                            gn8 gn8Var8 = new gn8(eVar2, 5, false);
                            gn8Var8.B0();
                            eVar2.showDialog(gn8Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            gn8 gn8Var9 = new gn8(eVar2, 9, false);
                            gn8Var9.B0();
                            eVar2.showDialog(gn8Var9);
                            break;
                        case 11:
                            gn8 gn8Var10 = new gn8(eVar2, 6, false);
                            gn8Var10.B0();
                            eVar2.showDialog(gn8Var10);
                            break;
                        case 12:
                            gn8 gn8Var11 = new gn8(eVar2, 7, false);
                            gn8Var11.B0();
                            eVar2.showDialog(gn8Var11);
                            break;
                        case 13:
                            gn8 gn8Var12 = new gn8(eVar2, 10, false);
                            gn8Var12.B0();
                            eVar2.showDialog(gn8Var12);
                            break;
                        case 14:
                            gn8 gn8Var13 = new gn8(eVar2, 12, false);
                            gn8Var13.B0();
                            eVar2.showDialog(gn8Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new x96());
                            break;
                        case 16:
                            x96 x96Var = new x96();
                            eVar2.presentFragment(x96Var);
                            x96Var.g0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new tt(0));
                            break;
                        case 18:
                            x96 x96Var2 = new x96();
                            eVar2.presentFragment(x96Var2);
                            x96Var2.h0(3);
                            x96Var2.g0(1);
                            break;
                        case 19:
                            x96 x96Var3 = new x96();
                            eVar2.presentFragment(x96Var3);
                            x96Var3.h0(3);
                            x96Var3.g0(2);
                            break;
                        case 20:
                            x96 x96Var4 = new x96();
                            eVar2.presentFragment(x96Var4);
                            x96Var4.g0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            x96 x96Var5 = new x96();
                            eVar2.presentFragment(x96Var5);
                            x96Var5.h0(28700);
                            x96Var5.g0(16388);
                            break;
                        case 23:
                            x96 x96Var6 = new x96();
                            eVar2.presentFragment(x96Var6);
                            x96Var6.h0(28700);
                            x96Var6.g0(8200);
                            break;
                        case 24:
                            x96 x96Var7 = new x96();
                            eVar2.presentFragment(x96Var7);
                            x96Var7.h0(28700);
                            x96Var7.g0(4112);
                            break;
                        case 25:
                            x96 x96Var8 = new x96();
                            eVar2.presentFragment(x96Var8);
                            x96Var8.g0(360928);
                            break;
                        case 26:
                            x96 x96Var9 = new x96();
                            eVar2.presentFragment(x96Var9);
                            x96Var9.h0(360928);
                            x96Var9.g0(32);
                            break;
                        case 27:
                            x96 x96Var10 = new x96();
                            eVar2.presentFragment(x96Var10);
                            x96Var10.h0(360928);
                            x96Var10.g0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new tt(1));
                            break;
                        default:
                            x96 x96Var11 = new x96();
                            eVar2.presentFragment(x96Var11);
                            x96Var11.h0(360928);
                            x96Var11.g0(128);
                            break;
                    }
                }
            });
        } else {
            zt8Var13 = null;
        }
        if (F(currentAccount, 3)) {
            final byte b91 = 5;
            zt8Var14 = new zt8(806, md6.L0(2131746525), md6.L0(2131743582), R.drawable.msg_settings_premium, new Runnable() { // from class: ut8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b122 = b91;
                    e eVar2 = eVar;
                    switch (b122) {
                        case 0:
                            gn8 gn8Var = new gn8(eVar2, 0, false);
                            gn8Var.B0();
                            eVar2.showDialog(gn8Var);
                            break;
                        case 1:
                            gn8 gn8Var2 = new gn8(eVar2, 11, false);
                            gn8Var2.B0();
                            eVar2.showDialog(gn8Var2);
                            break;
                        case 2:
                            gn8 gn8Var3 = new gn8(eVar2, 1, false);
                            gn8Var3.B0();
                            eVar2.showDialog(gn8Var3);
                            break;
                        case 3:
                            gn8 gn8Var4 = new gn8(eVar2, 2, false);
                            gn8Var4.B0();
                            eVar2.showDialog(gn8Var4);
                            break;
                        case 4:
                            gn8 gn8Var5 = new gn8(eVar2, 8, false);
                            gn8Var5.B0();
                            eVar2.showDialog(gn8Var5);
                            break;
                        case 5:
                            gn8 gn8Var6 = new gn8(eVar2, 3, false);
                            gn8Var6.B0();
                            eVar2.showDialog(gn8Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            gn8 gn8Var7 = new gn8(eVar2, 4, false);
                            gn8Var7.B0();
                            eVar2.showDialog(gn8Var7);
                            break;
                        case 8:
                            gn8 gn8Var8 = new gn8(eVar2, 5, false);
                            gn8Var8.B0();
                            eVar2.showDialog(gn8Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            gn8 gn8Var9 = new gn8(eVar2, 9, false);
                            gn8Var9.B0();
                            eVar2.showDialog(gn8Var9);
                            break;
                        case 11:
                            gn8 gn8Var10 = new gn8(eVar2, 6, false);
                            gn8Var10.B0();
                            eVar2.showDialog(gn8Var10);
                            break;
                        case 12:
                            gn8 gn8Var11 = new gn8(eVar2, 7, false);
                            gn8Var11.B0();
                            eVar2.showDialog(gn8Var11);
                            break;
                        case 13:
                            gn8 gn8Var12 = new gn8(eVar2, 10, false);
                            gn8Var12.B0();
                            eVar2.showDialog(gn8Var12);
                            break;
                        case 14:
                            gn8 gn8Var13 = new gn8(eVar2, 12, false);
                            gn8Var13.B0();
                            eVar2.showDialog(gn8Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new x96());
                            break;
                        case 16:
                            x96 x96Var = new x96();
                            eVar2.presentFragment(x96Var);
                            x96Var.g0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new tt(0));
                            break;
                        case 18:
                            x96 x96Var2 = new x96();
                            eVar2.presentFragment(x96Var2);
                            x96Var2.h0(3);
                            x96Var2.g0(1);
                            break;
                        case 19:
                            x96 x96Var3 = new x96();
                            eVar2.presentFragment(x96Var3);
                            x96Var3.h0(3);
                            x96Var3.g0(2);
                            break;
                        case 20:
                            x96 x96Var4 = new x96();
                            eVar2.presentFragment(x96Var4);
                            x96Var4.g0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            x96 x96Var5 = new x96();
                            eVar2.presentFragment(x96Var5);
                            x96Var5.h0(28700);
                            x96Var5.g0(16388);
                            break;
                        case 23:
                            x96 x96Var6 = new x96();
                            eVar2.presentFragment(x96Var6);
                            x96Var6.h0(28700);
                            x96Var6.g0(8200);
                            break;
                        case 24:
                            x96 x96Var7 = new x96();
                            eVar2.presentFragment(x96Var7);
                            x96Var7.h0(28700);
                            x96Var7.g0(4112);
                            break;
                        case 25:
                            x96 x96Var8 = new x96();
                            eVar2.presentFragment(x96Var8);
                            x96Var8.g0(360928);
                            break;
                        case 26:
                            x96 x96Var9 = new x96();
                            eVar2.presentFragment(x96Var9);
                            x96Var9.h0(360928);
                            x96Var9.g0(32);
                            break;
                        case 27:
                            x96 x96Var10 = new x96();
                            eVar2.presentFragment(x96Var10);
                            x96Var10.h0(360928);
                            x96Var10.g0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new tt(1));
                            break;
                        default:
                            x96 x96Var11 = new x96();
                            eVar2.presentFragment(x96Var11);
                            x96Var11.h0(360928);
                            x96Var11.g0(128);
                            break;
                    }
                }
            });
        } else {
            zt8Var14 = null;
        }
        if (F(currentAccount, 4)) {
            final byte b92 = 7;
            zt8Var15 = new zt8(807, md6.L0(2131746516), md6.L0(2131743582), R.drawable.msg_settings_premium, new Runnable() { // from class: ut8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b122 = b92;
                    e eVar2 = eVar;
                    switch (b122) {
                        case 0:
                            gn8 gn8Var = new gn8(eVar2, 0, false);
                            gn8Var.B0();
                            eVar2.showDialog(gn8Var);
                            break;
                        case 1:
                            gn8 gn8Var2 = new gn8(eVar2, 11, false);
                            gn8Var2.B0();
                            eVar2.showDialog(gn8Var2);
                            break;
                        case 2:
                            gn8 gn8Var3 = new gn8(eVar2, 1, false);
                            gn8Var3.B0();
                            eVar2.showDialog(gn8Var3);
                            break;
                        case 3:
                            gn8 gn8Var4 = new gn8(eVar2, 2, false);
                            gn8Var4.B0();
                            eVar2.showDialog(gn8Var4);
                            break;
                        case 4:
                            gn8 gn8Var5 = new gn8(eVar2, 8, false);
                            gn8Var5.B0();
                            eVar2.showDialog(gn8Var5);
                            break;
                        case 5:
                            gn8 gn8Var6 = new gn8(eVar2, 3, false);
                            gn8Var6.B0();
                            eVar2.showDialog(gn8Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            gn8 gn8Var7 = new gn8(eVar2, 4, false);
                            gn8Var7.B0();
                            eVar2.showDialog(gn8Var7);
                            break;
                        case 8:
                            gn8 gn8Var8 = new gn8(eVar2, 5, false);
                            gn8Var8.B0();
                            eVar2.showDialog(gn8Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            gn8 gn8Var9 = new gn8(eVar2, 9, false);
                            gn8Var9.B0();
                            eVar2.showDialog(gn8Var9);
                            break;
                        case 11:
                            gn8 gn8Var10 = new gn8(eVar2, 6, false);
                            gn8Var10.B0();
                            eVar2.showDialog(gn8Var10);
                            break;
                        case 12:
                            gn8 gn8Var11 = new gn8(eVar2, 7, false);
                            gn8Var11.B0();
                            eVar2.showDialog(gn8Var11);
                            break;
                        case 13:
                            gn8 gn8Var12 = new gn8(eVar2, 10, false);
                            gn8Var12.B0();
                            eVar2.showDialog(gn8Var12);
                            break;
                        case 14:
                            gn8 gn8Var13 = new gn8(eVar2, 12, false);
                            gn8Var13.B0();
                            eVar2.showDialog(gn8Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new x96());
                            break;
                        case 16:
                            x96 x96Var = new x96();
                            eVar2.presentFragment(x96Var);
                            x96Var.g0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new tt(0));
                            break;
                        case 18:
                            x96 x96Var2 = new x96();
                            eVar2.presentFragment(x96Var2);
                            x96Var2.h0(3);
                            x96Var2.g0(1);
                            break;
                        case 19:
                            x96 x96Var3 = new x96();
                            eVar2.presentFragment(x96Var3);
                            x96Var3.h0(3);
                            x96Var3.g0(2);
                            break;
                        case 20:
                            x96 x96Var4 = new x96();
                            eVar2.presentFragment(x96Var4);
                            x96Var4.g0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            x96 x96Var5 = new x96();
                            eVar2.presentFragment(x96Var5);
                            x96Var5.h0(28700);
                            x96Var5.g0(16388);
                            break;
                        case 23:
                            x96 x96Var6 = new x96();
                            eVar2.presentFragment(x96Var6);
                            x96Var6.h0(28700);
                            x96Var6.g0(8200);
                            break;
                        case 24:
                            x96 x96Var7 = new x96();
                            eVar2.presentFragment(x96Var7);
                            x96Var7.h0(28700);
                            x96Var7.g0(4112);
                            break;
                        case 25:
                            x96 x96Var8 = new x96();
                            eVar2.presentFragment(x96Var8);
                            x96Var8.g0(360928);
                            break;
                        case 26:
                            x96 x96Var9 = new x96();
                            eVar2.presentFragment(x96Var9);
                            x96Var9.h0(360928);
                            x96Var9.g0(32);
                            break;
                        case 27:
                            x96 x96Var10 = new x96();
                            eVar2.presentFragment(x96Var10);
                            x96Var10.h0(360928);
                            x96Var10.g0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new tt(1));
                            break;
                        default:
                            x96 x96Var11 = new x96();
                            eVar2.presentFragment(x96Var11);
                            x96Var11.h0(360928);
                            x96Var11.g0(128);
                            break;
                    }
                }
            });
        } else {
            zt8Var15 = null;
        }
        if (F(currentAccount, 5)) {
            final byte b93 = 8;
            zt8Var16 = new zt8(808, md6.L0(2131746509), md6.L0(2131743582), R.drawable.msg_settings_premium, new Runnable() { // from class: ut8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b122 = b93;
                    e eVar2 = eVar;
                    switch (b122) {
                        case 0:
                            gn8 gn8Var = new gn8(eVar2, 0, false);
                            gn8Var.B0();
                            eVar2.showDialog(gn8Var);
                            break;
                        case 1:
                            gn8 gn8Var2 = new gn8(eVar2, 11, false);
                            gn8Var2.B0();
                            eVar2.showDialog(gn8Var2);
                            break;
                        case 2:
                            gn8 gn8Var3 = new gn8(eVar2, 1, false);
                            gn8Var3.B0();
                            eVar2.showDialog(gn8Var3);
                            break;
                        case 3:
                            gn8 gn8Var4 = new gn8(eVar2, 2, false);
                            gn8Var4.B0();
                            eVar2.showDialog(gn8Var4);
                            break;
                        case 4:
                            gn8 gn8Var5 = new gn8(eVar2, 8, false);
                            gn8Var5.B0();
                            eVar2.showDialog(gn8Var5);
                            break;
                        case 5:
                            gn8 gn8Var6 = new gn8(eVar2, 3, false);
                            gn8Var6.B0();
                            eVar2.showDialog(gn8Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            gn8 gn8Var7 = new gn8(eVar2, 4, false);
                            gn8Var7.B0();
                            eVar2.showDialog(gn8Var7);
                            break;
                        case 8:
                            gn8 gn8Var8 = new gn8(eVar2, 5, false);
                            gn8Var8.B0();
                            eVar2.showDialog(gn8Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            gn8 gn8Var9 = new gn8(eVar2, 9, false);
                            gn8Var9.B0();
                            eVar2.showDialog(gn8Var9);
                            break;
                        case 11:
                            gn8 gn8Var10 = new gn8(eVar2, 6, false);
                            gn8Var10.B0();
                            eVar2.showDialog(gn8Var10);
                            break;
                        case 12:
                            gn8 gn8Var11 = new gn8(eVar2, 7, false);
                            gn8Var11.B0();
                            eVar2.showDialog(gn8Var11);
                            break;
                        case 13:
                            gn8 gn8Var12 = new gn8(eVar2, 10, false);
                            gn8Var12.B0();
                            eVar2.showDialog(gn8Var12);
                            break;
                        case 14:
                            gn8 gn8Var13 = new gn8(eVar2, 12, false);
                            gn8Var13.B0();
                            eVar2.showDialog(gn8Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new x96());
                            break;
                        case 16:
                            x96 x96Var = new x96();
                            eVar2.presentFragment(x96Var);
                            x96Var.g0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new tt(0));
                            break;
                        case 18:
                            x96 x96Var2 = new x96();
                            eVar2.presentFragment(x96Var2);
                            x96Var2.h0(3);
                            x96Var2.g0(1);
                            break;
                        case 19:
                            x96 x96Var3 = new x96();
                            eVar2.presentFragment(x96Var3);
                            x96Var3.h0(3);
                            x96Var3.g0(2);
                            break;
                        case 20:
                            x96 x96Var4 = new x96();
                            eVar2.presentFragment(x96Var4);
                            x96Var4.g0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            x96 x96Var5 = new x96();
                            eVar2.presentFragment(x96Var5);
                            x96Var5.h0(28700);
                            x96Var5.g0(16388);
                            break;
                        case 23:
                            x96 x96Var6 = new x96();
                            eVar2.presentFragment(x96Var6);
                            x96Var6.h0(28700);
                            x96Var6.g0(8200);
                            break;
                        case 24:
                            x96 x96Var7 = new x96();
                            eVar2.presentFragment(x96Var7);
                            x96Var7.h0(28700);
                            x96Var7.g0(4112);
                            break;
                        case 25:
                            x96 x96Var8 = new x96();
                            eVar2.presentFragment(x96Var8);
                            x96Var8.g0(360928);
                            break;
                        case 26:
                            x96 x96Var9 = new x96();
                            eVar2.presentFragment(x96Var9);
                            x96Var9.h0(360928);
                            x96Var9.g0(32);
                            break;
                        case 27:
                            x96 x96Var10 = new x96();
                            eVar2.presentFragment(x96Var10);
                            x96Var10.h0(360928);
                            x96Var10.g0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new tt(1));
                            break;
                        default:
                            x96 x96Var11 = new x96();
                            eVar2.presentFragment(x96Var11);
                            x96Var11.h0(360928);
                            x96Var11.g0(128);
                            break;
                    }
                }
            });
        } else {
            zt8Var16 = null;
        }
        if (F(currentAccount, 9)) {
            final byte b94 = 10;
            zt8Var17 = new zt8(809, md6.L0(2131746558), md6.L0(2131743582), R.drawable.msg_settings_premium, new Runnable() { // from class: ut8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b122 = b94;
                    e eVar2 = eVar;
                    switch (b122) {
                        case 0:
                            gn8 gn8Var = new gn8(eVar2, 0, false);
                            gn8Var.B0();
                            eVar2.showDialog(gn8Var);
                            break;
                        case 1:
                            gn8 gn8Var2 = new gn8(eVar2, 11, false);
                            gn8Var2.B0();
                            eVar2.showDialog(gn8Var2);
                            break;
                        case 2:
                            gn8 gn8Var3 = new gn8(eVar2, 1, false);
                            gn8Var3.B0();
                            eVar2.showDialog(gn8Var3);
                            break;
                        case 3:
                            gn8 gn8Var4 = new gn8(eVar2, 2, false);
                            gn8Var4.B0();
                            eVar2.showDialog(gn8Var4);
                            break;
                        case 4:
                            gn8 gn8Var5 = new gn8(eVar2, 8, false);
                            gn8Var5.B0();
                            eVar2.showDialog(gn8Var5);
                            break;
                        case 5:
                            gn8 gn8Var6 = new gn8(eVar2, 3, false);
                            gn8Var6.B0();
                            eVar2.showDialog(gn8Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            gn8 gn8Var7 = new gn8(eVar2, 4, false);
                            gn8Var7.B0();
                            eVar2.showDialog(gn8Var7);
                            break;
                        case 8:
                            gn8 gn8Var8 = new gn8(eVar2, 5, false);
                            gn8Var8.B0();
                            eVar2.showDialog(gn8Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            gn8 gn8Var9 = new gn8(eVar2, 9, false);
                            gn8Var9.B0();
                            eVar2.showDialog(gn8Var9);
                            break;
                        case 11:
                            gn8 gn8Var10 = new gn8(eVar2, 6, false);
                            gn8Var10.B0();
                            eVar2.showDialog(gn8Var10);
                            break;
                        case 12:
                            gn8 gn8Var11 = new gn8(eVar2, 7, false);
                            gn8Var11.B0();
                            eVar2.showDialog(gn8Var11);
                            break;
                        case 13:
                            gn8 gn8Var12 = new gn8(eVar2, 10, false);
                            gn8Var12.B0();
                            eVar2.showDialog(gn8Var12);
                            break;
                        case 14:
                            gn8 gn8Var13 = new gn8(eVar2, 12, false);
                            gn8Var13.B0();
                            eVar2.showDialog(gn8Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new x96());
                            break;
                        case 16:
                            x96 x96Var = new x96();
                            eVar2.presentFragment(x96Var);
                            x96Var.g0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new tt(0));
                            break;
                        case 18:
                            x96 x96Var2 = new x96();
                            eVar2.presentFragment(x96Var2);
                            x96Var2.h0(3);
                            x96Var2.g0(1);
                            break;
                        case 19:
                            x96 x96Var3 = new x96();
                            eVar2.presentFragment(x96Var3);
                            x96Var3.h0(3);
                            x96Var3.g0(2);
                            break;
                        case 20:
                            x96 x96Var4 = new x96();
                            eVar2.presentFragment(x96Var4);
                            x96Var4.g0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            x96 x96Var5 = new x96();
                            eVar2.presentFragment(x96Var5);
                            x96Var5.h0(28700);
                            x96Var5.g0(16388);
                            break;
                        case 23:
                            x96 x96Var6 = new x96();
                            eVar2.presentFragment(x96Var6);
                            x96Var6.h0(28700);
                            x96Var6.g0(8200);
                            break;
                        case 24:
                            x96 x96Var7 = new x96();
                            eVar2.presentFragment(x96Var7);
                            x96Var7.h0(28700);
                            x96Var7.g0(4112);
                            break;
                        case 25:
                            x96 x96Var8 = new x96();
                            eVar2.presentFragment(x96Var8);
                            x96Var8.g0(360928);
                            break;
                        case 26:
                            x96 x96Var9 = new x96();
                            eVar2.presentFragment(x96Var9);
                            x96Var9.h0(360928);
                            x96Var9.g0(32);
                            break;
                        case 27:
                            x96 x96Var10 = new x96();
                            eVar2.presentFragment(x96Var10);
                            x96Var10.h0(360928);
                            x96Var10.g0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new tt(1));
                            break;
                        default:
                            x96 x96Var11 = new x96();
                            eVar2.presentFragment(x96Var11);
                            x96Var11.h0(360928);
                            x96Var11.g0(128);
                            break;
                    }
                }
            });
        } else {
            zt8Var17 = null;
        }
        if (F(currentAccount, 6)) {
            final byte b95 = 11;
            zt8Var18 = new zt8(810, md6.L0(2131746520), md6.L0(2131743582), R.drawable.msg_settings_premium, new Runnable() { // from class: ut8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b122 = b95;
                    e eVar2 = eVar;
                    switch (b122) {
                        case 0:
                            gn8 gn8Var = new gn8(eVar2, 0, false);
                            gn8Var.B0();
                            eVar2.showDialog(gn8Var);
                            break;
                        case 1:
                            gn8 gn8Var2 = new gn8(eVar2, 11, false);
                            gn8Var2.B0();
                            eVar2.showDialog(gn8Var2);
                            break;
                        case 2:
                            gn8 gn8Var3 = new gn8(eVar2, 1, false);
                            gn8Var3.B0();
                            eVar2.showDialog(gn8Var3);
                            break;
                        case 3:
                            gn8 gn8Var4 = new gn8(eVar2, 2, false);
                            gn8Var4.B0();
                            eVar2.showDialog(gn8Var4);
                            break;
                        case 4:
                            gn8 gn8Var5 = new gn8(eVar2, 8, false);
                            gn8Var5.B0();
                            eVar2.showDialog(gn8Var5);
                            break;
                        case 5:
                            gn8 gn8Var6 = new gn8(eVar2, 3, false);
                            gn8Var6.B0();
                            eVar2.showDialog(gn8Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            gn8 gn8Var7 = new gn8(eVar2, 4, false);
                            gn8Var7.B0();
                            eVar2.showDialog(gn8Var7);
                            break;
                        case 8:
                            gn8 gn8Var8 = new gn8(eVar2, 5, false);
                            gn8Var8.B0();
                            eVar2.showDialog(gn8Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            gn8 gn8Var9 = new gn8(eVar2, 9, false);
                            gn8Var9.B0();
                            eVar2.showDialog(gn8Var9);
                            break;
                        case 11:
                            gn8 gn8Var10 = new gn8(eVar2, 6, false);
                            gn8Var10.B0();
                            eVar2.showDialog(gn8Var10);
                            break;
                        case 12:
                            gn8 gn8Var11 = new gn8(eVar2, 7, false);
                            gn8Var11.B0();
                            eVar2.showDialog(gn8Var11);
                            break;
                        case 13:
                            gn8 gn8Var12 = new gn8(eVar2, 10, false);
                            gn8Var12.B0();
                            eVar2.showDialog(gn8Var12);
                            break;
                        case 14:
                            gn8 gn8Var13 = new gn8(eVar2, 12, false);
                            gn8Var13.B0();
                            eVar2.showDialog(gn8Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new x96());
                            break;
                        case 16:
                            x96 x96Var = new x96();
                            eVar2.presentFragment(x96Var);
                            x96Var.g0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new tt(0));
                            break;
                        case 18:
                            x96 x96Var2 = new x96();
                            eVar2.presentFragment(x96Var2);
                            x96Var2.h0(3);
                            x96Var2.g0(1);
                            break;
                        case 19:
                            x96 x96Var3 = new x96();
                            eVar2.presentFragment(x96Var3);
                            x96Var3.h0(3);
                            x96Var3.g0(2);
                            break;
                        case 20:
                            x96 x96Var4 = new x96();
                            eVar2.presentFragment(x96Var4);
                            x96Var4.g0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            x96 x96Var5 = new x96();
                            eVar2.presentFragment(x96Var5);
                            x96Var5.h0(28700);
                            x96Var5.g0(16388);
                            break;
                        case 23:
                            x96 x96Var6 = new x96();
                            eVar2.presentFragment(x96Var6);
                            x96Var6.h0(28700);
                            x96Var6.g0(8200);
                            break;
                        case 24:
                            x96 x96Var7 = new x96();
                            eVar2.presentFragment(x96Var7);
                            x96Var7.h0(28700);
                            x96Var7.g0(4112);
                            break;
                        case 25:
                            x96 x96Var8 = new x96();
                            eVar2.presentFragment(x96Var8);
                            x96Var8.g0(360928);
                            break;
                        case 26:
                            x96 x96Var9 = new x96();
                            eVar2.presentFragment(x96Var9);
                            x96Var9.h0(360928);
                            x96Var9.g0(32);
                            break;
                        case 27:
                            x96 x96Var10 = new x96();
                            eVar2.presentFragment(x96Var10);
                            x96Var10.h0(360928);
                            x96Var10.g0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new tt(1));
                            break;
                        default:
                            x96 x96Var11 = new x96();
                            eVar2.presentFragment(x96Var11);
                            x96Var11.h0(360928);
                            x96Var11.g0(128);
                            break;
                    }
                }
            });
        } else {
            zt8Var18 = null;
        }
        if (F(currentAccount, 7)) {
            final byte b96 = 12;
            zt8Var19 = new zt8(811, md6.L0(2131746555), md6.L0(2131743582), R.drawable.msg_settings_premium, new Runnable() { // from class: ut8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b122 = b96;
                    e eVar2 = eVar;
                    switch (b122) {
                        case 0:
                            gn8 gn8Var = new gn8(eVar2, 0, false);
                            gn8Var.B0();
                            eVar2.showDialog(gn8Var);
                            break;
                        case 1:
                            gn8 gn8Var2 = new gn8(eVar2, 11, false);
                            gn8Var2.B0();
                            eVar2.showDialog(gn8Var2);
                            break;
                        case 2:
                            gn8 gn8Var3 = new gn8(eVar2, 1, false);
                            gn8Var3.B0();
                            eVar2.showDialog(gn8Var3);
                            break;
                        case 3:
                            gn8 gn8Var4 = new gn8(eVar2, 2, false);
                            gn8Var4.B0();
                            eVar2.showDialog(gn8Var4);
                            break;
                        case 4:
                            gn8 gn8Var5 = new gn8(eVar2, 8, false);
                            gn8Var5.B0();
                            eVar2.showDialog(gn8Var5);
                            break;
                        case 5:
                            gn8 gn8Var6 = new gn8(eVar2, 3, false);
                            gn8Var6.B0();
                            eVar2.showDialog(gn8Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            gn8 gn8Var7 = new gn8(eVar2, 4, false);
                            gn8Var7.B0();
                            eVar2.showDialog(gn8Var7);
                            break;
                        case 8:
                            gn8 gn8Var8 = new gn8(eVar2, 5, false);
                            gn8Var8.B0();
                            eVar2.showDialog(gn8Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            gn8 gn8Var9 = new gn8(eVar2, 9, false);
                            gn8Var9.B0();
                            eVar2.showDialog(gn8Var9);
                            break;
                        case 11:
                            gn8 gn8Var10 = new gn8(eVar2, 6, false);
                            gn8Var10.B0();
                            eVar2.showDialog(gn8Var10);
                            break;
                        case 12:
                            gn8 gn8Var11 = new gn8(eVar2, 7, false);
                            gn8Var11.B0();
                            eVar2.showDialog(gn8Var11);
                            break;
                        case 13:
                            gn8 gn8Var12 = new gn8(eVar2, 10, false);
                            gn8Var12.B0();
                            eVar2.showDialog(gn8Var12);
                            break;
                        case 14:
                            gn8 gn8Var13 = new gn8(eVar2, 12, false);
                            gn8Var13.B0();
                            eVar2.showDialog(gn8Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new x96());
                            break;
                        case 16:
                            x96 x96Var = new x96();
                            eVar2.presentFragment(x96Var);
                            x96Var.g0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new tt(0));
                            break;
                        case 18:
                            x96 x96Var2 = new x96();
                            eVar2.presentFragment(x96Var2);
                            x96Var2.h0(3);
                            x96Var2.g0(1);
                            break;
                        case 19:
                            x96 x96Var3 = new x96();
                            eVar2.presentFragment(x96Var3);
                            x96Var3.h0(3);
                            x96Var3.g0(2);
                            break;
                        case 20:
                            x96 x96Var4 = new x96();
                            eVar2.presentFragment(x96Var4);
                            x96Var4.g0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            x96 x96Var5 = new x96();
                            eVar2.presentFragment(x96Var5);
                            x96Var5.h0(28700);
                            x96Var5.g0(16388);
                            break;
                        case 23:
                            x96 x96Var6 = new x96();
                            eVar2.presentFragment(x96Var6);
                            x96Var6.h0(28700);
                            x96Var6.g0(8200);
                            break;
                        case 24:
                            x96 x96Var7 = new x96();
                            eVar2.presentFragment(x96Var7);
                            x96Var7.h0(28700);
                            x96Var7.g0(4112);
                            break;
                        case 25:
                            x96 x96Var8 = new x96();
                            eVar2.presentFragment(x96Var8);
                            x96Var8.g0(360928);
                            break;
                        case 26:
                            x96 x96Var9 = new x96();
                            eVar2.presentFragment(x96Var9);
                            x96Var9.h0(360928);
                            x96Var9.g0(32);
                            break;
                        case 27:
                            x96 x96Var10 = new x96();
                            eVar2.presentFragment(x96Var10);
                            x96Var10.h0(360928);
                            x96Var10.g0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new tt(1));
                            break;
                        default:
                            x96 x96Var11 = new x96();
                            eVar2.presentFragment(x96Var11);
                            x96Var11.h0(360928);
                            x96Var11.g0(128);
                            break;
                    }
                }
            });
        } else {
            zt8Var19 = null;
        }
        if (F(currentAccount, 10)) {
            final byte b97 = 13;
            zt8Var20 = new zt8(812, md6.L0(2131746553), md6.L0(2131743582), R.drawable.msg_settings_premium, new Runnable() { // from class: ut8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b122 = b97;
                    e eVar2 = eVar;
                    switch (b122) {
                        case 0:
                            gn8 gn8Var = new gn8(eVar2, 0, false);
                            gn8Var.B0();
                            eVar2.showDialog(gn8Var);
                            break;
                        case 1:
                            gn8 gn8Var2 = new gn8(eVar2, 11, false);
                            gn8Var2.B0();
                            eVar2.showDialog(gn8Var2);
                            break;
                        case 2:
                            gn8 gn8Var3 = new gn8(eVar2, 1, false);
                            gn8Var3.B0();
                            eVar2.showDialog(gn8Var3);
                            break;
                        case 3:
                            gn8 gn8Var4 = new gn8(eVar2, 2, false);
                            gn8Var4.B0();
                            eVar2.showDialog(gn8Var4);
                            break;
                        case 4:
                            gn8 gn8Var5 = new gn8(eVar2, 8, false);
                            gn8Var5.B0();
                            eVar2.showDialog(gn8Var5);
                            break;
                        case 5:
                            gn8 gn8Var6 = new gn8(eVar2, 3, false);
                            gn8Var6.B0();
                            eVar2.showDialog(gn8Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            gn8 gn8Var7 = new gn8(eVar2, 4, false);
                            gn8Var7.B0();
                            eVar2.showDialog(gn8Var7);
                            break;
                        case 8:
                            gn8 gn8Var8 = new gn8(eVar2, 5, false);
                            gn8Var8.B0();
                            eVar2.showDialog(gn8Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            gn8 gn8Var9 = new gn8(eVar2, 9, false);
                            gn8Var9.B0();
                            eVar2.showDialog(gn8Var9);
                            break;
                        case 11:
                            gn8 gn8Var10 = new gn8(eVar2, 6, false);
                            gn8Var10.B0();
                            eVar2.showDialog(gn8Var10);
                            break;
                        case 12:
                            gn8 gn8Var11 = new gn8(eVar2, 7, false);
                            gn8Var11.B0();
                            eVar2.showDialog(gn8Var11);
                            break;
                        case 13:
                            gn8 gn8Var12 = new gn8(eVar2, 10, false);
                            gn8Var12.B0();
                            eVar2.showDialog(gn8Var12);
                            break;
                        case 14:
                            gn8 gn8Var13 = new gn8(eVar2, 12, false);
                            gn8Var13.B0();
                            eVar2.showDialog(gn8Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new x96());
                            break;
                        case 16:
                            x96 x96Var = new x96();
                            eVar2.presentFragment(x96Var);
                            x96Var.g0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new tt(0));
                            break;
                        case 18:
                            x96 x96Var2 = new x96();
                            eVar2.presentFragment(x96Var2);
                            x96Var2.h0(3);
                            x96Var2.g0(1);
                            break;
                        case 19:
                            x96 x96Var3 = new x96();
                            eVar2.presentFragment(x96Var3);
                            x96Var3.h0(3);
                            x96Var3.g0(2);
                            break;
                        case 20:
                            x96 x96Var4 = new x96();
                            eVar2.presentFragment(x96Var4);
                            x96Var4.g0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            x96 x96Var5 = new x96();
                            eVar2.presentFragment(x96Var5);
                            x96Var5.h0(28700);
                            x96Var5.g0(16388);
                            break;
                        case 23:
                            x96 x96Var6 = new x96();
                            eVar2.presentFragment(x96Var6);
                            x96Var6.h0(28700);
                            x96Var6.g0(8200);
                            break;
                        case 24:
                            x96 x96Var7 = new x96();
                            eVar2.presentFragment(x96Var7);
                            x96Var7.h0(28700);
                            x96Var7.g0(4112);
                            break;
                        case 25:
                            x96 x96Var8 = new x96();
                            eVar2.presentFragment(x96Var8);
                            x96Var8.g0(360928);
                            break;
                        case 26:
                            x96 x96Var9 = new x96();
                            eVar2.presentFragment(x96Var9);
                            x96Var9.h0(360928);
                            x96Var9.g0(32);
                            break;
                        case 27:
                            x96 x96Var10 = new x96();
                            eVar2.presentFragment(x96Var10);
                            x96Var10.h0(360928);
                            x96Var10.g0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new tt(1));
                            break;
                        default:
                            x96 x96Var11 = new x96();
                            eVar2.presentFragment(x96Var11);
                            x96Var11.h0(360928);
                            x96Var11.g0(128);
                            break;
                    }
                }
            });
        } else {
            zt8Var20 = null;
        }
        if (F(currentAccount, 12)) {
            final byte b98 = 14;
            zt8Var21 = new zt8(813, md6.L0(2131746537), md6.L0(2131743582), R.drawable.msg_settings_premium, new Runnable() { // from class: ut8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b122 = b98;
                    e eVar2 = eVar;
                    switch (b122) {
                        case 0:
                            gn8 gn8Var = new gn8(eVar2, 0, false);
                            gn8Var.B0();
                            eVar2.showDialog(gn8Var);
                            break;
                        case 1:
                            gn8 gn8Var2 = new gn8(eVar2, 11, false);
                            gn8Var2.B0();
                            eVar2.showDialog(gn8Var2);
                            break;
                        case 2:
                            gn8 gn8Var3 = new gn8(eVar2, 1, false);
                            gn8Var3.B0();
                            eVar2.showDialog(gn8Var3);
                            break;
                        case 3:
                            gn8 gn8Var4 = new gn8(eVar2, 2, false);
                            gn8Var4.B0();
                            eVar2.showDialog(gn8Var4);
                            break;
                        case 4:
                            gn8 gn8Var5 = new gn8(eVar2, 8, false);
                            gn8Var5.B0();
                            eVar2.showDialog(gn8Var5);
                            break;
                        case 5:
                            gn8 gn8Var6 = new gn8(eVar2, 3, false);
                            gn8Var6.B0();
                            eVar2.showDialog(gn8Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            gn8 gn8Var7 = new gn8(eVar2, 4, false);
                            gn8Var7.B0();
                            eVar2.showDialog(gn8Var7);
                            break;
                        case 8:
                            gn8 gn8Var8 = new gn8(eVar2, 5, false);
                            gn8Var8.B0();
                            eVar2.showDialog(gn8Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            gn8 gn8Var9 = new gn8(eVar2, 9, false);
                            gn8Var9.B0();
                            eVar2.showDialog(gn8Var9);
                            break;
                        case 11:
                            gn8 gn8Var10 = new gn8(eVar2, 6, false);
                            gn8Var10.B0();
                            eVar2.showDialog(gn8Var10);
                            break;
                        case 12:
                            gn8 gn8Var11 = new gn8(eVar2, 7, false);
                            gn8Var11.B0();
                            eVar2.showDialog(gn8Var11);
                            break;
                        case 13:
                            gn8 gn8Var12 = new gn8(eVar2, 10, false);
                            gn8Var12.B0();
                            eVar2.showDialog(gn8Var12);
                            break;
                        case 14:
                            gn8 gn8Var13 = new gn8(eVar2, 12, false);
                            gn8Var13.B0();
                            eVar2.showDialog(gn8Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new x96());
                            break;
                        case 16:
                            x96 x96Var = new x96();
                            eVar2.presentFragment(x96Var);
                            x96Var.g0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new tt(0));
                            break;
                        case 18:
                            x96 x96Var2 = new x96();
                            eVar2.presentFragment(x96Var2);
                            x96Var2.h0(3);
                            x96Var2.g0(1);
                            break;
                        case 19:
                            x96 x96Var3 = new x96();
                            eVar2.presentFragment(x96Var3);
                            x96Var3.h0(3);
                            x96Var3.g0(2);
                            break;
                        case 20:
                            x96 x96Var4 = new x96();
                            eVar2.presentFragment(x96Var4);
                            x96Var4.g0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            x96 x96Var5 = new x96();
                            eVar2.presentFragment(x96Var5);
                            x96Var5.h0(28700);
                            x96Var5.g0(16388);
                            break;
                        case 23:
                            x96 x96Var6 = new x96();
                            eVar2.presentFragment(x96Var6);
                            x96Var6.h0(28700);
                            x96Var6.g0(8200);
                            break;
                        case 24:
                            x96 x96Var7 = new x96();
                            eVar2.presentFragment(x96Var7);
                            x96Var7.h0(28700);
                            x96Var7.g0(4112);
                            break;
                        case 25:
                            x96 x96Var8 = new x96();
                            eVar2.presentFragment(x96Var8);
                            x96Var8.g0(360928);
                            break;
                        case 26:
                            x96 x96Var9 = new x96();
                            eVar2.presentFragment(x96Var9);
                            x96Var9.h0(360928);
                            x96Var9.g0(32);
                            break;
                        case 27:
                            x96 x96Var10 = new x96();
                            eVar2.presentFragment(x96Var10);
                            x96Var10.h0(360928);
                            x96Var10.g0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new tt(1));
                            break;
                        default:
                            x96 x96Var11 = new x96();
                            eVar2.presentFragment(x96Var11);
                            x96Var11.h0(360928);
                            x96Var11.g0(128);
                            break;
                    }
                }
            });
        } else {
            zt8Var21 = null;
        }
        final byte b99 = 15;
        zt8 zt8Var134 = new zt8(900, md6.L0(2131746599), null, R.drawable.msg2_battery, new Runnable() { // from class: ut8
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b99;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        gn8 gn8Var = new gn8(eVar2, 0, false);
                        gn8Var.B0();
                        eVar2.showDialog(gn8Var);
                        break;
                    case 1:
                        gn8 gn8Var2 = new gn8(eVar2, 11, false);
                        gn8Var2.B0();
                        eVar2.showDialog(gn8Var2);
                        break;
                    case 2:
                        gn8 gn8Var3 = new gn8(eVar2, 1, false);
                        gn8Var3.B0();
                        eVar2.showDialog(gn8Var3);
                        break;
                    case 3:
                        gn8 gn8Var4 = new gn8(eVar2, 2, false);
                        gn8Var4.B0();
                        eVar2.showDialog(gn8Var4);
                        break;
                    case 4:
                        gn8 gn8Var5 = new gn8(eVar2, 8, false);
                        gn8Var5.B0();
                        eVar2.showDialog(gn8Var5);
                        break;
                    case 5:
                        gn8 gn8Var6 = new gn8(eVar2, 3, false);
                        gn8Var6.B0();
                        eVar2.showDialog(gn8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        gn8 gn8Var7 = new gn8(eVar2, 4, false);
                        gn8Var7.B0();
                        eVar2.showDialog(gn8Var7);
                        break;
                    case 8:
                        gn8 gn8Var8 = new gn8(eVar2, 5, false);
                        gn8Var8.B0();
                        eVar2.showDialog(gn8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        gn8 gn8Var9 = new gn8(eVar2, 9, false);
                        gn8Var9.B0();
                        eVar2.showDialog(gn8Var9);
                        break;
                    case 11:
                        gn8 gn8Var10 = new gn8(eVar2, 6, false);
                        gn8Var10.B0();
                        eVar2.showDialog(gn8Var10);
                        break;
                    case 12:
                        gn8 gn8Var11 = new gn8(eVar2, 7, false);
                        gn8Var11.B0();
                        eVar2.showDialog(gn8Var11);
                        break;
                    case 13:
                        gn8 gn8Var12 = new gn8(eVar2, 10, false);
                        gn8Var12.B0();
                        eVar2.showDialog(gn8Var12);
                        break;
                    case 14:
                        gn8 gn8Var13 = new gn8(eVar2, 12, false);
                        gn8Var13.B0();
                        eVar2.showDialog(gn8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new x96());
                        break;
                    case 16:
                        x96 x96Var = new x96();
                        eVar2.presentFragment(x96Var);
                        x96Var.g0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new tt(0));
                        break;
                    case 18:
                        x96 x96Var2 = new x96();
                        eVar2.presentFragment(x96Var2);
                        x96Var2.h0(3);
                        x96Var2.g0(1);
                        break;
                    case 19:
                        x96 x96Var3 = new x96();
                        eVar2.presentFragment(x96Var3);
                        x96Var3.h0(3);
                        x96Var3.g0(2);
                        break;
                    case 20:
                        x96 x96Var4 = new x96();
                        eVar2.presentFragment(x96Var4);
                        x96Var4.g0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        x96 x96Var5 = new x96();
                        eVar2.presentFragment(x96Var5);
                        x96Var5.h0(28700);
                        x96Var5.g0(16388);
                        break;
                    case 23:
                        x96 x96Var6 = new x96();
                        eVar2.presentFragment(x96Var6);
                        x96Var6.h0(28700);
                        x96Var6.g0(8200);
                        break;
                    case 24:
                        x96 x96Var7 = new x96();
                        eVar2.presentFragment(x96Var7);
                        x96Var7.h0(28700);
                        x96Var7.g0(4112);
                        break;
                    case 25:
                        x96 x96Var8 = new x96();
                        eVar2.presentFragment(x96Var8);
                        x96Var8.g0(360928);
                        break;
                    case 26:
                        x96 x96Var9 = new x96();
                        eVar2.presentFragment(x96Var9);
                        x96Var9.h0(360928);
                        x96Var9.g0(32);
                        break;
                    case 27:
                        x96 x96Var10 = new x96();
                        eVar2.presentFragment(x96Var10);
                        x96Var10.h0(360928);
                        x96Var10.g0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new tt(1));
                        break;
                    default:
                        x96 x96Var11 = new x96();
                        eVar2.presentFragment(x96Var11);
                        x96Var11.h0(360928);
                        x96Var11.g0(128);
                        break;
                }
            }
        });
        zt8Var134.h = "tg://settings/power-saving";
        final byte b100 = 16;
        zt8 zt8Var135 = new zt8(901, md6.L0(2131748486), md6.L0(2131746599), R.drawable.msg2_battery, new Runnable() { // from class: ut8
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b100;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        gn8 gn8Var = new gn8(eVar2, 0, false);
                        gn8Var.B0();
                        eVar2.showDialog(gn8Var);
                        break;
                    case 1:
                        gn8 gn8Var2 = new gn8(eVar2, 11, false);
                        gn8Var2.B0();
                        eVar2.showDialog(gn8Var2);
                        break;
                    case 2:
                        gn8 gn8Var3 = new gn8(eVar2, 1, false);
                        gn8Var3.B0();
                        eVar2.showDialog(gn8Var3);
                        break;
                    case 3:
                        gn8 gn8Var4 = new gn8(eVar2, 2, false);
                        gn8Var4.B0();
                        eVar2.showDialog(gn8Var4);
                        break;
                    case 4:
                        gn8 gn8Var5 = new gn8(eVar2, 8, false);
                        gn8Var5.B0();
                        eVar2.showDialog(gn8Var5);
                        break;
                    case 5:
                        gn8 gn8Var6 = new gn8(eVar2, 3, false);
                        gn8Var6.B0();
                        eVar2.showDialog(gn8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        gn8 gn8Var7 = new gn8(eVar2, 4, false);
                        gn8Var7.B0();
                        eVar2.showDialog(gn8Var7);
                        break;
                    case 8:
                        gn8 gn8Var8 = new gn8(eVar2, 5, false);
                        gn8Var8.B0();
                        eVar2.showDialog(gn8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        gn8 gn8Var9 = new gn8(eVar2, 9, false);
                        gn8Var9.B0();
                        eVar2.showDialog(gn8Var9);
                        break;
                    case 11:
                        gn8 gn8Var10 = new gn8(eVar2, 6, false);
                        gn8Var10.B0();
                        eVar2.showDialog(gn8Var10);
                        break;
                    case 12:
                        gn8 gn8Var11 = new gn8(eVar2, 7, false);
                        gn8Var11.B0();
                        eVar2.showDialog(gn8Var11);
                        break;
                    case 13:
                        gn8 gn8Var12 = new gn8(eVar2, 10, false);
                        gn8Var12.B0();
                        eVar2.showDialog(gn8Var12);
                        break;
                    case 14:
                        gn8 gn8Var13 = new gn8(eVar2, 12, false);
                        gn8Var13.B0();
                        eVar2.showDialog(gn8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new x96());
                        break;
                    case 16:
                        x96 x96Var = new x96();
                        eVar2.presentFragment(x96Var);
                        x96Var.g0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new tt(0));
                        break;
                    case 18:
                        x96 x96Var2 = new x96();
                        eVar2.presentFragment(x96Var2);
                        x96Var2.h0(3);
                        x96Var2.g0(1);
                        break;
                    case 19:
                        x96 x96Var3 = new x96();
                        eVar2.presentFragment(x96Var3);
                        x96Var3.h0(3);
                        x96Var3.g0(2);
                        break;
                    case 20:
                        x96 x96Var4 = new x96();
                        eVar2.presentFragment(x96Var4);
                        x96Var4.g0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        x96 x96Var5 = new x96();
                        eVar2.presentFragment(x96Var5);
                        x96Var5.h0(28700);
                        x96Var5.g0(16388);
                        break;
                    case 23:
                        x96 x96Var6 = new x96();
                        eVar2.presentFragment(x96Var6);
                        x96Var6.h0(28700);
                        x96Var6.g0(8200);
                        break;
                    case 24:
                        x96 x96Var7 = new x96();
                        eVar2.presentFragment(x96Var7);
                        x96Var7.h0(28700);
                        x96Var7.g0(4112);
                        break;
                    case 25:
                        x96 x96Var8 = new x96();
                        eVar2.presentFragment(x96Var8);
                        x96Var8.g0(360928);
                        break;
                    case 26:
                        x96 x96Var9 = new x96();
                        eVar2.presentFragment(x96Var9);
                        x96Var9.h0(360928);
                        x96Var9.g0(32);
                        break;
                    case 27:
                        x96 x96Var10 = new x96();
                        eVar2.presentFragment(x96Var10);
                        x96Var10.h0(360928);
                        x96Var10.g0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new tt(1));
                        break;
                    default:
                        x96 x96Var11 = new x96();
                        eVar2.presentFragment(x96Var11);
                        x96Var11.h0(360928);
                        x96Var11.g0(128);
                        break;
                }
            }
        });
        zt8Var135.h = "tg://settings/power-saving/stickers";
        final byte b101 = 18;
        zt8 zt8Var136 = new zt8(902, md6.L0(2131748498), null, md6.L0(2131746599), md6.L0(2131748486), R.drawable.msg2_battery, new Runnable() { // from class: ut8
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b101;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        gn8 gn8Var = new gn8(eVar2, 0, false);
                        gn8Var.B0();
                        eVar2.showDialog(gn8Var);
                        break;
                    case 1:
                        gn8 gn8Var2 = new gn8(eVar2, 11, false);
                        gn8Var2.B0();
                        eVar2.showDialog(gn8Var2);
                        break;
                    case 2:
                        gn8 gn8Var3 = new gn8(eVar2, 1, false);
                        gn8Var3.B0();
                        eVar2.showDialog(gn8Var3);
                        break;
                    case 3:
                        gn8 gn8Var4 = new gn8(eVar2, 2, false);
                        gn8Var4.B0();
                        eVar2.showDialog(gn8Var4);
                        break;
                    case 4:
                        gn8 gn8Var5 = new gn8(eVar2, 8, false);
                        gn8Var5.B0();
                        eVar2.showDialog(gn8Var5);
                        break;
                    case 5:
                        gn8 gn8Var6 = new gn8(eVar2, 3, false);
                        gn8Var6.B0();
                        eVar2.showDialog(gn8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        gn8 gn8Var7 = new gn8(eVar2, 4, false);
                        gn8Var7.B0();
                        eVar2.showDialog(gn8Var7);
                        break;
                    case 8:
                        gn8 gn8Var8 = new gn8(eVar2, 5, false);
                        gn8Var8.B0();
                        eVar2.showDialog(gn8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        gn8 gn8Var9 = new gn8(eVar2, 9, false);
                        gn8Var9.B0();
                        eVar2.showDialog(gn8Var9);
                        break;
                    case 11:
                        gn8 gn8Var10 = new gn8(eVar2, 6, false);
                        gn8Var10.B0();
                        eVar2.showDialog(gn8Var10);
                        break;
                    case 12:
                        gn8 gn8Var11 = new gn8(eVar2, 7, false);
                        gn8Var11.B0();
                        eVar2.showDialog(gn8Var11);
                        break;
                    case 13:
                        gn8 gn8Var12 = new gn8(eVar2, 10, false);
                        gn8Var12.B0();
                        eVar2.showDialog(gn8Var12);
                        break;
                    case 14:
                        gn8 gn8Var13 = new gn8(eVar2, 12, false);
                        gn8Var13.B0();
                        eVar2.showDialog(gn8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new x96());
                        break;
                    case 16:
                        x96 x96Var = new x96();
                        eVar2.presentFragment(x96Var);
                        x96Var.g0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new tt(0));
                        break;
                    case 18:
                        x96 x96Var2 = new x96();
                        eVar2.presentFragment(x96Var2);
                        x96Var2.h0(3);
                        x96Var2.g0(1);
                        break;
                    case 19:
                        x96 x96Var3 = new x96();
                        eVar2.presentFragment(x96Var3);
                        x96Var3.h0(3);
                        x96Var3.g0(2);
                        break;
                    case 20:
                        x96 x96Var4 = new x96();
                        eVar2.presentFragment(x96Var4);
                        x96Var4.g0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        x96 x96Var5 = new x96();
                        eVar2.presentFragment(x96Var5);
                        x96Var5.h0(28700);
                        x96Var5.g0(16388);
                        break;
                    case 23:
                        x96 x96Var6 = new x96();
                        eVar2.presentFragment(x96Var6);
                        x96Var6.h0(28700);
                        x96Var6.g0(8200);
                        break;
                    case 24:
                        x96 x96Var7 = new x96();
                        eVar2.presentFragment(x96Var7);
                        x96Var7.h0(28700);
                        x96Var7.g0(4112);
                        break;
                    case 25:
                        x96 x96Var8 = new x96();
                        eVar2.presentFragment(x96Var8);
                        x96Var8.g0(360928);
                        break;
                    case 26:
                        x96 x96Var9 = new x96();
                        eVar2.presentFragment(x96Var9);
                        x96Var9.h0(360928);
                        x96Var9.g0(32);
                        break;
                    case 27:
                        x96 x96Var10 = new x96();
                        eVar2.presentFragment(x96Var10);
                        x96Var10.h0(360928);
                        x96Var10.g0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new tt(1));
                        break;
                    default:
                        x96 x96Var11 = new x96();
                        eVar2.presentFragment(x96Var11);
                        x96Var11.h0(360928);
                        x96Var11.g0(128);
                        break;
                }
            }
        });
        final byte b102 = 19;
        zt8 zt8Var137 = new zt8(903, md6.L0(2131748500), null, md6.L0(2131746599), md6.L0(2131748486), R.drawable.msg2_battery, new Runnable() { // from class: ut8
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b102;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        gn8 gn8Var = new gn8(eVar2, 0, false);
                        gn8Var.B0();
                        eVar2.showDialog(gn8Var);
                        break;
                    case 1:
                        gn8 gn8Var2 = new gn8(eVar2, 11, false);
                        gn8Var2.B0();
                        eVar2.showDialog(gn8Var2);
                        break;
                    case 2:
                        gn8 gn8Var3 = new gn8(eVar2, 1, false);
                        gn8Var3.B0();
                        eVar2.showDialog(gn8Var3);
                        break;
                    case 3:
                        gn8 gn8Var4 = new gn8(eVar2, 2, false);
                        gn8Var4.B0();
                        eVar2.showDialog(gn8Var4);
                        break;
                    case 4:
                        gn8 gn8Var5 = new gn8(eVar2, 8, false);
                        gn8Var5.B0();
                        eVar2.showDialog(gn8Var5);
                        break;
                    case 5:
                        gn8 gn8Var6 = new gn8(eVar2, 3, false);
                        gn8Var6.B0();
                        eVar2.showDialog(gn8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        gn8 gn8Var7 = new gn8(eVar2, 4, false);
                        gn8Var7.B0();
                        eVar2.showDialog(gn8Var7);
                        break;
                    case 8:
                        gn8 gn8Var8 = new gn8(eVar2, 5, false);
                        gn8Var8.B0();
                        eVar2.showDialog(gn8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        gn8 gn8Var9 = new gn8(eVar2, 9, false);
                        gn8Var9.B0();
                        eVar2.showDialog(gn8Var9);
                        break;
                    case 11:
                        gn8 gn8Var10 = new gn8(eVar2, 6, false);
                        gn8Var10.B0();
                        eVar2.showDialog(gn8Var10);
                        break;
                    case 12:
                        gn8 gn8Var11 = new gn8(eVar2, 7, false);
                        gn8Var11.B0();
                        eVar2.showDialog(gn8Var11);
                        break;
                    case 13:
                        gn8 gn8Var12 = new gn8(eVar2, 10, false);
                        gn8Var12.B0();
                        eVar2.showDialog(gn8Var12);
                        break;
                    case 14:
                        gn8 gn8Var13 = new gn8(eVar2, 12, false);
                        gn8Var13.B0();
                        eVar2.showDialog(gn8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new x96());
                        break;
                    case 16:
                        x96 x96Var = new x96();
                        eVar2.presentFragment(x96Var);
                        x96Var.g0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new tt(0));
                        break;
                    case 18:
                        x96 x96Var2 = new x96();
                        eVar2.presentFragment(x96Var2);
                        x96Var2.h0(3);
                        x96Var2.g0(1);
                        break;
                    case 19:
                        x96 x96Var3 = new x96();
                        eVar2.presentFragment(x96Var3);
                        x96Var3.h0(3);
                        x96Var3.g0(2);
                        break;
                    case 20:
                        x96 x96Var4 = new x96();
                        eVar2.presentFragment(x96Var4);
                        x96Var4.g0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        x96 x96Var5 = new x96();
                        eVar2.presentFragment(x96Var5);
                        x96Var5.h0(28700);
                        x96Var5.g0(16388);
                        break;
                    case 23:
                        x96 x96Var6 = new x96();
                        eVar2.presentFragment(x96Var6);
                        x96Var6.h0(28700);
                        x96Var6.g0(8200);
                        break;
                    case 24:
                        x96 x96Var7 = new x96();
                        eVar2.presentFragment(x96Var7);
                        x96Var7.h0(28700);
                        x96Var7.g0(4112);
                        break;
                    case 25:
                        x96 x96Var8 = new x96();
                        eVar2.presentFragment(x96Var8);
                        x96Var8.g0(360928);
                        break;
                    case 26:
                        x96 x96Var9 = new x96();
                        eVar2.presentFragment(x96Var9);
                        x96Var9.h0(360928);
                        x96Var9.g0(32);
                        break;
                    case 27:
                        x96 x96Var10 = new x96();
                        eVar2.presentFragment(x96Var10);
                        x96Var10.h0(360928);
                        x96Var10.g0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new tt(1));
                        break;
                    default:
                        x96 x96Var11 = new x96();
                        eVar2.presentFragment(x96Var11);
                        x96Var11.h0(360928);
                        x96Var11.g0(128);
                        break;
                }
            }
        });
        final byte b103 = 20;
        zt8 zt8Var138 = new zt8(904, md6.L0(2131748491), md6.L0(2131746599), R.drawable.msg2_battery, new Runnable() { // from class: ut8
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b103;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        gn8 gn8Var = new gn8(eVar2, 0, false);
                        gn8Var.B0();
                        eVar2.showDialog(gn8Var);
                        break;
                    case 1:
                        gn8 gn8Var2 = new gn8(eVar2, 11, false);
                        gn8Var2.B0();
                        eVar2.showDialog(gn8Var2);
                        break;
                    case 2:
                        gn8 gn8Var3 = new gn8(eVar2, 1, false);
                        gn8Var3.B0();
                        eVar2.showDialog(gn8Var3);
                        break;
                    case 3:
                        gn8 gn8Var4 = new gn8(eVar2, 2, false);
                        gn8Var4.B0();
                        eVar2.showDialog(gn8Var4);
                        break;
                    case 4:
                        gn8 gn8Var5 = new gn8(eVar2, 8, false);
                        gn8Var5.B0();
                        eVar2.showDialog(gn8Var5);
                        break;
                    case 5:
                        gn8 gn8Var6 = new gn8(eVar2, 3, false);
                        gn8Var6.B0();
                        eVar2.showDialog(gn8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        gn8 gn8Var7 = new gn8(eVar2, 4, false);
                        gn8Var7.B0();
                        eVar2.showDialog(gn8Var7);
                        break;
                    case 8:
                        gn8 gn8Var8 = new gn8(eVar2, 5, false);
                        gn8Var8.B0();
                        eVar2.showDialog(gn8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        gn8 gn8Var9 = new gn8(eVar2, 9, false);
                        gn8Var9.B0();
                        eVar2.showDialog(gn8Var9);
                        break;
                    case 11:
                        gn8 gn8Var10 = new gn8(eVar2, 6, false);
                        gn8Var10.B0();
                        eVar2.showDialog(gn8Var10);
                        break;
                    case 12:
                        gn8 gn8Var11 = new gn8(eVar2, 7, false);
                        gn8Var11.B0();
                        eVar2.showDialog(gn8Var11);
                        break;
                    case 13:
                        gn8 gn8Var12 = new gn8(eVar2, 10, false);
                        gn8Var12.B0();
                        eVar2.showDialog(gn8Var12);
                        break;
                    case 14:
                        gn8 gn8Var13 = new gn8(eVar2, 12, false);
                        gn8Var13.B0();
                        eVar2.showDialog(gn8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new x96());
                        break;
                    case 16:
                        x96 x96Var = new x96();
                        eVar2.presentFragment(x96Var);
                        x96Var.g0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new tt(0));
                        break;
                    case 18:
                        x96 x96Var2 = new x96();
                        eVar2.presentFragment(x96Var2);
                        x96Var2.h0(3);
                        x96Var2.g0(1);
                        break;
                    case 19:
                        x96 x96Var3 = new x96();
                        eVar2.presentFragment(x96Var3);
                        x96Var3.h0(3);
                        x96Var3.g0(2);
                        break;
                    case 20:
                        x96 x96Var4 = new x96();
                        eVar2.presentFragment(x96Var4);
                        x96Var4.g0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        x96 x96Var5 = new x96();
                        eVar2.presentFragment(x96Var5);
                        x96Var5.h0(28700);
                        x96Var5.g0(16388);
                        break;
                    case 23:
                        x96 x96Var6 = new x96();
                        eVar2.presentFragment(x96Var6);
                        x96Var6.h0(28700);
                        x96Var6.g0(8200);
                        break;
                    case 24:
                        x96 x96Var7 = new x96();
                        eVar2.presentFragment(x96Var7);
                        x96Var7.h0(28700);
                        x96Var7.g0(4112);
                        break;
                    case 25:
                        x96 x96Var8 = new x96();
                        eVar2.presentFragment(x96Var8);
                        x96Var8.g0(360928);
                        break;
                    case 26:
                        x96 x96Var9 = new x96();
                        eVar2.presentFragment(x96Var9);
                        x96Var9.h0(360928);
                        x96Var9.g0(32);
                        break;
                    case 27:
                        x96 x96Var10 = new x96();
                        eVar2.presentFragment(x96Var10);
                        x96Var10.h0(360928);
                        x96Var10.g0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new tt(1));
                        break;
                    default:
                        x96 x96Var11 = new x96();
                        eVar2.presentFragment(x96Var11);
                        x96Var11.h0(360928);
                        x96Var11.g0(128);
                        break;
                }
            }
        });
        zt8Var138.h = "tg://settings/power-saving/emoji";
        final byte b104 = 22;
        zt8 zt8Var139 = new zt8(905, md6.L0(2131748498), null, md6.L0(2131746599), md6.L0(2131748491), R.drawable.msg2_battery, new Runnable() { // from class: ut8
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b104;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        gn8 gn8Var = new gn8(eVar2, 0, false);
                        gn8Var.B0();
                        eVar2.showDialog(gn8Var);
                        break;
                    case 1:
                        gn8 gn8Var2 = new gn8(eVar2, 11, false);
                        gn8Var2.B0();
                        eVar2.showDialog(gn8Var2);
                        break;
                    case 2:
                        gn8 gn8Var3 = new gn8(eVar2, 1, false);
                        gn8Var3.B0();
                        eVar2.showDialog(gn8Var3);
                        break;
                    case 3:
                        gn8 gn8Var4 = new gn8(eVar2, 2, false);
                        gn8Var4.B0();
                        eVar2.showDialog(gn8Var4);
                        break;
                    case 4:
                        gn8 gn8Var5 = new gn8(eVar2, 8, false);
                        gn8Var5.B0();
                        eVar2.showDialog(gn8Var5);
                        break;
                    case 5:
                        gn8 gn8Var6 = new gn8(eVar2, 3, false);
                        gn8Var6.B0();
                        eVar2.showDialog(gn8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        gn8 gn8Var7 = new gn8(eVar2, 4, false);
                        gn8Var7.B0();
                        eVar2.showDialog(gn8Var7);
                        break;
                    case 8:
                        gn8 gn8Var8 = new gn8(eVar2, 5, false);
                        gn8Var8.B0();
                        eVar2.showDialog(gn8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        gn8 gn8Var9 = new gn8(eVar2, 9, false);
                        gn8Var9.B0();
                        eVar2.showDialog(gn8Var9);
                        break;
                    case 11:
                        gn8 gn8Var10 = new gn8(eVar2, 6, false);
                        gn8Var10.B0();
                        eVar2.showDialog(gn8Var10);
                        break;
                    case 12:
                        gn8 gn8Var11 = new gn8(eVar2, 7, false);
                        gn8Var11.B0();
                        eVar2.showDialog(gn8Var11);
                        break;
                    case 13:
                        gn8 gn8Var12 = new gn8(eVar2, 10, false);
                        gn8Var12.B0();
                        eVar2.showDialog(gn8Var12);
                        break;
                    case 14:
                        gn8 gn8Var13 = new gn8(eVar2, 12, false);
                        gn8Var13.B0();
                        eVar2.showDialog(gn8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new x96());
                        break;
                    case 16:
                        x96 x96Var = new x96();
                        eVar2.presentFragment(x96Var);
                        x96Var.g0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new tt(0));
                        break;
                    case 18:
                        x96 x96Var2 = new x96();
                        eVar2.presentFragment(x96Var2);
                        x96Var2.h0(3);
                        x96Var2.g0(1);
                        break;
                    case 19:
                        x96 x96Var3 = new x96();
                        eVar2.presentFragment(x96Var3);
                        x96Var3.h0(3);
                        x96Var3.g0(2);
                        break;
                    case 20:
                        x96 x96Var4 = new x96();
                        eVar2.presentFragment(x96Var4);
                        x96Var4.g0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        x96 x96Var5 = new x96();
                        eVar2.presentFragment(x96Var5);
                        x96Var5.h0(28700);
                        x96Var5.g0(16388);
                        break;
                    case 23:
                        x96 x96Var6 = new x96();
                        eVar2.presentFragment(x96Var6);
                        x96Var6.h0(28700);
                        x96Var6.g0(8200);
                        break;
                    case 24:
                        x96 x96Var7 = new x96();
                        eVar2.presentFragment(x96Var7);
                        x96Var7.h0(28700);
                        x96Var7.g0(4112);
                        break;
                    case 25:
                        x96 x96Var8 = new x96();
                        eVar2.presentFragment(x96Var8);
                        x96Var8.g0(360928);
                        break;
                    case 26:
                        x96 x96Var9 = new x96();
                        eVar2.presentFragment(x96Var9);
                        x96Var9.h0(360928);
                        x96Var9.g0(32);
                        break;
                    case 27:
                        x96 x96Var10 = new x96();
                        eVar2.presentFragment(x96Var10);
                        x96Var10.h0(360928);
                        x96Var10.g0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new tt(1));
                        break;
                    default:
                        x96 x96Var11 = new x96();
                        eVar2.presentFragment(x96Var11);
                        x96Var11.h0(360928);
                        x96Var11.g0(128);
                        break;
                }
            }
        });
        final byte b105 = 23;
        zt8 zt8Var140 = new zt8(906, md6.L0(2131748497), null, md6.L0(2131746599), md6.L0(2131748491), R.drawable.msg2_battery, new Runnable() { // from class: ut8
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b105;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        gn8 gn8Var = new gn8(eVar2, 0, false);
                        gn8Var.B0();
                        eVar2.showDialog(gn8Var);
                        break;
                    case 1:
                        gn8 gn8Var2 = new gn8(eVar2, 11, false);
                        gn8Var2.B0();
                        eVar2.showDialog(gn8Var2);
                        break;
                    case 2:
                        gn8 gn8Var3 = new gn8(eVar2, 1, false);
                        gn8Var3.B0();
                        eVar2.showDialog(gn8Var3);
                        break;
                    case 3:
                        gn8 gn8Var4 = new gn8(eVar2, 2, false);
                        gn8Var4.B0();
                        eVar2.showDialog(gn8Var4);
                        break;
                    case 4:
                        gn8 gn8Var5 = new gn8(eVar2, 8, false);
                        gn8Var5.B0();
                        eVar2.showDialog(gn8Var5);
                        break;
                    case 5:
                        gn8 gn8Var6 = new gn8(eVar2, 3, false);
                        gn8Var6.B0();
                        eVar2.showDialog(gn8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        gn8 gn8Var7 = new gn8(eVar2, 4, false);
                        gn8Var7.B0();
                        eVar2.showDialog(gn8Var7);
                        break;
                    case 8:
                        gn8 gn8Var8 = new gn8(eVar2, 5, false);
                        gn8Var8.B0();
                        eVar2.showDialog(gn8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        gn8 gn8Var9 = new gn8(eVar2, 9, false);
                        gn8Var9.B0();
                        eVar2.showDialog(gn8Var9);
                        break;
                    case 11:
                        gn8 gn8Var10 = new gn8(eVar2, 6, false);
                        gn8Var10.B0();
                        eVar2.showDialog(gn8Var10);
                        break;
                    case 12:
                        gn8 gn8Var11 = new gn8(eVar2, 7, false);
                        gn8Var11.B0();
                        eVar2.showDialog(gn8Var11);
                        break;
                    case 13:
                        gn8 gn8Var12 = new gn8(eVar2, 10, false);
                        gn8Var12.B0();
                        eVar2.showDialog(gn8Var12);
                        break;
                    case 14:
                        gn8 gn8Var13 = new gn8(eVar2, 12, false);
                        gn8Var13.B0();
                        eVar2.showDialog(gn8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new x96());
                        break;
                    case 16:
                        x96 x96Var = new x96();
                        eVar2.presentFragment(x96Var);
                        x96Var.g0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new tt(0));
                        break;
                    case 18:
                        x96 x96Var2 = new x96();
                        eVar2.presentFragment(x96Var2);
                        x96Var2.h0(3);
                        x96Var2.g0(1);
                        break;
                    case 19:
                        x96 x96Var3 = new x96();
                        eVar2.presentFragment(x96Var3);
                        x96Var3.h0(3);
                        x96Var3.g0(2);
                        break;
                    case 20:
                        x96 x96Var4 = new x96();
                        eVar2.presentFragment(x96Var4);
                        x96Var4.g0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        x96 x96Var5 = new x96();
                        eVar2.presentFragment(x96Var5);
                        x96Var5.h0(28700);
                        x96Var5.g0(16388);
                        break;
                    case 23:
                        x96 x96Var6 = new x96();
                        eVar2.presentFragment(x96Var6);
                        x96Var6.h0(28700);
                        x96Var6.g0(8200);
                        break;
                    case 24:
                        x96 x96Var7 = new x96();
                        eVar2.presentFragment(x96Var7);
                        x96Var7.h0(28700);
                        x96Var7.g0(4112);
                        break;
                    case 25:
                        x96 x96Var8 = new x96();
                        eVar2.presentFragment(x96Var8);
                        x96Var8.g0(360928);
                        break;
                    case 26:
                        x96 x96Var9 = new x96();
                        eVar2.presentFragment(x96Var9);
                        x96Var9.h0(360928);
                        x96Var9.g0(32);
                        break;
                    case 27:
                        x96 x96Var10 = new x96();
                        eVar2.presentFragment(x96Var10);
                        x96Var10.h0(360928);
                        x96Var10.g0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new tt(1));
                        break;
                    default:
                        x96 x96Var11 = new x96();
                        eVar2.presentFragment(x96Var11);
                        x96Var11.h0(360928);
                        x96Var11.g0(128);
                        break;
                }
            }
        });
        final byte b106 = 24;
        zt8 zt8Var141 = new zt8(907, md6.L0(2131748500), null, md6.L0(2131746599), md6.L0(2131748491), R.drawable.msg2_battery, new Runnable() { // from class: ut8
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b106;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        gn8 gn8Var = new gn8(eVar2, 0, false);
                        gn8Var.B0();
                        eVar2.showDialog(gn8Var);
                        break;
                    case 1:
                        gn8 gn8Var2 = new gn8(eVar2, 11, false);
                        gn8Var2.B0();
                        eVar2.showDialog(gn8Var2);
                        break;
                    case 2:
                        gn8 gn8Var3 = new gn8(eVar2, 1, false);
                        gn8Var3.B0();
                        eVar2.showDialog(gn8Var3);
                        break;
                    case 3:
                        gn8 gn8Var4 = new gn8(eVar2, 2, false);
                        gn8Var4.B0();
                        eVar2.showDialog(gn8Var4);
                        break;
                    case 4:
                        gn8 gn8Var5 = new gn8(eVar2, 8, false);
                        gn8Var5.B0();
                        eVar2.showDialog(gn8Var5);
                        break;
                    case 5:
                        gn8 gn8Var6 = new gn8(eVar2, 3, false);
                        gn8Var6.B0();
                        eVar2.showDialog(gn8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        gn8 gn8Var7 = new gn8(eVar2, 4, false);
                        gn8Var7.B0();
                        eVar2.showDialog(gn8Var7);
                        break;
                    case 8:
                        gn8 gn8Var8 = new gn8(eVar2, 5, false);
                        gn8Var8.B0();
                        eVar2.showDialog(gn8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        gn8 gn8Var9 = new gn8(eVar2, 9, false);
                        gn8Var9.B0();
                        eVar2.showDialog(gn8Var9);
                        break;
                    case 11:
                        gn8 gn8Var10 = new gn8(eVar2, 6, false);
                        gn8Var10.B0();
                        eVar2.showDialog(gn8Var10);
                        break;
                    case 12:
                        gn8 gn8Var11 = new gn8(eVar2, 7, false);
                        gn8Var11.B0();
                        eVar2.showDialog(gn8Var11);
                        break;
                    case 13:
                        gn8 gn8Var12 = new gn8(eVar2, 10, false);
                        gn8Var12.B0();
                        eVar2.showDialog(gn8Var12);
                        break;
                    case 14:
                        gn8 gn8Var13 = new gn8(eVar2, 12, false);
                        gn8Var13.B0();
                        eVar2.showDialog(gn8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new x96());
                        break;
                    case 16:
                        x96 x96Var = new x96();
                        eVar2.presentFragment(x96Var);
                        x96Var.g0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new tt(0));
                        break;
                    case 18:
                        x96 x96Var2 = new x96();
                        eVar2.presentFragment(x96Var2);
                        x96Var2.h0(3);
                        x96Var2.g0(1);
                        break;
                    case 19:
                        x96 x96Var3 = new x96();
                        eVar2.presentFragment(x96Var3);
                        x96Var3.h0(3);
                        x96Var3.g0(2);
                        break;
                    case 20:
                        x96 x96Var4 = new x96();
                        eVar2.presentFragment(x96Var4);
                        x96Var4.g0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        x96 x96Var5 = new x96();
                        eVar2.presentFragment(x96Var5);
                        x96Var5.h0(28700);
                        x96Var5.g0(16388);
                        break;
                    case 23:
                        x96 x96Var6 = new x96();
                        eVar2.presentFragment(x96Var6);
                        x96Var6.h0(28700);
                        x96Var6.g0(8200);
                        break;
                    case 24:
                        x96 x96Var7 = new x96();
                        eVar2.presentFragment(x96Var7);
                        x96Var7.h0(28700);
                        x96Var7.g0(4112);
                        break;
                    case 25:
                        x96 x96Var8 = new x96();
                        eVar2.presentFragment(x96Var8);
                        x96Var8.g0(360928);
                        break;
                    case 26:
                        x96 x96Var9 = new x96();
                        eVar2.presentFragment(x96Var9);
                        x96Var9.h0(360928);
                        x96Var9.g0(32);
                        break;
                    case 27:
                        x96 x96Var10 = new x96();
                        eVar2.presentFragment(x96Var10);
                        x96Var10.h0(360928);
                        x96Var10.g0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new tt(1));
                        break;
                    default:
                        x96 x96Var11 = new x96();
                        eVar2.presentFragment(x96Var11);
                        x96Var11.h0(360928);
                        x96Var11.g0(128);
                        break;
                }
            }
        });
        final byte b107 = 25;
        zt8 zt8Var142 = new zt8(908, md6.L0(2131748492), md6.L0(2131746599), R.drawable.msg2_battery, new Runnable() { // from class: ut8
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b107;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        gn8 gn8Var = new gn8(eVar2, 0, false);
                        gn8Var.B0();
                        eVar2.showDialog(gn8Var);
                        break;
                    case 1:
                        gn8 gn8Var2 = new gn8(eVar2, 11, false);
                        gn8Var2.B0();
                        eVar2.showDialog(gn8Var2);
                        break;
                    case 2:
                        gn8 gn8Var3 = new gn8(eVar2, 1, false);
                        gn8Var3.B0();
                        eVar2.showDialog(gn8Var3);
                        break;
                    case 3:
                        gn8 gn8Var4 = new gn8(eVar2, 2, false);
                        gn8Var4.B0();
                        eVar2.showDialog(gn8Var4);
                        break;
                    case 4:
                        gn8 gn8Var5 = new gn8(eVar2, 8, false);
                        gn8Var5.B0();
                        eVar2.showDialog(gn8Var5);
                        break;
                    case 5:
                        gn8 gn8Var6 = new gn8(eVar2, 3, false);
                        gn8Var6.B0();
                        eVar2.showDialog(gn8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        gn8 gn8Var7 = new gn8(eVar2, 4, false);
                        gn8Var7.B0();
                        eVar2.showDialog(gn8Var7);
                        break;
                    case 8:
                        gn8 gn8Var8 = new gn8(eVar2, 5, false);
                        gn8Var8.B0();
                        eVar2.showDialog(gn8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        gn8 gn8Var9 = new gn8(eVar2, 9, false);
                        gn8Var9.B0();
                        eVar2.showDialog(gn8Var9);
                        break;
                    case 11:
                        gn8 gn8Var10 = new gn8(eVar2, 6, false);
                        gn8Var10.B0();
                        eVar2.showDialog(gn8Var10);
                        break;
                    case 12:
                        gn8 gn8Var11 = new gn8(eVar2, 7, false);
                        gn8Var11.B0();
                        eVar2.showDialog(gn8Var11);
                        break;
                    case 13:
                        gn8 gn8Var12 = new gn8(eVar2, 10, false);
                        gn8Var12.B0();
                        eVar2.showDialog(gn8Var12);
                        break;
                    case 14:
                        gn8 gn8Var13 = new gn8(eVar2, 12, false);
                        gn8Var13.B0();
                        eVar2.showDialog(gn8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new x96());
                        break;
                    case 16:
                        x96 x96Var = new x96();
                        eVar2.presentFragment(x96Var);
                        x96Var.g0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new tt(0));
                        break;
                    case 18:
                        x96 x96Var2 = new x96();
                        eVar2.presentFragment(x96Var2);
                        x96Var2.h0(3);
                        x96Var2.g0(1);
                        break;
                    case 19:
                        x96 x96Var3 = new x96();
                        eVar2.presentFragment(x96Var3);
                        x96Var3.h0(3);
                        x96Var3.g0(2);
                        break;
                    case 20:
                        x96 x96Var4 = new x96();
                        eVar2.presentFragment(x96Var4);
                        x96Var4.g0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        x96 x96Var5 = new x96();
                        eVar2.presentFragment(x96Var5);
                        x96Var5.h0(28700);
                        x96Var5.g0(16388);
                        break;
                    case 23:
                        x96 x96Var6 = new x96();
                        eVar2.presentFragment(x96Var6);
                        x96Var6.h0(28700);
                        x96Var6.g0(8200);
                        break;
                    case 24:
                        x96 x96Var7 = new x96();
                        eVar2.presentFragment(x96Var7);
                        x96Var7.h0(28700);
                        x96Var7.g0(4112);
                        break;
                    case 25:
                        x96 x96Var8 = new x96();
                        eVar2.presentFragment(x96Var8);
                        x96Var8.g0(360928);
                        break;
                    case 26:
                        x96 x96Var9 = new x96();
                        eVar2.presentFragment(x96Var9);
                        x96Var9.h0(360928);
                        x96Var9.g0(32);
                        break;
                    case 27:
                        x96 x96Var10 = new x96();
                        eVar2.presentFragment(x96Var10);
                        x96Var10.h0(360928);
                        x96Var10.g0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new tt(1));
                        break;
                    default:
                        x96 x96Var11 = new x96();
                        eVar2.presentFragment(x96Var11);
                        x96Var11.h0(360928);
                        x96Var11.g0(128);
                        break;
                }
            }
        });
        zt8Var142.h = "tg://settings/power-saving/effects";
        final byte b108 = 26;
        zt8 zt8Var143 = new zt8(909, md6.L0(2131748495), null, md6.L0(2131746599), md6.L0(2131748492), R.drawable.msg2_battery, new Runnable() { // from class: ut8
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b108;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        gn8 gn8Var = new gn8(eVar2, 0, false);
                        gn8Var.B0();
                        eVar2.showDialog(gn8Var);
                        break;
                    case 1:
                        gn8 gn8Var2 = new gn8(eVar2, 11, false);
                        gn8Var2.B0();
                        eVar2.showDialog(gn8Var2);
                        break;
                    case 2:
                        gn8 gn8Var3 = new gn8(eVar2, 1, false);
                        gn8Var3.B0();
                        eVar2.showDialog(gn8Var3);
                        break;
                    case 3:
                        gn8 gn8Var4 = new gn8(eVar2, 2, false);
                        gn8Var4.B0();
                        eVar2.showDialog(gn8Var4);
                        break;
                    case 4:
                        gn8 gn8Var5 = new gn8(eVar2, 8, false);
                        gn8Var5.B0();
                        eVar2.showDialog(gn8Var5);
                        break;
                    case 5:
                        gn8 gn8Var6 = new gn8(eVar2, 3, false);
                        gn8Var6.B0();
                        eVar2.showDialog(gn8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        gn8 gn8Var7 = new gn8(eVar2, 4, false);
                        gn8Var7.B0();
                        eVar2.showDialog(gn8Var7);
                        break;
                    case 8:
                        gn8 gn8Var8 = new gn8(eVar2, 5, false);
                        gn8Var8.B0();
                        eVar2.showDialog(gn8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        gn8 gn8Var9 = new gn8(eVar2, 9, false);
                        gn8Var9.B0();
                        eVar2.showDialog(gn8Var9);
                        break;
                    case 11:
                        gn8 gn8Var10 = new gn8(eVar2, 6, false);
                        gn8Var10.B0();
                        eVar2.showDialog(gn8Var10);
                        break;
                    case 12:
                        gn8 gn8Var11 = new gn8(eVar2, 7, false);
                        gn8Var11.B0();
                        eVar2.showDialog(gn8Var11);
                        break;
                    case 13:
                        gn8 gn8Var12 = new gn8(eVar2, 10, false);
                        gn8Var12.B0();
                        eVar2.showDialog(gn8Var12);
                        break;
                    case 14:
                        gn8 gn8Var13 = new gn8(eVar2, 12, false);
                        gn8Var13.B0();
                        eVar2.showDialog(gn8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new x96());
                        break;
                    case 16:
                        x96 x96Var = new x96();
                        eVar2.presentFragment(x96Var);
                        x96Var.g0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new tt(0));
                        break;
                    case 18:
                        x96 x96Var2 = new x96();
                        eVar2.presentFragment(x96Var2);
                        x96Var2.h0(3);
                        x96Var2.g0(1);
                        break;
                    case 19:
                        x96 x96Var3 = new x96();
                        eVar2.presentFragment(x96Var3);
                        x96Var3.h0(3);
                        x96Var3.g0(2);
                        break;
                    case 20:
                        x96 x96Var4 = new x96();
                        eVar2.presentFragment(x96Var4);
                        x96Var4.g0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        x96 x96Var5 = new x96();
                        eVar2.presentFragment(x96Var5);
                        x96Var5.h0(28700);
                        x96Var5.g0(16388);
                        break;
                    case 23:
                        x96 x96Var6 = new x96();
                        eVar2.presentFragment(x96Var6);
                        x96Var6.h0(28700);
                        x96Var6.g0(8200);
                        break;
                    case 24:
                        x96 x96Var7 = new x96();
                        eVar2.presentFragment(x96Var7);
                        x96Var7.h0(28700);
                        x96Var7.g0(4112);
                        break;
                    case 25:
                        x96 x96Var8 = new x96();
                        eVar2.presentFragment(x96Var8);
                        x96Var8.g0(360928);
                        break;
                    case 26:
                        x96 x96Var9 = new x96();
                        eVar2.presentFragment(x96Var9);
                        x96Var9.h0(360928);
                        x96Var9.g0(32);
                        break;
                    case 27:
                        x96 x96Var10 = new x96();
                        eVar2.presentFragment(x96Var10);
                        x96Var10.h0(360928);
                        x96Var10.g0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new tt(1));
                        break;
                    default:
                        x96 x96Var11 = new x96();
                        eVar2.presentFragment(x96Var11);
                        x96Var11.h0(360928);
                        x96Var11.g0(128);
                        break;
                }
            }
        });
        zt8Var143.h = "tg://settings/power-saving/background";
        final byte b109 = 27;
        zt8 zt8Var144 = new zt8(910, md6.L0(2131748483), null, md6.L0(2131746599), md6.L0(2131748492), R.drawable.msg2_battery, new Runnable() { // from class: ut8
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b109;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        gn8 gn8Var = new gn8(eVar2, 0, false);
                        gn8Var.B0();
                        eVar2.showDialog(gn8Var);
                        break;
                    case 1:
                        gn8 gn8Var2 = new gn8(eVar2, 11, false);
                        gn8Var2.B0();
                        eVar2.showDialog(gn8Var2);
                        break;
                    case 2:
                        gn8 gn8Var3 = new gn8(eVar2, 1, false);
                        gn8Var3.B0();
                        eVar2.showDialog(gn8Var3);
                        break;
                    case 3:
                        gn8 gn8Var4 = new gn8(eVar2, 2, false);
                        gn8Var4.B0();
                        eVar2.showDialog(gn8Var4);
                        break;
                    case 4:
                        gn8 gn8Var5 = new gn8(eVar2, 8, false);
                        gn8Var5.B0();
                        eVar2.showDialog(gn8Var5);
                        break;
                    case 5:
                        gn8 gn8Var6 = new gn8(eVar2, 3, false);
                        gn8Var6.B0();
                        eVar2.showDialog(gn8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        gn8 gn8Var7 = new gn8(eVar2, 4, false);
                        gn8Var7.B0();
                        eVar2.showDialog(gn8Var7);
                        break;
                    case 8:
                        gn8 gn8Var8 = new gn8(eVar2, 5, false);
                        gn8Var8.B0();
                        eVar2.showDialog(gn8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        gn8 gn8Var9 = new gn8(eVar2, 9, false);
                        gn8Var9.B0();
                        eVar2.showDialog(gn8Var9);
                        break;
                    case 11:
                        gn8 gn8Var10 = new gn8(eVar2, 6, false);
                        gn8Var10.B0();
                        eVar2.showDialog(gn8Var10);
                        break;
                    case 12:
                        gn8 gn8Var11 = new gn8(eVar2, 7, false);
                        gn8Var11.B0();
                        eVar2.showDialog(gn8Var11);
                        break;
                    case 13:
                        gn8 gn8Var12 = new gn8(eVar2, 10, false);
                        gn8Var12.B0();
                        eVar2.showDialog(gn8Var12);
                        break;
                    case 14:
                        gn8 gn8Var13 = new gn8(eVar2, 12, false);
                        gn8Var13.B0();
                        eVar2.showDialog(gn8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new x96());
                        break;
                    case 16:
                        x96 x96Var = new x96();
                        eVar2.presentFragment(x96Var);
                        x96Var.g0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new tt(0));
                        break;
                    case 18:
                        x96 x96Var2 = new x96();
                        eVar2.presentFragment(x96Var2);
                        x96Var2.h0(3);
                        x96Var2.g0(1);
                        break;
                    case 19:
                        x96 x96Var3 = new x96();
                        eVar2.presentFragment(x96Var3);
                        x96Var3.h0(3);
                        x96Var3.g0(2);
                        break;
                    case 20:
                        x96 x96Var4 = new x96();
                        eVar2.presentFragment(x96Var4);
                        x96Var4.g0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        x96 x96Var5 = new x96();
                        eVar2.presentFragment(x96Var5);
                        x96Var5.h0(28700);
                        x96Var5.g0(16388);
                        break;
                    case 23:
                        x96 x96Var6 = new x96();
                        eVar2.presentFragment(x96Var6);
                        x96Var6.h0(28700);
                        x96Var6.g0(8200);
                        break;
                    case 24:
                        x96 x96Var7 = new x96();
                        eVar2.presentFragment(x96Var7);
                        x96Var7.h0(28700);
                        x96Var7.g0(4112);
                        break;
                    case 25:
                        x96 x96Var8 = new x96();
                        eVar2.presentFragment(x96Var8);
                        x96Var8.g0(360928);
                        break;
                    case 26:
                        x96 x96Var9 = new x96();
                        eVar2.presentFragment(x96Var9);
                        x96Var9.h0(360928);
                        x96Var9.g0(32);
                        break;
                    case 27:
                        x96 x96Var10 = new x96();
                        eVar2.presentFragment(x96Var10);
                        x96Var10.h0(360928);
                        x96Var10.g0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new tt(1));
                        break;
                    default:
                        x96 x96Var11 = new x96();
                        eVar2.presentFragment(x96Var11);
                        x96Var11.h0(360928);
                        x96Var11.g0(128);
                        break;
                }
            }
        });
        final byte b110 = 29;
        zt8 zt8Var145 = new zt8(911, md6.L0(2131748487), null, md6.L0(2131746599), md6.L0(2131748492), R.drawable.msg2_battery, new Runnable() { // from class: ut8
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b110;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        gn8 gn8Var = new gn8(eVar2, 0, false);
                        gn8Var.B0();
                        eVar2.showDialog(gn8Var);
                        break;
                    case 1:
                        gn8 gn8Var2 = new gn8(eVar2, 11, false);
                        gn8Var2.B0();
                        eVar2.showDialog(gn8Var2);
                        break;
                    case 2:
                        gn8 gn8Var3 = new gn8(eVar2, 1, false);
                        gn8Var3.B0();
                        eVar2.showDialog(gn8Var3);
                        break;
                    case 3:
                        gn8 gn8Var4 = new gn8(eVar2, 2, false);
                        gn8Var4.B0();
                        eVar2.showDialog(gn8Var4);
                        break;
                    case 4:
                        gn8 gn8Var5 = new gn8(eVar2, 8, false);
                        gn8Var5.B0();
                        eVar2.showDialog(gn8Var5);
                        break;
                    case 5:
                        gn8 gn8Var6 = new gn8(eVar2, 3, false);
                        gn8Var6.B0();
                        eVar2.showDialog(gn8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        gn8 gn8Var7 = new gn8(eVar2, 4, false);
                        gn8Var7.B0();
                        eVar2.showDialog(gn8Var7);
                        break;
                    case 8:
                        gn8 gn8Var8 = new gn8(eVar2, 5, false);
                        gn8Var8.B0();
                        eVar2.showDialog(gn8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        gn8 gn8Var9 = new gn8(eVar2, 9, false);
                        gn8Var9.B0();
                        eVar2.showDialog(gn8Var9);
                        break;
                    case 11:
                        gn8 gn8Var10 = new gn8(eVar2, 6, false);
                        gn8Var10.B0();
                        eVar2.showDialog(gn8Var10);
                        break;
                    case 12:
                        gn8 gn8Var11 = new gn8(eVar2, 7, false);
                        gn8Var11.B0();
                        eVar2.showDialog(gn8Var11);
                        break;
                    case 13:
                        gn8 gn8Var12 = new gn8(eVar2, 10, false);
                        gn8Var12.B0();
                        eVar2.showDialog(gn8Var12);
                        break;
                    case 14:
                        gn8 gn8Var13 = new gn8(eVar2, 12, false);
                        gn8Var13.B0();
                        eVar2.showDialog(gn8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new x96());
                        break;
                    case 16:
                        x96 x96Var = new x96();
                        eVar2.presentFragment(x96Var);
                        x96Var.g0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new tt(0));
                        break;
                    case 18:
                        x96 x96Var2 = new x96();
                        eVar2.presentFragment(x96Var2);
                        x96Var2.h0(3);
                        x96Var2.g0(1);
                        break;
                    case 19:
                        x96 x96Var3 = new x96();
                        eVar2.presentFragment(x96Var3);
                        x96Var3.h0(3);
                        x96Var3.g0(2);
                        break;
                    case 20:
                        x96 x96Var4 = new x96();
                        eVar2.presentFragment(x96Var4);
                        x96Var4.g0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        x96 x96Var5 = new x96();
                        eVar2.presentFragment(x96Var5);
                        x96Var5.h0(28700);
                        x96Var5.g0(16388);
                        break;
                    case 23:
                        x96 x96Var6 = new x96();
                        eVar2.presentFragment(x96Var6);
                        x96Var6.h0(28700);
                        x96Var6.g0(8200);
                        break;
                    case 24:
                        x96 x96Var7 = new x96();
                        eVar2.presentFragment(x96Var7);
                        x96Var7.h0(28700);
                        x96Var7.g0(4112);
                        break;
                    case 25:
                        x96 x96Var8 = new x96();
                        eVar2.presentFragment(x96Var8);
                        x96Var8.g0(360928);
                        break;
                    case 26:
                        x96 x96Var9 = new x96();
                        eVar2.presentFragment(x96Var9);
                        x96Var9.h0(360928);
                        x96Var9.g0(32);
                        break;
                    case 27:
                        x96 x96Var10 = new x96();
                        eVar2.presentFragment(x96Var10);
                        x96Var10.h0(360928);
                        x96Var10.g0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new tt(1));
                        break;
                    default:
                        x96 x96Var11 = new x96();
                        eVar2.presentFragment(x96Var11);
                        x96Var11.h0(360928);
                        x96Var11.g0(128);
                        break;
                }
            }
        });
        if (yda.e()) {
            final byte b111 = 0;
            zt8Var22 = new zt8(jq7.w5, md6.L0(2131748494), null, md6.L0(2131746599), md6.L0(2131748492), R.drawable.msg2_battery, new Runnable() { // from class: vt8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b522 = b111;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b522) {
                        case 0:
                            x96 x96Var = new x96();
                            eVar2.presentFragment(x96Var);
                            x96Var.h0(360928);
                            x96Var.g0(256);
                            break;
                        case 1:
                            x96 x96Var2 = new x96();
                            eVar2.presentFragment(x96Var2);
                            x96Var2.h0(360928);
                            x96Var2.g0(32768);
                            break;
                        case 2:
                            x96 x96Var3 = new x96();
                            eVar2.presentFragment(x96Var3);
                            x96Var3.g0(512);
                            break;
                        case 3:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 4:
                            x96 x96Var4 = new x96();
                            eVar2.presentFragment(x96Var4);
                            x96Var4.g0(1024);
                            break;
                        case 5:
                            x96 x96Var5 = new x96();
                            eVar2.presentFragment(x96Var5);
                            x96Var5.g0(2048);
                            break;
                        case 6:
                            x96 x96Var6 = new x96();
                            eVar2.presentFragment(x96Var6);
                            while (true) {
                                ArrayList arrayList = x96Var6.s;
                                if (i >= arrayList.size()) {
                                    break;
                                } else if (((r96) arrayList.get(i)).f) {
                                    x96Var6.b.k1(new ri(x96Var6, i, (byte) 11));
                                    break;
                                } else {
                                    i++;
                                }
                            }
                        case 7:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            break;
                        case 8:
                            yte yteVar = new yte();
                            yteVar.n = (byte) 4;
                            yteVar.j0();
                            eVar2.presentFragment(yteVar);
                            break;
                        case 9:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 10:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            break;
                        case 11:
                            eVar2.showDialog(sk.R(eVar2, null));
                            break;
                        case 12:
                            i4h.u(eVar2.getParentActivity(), md6.M0(2131743591, null));
                            break;
                        case 13:
                            i4h.u(eVar2.getParentActivity(), md6.M0(2131746314, null));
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
                            x96 x96Var7 = new x96();
                            eVar2.presentFragment(x96Var7);
                            x96Var7.h0(3);
                            x96Var7.g0(2);
                            break;
                        case 20:
                            eVar2.presentFragment(new x8(3));
                            break;
                        case 21:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            break;
                        case 22:
                            up8 up8Var = new up8();
                            up8Var.getMessagesController().H0(true);
                            eVar2.presentFragment(up8Var);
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
            zt8Var22 = null;
        }
        final byte b112 = 1;
        zt8 zt8Var146 = new zt8(912, md6.L0(2131748488), null, md6.L0(2131746599), md6.L0(2131748492), R.drawable.msg2_battery, new Runnable() { // from class: vt8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b112;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        x96 x96Var = new x96();
                        eVar2.presentFragment(x96Var);
                        x96Var.h0(360928);
                        x96Var.g0(256);
                        break;
                    case 1:
                        x96 x96Var2 = new x96();
                        eVar2.presentFragment(x96Var2);
                        x96Var2.h0(360928);
                        x96Var2.g0(32768);
                        break;
                    case 2:
                        x96 x96Var3 = new x96();
                        eVar2.presentFragment(x96Var3);
                        x96Var3.g0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        x96 x96Var4 = new x96();
                        eVar2.presentFragment(x96Var4);
                        x96Var4.g0(1024);
                        break;
                    case 5:
                        x96 x96Var5 = new x96();
                        eVar2.presentFragment(x96Var5);
                        x96Var5.g0(2048);
                        break;
                    case 6:
                        x96 x96Var6 = new x96();
                        eVar2.presentFragment(x96Var6);
                        while (true) {
                            ArrayList arrayList = x96Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((r96) arrayList.get(i)).f) {
                                x96Var6.b.k1(new ri(x96Var6, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        yte yteVar = new yte();
                        yteVar.n = (byte) 4;
                        yteVar.j0();
                        eVar2.presentFragment(yteVar);
                        break;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 11:
                        eVar2.showDialog(sk.R(eVar2, null));
                        break;
                    case 12:
                        i4h.u(eVar2.getParentActivity(), md6.M0(2131743591, null));
                        break;
                    case 13:
                        i4h.u(eVar2.getParentActivity(), md6.M0(2131746314, null));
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
                        x96 x96Var7 = new x96();
                        eVar2.presentFragment(x96Var7);
                        x96Var7.h0(3);
                        x96Var7.g0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        up8 up8Var = new up8();
                        up8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(up8Var);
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
        zt8 zt8Var147 = new zt8(913, md6.L0(2131748493), md6.L0(2131746599), R.drawable.msg2_battery, new Runnable() { // from class: vt8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b113;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        x96 x96Var = new x96();
                        eVar2.presentFragment(x96Var);
                        x96Var.h0(360928);
                        x96Var.g0(256);
                        break;
                    case 1:
                        x96 x96Var2 = new x96();
                        eVar2.presentFragment(x96Var2);
                        x96Var2.h0(360928);
                        x96Var2.g0(32768);
                        break;
                    case 2:
                        x96 x96Var3 = new x96();
                        eVar2.presentFragment(x96Var3);
                        x96Var3.g0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        x96 x96Var4 = new x96();
                        eVar2.presentFragment(x96Var4);
                        x96Var4.g0(1024);
                        break;
                    case 5:
                        x96 x96Var5 = new x96();
                        eVar2.presentFragment(x96Var5);
                        x96Var5.g0(2048);
                        break;
                    case 6:
                        x96 x96Var6 = new x96();
                        eVar2.presentFragment(x96Var6);
                        while (true) {
                            ArrayList arrayList = x96Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((r96) arrayList.get(i)).f) {
                                x96Var6.b.k1(new ri(x96Var6, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        yte yteVar = new yte();
                        yteVar.n = (byte) 4;
                        yteVar.j0();
                        eVar2.presentFragment(yteVar);
                        break;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 11:
                        eVar2.showDialog(sk.R(eVar2, null));
                        break;
                    case 12:
                        i4h.u(eVar2.getParentActivity(), md6.M0(2131743591, null));
                        break;
                    case 13:
                        i4h.u(eVar2.getParentActivity(), md6.M0(2131746314, null));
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
                        x96 x96Var7 = new x96();
                        eVar2.presentFragment(x96Var7);
                        x96Var7.h0(3);
                        x96Var7.g0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        up8 up8Var = new up8();
                        up8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(up8Var);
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
        zt8Var147.h = "tg://settings/power-saving/call-animations";
        final byte b114 = 4;
        zt8 zt8Var148 = new zt8(jq7.r3, md6.L0(2131748496), md6.L0(2131746599), R.drawable.msg2_battery, new Runnable() { // from class: vt8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b114;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        x96 x96Var = new x96();
                        eVar2.presentFragment(x96Var);
                        x96Var.h0(360928);
                        x96Var.g0(256);
                        break;
                    case 1:
                        x96 x96Var2 = new x96();
                        eVar2.presentFragment(x96Var2);
                        x96Var2.h0(360928);
                        x96Var2.g0(32768);
                        break;
                    case 2:
                        x96 x96Var3 = new x96();
                        eVar2.presentFragment(x96Var3);
                        x96Var3.g0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        x96 x96Var4 = new x96();
                        eVar2.presentFragment(x96Var4);
                        x96Var4.g0(1024);
                        break;
                    case 5:
                        x96 x96Var5 = new x96();
                        eVar2.presentFragment(x96Var5);
                        x96Var5.g0(2048);
                        break;
                    case 6:
                        x96 x96Var6 = new x96();
                        eVar2.presentFragment(x96Var6);
                        while (true) {
                            ArrayList arrayList = x96Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((r96) arrayList.get(i)).f) {
                                x96Var6.b.k1(new ri(x96Var6, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        yte yteVar = new yte();
                        yteVar.n = (byte) 4;
                        yteVar.j0();
                        eVar2.presentFragment(yteVar);
                        break;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 11:
                        eVar2.showDialog(sk.R(eVar2, null));
                        break;
                    case 12:
                        i4h.u(eVar2.getParentActivity(), md6.M0(2131743591, null));
                        break;
                    case 13:
                        i4h.u(eVar2.getParentActivity(), md6.M0(2131746314, null));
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
                        x96 x96Var7 = new x96();
                        eVar2.presentFragment(x96Var7);
                        x96Var7.h0(3);
                        x96Var7.g0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        up8 up8Var = new up8();
                        up8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(up8Var);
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
        zt8Var148.h = "tg://settings/power-saving/videos";
        final byte b115 = 5;
        zt8 zt8Var149 = new zt8(jq7.q3, md6.L0(2131748499), md6.L0(2131746599), R.drawable.msg2_battery, new Runnable() { // from class: vt8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b115;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        x96 x96Var = new x96();
                        eVar2.presentFragment(x96Var);
                        x96Var.h0(360928);
                        x96Var.g0(256);
                        break;
                    case 1:
                        x96 x96Var2 = new x96();
                        eVar2.presentFragment(x96Var2);
                        x96Var2.h0(360928);
                        x96Var2.g0(32768);
                        break;
                    case 2:
                        x96 x96Var3 = new x96();
                        eVar2.presentFragment(x96Var3);
                        x96Var3.g0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        x96 x96Var4 = new x96();
                        eVar2.presentFragment(x96Var4);
                        x96Var4.g0(1024);
                        break;
                    case 5:
                        x96 x96Var5 = new x96();
                        eVar2.presentFragment(x96Var5);
                        x96Var5.g0(2048);
                        break;
                    case 6:
                        x96 x96Var6 = new x96();
                        eVar2.presentFragment(x96Var6);
                        while (true) {
                            ArrayList arrayList = x96Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((r96) arrayList.get(i)).f) {
                                x96Var6.b.k1(new ri(x96Var6, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        yte yteVar = new yte();
                        yteVar.n = (byte) 4;
                        yteVar.j0();
                        eVar2.presentFragment(yteVar);
                        break;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 11:
                        eVar2.showDialog(sk.R(eVar2, null));
                        break;
                    case 12:
                        i4h.u(eVar2.getParentActivity(), md6.M0(2131743591, null));
                        break;
                    case 13:
                        i4h.u(eVar2.getParentActivity(), md6.M0(2131746314, null));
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
                        x96 x96Var7 = new x96();
                        eVar2.presentFragment(x96Var7);
                        x96Var7.h0(3);
                        x96Var7.g0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        up8 up8Var = new up8();
                        up8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(up8Var);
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
        zt8Var149.h = "tg://settings/power-saving/gifs";
        final byte b116 = 6;
        zt8 zt8Var150 = new zt8(914, md6.L0(2131748482), md6.L0(2131746599), R.drawable.msg2_battery, new Runnable() { // from class: vt8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b116;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        x96 x96Var = new x96();
                        eVar2.presentFragment(x96Var);
                        x96Var.h0(360928);
                        x96Var.g0(256);
                        break;
                    case 1:
                        x96 x96Var2 = new x96();
                        eVar2.presentFragment(x96Var2);
                        x96Var2.h0(360928);
                        x96Var2.g0(32768);
                        break;
                    case 2:
                        x96 x96Var3 = new x96();
                        eVar2.presentFragment(x96Var3);
                        x96Var3.g0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        x96 x96Var4 = new x96();
                        eVar2.presentFragment(x96Var4);
                        x96Var4.g0(1024);
                        break;
                    case 5:
                        x96 x96Var5 = new x96();
                        eVar2.presentFragment(x96Var5);
                        x96Var5.g0(2048);
                        break;
                    case 6:
                        x96 x96Var6 = new x96();
                        eVar2.presentFragment(x96Var6);
                        while (true) {
                            ArrayList arrayList = x96Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((r96) arrayList.get(i)).f) {
                                x96Var6.b.k1(new ri(x96Var6, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        yte yteVar = new yte();
                        yteVar.n = (byte) 4;
                        yteVar.j0();
                        eVar2.presentFragment(yteVar);
                        break;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 11:
                        eVar2.showDialog(sk.R(eVar2, null));
                        break;
                    case 12:
                        i4h.u(eVar2.getParentActivity(), md6.M0(2131743591, null));
                        break;
                    case 13:
                        i4h.u(eVar2.getParentActivity(), md6.M0(2131746314, null));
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
                        x96 x96Var7 = new x96();
                        eVar2.presentFragment(x96Var7);
                        x96Var7.h0(3);
                        x96Var7.g0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        up8 up8Var = new up8();
                        up8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(up8Var);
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
        zt8Var150.h = "tg://settings/power-saving/transitions";
        final byte b117 = 7;
        zt8 zt8Var151 = new zt8(400, md6.L0(2131748696), R.drawable.msg2_language, new Runnable() { // from class: vt8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b117;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        x96 x96Var = new x96();
                        eVar2.presentFragment(x96Var);
                        x96Var.h0(360928);
                        x96Var.g0(256);
                        break;
                    case 1:
                        x96 x96Var2 = new x96();
                        eVar2.presentFragment(x96Var2);
                        x96Var2.h0(360928);
                        x96Var2.g0(32768);
                        break;
                    case 2:
                        x96 x96Var3 = new x96();
                        eVar2.presentFragment(x96Var3);
                        x96Var3.g0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        x96 x96Var4 = new x96();
                        eVar2.presentFragment(x96Var4);
                        x96Var4.g0(1024);
                        break;
                    case 5:
                        x96 x96Var5 = new x96();
                        eVar2.presentFragment(x96Var5);
                        x96Var5.g0(2048);
                        break;
                    case 6:
                        x96 x96Var6 = new x96();
                        eVar2.presentFragment(x96Var6);
                        while (true) {
                            ArrayList arrayList = x96Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((r96) arrayList.get(i)).f) {
                                x96Var6.b.k1(new ri(x96Var6, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        yte yteVar = new yte();
                        yteVar.n = (byte) 4;
                        yteVar.j0();
                        eVar2.presentFragment(yteVar);
                        break;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 11:
                        eVar2.showDialog(sk.R(eVar2, null));
                        break;
                    case 12:
                        i4h.u(eVar2.getParentActivity(), md6.M0(2131743591, null));
                        break;
                    case 13:
                        i4h.u(eVar2.getParentActivity(), md6.M0(2131746314, null));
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
                        x96 x96Var7 = new x96();
                        eVar2.presentFragment(x96Var7);
                        x96Var7.h0(3);
                        x96Var7.g0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        up8 up8Var = new up8();
                        up8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(up8Var);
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
        zt8Var151.h = "tg://settings/language";
        final byte b118 = 8;
        zt8 zt8Var152 = new zt8(405, md6.L0(2131744850), md6.L0(2131748696), R.drawable.msg2_language, new Runnable() { // from class: vt8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b118;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        x96 x96Var = new x96();
                        eVar2.presentFragment(x96Var);
                        x96Var.h0(360928);
                        x96Var.g0(256);
                        break;
                    case 1:
                        x96 x96Var2 = new x96();
                        eVar2.presentFragment(x96Var2);
                        x96Var2.h0(360928);
                        x96Var2.g0(32768);
                        break;
                    case 2:
                        x96 x96Var3 = new x96();
                        eVar2.presentFragment(x96Var3);
                        x96Var3.g0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        x96 x96Var4 = new x96();
                        eVar2.presentFragment(x96Var4);
                        x96Var4.g0(1024);
                        break;
                    case 5:
                        x96 x96Var5 = new x96();
                        eVar2.presentFragment(x96Var5);
                        x96Var5.g0(2048);
                        break;
                    case 6:
                        x96 x96Var6 = new x96();
                        eVar2.presentFragment(x96Var6);
                        while (true) {
                            ArrayList arrayList = x96Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((r96) arrayList.get(i)).f) {
                                x96Var6.b.k1(new ri(x96Var6, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        yte yteVar = new yte();
                        yteVar.n = (byte) 4;
                        yteVar.j0();
                        eVar2.presentFragment(yteVar);
                        break;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 11:
                        eVar2.showDialog(sk.R(eVar2, null));
                        break;
                    case 12:
                        i4h.u(eVar2.getParentActivity(), md6.M0(2131743591, null));
                        break;
                    case 13:
                        i4h.u(eVar2.getParentActivity(), md6.M0(2131746314, null));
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
                        x96 x96Var7 = new x96();
                        eVar2.presentFragment(x96Var7);
                        x96Var7.h0(3);
                        x96Var7.g0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        up8 up8Var = new up8();
                        up8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(up8Var);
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
        zt8Var152.h = "tg://settings/language/show-button";
        if (rd7.w1(currentAccount).o4.w()) {
            final byte b119 = 10;
            zt8 zt8Var153 = new zt8(406, md6.L0(2131751281), md6.L0(2131748696), R.drawable.msg2_language, new Runnable() { // from class: vt8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b522 = b119;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b522) {
                        case 0:
                            x96 x96Var = new x96();
                            eVar2.presentFragment(x96Var);
                            x96Var.h0(360928);
                            x96Var.g0(256);
                            break;
                        case 1:
                            x96 x96Var2 = new x96();
                            eVar2.presentFragment(x96Var2);
                            x96Var2.h0(360928);
                            x96Var2.g0(32768);
                            break;
                        case 2:
                            x96 x96Var3 = new x96();
                            eVar2.presentFragment(x96Var3);
                            x96Var3.g0(512);
                            break;
                        case 3:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 4:
                            x96 x96Var4 = new x96();
                            eVar2.presentFragment(x96Var4);
                            x96Var4.g0(1024);
                            break;
                        case 5:
                            x96 x96Var5 = new x96();
                            eVar2.presentFragment(x96Var5);
                            x96Var5.g0(2048);
                            break;
                        case 6:
                            x96 x96Var6 = new x96();
                            eVar2.presentFragment(x96Var6);
                            while (true) {
                                ArrayList arrayList = x96Var6.s;
                                if (i >= arrayList.size()) {
                                    break;
                                } else if (((r96) arrayList.get(i)).f) {
                                    x96Var6.b.k1(new ri(x96Var6, i, (byte) 11));
                                    break;
                                } else {
                                    i++;
                                }
                            }
                        case 7:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            break;
                        case 8:
                            yte yteVar = new yte();
                            yteVar.n = (byte) 4;
                            yteVar.j0();
                            eVar2.presentFragment(yteVar);
                            break;
                        case 9:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 10:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            break;
                        case 11:
                            eVar2.showDialog(sk.R(eVar2, null));
                            break;
                        case 12:
                            i4h.u(eVar2.getParentActivity(), md6.M0(2131743591, null));
                            break;
                        case 13:
                            i4h.u(eVar2.getParentActivity(), md6.M0(2131746314, null));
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
                            x96 x96Var7 = new x96();
                            eVar2.presentFragment(x96Var7);
                            x96Var7.h0(3);
                            x96Var7.g0(2);
                            break;
                        case 20:
                            eVar2.presentFragment(new x8(3));
                            break;
                        case 21:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            break;
                        case 22:
                            up8 up8Var = new up8();
                            up8Var.getMessagesController().H0(true);
                            eVar2.presentFragment(up8Var);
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
            zt8Var153.h = "tg://settings/language/do-not-translate";
            zt8Var43 = zt8Var153;
        }
        final byte b120 = 11;
        zt8 zt8Var154 = new zt8(402, md6.L0(2131753939), md6.L0(2131745002), R.drawable.msg2_help, new Runnable() { // from class: vt8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b120;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        x96 x96Var = new x96();
                        eVar2.presentFragment(x96Var);
                        x96Var.h0(360928);
                        x96Var.g0(256);
                        break;
                    case 1:
                        x96 x96Var2 = new x96();
                        eVar2.presentFragment(x96Var2);
                        x96Var2.h0(360928);
                        x96Var2.g0(32768);
                        break;
                    case 2:
                        x96 x96Var3 = new x96();
                        eVar2.presentFragment(x96Var3);
                        x96Var3.g0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        x96 x96Var4 = new x96();
                        eVar2.presentFragment(x96Var4);
                        x96Var4.g0(1024);
                        break;
                    case 5:
                        x96 x96Var5 = new x96();
                        eVar2.presentFragment(x96Var5);
                        x96Var5.g0(2048);
                        break;
                    case 6:
                        x96 x96Var6 = new x96();
                        eVar2.presentFragment(x96Var6);
                        while (true) {
                            ArrayList arrayList = x96Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((r96) arrayList.get(i)).f) {
                                x96Var6.b.k1(new ri(x96Var6, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        yte yteVar = new yte();
                        yteVar.n = (byte) 4;
                        yteVar.j0();
                        eVar2.presentFragment(yteVar);
                        break;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 11:
                        eVar2.showDialog(sk.R(eVar2, null));
                        break;
                    case 12:
                        i4h.u(eVar2.getParentActivity(), md6.M0(2131743591, null));
                        break;
                    case 13:
                        i4h.u(eVar2.getParentActivity(), md6.M0(2131746314, null));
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
                        x96 x96Var7 = new x96();
                        eVar2.presentFragment(x96Var7);
                        x96Var7.h0(3);
                        x96Var7.g0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        up8 up8Var = new up8();
                        up8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(up8Var);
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
        zt8Var154.h = "tg://settings/ask-question";
        final byte b121 = 12;
        zt8 zt8Var155 = new zt8(403, md6.L0(2131743593), md6.L0(2131745002), R.drawable.msg2_help, new Runnable() { // from class: vt8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b121;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        x96 x96Var = new x96();
                        eVar2.presentFragment(x96Var);
                        x96Var.h0(360928);
                        x96Var.g0(256);
                        break;
                    case 1:
                        x96 x96Var2 = new x96();
                        eVar2.presentFragment(x96Var2);
                        x96Var2.h0(360928);
                        x96Var2.g0(32768);
                        break;
                    case 2:
                        x96 x96Var3 = new x96();
                        eVar2.presentFragment(x96Var3);
                        x96Var3.g0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        x96 x96Var4 = new x96();
                        eVar2.presentFragment(x96Var4);
                        x96Var4.g0(1024);
                        break;
                    case 5:
                        x96 x96Var5 = new x96();
                        eVar2.presentFragment(x96Var5);
                        x96Var5.g0(2048);
                        break;
                    case 6:
                        x96 x96Var6 = new x96();
                        eVar2.presentFragment(x96Var6);
                        while (true) {
                            ArrayList arrayList = x96Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((r96) arrayList.get(i)).f) {
                                x96Var6.b.k1(new ri(x96Var6, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        yte yteVar = new yte();
                        yteVar.n = (byte) 4;
                        yteVar.j0();
                        eVar2.presentFragment(yteVar);
                        break;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 11:
                        eVar2.showDialog(sk.R(eVar2, null));
                        break;
                    case 12:
                        i4h.u(eVar2.getParentActivity(), md6.M0(2131743591, null));
                        break;
                    case 13:
                        i4h.u(eVar2.getParentActivity(), md6.M0(2131746314, null));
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
                        x96 x96Var7 = new x96();
                        eVar2.presentFragment(x96Var7);
                        x96Var7.h0(3);
                        x96Var7.g0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        up8 up8Var = new up8();
                        up8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(up8Var);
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
        zt8Var155.h = "tg://settings/faq";
        final byte b122 = 13;
        zt8 zt8Var156 = new zt8(404, md6.L0(2131746316), md6.L0(2131745002), R.drawable.msg2_help, new Runnable() { // from class: vt8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b122;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        x96 x96Var = new x96();
                        eVar2.presentFragment(x96Var);
                        x96Var.h0(360928);
                        x96Var.g0(256);
                        break;
                    case 1:
                        x96 x96Var2 = new x96();
                        eVar2.presentFragment(x96Var2);
                        x96Var2.h0(360928);
                        x96Var2.g0(32768);
                        break;
                    case 2:
                        x96 x96Var3 = new x96();
                        eVar2.presentFragment(x96Var3);
                        x96Var3.g0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        x96 x96Var4 = new x96();
                        eVar2.presentFragment(x96Var4);
                        x96Var4.g0(1024);
                        break;
                    case 5:
                        x96 x96Var5 = new x96();
                        eVar2.presentFragment(x96Var5);
                        x96Var5.g0(2048);
                        break;
                    case 6:
                        x96 x96Var6 = new x96();
                        eVar2.presentFragment(x96Var6);
                        while (true) {
                            ArrayList arrayList = x96Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((r96) arrayList.get(i)).f) {
                                x96Var6.b.k1(new ri(x96Var6, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        yte yteVar = new yte();
                        yteVar.n = (byte) 4;
                        yteVar.j0();
                        eVar2.presentFragment(yteVar);
                        break;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 10:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 11:
                        eVar2.showDialog(sk.R(eVar2, null));
                        break;
                    case 12:
                        i4h.u(eVar2.getParentActivity(), md6.M0(2131743591, null));
                        break;
                    case 13:
                        i4h.u(eVar2.getParentActivity(), md6.M0(2131746314, null));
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
                        x96 x96Var7 = new x96();
                        eVar2.presentFragment(x96Var7);
                        x96Var7.h0(3);
                        x96Var7.g0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new x8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        up8 up8Var = new up8();
                        up8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(up8Var);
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
        zt8Var156.h = "tg://settings/privacy-policy";
        return new zt8[]{zt8Var23, zt8Var24, zt8Var25, zt8Var26, zt8Var27, zt8Var28, zt8Var29, zt8Var30, zt8Var31, zt8Var32, zt8Var33, zt8Var34, zt8Var35, zt8Var36, zt8Var37, zt8Var38, zt8Var39, zt8Var, zt8Var41, zt8Var42, zt8Var2, zt8Var44, zt8Var45, zt8Var46, zt8Var47, zt8Var48, zt8Var49, zt8Var50, zt8Var51, zt8Var52, zt8Var3, zt8Var4, zt8Var54, zt8Var55, zt8Var56, zt8Var57, zt8Var58, zt8Var59, zt8Var60, zt8Var61, zt8Var62, zt8Var63, zt8Var64, zt8Var65, zt8Var66, zt8Var67, zt8Var68, zt8Var69, zt8Var70, zt8Var71, zt8Var72, zt8Var73, zt8Var74, zt8Var75, zt8Var76, zt8Var77, zt8Var78, zt8Var79, zt8Var80, zt8Var81, zt8Var82, zt8Var83, zt8Var84, zt8Var85, zt8Var86, zt8Var87, zt8Var88, zt8Var89, zt8Var90, zt8Var91, zt8Var92, zt8Var93, zt8Var94, zt8Var95, zt8Var96, zt8Var97, zt8Var98, zt8Var99, zt8Var100, zt8Var101, zt8Var102, zt8Var103, zt8Var104, zt8Var105, zt8Var106, zt8Var107, zt8Var108, zt8Var109, zt8Var110, zt8Var111, zt8Var112, zt8Var113, zt8Var114, zt8Var115, zt8Var116, zt8Var117, zt8Var118, zt8Var119, zt8Var120, zt8Var121, zt8Var122, zt8Var6, zt8Var124, zt8Var7, zt8Var126, zt8Var8, zt8Var128, zt8Var129, zt8Var130, zt8Var131, zt8Var5, zt8Var9, zt8Var133, zt8Var10, zt8Var11, zt8Var12, zt8Var13, zt8Var14, zt8Var15, zt8Var16, zt8Var17, zt8Var18, zt8Var19, zt8Var20, zt8Var21, zt8Var134, zt8Var135, zt8Var136, zt8Var137, zt8Var138, zt8Var139, zt8Var140, zt8Var141, zt8Var142, zt8Var143, zt8Var144, zt8Var145, zt8Var22, zt8Var146, zt8Var147, zt8Var148, zt8Var149, zt8Var150, zt8Var151, zt8Var152, zt8Var43, zt8Var154, zt8Var155, zt8Var156};
    }

    @Override // z79
    public final boolean D(z89 z89Var) {
        return z89Var.f == 0;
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
            vd4.w(1, arrayList);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Object obj2 = arrayList.get(i);
            if (obj2 instanceof zt8) {
                ((zt8) obj2).g = i;
            } else if (obj2 instanceof ed7) {
                ((ed7) obj2).d = i;
            }
            linkedHashSet.add(obj2.toString());
        }
        rd7.g1().edit().putStringSet("settingsSearchRecent2", linkedHashSet).commit();
    }

    public final void H() {
        int i = this.f;
        xcd xcdVar = rd7.w1(i).o2;
        this.I = xcdVar;
        if (xcdVar != null) {
            this.d.addAll(rd7.w1(i).n2);
        }
        if (this.I != null || this.J) {
            return;
        }
        this.J = true;
        uce uceVar = new uce();
        uceVar.url = md6.M0(2131743591, null);
        uceVar.hash = 0;
        ConnectionsManager.getInstance(i).sendRequest(uceVar, new df5(this, (byte) 20));
    }

    public final void J(String str) {
        this.H = str;
        if (this.y != null) {
            Utilities.g.a(this.y);
            this.y = null;
        }
        if (!TextUtils.isEmpty(str)) {
            kp3 kp3Var = Utilities.g;
            xo8 xo8Var = new xo8(this, str, (byte) 23);
            this.y = xo8Var;
            kp3Var.c(xo8Var, 300L);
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
                ((ProfileActivity) this.e).S.d.setText(md6.M0(2131745000, null));
            } catch (Exception e) {
                xc4.g(e, true);
            }
        }
        f();
    }

    public final void K() {
        String[] strArr;
        zt8 zt8Var;
        HashMap hashMap = new HashMap();
        int i = 0;
        while (true) {
            zt8[] zt8VarArr = this.c;
            if (i >= zt8VarArr.length) {
                break;
            }
            zt8 zt8Var2 = zt8VarArr[i];
            if (zt8Var2 != null) {
                hashMap.put(Integer.valueOf(zt8Var2.f), this.c[i]);
            }
            i++;
        }
        Set<String> stringSet = rd7.g1().getStringSet("settingsSearchRecent2", null);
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
                        ed7 ed7Var = new ed7(readString, strArr, serializedData.readString(false));
                        ed7Var.d = readInt32;
                        arrayList.add(ed7Var);
                    } else if (readInt322 == 1 && (zt8Var = (zt8) hashMap.get(Integer.valueOf(serializedData.readInt32(false)))) != null && G(this.f, zt8Var.f)) {
                        zt8Var.g = readInt32;
                        arrayList.add(zt8Var);
                    }
                } catch (Exception unused) {
                }
            }
        }
        Collections.sort(arrayList, new pe7(this, (byte) 16));
    }

    @Override // d89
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

    @Override // d89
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

    @Override // d89
    public final void t(z89 z89Var, int i) {
        int i2 = z89Var.f;
        View view = z89Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                ((u85) view).setText(md6.M0(2131745005, null));
                return;
            } else {
                if (i2 == 2) {
                    ((bh5) view).setText(md6.M0(2131744992, null));
                    return;
                }
                return;
            }
        }
        iba ibaVar = (iba) view;
        if (this.x) {
            int size = this.r.size();
            ArrayList arrayList = this.r;
            if (i >= size) {
                int l = sr2.l(1, i, arrayList);
                ibaVar.a((CharSequence) this.n.get(this.r.size() + l), ((ed7) this.s.get(l)).b, true, l < this.r.size() - 1);
                return;
            } else {
                zt8 zt8Var = (zt8) arrayList.get(i);
                zt8 zt8Var2 = i > 0 ? (zt8) this.r.get(i - 1) : null;
                ibaVar.b((CharSequence) this.n.get(i), zt8Var.d, (zt8Var2 == null || zt8Var2.e != zt8Var.e) ? zt8Var.e : 0, i < this.r.size() - 1);
                return;
            }
        }
        ArrayList arrayList2 = this.w;
        if (!arrayList2.isEmpty()) {
            i--;
        }
        if (i >= arrayList2.size()) {
            int l2 = sr2.l(1, i, arrayList2);
            ed7 ed7Var = (ed7) this.d.get(l2);
            ibaVar.a(ed7Var.a, ed7Var.b, true, l2 < arrayList2.size() - 1);
            return;
        }
        Object obj = arrayList2.get(i);
        if (obj instanceof zt8) {
            zt8 zt8Var3 = (zt8) obj;
            ibaVar.a(zt8Var3.a, zt8Var3.d, false, i < arrayList2.size() - 1);
        } else if (obj instanceof ed7) {
            ed7 ed7Var2 = (ed7) obj;
            ibaVar.a(ed7Var2.a, ed7Var2.b, true, i < arrayList2.size() - 1);
        }
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        Context context = this.h;
        View bh5Var = i != 0 ? i != 1 ? new bh5(context, 16) : new u85(context, null) : new iba(context);
        bh5Var.setLayoutParams(new l89(-1, -2));
        return new k79(bh5Var);
    }
}
