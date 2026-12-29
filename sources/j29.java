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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class j29 extends bh9 {
    public String H;
    public d5d I;
    public boolean J;
    public i29[] c;
    public final e e;
    public final int f;
    public final Context h;
    public boolean x;
    public zw8 y;
    public final ArrayList d = new ArrayList();
    public ArrayList n = new ArrayList();
    public ArrayList r = new ArrayList();
    public ArrayList s = new ArrayList();
    public final ArrayList w = new ArrayList();

    public j29(e eVar, Context context) {
        this.e = eVar;
        this.f = eVar.getCurrentAccount();
        this.h = context;
        this.c = I(eVar);
        K();
    }

    public static boolean F(int i, int i2) {
        if (!mk7.w1(i).R3() || t9f.h(i).p()) {
            return i2 == -1 || mk7.w1(i).J0.get(i2, -1) != -1;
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

    public static i29[] I(final e eVar) {
        i29 i29Var;
        i29 i29Var2;
        i29 i29Var3;
        i29 i29Var4;
        i29 i29Var5;
        i29 i29Var6;
        i29 i29Var7;
        i29 i29Var8;
        i29 i29Var9;
        final byte b;
        i29 i29Var10;
        final byte b2;
        i29 i29Var11;
        i29 i29Var12;
        i29 i29Var13;
        i29 i29Var14;
        i29 i29Var15;
        i29 i29Var16;
        i29 i29Var17;
        i29 i29Var18;
        i29 i29Var19;
        i29 i29Var20;
        i29 i29Var21;
        i29 i29Var22;
        final int currentAccount = eVar.getCurrentAccount();
        final byte b3 = 21;
        i29 i29Var23 = new i29(500, fj6.L0(2131751187), 0, new zw8(eVar, eVar.getResourceProvider(), b3));
        final byte b4 = 20;
        i29 i29Var24 = new i29(501, fj6.L0(2131752480), 0, new Runnable() { // from class: e29
            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b4;
                int i = 0;
                e eVar2 = eVar;
                switch (b5) {
                    case 0:
                        of6 of6Var = new of6();
                        eVar2.presentFragment(of6Var);
                        of6Var.j0(360928);
                        of6Var.i0(256);
                        break;
                    case 1:
                        of6 of6Var2 = new of6();
                        eVar2.presentFragment(of6Var2);
                        of6Var2.j0(360928);
                        of6Var2.i0(32768);
                        break;
                    case 2:
                        of6 of6Var3 = new of6();
                        eVar2.presentFragment(of6Var3);
                        of6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        of6 of6Var4 = new of6();
                        eVar2.presentFragment(of6Var4);
                        of6Var4.i0(1024);
                        break;
                    case 5:
                        of6 of6Var5 = new of6();
                        eVar2.presentFragment(of6Var5);
                        of6Var5.i0(2048);
                        break;
                    case 6:
                        of6 of6Var6 = new of6();
                        eVar2.presentFragment(of6Var6);
                        while (true) {
                            ArrayList arrayList = of6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((if6) arrayList.get(i)).f) {
                                of6Var6.b.k1(new oi(of6Var6, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        ske skeVar = new ske();
                        skeVar.n = (byte) 4;
                        skeVar.l0();
                        eVar2.presentFragment(skeVar);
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
                        f21.u(eVar2.getParentActivity(), fj6.M0(2131743655, null));
                        break;
                    case 13:
                        f21.u(eVar2.getParentActivity(), fj6.M0(2131746314, null));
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
                        of6 of6Var7 = new of6();
                        eVar2.presentFragment(of6Var7);
                        of6Var7.j0(3);
                        of6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        xx8 xx8Var = new xx8();
                        xx8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(xx8Var);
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
        i29Var24.h = "tg://settings/edit/change-number";
        final byte b5 = 2;
        i29 i29Var25 = new i29(502, fj6.L0(2131754461), 0, new Runnable() { // from class: g29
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
                        eVar2.presentFragment(new t81());
                        return;
                    case 20:
                        eVar2.presentFragment(new t81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new t81());
                        return;
                    case 23:
                        eVar2.presentFragment(new t81());
                        return;
                    case 24:
                        eVar2.presentFragment(new bb3());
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
                    } else if (t9f.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new kp6(i));
                }
            }
        });
        i29Var25.h = "tg://settings/edit/add-account";
        final byte b6 = 13;
        i29 i29Var26 = new i29(1, fj6.L0(2131747454), R.drawable.msg_notifications, new Runnable() { // from class: g29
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
                        eVar2.presentFragment(new t81());
                        return;
                    case 20:
                        eVar2.presentFragment(new t81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new t81());
                        return;
                    case 23:
                        eVar2.presentFragment(new t81());
                        return;
                    case 24:
                        eVar2.presentFragment(new bb3());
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
                    } else if (t9f.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new kp6(i));
                }
            }
        });
        i29Var26.h = "tg://settings/notifications";
        final byte b7 = 25;
        i29 i29Var27 = new i29(2, fj6.L0(2131747410), fj6.L0(2131747454), R.drawable.msg_notifications, new Runnable() { // from class: g29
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
                        eVar2.presentFragment(new t81());
                        return;
                    case 20:
                        eVar2.presentFragment(new t81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new t81());
                        return;
                    case 23:
                        eVar2.presentFragment(new t81());
                        return;
                    case 24:
                        eVar2.presentFragment(new bb3());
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
                    } else if (t9f.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new kp6(i));
                }
            }
        });
        i29Var27.h = "tg://settings/notifications/private-chats";
        i29 i29Var28 = new i29(3, fj6.L0(2131747439), fj6.L0(2131747454), R.drawable.msg_notifications, new xh0(eVar, (byte) 11));
        i29Var28.h = "tg://settings/notifications/groups";
        i29 i29Var29 = new i29(4, fj6.L0(2131747453), fj6.L0(2131747454), R.drawable.msg_notifications, new xh0(eVar, (byte) 23));
        i29Var29.h = "tg://settings/notifications/channels";
        final byte b8 = 5;
        i29 i29Var30 = new i29(5, fj6.L0(2131742689), "callsSectionRow", fj6.L0(2131747454), R.drawable.msg_notifications, new Runnable() { // from class: c29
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
                        mob.t(0, eVar2);
                        break;
                    case 3:
                        mob.t(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new sya());
                        break;
                    case 15:
                        eVar2.presentFragment(new sya());
                        break;
                    case 16:
                        eVar2.presentFragment(new sya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        sya syaVar = new sya();
                        syaVar.w = (byte) 6;
                        syaVar.p0();
                        eVar2.presentFragment(syaVar);
                        break;
                    case 19:
                        sya syaVar2 = new sya();
                        syaVar2.w = (byte) 2;
                        syaVar2.p0();
                        eVar2.presentFragment(syaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        sya syaVar3 = new sya();
                        syaVar3.w = (byte) 1;
                        syaVar3.p0();
                        eVar2.presentFragment(syaVar3);
                        break;
                    case 22:
                        sya syaVar4 = new sya();
                        syaVar4.w = (byte) 4;
                        syaVar4.p0();
                        eVar2.presentFragment(syaVar4);
                        break;
                    case 23:
                        sya syaVar5 = new sya();
                        syaVar5.w = (byte) 3;
                        syaVar5.p0();
                        eVar2.presentFragment(syaVar5);
                        break;
                    case 24:
                        sya syaVar6 = new sya();
                        syaVar6.w = (byte) 10;
                        syaVar6.p0();
                        eVar2.presentFragment(syaVar6);
                        break;
                    case 25:
                        sya syaVar7 = new sya();
                        syaVar7.w = (byte) 11;
                        syaVar7.p0();
                        eVar2.presentFragment(syaVar7);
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
        i29 i29Var31 = new i29(6, fj6.L0(2131753687), "badgeNumberSection", fj6.L0(2131747454), R.drawable.msg_notifications, new Runnable() { // from class: c29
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
                        mob.t(0, eVar2);
                        break;
                    case 3:
                        mob.t(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new sya());
                        break;
                    case 15:
                        eVar2.presentFragment(new sya());
                        break;
                    case 16:
                        eVar2.presentFragment(new sya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        sya syaVar = new sya();
                        syaVar.w = (byte) 6;
                        syaVar.p0();
                        eVar2.presentFragment(syaVar);
                        break;
                    case 19:
                        sya syaVar2 = new sya();
                        syaVar2.w = (byte) 2;
                        syaVar2.p0();
                        eVar2.presentFragment(syaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        sya syaVar3 = new sya();
                        syaVar3.w = (byte) 1;
                        syaVar3.p0();
                        eVar2.presentFragment(syaVar3);
                        break;
                    case 22:
                        sya syaVar4 = new sya();
                        syaVar4.w = (byte) 4;
                        syaVar4.p0();
                        eVar2.presentFragment(syaVar4);
                        break;
                    case 23:
                        sya syaVar5 = new sya();
                        syaVar5.w = (byte) 3;
                        syaVar5.p0();
                        eVar2.presentFragment(syaVar5);
                        break;
                    case 24:
                        sya syaVar6 = new sya();
                        syaVar6.w = (byte) 10;
                        syaVar6.p0();
                        eVar2.presentFragment(syaVar6);
                        break;
                    case 25:
                        sya syaVar7 = new sya();
                        syaVar7.w = (byte) 11;
                        syaVar7.p0();
                        eVar2.presentFragment(syaVar7);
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
        i29 i29Var32 = new i29(7, fj6.L0(2131748861), "inappSectionRow", fj6.L0(2131747454), R.drawable.msg_notifications, new Runnable() { // from class: c29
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
                        mob.t(0, eVar2);
                        break;
                    case 3:
                        mob.t(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new sya());
                        break;
                    case 15:
                        eVar2.presentFragment(new sya());
                        break;
                    case 16:
                        eVar2.presentFragment(new sya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        sya syaVar = new sya();
                        syaVar.w = (byte) 6;
                        syaVar.p0();
                        eVar2.presentFragment(syaVar);
                        break;
                    case 19:
                        sya syaVar2 = new sya();
                        syaVar2.w = (byte) 2;
                        syaVar2.p0();
                        eVar2.presentFragment(syaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        sya syaVar3 = new sya();
                        syaVar3.w = (byte) 1;
                        syaVar3.p0();
                        eVar2.presentFragment(syaVar3);
                        break;
                    case 22:
                        sya syaVar4 = new sya();
                        syaVar4.w = (byte) 4;
                        syaVar4.p0();
                        eVar2.presentFragment(syaVar4);
                        break;
                    case 23:
                        sya syaVar5 = new sya();
                        syaVar5.w = (byte) 3;
                        syaVar5.p0();
                        eVar2.presentFragment(syaVar5);
                        break;
                    case 24:
                        sya syaVar6 = new sya();
                        syaVar6.w = (byte) 10;
                        syaVar6.p0();
                        eVar2.presentFragment(syaVar6);
                        break;
                    case 25:
                        sya syaVar7 = new sya();
                        syaVar7.w = (byte) 11;
                        syaVar7.p0();
                        eVar2.presentFragment(syaVar7);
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
        i29 i29Var33 = new i29(8, fj6.L0(2131751713), "contactJoinedRow", fj6.L0(2131747454), R.drawable.msg_notifications, new xh0(eVar, (byte) 28));
        i29Var33.h = "tg://settings/notifications/new-contacts";
        final byte b11 = 9;
        i29 i29Var34 = new i29(9, fj6.L0(2131746759), "pinnedMessageRow", fj6.L0(2131747454), R.drawable.msg_notifications, new Runnable() { // from class: d29
            @Override // java.lang.Runnable
            public final void run() {
                byte b12 = b11;
                e eVar2 = eVar;
                switch (b12) {
                    case 0:
                        dv8 dv8Var = new dv8(eVar2, 0, false);
                        dv8Var.B0();
                        eVar2.showDialog(dv8Var);
                        break;
                    case 1:
                        dv8 dv8Var2 = new dv8(eVar2, 11, false);
                        dv8Var2.B0();
                        eVar2.showDialog(dv8Var2);
                        break;
                    case 2:
                        dv8 dv8Var3 = new dv8(eVar2, 1, false);
                        dv8Var3.B0();
                        eVar2.showDialog(dv8Var3);
                        break;
                    case 3:
                        dv8 dv8Var4 = new dv8(eVar2, 2, false);
                        dv8Var4.B0();
                        eVar2.showDialog(dv8Var4);
                        break;
                    case 4:
                        dv8 dv8Var5 = new dv8(eVar2, 8, false);
                        dv8Var5.B0();
                        eVar2.showDialog(dv8Var5);
                        break;
                    case 5:
                        dv8 dv8Var6 = new dv8(eVar2, 3, false);
                        dv8Var6.B0();
                        eVar2.showDialog(dv8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        dv8 dv8Var7 = new dv8(eVar2, 4, false);
                        dv8Var7.B0();
                        eVar2.showDialog(dv8Var7);
                        break;
                    case 8:
                        dv8 dv8Var8 = new dv8(eVar2, 5, false);
                        dv8Var8.B0();
                        eVar2.showDialog(dv8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        dv8 dv8Var9 = new dv8(eVar2, 9, false);
                        dv8Var9.B0();
                        eVar2.showDialog(dv8Var9);
                        break;
                    case 11:
                        dv8 dv8Var10 = new dv8(eVar2, 6, false);
                        dv8Var10.B0();
                        eVar2.showDialog(dv8Var10);
                        break;
                    case 12:
                        dv8 dv8Var11 = new dv8(eVar2, 7, false);
                        dv8Var11.B0();
                        eVar2.showDialog(dv8Var11);
                        break;
                    case 13:
                        dv8 dv8Var12 = new dv8(eVar2, 10, false);
                        dv8Var12.B0();
                        eVar2.showDialog(dv8Var12);
                        break;
                    case 14:
                        dv8 dv8Var13 = new dv8(eVar2, 12, false);
                        dv8Var13.B0();
                        eVar2.showDialog(dv8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new of6());
                        break;
                    case 16:
                        of6 of6Var = new of6();
                        eVar2.presentFragment(of6Var);
                        of6Var.i0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new st(0));
                        break;
                    case 18:
                        of6 of6Var2 = new of6();
                        eVar2.presentFragment(of6Var2);
                        of6Var2.j0(3);
                        of6Var2.i0(1);
                        break;
                    case 19:
                        of6 of6Var3 = new of6();
                        eVar2.presentFragment(of6Var3);
                        of6Var3.j0(3);
                        of6Var3.i0(2);
                        break;
                    case 20:
                        of6 of6Var4 = new of6();
                        eVar2.presentFragment(of6Var4);
                        of6Var4.i0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        of6 of6Var5 = new of6();
                        eVar2.presentFragment(of6Var5);
                        of6Var5.j0(28700);
                        of6Var5.i0(16388);
                        break;
                    case 23:
                        of6 of6Var6 = new of6();
                        eVar2.presentFragment(of6Var6);
                        of6Var6.j0(28700);
                        of6Var6.i0(8200);
                        break;
                    case 24:
                        of6 of6Var7 = new of6();
                        eVar2.presentFragment(of6Var7);
                        of6Var7.j0(28700);
                        of6Var7.i0(4112);
                        break;
                    case 25:
                        of6 of6Var8 = new of6();
                        eVar2.presentFragment(of6Var8);
                        of6Var8.i0(360928);
                        break;
                    case 26:
                        of6 of6Var9 = new of6();
                        eVar2.presentFragment(of6Var9);
                        of6Var9.j0(360928);
                        of6Var9.i0(32);
                        break;
                    case 27:
                        of6 of6Var10 = new of6();
                        eVar2.presentFragment(of6Var10);
                        of6Var10.j0(360928);
                        of6Var10.i0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new st(1));
                        break;
                    default:
                        of6 of6Var11 = new of6();
                        eVar2.presentFragment(of6Var11);
                        of6Var11.j0(360928);
                        of6Var11.i0(128);
                        break;
                }
            }
        });
        i29Var34.h = "tg://settings/notifications/pinned-messages";
        i29 i29Var35 = new i29(10, fj6.L0(2131745640), "resetNotificationsRow", fj6.L0(2131747454), R.drawable.msg_notifications, new Runnable() { // from class: d29
            @Override // java.lang.Runnable
            public final void run() {
                byte b12 = b3;
                e eVar2 = eVar;
                switch (b12) {
                    case 0:
                        dv8 dv8Var = new dv8(eVar2, 0, false);
                        dv8Var.B0();
                        eVar2.showDialog(dv8Var);
                        break;
                    case 1:
                        dv8 dv8Var2 = new dv8(eVar2, 11, false);
                        dv8Var2.B0();
                        eVar2.showDialog(dv8Var2);
                        break;
                    case 2:
                        dv8 dv8Var3 = new dv8(eVar2, 1, false);
                        dv8Var3.B0();
                        eVar2.showDialog(dv8Var3);
                        break;
                    case 3:
                        dv8 dv8Var4 = new dv8(eVar2, 2, false);
                        dv8Var4.B0();
                        eVar2.showDialog(dv8Var4);
                        break;
                    case 4:
                        dv8 dv8Var5 = new dv8(eVar2, 8, false);
                        dv8Var5.B0();
                        eVar2.showDialog(dv8Var5);
                        break;
                    case 5:
                        dv8 dv8Var6 = new dv8(eVar2, 3, false);
                        dv8Var6.B0();
                        eVar2.showDialog(dv8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        dv8 dv8Var7 = new dv8(eVar2, 4, false);
                        dv8Var7.B0();
                        eVar2.showDialog(dv8Var7);
                        break;
                    case 8:
                        dv8 dv8Var8 = new dv8(eVar2, 5, false);
                        dv8Var8.B0();
                        eVar2.showDialog(dv8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        dv8 dv8Var9 = new dv8(eVar2, 9, false);
                        dv8Var9.B0();
                        eVar2.showDialog(dv8Var9);
                        break;
                    case 11:
                        dv8 dv8Var10 = new dv8(eVar2, 6, false);
                        dv8Var10.B0();
                        eVar2.showDialog(dv8Var10);
                        break;
                    case 12:
                        dv8 dv8Var11 = new dv8(eVar2, 7, false);
                        dv8Var11.B0();
                        eVar2.showDialog(dv8Var11);
                        break;
                    case 13:
                        dv8 dv8Var12 = new dv8(eVar2, 10, false);
                        dv8Var12.B0();
                        eVar2.showDialog(dv8Var12);
                        break;
                    case 14:
                        dv8 dv8Var13 = new dv8(eVar2, 12, false);
                        dv8Var13.B0();
                        eVar2.showDialog(dv8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new of6());
                        break;
                    case 16:
                        of6 of6Var = new of6();
                        eVar2.presentFragment(of6Var);
                        of6Var.i0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new st(0));
                        break;
                    case 18:
                        of6 of6Var2 = new of6();
                        eVar2.presentFragment(of6Var2);
                        of6Var2.j0(3);
                        of6Var2.i0(1);
                        break;
                    case 19:
                        of6 of6Var3 = new of6();
                        eVar2.presentFragment(of6Var3);
                        of6Var3.j0(3);
                        of6Var3.i0(2);
                        break;
                    case 20:
                        of6 of6Var4 = new of6();
                        eVar2.presentFragment(of6Var4);
                        of6Var4.i0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        of6 of6Var5 = new of6();
                        eVar2.presentFragment(of6Var5);
                        of6Var5.j0(28700);
                        of6Var5.i0(16388);
                        break;
                    case 23:
                        of6 of6Var6 = new of6();
                        eVar2.presentFragment(of6Var6);
                        of6Var6.j0(28700);
                        of6Var6.i0(8200);
                        break;
                    case 24:
                        of6 of6Var7 = new of6();
                        eVar2.presentFragment(of6Var7);
                        of6Var7.j0(28700);
                        of6Var7.i0(4112);
                        break;
                    case 25:
                        of6 of6Var8 = new of6();
                        eVar2.presentFragment(of6Var8);
                        of6Var8.i0(360928);
                        break;
                    case 26:
                        of6 of6Var9 = new of6();
                        eVar2.presentFragment(of6Var9);
                        of6Var9.j0(360928);
                        of6Var9.i0(32);
                        break;
                    case 27:
                        of6 of6Var10 = new of6();
                        eVar2.presentFragment(of6Var10);
                        of6Var10.j0(360928);
                        of6Var10.i0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new st(1));
                        break;
                    default:
                        of6 of6Var11 = new of6();
                        eVar2.presentFragment(of6Var11);
                        of6Var11.j0(360928);
                        of6Var11.i0(128);
                        break;
                }
            }
        });
        i29Var35.h = "tg://settings/notifications/reset";
        final byte b12 = 3;
        i29 i29Var36 = new i29(11, fj6.L0(2131747408), "notificationsServiceRow", fj6.L0(2131747454), R.drawable.msg_notifications, new Runnable() { // from class: e29
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b12;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        of6 of6Var = new of6();
                        eVar2.presentFragment(of6Var);
                        of6Var.j0(360928);
                        of6Var.i0(256);
                        break;
                    case 1:
                        of6 of6Var2 = new of6();
                        eVar2.presentFragment(of6Var2);
                        of6Var2.j0(360928);
                        of6Var2.i0(32768);
                        break;
                    case 2:
                        of6 of6Var3 = new of6();
                        eVar2.presentFragment(of6Var3);
                        of6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        of6 of6Var4 = new of6();
                        eVar2.presentFragment(of6Var4);
                        of6Var4.i0(1024);
                        break;
                    case 5:
                        of6 of6Var5 = new of6();
                        eVar2.presentFragment(of6Var5);
                        of6Var5.i0(2048);
                        break;
                    case 6:
                        of6 of6Var6 = new of6();
                        eVar2.presentFragment(of6Var6);
                        while (true) {
                            ArrayList arrayList = of6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((if6) arrayList.get(i)).f) {
                                of6Var6.b.k1(new oi(of6Var6, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        ske skeVar = new ske();
                        skeVar.n = (byte) 4;
                        skeVar.l0();
                        eVar2.presentFragment(skeVar);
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
                        f21.u(eVar2.getParentActivity(), fj6.M0(2131743655, null));
                        break;
                    case 13:
                        f21.u(eVar2.getParentActivity(), fj6.M0(2131746314, null));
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
                        of6 of6Var7 = new of6();
                        eVar2.presentFragment(of6Var7);
                        of6Var7.j0(3);
                        of6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        xx8 xx8Var = new xx8();
                        xx8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(xx8Var);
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
        i29 i29Var37 = new i29(12, fj6.L0(2131747407), "notificationsServiceConnectionRow", fj6.L0(2131747454), R.drawable.msg_notifications, new Runnable() { // from class: e29
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b13;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        of6 of6Var = new of6();
                        eVar2.presentFragment(of6Var);
                        of6Var.j0(360928);
                        of6Var.i0(256);
                        break;
                    case 1:
                        of6 of6Var2 = new of6();
                        eVar2.presentFragment(of6Var2);
                        of6Var2.j0(360928);
                        of6Var2.i0(32768);
                        break;
                    case 2:
                        of6 of6Var3 = new of6();
                        eVar2.presentFragment(of6Var3);
                        of6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        of6 of6Var4 = new of6();
                        eVar2.presentFragment(of6Var4);
                        of6Var4.i0(1024);
                        break;
                    case 5:
                        of6 of6Var5 = new of6();
                        eVar2.presentFragment(of6Var5);
                        of6Var5.i0(2048);
                        break;
                    case 6:
                        of6 of6Var6 = new of6();
                        eVar2.presentFragment(of6Var6);
                        while (true) {
                            ArrayList arrayList = of6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((if6) arrayList.get(i)).f) {
                                of6Var6.b.k1(new oi(of6Var6, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        ske skeVar = new ske();
                        skeVar.n = (byte) 4;
                        skeVar.l0();
                        eVar2.presentFragment(skeVar);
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
                        f21.u(eVar2.getParentActivity(), fj6.M0(2131743655, null));
                        break;
                    case 13:
                        f21.u(eVar2.getParentActivity(), fj6.M0(2131746314, null));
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
                        of6 of6Var7 = new of6();
                        eVar2.presentFragment(of6Var7);
                        of6Var7.j0(3);
                        of6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        xx8 xx8Var = new xx8();
                        xx8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(xx8Var);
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
        i29 i29Var38 = new i29(13, fj6.L0(2131745804), "repeatRow", fj6.L0(2131747454), R.drawable.msg_notifications, new Runnable() { // from class: e29
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b14;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        of6 of6Var = new of6();
                        eVar2.presentFragment(of6Var);
                        of6Var.j0(360928);
                        of6Var.i0(256);
                        break;
                    case 1:
                        of6 of6Var2 = new of6();
                        eVar2.presentFragment(of6Var2);
                        of6Var2.j0(360928);
                        of6Var2.i0(32768);
                        break;
                    case 2:
                        of6 of6Var3 = new of6();
                        eVar2.presentFragment(of6Var3);
                        of6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        of6 of6Var4 = new of6();
                        eVar2.presentFragment(of6Var4);
                        of6Var4.i0(1024);
                        break;
                    case 5:
                        of6 of6Var5 = new of6();
                        eVar2.presentFragment(of6Var5);
                        of6Var5.i0(2048);
                        break;
                    case 6:
                        of6 of6Var6 = new of6();
                        eVar2.presentFragment(of6Var6);
                        while (true) {
                            ArrayList arrayList = of6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((if6) arrayList.get(i)).f) {
                                of6Var6.b.k1(new oi(of6Var6, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        ske skeVar = new ske();
                        skeVar.n = (byte) 4;
                        skeVar.l0();
                        eVar2.presentFragment(skeVar);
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
                        f21.u(eVar2.getParentActivity(), fj6.M0(2131743655, null));
                        break;
                    case 13:
                        f21.u(eVar2.getParentActivity(), fj6.M0(2131746314, null));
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
                        of6 of6Var7 = new of6();
                        eVar2.presentFragment(of6Var7);
                        of6Var7.j0(3);
                        of6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        xx8 xx8Var = new xx8();
                        xx8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(xx8Var);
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
        i29 i29Var39 = new i29(100, fj6.L0(2131746304), R.drawable.msg_secret, new Runnable() { // from class: e29
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b15;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        of6 of6Var = new of6();
                        eVar2.presentFragment(of6Var);
                        of6Var.j0(360928);
                        of6Var.i0(256);
                        break;
                    case 1:
                        of6 of6Var2 = new of6();
                        eVar2.presentFragment(of6Var2);
                        of6Var2.j0(360928);
                        of6Var2.i0(32768);
                        break;
                    case 2:
                        of6 of6Var3 = new of6();
                        eVar2.presentFragment(of6Var3);
                        of6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        of6 of6Var4 = new of6();
                        eVar2.presentFragment(of6Var4);
                        of6Var4.i0(1024);
                        break;
                    case 5:
                        of6 of6Var5 = new of6();
                        eVar2.presentFragment(of6Var5);
                        of6Var5.i0(2048);
                        break;
                    case 6:
                        of6 of6Var6 = new of6();
                        eVar2.presentFragment(of6Var6);
                        while (true) {
                            ArrayList arrayList = of6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((if6) arrayList.get(i)).f) {
                                of6Var6.b.k1(new oi(of6Var6, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        ske skeVar = new ske();
                        skeVar.n = (byte) 4;
                        skeVar.l0();
                        eVar2.presentFragment(skeVar);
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
                        f21.u(eVar2.getParentActivity(), fj6.M0(2131743655, null));
                        break;
                    case 13:
                        f21.u(eVar2.getParentActivity(), fj6.M0(2131746314, null));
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
                        of6 of6Var7 = new of6();
                        eVar2.presentFragment(of6Var7);
                        of6Var7.j0(3);
                        of6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        xx8 xx8Var = new xx8();
                        xx8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(xx8Var);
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
        i29Var39.h = "tg://settings/privacy";
        final byte b16 = 17;
        i29 i29Var40 = new i29(ex7.t1, fj6.L0(2131743353), fj6.L0(2131746304), R.drawable.msg2_secret, new Runnable() { // from class: e29
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b16;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        of6 of6Var = new of6();
                        eVar2.presentFragment(of6Var);
                        of6Var.j0(360928);
                        of6Var.i0(256);
                        break;
                    case 1:
                        of6 of6Var2 = new of6();
                        eVar2.presentFragment(of6Var2);
                        of6Var2.j0(360928);
                        of6Var2.i0(32768);
                        break;
                    case 2:
                        of6 of6Var3 = new of6();
                        eVar2.presentFragment(of6Var3);
                        of6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        of6 of6Var4 = new of6();
                        eVar2.presentFragment(of6Var4);
                        of6Var4.i0(1024);
                        break;
                    case 5:
                        of6 of6Var5 = new of6();
                        eVar2.presentFragment(of6Var5);
                        of6Var5.i0(2048);
                        break;
                    case 6:
                        of6 of6Var6 = new of6();
                        eVar2.presentFragment(of6Var6);
                        while (true) {
                            ArrayList arrayList = of6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((if6) arrayList.get(i)).f) {
                                of6Var6.b.k1(new oi(of6Var6, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        ske skeVar = new ske();
                        skeVar.n = (byte) 4;
                        skeVar.l0();
                        eVar2.presentFragment(skeVar);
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
                        f21.u(eVar2.getParentActivity(), fj6.M0(2131743655, null));
                        break;
                    case 13:
                        f21.u(eVar2.getParentActivity(), fj6.M0(2131746314, null));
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
                        of6 of6Var7 = new of6();
                        eVar2.presentFragment(of6Var7);
                        of6Var7.j0(3);
                        of6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        xx8 xx8Var = new xx8();
                        xx8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(xx8Var);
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
        i29Var40.h = "tg://settings/privacy/2sv";
        final byte b17 = 0;
        i29 i29Var41 = new i29(ex7.H1, fj6.L0(2131753804), fj6.L0(2131746304), R.drawable.msg2_secret, new Runnable() { // from class: f29
            @Override // java.lang.Runnable
            public final void run() {
                byte b18 = b17;
                e eVar2 = eVar;
                int i = currentAccount;
                switch (b18) {
                    case 0:
                        if (t9f.h(i).t0 >= 0) {
                            eVar2.presentFragment(new y80());
                            break;
                        }
                        break;
                    default:
                        if (!t9f.h(i).p()) {
                            v41 b0 = v41.b0(eVar2);
                            b0.getClass();
                            v31 v31Var = new v31(b0.X(), null);
                            byte b19 = 0;
                            v31Var.h(R.raw.voip_muted, new String[0]);
                            String M0 = fj6.M0(2131746288, null);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                            int indexOf = M0.indexOf(42);
                            int lastIndexOf = M0.lastIndexOf(42);
                            if (indexOf >= 0) {
                                spannableStringBuilder.replace(indexOf, lastIndexOf + 1, (CharSequence) M0.substring(indexOf + 1, lastIndexOf));
                                spannableStringBuilder.setSpan(new s41(b0, b19), indexOf, lastIndexOf - 1, 33);
                            }
                            v31Var.b.setText(spannableStringBuilder);
                            v31Var.b.setSingleLine(false);
                            v31Var.b.setMaxLines(2);
                            b0.b(v31Var, 2750).j();
                            break;
                        } else {
                            eVar2.presentFragment(new PrivacyControlActivity(8, true));
                            break;
                        }
                }
            }
        });
        i29Var41.h = "tg://settings/privacy/auto-delete";
        final byte b18 = 18;
        i29 i29Var42 = new i29(ex7.s1, fj6.L0(2131747189), fj6.L0(2131746304), R.drawable.msg2_secret, new Runnable() { // from class: e29
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b18;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        of6 of6Var = new of6();
                        eVar2.presentFragment(of6Var);
                        of6Var.j0(360928);
                        of6Var.i0(256);
                        break;
                    case 1:
                        of6 of6Var2 = new of6();
                        eVar2.presentFragment(of6Var2);
                        of6Var2.j0(360928);
                        of6Var2.i0(32768);
                        break;
                    case 2:
                        of6 of6Var3 = new of6();
                        eVar2.presentFragment(of6Var3);
                        of6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        of6 of6Var4 = new of6();
                        eVar2.presentFragment(of6Var4);
                        of6Var4.i0(1024);
                        break;
                    case 5:
                        of6 of6Var5 = new of6();
                        eVar2.presentFragment(of6Var5);
                        of6Var5.i0(2048);
                        break;
                    case 6:
                        of6 of6Var6 = new of6();
                        eVar2.presentFragment(of6Var6);
                        while (true) {
                            ArrayList arrayList = of6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((if6) arrayList.get(i)).f) {
                                of6Var6.b.k1(new oi(of6Var6, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        ske skeVar = new ske();
                        skeVar.n = (byte) 4;
                        skeVar.l0();
                        eVar2.presentFragment(skeVar);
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
                        f21.u(eVar2.getParentActivity(), fj6.M0(2131743655, null));
                        break;
                    case 13:
                        f21.u(eVar2.getParentActivity(), fj6.M0(2131746314, null));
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
                        of6 of6Var7 = new of6();
                        eVar2.presentFragment(of6Var7);
                        of6Var7.j0(3);
                        of6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        xx8 xx8Var = new xx8();
                        xx8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(xx8Var);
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
        i29Var42.h = "tg://settings/privacy/passcode";
        i29 i29Var43 = null;
        if (apa.i1) {
            i29Var = i29Var40;
            final byte b19 = 21;
            i29Var2 = new i29(ex7.I1, fj6.L0(2131751125), "emailLoginRow", fj6.L0(2131746304), R.drawable.msg2_secret, new Runnable() { // from class: e29
                @Override // java.lang.Runnable
                public final void run() {
                    byte b52 = b19;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b52) {
                        case 0:
                            of6 of6Var = new of6();
                            eVar2.presentFragment(of6Var);
                            of6Var.j0(360928);
                            of6Var.i0(256);
                            break;
                        case 1:
                            of6 of6Var2 = new of6();
                            eVar2.presentFragment(of6Var2);
                            of6Var2.j0(360928);
                            of6Var2.i0(32768);
                            break;
                        case 2:
                            of6 of6Var3 = new of6();
                            eVar2.presentFragment(of6Var3);
                            of6Var3.i0(512);
                            break;
                        case 3:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 4:
                            of6 of6Var4 = new of6();
                            eVar2.presentFragment(of6Var4);
                            of6Var4.i0(1024);
                            break;
                        case 5:
                            of6 of6Var5 = new of6();
                            eVar2.presentFragment(of6Var5);
                            of6Var5.i0(2048);
                            break;
                        case 6:
                            of6 of6Var6 = new of6();
                            eVar2.presentFragment(of6Var6);
                            while (true) {
                                ArrayList arrayList = of6Var6.s;
                                if (i >= arrayList.size()) {
                                    break;
                                } else if (((if6) arrayList.get(i)).f) {
                                    of6Var6.b.k1(new oi(of6Var6, i, (byte) 11));
                                    break;
                                } else {
                                    i++;
                                }
                            }
                        case 7:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            break;
                        case 8:
                            ske skeVar = new ske();
                            skeVar.n = (byte) 4;
                            skeVar.l0();
                            eVar2.presentFragment(skeVar);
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
                            f21.u(eVar2.getParentActivity(), fj6.M0(2131743655, null));
                            break;
                        case 13:
                            f21.u(eVar2.getParentActivity(), fj6.M0(2131746314, null));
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
                            of6 of6Var7 = new of6();
                            eVar2.presentFragment(of6Var7);
                            of6Var7.j0(3);
                            of6Var7.i0(2);
                            break;
                        case 20:
                            eVar2.presentFragment(new v8(3));
                            break;
                        case 21:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            break;
                        case 22:
                            xx8 xx8Var = new xx8();
                            xx8Var.getMessagesController().H0(true);
                            eVar2.presentFragment(xx8Var);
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
            i29Var2.h = "tg://settings/privacy/login-email";
        } else {
            i29Var = i29Var40;
            i29Var2 = null;
        }
        final byte b20 = 22;
        i29 i29Var44 = new i29(101, fj6.L0(2131753635), fj6.L0(2131746304), R.drawable.msg_secret, new Runnable() { // from class: e29
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b20;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        of6 of6Var = new of6();
                        eVar2.presentFragment(of6Var);
                        of6Var.j0(360928);
                        of6Var.i0(256);
                        break;
                    case 1:
                        of6 of6Var2 = new of6();
                        eVar2.presentFragment(of6Var2);
                        of6Var2.j0(360928);
                        of6Var2.i0(32768);
                        break;
                    case 2:
                        of6 of6Var3 = new of6();
                        eVar2.presentFragment(of6Var3);
                        of6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        of6 of6Var4 = new of6();
                        eVar2.presentFragment(of6Var4);
                        of6Var4.i0(1024);
                        break;
                    case 5:
                        of6 of6Var5 = new of6();
                        eVar2.presentFragment(of6Var5);
                        of6Var5.i0(2048);
                        break;
                    case 6:
                        of6 of6Var6 = new of6();
                        eVar2.presentFragment(of6Var6);
                        while (true) {
                            ArrayList arrayList = of6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((if6) arrayList.get(i)).f) {
                                of6Var6.b.k1(new oi(of6Var6, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        ske skeVar = new ske();
                        skeVar.n = (byte) 4;
                        skeVar.l0();
                        eVar2.presentFragment(skeVar);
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
                        f21.u(eVar2.getParentActivity(), fj6.M0(2131743655, null));
                        break;
                    case 13:
                        f21.u(eVar2.getParentActivity(), fj6.M0(2131746314, null));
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
                        of6 of6Var7 = new of6();
                        eVar2.presentFragment(of6Var7);
                        of6Var7.j0(3);
                        of6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        xx8 xx8Var = new xx8();
                        xx8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(xx8Var);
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
        i29Var44.h = "tg://settings/privacy/blocked";
        final byte b21 = 23;
        i29 i29Var45 = new i29(ex7.u1, fj6.L0(2131745074), R.drawable.msg2_secret, new Runnable() { // from class: e29
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b21;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        of6 of6Var = new of6();
                        eVar2.presentFragment(of6Var);
                        of6Var.j0(360928);
                        of6Var.i0(256);
                        break;
                    case 1:
                        of6 of6Var2 = new of6();
                        eVar2.presentFragment(of6Var2);
                        of6Var2.j0(360928);
                        of6Var2.i0(32768);
                        break;
                    case 2:
                        of6 of6Var3 = new of6();
                        eVar2.presentFragment(of6Var3);
                        of6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        of6 of6Var4 = new of6();
                        eVar2.presentFragment(of6Var4);
                        of6Var4.i0(1024);
                        break;
                    case 5:
                        of6 of6Var5 = new of6();
                        eVar2.presentFragment(of6Var5);
                        of6Var5.i0(2048);
                        break;
                    case 6:
                        of6 of6Var6 = new of6();
                        eVar2.presentFragment(of6Var6);
                        while (true) {
                            ArrayList arrayList = of6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((if6) arrayList.get(i)).f) {
                                of6Var6.b.k1(new oi(of6Var6, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        ske skeVar = new ske();
                        skeVar.n = (byte) 4;
                        skeVar.l0();
                        eVar2.presentFragment(skeVar);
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
                        f21.u(eVar2.getParentActivity(), fj6.M0(2131743655, null));
                        break;
                    case 13:
                        f21.u(eVar2.getParentActivity(), fj6.M0(2131746314, null));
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
                        of6 of6Var7 = new of6();
                        eVar2.presentFragment(of6Var7);
                        of6Var7.j0(3);
                        of6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        xx8 xx8Var = new xx8();
                        xx8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(xx8Var);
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
        i29Var45.h = "tg://settings/devices";
        final byte b22 = 24;
        i29 i29Var46 = new i29(ex7.p1, fj6.L0(2131746323), fj6.L0(2131746304), R.drawable.msg_secret, new Runnable() { // from class: e29
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b22;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        of6 of6Var = new of6();
                        eVar2.presentFragment(of6Var);
                        of6Var.j0(360928);
                        of6Var.i0(256);
                        break;
                    case 1:
                        of6 of6Var2 = new of6();
                        eVar2.presentFragment(of6Var2);
                        of6Var2.j0(360928);
                        of6Var2.i0(32768);
                        break;
                    case 2:
                        of6 of6Var3 = new of6();
                        eVar2.presentFragment(of6Var3);
                        of6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        of6 of6Var4 = new of6();
                        eVar2.presentFragment(of6Var4);
                        of6Var4.i0(1024);
                        break;
                    case 5:
                        of6 of6Var5 = new of6();
                        eVar2.presentFragment(of6Var5);
                        of6Var5.i0(2048);
                        break;
                    case 6:
                        of6 of6Var6 = new of6();
                        eVar2.presentFragment(of6Var6);
                        while (true) {
                            ArrayList arrayList = of6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((if6) arrayList.get(i)).f) {
                                of6Var6.b.k1(new oi(of6Var6, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        ske skeVar = new ske();
                        skeVar.n = (byte) 4;
                        skeVar.l0();
                        eVar2.presentFragment(skeVar);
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
                        f21.u(eVar2.getParentActivity(), fj6.M0(2131743655, null));
                        break;
                    case 13:
                        f21.u(eVar2.getParentActivity(), fj6.M0(2131746314, null));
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
                        of6 of6Var7 = new of6();
                        eVar2.presentFragment(of6Var7);
                        of6Var7.j0(3);
                        of6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        xx8 xx8Var = new xx8();
                        xx8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(xx8Var);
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
        i29Var46.h = "tg://settings/privacy/phone-number/";
        final byte b23 = 25;
        i29 i29Var47 = new i29(ex7.m1, fj6.L0(2131746348), fj6.L0(2131746304), R.drawable.msg_secret, new Runnable() { // from class: e29
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b23;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        of6 of6Var = new of6();
                        eVar2.presentFragment(of6Var);
                        of6Var.j0(360928);
                        of6Var.i0(256);
                        break;
                    case 1:
                        of6 of6Var2 = new of6();
                        eVar2.presentFragment(of6Var2);
                        of6Var2.j0(360928);
                        of6Var2.i0(32768);
                        break;
                    case 2:
                        of6 of6Var3 = new of6();
                        eVar2.presentFragment(of6Var3);
                        of6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        of6 of6Var4 = new of6();
                        eVar2.presentFragment(of6Var4);
                        of6Var4.i0(1024);
                        break;
                    case 5:
                        of6 of6Var5 = new of6();
                        eVar2.presentFragment(of6Var5);
                        of6Var5.i0(2048);
                        break;
                    case 6:
                        of6 of6Var6 = new of6();
                        eVar2.presentFragment(of6Var6);
                        while (true) {
                            ArrayList arrayList = of6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((if6) arrayList.get(i)).f) {
                                of6Var6.b.k1(new oi(of6Var6, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        ske skeVar = new ske();
                        skeVar.n = (byte) 4;
                        skeVar.l0();
                        eVar2.presentFragment(skeVar);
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
                        f21.u(eVar2.getParentActivity(), fj6.M0(2131743655, null));
                        break;
                    case 13:
                        f21.u(eVar2.getParentActivity(), fj6.M0(2131746314, null));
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
                        of6 of6Var7 = new of6();
                        eVar2.presentFragment(of6Var7);
                        of6Var7.j0(3);
                        of6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        xx8 xx8Var = new xx8();
                        xx8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(xx8Var);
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
        i29Var47.h = "tg://settings/privacy/last-seen";
        final byte b24 = 26;
        i29 i29Var48 = new i29(ex7.n1, fj6.L0(2131746310), fj6.L0(2131746304), R.drawable.msg_secret, new Runnable() { // from class: e29
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b24;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        of6 of6Var = new of6();
                        eVar2.presentFragment(of6Var);
                        of6Var.j0(360928);
                        of6Var.i0(256);
                        break;
                    case 1:
                        of6 of6Var2 = new of6();
                        eVar2.presentFragment(of6Var2);
                        of6Var2.j0(360928);
                        of6Var2.i0(32768);
                        break;
                    case 2:
                        of6 of6Var3 = new of6();
                        eVar2.presentFragment(of6Var3);
                        of6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        of6 of6Var4 = new of6();
                        eVar2.presentFragment(of6Var4);
                        of6Var4.i0(1024);
                        break;
                    case 5:
                        of6 of6Var5 = new of6();
                        eVar2.presentFragment(of6Var5);
                        of6Var5.i0(2048);
                        break;
                    case 6:
                        of6 of6Var6 = new of6();
                        eVar2.presentFragment(of6Var6);
                        while (true) {
                            ArrayList arrayList = of6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((if6) arrayList.get(i)).f) {
                                of6Var6.b.k1(new oi(of6Var6, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        ske skeVar = new ske();
                        skeVar.n = (byte) 4;
                        skeVar.l0();
                        eVar2.presentFragment(skeVar);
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
                        f21.u(eVar2.getParentActivity(), fj6.M0(2131743655, null));
                        break;
                    case 13:
                        f21.u(eVar2.getParentActivity(), fj6.M0(2131746314, null));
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
                        of6 of6Var7 = new of6();
                        eVar2.presentFragment(of6Var7);
                        of6Var7.j0(3);
                        of6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        xx8 xx8Var = new xx8();
                        xx8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(xx8Var);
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
        i29Var48.h = "tg://settings/privacy/profile-photos";
        final byte b25 = 27;
        i29 i29Var49 = new i29(ex7.o1, fj6.L0(2131746370), fj6.L0(2131746304), R.drawable.msg_secret, new Runnable() { // from class: e29
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b25;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        of6 of6Var = new of6();
                        eVar2.presentFragment(of6Var);
                        of6Var.j0(360928);
                        of6Var.i0(256);
                        break;
                    case 1:
                        of6 of6Var2 = new of6();
                        eVar2.presentFragment(of6Var2);
                        of6Var2.j0(360928);
                        of6Var2.i0(32768);
                        break;
                    case 2:
                        of6 of6Var3 = new of6();
                        eVar2.presentFragment(of6Var3);
                        of6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        of6 of6Var4 = new of6();
                        eVar2.presentFragment(of6Var4);
                        of6Var4.i0(1024);
                        break;
                    case 5:
                        of6 of6Var5 = new of6();
                        eVar2.presentFragment(of6Var5);
                        of6Var5.i0(2048);
                        break;
                    case 6:
                        of6 of6Var6 = new of6();
                        eVar2.presentFragment(of6Var6);
                        while (true) {
                            ArrayList arrayList = of6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((if6) arrayList.get(i)).f) {
                                of6Var6.b.k1(new oi(of6Var6, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        ske skeVar = new ske();
                        skeVar.n = (byte) 4;
                        skeVar.l0();
                        eVar2.presentFragment(skeVar);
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
                        f21.u(eVar2.getParentActivity(), fj6.M0(2131743655, null));
                        break;
                    case 13:
                        f21.u(eVar2.getParentActivity(), fj6.M0(2131746314, null));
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
                        of6 of6Var7 = new of6();
                        eVar2.presentFragment(of6Var7);
                        of6Var7.j0(3);
                        of6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        xx8 xx8Var = new xx8();
                        xx8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(xx8Var);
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
        i29Var49.h = "tg://settings/privacy/forwards";
        final byte b26 = 28;
        i29 i29Var50 = new i29(ex7.G1, fj6.L0(2131746333), fj6.L0(2131746304), R.drawable.msg_secret, new Runnable() { // from class: e29
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b26;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        of6 of6Var = new of6();
                        eVar2.presentFragment(of6Var);
                        of6Var.j0(360928);
                        of6Var.i0(256);
                        break;
                    case 1:
                        of6 of6Var2 = new of6();
                        eVar2.presentFragment(of6Var2);
                        of6Var2.j0(360928);
                        of6Var2.i0(32768);
                        break;
                    case 2:
                        of6 of6Var3 = new of6();
                        eVar2.presentFragment(of6Var3);
                        of6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        of6 of6Var4 = new of6();
                        eVar2.presentFragment(of6Var4);
                        of6Var4.i0(1024);
                        break;
                    case 5:
                        of6 of6Var5 = new of6();
                        eVar2.presentFragment(of6Var5);
                        of6Var5.i0(2048);
                        break;
                    case 6:
                        of6 of6Var6 = new of6();
                        eVar2.presentFragment(of6Var6);
                        while (true) {
                            ArrayList arrayList = of6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((if6) arrayList.get(i)).f) {
                                of6Var6.b.k1(new oi(of6Var6, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        ske skeVar = new ske();
                        skeVar.n = (byte) 4;
                        skeVar.l0();
                        eVar2.presentFragment(skeVar);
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
                        f21.u(eVar2.getParentActivity(), fj6.M0(2131743655, null));
                        break;
                    case 13:
                        f21.u(eVar2.getParentActivity(), fj6.M0(2131746314, null));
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
                        of6 of6Var7 = new of6();
                        eVar2.presentFragment(of6Var7);
                        of6Var7.j0(3);
                        of6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        xx8 xx8Var = new xx8();
                        xx8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(xx8Var);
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
        i29Var50.h = "tg://settings/privacy/calls/p2p";
        final byte b27 = 29;
        i29 i29Var51 = new i29(ex7.q1, fj6.L0(2131752539), fj6.L0(2131746304), R.drawable.msg_secret, new Runnable() { // from class: e29
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b27;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        of6 of6Var = new of6();
                        eVar2.presentFragment(of6Var);
                        of6Var.j0(360928);
                        of6Var.i0(256);
                        break;
                    case 1:
                        of6 of6Var2 = new of6();
                        eVar2.presentFragment(of6Var2);
                        of6Var2.j0(360928);
                        of6Var2.i0(32768);
                        break;
                    case 2:
                        of6 of6Var3 = new of6();
                        eVar2.presentFragment(of6Var3);
                        of6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        of6 of6Var4 = new of6();
                        eVar2.presentFragment(of6Var4);
                        of6Var4.i0(1024);
                        break;
                    case 5:
                        of6 of6Var5 = new of6();
                        eVar2.presentFragment(of6Var5);
                        of6Var5.i0(2048);
                        break;
                    case 6:
                        of6 of6Var6 = new of6();
                        eVar2.presentFragment(of6Var6);
                        while (true) {
                            ArrayList arrayList = of6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((if6) arrayList.get(i)).f) {
                                of6Var6.b.k1(new oi(of6Var6, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        ske skeVar = new ske();
                        skeVar.n = (byte) 4;
                        skeVar.l0();
                        eVar2.presentFragment(skeVar);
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
                        f21.u(eVar2.getParentActivity(), fj6.M0(2131743655, null));
                        break;
                    case 13:
                        f21.u(eVar2.getParentActivity(), fj6.M0(2131746314, null));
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
                        of6 of6Var7 = new of6();
                        eVar2.presentFragment(of6Var7);
                        of6Var7.j0(3);
                        of6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        xx8 xx8Var = new xx8();
                        xx8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(xx8Var);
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
        i29Var51.h = "tg://settings/privacy/calls";
        final byte b28 = 1;
        i29 i29Var52 = new i29(ex7.r1, fj6.L0(2131746350), fj6.L0(2131746304), R.drawable.msg_secret, new Runnable() { // from class: g29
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
                        eVar2.presentFragment(new t81());
                        return;
                    case 20:
                        eVar2.presentFragment(new t81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new t81());
                        return;
                    case 23:
                        eVar2.presentFragment(new t81());
                        return;
                    case 24:
                        eVar2.presentFragment(new bb3());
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
                    } else if (t9f.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new kp6(i));
                }
            }
        });
        i29Var52.h = "tg://settings/privacy/invites";
        final byte b29 = 1;
        i29 i29Var53 = new i29(123, fj6.L0(2131746291), fj6.L0(2131746304), R.drawable.msg_secret, new Runnable() { // from class: f29
            @Override // java.lang.Runnable
            public final void run() {
                byte b182 = b29;
                e eVar2 = eVar;
                int i = currentAccount;
                switch (b182) {
                    case 0:
                        if (t9f.h(i).t0 >= 0) {
                            eVar2.presentFragment(new y80());
                            break;
                        }
                        break;
                    default:
                        if (!t9f.h(i).p()) {
                            v41 b0 = v41.b0(eVar2);
                            b0.getClass();
                            v31 v31Var = new v31(b0.X(), null);
                            byte b192 = 0;
                            v31Var.h(R.raw.voip_muted, new String[0]);
                            String M0 = fj6.M0(2131746288, null);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                            int indexOf = M0.indexOf(42);
                            int lastIndexOf = M0.lastIndexOf(42);
                            if (indexOf >= 0) {
                                spannableStringBuilder.replace(indexOf, lastIndexOf + 1, (CharSequence) M0.substring(indexOf + 1, lastIndexOf));
                                spannableStringBuilder.setSpan(new s41(b0, b192), indexOf, lastIndexOf - 1, 33);
                            }
                            v31Var.b.setText(spannableStringBuilder);
                            v31Var.b.setSingleLine(false);
                            v31Var.b.setMaxLines(2);
                            b0.b(v31Var, 2750).j();
                            break;
                        } else {
                            eVar2.presentFragment(new PrivacyControlActivity(8, true));
                            break;
                        }
                }
            }
        });
        i29Var53.h = "tg://settings/privacy/voice";
        if (mk7.w1(currentAccount).r4.d1.f()) {
            i29Var3 = i29Var53;
            final byte b30 = 3;
            i29Var4 = new i29(ex7.F1, fj6.L0(2131754124), "newChatsRow", fj6.L0(2131746304), R.drawable.msg2_secret, new Runnable() { // from class: g29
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
                            eVar2.presentFragment(new t81());
                            return;
                        case 20:
                            eVar2.presentFragment(new t81());
                            return;
                        case 21:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            return;
                        case 22:
                            eVar2.presentFragment(new t81());
                            return;
                        case 23:
                            eVar2.presentFragment(new t81());
                            return;
                        case 24:
                            eVar2.presentFragment(new bb3());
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
                        } else if (t9f.h(i).o()) {
                            i++;
                        }
                    }
                    if (i >= 0) {
                        eVar2.presentFragment(new kp6(i));
                    }
                }
            });
            i29Var4.h = "tg://settings/privacy/archive-and-mute";
        } else {
            i29Var3 = i29Var53;
            i29Var4 = null;
        }
        final byte b31 = 4;
        i29 i29Var54 = new i29(ex7.w1, fj6.L0(2131751519), "deleteAccountRow", fj6.L0(2131746304), R.drawable.msg2_secret, new Runnable() { // from class: g29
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
                        eVar2.presentFragment(new t81());
                        return;
                    case 20:
                        eVar2.presentFragment(new t81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new t81());
                        return;
                    case 23:
                        eVar2.presentFragment(new t81());
                        return;
                    case 24:
                        eVar2.presentFragment(new bb3());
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
                    } else if (t9f.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new kp6(i));
                }
            }
        });
        i29Var54.h = "tg://settings/privacy/self-destruct";
        final byte b32 = 5;
        i29 i29Var55 = new i29(ex7.x1, fj6.L0(2131746330), "paymentsClearRow", fj6.L0(2131746304), R.drawable.msg2_secret, new Runnable() { // from class: g29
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
                        eVar2.presentFragment(new t81());
                        return;
                    case 20:
                        eVar2.presentFragment(new t81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new t81());
                        return;
                    case 23:
                        eVar2.presentFragment(new t81());
                        return;
                    case 24:
                        eVar2.presentFragment(new bb3());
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
                    } else if (t9f.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new kp6(i));
                }
            }
        });
        i29Var55.h = "tg://settings/privacy/data-settings/clear-payment-info";
        final byte b33 = 6;
        i29 i29Var56 = new i29(ex7.y1, fj6.L0(2131742222), fj6.L0(2131746304), R.drawable.msg2_secret, new Runnable() { // from class: g29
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
                        eVar2.presentFragment(new t81());
                        return;
                    case 20:
                        eVar2.presentFragment(new t81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new t81());
                        return;
                    case 23:
                        eVar2.presentFragment(new t81());
                        return;
                    case 24:
                        eVar2.presentFragment(new bb3());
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
                    } else if (t9f.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new kp6(i));
                }
            }
        });
        i29Var56.h = "tg://settings/privacy/active-websites";
        final byte b34 = 7;
        i29 i29Var57 = new i29(ex7.z1, fj6.L0(2131743711), "contactsDeleteRow", fj6.L0(2131746304), R.drawable.msg2_secret, new Runnable() { // from class: g29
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
                        eVar2.presentFragment(new t81());
                        return;
                    case 20:
                        eVar2.presentFragment(new t81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new t81());
                        return;
                    case 23:
                        eVar2.presentFragment(new t81());
                        return;
                    case 24:
                        eVar2.presentFragment(new bb3());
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
                    } else if (t9f.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new kp6(i));
                }
            }
        });
        i29Var57.h = "tg://settings/privacy/data-settings/delete-synced";
        final byte b35 = 8;
        i29 i29Var58 = new i29(ex7.A1, fj6.L0(2131743713), "contactsSyncRow", fj6.L0(2131746304), R.drawable.msg2_secret, new Runnable() { // from class: g29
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
                        eVar2.presentFragment(new t81());
                        return;
                    case 20:
                        eVar2.presentFragment(new t81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new t81());
                        return;
                    case 23:
                        eVar2.presentFragment(new t81());
                        return;
                    case 24:
                        eVar2.presentFragment(new bb3());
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
                    } else if (t9f.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new kp6(i));
                }
            }
        });
        i29Var58.h = "tg://settings/privacy/data-settings/sync-contacts";
        final byte b36 = 9;
        i29 i29Var59 = new i29(ex7.B1, fj6.L0(2131743827), "contactsSuggestRow", fj6.L0(2131746304), R.drawable.msg2_secret, new Runnable() { // from class: g29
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
                        eVar2.presentFragment(new t81());
                        return;
                    case 20:
                        eVar2.presentFragment(new t81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new t81());
                        return;
                    case 23:
                        eVar2.presentFragment(new t81());
                        return;
                    case 24:
                        eVar2.presentFragment(new bb3());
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
                    } else if (t9f.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new kp6(i));
                }
            }
        });
        i29Var59.h = "tg://settings/privacy/data-settings/suggest-contacts";
        final byte b37 = 11;
        i29 i29Var60 = new i29(ex7.C1, fj6.L0(2131748295), "secretMapRow", fj6.L0(2131746304), R.drawable.msg2_secret, new Runnable() { // from class: g29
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
                        eVar2.presentFragment(new t81());
                        return;
                    case 20:
                        eVar2.presentFragment(new t81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new t81());
                        return;
                    case 23:
                        eVar2.presentFragment(new t81());
                        return;
                    case 24:
                        eVar2.presentFragment(new bb3());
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
                    } else if (t9f.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new kp6(i));
                }
            }
        });
        i29Var60.h = "tg://settings/privacy/data-settings/map-provider";
        final byte b38 = 12;
        i29 i29Var61 = new i29(ex7.D1, fj6.L0(2131745213), "secretWebpageRow", fj6.L0(2131746304), R.drawable.msg2_secret, new Runnable() { // from class: g29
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
                        eVar2.presentFragment(new t81());
                        return;
                    case 20:
                        eVar2.presentFragment(new t81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new t81());
                        return;
                    case 23:
                        eVar2.presentFragment(new t81());
                        return;
                    case 24:
                        eVar2.presentFragment(new bb3());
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
                    } else if (t9f.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new kp6(i));
                }
            }
        });
        i29Var61.h = "tg://settings/privacy/data-settings/link-previews";
        final byte b39 = 14;
        i29 i29Var62 = new i29(ex7.E1, fj6.L0(2131751378), R.drawable.msg2_devices, new Runnable() { // from class: g29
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
                        eVar2.presentFragment(new t81());
                        return;
                    case 20:
                        eVar2.presentFragment(new t81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new t81());
                        return;
                    case 23:
                        eVar2.presentFragment(new t81());
                        return;
                    case 24:
                        eVar2.presentFragment(new bb3());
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
                    } else if (t9f.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new kp6(i));
                }
            }
        });
        i29Var62.h = "tg://settings/devices";
        final byte b40 = 15;
        i29 i29Var63 = new i29(ex7.F1, fj6.L0(2131743623), "terminateAllSessionsRow", fj6.L0(2131751378), R.drawable.msg2_devices, new Runnable() { // from class: g29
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
                        eVar2.presentFragment(new t81());
                        return;
                    case 20:
                        eVar2.presentFragment(new t81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new t81());
                        return;
                    case 23:
                        eVar2.presentFragment(new t81());
                        return;
                    case 24:
                        eVar2.presentFragment(new bb3());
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
                    } else if (t9f.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new kp6(i));
                }
            }
        });
        i29Var63.h = "tg://settings/devices/terminate-sessions";
        final byte b41 = 16;
        i29 i29Var64 = new i29(ex7.G1, fj6.L0(2131748553), fj6.L0(2131751378), R.drawable.msg2_devices, new Runnable() { // from class: g29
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
                        eVar2.presentFragment(new t81());
                        return;
                    case 20:
                        eVar2.presentFragment(new t81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new t81());
                        return;
                    case 23:
                        eVar2.presentFragment(new t81());
                        return;
                    case 24:
                        eVar2.presentFragment(new bb3());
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
                    } else if (t9f.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new kp6(i));
                }
            }
        });
        i29Var64.h = "tg://settings/devices/link-desktop";
        final byte b42 = 17;
        i29 i29Var65 = new i29(ex7.d3, fj6.L0(2131751600), R.drawable.msg2_data, new Runnable() { // from class: g29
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
                        eVar2.presentFragment(new t81());
                        return;
                    case 20:
                        eVar2.presentFragment(new t81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new t81());
                        return;
                    case 23:
                        eVar2.presentFragment(new t81());
                        return;
                    case 24:
                        eVar2.presentFragment(new bb3());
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
                    } else if (t9f.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new kp6(i));
                }
            }
        });
        i29Var65.h = "tg://settings/privacy/data-settings";
        final byte b43 = 18;
        i29 i29Var66 = new i29(ex7.e3, fj6.L0(2131751599), "usageSectionRow", fj6.L0(2131751600), R.drawable.msg2_data, new Runnable() { // from class: g29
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
                        eVar2.presentFragment(new t81());
                        return;
                    case 20:
                        eVar2.presentFragment(new t81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new t81());
                        return;
                    case 23:
                        eVar2.presentFragment(new t81());
                        return;
                    case 24:
                        eVar2.presentFragment(new bb3());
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
                    } else if (t9f.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new kp6(i));
                }
            }
        });
        final byte b44 = 19;
        i29 i29Var67 = new i29(ex7.f3, fj6.L0(2131744236), fj6.L0(2131751600), R.drawable.msg2_data, new Runnable() { // from class: g29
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
                        eVar2.presentFragment(new t81());
                        return;
                    case 20:
                        eVar2.presentFragment(new t81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new t81());
                        return;
                    case 23:
                        eVar2.presentFragment(new t81());
                        return;
                    case 24:
                        eVar2.presentFragment(new bb3());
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
                    } else if (t9f.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new kp6(i));
                }
            }
        });
        i29Var67.h = "tg://settings/data/storage";
        final byte b45 = 20;
        i29 i29Var68 = new i29(203, fj6.L0(2131748702), "keepMediaRow", fj6.L0(2131751600), fj6.L0(2131744236), R.drawable.msg2_data, new Runnable() { // from class: g29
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
                        eVar2.presentFragment(new t81());
                        return;
                    case 20:
                        eVar2.presentFragment(new t81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new t81());
                        return;
                    case 23:
                        eVar2.presentFragment(new t81());
                        return;
                    case 24:
                        eVar2.presentFragment(new bb3());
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
                    } else if (t9f.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new kp6(i));
                }
            }
        });
        final byte b46 = 22;
        i29 i29Var69 = new i29(ex7.h3, fj6.L0(2131751998), "cacheRow", fj6.L0(2131751600), fj6.L0(2131744236), R.drawable.msg2_data, new Runnable() { // from class: g29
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
                        eVar2.presentFragment(new t81());
                        return;
                    case 20:
                        eVar2.presentFragment(new t81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new t81());
                        return;
                    case 23:
                        eVar2.presentFragment(new t81());
                        return;
                    case 24:
                        eVar2.presentFragment(new bb3());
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
                    } else if (t9f.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new kp6(i));
                }
            }
        });
        final byte b47 = 23;
        i29 i29Var70 = new i29(ex7.i3, fj6.L0(2131748410), "databaseRow", fj6.L0(2131751600), fj6.L0(2131744236), R.drawable.msg2_data, new Runnable() { // from class: g29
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
                        eVar2.presentFragment(new t81());
                        return;
                    case 20:
                        eVar2.presentFragment(new t81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new t81());
                        return;
                    case 23:
                        eVar2.presentFragment(new t81());
                        return;
                    case 24:
                        eVar2.presentFragment(new bb3());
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
                    } else if (t9f.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new kp6(i));
                }
            }
        });
        final byte b48 = 24;
        i29 i29Var71 = new i29(ex7.j3, fj6.L0(2131747899), fj6.L0(2131751600), R.drawable.msg2_data, new Runnable() { // from class: g29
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
                        eVar2.presentFragment(new t81());
                        return;
                    case 20:
                        eVar2.presentFragment(new t81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new t81());
                        return;
                    case 23:
                        eVar2.presentFragment(new t81());
                        return;
                    case 24:
                        eVar2.presentFragment(new bb3());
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
                    } else if (t9f.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new kp6(i));
                }
            }
        });
        i29Var71.h = "tg://settings/data/usage";
        final byte b49 = 26;
        i29 i29Var72 = new i29(ex7.k3, fj6.L0(2131753721), "mediaDownloadSectionRow", fj6.L0(2131751600), R.drawable.msg2_data, new Runnable() { // from class: g29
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
                        eVar2.presentFragment(new t81());
                        return;
                    case 20:
                        eVar2.presentFragment(new t81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new t81());
                        return;
                    case 23:
                        eVar2.presentFragment(new t81());
                        return;
                    case 24:
                        eVar2.presentFragment(new bb3());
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
                    } else if (t9f.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new kp6(i));
                }
            }
        });
        final byte b50 = 27;
        i29 i29Var73 = new i29(ex7.l3, fj6.L0(2131742195), fj6.L0(2131751600), R.drawable.msg2_data, new Runnable() { // from class: g29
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
                        eVar2.presentFragment(new t81());
                        return;
                    case 20:
                        eVar2.presentFragment(new t81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new t81());
                        return;
                    case 23:
                        eVar2.presentFragment(new t81());
                        return;
                    case 24:
                        eVar2.presentFragment(new bb3());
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
                    } else if (t9f.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new kp6(i));
                }
            }
        });
        final byte b51 = 28;
        i29 i29Var74 = new i29(ex7.m3, fj6.L0(2131742197), fj6.L0(2131751600), R.drawable.msg2_data, new Runnable() { // from class: g29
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
                        eVar2.presentFragment(new t81());
                        return;
                    case 20:
                        eVar2.presentFragment(new t81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new t81());
                        return;
                    case 23:
                        eVar2.presentFragment(new t81());
                        return;
                    case 24:
                        eVar2.presentFragment(new bb3());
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
                    } else if (t9f.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new kp6(i));
                }
            }
        });
        final byte b52 = 29;
        i29 i29Var75 = new i29(ex7.n3, fj6.L0(2131742196), fj6.L0(2131751600), R.drawable.msg2_data, new Runnable() { // from class: g29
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
                        eVar2.presentFragment(new t81());
                        return;
                    case 20:
                        eVar2.presentFragment(new t81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new t81());
                        return;
                    case 23:
                        eVar2.presentFragment(new t81());
                        return;
                    case 24:
                        eVar2.presentFragment(new bb3());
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
                    } else if (t9f.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new kp6(i));
                }
            }
        });
        i29 i29Var76 = new i29(ex7.o3, fj6.L0(2131745639), "resetDownloadRow", fj6.L0(2131751600), R.drawable.msg2_data, new h29(eVar, (byte) 0));
        i29Var76.h = "tg://settings/data/auto-download/reset";
        i29 i29Var77 = new i29(215, fj6.L0(2131743853), "streamSectionRow", fj6.L0(2131751600), R.drawable.msg2_data, new h29(eVar, (byte) 1));
        i29 i29Var78 = new i29(ex7.s3, fj6.L0(2131751067), "enableStreamRow", fj6.L0(2131751600), R.drawable.msg2_data, new xh0(eVar, (byte) 7));
        i29 i29Var79 = new i29(ex7.t3, fj6.L0(2131752539), "callsSectionRow", fj6.L0(2131751600), R.drawable.msg2_data, new xh0(eVar, (byte) 8));
        i29 i29Var80 = new i29(ex7.u3, fj6.L0(2131742639), "useLessDataForCallsRow", fj6.L0(2131751600), R.drawable.msg2_data, new xh0(eVar, (byte) 9));
        i29Var80.h = "tg://settings/data/use-less-data";
        i29 i29Var81 = new i29(ex7.v3, fj6.L0(2131742668), "quickRepliesRow", fj6.L0(2131751600), R.drawable.msg2_data, new xh0(eVar, (byte) 10));
        i29 i29Var82 = new i29(ex7.w3, fj6.L0(2131746132), fj6.L0(2131751600), R.drawable.msg2_data, new xh0(eVar, (byte) 12));
        i29Var82.h = "tg://settings/data/proxy";
        i29 i29Var83 = new i29(ex7.v1, fj6.L0(2131746374), "clearDraftsRow", fj6.L0(2131751600), R.drawable.msg2_data, new xh0(eVar, (byte) 13));
        i29Var83.h = "tg://settings/privacy/data-settings/delete-cloud-drafts";
        i29 i29Var84 = new i29(ex7.y3, fj6.L0(2131745458), "saveToGallerySectionRow", fj6.L0(2131751600), R.drawable.msg2_data, new xh0(eVar, (byte) 14));
        i29 i29Var85 = new i29(ex7.z3, fj6.L0(2131745448), "saveToGalleryPeerRow", fj6.L0(2131751600), fj6.L0(2131745458), R.drawable.msg2_data, new xh0(eVar, (byte) 15));
        i29Var85.h = "tg://settings/data/save-to-photos/chats";
        i29 i29Var86 = new i29(ex7.A3, fj6.L0(2131745455), "saveToGalleryGroupsRow", fj6.L0(2131751600), fj6.L0(2131745458), R.drawable.msg2_data, new xh0(eVar, (byte) 16));
        i29Var86.h = "tg://settings/data/save-to-photos/groups";
        i29 i29Var87 = new i29(ex7.B3, fj6.L0(2131745457), "saveToGalleryChannelsRow", fj6.L0(2131751600), fj6.L0(2131745458), R.drawable.msg2_data, new xh0(eVar, (byte) 18));
        i29Var87.h = "tg://settings/data/save-to-photos/channels";
        i29 i29Var88 = new i29(ex7.W4, fj6.L0(2131752134), R.drawable.msg2_discussion, new xh0(eVar, (byte) 19));
        i29Var88.h = "tg://settings/appearance/themes";
        i29 i29Var89 = new i29(ex7.X4, fj6.L0(2131743606), "textSizeHeaderRow", fj6.L0(2131752134), R.drawable.msg2_discussion, new xh0(eVar, (byte) 20));
        i29Var89.h = "tg://settings/appearance/text-size";
        i29 i29Var90 = new i29(ex7.Y4, fj6.L0(2131752493), fj6.L0(2131752134), R.drawable.msg2_discussion, new xh0(eVar, (byte) 21));
        i29Var90.h = "tg://settings/appearance/wallpapers";
        i29 i29Var91 = new i29(ex7.Z4, fj6.L0(2131745061), null, fj6.L0(2131752134), fj6.L0(2131752168), R.drawable.msg2_discussion, new xh0(eVar, (byte) 22));
        i29 i29Var92 = new i29(ex7.a5, fj6.L0(2131745636), "resetRow", fj6.L0(2131752134), fj6.L0(2131752168), R.drawable.msg2_discussion, new xh0(eVar, (byte) 24));
        i29 i29Var93 = new i29(ex7.c5, fj6.L0(2131751934), "themeHeaderRow", fj6.L0(2131752134), R.drawable.msg2_discussion, new xh0(eVar, (byte) 25));
        i29 i29Var94 = new i29(ex7.p5, fj6.L0(2131752821), null, fj6.L0(2131752134), R.drawable.msg2_discussion, new xh0(eVar, (byte) 26));
        i29 i29Var95 = new i29(ex7.q5, fj6.L0(2131751635), "createNewThemeRow", fj6.L0(2131752134), fj6.L0(2131752821), R.drawable.msg2_discussion, new xh0(eVar, (byte) 27));
        i29Var95.h = "tg://settings/appearance/themes/create";
        i29 i29Var96 = new i29(ex7.r5, fj6.L0(2131752783), "bubbleRadiusHeaderRow", fj6.L0(2131752134), R.drawable.msg2_discussion, new xh0(eVar, (byte) 29));
        i29Var96.h = "tg://settings/appearance/message-corners";
        final byte b53 = 0;
        i29 i29Var97 = new i29(ex7.s5, fj6.L0(2131752149), "chatListHeaderRow", fj6.L0(2131752134), R.drawable.msg2_discussion, new Runnable() { // from class: c29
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
                        mob.t(0, eVar2);
                        break;
                    case 3:
                        mob.t(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new sya());
                        break;
                    case 15:
                        eVar2.presentFragment(new sya());
                        break;
                    case 16:
                        eVar2.presentFragment(new sya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        sya syaVar = new sya();
                        syaVar.w = (byte) 6;
                        syaVar.p0();
                        eVar2.presentFragment(syaVar);
                        break;
                    case 19:
                        sya syaVar2 = new sya();
                        syaVar2.w = (byte) 2;
                        syaVar2.p0();
                        eVar2.presentFragment(syaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        sya syaVar3 = new sya();
                        syaVar3.w = (byte) 1;
                        syaVar3.p0();
                        eVar2.presentFragment(syaVar3);
                        break;
                    case 22:
                        sya syaVar4 = new sya();
                        syaVar4.w = (byte) 4;
                        syaVar4.p0();
                        eVar2.presentFragment(syaVar4);
                        break;
                    case 23:
                        sya syaVar5 = new sya();
                        syaVar5.w = (byte) 3;
                        syaVar5.p0();
                        eVar2.presentFragment(syaVar5);
                        break;
                    case 24:
                        sya syaVar6 = new sya();
                        syaVar6.w = (byte) 10;
                        syaVar6.p0();
                        eVar2.presentFragment(syaVar6);
                        break;
                    case 25:
                        sya syaVar7 = new sya();
                        syaVar7.w = (byte) 11;
                        syaVar7.p0();
                        eVar2.presentFragment(syaVar7);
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
        i29 i29Var98 = new i29(ex7.t5, fj6.L0(2131752146), "swipeGestureHeaderRow", fj6.L0(2131752134), R.drawable.msg2_discussion, new Runnable() { // from class: c29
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
                        mob.t(0, eVar2);
                        break;
                    case 3:
                        mob.t(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new sya());
                        break;
                    case 15:
                        eVar2.presentFragment(new sya());
                        break;
                    case 16:
                        eVar2.presentFragment(new sya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        sya syaVar = new sya();
                        syaVar.w = (byte) 6;
                        syaVar.p0();
                        eVar2.presentFragment(syaVar);
                        break;
                    case 19:
                        sya syaVar2 = new sya();
                        syaVar2.w = (byte) 2;
                        syaVar2.p0();
                        eVar2.presentFragment(syaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        sya syaVar3 = new sya();
                        syaVar3.w = (byte) 1;
                        syaVar3.p0();
                        eVar2.presentFragment(syaVar3);
                        break;
                    case 22:
                        sya syaVar4 = new sya();
                        syaVar4.w = (byte) 4;
                        syaVar4.p0();
                        eVar2.presentFragment(syaVar4);
                        break;
                    case 23:
                        sya syaVar5 = new sya();
                        syaVar5.w = (byte) 3;
                        syaVar5.p0();
                        eVar2.presentFragment(syaVar5);
                        break;
                    case 24:
                        sya syaVar6 = new sya();
                        syaVar6.w = (byte) 10;
                        syaVar6.p0();
                        eVar2.presentFragment(syaVar6);
                        break;
                    case 25:
                        sya syaVar7 = new sya();
                        syaVar7.w = (byte) 11;
                        syaVar7.p0();
                        eVar2.presentFragment(syaVar7);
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
        i29 i29Var99 = new i29(ex7.u5, fj6.L0(2131754193), "appIconHeaderRow", fj6.L0(2131752134), R.drawable.msg2_discussion, new Runnable() { // from class: c29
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
                        mob.t(0, eVar2);
                        break;
                    case 3:
                        mob.t(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new sya());
                        break;
                    case 15:
                        eVar2.presentFragment(new sya());
                        break;
                    case 16:
                        eVar2.presentFragment(new sya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        sya syaVar = new sya();
                        syaVar.w = (byte) 6;
                        syaVar.p0();
                        eVar2.presentFragment(syaVar);
                        break;
                    case 19:
                        sya syaVar2 = new sya();
                        syaVar2.w = (byte) 2;
                        syaVar2.p0();
                        eVar2.presentFragment(syaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        sya syaVar3 = new sya();
                        syaVar3.w = (byte) 1;
                        syaVar3.p0();
                        eVar2.presentFragment(syaVar3);
                        break;
                    case 22:
                        sya syaVar4 = new sya();
                        syaVar4.w = (byte) 4;
                        syaVar4.p0();
                        eVar2.presentFragment(syaVar4);
                        break;
                    case 23:
                        sya syaVar5 = new sya();
                        syaVar5.w = (byte) 3;
                        syaVar5.p0();
                        eVar2.presentFragment(syaVar5);
                        break;
                    case 24:
                        sya syaVar6 = new sya();
                        syaVar6.w = (byte) 10;
                        syaVar6.p0();
                        eVar2.presentFragment(syaVar6);
                        break;
                    case 25:
                        sya syaVar7 = new sya();
                        syaVar7.w = (byte) 11;
                        syaVar7.p0();
                        eVar2.presentFragment(syaVar7);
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
        i29Var99.h = "tg://settings/appearance/app-icon";
        final byte b56 = 3;
        i29 i29Var100 = new i29(ex7.b5, fj6.L0(2131753738), fj6.L0(2131752134), R.drawable.msg2_discussion, new Runnable() { // from class: c29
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
                        mob.t(0, eVar2);
                        break;
                    case 3:
                        mob.t(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new sya());
                        break;
                    case 15:
                        eVar2.presentFragment(new sya());
                        break;
                    case 16:
                        eVar2.presentFragment(new sya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        sya syaVar = new sya();
                        syaVar.w = (byte) 6;
                        syaVar.p0();
                        eVar2.presentFragment(syaVar);
                        break;
                    case 19:
                        sya syaVar2 = new sya();
                        syaVar2.w = (byte) 2;
                        syaVar2.p0();
                        eVar2.presentFragment(syaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        sya syaVar3 = new sya();
                        syaVar3.w = (byte) 1;
                        syaVar3.p0();
                        eVar2.presentFragment(syaVar3);
                        break;
                    case 22:
                        sya syaVar4 = new sya();
                        syaVar4.w = (byte) 4;
                        syaVar4.p0();
                        eVar2.presentFragment(syaVar4);
                        break;
                    case 23:
                        sya syaVar5 = new sya();
                        syaVar5.w = (byte) 3;
                        syaVar5.p0();
                        eVar2.presentFragment(syaVar5);
                        break;
                    case 24:
                        sya syaVar6 = new sya();
                        syaVar6.w = (byte) 10;
                        syaVar6.p0();
                        eVar2.presentFragment(syaVar6);
                        break;
                    case 25:
                        sya syaVar7 = new sya();
                        syaVar7.w = (byte) 11;
                        syaVar7.p0();
                        eVar2.presentFragment(syaVar7);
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
        i29 i29Var101 = new i29(ex7.y5, fj6.L0(2131747785), "nextMediaTapRow", fj6.L0(2131752134), R.drawable.msg2_discussion, new Runnable() { // from class: c29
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
                        mob.t(0, eVar2);
                        break;
                    case 3:
                        mob.t(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new sya());
                        break;
                    case 15:
                        eVar2.presentFragment(new sya());
                        break;
                    case 16:
                        eVar2.presentFragment(new sya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        sya syaVar = new sya();
                        syaVar.w = (byte) 6;
                        syaVar.p0();
                        eVar2.presentFragment(syaVar);
                        break;
                    case 19:
                        sya syaVar2 = new sya();
                        syaVar2.w = (byte) 2;
                        syaVar2.p0();
                        eVar2.presentFragment(syaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        sya syaVar3 = new sya();
                        syaVar3.w = (byte) 1;
                        syaVar3.p0();
                        eVar2.presentFragment(syaVar3);
                        break;
                    case 22:
                        sya syaVar4 = new sya();
                        syaVar4.w = (byte) 4;
                        syaVar4.p0();
                        eVar2.presentFragment(syaVar4);
                        break;
                    case 23:
                        sya syaVar5 = new sya();
                        syaVar5.w = (byte) 3;
                        syaVar5.p0();
                        eVar2.presentFragment(syaVar5);
                        break;
                    case 24:
                        sya syaVar6 = new sya();
                        syaVar6.w = (byte) 10;
                        syaVar6.p0();
                        eVar2.presentFragment(syaVar6);
                        break;
                    case 25:
                        sya syaVar7 = new sya();
                        syaVar7.w = (byte) 11;
                        syaVar7.p0();
                        eVar2.presentFragment(syaVar7);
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
        i29Var101.h = "tg://settings/appearance/tap-for-next-media";
        final byte b58 = 6;
        i29 i29Var102 = new i29(ex7.x5, fj6.L0(2131745958), "raiseToListenRow", fj6.L0(2131752134), R.drawable.msg2_discussion, new Runnable() { // from class: c29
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
                        mob.t(0, eVar2);
                        break;
                    case 3:
                        mob.t(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new sya());
                        break;
                    case 15:
                        eVar2.presentFragment(new sya());
                        break;
                    case 16:
                        eVar2.presentFragment(new sya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        sya syaVar = new sya();
                        syaVar.w = (byte) 6;
                        syaVar.p0();
                        eVar2.presentFragment(syaVar);
                        break;
                    case 19:
                        sya syaVar2 = new sya();
                        syaVar2.w = (byte) 2;
                        syaVar2.p0();
                        eVar2.presentFragment(syaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        sya syaVar3 = new sya();
                        syaVar3.w = (byte) 1;
                        syaVar3.p0();
                        eVar2.presentFragment(syaVar3);
                        break;
                    case 22:
                        sya syaVar4 = new sya();
                        syaVar4.w = (byte) 4;
                        syaVar4.p0();
                        eVar2.presentFragment(syaVar4);
                        break;
                    case 23:
                        sya syaVar5 = new sya();
                        syaVar5.w = (byte) 3;
                        syaVar5.p0();
                        eVar2.presentFragment(syaVar5);
                        break;
                    case 24:
                        sya syaVar6 = new sya();
                        syaVar6.w = (byte) 10;
                        syaVar6.p0();
                        eVar2.presentFragment(syaVar6);
                        break;
                    case 25:
                        sya syaVar7 = new sya();
                        syaVar7.w = (byte) 11;
                        syaVar7.p0();
                        eVar2.presentFragment(syaVar7);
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
        i29Var102.h = "tg://settings/data/raise-to-listen";
        final byte b59 = 7;
        i29 i29Var103 = new i29(ex7.g5, fj6.L0(2131745956), "raiseToSpeakRow", fj6.L0(2131752134), R.drawable.msg2_discussion, new Runnable() { // from class: c29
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
                        mob.t(0, eVar2);
                        break;
                    case 3:
                        mob.t(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new sya());
                        break;
                    case 15:
                        eVar2.presentFragment(new sya());
                        break;
                    case 16:
                        eVar2.presentFragment(new sya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        sya syaVar = new sya();
                        syaVar.w = (byte) 6;
                        syaVar.p0();
                        eVar2.presentFragment(syaVar);
                        break;
                    case 19:
                        sya syaVar2 = new sya();
                        syaVar2.w = (byte) 2;
                        syaVar2.p0();
                        eVar2.presentFragment(syaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        sya syaVar3 = new sya();
                        syaVar3.w = (byte) 1;
                        syaVar3.p0();
                        eVar2.presentFragment(syaVar3);
                        break;
                    case 22:
                        sya syaVar4 = new sya();
                        syaVar4.w = (byte) 4;
                        syaVar4.p0();
                        eVar2.presentFragment(syaVar4);
                        break;
                    case 23:
                        sya syaVar5 = new sya();
                        syaVar5.w = (byte) 3;
                        syaVar5.p0();
                        eVar2.presentFragment(syaVar5);
                        break;
                    case 24:
                        sya syaVar6 = new sya();
                        syaVar6.w = (byte) 10;
                        syaVar6.p0();
                        eVar2.presentFragment(syaVar6);
                        break;
                    case 25:
                        sya syaVar7 = new sya();
                        syaVar7.w = (byte) 11;
                        syaVar7.p0();
                        eVar2.presentFragment(syaVar7);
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
        i29Var103.h = "tg://settings/data/raise-to-speak";
        final byte b60 = 8;
        i29 i29Var104 = new i29(ex7.w5, fj6.L0(2131746964), "pauseOnMediaRow", fj6.L0(2131752134), R.drawable.msg2_discussion, new Runnable() { // from class: c29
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
                        mob.t(0, eVar2);
                        break;
                    case 3:
                        mob.t(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new sya());
                        break;
                    case 15:
                        eVar2.presentFragment(new sya());
                        break;
                    case 16:
                        eVar2.presentFragment(new sya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        sya syaVar = new sya();
                        syaVar.w = (byte) 6;
                        syaVar.p0();
                        eVar2.presentFragment(syaVar);
                        break;
                    case 19:
                        sya syaVar2 = new sya();
                        syaVar2.w = (byte) 2;
                        syaVar2.p0();
                        eVar2.presentFragment(syaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        sya syaVar3 = new sya();
                        syaVar3.w = (byte) 1;
                        syaVar3.p0();
                        eVar2.presentFragment(syaVar3);
                        break;
                    case 22:
                        sya syaVar4 = new sya();
                        syaVar4.w = (byte) 4;
                        syaVar4.p0();
                        eVar2.presentFragment(syaVar4);
                        break;
                    case 23:
                        sya syaVar5 = new sya();
                        syaVar5.w = (byte) 3;
                        syaVar5.p0();
                        eVar2.presentFragment(syaVar5);
                        break;
                    case 24:
                        sya syaVar6 = new sya();
                        syaVar6.w = (byte) 10;
                        syaVar6.p0();
                        eVar2.presentFragment(syaVar6);
                        break;
                    case 25:
                        sya syaVar7 = new sya();
                        syaVar7.w = (byte) 11;
                        syaVar7.p0();
                        eVar2.presentFragment(syaVar7);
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
        i29Var104.h = "tg://settings/data/pause-music";
        final byte b61 = 10;
        i29 i29Var105 = new i29(ex7.v5, fj6.L0(2131748040), "bluetoothScoRow", fj6.L0(2131752134), R.drawable.msg2_discussion, new Runnable() { // from class: c29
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
                        mob.t(0, eVar2);
                        break;
                    case 3:
                        mob.t(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new sya());
                        break;
                    case 15:
                        eVar2.presentFragment(new sya());
                        break;
                    case 16:
                        eVar2.presentFragment(new sya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        sya syaVar = new sya();
                        syaVar.w = (byte) 6;
                        syaVar.p0();
                        eVar2.presentFragment(syaVar);
                        break;
                    case 19:
                        sya syaVar2 = new sya();
                        syaVar2.w = (byte) 2;
                        syaVar2.p0();
                        eVar2.presentFragment(syaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        sya syaVar3 = new sya();
                        syaVar3.w = (byte) 1;
                        syaVar3.p0();
                        eVar2.presentFragment(syaVar3);
                        break;
                    case 22:
                        sya syaVar4 = new sya();
                        syaVar4.w = (byte) 4;
                        syaVar4.p0();
                        eVar2.presentFragment(syaVar4);
                        break;
                    case 23:
                        sya syaVar5 = new sya();
                        syaVar5.w = (byte) 3;
                        syaVar5.p0();
                        eVar2.presentFragment(syaVar5);
                        break;
                    case 24:
                        sya syaVar6 = new sya();
                        syaVar6.w = (byte) 10;
                        syaVar6.p0();
                        eVar2.presentFragment(syaVar6);
                        break;
                    case 25:
                        sya syaVar7 = new sya();
                        syaVar7.w = (byte) 11;
                        syaVar7.p0();
                        eVar2.presentFragment(syaVar7);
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
        i29 i29Var106 = new i29(ex7.e5, fj6.L0(2131751361), "directShareRow", fj6.L0(2131752134), R.drawable.msg2_discussion, new Runnable() { // from class: c29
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
                        mob.t(0, eVar2);
                        break;
                    case 3:
                        mob.t(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new sya());
                        break;
                    case 15:
                        eVar2.presentFragment(new sya());
                        break;
                    case 16:
                        eVar2.presentFragment(new sya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        sya syaVar = new sya();
                        syaVar.w = (byte) 6;
                        syaVar.p0();
                        eVar2.presentFragment(syaVar);
                        break;
                    case 19:
                        sya syaVar2 = new sya();
                        syaVar2.w = (byte) 2;
                        syaVar2.p0();
                        eVar2.presentFragment(syaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        sya syaVar3 = new sya();
                        syaVar3.w = (byte) 1;
                        syaVar3.p0();
                        eVar2.presentFragment(syaVar3);
                        break;
                    case 22:
                        sya syaVar4 = new sya();
                        syaVar4.w = (byte) 4;
                        syaVar4.p0();
                        eVar2.presentFragment(syaVar4);
                        break;
                    case 23:
                        sya syaVar5 = new sya();
                        syaVar5.w = (byte) 3;
                        syaVar5.p0();
                        eVar2.presentFragment(syaVar5);
                        break;
                    case 24:
                        sya syaVar6 = new sya();
                        syaVar6.w = (byte) 10;
                        syaVar6.p0();
                        eVar2.presentFragment(syaVar6);
                        break;
                    case 25:
                        sya syaVar7 = new sya();
                        syaVar7.w = (byte) 11;
                        syaVar7.p0();
                        eVar2.presentFragment(syaVar7);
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
        i29 i29Var107 = new i29(ex7.h5, fj6.L0(2131745155), "sendByEnterRow", fj6.L0(2131752134), R.drawable.msg2_discussion, new Runnable() { // from class: c29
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
                        mob.t(0, eVar2);
                        break;
                    case 3:
                        mob.t(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new sya());
                        break;
                    case 15:
                        eVar2.presentFragment(new sya());
                        break;
                    case 16:
                        eVar2.presentFragment(new sya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        sya syaVar = new sya();
                        syaVar.w = (byte) 6;
                        syaVar.p0();
                        eVar2.presentFragment(syaVar);
                        break;
                    case 19:
                        sya syaVar2 = new sya();
                        syaVar2.w = (byte) 2;
                        syaVar2.p0();
                        eVar2.presentFragment(syaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        sya syaVar3 = new sya();
                        syaVar3.w = (byte) 1;
                        syaVar3.p0();
                        eVar2.presentFragment(syaVar3);
                        break;
                    case 22:
                        sya syaVar4 = new sya();
                        syaVar4.w = (byte) 4;
                        syaVar4.p0();
                        eVar2.presentFragment(syaVar4);
                        break;
                    case 23:
                        sya syaVar5 = new sya();
                        syaVar5.w = (byte) 3;
                        syaVar5.p0();
                        eVar2.presentFragment(syaVar5);
                        break;
                    case 24:
                        sya syaVar6 = new sya();
                        syaVar6.w = (byte) 10;
                        syaVar6.p0();
                        eVar2.presentFragment(syaVar6);
                        break;
                    case 25:
                        sya syaVar7 = new sya();
                        syaVar7.w = (byte) 11;
                        syaVar7.p0();
                        eVar2.presentFragment(syaVar7);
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
        i29 i29Var108 = new i29(ex7.o5, fj6.L0(2131751290), "distanceRow", fj6.L0(2131752134), R.drawable.msg2_discussion, new Runnable() { // from class: c29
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
                        mob.t(0, eVar2);
                        break;
                    case 3:
                        mob.t(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new sya());
                        break;
                    case 15:
                        eVar2.presentFragment(new sya());
                        break;
                    case 16:
                        eVar2.presentFragment(new sya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        sya syaVar = new sya();
                        syaVar.w = (byte) 6;
                        syaVar.p0();
                        eVar2.presentFragment(syaVar);
                        break;
                    case 19:
                        sya syaVar2 = new sya();
                        syaVar2.w = (byte) 2;
                        syaVar2.p0();
                        eVar2.presentFragment(syaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        sya syaVar3 = new sya();
                        syaVar3.w = (byte) 1;
                        syaVar3.p0();
                        eVar2.presentFragment(syaVar3);
                        break;
                    case 22:
                        sya syaVar4 = new sya();
                        syaVar4.w = (byte) 4;
                        syaVar4.p0();
                        eVar2.presentFragment(syaVar4);
                        break;
                    case 23:
                        sya syaVar5 = new sya();
                        syaVar5.w = (byte) 3;
                        syaVar5.p0();
                        eVar2.presentFragment(syaVar5);
                        break;
                    case 24:
                        sya syaVar6 = new sya();
                        syaVar6.w = (byte) 10;
                        syaVar6.p0();
                        eVar2.presentFragment(syaVar6);
                        break;
                    case 25:
                        sya syaVar7 = new sya();
                        syaVar7.w = (byte) 11;
                        syaVar7.p0();
                        eVar2.presentFragment(syaVar7);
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
        i29 i29Var109 = new i29(1000, fj6.L0(2131744724), fj6.L0(2131752134), R.drawable.msg2_speech, new Runnable() { // from class: c29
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
                        mob.t(0, eVar2);
                        break;
                    case 3:
                        mob.t(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new sya());
                        break;
                    case 15:
                        eVar2.presentFragment(new sya());
                        break;
                    case 16:
                        eVar2.presentFragment(new sya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        sya syaVar = new sya();
                        syaVar.w = (byte) 6;
                        syaVar.p0();
                        eVar2.presentFragment(syaVar);
                        break;
                    case 19:
                        sya syaVar2 = new sya();
                        syaVar2.w = (byte) 2;
                        syaVar2.p0();
                        eVar2.presentFragment(syaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        sya syaVar3 = new sya();
                        syaVar3.w = (byte) 1;
                        syaVar3.p0();
                        eVar2.presentFragment(syaVar3);
                        break;
                    case 22:
                        sya syaVar4 = new sya();
                        syaVar4.w = (byte) 4;
                        syaVar4.p0();
                        eVar2.presentFragment(syaVar4);
                        break;
                    case 23:
                        sya syaVar5 = new sya();
                        syaVar5.w = (byte) 3;
                        syaVar5.p0();
                        eVar2.presentFragment(syaVar5);
                        break;
                    case 24:
                        sya syaVar6 = new sya();
                        syaVar6.w = (byte) 10;
                        syaVar6.p0();
                        eVar2.presentFragment(syaVar6);
                        break;
                    case 25:
                        sya syaVar7 = new sya();
                        syaVar7.w = (byte) 11;
                        syaVar7.p0();
                        eVar2.presentFragment(syaVar7);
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
        i29 i29Var110 = new i29(1001, fj6.L0(2131744721), null, fj6.L0(2131752134), fj6.L0(2131744724), R.drawable.msg2_speech, new Runnable() { // from class: c29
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
                        mob.t(0, eVar2);
                        break;
                    case 3:
                        mob.t(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new sya());
                        break;
                    case 15:
                        eVar2.presentFragment(new sya());
                        break;
                    case 16:
                        eVar2.presentFragment(new sya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        sya syaVar = new sya();
                        syaVar.w = (byte) 6;
                        syaVar.p0();
                        eVar2.presentFragment(syaVar);
                        break;
                    case 19:
                        sya syaVar2 = new sya();
                        syaVar2.w = (byte) 2;
                        syaVar2.p0();
                        eVar2.presentFragment(syaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        sya syaVar3 = new sya();
                        syaVar3.w = (byte) 1;
                        syaVar3.p0();
                        eVar2.presentFragment(syaVar3);
                        break;
                    case 22:
                        sya syaVar4 = new sya();
                        syaVar4.w = (byte) 4;
                        syaVar4.p0();
                        eVar2.presentFragment(syaVar4);
                        break;
                    case 23:
                        sya syaVar5 = new sya();
                        syaVar5.w = (byte) 3;
                        syaVar5.p0();
                        eVar2.presentFragment(syaVar5);
                        break;
                    case 24:
                        sya syaVar6 = new sya();
                        syaVar6.w = (byte) 10;
                        syaVar6.p0();
                        eVar2.presentFragment(syaVar6);
                        break;
                    case 25:
                        sya syaVar7 = new sya();
                        syaVar7.w = (byte) 11;
                        syaVar7.p0();
                        eVar2.presentFragment(syaVar7);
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
        i29 i29Var111 = new i29(1002, fj6.L0(2131744755), null, fj6.L0(2131752134), fj6.L0(2131744724), R.drawable.msg2_speech, new Runnable() { // from class: c29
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
                        mob.t(0, eVar2);
                        break;
                    case 3:
                        mob.t(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new sya());
                        break;
                    case 15:
                        eVar2.presentFragment(new sya());
                        break;
                    case 16:
                        eVar2.presentFragment(new sya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        sya syaVar = new sya();
                        syaVar.w = (byte) 6;
                        syaVar.p0();
                        eVar2.presentFragment(syaVar);
                        break;
                    case 19:
                        sya syaVar2 = new sya();
                        syaVar2.w = (byte) 2;
                        syaVar2.p0();
                        eVar2.presentFragment(syaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        sya syaVar3 = new sya();
                        syaVar3.w = (byte) 1;
                        syaVar3.p0();
                        eVar2.presentFragment(syaVar3);
                        break;
                    case 22:
                        sya syaVar4 = new sya();
                        syaVar4.w = (byte) 4;
                        syaVar4.p0();
                        eVar2.presentFragment(syaVar4);
                        break;
                    case 23:
                        sya syaVar5 = new sya();
                        syaVar5.w = (byte) 3;
                        syaVar5.p0();
                        eVar2.presentFragment(syaVar5);
                        break;
                    case 24:
                        sya syaVar6 = new sya();
                        syaVar6.w = (byte) 10;
                        syaVar6.p0();
                        eVar2.presentFragment(syaVar6);
                        break;
                    case 25:
                        sya syaVar7 = new sya();
                        syaVar7.w = (byte) 11;
                        syaVar7.p0();
                        eVar2.presentFragment(syaVar7);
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
        i29 i29Var112 = new i29(1003, fj6.L0(2131744729), null, fj6.L0(2131752134), fj6.L0(2131744724), R.drawable.msg2_speech, new Runnable() { // from class: c29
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
                        mob.t(0, eVar2);
                        break;
                    case 3:
                        mob.t(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new sya());
                        break;
                    case 15:
                        eVar2.presentFragment(new sya());
                        break;
                    case 16:
                        eVar2.presentFragment(new sya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        sya syaVar = new sya();
                        syaVar.w = (byte) 6;
                        syaVar.p0();
                        eVar2.presentFragment(syaVar);
                        break;
                    case 19:
                        sya syaVar2 = new sya();
                        syaVar2.w = (byte) 2;
                        syaVar2.p0();
                        eVar2.presentFragment(syaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        sya syaVar3 = new sya();
                        syaVar3.w = (byte) 1;
                        syaVar3.p0();
                        eVar2.presentFragment(syaVar3);
                        break;
                    case 22:
                        sya syaVar4 = new sya();
                        syaVar4.w = (byte) 4;
                        syaVar4.p0();
                        eVar2.presentFragment(syaVar4);
                        break;
                    case 23:
                        sya syaVar5 = new sya();
                        syaVar5.w = (byte) 3;
                        syaVar5.p0();
                        eVar2.presentFragment(syaVar5);
                        break;
                    case 24:
                        sya syaVar6 = new sya();
                        syaVar6.w = (byte) 10;
                        syaVar6.p0();
                        eVar2.presentFragment(syaVar6);
                        break;
                    case 25:
                        sya syaVar7 = new sya();
                        syaVar7.w = (byte) 11;
                        syaVar7.p0();
                        eVar2.presentFragment(syaVar7);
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
        i29 i29Var113 = new i29(1004, fj6.L0(2131744737), null, fj6.L0(2131752134), fj6.L0(2131744724), R.drawable.msg2_speech, new Runnable() { // from class: c29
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
                        mob.t(0, eVar2);
                        break;
                    case 3:
                        mob.t(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new sya());
                        break;
                    case 15:
                        eVar2.presentFragment(new sya());
                        break;
                    case 16:
                        eVar2.presentFragment(new sya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        sya syaVar = new sya();
                        syaVar.w = (byte) 6;
                        syaVar.p0();
                        eVar2.presentFragment(syaVar);
                        break;
                    case 19:
                        sya syaVar2 = new sya();
                        syaVar2.w = (byte) 2;
                        syaVar2.p0();
                        eVar2.presentFragment(syaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        sya syaVar3 = new sya();
                        syaVar3.w = (byte) 1;
                        syaVar3.p0();
                        eVar2.presentFragment(syaVar3);
                        break;
                    case 22:
                        sya syaVar4 = new sya();
                        syaVar4.w = (byte) 4;
                        syaVar4.p0();
                        eVar2.presentFragment(syaVar4);
                        break;
                    case 23:
                        sya syaVar5 = new sya();
                        syaVar5.w = (byte) 3;
                        syaVar5.p0();
                        eVar2.presentFragment(syaVar5);
                        break;
                    case 24:
                        sya syaVar6 = new sya();
                        syaVar6.w = (byte) 10;
                        syaVar6.p0();
                        eVar2.presentFragment(syaVar6);
                        break;
                    case 25:
                        sya syaVar7 = new sya();
                        syaVar7.w = (byte) 11;
                        syaVar7.p0();
                        eVar2.presentFragment(syaVar7);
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
        i29 i29Var114 = new i29(1005, fj6.L0(2131744756), null, fj6.L0(2131752134), fj6.L0(2131744724), R.drawable.msg2_speech, new Runnable() { // from class: c29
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
                        mob.t(0, eVar2);
                        break;
                    case 3:
                        mob.t(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new sya());
                        break;
                    case 15:
                        eVar2.presentFragment(new sya());
                        break;
                    case 16:
                        eVar2.presentFragment(new sya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        sya syaVar = new sya();
                        syaVar.w = (byte) 6;
                        syaVar.p0();
                        eVar2.presentFragment(syaVar);
                        break;
                    case 19:
                        sya syaVar2 = new sya();
                        syaVar2.w = (byte) 2;
                        syaVar2.p0();
                        eVar2.presentFragment(syaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        sya syaVar3 = new sya();
                        syaVar3.w = (byte) 1;
                        syaVar3.p0();
                        eVar2.presentFragment(syaVar3);
                        break;
                    case 22:
                        sya syaVar4 = new sya();
                        syaVar4.w = (byte) 4;
                        syaVar4.p0();
                        eVar2.presentFragment(syaVar4);
                        break;
                    case 23:
                        sya syaVar5 = new sya();
                        syaVar5.w = (byte) 3;
                        syaVar5.p0();
                        eVar2.presentFragment(syaVar5);
                        break;
                    case 24:
                        sya syaVar6 = new sya();
                        syaVar6.w = (byte) 10;
                        syaVar6.p0();
                        eVar2.presentFragment(syaVar6);
                        break;
                    case 25:
                        sya syaVar7 = new sya();
                        syaVar7.w = (byte) 11;
                        syaVar7.p0();
                        eVar2.presentFragment(syaVar7);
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
        i29 i29Var115 = new i29(1006, fj6.L0(2131744754), null, fj6.L0(2131752134), fj6.L0(2131744724), R.drawable.msg2_speech, new Runnable() { // from class: c29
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
                        mob.t(0, eVar2);
                        break;
                    case 3:
                        mob.t(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new sya());
                        break;
                    case 15:
                        eVar2.presentFragment(new sya());
                        break;
                    case 16:
                        eVar2.presentFragment(new sya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        sya syaVar = new sya();
                        syaVar.w = (byte) 6;
                        syaVar.p0();
                        eVar2.presentFragment(syaVar);
                        break;
                    case 19:
                        sya syaVar2 = new sya();
                        syaVar2.w = (byte) 2;
                        syaVar2.p0();
                        eVar2.presentFragment(syaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        sya syaVar3 = new sya();
                        syaVar3.w = (byte) 1;
                        syaVar3.p0();
                        eVar2.presentFragment(syaVar3);
                        break;
                    case 22:
                        sya syaVar4 = new sya();
                        syaVar4.w = (byte) 4;
                        syaVar4.p0();
                        eVar2.presentFragment(syaVar4);
                        break;
                    case 23:
                        sya syaVar5 = new sya();
                        syaVar5.w = (byte) 3;
                        syaVar5.p0();
                        eVar2.presentFragment(syaVar5);
                        break;
                    case 24:
                        sya syaVar6 = new sya();
                        syaVar6.w = (byte) 10;
                        syaVar6.p0();
                        eVar2.presentFragment(syaVar6);
                        break;
                    case 25:
                        sya syaVar7 = new sya();
                        syaVar7.w = (byte) 11;
                        syaVar7.p0();
                        eVar2.presentFragment(syaVar7);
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
        i29 i29Var116 = new i29(1007, fj6.L0(2131744698), null, fj6.L0(2131752134), fj6.L0(2131744724), R.drawable.msg2_speech, new Runnable() { // from class: c29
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
                        mob.t(0, eVar2);
                        break;
                    case 3:
                        mob.t(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new sya());
                        break;
                    case 15:
                        eVar2.presentFragment(new sya());
                        break;
                    case 16:
                        eVar2.presentFragment(new sya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        sya syaVar = new sya();
                        syaVar.w = (byte) 6;
                        syaVar.p0();
                        eVar2.presentFragment(syaVar);
                        break;
                    case 19:
                        sya syaVar2 = new sya();
                        syaVar2.w = (byte) 2;
                        syaVar2.p0();
                        eVar2.presentFragment(syaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        sya syaVar3 = new sya();
                        syaVar3.w = (byte) 1;
                        syaVar3.p0();
                        eVar2.presentFragment(syaVar3);
                        break;
                    case 22:
                        sya syaVar4 = new sya();
                        syaVar4.w = (byte) 4;
                        syaVar4.p0();
                        eVar2.presentFragment(syaVar4);
                        break;
                    case 23:
                        sya syaVar5 = new sya();
                        syaVar5.w = (byte) 3;
                        syaVar5.p0();
                        eVar2.presentFragment(syaVar5);
                        break;
                    case 24:
                        sya syaVar6 = new sya();
                        syaVar6.w = (byte) 10;
                        syaVar6.p0();
                        eVar2.presentFragment(syaVar6);
                        break;
                    case 25:
                        sya syaVar7 = new sya();
                        syaVar7.w = (byte) 11;
                        syaVar7.p0();
                        eVar2.presentFragment(syaVar7);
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
        i29 i29Var117 = new i29(1008, fj6.L0(2131744696), null, fj6.L0(2131752134), fj6.L0(2131744724), R.drawable.msg2_speech, new Runnable() { // from class: c29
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
                        mob.t(0, eVar2);
                        break;
                    case 3:
                        mob.t(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new sya());
                        break;
                    case 15:
                        eVar2.presentFragment(new sya());
                        break;
                    case 16:
                        eVar2.presentFragment(new sya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        sya syaVar = new sya();
                        syaVar.w = (byte) 6;
                        syaVar.p0();
                        eVar2.presentFragment(syaVar);
                        break;
                    case 19:
                        sya syaVar2 = new sya();
                        syaVar2.w = (byte) 2;
                        syaVar2.p0();
                        eVar2.presentFragment(syaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        sya syaVar3 = new sya();
                        syaVar3.w = (byte) 1;
                        syaVar3.p0();
                        eVar2.presentFragment(syaVar3);
                        break;
                    case 22:
                        sya syaVar4 = new sya();
                        syaVar4.w = (byte) 4;
                        syaVar4.p0();
                        eVar2.presentFragment(syaVar4);
                        break;
                    case 23:
                        sya syaVar5 = new sya();
                        syaVar5.w = (byte) 3;
                        syaVar5.p0();
                        eVar2.presentFragment(syaVar5);
                        break;
                    case 24:
                        sya syaVar6 = new sya();
                        syaVar6.w = (byte) 10;
                        syaVar6.p0();
                        eVar2.presentFragment(syaVar6);
                        break;
                    case 25:
                        sya syaVar7 = new sya();
                        syaVar7.w = (byte) 11;
                        syaVar7.p0();
                        eVar2.presentFragment(syaVar7);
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
        i29 i29Var118 = new i29(1009, fj6.L0(2131744700), null, fj6.L0(2131752134), fj6.L0(2131744724), R.drawable.msg2_speech, new Runnable() { // from class: c29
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
                        mob.t(0, eVar2);
                        break;
                    case 3:
                        mob.t(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new sya());
                        break;
                    case 15:
                        eVar2.presentFragment(new sya());
                        break;
                    case 16:
                        eVar2.presentFragment(new sya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        sya syaVar = new sya();
                        syaVar.w = (byte) 6;
                        syaVar.p0();
                        eVar2.presentFragment(syaVar);
                        break;
                    case 19:
                        sya syaVar2 = new sya();
                        syaVar2.w = (byte) 2;
                        syaVar2.p0();
                        eVar2.presentFragment(syaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        sya syaVar3 = new sya();
                        syaVar3.w = (byte) 1;
                        syaVar3.p0();
                        eVar2.presentFragment(syaVar3);
                        break;
                    case 22:
                        sya syaVar4 = new sya();
                        syaVar4.w = (byte) 4;
                        syaVar4.p0();
                        eVar2.presentFragment(syaVar4);
                        break;
                    case 23:
                        sya syaVar5 = new sya();
                        syaVar5.w = (byte) 3;
                        syaVar5.p0();
                        eVar2.presentFragment(syaVar5);
                        break;
                    case 24:
                        sya syaVar6 = new sya();
                        syaVar6.w = (byte) 10;
                        syaVar6.p0();
                        eVar2.presentFragment(syaVar6);
                        break;
                    case 25:
                        sya syaVar7 = new sya();
                        syaVar7.w = (byte) 11;
                        syaVar7.p0();
                        eVar2.presentFragment(syaVar7);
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
        i29 i29Var119 = new i29(600, fj6.L0(2131744277), R.drawable.msg2_sticker, new Runnable() { // from class: c29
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
                        mob.t(0, eVar2);
                        break;
                    case 3:
                        mob.t(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new sya());
                        break;
                    case 15:
                        eVar2.presentFragment(new sya());
                        break;
                    case 16:
                        eVar2.presentFragment(new sya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        sya syaVar = new sya();
                        syaVar.w = (byte) 6;
                        syaVar.p0();
                        eVar2.presentFragment(syaVar);
                        break;
                    case 19:
                        sya syaVar2 = new sya();
                        syaVar2.w = (byte) 2;
                        syaVar2.p0();
                        eVar2.presentFragment(syaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        sya syaVar3 = new sya();
                        syaVar3.w = (byte) 1;
                        syaVar3.p0();
                        eVar2.presentFragment(syaVar3);
                        break;
                    case 22:
                        sya syaVar4 = new sya();
                        syaVar4.w = (byte) 4;
                        syaVar4.p0();
                        eVar2.presentFragment(syaVar4);
                        break;
                    case 23:
                        sya syaVar5 = new sya();
                        syaVar5.w = (byte) 3;
                        syaVar5.p0();
                        eVar2.presentFragment(syaVar5);
                        break;
                    case 24:
                        sya syaVar6 = new sya();
                        syaVar6.w = (byte) 10;
                        syaVar6.p0();
                        eVar2.presentFragment(syaVar6);
                        break;
                    case 25:
                        sya syaVar7 = new sya();
                        syaVar7.w = (byte) 11;
                        syaVar7.p0();
                        eVar2.presentFragment(syaVar7);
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
        i29Var119.h = "tg://settings/appearance/stickers-and-emoji";
        final byte b76 = 27;
        i29 i29Var120 = new i29(601, fj6.L0(2131743817), "suggestRow", fj6.L0(2131744277), R.drawable.msg2_sticker, new Runnable() { // from class: c29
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
                        mob.t(0, eVar2);
                        break;
                    case 3:
                        mob.t(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new sya());
                        break;
                    case 15:
                        eVar2.presentFragment(new sya());
                        break;
                    case 16:
                        eVar2.presentFragment(new sya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        sya syaVar = new sya();
                        syaVar.w = (byte) 6;
                        syaVar.p0();
                        eVar2.presentFragment(syaVar);
                        break;
                    case 19:
                        sya syaVar2 = new sya();
                        syaVar2.w = (byte) 2;
                        syaVar2.p0();
                        eVar2.presentFragment(syaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        sya syaVar3 = new sya();
                        syaVar3.w = (byte) 1;
                        syaVar3.p0();
                        eVar2.presentFragment(syaVar3);
                        break;
                    case 22:
                        sya syaVar4 = new sya();
                        syaVar4.w = (byte) 4;
                        syaVar4.p0();
                        eVar2.presentFragment(syaVar4);
                        break;
                    case 23:
                        sya syaVar5 = new sya();
                        syaVar5.w = (byte) 3;
                        syaVar5.p0();
                        eVar2.presentFragment(syaVar5);
                        break;
                    case 24:
                        sya syaVar6 = new sya();
                        syaVar6.w = (byte) 10;
                        syaVar6.p0();
                        eVar2.presentFragment(syaVar6);
                        break;
                    case 25:
                        sya syaVar7 = new sya();
                        syaVar7.w = (byte) 11;
                        syaVar7.p0();
                        eVar2.presentFragment(syaVar7);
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
        i29 i29Var121 = new i29(602, fj6.L0(2131750756), "featuredStickersHeaderRow", fj6.L0(2131744277), R.drawable.msg2_sticker, new Runnable() { // from class: c29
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
                        mob.t(0, eVar2);
                        break;
                    case 3:
                        mob.t(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new sya());
                        break;
                    case 15:
                        eVar2.presentFragment(new sya());
                        break;
                    case 16:
                        eVar2.presentFragment(new sya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        sya syaVar = new sya();
                        syaVar.w = (byte) 6;
                        syaVar.p0();
                        eVar2.presentFragment(syaVar);
                        break;
                    case 19:
                        sya syaVar2 = new sya();
                        syaVar2.w = (byte) 2;
                        syaVar2.p0();
                        eVar2.presentFragment(syaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        sya syaVar3 = new sya();
                        syaVar3.w = (byte) 1;
                        syaVar3.p0();
                        eVar2.presentFragment(syaVar3);
                        break;
                    case 22:
                        sya syaVar4 = new sya();
                        syaVar4.w = (byte) 4;
                        syaVar4.p0();
                        eVar2.presentFragment(syaVar4);
                        break;
                    case 23:
                        sya syaVar5 = new sya();
                        syaVar5.w = (byte) 3;
                        syaVar5.p0();
                        eVar2.presentFragment(syaVar5);
                        break;
                    case 24:
                        sya syaVar6 = new sya();
                        syaVar6.w = (byte) 10;
                        syaVar6.p0();
                        eVar2.presentFragment(syaVar6);
                        break;
                    case 25:
                        sya syaVar7 = new sya();
                        syaVar7.w = (byte) 11;
                        syaVar7.p0();
                        eVar2.presentFragment(syaVar7);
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
        i29 i29Var122 = new i29(603, fj6.L0(2131748285), null, fj6.L0(2131744277), R.drawable.msg2_sticker, new Runnable() { // from class: d29
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b78;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        dv8 dv8Var = new dv8(eVar2, 0, false);
                        dv8Var.B0();
                        eVar2.showDialog(dv8Var);
                        break;
                    case 1:
                        dv8 dv8Var2 = new dv8(eVar2, 11, false);
                        dv8Var2.B0();
                        eVar2.showDialog(dv8Var2);
                        break;
                    case 2:
                        dv8 dv8Var3 = new dv8(eVar2, 1, false);
                        dv8Var3.B0();
                        eVar2.showDialog(dv8Var3);
                        break;
                    case 3:
                        dv8 dv8Var4 = new dv8(eVar2, 2, false);
                        dv8Var4.B0();
                        eVar2.showDialog(dv8Var4);
                        break;
                    case 4:
                        dv8 dv8Var5 = new dv8(eVar2, 8, false);
                        dv8Var5.B0();
                        eVar2.showDialog(dv8Var5);
                        break;
                    case 5:
                        dv8 dv8Var6 = new dv8(eVar2, 3, false);
                        dv8Var6.B0();
                        eVar2.showDialog(dv8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        dv8 dv8Var7 = new dv8(eVar2, 4, false);
                        dv8Var7.B0();
                        eVar2.showDialog(dv8Var7);
                        break;
                    case 8:
                        dv8 dv8Var8 = new dv8(eVar2, 5, false);
                        dv8Var8.B0();
                        eVar2.showDialog(dv8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        dv8 dv8Var9 = new dv8(eVar2, 9, false);
                        dv8Var9.B0();
                        eVar2.showDialog(dv8Var9);
                        break;
                    case 11:
                        dv8 dv8Var10 = new dv8(eVar2, 6, false);
                        dv8Var10.B0();
                        eVar2.showDialog(dv8Var10);
                        break;
                    case 12:
                        dv8 dv8Var11 = new dv8(eVar2, 7, false);
                        dv8Var11.B0();
                        eVar2.showDialog(dv8Var11);
                        break;
                    case 13:
                        dv8 dv8Var12 = new dv8(eVar2, 10, false);
                        dv8Var12.B0();
                        eVar2.showDialog(dv8Var12);
                        break;
                    case 14:
                        dv8 dv8Var13 = new dv8(eVar2, 12, false);
                        dv8Var13.B0();
                        eVar2.showDialog(dv8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new of6());
                        break;
                    case 16:
                        of6 of6Var = new of6();
                        eVar2.presentFragment(of6Var);
                        of6Var.i0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new st(0));
                        break;
                    case 18:
                        of6 of6Var2 = new of6();
                        eVar2.presentFragment(of6Var2);
                        of6Var2.j0(3);
                        of6Var2.i0(1);
                        break;
                    case 19:
                        of6 of6Var3 = new of6();
                        eVar2.presentFragment(of6Var3);
                        of6Var3.j0(3);
                        of6Var3.i0(2);
                        break;
                    case 20:
                        of6 of6Var4 = new of6();
                        eVar2.presentFragment(of6Var4);
                        of6Var4.i0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        of6 of6Var5 = new of6();
                        eVar2.presentFragment(of6Var5);
                        of6Var5.j0(28700);
                        of6Var5.i0(16388);
                        break;
                    case 23:
                        of6 of6Var6 = new of6();
                        eVar2.presentFragment(of6Var6);
                        of6Var6.j0(28700);
                        of6Var6.i0(8200);
                        break;
                    case 24:
                        of6 of6Var7 = new of6();
                        eVar2.presentFragment(of6Var7);
                        of6Var7.j0(28700);
                        of6Var7.i0(4112);
                        break;
                    case 25:
                        of6 of6Var8 = new of6();
                        eVar2.presentFragment(of6Var8);
                        of6Var8.i0(360928);
                        break;
                    case 26:
                        of6 of6Var9 = new of6();
                        eVar2.presentFragment(of6Var9);
                        of6Var9.j0(360928);
                        of6Var9.i0(32);
                        break;
                    case 27:
                        of6 of6Var10 = new of6();
                        eVar2.presentFragment(of6Var10);
                        of6Var10.j0(360928);
                        of6Var10.i0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new st(1));
                        break;
                    default:
                        of6 of6Var11 = new of6();
                        eVar2.presentFragment(of6Var11);
                        of6Var11.j0(360928);
                        of6Var11.i0(128);
                        break;
                }
            }
        });
        final byte b79 = 17;
        i29 i29Var123 = new i29(604, fj6.L0(2131754081), null, fj6.L0(2131744277), R.drawable.msg2_sticker, new Runnable() { // from class: d29
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b79;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        dv8 dv8Var = new dv8(eVar2, 0, false);
                        dv8Var.B0();
                        eVar2.showDialog(dv8Var);
                        break;
                    case 1:
                        dv8 dv8Var2 = new dv8(eVar2, 11, false);
                        dv8Var2.B0();
                        eVar2.showDialog(dv8Var2);
                        break;
                    case 2:
                        dv8 dv8Var3 = new dv8(eVar2, 1, false);
                        dv8Var3.B0();
                        eVar2.showDialog(dv8Var3);
                        break;
                    case 3:
                        dv8 dv8Var4 = new dv8(eVar2, 2, false);
                        dv8Var4.B0();
                        eVar2.showDialog(dv8Var4);
                        break;
                    case 4:
                        dv8 dv8Var5 = new dv8(eVar2, 8, false);
                        dv8Var5.B0();
                        eVar2.showDialog(dv8Var5);
                        break;
                    case 5:
                        dv8 dv8Var6 = new dv8(eVar2, 3, false);
                        dv8Var6.B0();
                        eVar2.showDialog(dv8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        dv8 dv8Var7 = new dv8(eVar2, 4, false);
                        dv8Var7.B0();
                        eVar2.showDialog(dv8Var7);
                        break;
                    case 8:
                        dv8 dv8Var8 = new dv8(eVar2, 5, false);
                        dv8Var8.B0();
                        eVar2.showDialog(dv8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        dv8 dv8Var9 = new dv8(eVar2, 9, false);
                        dv8Var9.B0();
                        eVar2.showDialog(dv8Var9);
                        break;
                    case 11:
                        dv8 dv8Var10 = new dv8(eVar2, 6, false);
                        dv8Var10.B0();
                        eVar2.showDialog(dv8Var10);
                        break;
                    case 12:
                        dv8 dv8Var11 = new dv8(eVar2, 7, false);
                        dv8Var11.B0();
                        eVar2.showDialog(dv8Var11);
                        break;
                    case 13:
                        dv8 dv8Var12 = new dv8(eVar2, 10, false);
                        dv8Var12.B0();
                        eVar2.showDialog(dv8Var12);
                        break;
                    case 14:
                        dv8 dv8Var13 = new dv8(eVar2, 12, false);
                        dv8Var13.B0();
                        eVar2.showDialog(dv8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new of6());
                        break;
                    case 16:
                        of6 of6Var = new of6();
                        eVar2.presentFragment(of6Var);
                        of6Var.i0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new st(0));
                        break;
                    case 18:
                        of6 of6Var2 = new of6();
                        eVar2.presentFragment(of6Var2);
                        of6Var2.j0(3);
                        of6Var2.i0(1);
                        break;
                    case 19:
                        of6 of6Var3 = new of6();
                        eVar2.presentFragment(of6Var3);
                        of6Var3.j0(3);
                        of6Var3.i0(2);
                        break;
                    case 20:
                        of6 of6Var4 = new of6();
                        eVar2.presentFragment(of6Var4);
                        of6Var4.i0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        of6 of6Var5 = new of6();
                        eVar2.presentFragment(of6Var5);
                        of6Var5.j0(28700);
                        of6Var5.i0(16388);
                        break;
                    case 23:
                        of6 of6Var6 = new of6();
                        eVar2.presentFragment(of6Var6);
                        of6Var6.j0(28700);
                        of6Var6.i0(8200);
                        break;
                    case 24:
                        of6 of6Var7 = new of6();
                        eVar2.presentFragment(of6Var7);
                        of6Var7.j0(28700);
                        of6Var7.i0(4112);
                        break;
                    case 25:
                        of6 of6Var8 = new of6();
                        eVar2.presentFragment(of6Var8);
                        of6Var8.i0(360928);
                        break;
                    case 26:
                        of6 of6Var9 = new of6();
                        eVar2.presentFragment(of6Var9);
                        of6Var9.j0(360928);
                        of6Var9.i0(32);
                        break;
                    case 27:
                        of6 of6Var10 = new of6();
                        eVar2.presentFragment(of6Var10);
                        of6Var10.j0(360928);
                        of6Var10.i0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new st(1));
                        break;
                    default:
                        of6 of6Var11 = new of6();
                        eVar2.presentFragment(of6Var11);
                        of6Var11.j0(360928);
                        of6Var11.i0(128);
                        break;
                }
            }
        });
        i29Var123.h = "tg://settings/appearance/stickers-and-emoji/archived";
        final byte b80 = 28;
        i29 i29Var124 = new i29(605, fj6.L0(2131754086), null, fj6.L0(2131744277), R.drawable.msg2_sticker, new Runnable() { // from class: d29
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b80;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        dv8 dv8Var = new dv8(eVar2, 0, false);
                        dv8Var.B0();
                        eVar2.showDialog(dv8Var);
                        break;
                    case 1:
                        dv8 dv8Var2 = new dv8(eVar2, 11, false);
                        dv8Var2.B0();
                        eVar2.showDialog(dv8Var2);
                        break;
                    case 2:
                        dv8 dv8Var3 = new dv8(eVar2, 1, false);
                        dv8Var3.B0();
                        eVar2.showDialog(dv8Var3);
                        break;
                    case 3:
                        dv8 dv8Var4 = new dv8(eVar2, 2, false);
                        dv8Var4.B0();
                        eVar2.showDialog(dv8Var4);
                        break;
                    case 4:
                        dv8 dv8Var5 = new dv8(eVar2, 8, false);
                        dv8Var5.B0();
                        eVar2.showDialog(dv8Var5);
                        break;
                    case 5:
                        dv8 dv8Var6 = new dv8(eVar2, 3, false);
                        dv8Var6.B0();
                        eVar2.showDialog(dv8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        dv8 dv8Var7 = new dv8(eVar2, 4, false);
                        dv8Var7.B0();
                        eVar2.showDialog(dv8Var7);
                        break;
                    case 8:
                        dv8 dv8Var8 = new dv8(eVar2, 5, false);
                        dv8Var8.B0();
                        eVar2.showDialog(dv8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        dv8 dv8Var9 = new dv8(eVar2, 9, false);
                        dv8Var9.B0();
                        eVar2.showDialog(dv8Var9);
                        break;
                    case 11:
                        dv8 dv8Var10 = new dv8(eVar2, 6, false);
                        dv8Var10.B0();
                        eVar2.showDialog(dv8Var10);
                        break;
                    case 12:
                        dv8 dv8Var11 = new dv8(eVar2, 7, false);
                        dv8Var11.B0();
                        eVar2.showDialog(dv8Var11);
                        break;
                    case 13:
                        dv8 dv8Var12 = new dv8(eVar2, 10, false);
                        dv8Var12.B0();
                        eVar2.showDialog(dv8Var12);
                        break;
                    case 14:
                        dv8 dv8Var13 = new dv8(eVar2, 12, false);
                        dv8Var13.B0();
                        eVar2.showDialog(dv8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new of6());
                        break;
                    case 16:
                        of6 of6Var = new of6();
                        eVar2.presentFragment(of6Var);
                        of6Var.i0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new st(0));
                        break;
                    case 18:
                        of6 of6Var2 = new of6();
                        eVar2.presentFragment(of6Var2);
                        of6Var2.j0(3);
                        of6Var2.i0(1);
                        break;
                    case 19:
                        of6 of6Var3 = new of6();
                        eVar2.presentFragment(of6Var3);
                        of6Var3.j0(3);
                        of6Var3.i0(2);
                        break;
                    case 20:
                        of6 of6Var4 = new of6();
                        eVar2.presentFragment(of6Var4);
                        of6Var4.i0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        of6 of6Var5 = new of6();
                        eVar2.presentFragment(of6Var5);
                        of6Var5.j0(28700);
                        of6Var5.i0(16388);
                        break;
                    case 23:
                        of6 of6Var6 = new of6();
                        eVar2.presentFragment(of6Var6);
                        of6Var6.j0(28700);
                        of6Var6.i0(8200);
                        break;
                    case 24:
                        of6 of6Var7 = new of6();
                        eVar2.presentFragment(of6Var7);
                        of6Var7.j0(28700);
                        of6Var7.i0(4112);
                        break;
                    case 25:
                        of6 of6Var8 = new of6();
                        eVar2.presentFragment(of6Var8);
                        of6Var8.i0(360928);
                        break;
                    case 26:
                        of6 of6Var9 = new of6();
                        eVar2.presentFragment(of6Var9);
                        of6Var9.j0(360928);
                        of6Var9.i0(32);
                        break;
                    case 27:
                        of6 of6Var10 = new of6();
                        eVar2.presentFragment(of6Var10);
                        of6Var10.j0(360928);
                        of6Var10.i0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new st(1));
                        break;
                    default:
                        of6 of6Var11 = new of6();
                        eVar2.presentFragment(of6Var11);
                        of6Var11.j0(360928);
                        of6Var11.i0(128);
                        break;
                }
            }
        });
        final byte b81 = 9;
        i29 i29Var125 = new i29(606, fj6.L0(2131748670), "largeEmojiRow", fj6.L0(2131744277), R.drawable.msg2_sticker, new Runnable() { // from class: e29
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b81;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        of6 of6Var = new of6();
                        eVar2.presentFragment(of6Var);
                        of6Var.j0(360928);
                        of6Var.i0(256);
                        break;
                    case 1:
                        of6 of6Var2 = new of6();
                        eVar2.presentFragment(of6Var2);
                        of6Var2.j0(360928);
                        of6Var2.i0(32768);
                        break;
                    case 2:
                        of6 of6Var3 = new of6();
                        eVar2.presentFragment(of6Var3);
                        of6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        of6 of6Var4 = new of6();
                        eVar2.presentFragment(of6Var4);
                        of6Var4.i0(1024);
                        break;
                    case 5:
                        of6 of6Var5 = new of6();
                        eVar2.presentFragment(of6Var5);
                        of6Var5.i0(2048);
                        break;
                    case 6:
                        of6 of6Var6 = new of6();
                        eVar2.presentFragment(of6Var6);
                        while (true) {
                            ArrayList arrayList = of6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((if6) arrayList.get(i)).f) {
                                of6Var6.b.k1(new oi(of6Var6, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        ske skeVar = new ske();
                        skeVar.n = (byte) 4;
                        skeVar.l0();
                        eVar2.presentFragment(skeVar);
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
                        f21.u(eVar2.getParentActivity(), fj6.M0(2131743655, null));
                        break;
                    case 13:
                        f21.u(eVar2.getParentActivity(), fj6.M0(2131746314, null));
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
                        of6 of6Var7 = new of6();
                        eVar2.presentFragment(of6Var7);
                        of6Var7.j0(3);
                        of6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        xx8 xx8Var = new xx8();
                        xx8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(xx8Var);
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
        i29Var125.h = "tg://settings/appearance/stickers-and-emoji/emoji/large";
        final byte b82 = 19;
        i29 i29Var126 = new i29(607, fj6.L0(2131748328), null, fj6.L0(2131746599), fj6.L0(2131748486), R.drawable.msg2_battery, new Runnable() { // from class: e29
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b82;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        of6 of6Var = new of6();
                        eVar2.presentFragment(of6Var);
                        of6Var.j0(360928);
                        of6Var.i0(256);
                        break;
                    case 1:
                        of6 of6Var2 = new of6();
                        eVar2.presentFragment(of6Var2);
                        of6Var2.j0(360928);
                        of6Var2.i0(32768);
                        break;
                    case 2:
                        of6 of6Var3 = new of6();
                        eVar2.presentFragment(of6Var3);
                        of6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        of6 of6Var4 = new of6();
                        eVar2.presentFragment(of6Var4);
                        of6Var4.i0(1024);
                        break;
                    case 5:
                        of6 of6Var5 = new of6();
                        eVar2.presentFragment(of6Var5);
                        of6Var5.i0(2048);
                        break;
                    case 6:
                        of6 of6Var6 = new of6();
                        eVar2.presentFragment(of6Var6);
                        while (true) {
                            ArrayList arrayList = of6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((if6) arrayList.get(i)).f) {
                                of6Var6.b.k1(new oi(of6Var6, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        ske skeVar = new ske();
                        skeVar.n = (byte) 4;
                        skeVar.l0();
                        eVar2.presentFragment(skeVar);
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
                        f21.u(eVar2.getParentActivity(), fj6.M0(2131743655, null));
                        break;
                    case 13:
                        f21.u(eVar2.getParentActivity(), fj6.M0(2131746314, null));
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
                        of6 of6Var7 = new of6();
                        eVar2.presentFragment(of6Var7);
                        of6Var7.j0(3);
                        of6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        xx8 xx8Var = new xx8();
                        xx8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(xx8Var);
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
        i29 i29Var127 = new i29(608, fj6.L0(2131751119), null, fj6.L0(2131744277), R.drawable.input_smile, new Runnable() { // from class: g29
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
                        eVar2.presentFragment(new t81());
                        return;
                    case 20:
                        eVar2.presentFragment(new t81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new t81());
                        return;
                    case 23:
                        eVar2.presentFragment(new t81());
                        return;
                    case 24:
                        eVar2.presentFragment(new bb3());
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
                    } else if (t9f.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new kp6(i));
                }
            }
        });
        i29Var127.h = "tg://settings/appearance/stickers-and-emoji/emoji";
        final byte b84 = 10;
        i29 i29Var128 = new i29(609, fj6.L0(2131743831), "suggestAnimatedEmojiRow", fj6.L0(2131744277), fj6.L0(2131751119), R.drawable.input_smile, new Runnable() { // from class: g29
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
                        eVar2.presentFragment(new t81());
                        return;
                    case 20:
                        eVar2.presentFragment(new t81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new t81());
                        return;
                    case 23:
                        eVar2.presentFragment(new t81());
                        return;
                    case 24:
                        eVar2.presentFragment(new bb3());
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
                    } else if (t9f.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new kp6(i));
                }
            }
        });
        i29Var128.h = "tg://settings/appearance/stickers-and-emoji/emoji/suggest";
        final byte b85 = 21;
        i29 i29Var129 = new i29(610, fj6.L0(2131750758), "featuredStickersHeaderRow", fj6.L0(2131744277), fj6.L0(2131751119), R.drawable.input_smile, new Runnable() { // from class: g29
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
                        eVar2.presentFragment(new t81());
                        return;
                    case 20:
                        eVar2.presentFragment(new t81());
                        return;
                    case 21:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 22:
                        eVar2.presentFragment(new t81());
                        return;
                    case 23:
                        eVar2.presentFragment(new t81());
                        return;
                    case 24:
                        eVar2.presentFragment(new bb3());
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
                    } else if (t9f.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new kp6(i));
                }
            }
        });
        i29 i29Var130 = new i29(611, fj6.L0(2131751273), null, fj6.L0(2131744277), R.drawable.msg2_sticker, new h29(eVar, (byte) 2));
        i29Var130.h = "tg://settings/appearance/stickers-and-emoji/emoji/quick-reaction";
        i29 i29Var131 = new i29(700, fj6.L0(2131750614), null, R.drawable.msg2_folder, new xh0(eVar, (byte) 17));
        i29Var131.h = "tg://settings/folders";
        final byte b86 = 9;
        i29 i29Var132 = new i29(701, fj6.L0(2131751639), "createFilterRow", fj6.L0(2131750614), R.drawable.msg2_folder, new Runnable() { // from class: c29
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
                        mob.t(0, eVar2);
                        break;
                    case 3:
                        mob.t(1, eVar2);
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new sya());
                        break;
                    case 15:
                        eVar2.presentFragment(new sya());
                        break;
                    case 16:
                        eVar2.presentFragment(new sya());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        sya syaVar = new sya();
                        syaVar.w = (byte) 6;
                        syaVar.p0();
                        eVar2.presentFragment(syaVar);
                        break;
                    case 19:
                        sya syaVar2 = new sya();
                        syaVar2.w = (byte) 2;
                        syaVar2.p0();
                        eVar2.presentFragment(syaVar2);
                        break;
                    case 20:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 21:
                        sya syaVar3 = new sya();
                        syaVar3.w = (byte) 1;
                        syaVar3.p0();
                        eVar2.presentFragment(syaVar3);
                        break;
                    case 22:
                        sya syaVar4 = new sya();
                        syaVar4.w = (byte) 4;
                        syaVar4.p0();
                        eVar2.presentFragment(syaVar4);
                        break;
                    case 23:
                        sya syaVar5 = new sya();
                        syaVar5.w = (byte) 3;
                        syaVar5.p0();
                        eVar2.presentFragment(syaVar5);
                        break;
                    case 24:
                        sya syaVar6 = new sya();
                        syaVar6.w = (byte) 10;
                        syaVar6.p0();
                        eVar2.presentFragment(syaVar6);
                        break;
                    case 25:
                        sya syaVar7 = new sya();
                        syaVar7.w = (byte) 11;
                        syaVar7.p0();
                        eVar2.presentFragment(syaVar7);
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
        i29Var132.h = "tg://settings/folders/create";
        if (F(currentAccount, -1)) {
            i29Var5 = i29Var132;
            i29Var6 = i29Var123;
            i29Var7 = i29Var125;
            final byte b87 = 20;
            i29Var8 = i29Var127;
            i29Var9 = new i29(800, fj6.L0(2131743646), R.drawable.msg_settings_premium, new Runnable() { // from class: c29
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
                            mob.t(0, eVar2);
                            break;
                        case 3:
                            mob.t(1, eVar2);
                            break;
                        case 5:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 9:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 14:
                            eVar2.presentFragment(new sya());
                            break;
                        case 15:
                            eVar2.presentFragment(new sya());
                            break;
                        case 16:
                            eVar2.presentFragment(new sya());
                            break;
                        case 17:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 18:
                            sya syaVar = new sya();
                            syaVar.w = (byte) 6;
                            syaVar.p0();
                            eVar2.presentFragment(syaVar);
                            break;
                        case 19:
                            sya syaVar2 = new sya();
                            syaVar2.w = (byte) 2;
                            syaVar2.p0();
                            eVar2.presentFragment(syaVar2);
                            break;
                        case 20:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            break;
                        case 21:
                            sya syaVar3 = new sya();
                            syaVar3.w = (byte) 1;
                            syaVar3.p0();
                            eVar2.presentFragment(syaVar3);
                            break;
                        case 22:
                            sya syaVar4 = new sya();
                            syaVar4.w = (byte) 4;
                            syaVar4.p0();
                            eVar2.presentFragment(syaVar4);
                            break;
                        case 23:
                            sya syaVar5 = new sya();
                            syaVar5.w = (byte) 3;
                            syaVar5.p0();
                            eVar2.presentFragment(syaVar5);
                            break;
                        case 24:
                            sya syaVar6 = new sya();
                            syaVar6.w = (byte) 10;
                            syaVar6.p0();
                            eVar2.presentFragment(syaVar6);
                            break;
                        case 25:
                            sya syaVar7 = new sya();
                            syaVar7.w = (byte) 11;
                            syaVar7.p0();
                            eVar2.presentFragment(syaVar7);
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
            i29Var5 = i29Var132;
            i29Var6 = i29Var123;
            i29Var7 = i29Var125;
            i29Var8 = i29Var127;
            i29Var9 = null;
        }
        final byte b88 = 0;
        i29 i29Var133 = F(currentAccount, 0) ? new i29(801, fj6.L0(2131746531), fj6.L0(2131743646), R.drawable.msg_settings_premium, new Runnable() { // from class: d29
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b88;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        dv8 dv8Var = new dv8(eVar2, 0, false);
                        dv8Var.B0();
                        eVar2.showDialog(dv8Var);
                        break;
                    case 1:
                        dv8 dv8Var2 = new dv8(eVar2, 11, false);
                        dv8Var2.B0();
                        eVar2.showDialog(dv8Var2);
                        break;
                    case 2:
                        dv8 dv8Var3 = new dv8(eVar2, 1, false);
                        dv8Var3.B0();
                        eVar2.showDialog(dv8Var3);
                        break;
                    case 3:
                        dv8 dv8Var4 = new dv8(eVar2, 2, false);
                        dv8Var4.B0();
                        eVar2.showDialog(dv8Var4);
                        break;
                    case 4:
                        dv8 dv8Var5 = new dv8(eVar2, 8, false);
                        dv8Var5.B0();
                        eVar2.showDialog(dv8Var5);
                        break;
                    case 5:
                        dv8 dv8Var6 = new dv8(eVar2, 3, false);
                        dv8Var6.B0();
                        eVar2.showDialog(dv8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        dv8 dv8Var7 = new dv8(eVar2, 4, false);
                        dv8Var7.B0();
                        eVar2.showDialog(dv8Var7);
                        break;
                    case 8:
                        dv8 dv8Var8 = new dv8(eVar2, 5, false);
                        dv8Var8.B0();
                        eVar2.showDialog(dv8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        dv8 dv8Var9 = new dv8(eVar2, 9, false);
                        dv8Var9.B0();
                        eVar2.showDialog(dv8Var9);
                        break;
                    case 11:
                        dv8 dv8Var10 = new dv8(eVar2, 6, false);
                        dv8Var10.B0();
                        eVar2.showDialog(dv8Var10);
                        break;
                    case 12:
                        dv8 dv8Var11 = new dv8(eVar2, 7, false);
                        dv8Var11.B0();
                        eVar2.showDialog(dv8Var11);
                        break;
                    case 13:
                        dv8 dv8Var12 = new dv8(eVar2, 10, false);
                        dv8Var12.B0();
                        eVar2.showDialog(dv8Var12);
                        break;
                    case 14:
                        dv8 dv8Var13 = new dv8(eVar2, 12, false);
                        dv8Var13.B0();
                        eVar2.showDialog(dv8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new of6());
                        break;
                    case 16:
                        of6 of6Var = new of6();
                        eVar2.presentFragment(of6Var);
                        of6Var.i0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new st(0));
                        break;
                    case 18:
                        of6 of6Var2 = new of6();
                        eVar2.presentFragment(of6Var2);
                        of6Var2.j0(3);
                        of6Var2.i0(1);
                        break;
                    case 19:
                        of6 of6Var3 = new of6();
                        eVar2.presentFragment(of6Var3);
                        of6Var3.j0(3);
                        of6Var3.i0(2);
                        break;
                    case 20:
                        of6 of6Var4 = new of6();
                        eVar2.presentFragment(of6Var4);
                        of6Var4.i0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        of6 of6Var5 = new of6();
                        eVar2.presentFragment(of6Var5);
                        of6Var5.j0(28700);
                        of6Var5.i0(16388);
                        break;
                    case 23:
                        of6 of6Var6 = new of6();
                        eVar2.presentFragment(of6Var6);
                        of6Var6.j0(28700);
                        of6Var6.i0(8200);
                        break;
                    case 24:
                        of6 of6Var7 = new of6();
                        eVar2.presentFragment(of6Var7);
                        of6Var7.j0(28700);
                        of6Var7.i0(4112);
                        break;
                    case 25:
                        of6 of6Var8 = new of6();
                        eVar2.presentFragment(of6Var8);
                        of6Var8.i0(360928);
                        break;
                    case 26:
                        of6 of6Var9 = new of6();
                        eVar2.presentFragment(of6Var9);
                        of6Var9.j0(360928);
                        of6Var9.i0(32);
                        break;
                    case 27:
                        of6 of6Var10 = new of6();
                        eVar2.presentFragment(of6Var10);
                        of6Var10.j0(360928);
                        of6Var10.i0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new st(1));
                        break;
                    default:
                        of6 of6Var11 = new of6();
                        eVar2.presentFragment(of6Var11);
                        of6Var11.j0(360928);
                        of6Var11.i0(128);
                        break;
                }
            }
        }) : null;
        if (F(currentAccount, 11)) {
            b = 1;
            i29Var10 = new i29(802, fj6.L0(2131746540), fj6.L0(2131743646), R.drawable.msg_settings_premium, new Runnable() { // from class: d29
                @Override // java.lang.Runnable
                public final void run() {
                    byte b122 = b;
                    e eVar2 = eVar;
                    switch (b122) {
                        case 0:
                            dv8 dv8Var = new dv8(eVar2, 0, false);
                            dv8Var.B0();
                            eVar2.showDialog(dv8Var);
                            break;
                        case 1:
                            dv8 dv8Var2 = new dv8(eVar2, 11, false);
                            dv8Var2.B0();
                            eVar2.showDialog(dv8Var2);
                            break;
                        case 2:
                            dv8 dv8Var3 = new dv8(eVar2, 1, false);
                            dv8Var3.B0();
                            eVar2.showDialog(dv8Var3);
                            break;
                        case 3:
                            dv8 dv8Var4 = new dv8(eVar2, 2, false);
                            dv8Var4.B0();
                            eVar2.showDialog(dv8Var4);
                            break;
                        case 4:
                            dv8 dv8Var5 = new dv8(eVar2, 8, false);
                            dv8Var5.B0();
                            eVar2.showDialog(dv8Var5);
                            break;
                        case 5:
                            dv8 dv8Var6 = new dv8(eVar2, 3, false);
                            dv8Var6.B0();
                            eVar2.showDialog(dv8Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            dv8 dv8Var7 = new dv8(eVar2, 4, false);
                            dv8Var7.B0();
                            eVar2.showDialog(dv8Var7);
                            break;
                        case 8:
                            dv8 dv8Var8 = new dv8(eVar2, 5, false);
                            dv8Var8.B0();
                            eVar2.showDialog(dv8Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            dv8 dv8Var9 = new dv8(eVar2, 9, false);
                            dv8Var9.B0();
                            eVar2.showDialog(dv8Var9);
                            break;
                        case 11:
                            dv8 dv8Var10 = new dv8(eVar2, 6, false);
                            dv8Var10.B0();
                            eVar2.showDialog(dv8Var10);
                            break;
                        case 12:
                            dv8 dv8Var11 = new dv8(eVar2, 7, false);
                            dv8Var11.B0();
                            eVar2.showDialog(dv8Var11);
                            break;
                        case 13:
                            dv8 dv8Var12 = new dv8(eVar2, 10, false);
                            dv8Var12.B0();
                            eVar2.showDialog(dv8Var12);
                            break;
                        case 14:
                            dv8 dv8Var13 = new dv8(eVar2, 12, false);
                            dv8Var13.B0();
                            eVar2.showDialog(dv8Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new of6());
                            break;
                        case 16:
                            of6 of6Var = new of6();
                            eVar2.presentFragment(of6Var);
                            of6Var.i0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new st(0));
                            break;
                        case 18:
                            of6 of6Var2 = new of6();
                            eVar2.presentFragment(of6Var2);
                            of6Var2.j0(3);
                            of6Var2.i0(1);
                            break;
                        case 19:
                            of6 of6Var3 = new of6();
                            eVar2.presentFragment(of6Var3);
                            of6Var3.j0(3);
                            of6Var3.i0(2);
                            break;
                        case 20:
                            of6 of6Var4 = new of6();
                            eVar2.presentFragment(of6Var4);
                            of6Var4.i0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            of6 of6Var5 = new of6();
                            eVar2.presentFragment(of6Var5);
                            of6Var5.j0(28700);
                            of6Var5.i0(16388);
                            break;
                        case 23:
                            of6 of6Var6 = new of6();
                            eVar2.presentFragment(of6Var6);
                            of6Var6.j0(28700);
                            of6Var6.i0(8200);
                            break;
                        case 24:
                            of6 of6Var7 = new of6();
                            eVar2.presentFragment(of6Var7);
                            of6Var7.j0(28700);
                            of6Var7.i0(4112);
                            break;
                        case 25:
                            of6 of6Var8 = new of6();
                            eVar2.presentFragment(of6Var8);
                            of6Var8.i0(360928);
                            break;
                        case 26:
                            of6 of6Var9 = new of6();
                            eVar2.presentFragment(of6Var9);
                            of6Var9.j0(360928);
                            of6Var9.i0(32);
                            break;
                        case 27:
                            of6 of6Var10 = new of6();
                            eVar2.presentFragment(of6Var10);
                            of6Var10.j0(360928);
                            of6Var10.i0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new st(1));
                            break;
                        default:
                            of6 of6Var11 = new of6();
                            eVar2.presentFragment(of6Var11);
                            of6Var11.j0(360928);
                            of6Var11.i0(128);
                            break;
                    }
                }
            });
        } else {
            b = 1;
            i29Var10 = null;
        }
        if (F(currentAccount, b)) {
            b2 = 2;
            i29Var11 = new i29(803, fj6.L0(2131746497), fj6.L0(2131743646), R.drawable.msg_settings_premium, new Runnable() { // from class: d29
                @Override // java.lang.Runnable
                public final void run() {
                    byte b122 = b2;
                    e eVar2 = eVar;
                    switch (b122) {
                        case 0:
                            dv8 dv8Var = new dv8(eVar2, 0, false);
                            dv8Var.B0();
                            eVar2.showDialog(dv8Var);
                            break;
                        case 1:
                            dv8 dv8Var2 = new dv8(eVar2, 11, false);
                            dv8Var2.B0();
                            eVar2.showDialog(dv8Var2);
                            break;
                        case 2:
                            dv8 dv8Var3 = new dv8(eVar2, 1, false);
                            dv8Var3.B0();
                            eVar2.showDialog(dv8Var3);
                            break;
                        case 3:
                            dv8 dv8Var4 = new dv8(eVar2, 2, false);
                            dv8Var4.B0();
                            eVar2.showDialog(dv8Var4);
                            break;
                        case 4:
                            dv8 dv8Var5 = new dv8(eVar2, 8, false);
                            dv8Var5.B0();
                            eVar2.showDialog(dv8Var5);
                            break;
                        case 5:
                            dv8 dv8Var6 = new dv8(eVar2, 3, false);
                            dv8Var6.B0();
                            eVar2.showDialog(dv8Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            dv8 dv8Var7 = new dv8(eVar2, 4, false);
                            dv8Var7.B0();
                            eVar2.showDialog(dv8Var7);
                            break;
                        case 8:
                            dv8 dv8Var8 = new dv8(eVar2, 5, false);
                            dv8Var8.B0();
                            eVar2.showDialog(dv8Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            dv8 dv8Var9 = new dv8(eVar2, 9, false);
                            dv8Var9.B0();
                            eVar2.showDialog(dv8Var9);
                            break;
                        case 11:
                            dv8 dv8Var10 = new dv8(eVar2, 6, false);
                            dv8Var10.B0();
                            eVar2.showDialog(dv8Var10);
                            break;
                        case 12:
                            dv8 dv8Var11 = new dv8(eVar2, 7, false);
                            dv8Var11.B0();
                            eVar2.showDialog(dv8Var11);
                            break;
                        case 13:
                            dv8 dv8Var12 = new dv8(eVar2, 10, false);
                            dv8Var12.B0();
                            eVar2.showDialog(dv8Var12);
                            break;
                        case 14:
                            dv8 dv8Var13 = new dv8(eVar2, 12, false);
                            dv8Var13.B0();
                            eVar2.showDialog(dv8Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new of6());
                            break;
                        case 16:
                            of6 of6Var = new of6();
                            eVar2.presentFragment(of6Var);
                            of6Var.i0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new st(0));
                            break;
                        case 18:
                            of6 of6Var2 = new of6();
                            eVar2.presentFragment(of6Var2);
                            of6Var2.j0(3);
                            of6Var2.i0(1);
                            break;
                        case 19:
                            of6 of6Var3 = new of6();
                            eVar2.presentFragment(of6Var3);
                            of6Var3.j0(3);
                            of6Var3.i0(2);
                            break;
                        case 20:
                            of6 of6Var4 = new of6();
                            eVar2.presentFragment(of6Var4);
                            of6Var4.i0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            of6 of6Var5 = new of6();
                            eVar2.presentFragment(of6Var5);
                            of6Var5.j0(28700);
                            of6Var5.i0(16388);
                            break;
                        case 23:
                            of6 of6Var6 = new of6();
                            eVar2.presentFragment(of6Var6);
                            of6Var6.j0(28700);
                            of6Var6.i0(8200);
                            break;
                        case 24:
                            of6 of6Var7 = new of6();
                            eVar2.presentFragment(of6Var7);
                            of6Var7.j0(28700);
                            of6Var7.i0(4112);
                            break;
                        case 25:
                            of6 of6Var8 = new of6();
                            eVar2.presentFragment(of6Var8);
                            of6Var8.i0(360928);
                            break;
                        case 26:
                            of6 of6Var9 = new of6();
                            eVar2.presentFragment(of6Var9);
                            of6Var9.j0(360928);
                            of6Var9.i0(32);
                            break;
                        case 27:
                            of6 of6Var10 = new of6();
                            eVar2.presentFragment(of6Var10);
                            of6Var10.j0(360928);
                            of6Var10.i0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new st(1));
                            break;
                        default:
                            of6 of6Var11 = new of6();
                            eVar2.presentFragment(of6Var11);
                            of6Var11.j0(360928);
                            of6Var11.i0(128);
                            break;
                    }
                }
            });
        } else {
            b2 = 2;
            i29Var11 = null;
        }
        if (F(currentAccount, b2)) {
            final byte b89 = 3;
            i29Var12 = new i29(804, fj6.L0(2131746545), fj6.L0(2131743646), R.drawable.msg_settings_premium, new Runnable() { // from class: d29
                @Override // java.lang.Runnable
                public final void run() {
                    byte b122 = b89;
                    e eVar2 = eVar;
                    switch (b122) {
                        case 0:
                            dv8 dv8Var = new dv8(eVar2, 0, false);
                            dv8Var.B0();
                            eVar2.showDialog(dv8Var);
                            break;
                        case 1:
                            dv8 dv8Var2 = new dv8(eVar2, 11, false);
                            dv8Var2.B0();
                            eVar2.showDialog(dv8Var2);
                            break;
                        case 2:
                            dv8 dv8Var3 = new dv8(eVar2, 1, false);
                            dv8Var3.B0();
                            eVar2.showDialog(dv8Var3);
                            break;
                        case 3:
                            dv8 dv8Var4 = new dv8(eVar2, 2, false);
                            dv8Var4.B0();
                            eVar2.showDialog(dv8Var4);
                            break;
                        case 4:
                            dv8 dv8Var5 = new dv8(eVar2, 8, false);
                            dv8Var5.B0();
                            eVar2.showDialog(dv8Var5);
                            break;
                        case 5:
                            dv8 dv8Var6 = new dv8(eVar2, 3, false);
                            dv8Var6.B0();
                            eVar2.showDialog(dv8Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            dv8 dv8Var7 = new dv8(eVar2, 4, false);
                            dv8Var7.B0();
                            eVar2.showDialog(dv8Var7);
                            break;
                        case 8:
                            dv8 dv8Var8 = new dv8(eVar2, 5, false);
                            dv8Var8.B0();
                            eVar2.showDialog(dv8Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            dv8 dv8Var9 = new dv8(eVar2, 9, false);
                            dv8Var9.B0();
                            eVar2.showDialog(dv8Var9);
                            break;
                        case 11:
                            dv8 dv8Var10 = new dv8(eVar2, 6, false);
                            dv8Var10.B0();
                            eVar2.showDialog(dv8Var10);
                            break;
                        case 12:
                            dv8 dv8Var11 = new dv8(eVar2, 7, false);
                            dv8Var11.B0();
                            eVar2.showDialog(dv8Var11);
                            break;
                        case 13:
                            dv8 dv8Var12 = new dv8(eVar2, 10, false);
                            dv8Var12.B0();
                            eVar2.showDialog(dv8Var12);
                            break;
                        case 14:
                            dv8 dv8Var13 = new dv8(eVar2, 12, false);
                            dv8Var13.B0();
                            eVar2.showDialog(dv8Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new of6());
                            break;
                        case 16:
                            of6 of6Var = new of6();
                            eVar2.presentFragment(of6Var);
                            of6Var.i0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new st(0));
                            break;
                        case 18:
                            of6 of6Var2 = new of6();
                            eVar2.presentFragment(of6Var2);
                            of6Var2.j0(3);
                            of6Var2.i0(1);
                            break;
                        case 19:
                            of6 of6Var3 = new of6();
                            eVar2.presentFragment(of6Var3);
                            of6Var3.j0(3);
                            of6Var3.i0(2);
                            break;
                        case 20:
                            of6 of6Var4 = new of6();
                            eVar2.presentFragment(of6Var4);
                            of6Var4.i0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            of6 of6Var5 = new of6();
                            eVar2.presentFragment(of6Var5);
                            of6Var5.j0(28700);
                            of6Var5.i0(16388);
                            break;
                        case 23:
                            of6 of6Var6 = new of6();
                            eVar2.presentFragment(of6Var6);
                            of6Var6.j0(28700);
                            of6Var6.i0(8200);
                            break;
                        case 24:
                            of6 of6Var7 = new of6();
                            eVar2.presentFragment(of6Var7);
                            of6Var7.j0(28700);
                            of6Var7.i0(4112);
                            break;
                        case 25:
                            of6 of6Var8 = new of6();
                            eVar2.presentFragment(of6Var8);
                            of6Var8.i0(360928);
                            break;
                        case 26:
                            of6 of6Var9 = new of6();
                            eVar2.presentFragment(of6Var9);
                            of6Var9.j0(360928);
                            of6Var9.i0(32);
                            break;
                        case 27:
                            of6 of6Var10 = new of6();
                            eVar2.presentFragment(of6Var10);
                            of6Var10.j0(360928);
                            of6Var10.i0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new st(1));
                            break;
                        default:
                            of6 of6Var11 = new of6();
                            eVar2.presentFragment(of6Var11);
                            of6Var11.j0(360928);
                            of6Var11.i0(128);
                            break;
                    }
                }
            });
        } else {
            i29Var12 = null;
        }
        if (F(currentAccount, 8)) {
            final byte b90 = 4;
            i29Var13 = new i29(805, fj6.L0(2131746495), fj6.L0(2131743646), R.drawable.msg_settings_premium, new Runnable() { // from class: d29
                @Override // java.lang.Runnable
                public final void run() {
                    byte b122 = b90;
                    e eVar2 = eVar;
                    switch (b122) {
                        case 0:
                            dv8 dv8Var = new dv8(eVar2, 0, false);
                            dv8Var.B0();
                            eVar2.showDialog(dv8Var);
                            break;
                        case 1:
                            dv8 dv8Var2 = new dv8(eVar2, 11, false);
                            dv8Var2.B0();
                            eVar2.showDialog(dv8Var2);
                            break;
                        case 2:
                            dv8 dv8Var3 = new dv8(eVar2, 1, false);
                            dv8Var3.B0();
                            eVar2.showDialog(dv8Var3);
                            break;
                        case 3:
                            dv8 dv8Var4 = new dv8(eVar2, 2, false);
                            dv8Var4.B0();
                            eVar2.showDialog(dv8Var4);
                            break;
                        case 4:
                            dv8 dv8Var5 = new dv8(eVar2, 8, false);
                            dv8Var5.B0();
                            eVar2.showDialog(dv8Var5);
                            break;
                        case 5:
                            dv8 dv8Var6 = new dv8(eVar2, 3, false);
                            dv8Var6.B0();
                            eVar2.showDialog(dv8Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            dv8 dv8Var7 = new dv8(eVar2, 4, false);
                            dv8Var7.B0();
                            eVar2.showDialog(dv8Var7);
                            break;
                        case 8:
                            dv8 dv8Var8 = new dv8(eVar2, 5, false);
                            dv8Var8.B0();
                            eVar2.showDialog(dv8Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            dv8 dv8Var9 = new dv8(eVar2, 9, false);
                            dv8Var9.B0();
                            eVar2.showDialog(dv8Var9);
                            break;
                        case 11:
                            dv8 dv8Var10 = new dv8(eVar2, 6, false);
                            dv8Var10.B0();
                            eVar2.showDialog(dv8Var10);
                            break;
                        case 12:
                            dv8 dv8Var11 = new dv8(eVar2, 7, false);
                            dv8Var11.B0();
                            eVar2.showDialog(dv8Var11);
                            break;
                        case 13:
                            dv8 dv8Var12 = new dv8(eVar2, 10, false);
                            dv8Var12.B0();
                            eVar2.showDialog(dv8Var12);
                            break;
                        case 14:
                            dv8 dv8Var13 = new dv8(eVar2, 12, false);
                            dv8Var13.B0();
                            eVar2.showDialog(dv8Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new of6());
                            break;
                        case 16:
                            of6 of6Var = new of6();
                            eVar2.presentFragment(of6Var);
                            of6Var.i0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new st(0));
                            break;
                        case 18:
                            of6 of6Var2 = new of6();
                            eVar2.presentFragment(of6Var2);
                            of6Var2.j0(3);
                            of6Var2.i0(1);
                            break;
                        case 19:
                            of6 of6Var3 = new of6();
                            eVar2.presentFragment(of6Var3);
                            of6Var3.j0(3);
                            of6Var3.i0(2);
                            break;
                        case 20:
                            of6 of6Var4 = new of6();
                            eVar2.presentFragment(of6Var4);
                            of6Var4.i0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            of6 of6Var5 = new of6();
                            eVar2.presentFragment(of6Var5);
                            of6Var5.j0(28700);
                            of6Var5.i0(16388);
                            break;
                        case 23:
                            of6 of6Var6 = new of6();
                            eVar2.presentFragment(of6Var6);
                            of6Var6.j0(28700);
                            of6Var6.i0(8200);
                            break;
                        case 24:
                            of6 of6Var7 = new of6();
                            eVar2.presentFragment(of6Var7);
                            of6Var7.j0(28700);
                            of6Var7.i0(4112);
                            break;
                        case 25:
                            of6 of6Var8 = new of6();
                            eVar2.presentFragment(of6Var8);
                            of6Var8.i0(360928);
                            break;
                        case 26:
                            of6 of6Var9 = new of6();
                            eVar2.presentFragment(of6Var9);
                            of6Var9.j0(360928);
                            of6Var9.i0(32);
                            break;
                        case 27:
                            of6 of6Var10 = new of6();
                            eVar2.presentFragment(of6Var10);
                            of6Var10.j0(360928);
                            of6Var10.i0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new st(1));
                            break;
                        default:
                            of6 of6Var11 = new of6();
                            eVar2.presentFragment(of6Var11);
                            of6Var11.j0(360928);
                            of6Var11.i0(128);
                            break;
                    }
                }
            });
        } else {
            i29Var13 = null;
        }
        if (F(currentAccount, 3)) {
            final byte b91 = 5;
            i29Var14 = new i29(806, fj6.L0(2131746525), fj6.L0(2131743646), R.drawable.msg_settings_premium, new Runnable() { // from class: d29
                @Override // java.lang.Runnable
                public final void run() {
                    byte b122 = b91;
                    e eVar2 = eVar;
                    switch (b122) {
                        case 0:
                            dv8 dv8Var = new dv8(eVar2, 0, false);
                            dv8Var.B0();
                            eVar2.showDialog(dv8Var);
                            break;
                        case 1:
                            dv8 dv8Var2 = new dv8(eVar2, 11, false);
                            dv8Var2.B0();
                            eVar2.showDialog(dv8Var2);
                            break;
                        case 2:
                            dv8 dv8Var3 = new dv8(eVar2, 1, false);
                            dv8Var3.B0();
                            eVar2.showDialog(dv8Var3);
                            break;
                        case 3:
                            dv8 dv8Var4 = new dv8(eVar2, 2, false);
                            dv8Var4.B0();
                            eVar2.showDialog(dv8Var4);
                            break;
                        case 4:
                            dv8 dv8Var5 = new dv8(eVar2, 8, false);
                            dv8Var5.B0();
                            eVar2.showDialog(dv8Var5);
                            break;
                        case 5:
                            dv8 dv8Var6 = new dv8(eVar2, 3, false);
                            dv8Var6.B0();
                            eVar2.showDialog(dv8Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            dv8 dv8Var7 = new dv8(eVar2, 4, false);
                            dv8Var7.B0();
                            eVar2.showDialog(dv8Var7);
                            break;
                        case 8:
                            dv8 dv8Var8 = new dv8(eVar2, 5, false);
                            dv8Var8.B0();
                            eVar2.showDialog(dv8Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            dv8 dv8Var9 = new dv8(eVar2, 9, false);
                            dv8Var9.B0();
                            eVar2.showDialog(dv8Var9);
                            break;
                        case 11:
                            dv8 dv8Var10 = new dv8(eVar2, 6, false);
                            dv8Var10.B0();
                            eVar2.showDialog(dv8Var10);
                            break;
                        case 12:
                            dv8 dv8Var11 = new dv8(eVar2, 7, false);
                            dv8Var11.B0();
                            eVar2.showDialog(dv8Var11);
                            break;
                        case 13:
                            dv8 dv8Var12 = new dv8(eVar2, 10, false);
                            dv8Var12.B0();
                            eVar2.showDialog(dv8Var12);
                            break;
                        case 14:
                            dv8 dv8Var13 = new dv8(eVar2, 12, false);
                            dv8Var13.B0();
                            eVar2.showDialog(dv8Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new of6());
                            break;
                        case 16:
                            of6 of6Var = new of6();
                            eVar2.presentFragment(of6Var);
                            of6Var.i0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new st(0));
                            break;
                        case 18:
                            of6 of6Var2 = new of6();
                            eVar2.presentFragment(of6Var2);
                            of6Var2.j0(3);
                            of6Var2.i0(1);
                            break;
                        case 19:
                            of6 of6Var3 = new of6();
                            eVar2.presentFragment(of6Var3);
                            of6Var3.j0(3);
                            of6Var3.i0(2);
                            break;
                        case 20:
                            of6 of6Var4 = new of6();
                            eVar2.presentFragment(of6Var4);
                            of6Var4.i0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            of6 of6Var5 = new of6();
                            eVar2.presentFragment(of6Var5);
                            of6Var5.j0(28700);
                            of6Var5.i0(16388);
                            break;
                        case 23:
                            of6 of6Var6 = new of6();
                            eVar2.presentFragment(of6Var6);
                            of6Var6.j0(28700);
                            of6Var6.i0(8200);
                            break;
                        case 24:
                            of6 of6Var7 = new of6();
                            eVar2.presentFragment(of6Var7);
                            of6Var7.j0(28700);
                            of6Var7.i0(4112);
                            break;
                        case 25:
                            of6 of6Var8 = new of6();
                            eVar2.presentFragment(of6Var8);
                            of6Var8.i0(360928);
                            break;
                        case 26:
                            of6 of6Var9 = new of6();
                            eVar2.presentFragment(of6Var9);
                            of6Var9.j0(360928);
                            of6Var9.i0(32);
                            break;
                        case 27:
                            of6 of6Var10 = new of6();
                            eVar2.presentFragment(of6Var10);
                            of6Var10.j0(360928);
                            of6Var10.i0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new st(1));
                            break;
                        default:
                            of6 of6Var11 = new of6();
                            eVar2.presentFragment(of6Var11);
                            of6Var11.j0(360928);
                            of6Var11.i0(128);
                            break;
                    }
                }
            });
        } else {
            i29Var14 = null;
        }
        if (F(currentAccount, 4)) {
            final byte b92 = 7;
            i29Var15 = new i29(807, fj6.L0(2131746516), fj6.L0(2131743646), R.drawable.msg_settings_premium, new Runnable() { // from class: d29
                @Override // java.lang.Runnable
                public final void run() {
                    byte b122 = b92;
                    e eVar2 = eVar;
                    switch (b122) {
                        case 0:
                            dv8 dv8Var = new dv8(eVar2, 0, false);
                            dv8Var.B0();
                            eVar2.showDialog(dv8Var);
                            break;
                        case 1:
                            dv8 dv8Var2 = new dv8(eVar2, 11, false);
                            dv8Var2.B0();
                            eVar2.showDialog(dv8Var2);
                            break;
                        case 2:
                            dv8 dv8Var3 = new dv8(eVar2, 1, false);
                            dv8Var3.B0();
                            eVar2.showDialog(dv8Var3);
                            break;
                        case 3:
                            dv8 dv8Var4 = new dv8(eVar2, 2, false);
                            dv8Var4.B0();
                            eVar2.showDialog(dv8Var4);
                            break;
                        case 4:
                            dv8 dv8Var5 = new dv8(eVar2, 8, false);
                            dv8Var5.B0();
                            eVar2.showDialog(dv8Var5);
                            break;
                        case 5:
                            dv8 dv8Var6 = new dv8(eVar2, 3, false);
                            dv8Var6.B0();
                            eVar2.showDialog(dv8Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            dv8 dv8Var7 = new dv8(eVar2, 4, false);
                            dv8Var7.B0();
                            eVar2.showDialog(dv8Var7);
                            break;
                        case 8:
                            dv8 dv8Var8 = new dv8(eVar2, 5, false);
                            dv8Var8.B0();
                            eVar2.showDialog(dv8Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            dv8 dv8Var9 = new dv8(eVar2, 9, false);
                            dv8Var9.B0();
                            eVar2.showDialog(dv8Var9);
                            break;
                        case 11:
                            dv8 dv8Var10 = new dv8(eVar2, 6, false);
                            dv8Var10.B0();
                            eVar2.showDialog(dv8Var10);
                            break;
                        case 12:
                            dv8 dv8Var11 = new dv8(eVar2, 7, false);
                            dv8Var11.B0();
                            eVar2.showDialog(dv8Var11);
                            break;
                        case 13:
                            dv8 dv8Var12 = new dv8(eVar2, 10, false);
                            dv8Var12.B0();
                            eVar2.showDialog(dv8Var12);
                            break;
                        case 14:
                            dv8 dv8Var13 = new dv8(eVar2, 12, false);
                            dv8Var13.B0();
                            eVar2.showDialog(dv8Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new of6());
                            break;
                        case 16:
                            of6 of6Var = new of6();
                            eVar2.presentFragment(of6Var);
                            of6Var.i0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new st(0));
                            break;
                        case 18:
                            of6 of6Var2 = new of6();
                            eVar2.presentFragment(of6Var2);
                            of6Var2.j0(3);
                            of6Var2.i0(1);
                            break;
                        case 19:
                            of6 of6Var3 = new of6();
                            eVar2.presentFragment(of6Var3);
                            of6Var3.j0(3);
                            of6Var3.i0(2);
                            break;
                        case 20:
                            of6 of6Var4 = new of6();
                            eVar2.presentFragment(of6Var4);
                            of6Var4.i0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            of6 of6Var5 = new of6();
                            eVar2.presentFragment(of6Var5);
                            of6Var5.j0(28700);
                            of6Var5.i0(16388);
                            break;
                        case 23:
                            of6 of6Var6 = new of6();
                            eVar2.presentFragment(of6Var6);
                            of6Var6.j0(28700);
                            of6Var6.i0(8200);
                            break;
                        case 24:
                            of6 of6Var7 = new of6();
                            eVar2.presentFragment(of6Var7);
                            of6Var7.j0(28700);
                            of6Var7.i0(4112);
                            break;
                        case 25:
                            of6 of6Var8 = new of6();
                            eVar2.presentFragment(of6Var8);
                            of6Var8.i0(360928);
                            break;
                        case 26:
                            of6 of6Var9 = new of6();
                            eVar2.presentFragment(of6Var9);
                            of6Var9.j0(360928);
                            of6Var9.i0(32);
                            break;
                        case 27:
                            of6 of6Var10 = new of6();
                            eVar2.presentFragment(of6Var10);
                            of6Var10.j0(360928);
                            of6Var10.i0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new st(1));
                            break;
                        default:
                            of6 of6Var11 = new of6();
                            eVar2.presentFragment(of6Var11);
                            of6Var11.j0(360928);
                            of6Var11.i0(128);
                            break;
                    }
                }
            });
        } else {
            i29Var15 = null;
        }
        if (F(currentAccount, 5)) {
            final byte b93 = 8;
            i29Var16 = new i29(808, fj6.L0(2131746509), fj6.L0(2131743646), R.drawable.msg_settings_premium, new Runnable() { // from class: d29
                @Override // java.lang.Runnable
                public final void run() {
                    byte b122 = b93;
                    e eVar2 = eVar;
                    switch (b122) {
                        case 0:
                            dv8 dv8Var = new dv8(eVar2, 0, false);
                            dv8Var.B0();
                            eVar2.showDialog(dv8Var);
                            break;
                        case 1:
                            dv8 dv8Var2 = new dv8(eVar2, 11, false);
                            dv8Var2.B0();
                            eVar2.showDialog(dv8Var2);
                            break;
                        case 2:
                            dv8 dv8Var3 = new dv8(eVar2, 1, false);
                            dv8Var3.B0();
                            eVar2.showDialog(dv8Var3);
                            break;
                        case 3:
                            dv8 dv8Var4 = new dv8(eVar2, 2, false);
                            dv8Var4.B0();
                            eVar2.showDialog(dv8Var4);
                            break;
                        case 4:
                            dv8 dv8Var5 = new dv8(eVar2, 8, false);
                            dv8Var5.B0();
                            eVar2.showDialog(dv8Var5);
                            break;
                        case 5:
                            dv8 dv8Var6 = new dv8(eVar2, 3, false);
                            dv8Var6.B0();
                            eVar2.showDialog(dv8Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            dv8 dv8Var7 = new dv8(eVar2, 4, false);
                            dv8Var7.B0();
                            eVar2.showDialog(dv8Var7);
                            break;
                        case 8:
                            dv8 dv8Var8 = new dv8(eVar2, 5, false);
                            dv8Var8.B0();
                            eVar2.showDialog(dv8Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            dv8 dv8Var9 = new dv8(eVar2, 9, false);
                            dv8Var9.B0();
                            eVar2.showDialog(dv8Var9);
                            break;
                        case 11:
                            dv8 dv8Var10 = new dv8(eVar2, 6, false);
                            dv8Var10.B0();
                            eVar2.showDialog(dv8Var10);
                            break;
                        case 12:
                            dv8 dv8Var11 = new dv8(eVar2, 7, false);
                            dv8Var11.B0();
                            eVar2.showDialog(dv8Var11);
                            break;
                        case 13:
                            dv8 dv8Var12 = new dv8(eVar2, 10, false);
                            dv8Var12.B0();
                            eVar2.showDialog(dv8Var12);
                            break;
                        case 14:
                            dv8 dv8Var13 = new dv8(eVar2, 12, false);
                            dv8Var13.B0();
                            eVar2.showDialog(dv8Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new of6());
                            break;
                        case 16:
                            of6 of6Var = new of6();
                            eVar2.presentFragment(of6Var);
                            of6Var.i0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new st(0));
                            break;
                        case 18:
                            of6 of6Var2 = new of6();
                            eVar2.presentFragment(of6Var2);
                            of6Var2.j0(3);
                            of6Var2.i0(1);
                            break;
                        case 19:
                            of6 of6Var3 = new of6();
                            eVar2.presentFragment(of6Var3);
                            of6Var3.j0(3);
                            of6Var3.i0(2);
                            break;
                        case 20:
                            of6 of6Var4 = new of6();
                            eVar2.presentFragment(of6Var4);
                            of6Var4.i0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            of6 of6Var5 = new of6();
                            eVar2.presentFragment(of6Var5);
                            of6Var5.j0(28700);
                            of6Var5.i0(16388);
                            break;
                        case 23:
                            of6 of6Var6 = new of6();
                            eVar2.presentFragment(of6Var6);
                            of6Var6.j0(28700);
                            of6Var6.i0(8200);
                            break;
                        case 24:
                            of6 of6Var7 = new of6();
                            eVar2.presentFragment(of6Var7);
                            of6Var7.j0(28700);
                            of6Var7.i0(4112);
                            break;
                        case 25:
                            of6 of6Var8 = new of6();
                            eVar2.presentFragment(of6Var8);
                            of6Var8.i0(360928);
                            break;
                        case 26:
                            of6 of6Var9 = new of6();
                            eVar2.presentFragment(of6Var9);
                            of6Var9.j0(360928);
                            of6Var9.i0(32);
                            break;
                        case 27:
                            of6 of6Var10 = new of6();
                            eVar2.presentFragment(of6Var10);
                            of6Var10.j0(360928);
                            of6Var10.i0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new st(1));
                            break;
                        default:
                            of6 of6Var11 = new of6();
                            eVar2.presentFragment(of6Var11);
                            of6Var11.j0(360928);
                            of6Var11.i0(128);
                            break;
                    }
                }
            });
        } else {
            i29Var16 = null;
        }
        if (F(currentAccount, 9)) {
            final byte b94 = 10;
            i29Var17 = new i29(809, fj6.L0(2131746558), fj6.L0(2131743646), R.drawable.msg_settings_premium, new Runnable() { // from class: d29
                @Override // java.lang.Runnable
                public final void run() {
                    byte b122 = b94;
                    e eVar2 = eVar;
                    switch (b122) {
                        case 0:
                            dv8 dv8Var = new dv8(eVar2, 0, false);
                            dv8Var.B0();
                            eVar2.showDialog(dv8Var);
                            break;
                        case 1:
                            dv8 dv8Var2 = new dv8(eVar2, 11, false);
                            dv8Var2.B0();
                            eVar2.showDialog(dv8Var2);
                            break;
                        case 2:
                            dv8 dv8Var3 = new dv8(eVar2, 1, false);
                            dv8Var3.B0();
                            eVar2.showDialog(dv8Var3);
                            break;
                        case 3:
                            dv8 dv8Var4 = new dv8(eVar2, 2, false);
                            dv8Var4.B0();
                            eVar2.showDialog(dv8Var4);
                            break;
                        case 4:
                            dv8 dv8Var5 = new dv8(eVar2, 8, false);
                            dv8Var5.B0();
                            eVar2.showDialog(dv8Var5);
                            break;
                        case 5:
                            dv8 dv8Var6 = new dv8(eVar2, 3, false);
                            dv8Var6.B0();
                            eVar2.showDialog(dv8Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            dv8 dv8Var7 = new dv8(eVar2, 4, false);
                            dv8Var7.B0();
                            eVar2.showDialog(dv8Var7);
                            break;
                        case 8:
                            dv8 dv8Var8 = new dv8(eVar2, 5, false);
                            dv8Var8.B0();
                            eVar2.showDialog(dv8Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            dv8 dv8Var9 = new dv8(eVar2, 9, false);
                            dv8Var9.B0();
                            eVar2.showDialog(dv8Var9);
                            break;
                        case 11:
                            dv8 dv8Var10 = new dv8(eVar2, 6, false);
                            dv8Var10.B0();
                            eVar2.showDialog(dv8Var10);
                            break;
                        case 12:
                            dv8 dv8Var11 = new dv8(eVar2, 7, false);
                            dv8Var11.B0();
                            eVar2.showDialog(dv8Var11);
                            break;
                        case 13:
                            dv8 dv8Var12 = new dv8(eVar2, 10, false);
                            dv8Var12.B0();
                            eVar2.showDialog(dv8Var12);
                            break;
                        case 14:
                            dv8 dv8Var13 = new dv8(eVar2, 12, false);
                            dv8Var13.B0();
                            eVar2.showDialog(dv8Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new of6());
                            break;
                        case 16:
                            of6 of6Var = new of6();
                            eVar2.presentFragment(of6Var);
                            of6Var.i0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new st(0));
                            break;
                        case 18:
                            of6 of6Var2 = new of6();
                            eVar2.presentFragment(of6Var2);
                            of6Var2.j0(3);
                            of6Var2.i0(1);
                            break;
                        case 19:
                            of6 of6Var3 = new of6();
                            eVar2.presentFragment(of6Var3);
                            of6Var3.j0(3);
                            of6Var3.i0(2);
                            break;
                        case 20:
                            of6 of6Var4 = new of6();
                            eVar2.presentFragment(of6Var4);
                            of6Var4.i0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            of6 of6Var5 = new of6();
                            eVar2.presentFragment(of6Var5);
                            of6Var5.j0(28700);
                            of6Var5.i0(16388);
                            break;
                        case 23:
                            of6 of6Var6 = new of6();
                            eVar2.presentFragment(of6Var6);
                            of6Var6.j0(28700);
                            of6Var6.i0(8200);
                            break;
                        case 24:
                            of6 of6Var7 = new of6();
                            eVar2.presentFragment(of6Var7);
                            of6Var7.j0(28700);
                            of6Var7.i0(4112);
                            break;
                        case 25:
                            of6 of6Var8 = new of6();
                            eVar2.presentFragment(of6Var8);
                            of6Var8.i0(360928);
                            break;
                        case 26:
                            of6 of6Var9 = new of6();
                            eVar2.presentFragment(of6Var9);
                            of6Var9.j0(360928);
                            of6Var9.i0(32);
                            break;
                        case 27:
                            of6 of6Var10 = new of6();
                            eVar2.presentFragment(of6Var10);
                            of6Var10.j0(360928);
                            of6Var10.i0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new st(1));
                            break;
                        default:
                            of6 of6Var11 = new of6();
                            eVar2.presentFragment(of6Var11);
                            of6Var11.j0(360928);
                            of6Var11.i0(128);
                            break;
                    }
                }
            });
        } else {
            i29Var17 = null;
        }
        if (F(currentAccount, 6)) {
            final byte b95 = 11;
            i29Var18 = new i29(810, fj6.L0(2131746520), fj6.L0(2131743646), R.drawable.msg_settings_premium, new Runnable() { // from class: d29
                @Override // java.lang.Runnable
                public final void run() {
                    byte b122 = b95;
                    e eVar2 = eVar;
                    switch (b122) {
                        case 0:
                            dv8 dv8Var = new dv8(eVar2, 0, false);
                            dv8Var.B0();
                            eVar2.showDialog(dv8Var);
                            break;
                        case 1:
                            dv8 dv8Var2 = new dv8(eVar2, 11, false);
                            dv8Var2.B0();
                            eVar2.showDialog(dv8Var2);
                            break;
                        case 2:
                            dv8 dv8Var3 = new dv8(eVar2, 1, false);
                            dv8Var3.B0();
                            eVar2.showDialog(dv8Var3);
                            break;
                        case 3:
                            dv8 dv8Var4 = new dv8(eVar2, 2, false);
                            dv8Var4.B0();
                            eVar2.showDialog(dv8Var4);
                            break;
                        case 4:
                            dv8 dv8Var5 = new dv8(eVar2, 8, false);
                            dv8Var5.B0();
                            eVar2.showDialog(dv8Var5);
                            break;
                        case 5:
                            dv8 dv8Var6 = new dv8(eVar2, 3, false);
                            dv8Var6.B0();
                            eVar2.showDialog(dv8Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            dv8 dv8Var7 = new dv8(eVar2, 4, false);
                            dv8Var7.B0();
                            eVar2.showDialog(dv8Var7);
                            break;
                        case 8:
                            dv8 dv8Var8 = new dv8(eVar2, 5, false);
                            dv8Var8.B0();
                            eVar2.showDialog(dv8Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            dv8 dv8Var9 = new dv8(eVar2, 9, false);
                            dv8Var9.B0();
                            eVar2.showDialog(dv8Var9);
                            break;
                        case 11:
                            dv8 dv8Var10 = new dv8(eVar2, 6, false);
                            dv8Var10.B0();
                            eVar2.showDialog(dv8Var10);
                            break;
                        case 12:
                            dv8 dv8Var11 = new dv8(eVar2, 7, false);
                            dv8Var11.B0();
                            eVar2.showDialog(dv8Var11);
                            break;
                        case 13:
                            dv8 dv8Var12 = new dv8(eVar2, 10, false);
                            dv8Var12.B0();
                            eVar2.showDialog(dv8Var12);
                            break;
                        case 14:
                            dv8 dv8Var13 = new dv8(eVar2, 12, false);
                            dv8Var13.B0();
                            eVar2.showDialog(dv8Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new of6());
                            break;
                        case 16:
                            of6 of6Var = new of6();
                            eVar2.presentFragment(of6Var);
                            of6Var.i0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new st(0));
                            break;
                        case 18:
                            of6 of6Var2 = new of6();
                            eVar2.presentFragment(of6Var2);
                            of6Var2.j0(3);
                            of6Var2.i0(1);
                            break;
                        case 19:
                            of6 of6Var3 = new of6();
                            eVar2.presentFragment(of6Var3);
                            of6Var3.j0(3);
                            of6Var3.i0(2);
                            break;
                        case 20:
                            of6 of6Var4 = new of6();
                            eVar2.presentFragment(of6Var4);
                            of6Var4.i0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            of6 of6Var5 = new of6();
                            eVar2.presentFragment(of6Var5);
                            of6Var5.j0(28700);
                            of6Var5.i0(16388);
                            break;
                        case 23:
                            of6 of6Var6 = new of6();
                            eVar2.presentFragment(of6Var6);
                            of6Var6.j0(28700);
                            of6Var6.i0(8200);
                            break;
                        case 24:
                            of6 of6Var7 = new of6();
                            eVar2.presentFragment(of6Var7);
                            of6Var7.j0(28700);
                            of6Var7.i0(4112);
                            break;
                        case 25:
                            of6 of6Var8 = new of6();
                            eVar2.presentFragment(of6Var8);
                            of6Var8.i0(360928);
                            break;
                        case 26:
                            of6 of6Var9 = new of6();
                            eVar2.presentFragment(of6Var9);
                            of6Var9.j0(360928);
                            of6Var9.i0(32);
                            break;
                        case 27:
                            of6 of6Var10 = new of6();
                            eVar2.presentFragment(of6Var10);
                            of6Var10.j0(360928);
                            of6Var10.i0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new st(1));
                            break;
                        default:
                            of6 of6Var11 = new of6();
                            eVar2.presentFragment(of6Var11);
                            of6Var11.j0(360928);
                            of6Var11.i0(128);
                            break;
                    }
                }
            });
        } else {
            i29Var18 = null;
        }
        if (F(currentAccount, 7)) {
            final byte b96 = 12;
            i29Var19 = new i29(811, fj6.L0(2131746555), fj6.L0(2131743646), R.drawable.msg_settings_premium, new Runnable() { // from class: d29
                @Override // java.lang.Runnable
                public final void run() {
                    byte b122 = b96;
                    e eVar2 = eVar;
                    switch (b122) {
                        case 0:
                            dv8 dv8Var = new dv8(eVar2, 0, false);
                            dv8Var.B0();
                            eVar2.showDialog(dv8Var);
                            break;
                        case 1:
                            dv8 dv8Var2 = new dv8(eVar2, 11, false);
                            dv8Var2.B0();
                            eVar2.showDialog(dv8Var2);
                            break;
                        case 2:
                            dv8 dv8Var3 = new dv8(eVar2, 1, false);
                            dv8Var3.B0();
                            eVar2.showDialog(dv8Var3);
                            break;
                        case 3:
                            dv8 dv8Var4 = new dv8(eVar2, 2, false);
                            dv8Var4.B0();
                            eVar2.showDialog(dv8Var4);
                            break;
                        case 4:
                            dv8 dv8Var5 = new dv8(eVar2, 8, false);
                            dv8Var5.B0();
                            eVar2.showDialog(dv8Var5);
                            break;
                        case 5:
                            dv8 dv8Var6 = new dv8(eVar2, 3, false);
                            dv8Var6.B0();
                            eVar2.showDialog(dv8Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            dv8 dv8Var7 = new dv8(eVar2, 4, false);
                            dv8Var7.B0();
                            eVar2.showDialog(dv8Var7);
                            break;
                        case 8:
                            dv8 dv8Var8 = new dv8(eVar2, 5, false);
                            dv8Var8.B0();
                            eVar2.showDialog(dv8Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            dv8 dv8Var9 = new dv8(eVar2, 9, false);
                            dv8Var9.B0();
                            eVar2.showDialog(dv8Var9);
                            break;
                        case 11:
                            dv8 dv8Var10 = new dv8(eVar2, 6, false);
                            dv8Var10.B0();
                            eVar2.showDialog(dv8Var10);
                            break;
                        case 12:
                            dv8 dv8Var11 = new dv8(eVar2, 7, false);
                            dv8Var11.B0();
                            eVar2.showDialog(dv8Var11);
                            break;
                        case 13:
                            dv8 dv8Var12 = new dv8(eVar2, 10, false);
                            dv8Var12.B0();
                            eVar2.showDialog(dv8Var12);
                            break;
                        case 14:
                            dv8 dv8Var13 = new dv8(eVar2, 12, false);
                            dv8Var13.B0();
                            eVar2.showDialog(dv8Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new of6());
                            break;
                        case 16:
                            of6 of6Var = new of6();
                            eVar2.presentFragment(of6Var);
                            of6Var.i0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new st(0));
                            break;
                        case 18:
                            of6 of6Var2 = new of6();
                            eVar2.presentFragment(of6Var2);
                            of6Var2.j0(3);
                            of6Var2.i0(1);
                            break;
                        case 19:
                            of6 of6Var3 = new of6();
                            eVar2.presentFragment(of6Var3);
                            of6Var3.j0(3);
                            of6Var3.i0(2);
                            break;
                        case 20:
                            of6 of6Var4 = new of6();
                            eVar2.presentFragment(of6Var4);
                            of6Var4.i0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            of6 of6Var5 = new of6();
                            eVar2.presentFragment(of6Var5);
                            of6Var5.j0(28700);
                            of6Var5.i0(16388);
                            break;
                        case 23:
                            of6 of6Var6 = new of6();
                            eVar2.presentFragment(of6Var6);
                            of6Var6.j0(28700);
                            of6Var6.i0(8200);
                            break;
                        case 24:
                            of6 of6Var7 = new of6();
                            eVar2.presentFragment(of6Var7);
                            of6Var7.j0(28700);
                            of6Var7.i0(4112);
                            break;
                        case 25:
                            of6 of6Var8 = new of6();
                            eVar2.presentFragment(of6Var8);
                            of6Var8.i0(360928);
                            break;
                        case 26:
                            of6 of6Var9 = new of6();
                            eVar2.presentFragment(of6Var9);
                            of6Var9.j0(360928);
                            of6Var9.i0(32);
                            break;
                        case 27:
                            of6 of6Var10 = new of6();
                            eVar2.presentFragment(of6Var10);
                            of6Var10.j0(360928);
                            of6Var10.i0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new st(1));
                            break;
                        default:
                            of6 of6Var11 = new of6();
                            eVar2.presentFragment(of6Var11);
                            of6Var11.j0(360928);
                            of6Var11.i0(128);
                            break;
                    }
                }
            });
        } else {
            i29Var19 = null;
        }
        if (F(currentAccount, 10)) {
            final byte b97 = 13;
            i29Var20 = new i29(812, fj6.L0(2131746553), fj6.L0(2131743646), R.drawable.msg_settings_premium, new Runnable() { // from class: d29
                @Override // java.lang.Runnable
                public final void run() {
                    byte b122 = b97;
                    e eVar2 = eVar;
                    switch (b122) {
                        case 0:
                            dv8 dv8Var = new dv8(eVar2, 0, false);
                            dv8Var.B0();
                            eVar2.showDialog(dv8Var);
                            break;
                        case 1:
                            dv8 dv8Var2 = new dv8(eVar2, 11, false);
                            dv8Var2.B0();
                            eVar2.showDialog(dv8Var2);
                            break;
                        case 2:
                            dv8 dv8Var3 = new dv8(eVar2, 1, false);
                            dv8Var3.B0();
                            eVar2.showDialog(dv8Var3);
                            break;
                        case 3:
                            dv8 dv8Var4 = new dv8(eVar2, 2, false);
                            dv8Var4.B0();
                            eVar2.showDialog(dv8Var4);
                            break;
                        case 4:
                            dv8 dv8Var5 = new dv8(eVar2, 8, false);
                            dv8Var5.B0();
                            eVar2.showDialog(dv8Var5);
                            break;
                        case 5:
                            dv8 dv8Var6 = new dv8(eVar2, 3, false);
                            dv8Var6.B0();
                            eVar2.showDialog(dv8Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            dv8 dv8Var7 = new dv8(eVar2, 4, false);
                            dv8Var7.B0();
                            eVar2.showDialog(dv8Var7);
                            break;
                        case 8:
                            dv8 dv8Var8 = new dv8(eVar2, 5, false);
                            dv8Var8.B0();
                            eVar2.showDialog(dv8Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            dv8 dv8Var9 = new dv8(eVar2, 9, false);
                            dv8Var9.B0();
                            eVar2.showDialog(dv8Var9);
                            break;
                        case 11:
                            dv8 dv8Var10 = new dv8(eVar2, 6, false);
                            dv8Var10.B0();
                            eVar2.showDialog(dv8Var10);
                            break;
                        case 12:
                            dv8 dv8Var11 = new dv8(eVar2, 7, false);
                            dv8Var11.B0();
                            eVar2.showDialog(dv8Var11);
                            break;
                        case 13:
                            dv8 dv8Var12 = new dv8(eVar2, 10, false);
                            dv8Var12.B0();
                            eVar2.showDialog(dv8Var12);
                            break;
                        case 14:
                            dv8 dv8Var13 = new dv8(eVar2, 12, false);
                            dv8Var13.B0();
                            eVar2.showDialog(dv8Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new of6());
                            break;
                        case 16:
                            of6 of6Var = new of6();
                            eVar2.presentFragment(of6Var);
                            of6Var.i0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new st(0));
                            break;
                        case 18:
                            of6 of6Var2 = new of6();
                            eVar2.presentFragment(of6Var2);
                            of6Var2.j0(3);
                            of6Var2.i0(1);
                            break;
                        case 19:
                            of6 of6Var3 = new of6();
                            eVar2.presentFragment(of6Var3);
                            of6Var3.j0(3);
                            of6Var3.i0(2);
                            break;
                        case 20:
                            of6 of6Var4 = new of6();
                            eVar2.presentFragment(of6Var4);
                            of6Var4.i0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            of6 of6Var5 = new of6();
                            eVar2.presentFragment(of6Var5);
                            of6Var5.j0(28700);
                            of6Var5.i0(16388);
                            break;
                        case 23:
                            of6 of6Var6 = new of6();
                            eVar2.presentFragment(of6Var6);
                            of6Var6.j0(28700);
                            of6Var6.i0(8200);
                            break;
                        case 24:
                            of6 of6Var7 = new of6();
                            eVar2.presentFragment(of6Var7);
                            of6Var7.j0(28700);
                            of6Var7.i0(4112);
                            break;
                        case 25:
                            of6 of6Var8 = new of6();
                            eVar2.presentFragment(of6Var8);
                            of6Var8.i0(360928);
                            break;
                        case 26:
                            of6 of6Var9 = new of6();
                            eVar2.presentFragment(of6Var9);
                            of6Var9.j0(360928);
                            of6Var9.i0(32);
                            break;
                        case 27:
                            of6 of6Var10 = new of6();
                            eVar2.presentFragment(of6Var10);
                            of6Var10.j0(360928);
                            of6Var10.i0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new st(1));
                            break;
                        default:
                            of6 of6Var11 = new of6();
                            eVar2.presentFragment(of6Var11);
                            of6Var11.j0(360928);
                            of6Var11.i0(128);
                            break;
                    }
                }
            });
        } else {
            i29Var20 = null;
        }
        if (F(currentAccount, 12)) {
            final byte b98 = 14;
            i29Var21 = new i29(813, fj6.L0(2131746537), fj6.L0(2131743646), R.drawable.msg_settings_premium, new Runnable() { // from class: d29
                @Override // java.lang.Runnable
                public final void run() {
                    byte b122 = b98;
                    e eVar2 = eVar;
                    switch (b122) {
                        case 0:
                            dv8 dv8Var = new dv8(eVar2, 0, false);
                            dv8Var.B0();
                            eVar2.showDialog(dv8Var);
                            break;
                        case 1:
                            dv8 dv8Var2 = new dv8(eVar2, 11, false);
                            dv8Var2.B0();
                            eVar2.showDialog(dv8Var2);
                            break;
                        case 2:
                            dv8 dv8Var3 = new dv8(eVar2, 1, false);
                            dv8Var3.B0();
                            eVar2.showDialog(dv8Var3);
                            break;
                        case 3:
                            dv8 dv8Var4 = new dv8(eVar2, 2, false);
                            dv8Var4.B0();
                            eVar2.showDialog(dv8Var4);
                            break;
                        case 4:
                            dv8 dv8Var5 = new dv8(eVar2, 8, false);
                            dv8Var5.B0();
                            eVar2.showDialog(dv8Var5);
                            break;
                        case 5:
                            dv8 dv8Var6 = new dv8(eVar2, 3, false);
                            dv8Var6.B0();
                            eVar2.showDialog(dv8Var6);
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            dv8 dv8Var7 = new dv8(eVar2, 4, false);
                            dv8Var7.B0();
                            eVar2.showDialog(dv8Var7);
                            break;
                        case 8:
                            dv8 dv8Var8 = new dv8(eVar2, 5, false);
                            dv8Var8.B0();
                            eVar2.showDialog(dv8Var8);
                            break;
                        case 9:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 10:
                            dv8 dv8Var9 = new dv8(eVar2, 9, false);
                            dv8Var9.B0();
                            eVar2.showDialog(dv8Var9);
                            break;
                        case 11:
                            dv8 dv8Var10 = new dv8(eVar2, 6, false);
                            dv8Var10.B0();
                            eVar2.showDialog(dv8Var10);
                            break;
                        case 12:
                            dv8 dv8Var11 = new dv8(eVar2, 7, false);
                            dv8Var11.B0();
                            eVar2.showDialog(dv8Var11);
                            break;
                        case 13:
                            dv8 dv8Var12 = new dv8(eVar2, 10, false);
                            dv8Var12.B0();
                            eVar2.showDialog(dv8Var12);
                            break;
                        case 14:
                            dv8 dv8Var13 = new dv8(eVar2, 12, false);
                            dv8Var13.B0();
                            eVar2.showDialog(dv8Var13);
                            break;
                        case 15:
                            eVar2.presentFragment(new of6());
                            break;
                        case 16:
                            of6 of6Var = new of6();
                            eVar2.presentFragment(of6Var);
                            of6Var.i0(3);
                            break;
                        case 17:
                            eVar2.presentFragment(new st(0));
                            break;
                        case 18:
                            of6 of6Var2 = new of6();
                            eVar2.presentFragment(of6Var2);
                            of6Var2.j0(3);
                            of6Var2.i0(1);
                            break;
                        case 19:
                            of6 of6Var3 = new of6();
                            eVar2.presentFragment(of6Var3);
                            of6Var3.j0(3);
                            of6Var3.i0(2);
                            break;
                        case 20:
                            of6 of6Var4 = new of6();
                            eVar2.presentFragment(of6Var4);
                            of6Var4.i0(28700);
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            of6 of6Var5 = new of6();
                            eVar2.presentFragment(of6Var5);
                            of6Var5.j0(28700);
                            of6Var5.i0(16388);
                            break;
                        case 23:
                            of6 of6Var6 = new of6();
                            eVar2.presentFragment(of6Var6);
                            of6Var6.j0(28700);
                            of6Var6.i0(8200);
                            break;
                        case 24:
                            of6 of6Var7 = new of6();
                            eVar2.presentFragment(of6Var7);
                            of6Var7.j0(28700);
                            of6Var7.i0(4112);
                            break;
                        case 25:
                            of6 of6Var8 = new of6();
                            eVar2.presentFragment(of6Var8);
                            of6Var8.i0(360928);
                            break;
                        case 26:
                            of6 of6Var9 = new of6();
                            eVar2.presentFragment(of6Var9);
                            of6Var9.j0(360928);
                            of6Var9.i0(32);
                            break;
                        case 27:
                            of6 of6Var10 = new of6();
                            eVar2.presentFragment(of6Var10);
                            of6Var10.j0(360928);
                            of6Var10.i0(64);
                            break;
                        case 28:
                            eVar2.presentFragment(new st(1));
                            break;
                        default:
                            of6 of6Var11 = new of6();
                            eVar2.presentFragment(of6Var11);
                            of6Var11.j0(360928);
                            of6Var11.i0(128);
                            break;
                    }
                }
            });
        } else {
            i29Var21 = null;
        }
        final byte b99 = 15;
        i29 i29Var134 = new i29(900, fj6.L0(2131746599), null, R.drawable.msg2_battery, new Runnable() { // from class: d29
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b99;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        dv8 dv8Var = new dv8(eVar2, 0, false);
                        dv8Var.B0();
                        eVar2.showDialog(dv8Var);
                        break;
                    case 1:
                        dv8 dv8Var2 = new dv8(eVar2, 11, false);
                        dv8Var2.B0();
                        eVar2.showDialog(dv8Var2);
                        break;
                    case 2:
                        dv8 dv8Var3 = new dv8(eVar2, 1, false);
                        dv8Var3.B0();
                        eVar2.showDialog(dv8Var3);
                        break;
                    case 3:
                        dv8 dv8Var4 = new dv8(eVar2, 2, false);
                        dv8Var4.B0();
                        eVar2.showDialog(dv8Var4);
                        break;
                    case 4:
                        dv8 dv8Var5 = new dv8(eVar2, 8, false);
                        dv8Var5.B0();
                        eVar2.showDialog(dv8Var5);
                        break;
                    case 5:
                        dv8 dv8Var6 = new dv8(eVar2, 3, false);
                        dv8Var6.B0();
                        eVar2.showDialog(dv8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        dv8 dv8Var7 = new dv8(eVar2, 4, false);
                        dv8Var7.B0();
                        eVar2.showDialog(dv8Var7);
                        break;
                    case 8:
                        dv8 dv8Var8 = new dv8(eVar2, 5, false);
                        dv8Var8.B0();
                        eVar2.showDialog(dv8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        dv8 dv8Var9 = new dv8(eVar2, 9, false);
                        dv8Var9.B0();
                        eVar2.showDialog(dv8Var9);
                        break;
                    case 11:
                        dv8 dv8Var10 = new dv8(eVar2, 6, false);
                        dv8Var10.B0();
                        eVar2.showDialog(dv8Var10);
                        break;
                    case 12:
                        dv8 dv8Var11 = new dv8(eVar2, 7, false);
                        dv8Var11.B0();
                        eVar2.showDialog(dv8Var11);
                        break;
                    case 13:
                        dv8 dv8Var12 = new dv8(eVar2, 10, false);
                        dv8Var12.B0();
                        eVar2.showDialog(dv8Var12);
                        break;
                    case 14:
                        dv8 dv8Var13 = new dv8(eVar2, 12, false);
                        dv8Var13.B0();
                        eVar2.showDialog(dv8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new of6());
                        break;
                    case 16:
                        of6 of6Var = new of6();
                        eVar2.presentFragment(of6Var);
                        of6Var.i0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new st(0));
                        break;
                    case 18:
                        of6 of6Var2 = new of6();
                        eVar2.presentFragment(of6Var2);
                        of6Var2.j0(3);
                        of6Var2.i0(1);
                        break;
                    case 19:
                        of6 of6Var3 = new of6();
                        eVar2.presentFragment(of6Var3);
                        of6Var3.j0(3);
                        of6Var3.i0(2);
                        break;
                    case 20:
                        of6 of6Var4 = new of6();
                        eVar2.presentFragment(of6Var4);
                        of6Var4.i0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        of6 of6Var5 = new of6();
                        eVar2.presentFragment(of6Var5);
                        of6Var5.j0(28700);
                        of6Var5.i0(16388);
                        break;
                    case 23:
                        of6 of6Var6 = new of6();
                        eVar2.presentFragment(of6Var6);
                        of6Var6.j0(28700);
                        of6Var6.i0(8200);
                        break;
                    case 24:
                        of6 of6Var7 = new of6();
                        eVar2.presentFragment(of6Var7);
                        of6Var7.j0(28700);
                        of6Var7.i0(4112);
                        break;
                    case 25:
                        of6 of6Var8 = new of6();
                        eVar2.presentFragment(of6Var8);
                        of6Var8.i0(360928);
                        break;
                    case 26:
                        of6 of6Var9 = new of6();
                        eVar2.presentFragment(of6Var9);
                        of6Var9.j0(360928);
                        of6Var9.i0(32);
                        break;
                    case 27:
                        of6 of6Var10 = new of6();
                        eVar2.presentFragment(of6Var10);
                        of6Var10.j0(360928);
                        of6Var10.i0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new st(1));
                        break;
                    default:
                        of6 of6Var11 = new of6();
                        eVar2.presentFragment(of6Var11);
                        of6Var11.j0(360928);
                        of6Var11.i0(128);
                        break;
                }
            }
        });
        i29Var134.h = "tg://settings/power-saving";
        final byte b100 = 16;
        i29 i29Var135 = new i29(901, fj6.L0(2131748486), fj6.L0(2131746599), R.drawable.msg2_battery, new Runnable() { // from class: d29
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b100;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        dv8 dv8Var = new dv8(eVar2, 0, false);
                        dv8Var.B0();
                        eVar2.showDialog(dv8Var);
                        break;
                    case 1:
                        dv8 dv8Var2 = new dv8(eVar2, 11, false);
                        dv8Var2.B0();
                        eVar2.showDialog(dv8Var2);
                        break;
                    case 2:
                        dv8 dv8Var3 = new dv8(eVar2, 1, false);
                        dv8Var3.B0();
                        eVar2.showDialog(dv8Var3);
                        break;
                    case 3:
                        dv8 dv8Var4 = new dv8(eVar2, 2, false);
                        dv8Var4.B0();
                        eVar2.showDialog(dv8Var4);
                        break;
                    case 4:
                        dv8 dv8Var5 = new dv8(eVar2, 8, false);
                        dv8Var5.B0();
                        eVar2.showDialog(dv8Var5);
                        break;
                    case 5:
                        dv8 dv8Var6 = new dv8(eVar2, 3, false);
                        dv8Var6.B0();
                        eVar2.showDialog(dv8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        dv8 dv8Var7 = new dv8(eVar2, 4, false);
                        dv8Var7.B0();
                        eVar2.showDialog(dv8Var7);
                        break;
                    case 8:
                        dv8 dv8Var8 = new dv8(eVar2, 5, false);
                        dv8Var8.B0();
                        eVar2.showDialog(dv8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        dv8 dv8Var9 = new dv8(eVar2, 9, false);
                        dv8Var9.B0();
                        eVar2.showDialog(dv8Var9);
                        break;
                    case 11:
                        dv8 dv8Var10 = new dv8(eVar2, 6, false);
                        dv8Var10.B0();
                        eVar2.showDialog(dv8Var10);
                        break;
                    case 12:
                        dv8 dv8Var11 = new dv8(eVar2, 7, false);
                        dv8Var11.B0();
                        eVar2.showDialog(dv8Var11);
                        break;
                    case 13:
                        dv8 dv8Var12 = new dv8(eVar2, 10, false);
                        dv8Var12.B0();
                        eVar2.showDialog(dv8Var12);
                        break;
                    case 14:
                        dv8 dv8Var13 = new dv8(eVar2, 12, false);
                        dv8Var13.B0();
                        eVar2.showDialog(dv8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new of6());
                        break;
                    case 16:
                        of6 of6Var = new of6();
                        eVar2.presentFragment(of6Var);
                        of6Var.i0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new st(0));
                        break;
                    case 18:
                        of6 of6Var2 = new of6();
                        eVar2.presentFragment(of6Var2);
                        of6Var2.j0(3);
                        of6Var2.i0(1);
                        break;
                    case 19:
                        of6 of6Var3 = new of6();
                        eVar2.presentFragment(of6Var3);
                        of6Var3.j0(3);
                        of6Var3.i0(2);
                        break;
                    case 20:
                        of6 of6Var4 = new of6();
                        eVar2.presentFragment(of6Var4);
                        of6Var4.i0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        of6 of6Var5 = new of6();
                        eVar2.presentFragment(of6Var5);
                        of6Var5.j0(28700);
                        of6Var5.i0(16388);
                        break;
                    case 23:
                        of6 of6Var6 = new of6();
                        eVar2.presentFragment(of6Var6);
                        of6Var6.j0(28700);
                        of6Var6.i0(8200);
                        break;
                    case 24:
                        of6 of6Var7 = new of6();
                        eVar2.presentFragment(of6Var7);
                        of6Var7.j0(28700);
                        of6Var7.i0(4112);
                        break;
                    case 25:
                        of6 of6Var8 = new of6();
                        eVar2.presentFragment(of6Var8);
                        of6Var8.i0(360928);
                        break;
                    case 26:
                        of6 of6Var9 = new of6();
                        eVar2.presentFragment(of6Var9);
                        of6Var9.j0(360928);
                        of6Var9.i0(32);
                        break;
                    case 27:
                        of6 of6Var10 = new of6();
                        eVar2.presentFragment(of6Var10);
                        of6Var10.j0(360928);
                        of6Var10.i0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new st(1));
                        break;
                    default:
                        of6 of6Var11 = new of6();
                        eVar2.presentFragment(of6Var11);
                        of6Var11.j0(360928);
                        of6Var11.i0(128);
                        break;
                }
            }
        });
        i29Var135.h = "tg://settings/power-saving/stickers";
        final byte b101 = 18;
        i29 i29Var136 = new i29(902, fj6.L0(2131748498), null, fj6.L0(2131746599), fj6.L0(2131748486), R.drawable.msg2_battery, new Runnable() { // from class: d29
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b101;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        dv8 dv8Var = new dv8(eVar2, 0, false);
                        dv8Var.B0();
                        eVar2.showDialog(dv8Var);
                        break;
                    case 1:
                        dv8 dv8Var2 = new dv8(eVar2, 11, false);
                        dv8Var2.B0();
                        eVar2.showDialog(dv8Var2);
                        break;
                    case 2:
                        dv8 dv8Var3 = new dv8(eVar2, 1, false);
                        dv8Var3.B0();
                        eVar2.showDialog(dv8Var3);
                        break;
                    case 3:
                        dv8 dv8Var4 = new dv8(eVar2, 2, false);
                        dv8Var4.B0();
                        eVar2.showDialog(dv8Var4);
                        break;
                    case 4:
                        dv8 dv8Var5 = new dv8(eVar2, 8, false);
                        dv8Var5.B0();
                        eVar2.showDialog(dv8Var5);
                        break;
                    case 5:
                        dv8 dv8Var6 = new dv8(eVar2, 3, false);
                        dv8Var6.B0();
                        eVar2.showDialog(dv8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        dv8 dv8Var7 = new dv8(eVar2, 4, false);
                        dv8Var7.B0();
                        eVar2.showDialog(dv8Var7);
                        break;
                    case 8:
                        dv8 dv8Var8 = new dv8(eVar2, 5, false);
                        dv8Var8.B0();
                        eVar2.showDialog(dv8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        dv8 dv8Var9 = new dv8(eVar2, 9, false);
                        dv8Var9.B0();
                        eVar2.showDialog(dv8Var9);
                        break;
                    case 11:
                        dv8 dv8Var10 = new dv8(eVar2, 6, false);
                        dv8Var10.B0();
                        eVar2.showDialog(dv8Var10);
                        break;
                    case 12:
                        dv8 dv8Var11 = new dv8(eVar2, 7, false);
                        dv8Var11.B0();
                        eVar2.showDialog(dv8Var11);
                        break;
                    case 13:
                        dv8 dv8Var12 = new dv8(eVar2, 10, false);
                        dv8Var12.B0();
                        eVar2.showDialog(dv8Var12);
                        break;
                    case 14:
                        dv8 dv8Var13 = new dv8(eVar2, 12, false);
                        dv8Var13.B0();
                        eVar2.showDialog(dv8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new of6());
                        break;
                    case 16:
                        of6 of6Var = new of6();
                        eVar2.presentFragment(of6Var);
                        of6Var.i0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new st(0));
                        break;
                    case 18:
                        of6 of6Var2 = new of6();
                        eVar2.presentFragment(of6Var2);
                        of6Var2.j0(3);
                        of6Var2.i0(1);
                        break;
                    case 19:
                        of6 of6Var3 = new of6();
                        eVar2.presentFragment(of6Var3);
                        of6Var3.j0(3);
                        of6Var3.i0(2);
                        break;
                    case 20:
                        of6 of6Var4 = new of6();
                        eVar2.presentFragment(of6Var4);
                        of6Var4.i0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        of6 of6Var5 = new of6();
                        eVar2.presentFragment(of6Var5);
                        of6Var5.j0(28700);
                        of6Var5.i0(16388);
                        break;
                    case 23:
                        of6 of6Var6 = new of6();
                        eVar2.presentFragment(of6Var6);
                        of6Var6.j0(28700);
                        of6Var6.i0(8200);
                        break;
                    case 24:
                        of6 of6Var7 = new of6();
                        eVar2.presentFragment(of6Var7);
                        of6Var7.j0(28700);
                        of6Var7.i0(4112);
                        break;
                    case 25:
                        of6 of6Var8 = new of6();
                        eVar2.presentFragment(of6Var8);
                        of6Var8.i0(360928);
                        break;
                    case 26:
                        of6 of6Var9 = new of6();
                        eVar2.presentFragment(of6Var9);
                        of6Var9.j0(360928);
                        of6Var9.i0(32);
                        break;
                    case 27:
                        of6 of6Var10 = new of6();
                        eVar2.presentFragment(of6Var10);
                        of6Var10.j0(360928);
                        of6Var10.i0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new st(1));
                        break;
                    default:
                        of6 of6Var11 = new of6();
                        eVar2.presentFragment(of6Var11);
                        of6Var11.j0(360928);
                        of6Var11.i0(128);
                        break;
                }
            }
        });
        final byte b102 = 19;
        i29 i29Var137 = new i29(903, fj6.L0(2131748500), null, fj6.L0(2131746599), fj6.L0(2131748486), R.drawable.msg2_battery, new Runnable() { // from class: d29
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b102;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        dv8 dv8Var = new dv8(eVar2, 0, false);
                        dv8Var.B0();
                        eVar2.showDialog(dv8Var);
                        break;
                    case 1:
                        dv8 dv8Var2 = new dv8(eVar2, 11, false);
                        dv8Var2.B0();
                        eVar2.showDialog(dv8Var2);
                        break;
                    case 2:
                        dv8 dv8Var3 = new dv8(eVar2, 1, false);
                        dv8Var3.B0();
                        eVar2.showDialog(dv8Var3);
                        break;
                    case 3:
                        dv8 dv8Var4 = new dv8(eVar2, 2, false);
                        dv8Var4.B0();
                        eVar2.showDialog(dv8Var4);
                        break;
                    case 4:
                        dv8 dv8Var5 = new dv8(eVar2, 8, false);
                        dv8Var5.B0();
                        eVar2.showDialog(dv8Var5);
                        break;
                    case 5:
                        dv8 dv8Var6 = new dv8(eVar2, 3, false);
                        dv8Var6.B0();
                        eVar2.showDialog(dv8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        dv8 dv8Var7 = new dv8(eVar2, 4, false);
                        dv8Var7.B0();
                        eVar2.showDialog(dv8Var7);
                        break;
                    case 8:
                        dv8 dv8Var8 = new dv8(eVar2, 5, false);
                        dv8Var8.B0();
                        eVar2.showDialog(dv8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        dv8 dv8Var9 = new dv8(eVar2, 9, false);
                        dv8Var9.B0();
                        eVar2.showDialog(dv8Var9);
                        break;
                    case 11:
                        dv8 dv8Var10 = new dv8(eVar2, 6, false);
                        dv8Var10.B0();
                        eVar2.showDialog(dv8Var10);
                        break;
                    case 12:
                        dv8 dv8Var11 = new dv8(eVar2, 7, false);
                        dv8Var11.B0();
                        eVar2.showDialog(dv8Var11);
                        break;
                    case 13:
                        dv8 dv8Var12 = new dv8(eVar2, 10, false);
                        dv8Var12.B0();
                        eVar2.showDialog(dv8Var12);
                        break;
                    case 14:
                        dv8 dv8Var13 = new dv8(eVar2, 12, false);
                        dv8Var13.B0();
                        eVar2.showDialog(dv8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new of6());
                        break;
                    case 16:
                        of6 of6Var = new of6();
                        eVar2.presentFragment(of6Var);
                        of6Var.i0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new st(0));
                        break;
                    case 18:
                        of6 of6Var2 = new of6();
                        eVar2.presentFragment(of6Var2);
                        of6Var2.j0(3);
                        of6Var2.i0(1);
                        break;
                    case 19:
                        of6 of6Var3 = new of6();
                        eVar2.presentFragment(of6Var3);
                        of6Var3.j0(3);
                        of6Var3.i0(2);
                        break;
                    case 20:
                        of6 of6Var4 = new of6();
                        eVar2.presentFragment(of6Var4);
                        of6Var4.i0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        of6 of6Var5 = new of6();
                        eVar2.presentFragment(of6Var5);
                        of6Var5.j0(28700);
                        of6Var5.i0(16388);
                        break;
                    case 23:
                        of6 of6Var6 = new of6();
                        eVar2.presentFragment(of6Var6);
                        of6Var6.j0(28700);
                        of6Var6.i0(8200);
                        break;
                    case 24:
                        of6 of6Var7 = new of6();
                        eVar2.presentFragment(of6Var7);
                        of6Var7.j0(28700);
                        of6Var7.i0(4112);
                        break;
                    case 25:
                        of6 of6Var8 = new of6();
                        eVar2.presentFragment(of6Var8);
                        of6Var8.i0(360928);
                        break;
                    case 26:
                        of6 of6Var9 = new of6();
                        eVar2.presentFragment(of6Var9);
                        of6Var9.j0(360928);
                        of6Var9.i0(32);
                        break;
                    case 27:
                        of6 of6Var10 = new of6();
                        eVar2.presentFragment(of6Var10);
                        of6Var10.j0(360928);
                        of6Var10.i0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new st(1));
                        break;
                    default:
                        of6 of6Var11 = new of6();
                        eVar2.presentFragment(of6Var11);
                        of6Var11.j0(360928);
                        of6Var11.i0(128);
                        break;
                }
            }
        });
        final byte b103 = 20;
        i29 i29Var138 = new i29(904, fj6.L0(2131748491), fj6.L0(2131746599), R.drawable.msg2_battery, new Runnable() { // from class: d29
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b103;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        dv8 dv8Var = new dv8(eVar2, 0, false);
                        dv8Var.B0();
                        eVar2.showDialog(dv8Var);
                        break;
                    case 1:
                        dv8 dv8Var2 = new dv8(eVar2, 11, false);
                        dv8Var2.B0();
                        eVar2.showDialog(dv8Var2);
                        break;
                    case 2:
                        dv8 dv8Var3 = new dv8(eVar2, 1, false);
                        dv8Var3.B0();
                        eVar2.showDialog(dv8Var3);
                        break;
                    case 3:
                        dv8 dv8Var4 = new dv8(eVar2, 2, false);
                        dv8Var4.B0();
                        eVar2.showDialog(dv8Var4);
                        break;
                    case 4:
                        dv8 dv8Var5 = new dv8(eVar2, 8, false);
                        dv8Var5.B0();
                        eVar2.showDialog(dv8Var5);
                        break;
                    case 5:
                        dv8 dv8Var6 = new dv8(eVar2, 3, false);
                        dv8Var6.B0();
                        eVar2.showDialog(dv8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        dv8 dv8Var7 = new dv8(eVar2, 4, false);
                        dv8Var7.B0();
                        eVar2.showDialog(dv8Var7);
                        break;
                    case 8:
                        dv8 dv8Var8 = new dv8(eVar2, 5, false);
                        dv8Var8.B0();
                        eVar2.showDialog(dv8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        dv8 dv8Var9 = new dv8(eVar2, 9, false);
                        dv8Var9.B0();
                        eVar2.showDialog(dv8Var9);
                        break;
                    case 11:
                        dv8 dv8Var10 = new dv8(eVar2, 6, false);
                        dv8Var10.B0();
                        eVar2.showDialog(dv8Var10);
                        break;
                    case 12:
                        dv8 dv8Var11 = new dv8(eVar2, 7, false);
                        dv8Var11.B0();
                        eVar2.showDialog(dv8Var11);
                        break;
                    case 13:
                        dv8 dv8Var12 = new dv8(eVar2, 10, false);
                        dv8Var12.B0();
                        eVar2.showDialog(dv8Var12);
                        break;
                    case 14:
                        dv8 dv8Var13 = new dv8(eVar2, 12, false);
                        dv8Var13.B0();
                        eVar2.showDialog(dv8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new of6());
                        break;
                    case 16:
                        of6 of6Var = new of6();
                        eVar2.presentFragment(of6Var);
                        of6Var.i0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new st(0));
                        break;
                    case 18:
                        of6 of6Var2 = new of6();
                        eVar2.presentFragment(of6Var2);
                        of6Var2.j0(3);
                        of6Var2.i0(1);
                        break;
                    case 19:
                        of6 of6Var3 = new of6();
                        eVar2.presentFragment(of6Var3);
                        of6Var3.j0(3);
                        of6Var3.i0(2);
                        break;
                    case 20:
                        of6 of6Var4 = new of6();
                        eVar2.presentFragment(of6Var4);
                        of6Var4.i0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        of6 of6Var5 = new of6();
                        eVar2.presentFragment(of6Var5);
                        of6Var5.j0(28700);
                        of6Var5.i0(16388);
                        break;
                    case 23:
                        of6 of6Var6 = new of6();
                        eVar2.presentFragment(of6Var6);
                        of6Var6.j0(28700);
                        of6Var6.i0(8200);
                        break;
                    case 24:
                        of6 of6Var7 = new of6();
                        eVar2.presentFragment(of6Var7);
                        of6Var7.j0(28700);
                        of6Var7.i0(4112);
                        break;
                    case 25:
                        of6 of6Var8 = new of6();
                        eVar2.presentFragment(of6Var8);
                        of6Var8.i0(360928);
                        break;
                    case 26:
                        of6 of6Var9 = new of6();
                        eVar2.presentFragment(of6Var9);
                        of6Var9.j0(360928);
                        of6Var9.i0(32);
                        break;
                    case 27:
                        of6 of6Var10 = new of6();
                        eVar2.presentFragment(of6Var10);
                        of6Var10.j0(360928);
                        of6Var10.i0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new st(1));
                        break;
                    default:
                        of6 of6Var11 = new of6();
                        eVar2.presentFragment(of6Var11);
                        of6Var11.j0(360928);
                        of6Var11.i0(128);
                        break;
                }
            }
        });
        i29Var138.h = "tg://settings/power-saving/emoji";
        final byte b104 = 22;
        i29 i29Var139 = new i29(905, fj6.L0(2131748498), null, fj6.L0(2131746599), fj6.L0(2131748491), R.drawable.msg2_battery, new Runnable() { // from class: d29
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b104;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        dv8 dv8Var = new dv8(eVar2, 0, false);
                        dv8Var.B0();
                        eVar2.showDialog(dv8Var);
                        break;
                    case 1:
                        dv8 dv8Var2 = new dv8(eVar2, 11, false);
                        dv8Var2.B0();
                        eVar2.showDialog(dv8Var2);
                        break;
                    case 2:
                        dv8 dv8Var3 = new dv8(eVar2, 1, false);
                        dv8Var3.B0();
                        eVar2.showDialog(dv8Var3);
                        break;
                    case 3:
                        dv8 dv8Var4 = new dv8(eVar2, 2, false);
                        dv8Var4.B0();
                        eVar2.showDialog(dv8Var4);
                        break;
                    case 4:
                        dv8 dv8Var5 = new dv8(eVar2, 8, false);
                        dv8Var5.B0();
                        eVar2.showDialog(dv8Var5);
                        break;
                    case 5:
                        dv8 dv8Var6 = new dv8(eVar2, 3, false);
                        dv8Var6.B0();
                        eVar2.showDialog(dv8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        dv8 dv8Var7 = new dv8(eVar2, 4, false);
                        dv8Var7.B0();
                        eVar2.showDialog(dv8Var7);
                        break;
                    case 8:
                        dv8 dv8Var8 = new dv8(eVar2, 5, false);
                        dv8Var8.B0();
                        eVar2.showDialog(dv8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        dv8 dv8Var9 = new dv8(eVar2, 9, false);
                        dv8Var9.B0();
                        eVar2.showDialog(dv8Var9);
                        break;
                    case 11:
                        dv8 dv8Var10 = new dv8(eVar2, 6, false);
                        dv8Var10.B0();
                        eVar2.showDialog(dv8Var10);
                        break;
                    case 12:
                        dv8 dv8Var11 = new dv8(eVar2, 7, false);
                        dv8Var11.B0();
                        eVar2.showDialog(dv8Var11);
                        break;
                    case 13:
                        dv8 dv8Var12 = new dv8(eVar2, 10, false);
                        dv8Var12.B0();
                        eVar2.showDialog(dv8Var12);
                        break;
                    case 14:
                        dv8 dv8Var13 = new dv8(eVar2, 12, false);
                        dv8Var13.B0();
                        eVar2.showDialog(dv8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new of6());
                        break;
                    case 16:
                        of6 of6Var = new of6();
                        eVar2.presentFragment(of6Var);
                        of6Var.i0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new st(0));
                        break;
                    case 18:
                        of6 of6Var2 = new of6();
                        eVar2.presentFragment(of6Var2);
                        of6Var2.j0(3);
                        of6Var2.i0(1);
                        break;
                    case 19:
                        of6 of6Var3 = new of6();
                        eVar2.presentFragment(of6Var3);
                        of6Var3.j0(3);
                        of6Var3.i0(2);
                        break;
                    case 20:
                        of6 of6Var4 = new of6();
                        eVar2.presentFragment(of6Var4);
                        of6Var4.i0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        of6 of6Var5 = new of6();
                        eVar2.presentFragment(of6Var5);
                        of6Var5.j0(28700);
                        of6Var5.i0(16388);
                        break;
                    case 23:
                        of6 of6Var6 = new of6();
                        eVar2.presentFragment(of6Var6);
                        of6Var6.j0(28700);
                        of6Var6.i0(8200);
                        break;
                    case 24:
                        of6 of6Var7 = new of6();
                        eVar2.presentFragment(of6Var7);
                        of6Var7.j0(28700);
                        of6Var7.i0(4112);
                        break;
                    case 25:
                        of6 of6Var8 = new of6();
                        eVar2.presentFragment(of6Var8);
                        of6Var8.i0(360928);
                        break;
                    case 26:
                        of6 of6Var9 = new of6();
                        eVar2.presentFragment(of6Var9);
                        of6Var9.j0(360928);
                        of6Var9.i0(32);
                        break;
                    case 27:
                        of6 of6Var10 = new of6();
                        eVar2.presentFragment(of6Var10);
                        of6Var10.j0(360928);
                        of6Var10.i0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new st(1));
                        break;
                    default:
                        of6 of6Var11 = new of6();
                        eVar2.presentFragment(of6Var11);
                        of6Var11.j0(360928);
                        of6Var11.i0(128);
                        break;
                }
            }
        });
        final byte b105 = 23;
        i29 i29Var140 = new i29(906, fj6.L0(2131748497), null, fj6.L0(2131746599), fj6.L0(2131748491), R.drawable.msg2_battery, new Runnable() { // from class: d29
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b105;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        dv8 dv8Var = new dv8(eVar2, 0, false);
                        dv8Var.B0();
                        eVar2.showDialog(dv8Var);
                        break;
                    case 1:
                        dv8 dv8Var2 = new dv8(eVar2, 11, false);
                        dv8Var2.B0();
                        eVar2.showDialog(dv8Var2);
                        break;
                    case 2:
                        dv8 dv8Var3 = new dv8(eVar2, 1, false);
                        dv8Var3.B0();
                        eVar2.showDialog(dv8Var3);
                        break;
                    case 3:
                        dv8 dv8Var4 = new dv8(eVar2, 2, false);
                        dv8Var4.B0();
                        eVar2.showDialog(dv8Var4);
                        break;
                    case 4:
                        dv8 dv8Var5 = new dv8(eVar2, 8, false);
                        dv8Var5.B0();
                        eVar2.showDialog(dv8Var5);
                        break;
                    case 5:
                        dv8 dv8Var6 = new dv8(eVar2, 3, false);
                        dv8Var6.B0();
                        eVar2.showDialog(dv8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        dv8 dv8Var7 = new dv8(eVar2, 4, false);
                        dv8Var7.B0();
                        eVar2.showDialog(dv8Var7);
                        break;
                    case 8:
                        dv8 dv8Var8 = new dv8(eVar2, 5, false);
                        dv8Var8.B0();
                        eVar2.showDialog(dv8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        dv8 dv8Var9 = new dv8(eVar2, 9, false);
                        dv8Var9.B0();
                        eVar2.showDialog(dv8Var9);
                        break;
                    case 11:
                        dv8 dv8Var10 = new dv8(eVar2, 6, false);
                        dv8Var10.B0();
                        eVar2.showDialog(dv8Var10);
                        break;
                    case 12:
                        dv8 dv8Var11 = new dv8(eVar2, 7, false);
                        dv8Var11.B0();
                        eVar2.showDialog(dv8Var11);
                        break;
                    case 13:
                        dv8 dv8Var12 = new dv8(eVar2, 10, false);
                        dv8Var12.B0();
                        eVar2.showDialog(dv8Var12);
                        break;
                    case 14:
                        dv8 dv8Var13 = new dv8(eVar2, 12, false);
                        dv8Var13.B0();
                        eVar2.showDialog(dv8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new of6());
                        break;
                    case 16:
                        of6 of6Var = new of6();
                        eVar2.presentFragment(of6Var);
                        of6Var.i0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new st(0));
                        break;
                    case 18:
                        of6 of6Var2 = new of6();
                        eVar2.presentFragment(of6Var2);
                        of6Var2.j0(3);
                        of6Var2.i0(1);
                        break;
                    case 19:
                        of6 of6Var3 = new of6();
                        eVar2.presentFragment(of6Var3);
                        of6Var3.j0(3);
                        of6Var3.i0(2);
                        break;
                    case 20:
                        of6 of6Var4 = new of6();
                        eVar2.presentFragment(of6Var4);
                        of6Var4.i0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        of6 of6Var5 = new of6();
                        eVar2.presentFragment(of6Var5);
                        of6Var5.j0(28700);
                        of6Var5.i0(16388);
                        break;
                    case 23:
                        of6 of6Var6 = new of6();
                        eVar2.presentFragment(of6Var6);
                        of6Var6.j0(28700);
                        of6Var6.i0(8200);
                        break;
                    case 24:
                        of6 of6Var7 = new of6();
                        eVar2.presentFragment(of6Var7);
                        of6Var7.j0(28700);
                        of6Var7.i0(4112);
                        break;
                    case 25:
                        of6 of6Var8 = new of6();
                        eVar2.presentFragment(of6Var8);
                        of6Var8.i0(360928);
                        break;
                    case 26:
                        of6 of6Var9 = new of6();
                        eVar2.presentFragment(of6Var9);
                        of6Var9.j0(360928);
                        of6Var9.i0(32);
                        break;
                    case 27:
                        of6 of6Var10 = new of6();
                        eVar2.presentFragment(of6Var10);
                        of6Var10.j0(360928);
                        of6Var10.i0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new st(1));
                        break;
                    default:
                        of6 of6Var11 = new of6();
                        eVar2.presentFragment(of6Var11);
                        of6Var11.j0(360928);
                        of6Var11.i0(128);
                        break;
                }
            }
        });
        final byte b106 = 24;
        i29 i29Var141 = new i29(907, fj6.L0(2131748500), null, fj6.L0(2131746599), fj6.L0(2131748491), R.drawable.msg2_battery, new Runnable() { // from class: d29
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b106;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        dv8 dv8Var = new dv8(eVar2, 0, false);
                        dv8Var.B0();
                        eVar2.showDialog(dv8Var);
                        break;
                    case 1:
                        dv8 dv8Var2 = new dv8(eVar2, 11, false);
                        dv8Var2.B0();
                        eVar2.showDialog(dv8Var2);
                        break;
                    case 2:
                        dv8 dv8Var3 = new dv8(eVar2, 1, false);
                        dv8Var3.B0();
                        eVar2.showDialog(dv8Var3);
                        break;
                    case 3:
                        dv8 dv8Var4 = new dv8(eVar2, 2, false);
                        dv8Var4.B0();
                        eVar2.showDialog(dv8Var4);
                        break;
                    case 4:
                        dv8 dv8Var5 = new dv8(eVar2, 8, false);
                        dv8Var5.B0();
                        eVar2.showDialog(dv8Var5);
                        break;
                    case 5:
                        dv8 dv8Var6 = new dv8(eVar2, 3, false);
                        dv8Var6.B0();
                        eVar2.showDialog(dv8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        dv8 dv8Var7 = new dv8(eVar2, 4, false);
                        dv8Var7.B0();
                        eVar2.showDialog(dv8Var7);
                        break;
                    case 8:
                        dv8 dv8Var8 = new dv8(eVar2, 5, false);
                        dv8Var8.B0();
                        eVar2.showDialog(dv8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        dv8 dv8Var9 = new dv8(eVar2, 9, false);
                        dv8Var9.B0();
                        eVar2.showDialog(dv8Var9);
                        break;
                    case 11:
                        dv8 dv8Var10 = new dv8(eVar2, 6, false);
                        dv8Var10.B0();
                        eVar2.showDialog(dv8Var10);
                        break;
                    case 12:
                        dv8 dv8Var11 = new dv8(eVar2, 7, false);
                        dv8Var11.B0();
                        eVar2.showDialog(dv8Var11);
                        break;
                    case 13:
                        dv8 dv8Var12 = new dv8(eVar2, 10, false);
                        dv8Var12.B0();
                        eVar2.showDialog(dv8Var12);
                        break;
                    case 14:
                        dv8 dv8Var13 = new dv8(eVar2, 12, false);
                        dv8Var13.B0();
                        eVar2.showDialog(dv8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new of6());
                        break;
                    case 16:
                        of6 of6Var = new of6();
                        eVar2.presentFragment(of6Var);
                        of6Var.i0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new st(0));
                        break;
                    case 18:
                        of6 of6Var2 = new of6();
                        eVar2.presentFragment(of6Var2);
                        of6Var2.j0(3);
                        of6Var2.i0(1);
                        break;
                    case 19:
                        of6 of6Var3 = new of6();
                        eVar2.presentFragment(of6Var3);
                        of6Var3.j0(3);
                        of6Var3.i0(2);
                        break;
                    case 20:
                        of6 of6Var4 = new of6();
                        eVar2.presentFragment(of6Var4);
                        of6Var4.i0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        of6 of6Var5 = new of6();
                        eVar2.presentFragment(of6Var5);
                        of6Var5.j0(28700);
                        of6Var5.i0(16388);
                        break;
                    case 23:
                        of6 of6Var6 = new of6();
                        eVar2.presentFragment(of6Var6);
                        of6Var6.j0(28700);
                        of6Var6.i0(8200);
                        break;
                    case 24:
                        of6 of6Var7 = new of6();
                        eVar2.presentFragment(of6Var7);
                        of6Var7.j0(28700);
                        of6Var7.i0(4112);
                        break;
                    case 25:
                        of6 of6Var8 = new of6();
                        eVar2.presentFragment(of6Var8);
                        of6Var8.i0(360928);
                        break;
                    case 26:
                        of6 of6Var9 = new of6();
                        eVar2.presentFragment(of6Var9);
                        of6Var9.j0(360928);
                        of6Var9.i0(32);
                        break;
                    case 27:
                        of6 of6Var10 = new of6();
                        eVar2.presentFragment(of6Var10);
                        of6Var10.j0(360928);
                        of6Var10.i0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new st(1));
                        break;
                    default:
                        of6 of6Var11 = new of6();
                        eVar2.presentFragment(of6Var11);
                        of6Var11.j0(360928);
                        of6Var11.i0(128);
                        break;
                }
            }
        });
        final byte b107 = 25;
        i29 i29Var142 = new i29(908, fj6.L0(2131748492), fj6.L0(2131746599), R.drawable.msg2_battery, new Runnable() { // from class: d29
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b107;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        dv8 dv8Var = new dv8(eVar2, 0, false);
                        dv8Var.B0();
                        eVar2.showDialog(dv8Var);
                        break;
                    case 1:
                        dv8 dv8Var2 = new dv8(eVar2, 11, false);
                        dv8Var2.B0();
                        eVar2.showDialog(dv8Var2);
                        break;
                    case 2:
                        dv8 dv8Var3 = new dv8(eVar2, 1, false);
                        dv8Var3.B0();
                        eVar2.showDialog(dv8Var3);
                        break;
                    case 3:
                        dv8 dv8Var4 = new dv8(eVar2, 2, false);
                        dv8Var4.B0();
                        eVar2.showDialog(dv8Var4);
                        break;
                    case 4:
                        dv8 dv8Var5 = new dv8(eVar2, 8, false);
                        dv8Var5.B0();
                        eVar2.showDialog(dv8Var5);
                        break;
                    case 5:
                        dv8 dv8Var6 = new dv8(eVar2, 3, false);
                        dv8Var6.B0();
                        eVar2.showDialog(dv8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        dv8 dv8Var7 = new dv8(eVar2, 4, false);
                        dv8Var7.B0();
                        eVar2.showDialog(dv8Var7);
                        break;
                    case 8:
                        dv8 dv8Var8 = new dv8(eVar2, 5, false);
                        dv8Var8.B0();
                        eVar2.showDialog(dv8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        dv8 dv8Var9 = new dv8(eVar2, 9, false);
                        dv8Var9.B0();
                        eVar2.showDialog(dv8Var9);
                        break;
                    case 11:
                        dv8 dv8Var10 = new dv8(eVar2, 6, false);
                        dv8Var10.B0();
                        eVar2.showDialog(dv8Var10);
                        break;
                    case 12:
                        dv8 dv8Var11 = new dv8(eVar2, 7, false);
                        dv8Var11.B0();
                        eVar2.showDialog(dv8Var11);
                        break;
                    case 13:
                        dv8 dv8Var12 = new dv8(eVar2, 10, false);
                        dv8Var12.B0();
                        eVar2.showDialog(dv8Var12);
                        break;
                    case 14:
                        dv8 dv8Var13 = new dv8(eVar2, 12, false);
                        dv8Var13.B0();
                        eVar2.showDialog(dv8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new of6());
                        break;
                    case 16:
                        of6 of6Var = new of6();
                        eVar2.presentFragment(of6Var);
                        of6Var.i0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new st(0));
                        break;
                    case 18:
                        of6 of6Var2 = new of6();
                        eVar2.presentFragment(of6Var2);
                        of6Var2.j0(3);
                        of6Var2.i0(1);
                        break;
                    case 19:
                        of6 of6Var3 = new of6();
                        eVar2.presentFragment(of6Var3);
                        of6Var3.j0(3);
                        of6Var3.i0(2);
                        break;
                    case 20:
                        of6 of6Var4 = new of6();
                        eVar2.presentFragment(of6Var4);
                        of6Var4.i0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        of6 of6Var5 = new of6();
                        eVar2.presentFragment(of6Var5);
                        of6Var5.j0(28700);
                        of6Var5.i0(16388);
                        break;
                    case 23:
                        of6 of6Var6 = new of6();
                        eVar2.presentFragment(of6Var6);
                        of6Var6.j0(28700);
                        of6Var6.i0(8200);
                        break;
                    case 24:
                        of6 of6Var7 = new of6();
                        eVar2.presentFragment(of6Var7);
                        of6Var7.j0(28700);
                        of6Var7.i0(4112);
                        break;
                    case 25:
                        of6 of6Var8 = new of6();
                        eVar2.presentFragment(of6Var8);
                        of6Var8.i0(360928);
                        break;
                    case 26:
                        of6 of6Var9 = new of6();
                        eVar2.presentFragment(of6Var9);
                        of6Var9.j0(360928);
                        of6Var9.i0(32);
                        break;
                    case 27:
                        of6 of6Var10 = new of6();
                        eVar2.presentFragment(of6Var10);
                        of6Var10.j0(360928);
                        of6Var10.i0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new st(1));
                        break;
                    default:
                        of6 of6Var11 = new of6();
                        eVar2.presentFragment(of6Var11);
                        of6Var11.j0(360928);
                        of6Var11.i0(128);
                        break;
                }
            }
        });
        i29Var142.h = "tg://settings/power-saving/effects";
        final byte b108 = 26;
        i29 i29Var143 = new i29(909, fj6.L0(2131748495), null, fj6.L0(2131746599), fj6.L0(2131748492), R.drawable.msg2_battery, new Runnable() { // from class: d29
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b108;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        dv8 dv8Var = new dv8(eVar2, 0, false);
                        dv8Var.B0();
                        eVar2.showDialog(dv8Var);
                        break;
                    case 1:
                        dv8 dv8Var2 = new dv8(eVar2, 11, false);
                        dv8Var2.B0();
                        eVar2.showDialog(dv8Var2);
                        break;
                    case 2:
                        dv8 dv8Var3 = new dv8(eVar2, 1, false);
                        dv8Var3.B0();
                        eVar2.showDialog(dv8Var3);
                        break;
                    case 3:
                        dv8 dv8Var4 = new dv8(eVar2, 2, false);
                        dv8Var4.B0();
                        eVar2.showDialog(dv8Var4);
                        break;
                    case 4:
                        dv8 dv8Var5 = new dv8(eVar2, 8, false);
                        dv8Var5.B0();
                        eVar2.showDialog(dv8Var5);
                        break;
                    case 5:
                        dv8 dv8Var6 = new dv8(eVar2, 3, false);
                        dv8Var6.B0();
                        eVar2.showDialog(dv8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        dv8 dv8Var7 = new dv8(eVar2, 4, false);
                        dv8Var7.B0();
                        eVar2.showDialog(dv8Var7);
                        break;
                    case 8:
                        dv8 dv8Var8 = new dv8(eVar2, 5, false);
                        dv8Var8.B0();
                        eVar2.showDialog(dv8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        dv8 dv8Var9 = new dv8(eVar2, 9, false);
                        dv8Var9.B0();
                        eVar2.showDialog(dv8Var9);
                        break;
                    case 11:
                        dv8 dv8Var10 = new dv8(eVar2, 6, false);
                        dv8Var10.B0();
                        eVar2.showDialog(dv8Var10);
                        break;
                    case 12:
                        dv8 dv8Var11 = new dv8(eVar2, 7, false);
                        dv8Var11.B0();
                        eVar2.showDialog(dv8Var11);
                        break;
                    case 13:
                        dv8 dv8Var12 = new dv8(eVar2, 10, false);
                        dv8Var12.B0();
                        eVar2.showDialog(dv8Var12);
                        break;
                    case 14:
                        dv8 dv8Var13 = new dv8(eVar2, 12, false);
                        dv8Var13.B0();
                        eVar2.showDialog(dv8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new of6());
                        break;
                    case 16:
                        of6 of6Var = new of6();
                        eVar2.presentFragment(of6Var);
                        of6Var.i0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new st(0));
                        break;
                    case 18:
                        of6 of6Var2 = new of6();
                        eVar2.presentFragment(of6Var2);
                        of6Var2.j0(3);
                        of6Var2.i0(1);
                        break;
                    case 19:
                        of6 of6Var3 = new of6();
                        eVar2.presentFragment(of6Var3);
                        of6Var3.j0(3);
                        of6Var3.i0(2);
                        break;
                    case 20:
                        of6 of6Var4 = new of6();
                        eVar2.presentFragment(of6Var4);
                        of6Var4.i0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        of6 of6Var5 = new of6();
                        eVar2.presentFragment(of6Var5);
                        of6Var5.j0(28700);
                        of6Var5.i0(16388);
                        break;
                    case 23:
                        of6 of6Var6 = new of6();
                        eVar2.presentFragment(of6Var6);
                        of6Var6.j0(28700);
                        of6Var6.i0(8200);
                        break;
                    case 24:
                        of6 of6Var7 = new of6();
                        eVar2.presentFragment(of6Var7);
                        of6Var7.j0(28700);
                        of6Var7.i0(4112);
                        break;
                    case 25:
                        of6 of6Var8 = new of6();
                        eVar2.presentFragment(of6Var8);
                        of6Var8.i0(360928);
                        break;
                    case 26:
                        of6 of6Var9 = new of6();
                        eVar2.presentFragment(of6Var9);
                        of6Var9.j0(360928);
                        of6Var9.i0(32);
                        break;
                    case 27:
                        of6 of6Var10 = new of6();
                        eVar2.presentFragment(of6Var10);
                        of6Var10.j0(360928);
                        of6Var10.i0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new st(1));
                        break;
                    default:
                        of6 of6Var11 = new of6();
                        eVar2.presentFragment(of6Var11);
                        of6Var11.j0(360928);
                        of6Var11.i0(128);
                        break;
                }
            }
        });
        i29Var143.h = "tg://settings/power-saving/background";
        final byte b109 = 27;
        i29 i29Var144 = new i29(910, fj6.L0(2131748483), null, fj6.L0(2131746599), fj6.L0(2131748492), R.drawable.msg2_battery, new Runnable() { // from class: d29
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b109;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        dv8 dv8Var = new dv8(eVar2, 0, false);
                        dv8Var.B0();
                        eVar2.showDialog(dv8Var);
                        break;
                    case 1:
                        dv8 dv8Var2 = new dv8(eVar2, 11, false);
                        dv8Var2.B0();
                        eVar2.showDialog(dv8Var2);
                        break;
                    case 2:
                        dv8 dv8Var3 = new dv8(eVar2, 1, false);
                        dv8Var3.B0();
                        eVar2.showDialog(dv8Var3);
                        break;
                    case 3:
                        dv8 dv8Var4 = new dv8(eVar2, 2, false);
                        dv8Var4.B0();
                        eVar2.showDialog(dv8Var4);
                        break;
                    case 4:
                        dv8 dv8Var5 = new dv8(eVar2, 8, false);
                        dv8Var5.B0();
                        eVar2.showDialog(dv8Var5);
                        break;
                    case 5:
                        dv8 dv8Var6 = new dv8(eVar2, 3, false);
                        dv8Var6.B0();
                        eVar2.showDialog(dv8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        dv8 dv8Var7 = new dv8(eVar2, 4, false);
                        dv8Var7.B0();
                        eVar2.showDialog(dv8Var7);
                        break;
                    case 8:
                        dv8 dv8Var8 = new dv8(eVar2, 5, false);
                        dv8Var8.B0();
                        eVar2.showDialog(dv8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        dv8 dv8Var9 = new dv8(eVar2, 9, false);
                        dv8Var9.B0();
                        eVar2.showDialog(dv8Var9);
                        break;
                    case 11:
                        dv8 dv8Var10 = new dv8(eVar2, 6, false);
                        dv8Var10.B0();
                        eVar2.showDialog(dv8Var10);
                        break;
                    case 12:
                        dv8 dv8Var11 = new dv8(eVar2, 7, false);
                        dv8Var11.B0();
                        eVar2.showDialog(dv8Var11);
                        break;
                    case 13:
                        dv8 dv8Var12 = new dv8(eVar2, 10, false);
                        dv8Var12.B0();
                        eVar2.showDialog(dv8Var12);
                        break;
                    case 14:
                        dv8 dv8Var13 = new dv8(eVar2, 12, false);
                        dv8Var13.B0();
                        eVar2.showDialog(dv8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new of6());
                        break;
                    case 16:
                        of6 of6Var = new of6();
                        eVar2.presentFragment(of6Var);
                        of6Var.i0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new st(0));
                        break;
                    case 18:
                        of6 of6Var2 = new of6();
                        eVar2.presentFragment(of6Var2);
                        of6Var2.j0(3);
                        of6Var2.i0(1);
                        break;
                    case 19:
                        of6 of6Var3 = new of6();
                        eVar2.presentFragment(of6Var3);
                        of6Var3.j0(3);
                        of6Var3.i0(2);
                        break;
                    case 20:
                        of6 of6Var4 = new of6();
                        eVar2.presentFragment(of6Var4);
                        of6Var4.i0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        of6 of6Var5 = new of6();
                        eVar2.presentFragment(of6Var5);
                        of6Var5.j0(28700);
                        of6Var5.i0(16388);
                        break;
                    case 23:
                        of6 of6Var6 = new of6();
                        eVar2.presentFragment(of6Var6);
                        of6Var6.j0(28700);
                        of6Var6.i0(8200);
                        break;
                    case 24:
                        of6 of6Var7 = new of6();
                        eVar2.presentFragment(of6Var7);
                        of6Var7.j0(28700);
                        of6Var7.i0(4112);
                        break;
                    case 25:
                        of6 of6Var8 = new of6();
                        eVar2.presentFragment(of6Var8);
                        of6Var8.i0(360928);
                        break;
                    case 26:
                        of6 of6Var9 = new of6();
                        eVar2.presentFragment(of6Var9);
                        of6Var9.j0(360928);
                        of6Var9.i0(32);
                        break;
                    case 27:
                        of6 of6Var10 = new of6();
                        eVar2.presentFragment(of6Var10);
                        of6Var10.j0(360928);
                        of6Var10.i0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new st(1));
                        break;
                    default:
                        of6 of6Var11 = new of6();
                        eVar2.presentFragment(of6Var11);
                        of6Var11.j0(360928);
                        of6Var11.i0(128);
                        break;
                }
            }
        });
        final byte b110 = 29;
        i29 i29Var145 = new i29(911, fj6.L0(2131748487), null, fj6.L0(2131746599), fj6.L0(2131748492), R.drawable.msg2_battery, new Runnable() { // from class: d29
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b110;
                e eVar2 = eVar;
                switch (b122) {
                    case 0:
                        dv8 dv8Var = new dv8(eVar2, 0, false);
                        dv8Var.B0();
                        eVar2.showDialog(dv8Var);
                        break;
                    case 1:
                        dv8 dv8Var2 = new dv8(eVar2, 11, false);
                        dv8Var2.B0();
                        eVar2.showDialog(dv8Var2);
                        break;
                    case 2:
                        dv8 dv8Var3 = new dv8(eVar2, 1, false);
                        dv8Var3.B0();
                        eVar2.showDialog(dv8Var3);
                        break;
                    case 3:
                        dv8 dv8Var4 = new dv8(eVar2, 2, false);
                        dv8Var4.B0();
                        eVar2.showDialog(dv8Var4);
                        break;
                    case 4:
                        dv8 dv8Var5 = new dv8(eVar2, 8, false);
                        dv8Var5.B0();
                        eVar2.showDialog(dv8Var5);
                        break;
                    case 5:
                        dv8 dv8Var6 = new dv8(eVar2, 3, false);
                        dv8Var6.B0();
                        eVar2.showDialog(dv8Var6);
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        dv8 dv8Var7 = new dv8(eVar2, 4, false);
                        dv8Var7.B0();
                        eVar2.showDialog(dv8Var7);
                        break;
                    case 8:
                        dv8 dv8Var8 = new dv8(eVar2, 5, false);
                        dv8Var8.B0();
                        eVar2.showDialog(dv8Var8);
                        break;
                    case 9:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 10:
                        dv8 dv8Var9 = new dv8(eVar2, 9, false);
                        dv8Var9.B0();
                        eVar2.showDialog(dv8Var9);
                        break;
                    case 11:
                        dv8 dv8Var10 = new dv8(eVar2, 6, false);
                        dv8Var10.B0();
                        eVar2.showDialog(dv8Var10);
                        break;
                    case 12:
                        dv8 dv8Var11 = new dv8(eVar2, 7, false);
                        dv8Var11.B0();
                        eVar2.showDialog(dv8Var11);
                        break;
                    case 13:
                        dv8 dv8Var12 = new dv8(eVar2, 10, false);
                        dv8Var12.B0();
                        eVar2.showDialog(dv8Var12);
                        break;
                    case 14:
                        dv8 dv8Var13 = new dv8(eVar2, 12, false);
                        dv8Var13.B0();
                        eVar2.showDialog(dv8Var13);
                        break;
                    case 15:
                        eVar2.presentFragment(new of6());
                        break;
                    case 16:
                        of6 of6Var = new of6();
                        eVar2.presentFragment(of6Var);
                        of6Var.i0(3);
                        break;
                    case 17:
                        eVar2.presentFragment(new st(0));
                        break;
                    case 18:
                        of6 of6Var2 = new of6();
                        eVar2.presentFragment(of6Var2);
                        of6Var2.j0(3);
                        of6Var2.i0(1);
                        break;
                    case 19:
                        of6 of6Var3 = new of6();
                        eVar2.presentFragment(of6Var3);
                        of6Var3.j0(3);
                        of6Var3.i0(2);
                        break;
                    case 20:
                        of6 of6Var4 = new of6();
                        eVar2.presentFragment(of6Var4);
                        of6Var4.i0(28700);
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        of6 of6Var5 = new of6();
                        eVar2.presentFragment(of6Var5);
                        of6Var5.j0(28700);
                        of6Var5.i0(16388);
                        break;
                    case 23:
                        of6 of6Var6 = new of6();
                        eVar2.presentFragment(of6Var6);
                        of6Var6.j0(28700);
                        of6Var6.i0(8200);
                        break;
                    case 24:
                        of6 of6Var7 = new of6();
                        eVar2.presentFragment(of6Var7);
                        of6Var7.j0(28700);
                        of6Var7.i0(4112);
                        break;
                    case 25:
                        of6 of6Var8 = new of6();
                        eVar2.presentFragment(of6Var8);
                        of6Var8.i0(360928);
                        break;
                    case 26:
                        of6 of6Var9 = new of6();
                        eVar2.presentFragment(of6Var9);
                        of6Var9.j0(360928);
                        of6Var9.i0(32);
                        break;
                    case 27:
                        of6 of6Var10 = new of6();
                        eVar2.presentFragment(of6Var10);
                        of6Var10.j0(360928);
                        of6Var10.i0(64);
                        break;
                    case 28:
                        eVar2.presentFragment(new st(1));
                        break;
                    default:
                        of6 of6Var11 = new of6();
                        eVar2.presentFragment(of6Var11);
                        of6Var11.j0(360928);
                        of6Var11.i0(128);
                        break;
                }
            }
        });
        if (apa.e()) {
            final byte b111 = 0;
            i29Var22 = new i29(ex7.w5, fj6.L0(2131748494), null, fj6.L0(2131746599), fj6.L0(2131748492), R.drawable.msg2_battery, new Runnable() { // from class: e29
                @Override // java.lang.Runnable
                public final void run() {
                    byte b522 = b111;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b522) {
                        case 0:
                            of6 of6Var = new of6();
                            eVar2.presentFragment(of6Var);
                            of6Var.j0(360928);
                            of6Var.i0(256);
                            break;
                        case 1:
                            of6 of6Var2 = new of6();
                            eVar2.presentFragment(of6Var2);
                            of6Var2.j0(360928);
                            of6Var2.i0(32768);
                            break;
                        case 2:
                            of6 of6Var3 = new of6();
                            eVar2.presentFragment(of6Var3);
                            of6Var3.i0(512);
                            break;
                        case 3:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 4:
                            of6 of6Var4 = new of6();
                            eVar2.presentFragment(of6Var4);
                            of6Var4.i0(1024);
                            break;
                        case 5:
                            of6 of6Var5 = new of6();
                            eVar2.presentFragment(of6Var5);
                            of6Var5.i0(2048);
                            break;
                        case 6:
                            of6 of6Var6 = new of6();
                            eVar2.presentFragment(of6Var6);
                            while (true) {
                                ArrayList arrayList = of6Var6.s;
                                if (i >= arrayList.size()) {
                                    break;
                                } else if (((if6) arrayList.get(i)).f) {
                                    of6Var6.b.k1(new oi(of6Var6, i, (byte) 11));
                                    break;
                                } else {
                                    i++;
                                }
                            }
                        case 7:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            break;
                        case 8:
                            ske skeVar = new ske();
                            skeVar.n = (byte) 4;
                            skeVar.l0();
                            eVar2.presentFragment(skeVar);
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
                            f21.u(eVar2.getParentActivity(), fj6.M0(2131743655, null));
                            break;
                        case 13:
                            f21.u(eVar2.getParentActivity(), fj6.M0(2131746314, null));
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
                            of6 of6Var7 = new of6();
                            eVar2.presentFragment(of6Var7);
                            of6Var7.j0(3);
                            of6Var7.i0(2);
                            break;
                        case 20:
                            eVar2.presentFragment(new v8(3));
                            break;
                        case 21:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            break;
                        case 22:
                            xx8 xx8Var = new xx8();
                            xx8Var.getMessagesController().H0(true);
                            eVar2.presentFragment(xx8Var);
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
            i29Var22 = null;
        }
        final byte b112 = 1;
        i29 i29Var146 = new i29(912, fj6.L0(2131748488), null, fj6.L0(2131746599), fj6.L0(2131748492), R.drawable.msg2_battery, new Runnable() { // from class: e29
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b112;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        of6 of6Var = new of6();
                        eVar2.presentFragment(of6Var);
                        of6Var.j0(360928);
                        of6Var.i0(256);
                        break;
                    case 1:
                        of6 of6Var2 = new of6();
                        eVar2.presentFragment(of6Var2);
                        of6Var2.j0(360928);
                        of6Var2.i0(32768);
                        break;
                    case 2:
                        of6 of6Var3 = new of6();
                        eVar2.presentFragment(of6Var3);
                        of6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        of6 of6Var4 = new of6();
                        eVar2.presentFragment(of6Var4);
                        of6Var4.i0(1024);
                        break;
                    case 5:
                        of6 of6Var5 = new of6();
                        eVar2.presentFragment(of6Var5);
                        of6Var5.i0(2048);
                        break;
                    case 6:
                        of6 of6Var6 = new of6();
                        eVar2.presentFragment(of6Var6);
                        while (true) {
                            ArrayList arrayList = of6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((if6) arrayList.get(i)).f) {
                                of6Var6.b.k1(new oi(of6Var6, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        ske skeVar = new ske();
                        skeVar.n = (byte) 4;
                        skeVar.l0();
                        eVar2.presentFragment(skeVar);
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
                        f21.u(eVar2.getParentActivity(), fj6.M0(2131743655, null));
                        break;
                    case 13:
                        f21.u(eVar2.getParentActivity(), fj6.M0(2131746314, null));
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
                        of6 of6Var7 = new of6();
                        eVar2.presentFragment(of6Var7);
                        of6Var7.j0(3);
                        of6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        xx8 xx8Var = new xx8();
                        xx8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(xx8Var);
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
        i29 i29Var147 = new i29(913, fj6.L0(2131748493), fj6.L0(2131746599), R.drawable.msg2_battery, new Runnable() { // from class: e29
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b113;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        of6 of6Var = new of6();
                        eVar2.presentFragment(of6Var);
                        of6Var.j0(360928);
                        of6Var.i0(256);
                        break;
                    case 1:
                        of6 of6Var2 = new of6();
                        eVar2.presentFragment(of6Var2);
                        of6Var2.j0(360928);
                        of6Var2.i0(32768);
                        break;
                    case 2:
                        of6 of6Var3 = new of6();
                        eVar2.presentFragment(of6Var3);
                        of6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        of6 of6Var4 = new of6();
                        eVar2.presentFragment(of6Var4);
                        of6Var4.i0(1024);
                        break;
                    case 5:
                        of6 of6Var5 = new of6();
                        eVar2.presentFragment(of6Var5);
                        of6Var5.i0(2048);
                        break;
                    case 6:
                        of6 of6Var6 = new of6();
                        eVar2.presentFragment(of6Var6);
                        while (true) {
                            ArrayList arrayList = of6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((if6) arrayList.get(i)).f) {
                                of6Var6.b.k1(new oi(of6Var6, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        ske skeVar = new ske();
                        skeVar.n = (byte) 4;
                        skeVar.l0();
                        eVar2.presentFragment(skeVar);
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
                        f21.u(eVar2.getParentActivity(), fj6.M0(2131743655, null));
                        break;
                    case 13:
                        f21.u(eVar2.getParentActivity(), fj6.M0(2131746314, null));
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
                        of6 of6Var7 = new of6();
                        eVar2.presentFragment(of6Var7);
                        of6Var7.j0(3);
                        of6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        xx8 xx8Var = new xx8();
                        xx8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(xx8Var);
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
        i29Var147.h = "tg://settings/power-saving/call-animations";
        final byte b114 = 4;
        i29 i29Var148 = new i29(ex7.r3, fj6.L0(2131748496), fj6.L0(2131746599), R.drawable.msg2_battery, new Runnable() { // from class: e29
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b114;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        of6 of6Var = new of6();
                        eVar2.presentFragment(of6Var);
                        of6Var.j0(360928);
                        of6Var.i0(256);
                        break;
                    case 1:
                        of6 of6Var2 = new of6();
                        eVar2.presentFragment(of6Var2);
                        of6Var2.j0(360928);
                        of6Var2.i0(32768);
                        break;
                    case 2:
                        of6 of6Var3 = new of6();
                        eVar2.presentFragment(of6Var3);
                        of6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        of6 of6Var4 = new of6();
                        eVar2.presentFragment(of6Var4);
                        of6Var4.i0(1024);
                        break;
                    case 5:
                        of6 of6Var5 = new of6();
                        eVar2.presentFragment(of6Var5);
                        of6Var5.i0(2048);
                        break;
                    case 6:
                        of6 of6Var6 = new of6();
                        eVar2.presentFragment(of6Var6);
                        while (true) {
                            ArrayList arrayList = of6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((if6) arrayList.get(i)).f) {
                                of6Var6.b.k1(new oi(of6Var6, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        ske skeVar = new ske();
                        skeVar.n = (byte) 4;
                        skeVar.l0();
                        eVar2.presentFragment(skeVar);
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
                        f21.u(eVar2.getParentActivity(), fj6.M0(2131743655, null));
                        break;
                    case 13:
                        f21.u(eVar2.getParentActivity(), fj6.M0(2131746314, null));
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
                        of6 of6Var7 = new of6();
                        eVar2.presentFragment(of6Var7);
                        of6Var7.j0(3);
                        of6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        xx8 xx8Var = new xx8();
                        xx8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(xx8Var);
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
        i29Var148.h = "tg://settings/power-saving/videos";
        final byte b115 = 5;
        i29 i29Var149 = new i29(ex7.q3, fj6.L0(2131748499), fj6.L0(2131746599), R.drawable.msg2_battery, new Runnable() { // from class: e29
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b115;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        of6 of6Var = new of6();
                        eVar2.presentFragment(of6Var);
                        of6Var.j0(360928);
                        of6Var.i0(256);
                        break;
                    case 1:
                        of6 of6Var2 = new of6();
                        eVar2.presentFragment(of6Var2);
                        of6Var2.j0(360928);
                        of6Var2.i0(32768);
                        break;
                    case 2:
                        of6 of6Var3 = new of6();
                        eVar2.presentFragment(of6Var3);
                        of6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        of6 of6Var4 = new of6();
                        eVar2.presentFragment(of6Var4);
                        of6Var4.i0(1024);
                        break;
                    case 5:
                        of6 of6Var5 = new of6();
                        eVar2.presentFragment(of6Var5);
                        of6Var5.i0(2048);
                        break;
                    case 6:
                        of6 of6Var6 = new of6();
                        eVar2.presentFragment(of6Var6);
                        while (true) {
                            ArrayList arrayList = of6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((if6) arrayList.get(i)).f) {
                                of6Var6.b.k1(new oi(of6Var6, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        ske skeVar = new ske();
                        skeVar.n = (byte) 4;
                        skeVar.l0();
                        eVar2.presentFragment(skeVar);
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
                        f21.u(eVar2.getParentActivity(), fj6.M0(2131743655, null));
                        break;
                    case 13:
                        f21.u(eVar2.getParentActivity(), fj6.M0(2131746314, null));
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
                        of6 of6Var7 = new of6();
                        eVar2.presentFragment(of6Var7);
                        of6Var7.j0(3);
                        of6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        xx8 xx8Var = new xx8();
                        xx8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(xx8Var);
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
        i29Var149.h = "tg://settings/power-saving/gifs";
        final byte b116 = 6;
        i29 i29Var150 = new i29(914, fj6.L0(2131748482), fj6.L0(2131746599), R.drawable.msg2_battery, new Runnable() { // from class: e29
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b116;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        of6 of6Var = new of6();
                        eVar2.presentFragment(of6Var);
                        of6Var.j0(360928);
                        of6Var.i0(256);
                        break;
                    case 1:
                        of6 of6Var2 = new of6();
                        eVar2.presentFragment(of6Var2);
                        of6Var2.j0(360928);
                        of6Var2.i0(32768);
                        break;
                    case 2:
                        of6 of6Var3 = new of6();
                        eVar2.presentFragment(of6Var3);
                        of6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        of6 of6Var4 = new of6();
                        eVar2.presentFragment(of6Var4);
                        of6Var4.i0(1024);
                        break;
                    case 5:
                        of6 of6Var5 = new of6();
                        eVar2.presentFragment(of6Var5);
                        of6Var5.i0(2048);
                        break;
                    case 6:
                        of6 of6Var6 = new of6();
                        eVar2.presentFragment(of6Var6);
                        while (true) {
                            ArrayList arrayList = of6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((if6) arrayList.get(i)).f) {
                                of6Var6.b.k1(new oi(of6Var6, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        ske skeVar = new ske();
                        skeVar.n = (byte) 4;
                        skeVar.l0();
                        eVar2.presentFragment(skeVar);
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
                        f21.u(eVar2.getParentActivity(), fj6.M0(2131743655, null));
                        break;
                    case 13:
                        f21.u(eVar2.getParentActivity(), fj6.M0(2131746314, null));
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
                        of6 of6Var7 = new of6();
                        eVar2.presentFragment(of6Var7);
                        of6Var7.j0(3);
                        of6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        xx8 xx8Var = new xx8();
                        xx8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(xx8Var);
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
        i29Var150.h = "tg://settings/power-saving/transitions";
        final byte b117 = 7;
        i29 i29Var151 = new i29(400, fj6.L0(2131748696), R.drawable.msg2_language, new Runnable() { // from class: e29
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b117;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        of6 of6Var = new of6();
                        eVar2.presentFragment(of6Var);
                        of6Var.j0(360928);
                        of6Var.i0(256);
                        break;
                    case 1:
                        of6 of6Var2 = new of6();
                        eVar2.presentFragment(of6Var2);
                        of6Var2.j0(360928);
                        of6Var2.i0(32768);
                        break;
                    case 2:
                        of6 of6Var3 = new of6();
                        eVar2.presentFragment(of6Var3);
                        of6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        of6 of6Var4 = new of6();
                        eVar2.presentFragment(of6Var4);
                        of6Var4.i0(1024);
                        break;
                    case 5:
                        of6 of6Var5 = new of6();
                        eVar2.presentFragment(of6Var5);
                        of6Var5.i0(2048);
                        break;
                    case 6:
                        of6 of6Var6 = new of6();
                        eVar2.presentFragment(of6Var6);
                        while (true) {
                            ArrayList arrayList = of6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((if6) arrayList.get(i)).f) {
                                of6Var6.b.k1(new oi(of6Var6, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        ske skeVar = new ske();
                        skeVar.n = (byte) 4;
                        skeVar.l0();
                        eVar2.presentFragment(skeVar);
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
                        f21.u(eVar2.getParentActivity(), fj6.M0(2131743655, null));
                        break;
                    case 13:
                        f21.u(eVar2.getParentActivity(), fj6.M0(2131746314, null));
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
                        of6 of6Var7 = new of6();
                        eVar2.presentFragment(of6Var7);
                        of6Var7.j0(3);
                        of6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        xx8 xx8Var = new xx8();
                        xx8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(xx8Var);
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
        i29Var151.h = "tg://settings/language";
        final byte b118 = 8;
        i29 i29Var152 = new i29(405, fj6.L0(2131744850), fj6.L0(2131748696), R.drawable.msg2_language, new Runnable() { // from class: e29
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b118;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        of6 of6Var = new of6();
                        eVar2.presentFragment(of6Var);
                        of6Var.j0(360928);
                        of6Var.i0(256);
                        break;
                    case 1:
                        of6 of6Var2 = new of6();
                        eVar2.presentFragment(of6Var2);
                        of6Var2.j0(360928);
                        of6Var2.i0(32768);
                        break;
                    case 2:
                        of6 of6Var3 = new of6();
                        eVar2.presentFragment(of6Var3);
                        of6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        of6 of6Var4 = new of6();
                        eVar2.presentFragment(of6Var4);
                        of6Var4.i0(1024);
                        break;
                    case 5:
                        of6 of6Var5 = new of6();
                        eVar2.presentFragment(of6Var5);
                        of6Var5.i0(2048);
                        break;
                    case 6:
                        of6 of6Var6 = new of6();
                        eVar2.presentFragment(of6Var6);
                        while (true) {
                            ArrayList arrayList = of6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((if6) arrayList.get(i)).f) {
                                of6Var6.b.k1(new oi(of6Var6, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        ske skeVar = new ske();
                        skeVar.n = (byte) 4;
                        skeVar.l0();
                        eVar2.presentFragment(skeVar);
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
                        f21.u(eVar2.getParentActivity(), fj6.M0(2131743655, null));
                        break;
                    case 13:
                        f21.u(eVar2.getParentActivity(), fj6.M0(2131746314, null));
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
                        of6 of6Var7 = new of6();
                        eVar2.presentFragment(of6Var7);
                        of6Var7.j0(3);
                        of6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        xx8 xx8Var = new xx8();
                        xx8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(xx8Var);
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
        i29Var152.h = "tg://settings/language/show-button";
        if (mk7.w1(currentAccount).o4.w()) {
            final byte b119 = 10;
            i29 i29Var153 = new i29(406, fj6.L0(2131751281), fj6.L0(2131748696), R.drawable.msg2_language, new Runnable() { // from class: e29
                @Override // java.lang.Runnable
                public final void run() {
                    byte b522 = b119;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b522) {
                        case 0:
                            of6 of6Var = new of6();
                            eVar2.presentFragment(of6Var);
                            of6Var.j0(360928);
                            of6Var.i0(256);
                            break;
                        case 1:
                            of6 of6Var2 = new of6();
                            eVar2.presentFragment(of6Var2);
                            of6Var2.j0(360928);
                            of6Var2.i0(32768);
                            break;
                        case 2:
                            of6 of6Var3 = new of6();
                            eVar2.presentFragment(of6Var3);
                            of6Var3.i0(512);
                            break;
                        case 3:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 4:
                            of6 of6Var4 = new of6();
                            eVar2.presentFragment(of6Var4);
                            of6Var4.i0(1024);
                            break;
                        case 5:
                            of6 of6Var5 = new of6();
                            eVar2.presentFragment(of6Var5);
                            of6Var5.i0(2048);
                            break;
                        case 6:
                            of6 of6Var6 = new of6();
                            eVar2.presentFragment(of6Var6);
                            while (true) {
                                ArrayList arrayList = of6Var6.s;
                                if (i >= arrayList.size()) {
                                    break;
                                } else if (((if6) arrayList.get(i)).f) {
                                    of6Var6.b.k1(new oi(of6Var6, i, (byte) 11));
                                    break;
                                } else {
                                    i++;
                                }
                            }
                        case 7:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            break;
                        case 8:
                            ske skeVar = new ske();
                            skeVar.n = (byte) 4;
                            skeVar.l0();
                            eVar2.presentFragment(skeVar);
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
                            f21.u(eVar2.getParentActivity(), fj6.M0(2131743655, null));
                            break;
                        case 13:
                            f21.u(eVar2.getParentActivity(), fj6.M0(2131746314, null));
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
                            of6 of6Var7 = new of6();
                            eVar2.presentFragment(of6Var7);
                            of6Var7.j0(3);
                            of6Var7.i0(2);
                            break;
                        case 20:
                            eVar2.presentFragment(new v8(3));
                            break;
                        case 21:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            break;
                        case 22:
                            xx8 xx8Var = new xx8();
                            xx8Var.getMessagesController().H0(true);
                            eVar2.presentFragment(xx8Var);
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
            i29Var153.h = "tg://settings/language/do-not-translate";
            i29Var43 = i29Var153;
        }
        final byte b120 = 11;
        i29 i29Var154 = new i29(402, fj6.L0(2131753939), fj6.L0(2131745002), R.drawable.msg2_help, new Runnable() { // from class: e29
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b120;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        of6 of6Var = new of6();
                        eVar2.presentFragment(of6Var);
                        of6Var.j0(360928);
                        of6Var.i0(256);
                        break;
                    case 1:
                        of6 of6Var2 = new of6();
                        eVar2.presentFragment(of6Var2);
                        of6Var2.j0(360928);
                        of6Var2.i0(32768);
                        break;
                    case 2:
                        of6 of6Var3 = new of6();
                        eVar2.presentFragment(of6Var3);
                        of6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        of6 of6Var4 = new of6();
                        eVar2.presentFragment(of6Var4);
                        of6Var4.i0(1024);
                        break;
                    case 5:
                        of6 of6Var5 = new of6();
                        eVar2.presentFragment(of6Var5);
                        of6Var5.i0(2048);
                        break;
                    case 6:
                        of6 of6Var6 = new of6();
                        eVar2.presentFragment(of6Var6);
                        while (true) {
                            ArrayList arrayList = of6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((if6) arrayList.get(i)).f) {
                                of6Var6.b.k1(new oi(of6Var6, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        ske skeVar = new ske();
                        skeVar.n = (byte) 4;
                        skeVar.l0();
                        eVar2.presentFragment(skeVar);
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
                        f21.u(eVar2.getParentActivity(), fj6.M0(2131743655, null));
                        break;
                    case 13:
                        f21.u(eVar2.getParentActivity(), fj6.M0(2131746314, null));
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
                        of6 of6Var7 = new of6();
                        eVar2.presentFragment(of6Var7);
                        of6Var7.j0(3);
                        of6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        xx8 xx8Var = new xx8();
                        xx8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(xx8Var);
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
        i29Var154.h = "tg://settings/ask-question";
        final byte b121 = 12;
        i29 i29Var155 = new i29(403, fj6.L0(2131743657), fj6.L0(2131745002), R.drawable.msg2_help, new Runnable() { // from class: e29
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b121;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        of6 of6Var = new of6();
                        eVar2.presentFragment(of6Var);
                        of6Var.j0(360928);
                        of6Var.i0(256);
                        break;
                    case 1:
                        of6 of6Var2 = new of6();
                        eVar2.presentFragment(of6Var2);
                        of6Var2.j0(360928);
                        of6Var2.i0(32768);
                        break;
                    case 2:
                        of6 of6Var3 = new of6();
                        eVar2.presentFragment(of6Var3);
                        of6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        of6 of6Var4 = new of6();
                        eVar2.presentFragment(of6Var4);
                        of6Var4.i0(1024);
                        break;
                    case 5:
                        of6 of6Var5 = new of6();
                        eVar2.presentFragment(of6Var5);
                        of6Var5.i0(2048);
                        break;
                    case 6:
                        of6 of6Var6 = new of6();
                        eVar2.presentFragment(of6Var6);
                        while (true) {
                            ArrayList arrayList = of6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((if6) arrayList.get(i)).f) {
                                of6Var6.b.k1(new oi(of6Var6, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        ske skeVar = new ske();
                        skeVar.n = (byte) 4;
                        skeVar.l0();
                        eVar2.presentFragment(skeVar);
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
                        f21.u(eVar2.getParentActivity(), fj6.M0(2131743655, null));
                        break;
                    case 13:
                        f21.u(eVar2.getParentActivity(), fj6.M0(2131746314, null));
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
                        of6 of6Var7 = new of6();
                        eVar2.presentFragment(of6Var7);
                        of6Var7.j0(3);
                        of6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        xx8 xx8Var = new xx8();
                        xx8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(xx8Var);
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
        i29Var155.h = "tg://settings/faq";
        final byte b122 = 13;
        i29 i29Var156 = new i29(404, fj6.L0(2131746316), fj6.L0(2131745002), R.drawable.msg2_help, new Runnable() { // from class: e29
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b122;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        of6 of6Var = new of6();
                        eVar2.presentFragment(of6Var);
                        of6Var.j0(360928);
                        of6Var.i0(256);
                        break;
                    case 1:
                        of6 of6Var2 = new of6();
                        eVar2.presentFragment(of6Var2);
                        of6Var2.j0(360928);
                        of6Var2.i0(32768);
                        break;
                    case 2:
                        of6 of6Var3 = new of6();
                        eVar2.presentFragment(of6Var3);
                        of6Var3.i0(512);
                        break;
                    case 3:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 4:
                        of6 of6Var4 = new of6();
                        eVar2.presentFragment(of6Var4);
                        of6Var4.i0(1024);
                        break;
                    case 5:
                        of6 of6Var5 = new of6();
                        eVar2.presentFragment(of6Var5);
                        of6Var5.i0(2048);
                        break;
                    case 6:
                        of6 of6Var6 = new of6();
                        eVar2.presentFragment(of6Var6);
                        while (true) {
                            ArrayList arrayList = of6Var6.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((if6) arrayList.get(i)).f) {
                                of6Var6.b.k1(new oi(of6Var6, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        ske skeVar = new ske();
                        skeVar.n = (byte) 4;
                        skeVar.l0();
                        eVar2.presentFragment(skeVar);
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
                        f21.u(eVar2.getParentActivity(), fj6.M0(2131743655, null));
                        break;
                    case 13:
                        f21.u(eVar2.getParentActivity(), fj6.M0(2131746314, null));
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
                        of6 of6Var7 = new of6();
                        eVar2.presentFragment(of6Var7);
                        of6Var7.j0(3);
                        of6Var7.i0(2);
                        break;
                    case 20:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 21:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 22:
                        xx8 xx8Var = new xx8();
                        xx8Var.getMessagesController().H0(true);
                        eVar2.presentFragment(xx8Var);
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
        i29Var156.h = "tg://settings/privacy-policy";
        return new i29[]{i29Var23, i29Var24, i29Var25, i29Var26, i29Var27, i29Var28, i29Var29, i29Var30, i29Var31, i29Var32, i29Var33, i29Var34, i29Var35, i29Var36, i29Var37, i29Var38, i29Var39, i29Var, i29Var41, i29Var42, i29Var2, i29Var44, i29Var45, i29Var46, i29Var47, i29Var48, i29Var49, i29Var50, i29Var51, i29Var52, i29Var3, i29Var4, i29Var54, i29Var55, i29Var56, i29Var57, i29Var58, i29Var59, i29Var60, i29Var61, i29Var62, i29Var63, i29Var64, i29Var65, i29Var66, i29Var67, i29Var68, i29Var69, i29Var70, i29Var71, i29Var72, i29Var73, i29Var74, i29Var75, i29Var76, i29Var77, i29Var78, i29Var79, i29Var80, i29Var81, i29Var82, i29Var83, i29Var84, i29Var85, i29Var86, i29Var87, i29Var88, i29Var89, i29Var90, i29Var91, i29Var92, i29Var93, i29Var94, i29Var95, i29Var96, i29Var97, i29Var98, i29Var99, i29Var100, i29Var101, i29Var102, i29Var103, i29Var104, i29Var105, i29Var106, i29Var107, i29Var108, i29Var109, i29Var110, i29Var111, i29Var112, i29Var113, i29Var114, i29Var115, i29Var116, i29Var117, i29Var118, i29Var119, i29Var120, i29Var121, i29Var122, i29Var6, i29Var124, i29Var7, i29Var126, i29Var8, i29Var128, i29Var129, i29Var130, i29Var131, i29Var5, i29Var9, i29Var133, i29Var10, i29Var11, i29Var12, i29Var13, i29Var14, i29Var15, i29Var16, i29Var17, i29Var18, i29Var19, i29Var20, i29Var21, i29Var134, i29Var135, i29Var136, i29Var137, i29Var138, i29Var139, i29Var140, i29Var141, i29Var142, i29Var143, i29Var144, i29Var145, i29Var22, i29Var146, i29Var147, i29Var148, i29Var149, i29Var150, i29Var151, i29Var152, i29Var43, i29Var154, i29Var155, i29Var156};
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        return ci9Var.f == 0;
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
            sh4.v(1, arrayList);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Object obj2 = arrayList.get(i);
            if (obj2 instanceof i29) {
                ((i29) obj2).g = i;
            } else if (obj2 instanceof zj7) {
                ((zj7) obj2).d = i;
            }
            linkedHashSet.add(obj2.toString());
        }
        mk7.g1().edit().putStringSet("settingsSearchRecent2", linkedHashSet).commit();
    }

    public final void H() {
        int i = this.f;
        d5d d5dVar = mk7.w1(i).o2;
        this.I = d5dVar;
        if (d5dVar != null) {
            this.d.addAll(mk7.w1(i).n2);
        }
        if (this.I != null || this.J) {
            return;
        }
        this.J = true;
        n3e n3eVar = new n3e();
        n3eVar.url = fj6.M0(2131743655, null);
        n3eVar.hash = 0;
        ConnectionsManager.getInstance(i).sendRequest(n3eVar, new yj5(this, (byte) 20));
    }

    public final void J(String str) {
        this.H = str;
        if (this.y != null) {
            Utilities.g.a(this.y);
            this.y = null;
        }
        if (!TextUtils.isEmpty(str)) {
            js3 js3Var = Utilities.g;
            zw8 zw8Var = new zw8(this, str, (byte) 23);
            this.y = zw8Var;
            js3Var.c(zw8Var, 300L);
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
                ((ProfileActivity) this.e).S.d.setText(fj6.M0(2131745000, null));
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
        f();
    }

    public final void K() {
        String[] strArr;
        i29 i29Var;
        HashMap hashMap = new HashMap();
        int i = 0;
        while (true) {
            i29[] i29VarArr = this.c;
            if (i >= i29VarArr.length) {
                break;
            }
            i29 i29Var2 = i29VarArr[i];
            if (i29Var2 != null) {
                hashMap.put(Integer.valueOf(i29Var2.f), this.c[i]);
            }
            i++;
        }
        Set<String> stringSet = mk7.g1().getStringSet("settingsSearchRecent2", null);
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
                        zj7 zj7Var = new zj7(readString, strArr, serializedData.readString(false));
                        zj7Var.d = readInt32;
                        arrayList.add(zj7Var);
                    } else if (readInt322 == 1 && (i29Var = (i29) hashMap.get(Integer.valueOf(serializedData.readInt32(false)))) != null && G(this.f, i29Var.f)) {
                        i29Var.g = readInt32;
                        arrayList.add(i29Var);
                    }
                } catch (Exception unused) {
                }
            }
        }
        Collections.sort(arrayList, new il7(this, (byte) 16));
    }

    @Override // gh9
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

    @Override // gh9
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

    @Override // gh9
    public final void t(ci9 ci9Var, int i) {
        int i2 = ci9Var.f;
        View view = ci9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                ((kd5) view).setText(fj6.M0(2131745005, null));
                return;
            } else {
                if (i2 == 2) {
                    ((bm5) view).setText(fj6.M0(2131744992, null));
                    return;
                }
                return;
            }
        }
        fma fmaVar = (fma) view;
        if (this.x) {
            int size = this.r.size();
            ArrayList arrayList = this.r;
            if (i >= size) {
                int l = eu2.l(1, i, arrayList);
                fmaVar.a((CharSequence) this.n.get(this.r.size() + l), ((zj7) this.s.get(l)).b, true, l < this.r.size() - 1);
                return;
            } else {
                i29 i29Var = (i29) arrayList.get(i);
                i29 i29Var2 = i > 0 ? (i29) this.r.get(i - 1) : null;
                fmaVar.b((CharSequence) this.n.get(i), i29Var.d, (i29Var2 == null || i29Var2.e != i29Var.e) ? i29Var.e : 0, i < this.r.size() - 1);
                return;
            }
        }
        ArrayList arrayList2 = this.w;
        if (!arrayList2.isEmpty()) {
            i--;
        }
        if (i >= arrayList2.size()) {
            int l2 = eu2.l(1, i, arrayList2);
            zj7 zj7Var = (zj7) this.d.get(l2);
            fmaVar.a(zj7Var.a, zj7Var.b, true, l2 < arrayList2.size() - 1);
            return;
        }
        Object obj = arrayList2.get(i);
        if (obj instanceof i29) {
            i29 i29Var3 = (i29) obj;
            fmaVar.a(i29Var3.a, i29Var3.d, false, i < arrayList2.size() - 1);
        } else if (obj instanceof zj7) {
            zj7 zj7Var2 = (zj7) obj;
            fmaVar.a(zj7Var2.a, zj7Var2.b, true, i < arrayList2.size() - 1);
        }
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        Context context = this.h;
        View bm5Var = i != 0 ? i != 1 ? new bm5(context, 16) : new kd5(context, null) : new fma(context);
        bm5Var.setLayoutParams(new oh9(-1, -2));
        return new mg9(bm5Var);
    }
}
