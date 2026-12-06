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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class gz8 extends be9 {
    public String E;
    public TLRPC.WebPage F;
    public boolean G;
    public fz8[] c;
    public final e e;
    public final int f;
    public final Context h;
    public boolean x;
    public zy8 y;
    public final ArrayList d = new ArrayList();
    public ArrayList n = new ArrayList();
    public ArrayList r = new ArrayList();
    public ArrayList s = new ArrayList();
    public final ArrayList w = new ArrayList();

    public gz8(e eVar, Context context) {
        this.e = eVar;
        this.f = eVar.getCurrentAccount();
        this.h = context;
        this.c = I(eVar);
        K();
    }

    public static boolean F(int i, int i2) {
        if (!qh7.s1(i).N3() || uic.h(i).p()) {
            return i2 == -1 || qh7.s1(i).G0.get(i2, -1) != -1;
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

    public static fz8[] I(final e eVar) {
        fz8 fz8Var;
        fz8 fz8Var2;
        fz8 fz8Var3;
        fz8 fz8Var4;
        fz8 fz8Var5;
        fz8 fz8Var6;
        fz8 fz8Var7;
        fz8 fz8Var8;
        fz8 fz8Var9;
        fz8 fz8Var10;
        fz8 fz8Var11;
        fz8 fz8Var12;
        final byte b;
        fz8 fz8Var13;
        fz8 fz8Var14;
        fz8 fz8Var15;
        fz8 fz8Var16;
        fz8 fz8Var17;
        fz8 fz8Var18;
        final byte b2;
        fz8 fz8Var19;
        fz8 fz8Var20;
        fz8 fz8Var21;
        final int currentAccount = eVar.getCurrentAccount();
        final byte b3 = 28;
        fz8 fz8Var22 = new fz8(500, fg6.L0(2131751222), 0, new yo8(eVar, eVar.getResourceProvider(), b3));
        final byte b4 = 19;
        fz8 fz8Var23 = new fz8(501, fg6.L0(2131752511), 0, new Runnable() { // from class: bz8
            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b4;
                int i = 0;
                e eVar2 = eVar;
                switch (b5) {
                    case 0:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.b0(360928);
                        ed6Var.a0(32768);
                        break;
                    case 1:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.a0(1024);
                        break;
                    case 4:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(2048);
                        break;
                    case 5:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        while (true) {
                            ArrayList arrayList = ed6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((yc6) arrayList.get(i)).f) {
                                ed6Var5.b.j1(new kh(ed6Var5, i, (byte) 11));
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
                        eVar2.showDialog(xj.R(eVar2, null));
                        break;
                    case 11:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131743835, null));
                        break;
                    case 12:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131746458, null));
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
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(3);
                        ed6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        su8 su8Var = new su8();
                        su8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(su8Var);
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
        fz8Var23.h = "tg://settings/edit/change-number";
        final byte b5 = 1;
        fz8 fz8Var24 = new fz8(502, fg6.L0(2131754461), 0, new Runnable() { // from class: dz8
            @Override // java.lang.Runnable
            public final void run() {
                byte b6 = b5;
                int i = 0;
                e eVar2 = eVar;
                switch (b6) {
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
                        eVar2.presentFragment(new d81());
                        return;
                    case 19:
                        eVar2.presentFragment(new d81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new d81());
                        return;
                    case 22:
                        eVar2.presentFragment(new d81());
                        return;
                    case 23:
                        eVar2.presentFragment(new eb3());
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
                    } else if (uic.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new im6(i));
                }
            }
        });
        fz8Var24.h = "tg://settings/edit/add-account";
        final byte b6 = 12;
        fz8 fz8Var25 = new fz8(1, fg6.L0(2131747597), R.drawable.msg_notifications, new Runnable() { // from class: dz8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b6;
                int i = 0;
                e eVar2 = eVar;
                switch (b62) {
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
                        eVar2.presentFragment(new d81());
                        return;
                    case 19:
                        eVar2.presentFragment(new d81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new d81());
                        return;
                    case 22:
                        eVar2.presentFragment(new d81());
                        return;
                    case 23:
                        eVar2.presentFragment(new eb3());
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
                    } else if (uic.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new im6(i));
                }
            }
        });
        fz8Var25.h = "tg://settings/notifications";
        final byte b7 = 24;
        fz8 fz8Var26 = new fz8(2, fg6.L0(2131747553), fg6.L0(2131747597), R.drawable.msg_notifications, new Runnable() { // from class: dz8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b7;
                int i = 0;
                e eVar2 = eVar;
                switch (b62) {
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
                        eVar2.presentFragment(new d81());
                        return;
                    case 19:
                        eVar2.presentFragment(new d81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new d81());
                        return;
                    case 22:
                        eVar2.presentFragment(new d81());
                        return;
                    case 23:
                        eVar2.presentFragment(new eb3());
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
                    } else if (uic.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new im6(i));
                }
            }
        });
        fz8Var26.h = "tg://settings/notifications/private-chats";
        fz8 fz8Var27 = new fz8(3, fg6.L0(2131747582), fg6.L0(2131747597), R.drawable.msg_notifications, new fx1(eVar, (byte) 10));
        fz8Var27.h = "tg://settings/notifications/groups";
        fz8 fz8Var28 = new fz8(4, fg6.L0(2131747596), fg6.L0(2131747597), R.drawable.msg_notifications, new fx1(eVar, (byte) 22));
        fz8Var28.h = "tg://settings/notifications/channels";
        final byte b8 = 4;
        fz8 fz8Var29 = new fz8(5, fg6.L0(2131742873), "callsSectionRow", fg6.L0(2131747597), R.drawable.msg_notifications, new Runnable() { // from class: yy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b9 = b8;
                e eVar2 = eVar;
                switch (b9) {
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
                        to9.o(0, eVar2);
                        break;
                    case 2:
                        to9.o(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 14:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        jwa jwaVar = new jwa();
                        jwaVar.s = (byte) 6;
                        jwaVar.g0();
                        eVar2.presentFragment(jwaVar);
                        break;
                    case 18:
                        jwa jwaVar2 = new jwa();
                        jwaVar2.s = (byte) 2;
                        jwaVar2.g0();
                        eVar2.presentFragment(jwaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        jwa jwaVar3 = new jwa();
                        jwaVar3.s = (byte) 1;
                        jwaVar3.g0();
                        eVar2.presentFragment(jwaVar3);
                        break;
                    case 21:
                        jwa jwaVar4 = new jwa();
                        jwaVar4.s = (byte) 4;
                        jwaVar4.g0();
                        eVar2.presentFragment(jwaVar4);
                        break;
                    case 22:
                        jwa jwaVar5 = new jwa();
                        jwaVar5.s = (byte) 3;
                        jwaVar5.g0();
                        eVar2.presentFragment(jwaVar5);
                        break;
                    case 23:
                        jwa jwaVar6 = new jwa();
                        jwaVar6.s = (byte) 10;
                        jwaVar6.g0();
                        eVar2.presentFragment(jwaVar6);
                        break;
                    case 24:
                        jwa jwaVar7 = new jwa();
                        jwaVar7.s = (byte) 11;
                        jwaVar7.g0();
                        eVar2.presentFragment(jwaVar7);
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
                        tr8 tr8Var = new tr8(eVar2, 0, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        break;
                }
            }
        });
        final byte b9 = 16;
        fz8 fz8Var30 = new fz8(6, fg6.L0(2131753718), "badgeNumberSection", fg6.L0(2131747597), R.drawable.msg_notifications, new Runnable() { // from class: yy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b9;
                e eVar2 = eVar;
                switch (b92) {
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
                        to9.o(0, eVar2);
                        break;
                    case 2:
                        to9.o(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 14:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        jwa jwaVar = new jwa();
                        jwaVar.s = (byte) 6;
                        jwaVar.g0();
                        eVar2.presentFragment(jwaVar);
                        break;
                    case 18:
                        jwa jwaVar2 = new jwa();
                        jwaVar2.s = (byte) 2;
                        jwaVar2.g0();
                        eVar2.presentFragment(jwaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        jwa jwaVar3 = new jwa();
                        jwaVar3.s = (byte) 1;
                        jwaVar3.g0();
                        eVar2.presentFragment(jwaVar3);
                        break;
                    case 21:
                        jwa jwaVar4 = new jwa();
                        jwaVar4.s = (byte) 4;
                        jwaVar4.g0();
                        eVar2.presentFragment(jwaVar4);
                        break;
                    case 22:
                        jwa jwaVar5 = new jwa();
                        jwaVar5.s = (byte) 3;
                        jwaVar5.g0();
                        eVar2.presentFragment(jwaVar5);
                        break;
                    case 23:
                        jwa jwaVar6 = new jwa();
                        jwaVar6.s = (byte) 10;
                        jwaVar6.g0();
                        eVar2.presentFragment(jwaVar6);
                        break;
                    case 24:
                        jwa jwaVar7 = new jwa();
                        jwaVar7.s = (byte) 11;
                        jwaVar7.g0();
                        eVar2.presentFragment(jwaVar7);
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
                        tr8 tr8Var = new tr8(eVar2, 0, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        break;
                }
            }
        });
        fz8 fz8Var31 = new fz8(7, fg6.L0(2131748966), "inappSectionRow", fg6.L0(2131747597), R.drawable.msg_notifications, new Runnable() { // from class: yy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b3;
                e eVar2 = eVar;
                switch (b92) {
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
                        to9.o(0, eVar2);
                        break;
                    case 2:
                        to9.o(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 14:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        jwa jwaVar = new jwa();
                        jwaVar.s = (byte) 6;
                        jwaVar.g0();
                        eVar2.presentFragment(jwaVar);
                        break;
                    case 18:
                        jwa jwaVar2 = new jwa();
                        jwaVar2.s = (byte) 2;
                        jwaVar2.g0();
                        eVar2.presentFragment(jwaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        jwa jwaVar3 = new jwa();
                        jwaVar3.s = (byte) 1;
                        jwaVar3.g0();
                        eVar2.presentFragment(jwaVar3);
                        break;
                    case 21:
                        jwa jwaVar4 = new jwa();
                        jwaVar4.s = (byte) 4;
                        jwaVar4.g0();
                        eVar2.presentFragment(jwaVar4);
                        break;
                    case 22:
                        jwa jwaVar5 = new jwa();
                        jwaVar5.s = (byte) 3;
                        jwaVar5.g0();
                        eVar2.presentFragment(jwaVar5);
                        break;
                    case 23:
                        jwa jwaVar6 = new jwa();
                        jwaVar6.s = (byte) 10;
                        jwaVar6.g0();
                        eVar2.presentFragment(jwaVar6);
                        break;
                    case 24:
                        jwa jwaVar7 = new jwa();
                        jwaVar7.s = (byte) 11;
                        jwaVar7.g0();
                        eVar2.presentFragment(jwaVar7);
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
                        tr8 tr8Var = new tr8(eVar2, 0, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        break;
                }
            }
        });
        fz8 fz8Var32 = new fz8(8, fg6.L0(2131751748), "contactJoinedRow", fg6.L0(2131747597), R.drawable.msg_notifications, new fx1(eVar, (byte) 27));
        fz8Var32.h = "tg://settings/notifications/new-contacts";
        final byte b10 = 8;
        fz8 fz8Var33 = new fz8(9, fg6.L0(2131746903), "pinnedMessageRow", fg6.L0(2131747597), R.drawable.msg_notifications, new Runnable() { // from class: az8
            @Override // java.lang.Runnable
            public final void run() {
                byte b11 = b10;
                e eVar2 = eVar;
                switch (b11) {
                    case 0:
                        tr8 tr8Var = new tr8(eVar2, 11, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        break;
                    case 1:
                        tr8 tr8Var2 = new tr8(eVar2, 1, false);
                        tr8Var2.A0();
                        eVar2.showDialog(tr8Var2);
                        break;
                    case 2:
                        tr8 tr8Var3 = new tr8(eVar2, 2, false);
                        tr8Var3.A0();
                        eVar2.showDialog(tr8Var3);
                        break;
                    case 3:
                        tr8 tr8Var4 = new tr8(eVar2, 8, false);
                        tr8Var4.A0();
                        eVar2.showDialog(tr8Var4);
                        break;
                    case 4:
                        tr8 tr8Var5 = new tr8(eVar2, 3, false);
                        tr8Var5.A0();
                        eVar2.showDialog(tr8Var5);
                        break;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 6:
                        tr8 tr8Var6 = new tr8(eVar2, 4, false);
                        tr8Var6.A0();
                        eVar2.showDialog(tr8Var6);
                        break;
                    case 7:
                        tr8 tr8Var7 = new tr8(eVar2, 5, false);
                        tr8Var7.A0();
                        eVar2.showDialog(tr8Var7);
                        break;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        tr8 tr8Var8 = new tr8(eVar2, 9, false);
                        tr8Var8.A0();
                        eVar2.showDialog(tr8Var8);
                        break;
                    case 10:
                        tr8 tr8Var9 = new tr8(eVar2, 6, false);
                        tr8Var9.A0();
                        eVar2.showDialog(tr8Var9);
                        break;
                    case 11:
                        tr8 tr8Var10 = new tr8(eVar2, 7, false);
                        tr8Var10.A0();
                        eVar2.showDialog(tr8Var10);
                        break;
                    case 12:
                        tr8 tr8Var11 = new tr8(eVar2, 10, false);
                        tr8Var11.A0();
                        eVar2.showDialog(tr8Var11);
                        break;
                    case 13:
                        tr8 tr8Var12 = new tr8(eVar2, 12, false);
                        tr8Var12.A0();
                        eVar2.showDialog(tr8Var12);
                        break;
                    case 14:
                        eVar2.presentFragment(new ed6());
                        break;
                    case 15:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.a0(3);
                        break;
                    case 16:
                        eVar2.presentFragment(new zs(0));
                        break;
                    case 17:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.b0(3);
                        ed6Var2.a0(1);
                        break;
                    case 18:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.b0(3);
                        ed6Var3.a0(2);
                        break;
                    case 19:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(28700);
                        break;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 21:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        ed6Var5.b0(28700);
                        ed6Var5.a0(16388);
                        break;
                    case 22:
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(28700);
                        ed6Var6.a0(8200);
                        break;
                    case 23:
                        ed6 ed6Var7 = new ed6();
                        eVar2.presentFragment(ed6Var7);
                        ed6Var7.b0(28700);
                        ed6Var7.a0(4112);
                        break;
                    case 24:
                        ed6 ed6Var8 = new ed6();
                        eVar2.presentFragment(ed6Var8);
                        ed6Var8.a0(360928);
                        break;
                    case 25:
                        ed6 ed6Var9 = new ed6();
                        eVar2.presentFragment(ed6Var9);
                        ed6Var9.b0(360928);
                        ed6Var9.a0(32);
                        break;
                    case 26:
                        ed6 ed6Var10 = new ed6();
                        eVar2.presentFragment(ed6Var10);
                        ed6Var10.b0(360928);
                        ed6Var10.a0(64);
                        break;
                    case 27:
                        eVar2.presentFragment(new zs(1));
                        break;
                    case 28:
                        ed6 ed6Var11 = new ed6();
                        eVar2.presentFragment(ed6Var11);
                        ed6Var11.b0(360928);
                        ed6Var11.a0(128);
                        break;
                    default:
                        ed6 ed6Var12 = new ed6();
                        eVar2.presentFragment(ed6Var12);
                        ed6Var12.b0(360928);
                        ed6Var12.a0(256);
                        break;
                }
            }
        });
        fz8Var33.h = "tg://settings/notifications/pinned-messages";
        final byte b11 = 20;
        fz8 fz8Var34 = new fz8(10, fg6.L0(2131745784), "resetNotificationsRow", fg6.L0(2131747597), R.drawable.msg_notifications, new Runnable() { // from class: az8
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b11;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        tr8 tr8Var = new tr8(eVar2, 11, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        break;
                    case 1:
                        tr8 tr8Var2 = new tr8(eVar2, 1, false);
                        tr8Var2.A0();
                        eVar2.showDialog(tr8Var2);
                        break;
                    case 2:
                        tr8 tr8Var3 = new tr8(eVar2, 2, false);
                        tr8Var3.A0();
                        eVar2.showDialog(tr8Var3);
                        break;
                    case 3:
                        tr8 tr8Var4 = new tr8(eVar2, 8, false);
                        tr8Var4.A0();
                        eVar2.showDialog(tr8Var4);
                        break;
                    case 4:
                        tr8 tr8Var5 = new tr8(eVar2, 3, false);
                        tr8Var5.A0();
                        eVar2.showDialog(tr8Var5);
                        break;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 6:
                        tr8 tr8Var6 = new tr8(eVar2, 4, false);
                        tr8Var6.A0();
                        eVar2.showDialog(tr8Var6);
                        break;
                    case 7:
                        tr8 tr8Var7 = new tr8(eVar2, 5, false);
                        tr8Var7.A0();
                        eVar2.showDialog(tr8Var7);
                        break;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        tr8 tr8Var8 = new tr8(eVar2, 9, false);
                        tr8Var8.A0();
                        eVar2.showDialog(tr8Var8);
                        break;
                    case 10:
                        tr8 tr8Var9 = new tr8(eVar2, 6, false);
                        tr8Var9.A0();
                        eVar2.showDialog(tr8Var9);
                        break;
                    case 11:
                        tr8 tr8Var10 = new tr8(eVar2, 7, false);
                        tr8Var10.A0();
                        eVar2.showDialog(tr8Var10);
                        break;
                    case 12:
                        tr8 tr8Var11 = new tr8(eVar2, 10, false);
                        tr8Var11.A0();
                        eVar2.showDialog(tr8Var11);
                        break;
                    case 13:
                        tr8 tr8Var12 = new tr8(eVar2, 12, false);
                        tr8Var12.A0();
                        eVar2.showDialog(tr8Var12);
                        break;
                    case 14:
                        eVar2.presentFragment(new ed6());
                        break;
                    case 15:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.a0(3);
                        break;
                    case 16:
                        eVar2.presentFragment(new zs(0));
                        break;
                    case 17:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.b0(3);
                        ed6Var2.a0(1);
                        break;
                    case 18:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.b0(3);
                        ed6Var3.a0(2);
                        break;
                    case 19:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(28700);
                        break;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 21:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        ed6Var5.b0(28700);
                        ed6Var5.a0(16388);
                        break;
                    case 22:
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(28700);
                        ed6Var6.a0(8200);
                        break;
                    case 23:
                        ed6 ed6Var7 = new ed6();
                        eVar2.presentFragment(ed6Var7);
                        ed6Var7.b0(28700);
                        ed6Var7.a0(4112);
                        break;
                    case 24:
                        ed6 ed6Var8 = new ed6();
                        eVar2.presentFragment(ed6Var8);
                        ed6Var8.a0(360928);
                        break;
                    case 25:
                        ed6 ed6Var9 = new ed6();
                        eVar2.presentFragment(ed6Var9);
                        ed6Var9.b0(360928);
                        ed6Var9.a0(32);
                        break;
                    case 26:
                        ed6 ed6Var10 = new ed6();
                        eVar2.presentFragment(ed6Var10);
                        ed6Var10.b0(360928);
                        ed6Var10.a0(64);
                        break;
                    case 27:
                        eVar2.presentFragment(new zs(1));
                        break;
                    case 28:
                        ed6 ed6Var11 = new ed6();
                        eVar2.presentFragment(ed6Var11);
                        ed6Var11.b0(360928);
                        ed6Var11.a0(128);
                        break;
                    default:
                        ed6 ed6Var12 = new ed6();
                        eVar2.presentFragment(ed6Var12);
                        ed6Var12.b0(360928);
                        ed6Var12.a0(256);
                        break;
                }
            }
        });
        fz8Var34.h = "tg://settings/notifications/reset";
        final byte b12 = 2;
        fz8 fz8Var35 = new fz8(11, fg6.L0(2131747551), "notificationsServiceRow", fg6.L0(2131747597), R.drawable.msg_notifications, new Runnable() { // from class: bz8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b12;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.b0(360928);
                        ed6Var.a0(32768);
                        break;
                    case 1:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.a0(1024);
                        break;
                    case 4:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(2048);
                        break;
                    case 5:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        while (true) {
                            ArrayList arrayList = ed6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((yc6) arrayList.get(i)).f) {
                                ed6Var5.b.j1(new kh(ed6Var5, i, (byte) 11));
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
                        eVar2.showDialog(xj.R(eVar2, null));
                        break;
                    case 11:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131743835, null));
                        break;
                    case 12:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131746458, null));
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
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(3);
                        ed6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        su8 su8Var = new su8();
                        su8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(su8Var);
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
        fz8 fz8Var36 = new fz8(12, fg6.L0(2131747550), "notificationsServiceConnectionRow", fg6.L0(2131747597), R.drawable.msg_notifications, new Runnable() { // from class: bz8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b13;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.b0(360928);
                        ed6Var.a0(32768);
                        break;
                    case 1:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.a0(1024);
                        break;
                    case 4:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(2048);
                        break;
                    case 5:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        while (true) {
                            ArrayList arrayList = ed6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((yc6) arrayList.get(i)).f) {
                                ed6Var5.b.j1(new kh(ed6Var5, i, (byte) 11));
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
                        eVar2.showDialog(xj.R(eVar2, null));
                        break;
                    case 11:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131743835, null));
                        break;
                    case 12:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131746458, null));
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
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(3);
                        ed6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        su8 su8Var = new su8();
                        su8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(su8Var);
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
        fz8 fz8Var37 = new fz8(13, fg6.L0(2131745948), "repeatRow", fg6.L0(2131747597), R.drawable.msg_notifications, new Runnable() { // from class: bz8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b14;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.b0(360928);
                        ed6Var.a0(32768);
                        break;
                    case 1:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.a0(1024);
                        break;
                    case 4:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(2048);
                        break;
                    case 5:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        while (true) {
                            ArrayList arrayList = ed6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((yc6) arrayList.get(i)).f) {
                                ed6Var5.b.j1(new kh(ed6Var5, i, (byte) 11));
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
                        eVar2.showDialog(xj.R(eVar2, null));
                        break;
                    case 11:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131743835, null));
                        break;
                    case 12:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131746458, null));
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
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(3);
                        ed6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        su8 su8Var = new su8();
                        su8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(su8Var);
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
        fz8 fz8Var38 = new fz8(100, fg6.L0(2131746448), R.drawable.msg_secret, new Runnable() { // from class: bz8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b15;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.b0(360928);
                        ed6Var.a0(32768);
                        break;
                    case 1:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.a0(1024);
                        break;
                    case 4:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(2048);
                        break;
                    case 5:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        while (true) {
                            ArrayList arrayList = ed6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((yc6) arrayList.get(i)).f) {
                                ed6Var5.b.j1(new kh(ed6Var5, i, (byte) 11));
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
                        eVar2.showDialog(xj.R(eVar2, null));
                        break;
                    case 11:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131743835, null));
                        break;
                    case 12:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131746458, null));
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
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(3);
                        ed6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        su8 su8Var = new su8();
                        su8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(su8Var);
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
        fz8Var38.h = "tg://settings/privacy";
        final byte b16 = 16;
        fz8 fz8Var39 = new fz8(yt7.t1, fg6.L0(2131743535), fg6.L0(2131746448), R.drawable.msg2_secret, new Runnable() { // from class: bz8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b16;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.b0(360928);
                        ed6Var.a0(32768);
                        break;
                    case 1:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.a0(1024);
                        break;
                    case 4:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(2048);
                        break;
                    case 5:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        while (true) {
                            ArrayList arrayList = ed6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((yc6) arrayList.get(i)).f) {
                                ed6Var5.b.j1(new kh(ed6Var5, i, (byte) 11));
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
                        eVar2.showDialog(xj.R(eVar2, null));
                        break;
                    case 11:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131743835, null));
                        break;
                    case 12:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131746458, null));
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
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(3);
                        ed6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        su8 su8Var = new su8();
                        su8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(su8Var);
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
        fz8Var39.h = "tg://settings/privacy/2sv";
        final byte b17 = 0;
        fz8 fz8Var40 = new fz8(yt7.H1, fg6.L0(2131753835), fg6.L0(2131746448), R.drawable.msg2_secret, new Runnable() { // from class: cz8
            @Override // java.lang.Runnable
            public final void run() {
                byte b18 = b17;
                e eVar2 = eVar;
                int i = currentAccount;
                switch (b18) {
                    case 0:
                        if (uic.h(i).q0 >= 0) {
                            eVar2.presentFragment(new z70());
                            break;
                        }
                        break;
                    default:
                        if (!uic.h(i).p()) {
                            h41 b0 = h41.b0(eVar2);
                            b0.getClass();
                            g31 g31Var = new g31(b0.X(), null);
                            byte b19 = 0;
                            g31Var.h(R.raw.voip_muted, new String[0]);
                            String M0 = fg6.M0(2131746432, null);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                            int indexOf = M0.indexOf(42);
                            int lastIndexOf = M0.lastIndexOf(42);
                            if (indexOf >= 0) {
                                spannableStringBuilder.replace(indexOf, lastIndexOf + 1, (CharSequence) M0.substring(indexOf + 1, lastIndexOf));
                                spannableStringBuilder.setSpan(new e41(b0, b19), indexOf, lastIndexOf - 1, 33);
                            }
                            g31Var.b.setText(spannableStringBuilder);
                            g31Var.b.setSingleLine(false);
                            g31Var.b.setMaxLines(2);
                            b0.b(g31Var, 2750).j();
                            break;
                        } else {
                            eVar2.presentFragment(new PrivacyControlActivity(8, true));
                            break;
                        }
                }
            }
        });
        fz8Var40.h = "tg://settings/privacy/auto-delete";
        final byte b18 = 17;
        fz8 fz8Var41 = new fz8(yt7.s1, fg6.L0(2131747332), fg6.L0(2131746448), R.drawable.msg2_secret, new Runnable() { // from class: bz8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b18;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.b0(360928);
                        ed6Var.a0(32768);
                        break;
                    case 1:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.a0(1024);
                        break;
                    case 4:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(2048);
                        break;
                    case 5:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        while (true) {
                            ArrayList arrayList = ed6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((yc6) arrayList.get(i)).f) {
                                ed6Var5.b.j1(new kh(ed6Var5, i, (byte) 11));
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
                        eVar2.showDialog(xj.R(eVar2, null));
                        break;
                    case 11:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131743835, null));
                        break;
                    case 12:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131746458, null));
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
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(3);
                        ed6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        su8 su8Var = new su8();
                        su8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(su8Var);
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
        fz8Var41.h = "tg://settings/privacy/passcode";
        fz8 fz8Var42 = null;
        if (fma.h1) {
            fz8Var = fz8Var39;
            final byte b19 = 20;
            fz8Var2 = new fz8(yt7.I1, fg6.L0(2131751160), "emailLoginRow", fg6.L0(2131746448), R.drawable.msg2_secret, new Runnable() { // from class: bz8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b52 = b19;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b52) {
                        case 0:
                            ed6 ed6Var = new ed6();
                            eVar2.presentFragment(ed6Var);
                            ed6Var.b0(360928);
                            ed6Var.a0(32768);
                            break;
                        case 1:
                            ed6 ed6Var2 = new ed6();
                            eVar2.presentFragment(ed6Var2);
                            ed6Var2.a0(512);
                            break;
                        case 2:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 3:
                            ed6 ed6Var3 = new ed6();
                            eVar2.presentFragment(ed6Var3);
                            ed6Var3.a0(1024);
                            break;
                        case 4:
                            ed6 ed6Var4 = new ed6();
                            eVar2.presentFragment(ed6Var4);
                            ed6Var4.a0(2048);
                            break;
                        case 5:
                            ed6 ed6Var5 = new ed6();
                            eVar2.presentFragment(ed6Var5);
                            while (true) {
                                ArrayList arrayList = ed6Var5.s;
                                if (i >= arrayList.size()) {
                                    break;
                                } else if (((yc6) arrayList.get(i)).f) {
                                    ed6Var5.b.j1(new kh(ed6Var5, i, (byte) 11));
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
                            eVar2.showDialog(xj.R(eVar2, null));
                            break;
                        case 11:
                            q11.u(eVar2.getParentActivity(), fg6.M0(2131743835, null));
                            break;
                        case 12:
                            q11.u(eVar2.getParentActivity(), fg6.M0(2131746458, null));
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
                            ed6 ed6Var6 = new ed6();
                            eVar2.presentFragment(ed6Var6);
                            ed6Var6.b0(3);
                            ed6Var6.a0(2);
                            break;
                        case 19:
                            eVar2.presentFragment(new w8(3));
                            break;
                        case 20:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            break;
                        case 21:
                            su8 su8Var = new su8();
                            su8Var.getMessagesController().F0(true);
                            eVar2.presentFragment(su8Var);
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
            fz8Var2.h = "tg://settings/privacy/login-email";
        } else {
            fz8Var = fz8Var39;
            fz8Var2 = null;
        }
        final byte b20 = 21;
        fz8 fz8Var43 = new fz8(101, fg6.L0(2131753666), fg6.L0(2131746448), R.drawable.msg_secret, new Runnable() { // from class: bz8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b20;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.b0(360928);
                        ed6Var.a0(32768);
                        break;
                    case 1:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.a0(1024);
                        break;
                    case 4:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(2048);
                        break;
                    case 5:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        while (true) {
                            ArrayList arrayList = ed6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((yc6) arrayList.get(i)).f) {
                                ed6Var5.b.j1(new kh(ed6Var5, i, (byte) 11));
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
                        eVar2.showDialog(xj.R(eVar2, null));
                        break;
                    case 11:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131743835, null));
                        break;
                    case 12:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131746458, null));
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
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(3);
                        ed6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        su8 su8Var = new su8();
                        su8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(su8Var);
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
        fz8Var43.h = "tg://settings/privacy/blocked";
        final byte b21 = 22;
        fz8 fz8Var44 = new fz8(yt7.u1, fg6.L0(2131745224), R.drawable.msg2_secret, new Runnable() { // from class: bz8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b21;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.b0(360928);
                        ed6Var.a0(32768);
                        break;
                    case 1:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.a0(1024);
                        break;
                    case 4:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(2048);
                        break;
                    case 5:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        while (true) {
                            ArrayList arrayList = ed6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((yc6) arrayList.get(i)).f) {
                                ed6Var5.b.j1(new kh(ed6Var5, i, (byte) 11));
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
                        eVar2.showDialog(xj.R(eVar2, null));
                        break;
                    case 11:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131743835, null));
                        break;
                    case 12:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131746458, null));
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
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(3);
                        ed6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        su8 su8Var = new su8();
                        su8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(su8Var);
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
        fz8Var44.h = "tg://settings/devices";
        final byte b22 = 23;
        fz8 fz8Var45 = new fz8(yt7.p1, fg6.L0(2131746467), fg6.L0(2131746448), R.drawable.msg_secret, new Runnable() { // from class: bz8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b22;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.b0(360928);
                        ed6Var.a0(32768);
                        break;
                    case 1:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.a0(1024);
                        break;
                    case 4:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(2048);
                        break;
                    case 5:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        while (true) {
                            ArrayList arrayList = ed6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((yc6) arrayList.get(i)).f) {
                                ed6Var5.b.j1(new kh(ed6Var5, i, (byte) 11));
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
                        eVar2.showDialog(xj.R(eVar2, null));
                        break;
                    case 11:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131743835, null));
                        break;
                    case 12:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131746458, null));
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
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(3);
                        ed6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        su8 su8Var = new su8();
                        su8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(su8Var);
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
        fz8Var45.h = "tg://settings/privacy/phone-number/";
        final byte b23 = 24;
        fz8 fz8Var46 = new fz8(yt7.m1, fg6.L0(2131746492), fg6.L0(2131746448), R.drawable.msg_secret, new Runnable() { // from class: bz8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b23;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.b0(360928);
                        ed6Var.a0(32768);
                        break;
                    case 1:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.a0(1024);
                        break;
                    case 4:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(2048);
                        break;
                    case 5:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        while (true) {
                            ArrayList arrayList = ed6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((yc6) arrayList.get(i)).f) {
                                ed6Var5.b.j1(new kh(ed6Var5, i, (byte) 11));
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
                        eVar2.showDialog(xj.R(eVar2, null));
                        break;
                    case 11:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131743835, null));
                        break;
                    case 12:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131746458, null));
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
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(3);
                        ed6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        su8 su8Var = new su8();
                        su8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(su8Var);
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
        fz8Var46.h = "tg://settings/privacy/last-seen";
        final byte b24 = 25;
        fz8 fz8Var47 = new fz8(yt7.n1, fg6.L0(2131746454), fg6.L0(2131746448), R.drawable.msg_secret, new Runnable() { // from class: bz8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b24;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.b0(360928);
                        ed6Var.a0(32768);
                        break;
                    case 1:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.a0(1024);
                        break;
                    case 4:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(2048);
                        break;
                    case 5:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        while (true) {
                            ArrayList arrayList = ed6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((yc6) arrayList.get(i)).f) {
                                ed6Var5.b.j1(new kh(ed6Var5, i, (byte) 11));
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
                        eVar2.showDialog(xj.R(eVar2, null));
                        break;
                    case 11:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131743835, null));
                        break;
                    case 12:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131746458, null));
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
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(3);
                        ed6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        su8 su8Var = new su8();
                        su8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(su8Var);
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
        fz8Var47.h = "tg://settings/privacy/profile-photos";
        final byte b25 = 26;
        fz8 fz8Var48 = new fz8(yt7.o1, fg6.L0(2131746514), fg6.L0(2131746448), R.drawable.msg_secret, new Runnable() { // from class: bz8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b25;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.b0(360928);
                        ed6Var.a0(32768);
                        break;
                    case 1:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.a0(1024);
                        break;
                    case 4:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(2048);
                        break;
                    case 5:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        while (true) {
                            ArrayList arrayList = ed6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((yc6) arrayList.get(i)).f) {
                                ed6Var5.b.j1(new kh(ed6Var5, i, (byte) 11));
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
                        eVar2.showDialog(xj.R(eVar2, null));
                        break;
                    case 11:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131743835, null));
                        break;
                    case 12:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131746458, null));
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
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(3);
                        ed6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        su8 su8Var = new su8();
                        su8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(su8Var);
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
        fz8Var48.h = "tg://settings/privacy/forwards";
        final byte b26 = 27;
        fz8 fz8Var49 = new fz8(yt7.G1, fg6.L0(2131746477), fg6.L0(2131746448), R.drawable.msg_secret, new Runnable() { // from class: bz8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b26;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.b0(360928);
                        ed6Var.a0(32768);
                        break;
                    case 1:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.a0(1024);
                        break;
                    case 4:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(2048);
                        break;
                    case 5:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        while (true) {
                            ArrayList arrayList = ed6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((yc6) arrayList.get(i)).f) {
                                ed6Var5.b.j1(new kh(ed6Var5, i, (byte) 11));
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
                        eVar2.showDialog(xj.R(eVar2, null));
                        break;
                    case 11:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131743835, null));
                        break;
                    case 12:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131746458, null));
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
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(3);
                        ed6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        su8 su8Var = new su8();
                        su8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(su8Var);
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
        fz8Var49.h = "tg://settings/privacy/calls/p2p";
        final byte b27 = 28;
        fz8 fz8Var50 = new fz8(yt7.q1, fg6.L0(2131752570), fg6.L0(2131746448), R.drawable.msg_secret, new Runnable() { // from class: bz8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b27;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.b0(360928);
                        ed6Var.a0(32768);
                        break;
                    case 1:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.a0(1024);
                        break;
                    case 4:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(2048);
                        break;
                    case 5:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        while (true) {
                            ArrayList arrayList = ed6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((yc6) arrayList.get(i)).f) {
                                ed6Var5.b.j1(new kh(ed6Var5, i, (byte) 11));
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
                        eVar2.showDialog(xj.R(eVar2, null));
                        break;
                    case 11:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131743835, null));
                        break;
                    case 12:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131746458, null));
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
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(3);
                        ed6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        su8 su8Var = new su8();
                        su8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(su8Var);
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
        fz8Var50.h = "tg://settings/privacy/calls";
        final byte b28 = 0;
        fz8 fz8Var51 = new fz8(yt7.r1, fg6.L0(2131746494), fg6.L0(2131746448), R.drawable.msg_secret, new Runnable() { // from class: dz8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b28;
                int i = 0;
                e eVar2 = eVar;
                switch (b62) {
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
                        eVar2.presentFragment(new d81());
                        return;
                    case 19:
                        eVar2.presentFragment(new d81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new d81());
                        return;
                    case 22:
                        eVar2.presentFragment(new d81());
                        return;
                    case 23:
                        eVar2.presentFragment(new eb3());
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
                    } else if (uic.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new im6(i));
                }
            }
        });
        fz8Var51.h = "tg://settings/privacy/invites";
        final byte b29 = 1;
        fz8 fz8Var52 = new fz8(123, fg6.L0(2131746435), fg6.L0(2131746448), R.drawable.msg_secret, new Runnable() { // from class: cz8
            @Override // java.lang.Runnable
            public final void run() {
                byte b182 = b29;
                e eVar2 = eVar;
                int i = currentAccount;
                switch (b182) {
                    case 0:
                        if (uic.h(i).q0 >= 0) {
                            eVar2.presentFragment(new z70());
                            break;
                        }
                        break;
                    default:
                        if (!uic.h(i).p()) {
                            h41 b0 = h41.b0(eVar2);
                            b0.getClass();
                            g31 g31Var = new g31(b0.X(), null);
                            byte b192 = 0;
                            g31Var.h(R.raw.voip_muted, new String[0]);
                            String M0 = fg6.M0(2131746432, null);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                            int indexOf = M0.indexOf(42);
                            int lastIndexOf = M0.lastIndexOf(42);
                            if (indexOf >= 0) {
                                spannableStringBuilder.replace(indexOf, lastIndexOf + 1, (CharSequence) M0.substring(indexOf + 1, lastIndexOf));
                                spannableStringBuilder.setSpan(new e41(b0, b192), indexOf, lastIndexOf - 1, 33);
                            }
                            g31Var.b.setText(spannableStringBuilder);
                            g31Var.b.setSingleLine(false);
                            g31Var.b.setMaxLines(2);
                            b0.b(g31Var, 2750).j();
                            break;
                        } else {
                            eVar2.presentFragment(new PrivacyControlActivity(8, true));
                            break;
                        }
                }
            }
        });
        fz8Var52.h = "tg://settings/privacy/voice";
        if (qh7.s1(currentAccount).n4.W0.f()) {
            fz8Var3 = fz8Var52;
            final byte b30 = 2;
            fz8Var4 = new fz8(yt7.F1, fg6.L0(2131754156), "newChatsRow", fg6.L0(2131746448), R.drawable.msg2_secret, new Runnable() { // from class: dz8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b62 = b30;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b62) {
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
                            eVar2.presentFragment(new d81());
                            return;
                        case 19:
                            eVar2.presentFragment(new d81());
                            return;
                        case 20:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            return;
                        case 21:
                            eVar2.presentFragment(new d81());
                            return;
                        case 22:
                            eVar2.presentFragment(new d81());
                            return;
                        case 23:
                            eVar2.presentFragment(new eb3());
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
                        } else if (uic.h(i).o()) {
                            i++;
                        }
                    }
                    if (i >= 0) {
                        eVar2.presentFragment(new im6(i));
                    }
                }
            });
            fz8Var4.h = "tg://settings/privacy/archive-and-mute";
        } else {
            fz8Var3 = fz8Var52;
            fz8Var4 = null;
        }
        final byte b31 = 3;
        fz8 fz8Var53 = new fz8(yt7.w1, fg6.L0(2131751554), "deleteAccountRow", fg6.L0(2131746448), R.drawable.msg2_secret, new Runnable() { // from class: dz8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b31;
                int i = 0;
                e eVar2 = eVar;
                switch (b62) {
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
                        eVar2.presentFragment(new d81());
                        return;
                    case 19:
                        eVar2.presentFragment(new d81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new d81());
                        return;
                    case 22:
                        eVar2.presentFragment(new d81());
                        return;
                    case 23:
                        eVar2.presentFragment(new eb3());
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
                    } else if (uic.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new im6(i));
                }
            }
        });
        fz8Var53.h = "tg://settings/privacy/self-destruct";
        final byte b32 = 4;
        fz8 fz8Var54 = new fz8(yt7.x1, fg6.L0(2131746474), "paymentsClearRow", fg6.L0(2131746448), R.drawable.msg2_secret, new Runnable() { // from class: dz8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b32;
                int i = 0;
                e eVar2 = eVar;
                switch (b62) {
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
                        eVar2.presentFragment(new d81());
                        return;
                    case 19:
                        eVar2.presentFragment(new d81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new d81());
                        return;
                    case 22:
                        eVar2.presentFragment(new d81());
                        return;
                    case 23:
                        eVar2.presentFragment(new eb3());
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
                    } else if (uic.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new im6(i));
                }
            }
        });
        fz8Var54.h = "tg://settings/privacy/data-settings/clear-payment-info";
        final byte b33 = 5;
        fz8 fz8Var55 = new fz8(yt7.y1, fg6.L0(2131742411), fg6.L0(2131746448), R.drawable.msg2_secret, new Runnable() { // from class: dz8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b33;
                int i = 0;
                e eVar2 = eVar;
                switch (b62) {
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
                        eVar2.presentFragment(new d81());
                        return;
                    case 19:
                        eVar2.presentFragment(new d81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new d81());
                        return;
                    case 22:
                        eVar2.presentFragment(new d81());
                        return;
                    case 23:
                        eVar2.presentFragment(new eb3());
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
                    } else if (uic.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new im6(i));
                }
            }
        });
        fz8Var55.h = "tg://settings/privacy/active-websites";
        final byte b34 = 6;
        fz8 fz8Var56 = new fz8(yt7.z1, fg6.L0(2131743891), "contactsDeleteRow", fg6.L0(2131746448), R.drawable.msg2_secret, new Runnable() { // from class: dz8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b34;
                int i = 0;
                e eVar2 = eVar;
                switch (b62) {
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
                        eVar2.presentFragment(new d81());
                        return;
                    case 19:
                        eVar2.presentFragment(new d81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new d81());
                        return;
                    case 22:
                        eVar2.presentFragment(new d81());
                        return;
                    case 23:
                        eVar2.presentFragment(new eb3());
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
                    } else if (uic.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new im6(i));
                }
            }
        });
        fz8Var56.h = "tg://settings/privacy/data-settings/delete-synced";
        final byte b35 = 7;
        fz8 fz8Var57 = new fz8(yt7.A1, fg6.L0(2131743893), "contactsSyncRow", fg6.L0(2131746448), R.drawable.msg2_secret, new Runnable() { // from class: dz8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b35;
                int i = 0;
                e eVar2 = eVar;
                switch (b62) {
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
                        eVar2.presentFragment(new d81());
                        return;
                    case 19:
                        eVar2.presentFragment(new d81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new d81());
                        return;
                    case 22:
                        eVar2.presentFragment(new d81());
                        return;
                    case 23:
                        eVar2.presentFragment(new eb3());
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
                    } else if (uic.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new im6(i));
                }
            }
        });
        fz8Var57.h = "tg://settings/privacy/data-settings/sync-contacts";
        final byte b36 = 8;
        fz8 fz8Var58 = new fz8(yt7.B1, fg6.L0(2131744007), "contactsSuggestRow", fg6.L0(2131746448), R.drawable.msg2_secret, new Runnable() { // from class: dz8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b36;
                int i = 0;
                e eVar2 = eVar;
                switch (b62) {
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
                        eVar2.presentFragment(new d81());
                        return;
                    case 19:
                        eVar2.presentFragment(new d81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new d81());
                        return;
                    case 22:
                        eVar2.presentFragment(new d81());
                        return;
                    case 23:
                        eVar2.presentFragment(new eb3());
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
                    } else if (uic.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new im6(i));
                }
            }
        });
        fz8Var58.h = "tg://settings/privacy/data-settings/suggest-contacts";
        final byte b37 = 10;
        fz8 fz8Var59 = new fz8(yt7.C1, fg6.L0(2131748433), "secretMapRow", fg6.L0(2131746448), R.drawable.msg2_secret, new Runnable() { // from class: dz8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b37;
                int i = 0;
                e eVar2 = eVar;
                switch (b62) {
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
                        eVar2.presentFragment(new d81());
                        return;
                    case 19:
                        eVar2.presentFragment(new d81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new d81());
                        return;
                    case 22:
                        eVar2.presentFragment(new d81());
                        return;
                    case 23:
                        eVar2.presentFragment(new eb3());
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
                    } else if (uic.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new im6(i));
                }
            }
        });
        fz8Var59.h = "tg://settings/privacy/data-settings/map-provider";
        final byte b38 = 11;
        fz8 fz8Var60 = new fz8(yt7.D1, fg6.L0(2131745357), "secretWebpageRow", fg6.L0(2131746448), R.drawable.msg2_secret, new Runnable() { // from class: dz8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b38;
                int i = 0;
                e eVar2 = eVar;
                switch (b62) {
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
                        eVar2.presentFragment(new d81());
                        return;
                    case 19:
                        eVar2.presentFragment(new d81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new d81());
                        return;
                    case 22:
                        eVar2.presentFragment(new d81());
                        return;
                    case 23:
                        eVar2.presentFragment(new eb3());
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
                    } else if (uic.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new im6(i));
                }
            }
        });
        fz8Var60.h = "tg://settings/privacy/data-settings/link-previews";
        final byte b39 = 13;
        fz8 fz8Var61 = new fz8(yt7.E1, fg6.L0(2131751413), R.drawable.msg2_devices, new Runnable() { // from class: dz8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b39;
                int i = 0;
                e eVar2 = eVar;
                switch (b62) {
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
                        eVar2.presentFragment(new d81());
                        return;
                    case 19:
                        eVar2.presentFragment(new d81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new d81());
                        return;
                    case 22:
                        eVar2.presentFragment(new d81());
                        return;
                    case 23:
                        eVar2.presentFragment(new eb3());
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
                    } else if (uic.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new im6(i));
                }
            }
        });
        fz8Var61.h = "tg://settings/devices";
        final byte b40 = 14;
        fz8 fz8Var62 = new fz8(yt7.F1, fg6.L0(2131743803), "terminateAllSessionsRow", fg6.L0(2131751413), R.drawable.msg2_devices, new Runnable() { // from class: dz8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b40;
                int i = 0;
                e eVar2 = eVar;
                switch (b62) {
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
                        eVar2.presentFragment(new d81());
                        return;
                    case 19:
                        eVar2.presentFragment(new d81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new d81());
                        return;
                    case 22:
                        eVar2.presentFragment(new d81());
                        return;
                    case 23:
                        eVar2.presentFragment(new eb3());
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
                    } else if (uic.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new im6(i));
                }
            }
        });
        fz8Var62.h = "tg://settings/devices/terminate-sessions";
        final byte b41 = 15;
        fz8 fz8Var63 = new fz8(yt7.G1, fg6.L0(2131748661), fg6.L0(2131751413), R.drawable.msg2_devices, new Runnable() { // from class: dz8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b41;
                int i = 0;
                e eVar2 = eVar;
                switch (b62) {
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
                        eVar2.presentFragment(new d81());
                        return;
                    case 19:
                        eVar2.presentFragment(new d81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new d81());
                        return;
                    case 22:
                        eVar2.presentFragment(new d81());
                        return;
                    case 23:
                        eVar2.presentFragment(new eb3());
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
                    } else if (uic.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new im6(i));
                }
            }
        });
        fz8Var63.h = "tg://settings/devices/link-desktop";
        final byte b42 = 16;
        fz8 fz8Var64 = new fz8(yt7.d3, fg6.L0(2131751635), R.drawable.msg2_data, new Runnable() { // from class: dz8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b42;
                int i = 0;
                e eVar2 = eVar;
                switch (b62) {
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
                        eVar2.presentFragment(new d81());
                        return;
                    case 19:
                        eVar2.presentFragment(new d81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new d81());
                        return;
                    case 22:
                        eVar2.presentFragment(new d81());
                        return;
                    case 23:
                        eVar2.presentFragment(new eb3());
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
                    } else if (uic.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new im6(i));
                }
            }
        });
        fz8Var64.h = "tg://settings/privacy/data-settings";
        final byte b43 = 17;
        fz8 fz8Var65 = new fz8(yt7.e3, fg6.L0(2131751634), "usageSectionRow", fg6.L0(2131751635), R.drawable.msg2_data, new Runnable() { // from class: dz8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b43;
                int i = 0;
                e eVar2 = eVar;
                switch (b62) {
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
                        eVar2.presentFragment(new d81());
                        return;
                    case 19:
                        eVar2.presentFragment(new d81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new d81());
                        return;
                    case 22:
                        eVar2.presentFragment(new d81());
                        return;
                    case 23:
                        eVar2.presentFragment(new eb3());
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
                    } else if (uic.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new im6(i));
                }
            }
        });
        final byte b44 = 18;
        fz8 fz8Var66 = new fz8(yt7.f3, fg6.L0(2131744415), fg6.L0(2131751635), R.drawable.msg2_data, new Runnable() { // from class: dz8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b44;
                int i = 0;
                e eVar2 = eVar;
                switch (b62) {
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
                        eVar2.presentFragment(new d81());
                        return;
                    case 19:
                        eVar2.presentFragment(new d81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new d81());
                        return;
                    case 22:
                        eVar2.presentFragment(new d81());
                        return;
                    case 23:
                        eVar2.presentFragment(new eb3());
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
                    } else if (uic.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new im6(i));
                }
            }
        });
        fz8Var66.h = "tg://settings/data/storage";
        final byte b45 = 19;
        fz8 fz8Var67 = new fz8(203, fg6.L0(2131748807), "keepMediaRow", fg6.L0(2131751635), fg6.L0(2131744415), R.drawable.msg2_data, new Runnable() { // from class: dz8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b45;
                int i = 0;
                e eVar2 = eVar;
                switch (b62) {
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
                        eVar2.presentFragment(new d81());
                        return;
                    case 19:
                        eVar2.presentFragment(new d81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new d81());
                        return;
                    case 22:
                        eVar2.presentFragment(new d81());
                        return;
                    case 23:
                        eVar2.presentFragment(new eb3());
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
                    } else if (uic.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new im6(i));
                }
            }
        });
        final byte b46 = 21;
        fz8 fz8Var68 = new fz8(yt7.h3, fg6.L0(2131752033), "cacheRow", fg6.L0(2131751635), fg6.L0(2131744415), R.drawable.msg2_data, new Runnable() { // from class: dz8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b46;
                int i = 0;
                e eVar2 = eVar;
                switch (b62) {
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
                        eVar2.presentFragment(new d81());
                        return;
                    case 19:
                        eVar2.presentFragment(new d81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new d81());
                        return;
                    case 22:
                        eVar2.presentFragment(new d81());
                        return;
                    case 23:
                        eVar2.presentFragment(new eb3());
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
                    } else if (uic.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new im6(i));
                }
            }
        });
        final byte b47 = 22;
        fz8 fz8Var69 = new fz8(yt7.i3, fg6.L0(2131748518), "databaseRow", fg6.L0(2131751635), fg6.L0(2131744415), R.drawable.msg2_data, new Runnable() { // from class: dz8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b47;
                int i = 0;
                e eVar2 = eVar;
                switch (b62) {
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
                        eVar2.presentFragment(new d81());
                        return;
                    case 19:
                        eVar2.presentFragment(new d81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new d81());
                        return;
                    case 22:
                        eVar2.presentFragment(new d81());
                        return;
                    case 23:
                        eVar2.presentFragment(new eb3());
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
                    } else if (uic.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new im6(i));
                }
            }
        });
        final byte b48 = 23;
        fz8 fz8Var70 = new fz8(yt7.j3, fg6.L0(2131748042), fg6.L0(2131751635), R.drawable.msg2_data, new Runnable() { // from class: dz8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b48;
                int i = 0;
                e eVar2 = eVar;
                switch (b62) {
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
                        eVar2.presentFragment(new d81());
                        return;
                    case 19:
                        eVar2.presentFragment(new d81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new d81());
                        return;
                    case 22:
                        eVar2.presentFragment(new d81());
                        return;
                    case 23:
                        eVar2.presentFragment(new eb3());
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
                    } else if (uic.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new im6(i));
                }
            }
        });
        fz8Var70.h = "tg://settings/data/usage";
        final byte b49 = 25;
        fz8 fz8Var71 = new fz8(yt7.k3, fg6.L0(2131753752), "mediaDownloadSectionRow", fg6.L0(2131751635), R.drawable.msg2_data, new Runnable() { // from class: dz8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b49;
                int i = 0;
                e eVar2 = eVar;
                switch (b62) {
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
                        eVar2.presentFragment(new d81());
                        return;
                    case 19:
                        eVar2.presentFragment(new d81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new d81());
                        return;
                    case 22:
                        eVar2.presentFragment(new d81());
                        return;
                    case 23:
                        eVar2.presentFragment(new eb3());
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
                    } else if (uic.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new im6(i));
                }
            }
        });
        final byte b50 = 26;
        fz8 fz8Var72 = new fz8(yt7.l3, fg6.L0(2131742384), fg6.L0(2131751635), R.drawable.msg2_data, new Runnable() { // from class: dz8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b50;
                int i = 0;
                e eVar2 = eVar;
                switch (b62) {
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
                        eVar2.presentFragment(new d81());
                        return;
                    case 19:
                        eVar2.presentFragment(new d81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new d81());
                        return;
                    case 22:
                        eVar2.presentFragment(new d81());
                        return;
                    case 23:
                        eVar2.presentFragment(new eb3());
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
                    } else if (uic.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new im6(i));
                }
            }
        });
        final byte b51 = 27;
        fz8 fz8Var73 = new fz8(yt7.m3, fg6.L0(2131742386), fg6.L0(2131751635), R.drawable.msg2_data, new Runnable() { // from class: dz8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b51;
                int i = 0;
                e eVar2 = eVar;
                switch (b62) {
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
                        eVar2.presentFragment(new d81());
                        return;
                    case 19:
                        eVar2.presentFragment(new d81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new d81());
                        return;
                    case 22:
                        eVar2.presentFragment(new d81());
                        return;
                    case 23:
                        eVar2.presentFragment(new eb3());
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
                    } else if (uic.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new im6(i));
                }
            }
        });
        final byte b52 = 28;
        fz8 fz8Var74 = new fz8(yt7.n3, fg6.L0(2131742385), fg6.L0(2131751635), R.drawable.msg2_data, new Runnable() { // from class: dz8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b52;
                int i = 0;
                e eVar2 = eVar;
                switch (b62) {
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
                        eVar2.presentFragment(new d81());
                        return;
                    case 19:
                        eVar2.presentFragment(new d81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new d81());
                        return;
                    case 22:
                        eVar2.presentFragment(new d81());
                        return;
                    case 23:
                        eVar2.presentFragment(new eb3());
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
                    } else if (uic.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new im6(i));
                }
            }
        });
        final byte b53 = 29;
        fz8 fz8Var75 = new fz8(yt7.o3, fg6.L0(2131745783), "resetDownloadRow", fg6.L0(2131751635), R.drawable.msg2_data, new Runnable() { // from class: dz8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b53;
                int i = 0;
                e eVar2 = eVar;
                switch (b62) {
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
                        eVar2.presentFragment(new d81());
                        return;
                    case 19:
                        eVar2.presentFragment(new d81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new d81());
                        return;
                    case 22:
                        eVar2.presentFragment(new d81());
                        return;
                    case 23:
                        eVar2.presentFragment(new eb3());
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
                    } else if (uic.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new im6(i));
                }
            }
        });
        fz8Var75.h = "tg://settings/data/auto-download/reset";
        fz8 fz8Var76 = new fz8(yt7.r3, fg6.L0(2131744033), "streamSectionRow", fg6.L0(2131751635), R.drawable.msg2_data, new ez8(eVar, (byte) 0));
        fz8 fz8Var77 = new fz8(yt7.s3, fg6.L0(2131751102), "enableStreamRow", fg6.L0(2131751635), R.drawable.msg2_data, new fx1(eVar, (byte) 6));
        fz8 fz8Var78 = new fz8(yt7.t3, fg6.L0(2131752570), "callsSectionRow", fg6.L0(2131751635), R.drawable.msg2_data, new fx1(eVar, (byte) 7));
        fz8 fz8Var79 = new fz8(yt7.u3, fg6.L0(2131742823), "useLessDataForCallsRow", fg6.L0(2131751635), R.drawable.msg2_data, new fx1(eVar, (byte) 8));
        fz8Var79.h = "tg://settings/data/use-less-data";
        fz8 fz8Var80 = new fz8(yt7.v3, fg6.L0(2131742852), "quickRepliesRow", fg6.L0(2131751635), R.drawable.msg2_data, new fx1(eVar, (byte) 9));
        fz8 fz8Var81 = new fz8(yt7.w3, fg6.L0(2131746276), fg6.L0(2131751635), R.drawable.msg2_data, new fx1(eVar, (byte) 11));
        fz8Var81.h = "tg://settings/data/proxy";
        fz8 fz8Var82 = new fz8(yt7.v1, fg6.L0(2131746518), "clearDraftsRow", fg6.L0(2131751635), R.drawable.msg2_data, new fx1(eVar, (byte) 12));
        fz8Var82.h = "tg://settings/privacy/data-settings/delete-cloud-drafts";
        fz8 fz8Var83 = new fz8(yt7.y3, fg6.L0(2131745602), "saveToGallerySectionRow", fg6.L0(2131751635), R.drawable.msg2_data, new fx1(eVar, (byte) 13));
        fz8 fz8Var84 = new fz8(yt7.z3, fg6.L0(2131745592), "saveToGalleryPeerRow", fg6.L0(2131751635), fg6.L0(2131745602), R.drawable.msg2_data, new fx1(eVar, (byte) 14));
        fz8Var84.h = "tg://settings/data/save-to-photos/chats";
        fz8 fz8Var85 = new fz8(yt7.A3, fg6.L0(2131745599), "saveToGalleryGroupsRow", fg6.L0(2131751635), fg6.L0(2131745602), R.drawable.msg2_data, new fx1(eVar, (byte) 15));
        fz8Var85.h = "tg://settings/data/save-to-photos/groups";
        fz8 fz8Var86 = new fz8(yt7.B3, fg6.L0(2131745601), "saveToGalleryChannelsRow", fg6.L0(2131751635), fg6.L0(2131745602), R.drawable.msg2_data, new fx1(eVar, (byte) 17));
        fz8Var86.h = "tg://settings/data/save-to-photos/channels";
        fz8 fz8Var87 = new fz8(yt7.W4, fg6.L0(2131752168), R.drawable.msg2_discussion, new fx1(eVar, (byte) 18));
        fz8Var87.h = "tg://settings/appearance/themes";
        fz8 fz8Var88 = new fz8(yt7.X4, fg6.L0(2131743786), "textSizeHeaderRow", fg6.L0(2131752168), R.drawable.msg2_discussion, new fx1(eVar, (byte) 19));
        fz8Var88.h = "tg://settings/appearance/text-size";
        fz8 fz8Var89 = new fz8(yt7.Y4, fg6.L0(2131752524), fg6.L0(2131752168), R.drawable.msg2_discussion, new fx1(eVar, (byte) 20));
        fz8Var89.h = "tg://settings/appearance/wallpapers";
        fz8 fz8Var90 = new fz8(yt7.Z4, fg6.L0(2131745211), null, fg6.L0(2131752168), fg6.L0(2131752202), R.drawable.msg2_discussion, new fx1(eVar, (byte) 21));
        fz8 fz8Var91 = new fz8(yt7.a5, fg6.L0(2131745780), "resetRow", fg6.L0(2131752168), fg6.L0(2131752202), R.drawable.msg2_discussion, new fx1(eVar, (byte) 23));
        fz8 fz8Var92 = new fz8(yt7.c5, fg6.L0(2131751969), "themeHeaderRow", fg6.L0(2131752168), R.drawable.msg2_discussion, new fx1(eVar, (byte) 24));
        fz8 fz8Var93 = new fz8(yt7.p5, fg6.L0(2131752852), null, fg6.L0(2131752168), R.drawable.msg2_discussion, new fx1(eVar, (byte) 25));
        fz8 fz8Var94 = new fz8(yt7.q5, fg6.L0(2131751670), "createNewThemeRow", fg6.L0(2131752168), fg6.L0(2131752852), R.drawable.msg2_discussion, new fx1(eVar, (byte) 26));
        fz8Var94.h = "tg://settings/appearance/themes/create";
        fz8 fz8Var95 = new fz8(yt7.r5, fg6.L0(2131752814), "bubbleRadiusHeaderRow", fg6.L0(2131752168), R.drawable.msg2_discussion, new fx1(eVar, (byte) 28));
        fz8Var95.h = "tg://settings/appearance/message-corners";
        fz8 fz8Var96 = new fz8(yt7.s5, fg6.L0(2131752183), "chatListHeaderRow", fg6.L0(2131752168), R.drawable.msg2_discussion, new fx1(eVar, (byte) 29));
        final byte b54 = 0;
        fz8 fz8Var97 = new fz8(yt7.t5, fg6.L0(2131752180), "swipeGestureHeaderRow", fg6.L0(2131752168), R.drawable.msg2_discussion, new Runnable() { // from class: yy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b54;
                e eVar2 = eVar;
                switch (b92) {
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
                        to9.o(0, eVar2);
                        break;
                    case 2:
                        to9.o(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 14:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        jwa jwaVar = new jwa();
                        jwaVar.s = (byte) 6;
                        jwaVar.g0();
                        eVar2.presentFragment(jwaVar);
                        break;
                    case 18:
                        jwa jwaVar2 = new jwa();
                        jwaVar2.s = (byte) 2;
                        jwaVar2.g0();
                        eVar2.presentFragment(jwaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        jwa jwaVar3 = new jwa();
                        jwaVar3.s = (byte) 1;
                        jwaVar3.g0();
                        eVar2.presentFragment(jwaVar3);
                        break;
                    case 21:
                        jwa jwaVar4 = new jwa();
                        jwaVar4.s = (byte) 4;
                        jwaVar4.g0();
                        eVar2.presentFragment(jwaVar4);
                        break;
                    case 22:
                        jwa jwaVar5 = new jwa();
                        jwaVar5.s = (byte) 3;
                        jwaVar5.g0();
                        eVar2.presentFragment(jwaVar5);
                        break;
                    case 23:
                        jwa jwaVar6 = new jwa();
                        jwaVar6.s = (byte) 10;
                        jwaVar6.g0();
                        eVar2.presentFragment(jwaVar6);
                        break;
                    case 24:
                        jwa jwaVar7 = new jwa();
                        jwaVar7.s = (byte) 11;
                        jwaVar7.g0();
                        eVar2.presentFragment(jwaVar7);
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
                        tr8 tr8Var = new tr8(eVar2, 0, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        break;
                }
            }
        });
        final byte b55 = 1;
        fz8 fz8Var98 = new fz8(yt7.u5, fg6.L0(2131754225), "appIconHeaderRow", fg6.L0(2131752168), R.drawable.msg2_discussion, new Runnable() { // from class: yy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b55;
                e eVar2 = eVar;
                switch (b92) {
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
                        to9.o(0, eVar2);
                        break;
                    case 2:
                        to9.o(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 14:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        jwa jwaVar = new jwa();
                        jwaVar.s = (byte) 6;
                        jwaVar.g0();
                        eVar2.presentFragment(jwaVar);
                        break;
                    case 18:
                        jwa jwaVar2 = new jwa();
                        jwaVar2.s = (byte) 2;
                        jwaVar2.g0();
                        eVar2.presentFragment(jwaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        jwa jwaVar3 = new jwa();
                        jwaVar3.s = (byte) 1;
                        jwaVar3.g0();
                        eVar2.presentFragment(jwaVar3);
                        break;
                    case 21:
                        jwa jwaVar4 = new jwa();
                        jwaVar4.s = (byte) 4;
                        jwaVar4.g0();
                        eVar2.presentFragment(jwaVar4);
                        break;
                    case 22:
                        jwa jwaVar5 = new jwa();
                        jwaVar5.s = (byte) 3;
                        jwaVar5.g0();
                        eVar2.presentFragment(jwaVar5);
                        break;
                    case 23:
                        jwa jwaVar6 = new jwa();
                        jwaVar6.s = (byte) 10;
                        jwaVar6.g0();
                        eVar2.presentFragment(jwaVar6);
                        break;
                    case 24:
                        jwa jwaVar7 = new jwa();
                        jwaVar7.s = (byte) 11;
                        jwaVar7.g0();
                        eVar2.presentFragment(jwaVar7);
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
                        tr8 tr8Var = new tr8(eVar2, 0, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        break;
                }
            }
        });
        fz8Var98.h = "tg://settings/appearance/app-icon";
        final byte b56 = 2;
        fz8 fz8Var99 = new fz8(yt7.b5, fg6.L0(2131753769), fg6.L0(2131752168), R.drawable.msg2_discussion, new Runnable() { // from class: yy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b56;
                e eVar2 = eVar;
                switch (b92) {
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
                        to9.o(0, eVar2);
                        break;
                    case 2:
                        to9.o(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 14:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        jwa jwaVar = new jwa();
                        jwaVar.s = (byte) 6;
                        jwaVar.g0();
                        eVar2.presentFragment(jwaVar);
                        break;
                    case 18:
                        jwa jwaVar2 = new jwa();
                        jwaVar2.s = (byte) 2;
                        jwaVar2.g0();
                        eVar2.presentFragment(jwaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        jwa jwaVar3 = new jwa();
                        jwaVar3.s = (byte) 1;
                        jwaVar3.g0();
                        eVar2.presentFragment(jwaVar3);
                        break;
                    case 21:
                        jwa jwaVar4 = new jwa();
                        jwaVar4.s = (byte) 4;
                        jwaVar4.g0();
                        eVar2.presentFragment(jwaVar4);
                        break;
                    case 22:
                        jwa jwaVar5 = new jwa();
                        jwaVar5.s = (byte) 3;
                        jwaVar5.g0();
                        eVar2.presentFragment(jwaVar5);
                        break;
                    case 23:
                        jwa jwaVar6 = new jwa();
                        jwaVar6.s = (byte) 10;
                        jwaVar6.g0();
                        eVar2.presentFragment(jwaVar6);
                        break;
                    case 24:
                        jwa jwaVar7 = new jwa();
                        jwaVar7.s = (byte) 11;
                        jwaVar7.g0();
                        eVar2.presentFragment(jwaVar7);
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
                        tr8 tr8Var = new tr8(eVar2, 0, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        break;
                }
            }
        });
        final byte b57 = 3;
        fz8 fz8Var100 = new fz8(yt7.y5, fg6.L0(2131747928), "nextMediaTapRow", fg6.L0(2131752168), R.drawable.msg2_discussion, new Runnable() { // from class: yy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b57;
                e eVar2 = eVar;
                switch (b92) {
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
                        to9.o(0, eVar2);
                        break;
                    case 2:
                        to9.o(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 14:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        jwa jwaVar = new jwa();
                        jwaVar.s = (byte) 6;
                        jwaVar.g0();
                        eVar2.presentFragment(jwaVar);
                        break;
                    case 18:
                        jwa jwaVar2 = new jwa();
                        jwaVar2.s = (byte) 2;
                        jwaVar2.g0();
                        eVar2.presentFragment(jwaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        jwa jwaVar3 = new jwa();
                        jwaVar3.s = (byte) 1;
                        jwaVar3.g0();
                        eVar2.presentFragment(jwaVar3);
                        break;
                    case 21:
                        jwa jwaVar4 = new jwa();
                        jwaVar4.s = (byte) 4;
                        jwaVar4.g0();
                        eVar2.presentFragment(jwaVar4);
                        break;
                    case 22:
                        jwa jwaVar5 = new jwa();
                        jwaVar5.s = (byte) 3;
                        jwaVar5.g0();
                        eVar2.presentFragment(jwaVar5);
                        break;
                    case 23:
                        jwa jwaVar6 = new jwa();
                        jwaVar6.s = (byte) 10;
                        jwaVar6.g0();
                        eVar2.presentFragment(jwaVar6);
                        break;
                    case 24:
                        jwa jwaVar7 = new jwa();
                        jwaVar7.s = (byte) 11;
                        jwaVar7.g0();
                        eVar2.presentFragment(jwaVar7);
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
                        tr8 tr8Var = new tr8(eVar2, 0, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        break;
                }
            }
        });
        fz8Var100.h = "tg://settings/appearance/tap-for-next-media";
        final byte b58 = 5;
        fz8 fz8Var101 = new fz8(yt7.x5, fg6.L0(2131746102), "raiseToListenRow", fg6.L0(2131752168), R.drawable.msg2_discussion, new Runnable() { // from class: yy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b58;
                e eVar2 = eVar;
                switch (b92) {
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
                        to9.o(0, eVar2);
                        break;
                    case 2:
                        to9.o(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 14:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        jwa jwaVar = new jwa();
                        jwaVar.s = (byte) 6;
                        jwaVar.g0();
                        eVar2.presentFragment(jwaVar);
                        break;
                    case 18:
                        jwa jwaVar2 = new jwa();
                        jwaVar2.s = (byte) 2;
                        jwaVar2.g0();
                        eVar2.presentFragment(jwaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        jwa jwaVar3 = new jwa();
                        jwaVar3.s = (byte) 1;
                        jwaVar3.g0();
                        eVar2.presentFragment(jwaVar3);
                        break;
                    case 21:
                        jwa jwaVar4 = new jwa();
                        jwaVar4.s = (byte) 4;
                        jwaVar4.g0();
                        eVar2.presentFragment(jwaVar4);
                        break;
                    case 22:
                        jwa jwaVar5 = new jwa();
                        jwaVar5.s = (byte) 3;
                        jwaVar5.g0();
                        eVar2.presentFragment(jwaVar5);
                        break;
                    case 23:
                        jwa jwaVar6 = new jwa();
                        jwaVar6.s = (byte) 10;
                        jwaVar6.g0();
                        eVar2.presentFragment(jwaVar6);
                        break;
                    case 24:
                        jwa jwaVar7 = new jwa();
                        jwaVar7.s = (byte) 11;
                        jwaVar7.g0();
                        eVar2.presentFragment(jwaVar7);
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
                        tr8 tr8Var = new tr8(eVar2, 0, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        break;
                }
            }
        });
        fz8Var101.h = "tg://settings/data/raise-to-listen";
        final byte b59 = 6;
        fz8 fz8Var102 = new fz8(yt7.g5, fg6.L0(2131746100), "raiseToSpeakRow", fg6.L0(2131752168), R.drawable.msg2_discussion, new Runnable() { // from class: yy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b59;
                e eVar2 = eVar;
                switch (b92) {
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
                        to9.o(0, eVar2);
                        break;
                    case 2:
                        to9.o(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 14:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        jwa jwaVar = new jwa();
                        jwaVar.s = (byte) 6;
                        jwaVar.g0();
                        eVar2.presentFragment(jwaVar);
                        break;
                    case 18:
                        jwa jwaVar2 = new jwa();
                        jwaVar2.s = (byte) 2;
                        jwaVar2.g0();
                        eVar2.presentFragment(jwaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        jwa jwaVar3 = new jwa();
                        jwaVar3.s = (byte) 1;
                        jwaVar3.g0();
                        eVar2.presentFragment(jwaVar3);
                        break;
                    case 21:
                        jwa jwaVar4 = new jwa();
                        jwaVar4.s = (byte) 4;
                        jwaVar4.g0();
                        eVar2.presentFragment(jwaVar4);
                        break;
                    case 22:
                        jwa jwaVar5 = new jwa();
                        jwaVar5.s = (byte) 3;
                        jwaVar5.g0();
                        eVar2.presentFragment(jwaVar5);
                        break;
                    case 23:
                        jwa jwaVar6 = new jwa();
                        jwaVar6.s = (byte) 10;
                        jwaVar6.g0();
                        eVar2.presentFragment(jwaVar6);
                        break;
                    case 24:
                        jwa jwaVar7 = new jwa();
                        jwaVar7.s = (byte) 11;
                        jwaVar7.g0();
                        eVar2.presentFragment(jwaVar7);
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
                        tr8 tr8Var = new tr8(eVar2, 0, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        break;
                }
            }
        });
        fz8Var102.h = "tg://settings/data/raise-to-speak";
        final byte b60 = 7;
        fz8 fz8Var103 = new fz8(yt7.w5, fg6.L0(2131747107), "pauseOnMediaRow", fg6.L0(2131752168), R.drawable.msg2_discussion, new Runnable() { // from class: yy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b60;
                e eVar2 = eVar;
                switch (b92) {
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
                        to9.o(0, eVar2);
                        break;
                    case 2:
                        to9.o(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 14:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        jwa jwaVar = new jwa();
                        jwaVar.s = (byte) 6;
                        jwaVar.g0();
                        eVar2.presentFragment(jwaVar);
                        break;
                    case 18:
                        jwa jwaVar2 = new jwa();
                        jwaVar2.s = (byte) 2;
                        jwaVar2.g0();
                        eVar2.presentFragment(jwaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        jwa jwaVar3 = new jwa();
                        jwaVar3.s = (byte) 1;
                        jwaVar3.g0();
                        eVar2.presentFragment(jwaVar3);
                        break;
                    case 21:
                        jwa jwaVar4 = new jwa();
                        jwaVar4.s = (byte) 4;
                        jwaVar4.g0();
                        eVar2.presentFragment(jwaVar4);
                        break;
                    case 22:
                        jwa jwaVar5 = new jwa();
                        jwaVar5.s = (byte) 3;
                        jwaVar5.g0();
                        eVar2.presentFragment(jwaVar5);
                        break;
                    case 23:
                        jwa jwaVar6 = new jwa();
                        jwaVar6.s = (byte) 10;
                        jwaVar6.g0();
                        eVar2.presentFragment(jwaVar6);
                        break;
                    case 24:
                        jwa jwaVar7 = new jwa();
                        jwaVar7.s = (byte) 11;
                        jwaVar7.g0();
                        eVar2.presentFragment(jwaVar7);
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
                        tr8 tr8Var = new tr8(eVar2, 0, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        break;
                }
            }
        });
        fz8Var103.h = "tg://settings/data/pause-music";
        final byte b61 = 9;
        fz8 fz8Var104 = new fz8(yt7.v5, fg6.L0(2131748183), "bluetoothScoRow", fg6.L0(2131752168), R.drawable.msg2_discussion, new Runnable() { // from class: yy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b61;
                e eVar2 = eVar;
                switch (b92) {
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
                        to9.o(0, eVar2);
                        break;
                    case 2:
                        to9.o(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 14:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        jwa jwaVar = new jwa();
                        jwaVar.s = (byte) 6;
                        jwaVar.g0();
                        eVar2.presentFragment(jwaVar);
                        break;
                    case 18:
                        jwa jwaVar2 = new jwa();
                        jwaVar2.s = (byte) 2;
                        jwaVar2.g0();
                        eVar2.presentFragment(jwaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        jwa jwaVar3 = new jwa();
                        jwaVar3.s = (byte) 1;
                        jwaVar3.g0();
                        eVar2.presentFragment(jwaVar3);
                        break;
                    case 21:
                        jwa jwaVar4 = new jwa();
                        jwaVar4.s = (byte) 4;
                        jwaVar4.g0();
                        eVar2.presentFragment(jwaVar4);
                        break;
                    case 22:
                        jwa jwaVar5 = new jwa();
                        jwaVar5.s = (byte) 3;
                        jwaVar5.g0();
                        eVar2.presentFragment(jwaVar5);
                        break;
                    case 23:
                        jwa jwaVar6 = new jwa();
                        jwaVar6.s = (byte) 10;
                        jwaVar6.g0();
                        eVar2.presentFragment(jwaVar6);
                        break;
                    case 24:
                        jwa jwaVar7 = new jwa();
                        jwaVar7.s = (byte) 11;
                        jwaVar7.g0();
                        eVar2.presentFragment(jwaVar7);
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
                        tr8 tr8Var = new tr8(eVar2, 0, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        break;
                }
            }
        });
        final byte b62 = 10;
        fz8 fz8Var105 = new fz8(yt7.e5, fg6.L0(2131751396), "directShareRow", fg6.L0(2131752168), R.drawable.msg2_discussion, new Runnable() { // from class: yy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b62;
                e eVar2 = eVar;
                switch (b92) {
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
                        to9.o(0, eVar2);
                        break;
                    case 2:
                        to9.o(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 14:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        jwa jwaVar = new jwa();
                        jwaVar.s = (byte) 6;
                        jwaVar.g0();
                        eVar2.presentFragment(jwaVar);
                        break;
                    case 18:
                        jwa jwaVar2 = new jwa();
                        jwaVar2.s = (byte) 2;
                        jwaVar2.g0();
                        eVar2.presentFragment(jwaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        jwa jwaVar3 = new jwa();
                        jwaVar3.s = (byte) 1;
                        jwaVar3.g0();
                        eVar2.presentFragment(jwaVar3);
                        break;
                    case 21:
                        jwa jwaVar4 = new jwa();
                        jwaVar4.s = (byte) 4;
                        jwaVar4.g0();
                        eVar2.presentFragment(jwaVar4);
                        break;
                    case 22:
                        jwa jwaVar5 = new jwa();
                        jwaVar5.s = (byte) 3;
                        jwaVar5.g0();
                        eVar2.presentFragment(jwaVar5);
                        break;
                    case 23:
                        jwa jwaVar6 = new jwa();
                        jwaVar6.s = (byte) 10;
                        jwaVar6.g0();
                        eVar2.presentFragment(jwaVar6);
                        break;
                    case 24:
                        jwa jwaVar7 = new jwa();
                        jwaVar7.s = (byte) 11;
                        jwaVar7.g0();
                        eVar2.presentFragment(jwaVar7);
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
                        tr8 tr8Var = new tr8(eVar2, 0, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        break;
                }
            }
        });
        final byte b63 = 11;
        fz8 fz8Var106 = new fz8(yt7.h5, fg6.L0(2131745305), "sendByEnterRow", fg6.L0(2131752168), R.drawable.msg2_discussion, new Runnable() { // from class: yy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b63;
                e eVar2 = eVar;
                switch (b92) {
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
                        to9.o(0, eVar2);
                        break;
                    case 2:
                        to9.o(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 14:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        jwa jwaVar = new jwa();
                        jwaVar.s = (byte) 6;
                        jwaVar.g0();
                        eVar2.presentFragment(jwaVar);
                        break;
                    case 18:
                        jwa jwaVar2 = new jwa();
                        jwaVar2.s = (byte) 2;
                        jwaVar2.g0();
                        eVar2.presentFragment(jwaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        jwa jwaVar3 = new jwa();
                        jwaVar3.s = (byte) 1;
                        jwaVar3.g0();
                        eVar2.presentFragment(jwaVar3);
                        break;
                    case 21:
                        jwa jwaVar4 = new jwa();
                        jwaVar4.s = (byte) 4;
                        jwaVar4.g0();
                        eVar2.presentFragment(jwaVar4);
                        break;
                    case 22:
                        jwa jwaVar5 = new jwa();
                        jwaVar5.s = (byte) 3;
                        jwaVar5.g0();
                        eVar2.presentFragment(jwaVar5);
                        break;
                    case 23:
                        jwa jwaVar6 = new jwa();
                        jwaVar6.s = (byte) 10;
                        jwaVar6.g0();
                        eVar2.presentFragment(jwaVar6);
                        break;
                    case 24:
                        jwa jwaVar7 = new jwa();
                        jwaVar7.s = (byte) 11;
                        jwaVar7.g0();
                        eVar2.presentFragment(jwaVar7);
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
                        tr8 tr8Var = new tr8(eVar2, 0, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        break;
                }
            }
        });
        final byte b64 = 12;
        fz8 fz8Var107 = new fz8(yt7.o5, fg6.L0(2131751325), "distanceRow", fg6.L0(2131752168), R.drawable.msg2_discussion, new Runnable() { // from class: yy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b64;
                e eVar2 = eVar;
                switch (b92) {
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
                        to9.o(0, eVar2);
                        break;
                    case 2:
                        to9.o(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 14:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        jwa jwaVar = new jwa();
                        jwaVar.s = (byte) 6;
                        jwaVar.g0();
                        eVar2.presentFragment(jwaVar);
                        break;
                    case 18:
                        jwa jwaVar2 = new jwa();
                        jwaVar2.s = (byte) 2;
                        jwaVar2.g0();
                        eVar2.presentFragment(jwaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        jwa jwaVar3 = new jwa();
                        jwaVar3.s = (byte) 1;
                        jwaVar3.g0();
                        eVar2.presentFragment(jwaVar3);
                        break;
                    case 21:
                        jwa jwaVar4 = new jwa();
                        jwaVar4.s = (byte) 4;
                        jwaVar4.g0();
                        eVar2.presentFragment(jwaVar4);
                        break;
                    case 22:
                        jwa jwaVar5 = new jwa();
                        jwaVar5.s = (byte) 3;
                        jwaVar5.g0();
                        eVar2.presentFragment(jwaVar5);
                        break;
                    case 23:
                        jwa jwaVar6 = new jwa();
                        jwaVar6.s = (byte) 10;
                        jwaVar6.g0();
                        eVar2.presentFragment(jwaVar6);
                        break;
                    case 24:
                        jwa jwaVar7 = new jwa();
                        jwaVar7.s = (byte) 11;
                        jwaVar7.g0();
                        eVar2.presentFragment(jwaVar7);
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
                        tr8 tr8Var = new tr8(eVar2, 0, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        break;
                }
            }
        });
        final byte b65 = 13;
        fz8 fz8Var108 = new fz8(1000, fg6.L0(2131744903), fg6.L0(2131752168), R.drawable.msg2_speech, new Runnable() { // from class: yy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b65;
                e eVar2 = eVar;
                switch (b92) {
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
                        to9.o(0, eVar2);
                        break;
                    case 2:
                        to9.o(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 14:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        jwa jwaVar = new jwa();
                        jwaVar.s = (byte) 6;
                        jwaVar.g0();
                        eVar2.presentFragment(jwaVar);
                        break;
                    case 18:
                        jwa jwaVar2 = new jwa();
                        jwaVar2.s = (byte) 2;
                        jwaVar2.g0();
                        eVar2.presentFragment(jwaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        jwa jwaVar3 = new jwa();
                        jwaVar3.s = (byte) 1;
                        jwaVar3.g0();
                        eVar2.presentFragment(jwaVar3);
                        break;
                    case 21:
                        jwa jwaVar4 = new jwa();
                        jwaVar4.s = (byte) 4;
                        jwaVar4.g0();
                        eVar2.presentFragment(jwaVar4);
                        break;
                    case 22:
                        jwa jwaVar5 = new jwa();
                        jwaVar5.s = (byte) 3;
                        jwaVar5.g0();
                        eVar2.presentFragment(jwaVar5);
                        break;
                    case 23:
                        jwa jwaVar6 = new jwa();
                        jwaVar6.s = (byte) 10;
                        jwaVar6.g0();
                        eVar2.presentFragment(jwaVar6);
                        break;
                    case 24:
                        jwa jwaVar7 = new jwa();
                        jwaVar7.s = (byte) 11;
                        jwaVar7.g0();
                        eVar2.presentFragment(jwaVar7);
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
                        tr8 tr8Var = new tr8(eVar2, 0, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        break;
                }
            }
        });
        final byte b66 = 14;
        fz8 fz8Var109 = new fz8(1001, fg6.L0(2131744900), null, fg6.L0(2131752168), fg6.L0(2131744903), R.drawable.msg2_speech, new Runnable() { // from class: yy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b66;
                e eVar2 = eVar;
                switch (b92) {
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
                        to9.o(0, eVar2);
                        break;
                    case 2:
                        to9.o(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 14:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        jwa jwaVar = new jwa();
                        jwaVar.s = (byte) 6;
                        jwaVar.g0();
                        eVar2.presentFragment(jwaVar);
                        break;
                    case 18:
                        jwa jwaVar2 = new jwa();
                        jwaVar2.s = (byte) 2;
                        jwaVar2.g0();
                        eVar2.presentFragment(jwaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        jwa jwaVar3 = new jwa();
                        jwaVar3.s = (byte) 1;
                        jwaVar3.g0();
                        eVar2.presentFragment(jwaVar3);
                        break;
                    case 21:
                        jwa jwaVar4 = new jwa();
                        jwaVar4.s = (byte) 4;
                        jwaVar4.g0();
                        eVar2.presentFragment(jwaVar4);
                        break;
                    case 22:
                        jwa jwaVar5 = new jwa();
                        jwaVar5.s = (byte) 3;
                        jwaVar5.g0();
                        eVar2.presentFragment(jwaVar5);
                        break;
                    case 23:
                        jwa jwaVar6 = new jwa();
                        jwaVar6.s = (byte) 10;
                        jwaVar6.g0();
                        eVar2.presentFragment(jwaVar6);
                        break;
                    case 24:
                        jwa jwaVar7 = new jwa();
                        jwaVar7.s = (byte) 11;
                        jwaVar7.g0();
                        eVar2.presentFragment(jwaVar7);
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
                        tr8 tr8Var = new tr8(eVar2, 0, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        break;
                }
            }
        });
        final byte b67 = 15;
        fz8 fz8Var110 = new fz8(1002, fg6.L0(2131744934), null, fg6.L0(2131752168), fg6.L0(2131744903), R.drawable.msg2_speech, new Runnable() { // from class: yy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b67;
                e eVar2 = eVar;
                switch (b92) {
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
                        to9.o(0, eVar2);
                        break;
                    case 2:
                        to9.o(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 14:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        jwa jwaVar = new jwa();
                        jwaVar.s = (byte) 6;
                        jwaVar.g0();
                        eVar2.presentFragment(jwaVar);
                        break;
                    case 18:
                        jwa jwaVar2 = new jwa();
                        jwaVar2.s = (byte) 2;
                        jwaVar2.g0();
                        eVar2.presentFragment(jwaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        jwa jwaVar3 = new jwa();
                        jwaVar3.s = (byte) 1;
                        jwaVar3.g0();
                        eVar2.presentFragment(jwaVar3);
                        break;
                    case 21:
                        jwa jwaVar4 = new jwa();
                        jwaVar4.s = (byte) 4;
                        jwaVar4.g0();
                        eVar2.presentFragment(jwaVar4);
                        break;
                    case 22:
                        jwa jwaVar5 = new jwa();
                        jwaVar5.s = (byte) 3;
                        jwaVar5.g0();
                        eVar2.presentFragment(jwaVar5);
                        break;
                    case 23:
                        jwa jwaVar6 = new jwa();
                        jwaVar6.s = (byte) 10;
                        jwaVar6.g0();
                        eVar2.presentFragment(jwaVar6);
                        break;
                    case 24:
                        jwa jwaVar7 = new jwa();
                        jwaVar7.s = (byte) 11;
                        jwaVar7.g0();
                        eVar2.presentFragment(jwaVar7);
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
                        tr8 tr8Var = new tr8(eVar2, 0, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        break;
                }
            }
        });
        final byte b68 = 17;
        fz8 fz8Var111 = new fz8(1003, fg6.L0(2131744908), null, fg6.L0(2131752168), fg6.L0(2131744903), R.drawable.msg2_speech, new Runnable() { // from class: yy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b68;
                e eVar2 = eVar;
                switch (b92) {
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
                        to9.o(0, eVar2);
                        break;
                    case 2:
                        to9.o(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 14:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        jwa jwaVar = new jwa();
                        jwaVar.s = (byte) 6;
                        jwaVar.g0();
                        eVar2.presentFragment(jwaVar);
                        break;
                    case 18:
                        jwa jwaVar2 = new jwa();
                        jwaVar2.s = (byte) 2;
                        jwaVar2.g0();
                        eVar2.presentFragment(jwaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        jwa jwaVar3 = new jwa();
                        jwaVar3.s = (byte) 1;
                        jwaVar3.g0();
                        eVar2.presentFragment(jwaVar3);
                        break;
                    case 21:
                        jwa jwaVar4 = new jwa();
                        jwaVar4.s = (byte) 4;
                        jwaVar4.g0();
                        eVar2.presentFragment(jwaVar4);
                        break;
                    case 22:
                        jwa jwaVar5 = new jwa();
                        jwaVar5.s = (byte) 3;
                        jwaVar5.g0();
                        eVar2.presentFragment(jwaVar5);
                        break;
                    case 23:
                        jwa jwaVar6 = new jwa();
                        jwaVar6.s = (byte) 10;
                        jwaVar6.g0();
                        eVar2.presentFragment(jwaVar6);
                        break;
                    case 24:
                        jwa jwaVar7 = new jwa();
                        jwaVar7.s = (byte) 11;
                        jwaVar7.g0();
                        eVar2.presentFragment(jwaVar7);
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
                        tr8 tr8Var = new tr8(eVar2, 0, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        break;
                }
            }
        });
        final byte b69 = 18;
        fz8 fz8Var112 = new fz8(1004, fg6.L0(2131744916), null, fg6.L0(2131752168), fg6.L0(2131744903), R.drawable.msg2_speech, new Runnable() { // from class: yy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b69;
                e eVar2 = eVar;
                switch (b92) {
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
                        to9.o(0, eVar2);
                        break;
                    case 2:
                        to9.o(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 14:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        jwa jwaVar = new jwa();
                        jwaVar.s = (byte) 6;
                        jwaVar.g0();
                        eVar2.presentFragment(jwaVar);
                        break;
                    case 18:
                        jwa jwaVar2 = new jwa();
                        jwaVar2.s = (byte) 2;
                        jwaVar2.g0();
                        eVar2.presentFragment(jwaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        jwa jwaVar3 = new jwa();
                        jwaVar3.s = (byte) 1;
                        jwaVar3.g0();
                        eVar2.presentFragment(jwaVar3);
                        break;
                    case 21:
                        jwa jwaVar4 = new jwa();
                        jwaVar4.s = (byte) 4;
                        jwaVar4.g0();
                        eVar2.presentFragment(jwaVar4);
                        break;
                    case 22:
                        jwa jwaVar5 = new jwa();
                        jwaVar5.s = (byte) 3;
                        jwaVar5.g0();
                        eVar2.presentFragment(jwaVar5);
                        break;
                    case 23:
                        jwa jwaVar6 = new jwa();
                        jwaVar6.s = (byte) 10;
                        jwaVar6.g0();
                        eVar2.presentFragment(jwaVar6);
                        break;
                    case 24:
                        jwa jwaVar7 = new jwa();
                        jwaVar7.s = (byte) 11;
                        jwaVar7.g0();
                        eVar2.presentFragment(jwaVar7);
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
                        tr8 tr8Var = new tr8(eVar2, 0, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        break;
                }
            }
        });
        final byte b70 = 20;
        fz8 fz8Var113 = new fz8(1005, fg6.L0(2131744935), null, fg6.L0(2131752168), fg6.L0(2131744903), R.drawable.msg2_speech, new Runnable() { // from class: yy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b70;
                e eVar2 = eVar;
                switch (b92) {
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
                        to9.o(0, eVar2);
                        break;
                    case 2:
                        to9.o(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 14:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        jwa jwaVar = new jwa();
                        jwaVar.s = (byte) 6;
                        jwaVar.g0();
                        eVar2.presentFragment(jwaVar);
                        break;
                    case 18:
                        jwa jwaVar2 = new jwa();
                        jwaVar2.s = (byte) 2;
                        jwaVar2.g0();
                        eVar2.presentFragment(jwaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        jwa jwaVar3 = new jwa();
                        jwaVar3.s = (byte) 1;
                        jwaVar3.g0();
                        eVar2.presentFragment(jwaVar3);
                        break;
                    case 21:
                        jwa jwaVar4 = new jwa();
                        jwaVar4.s = (byte) 4;
                        jwaVar4.g0();
                        eVar2.presentFragment(jwaVar4);
                        break;
                    case 22:
                        jwa jwaVar5 = new jwa();
                        jwaVar5.s = (byte) 3;
                        jwaVar5.g0();
                        eVar2.presentFragment(jwaVar5);
                        break;
                    case 23:
                        jwa jwaVar6 = new jwa();
                        jwaVar6.s = (byte) 10;
                        jwaVar6.g0();
                        eVar2.presentFragment(jwaVar6);
                        break;
                    case 24:
                        jwa jwaVar7 = new jwa();
                        jwaVar7.s = (byte) 11;
                        jwaVar7.g0();
                        eVar2.presentFragment(jwaVar7);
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
                        tr8 tr8Var = new tr8(eVar2, 0, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        break;
                }
            }
        });
        final byte b71 = 21;
        fz8 fz8Var114 = new fz8(1006, fg6.L0(2131744933), null, fg6.L0(2131752168), fg6.L0(2131744903), R.drawable.msg2_speech, new Runnable() { // from class: yy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b71;
                e eVar2 = eVar;
                switch (b92) {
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
                        to9.o(0, eVar2);
                        break;
                    case 2:
                        to9.o(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 14:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        jwa jwaVar = new jwa();
                        jwaVar.s = (byte) 6;
                        jwaVar.g0();
                        eVar2.presentFragment(jwaVar);
                        break;
                    case 18:
                        jwa jwaVar2 = new jwa();
                        jwaVar2.s = (byte) 2;
                        jwaVar2.g0();
                        eVar2.presentFragment(jwaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        jwa jwaVar3 = new jwa();
                        jwaVar3.s = (byte) 1;
                        jwaVar3.g0();
                        eVar2.presentFragment(jwaVar3);
                        break;
                    case 21:
                        jwa jwaVar4 = new jwa();
                        jwaVar4.s = (byte) 4;
                        jwaVar4.g0();
                        eVar2.presentFragment(jwaVar4);
                        break;
                    case 22:
                        jwa jwaVar5 = new jwa();
                        jwaVar5.s = (byte) 3;
                        jwaVar5.g0();
                        eVar2.presentFragment(jwaVar5);
                        break;
                    case 23:
                        jwa jwaVar6 = new jwa();
                        jwaVar6.s = (byte) 10;
                        jwaVar6.g0();
                        eVar2.presentFragment(jwaVar6);
                        break;
                    case 24:
                        jwa jwaVar7 = new jwa();
                        jwaVar7.s = (byte) 11;
                        jwaVar7.g0();
                        eVar2.presentFragment(jwaVar7);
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
                        tr8 tr8Var = new tr8(eVar2, 0, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        break;
                }
            }
        });
        final byte b72 = 22;
        fz8 fz8Var115 = new fz8(1007, fg6.L0(2131744877), null, fg6.L0(2131752168), fg6.L0(2131744903), R.drawable.msg2_speech, new Runnable() { // from class: yy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b72;
                e eVar2 = eVar;
                switch (b92) {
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
                        to9.o(0, eVar2);
                        break;
                    case 2:
                        to9.o(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 14:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        jwa jwaVar = new jwa();
                        jwaVar.s = (byte) 6;
                        jwaVar.g0();
                        eVar2.presentFragment(jwaVar);
                        break;
                    case 18:
                        jwa jwaVar2 = new jwa();
                        jwaVar2.s = (byte) 2;
                        jwaVar2.g0();
                        eVar2.presentFragment(jwaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        jwa jwaVar3 = new jwa();
                        jwaVar3.s = (byte) 1;
                        jwaVar3.g0();
                        eVar2.presentFragment(jwaVar3);
                        break;
                    case 21:
                        jwa jwaVar4 = new jwa();
                        jwaVar4.s = (byte) 4;
                        jwaVar4.g0();
                        eVar2.presentFragment(jwaVar4);
                        break;
                    case 22:
                        jwa jwaVar5 = new jwa();
                        jwaVar5.s = (byte) 3;
                        jwaVar5.g0();
                        eVar2.presentFragment(jwaVar5);
                        break;
                    case 23:
                        jwa jwaVar6 = new jwa();
                        jwaVar6.s = (byte) 10;
                        jwaVar6.g0();
                        eVar2.presentFragment(jwaVar6);
                        break;
                    case 24:
                        jwa jwaVar7 = new jwa();
                        jwaVar7.s = (byte) 11;
                        jwaVar7.g0();
                        eVar2.presentFragment(jwaVar7);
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
                        tr8 tr8Var = new tr8(eVar2, 0, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        break;
                }
            }
        });
        final byte b73 = 23;
        fz8 fz8Var116 = new fz8(1008, fg6.L0(2131744875), null, fg6.L0(2131752168), fg6.L0(2131744903), R.drawable.msg2_speech, new Runnable() { // from class: yy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b73;
                e eVar2 = eVar;
                switch (b92) {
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
                        to9.o(0, eVar2);
                        break;
                    case 2:
                        to9.o(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 14:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        jwa jwaVar = new jwa();
                        jwaVar.s = (byte) 6;
                        jwaVar.g0();
                        eVar2.presentFragment(jwaVar);
                        break;
                    case 18:
                        jwa jwaVar2 = new jwa();
                        jwaVar2.s = (byte) 2;
                        jwaVar2.g0();
                        eVar2.presentFragment(jwaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        jwa jwaVar3 = new jwa();
                        jwaVar3.s = (byte) 1;
                        jwaVar3.g0();
                        eVar2.presentFragment(jwaVar3);
                        break;
                    case 21:
                        jwa jwaVar4 = new jwa();
                        jwaVar4.s = (byte) 4;
                        jwaVar4.g0();
                        eVar2.presentFragment(jwaVar4);
                        break;
                    case 22:
                        jwa jwaVar5 = new jwa();
                        jwaVar5.s = (byte) 3;
                        jwaVar5.g0();
                        eVar2.presentFragment(jwaVar5);
                        break;
                    case 23:
                        jwa jwaVar6 = new jwa();
                        jwaVar6.s = (byte) 10;
                        jwaVar6.g0();
                        eVar2.presentFragment(jwaVar6);
                        break;
                    case 24:
                        jwa jwaVar7 = new jwa();
                        jwaVar7.s = (byte) 11;
                        jwaVar7.g0();
                        eVar2.presentFragment(jwaVar7);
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
                        tr8 tr8Var = new tr8(eVar2, 0, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        break;
                }
            }
        });
        final byte b74 = 24;
        fz8 fz8Var117 = new fz8(1009, fg6.L0(2131744879), null, fg6.L0(2131752168), fg6.L0(2131744903), R.drawable.msg2_speech, new Runnable() { // from class: yy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b74;
                e eVar2 = eVar;
                switch (b92) {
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
                        to9.o(0, eVar2);
                        break;
                    case 2:
                        to9.o(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 14:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        jwa jwaVar = new jwa();
                        jwaVar.s = (byte) 6;
                        jwaVar.g0();
                        eVar2.presentFragment(jwaVar);
                        break;
                    case 18:
                        jwa jwaVar2 = new jwa();
                        jwaVar2.s = (byte) 2;
                        jwaVar2.g0();
                        eVar2.presentFragment(jwaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        jwa jwaVar3 = new jwa();
                        jwaVar3.s = (byte) 1;
                        jwaVar3.g0();
                        eVar2.presentFragment(jwaVar3);
                        break;
                    case 21:
                        jwa jwaVar4 = new jwa();
                        jwaVar4.s = (byte) 4;
                        jwaVar4.g0();
                        eVar2.presentFragment(jwaVar4);
                        break;
                    case 22:
                        jwa jwaVar5 = new jwa();
                        jwaVar5.s = (byte) 3;
                        jwaVar5.g0();
                        eVar2.presentFragment(jwaVar5);
                        break;
                    case 23:
                        jwa jwaVar6 = new jwa();
                        jwaVar6.s = (byte) 10;
                        jwaVar6.g0();
                        eVar2.presentFragment(jwaVar6);
                        break;
                    case 24:
                        jwa jwaVar7 = new jwa();
                        jwaVar7.s = (byte) 11;
                        jwaVar7.g0();
                        eVar2.presentFragment(jwaVar7);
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
                        tr8 tr8Var = new tr8(eVar2, 0, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        break;
                }
            }
        });
        final byte b75 = 25;
        fz8 fz8Var118 = new fz8(600, fg6.L0(2131744456), R.drawable.msg2_sticker, new Runnable() { // from class: yy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b75;
                e eVar2 = eVar;
                switch (b92) {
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
                        to9.o(0, eVar2);
                        break;
                    case 2:
                        to9.o(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 14:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        jwa jwaVar = new jwa();
                        jwaVar.s = (byte) 6;
                        jwaVar.g0();
                        eVar2.presentFragment(jwaVar);
                        break;
                    case 18:
                        jwa jwaVar2 = new jwa();
                        jwaVar2.s = (byte) 2;
                        jwaVar2.g0();
                        eVar2.presentFragment(jwaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        jwa jwaVar3 = new jwa();
                        jwaVar3.s = (byte) 1;
                        jwaVar3.g0();
                        eVar2.presentFragment(jwaVar3);
                        break;
                    case 21:
                        jwa jwaVar4 = new jwa();
                        jwaVar4.s = (byte) 4;
                        jwaVar4.g0();
                        eVar2.presentFragment(jwaVar4);
                        break;
                    case 22:
                        jwa jwaVar5 = new jwa();
                        jwaVar5.s = (byte) 3;
                        jwaVar5.g0();
                        eVar2.presentFragment(jwaVar5);
                        break;
                    case 23:
                        jwa jwaVar6 = new jwa();
                        jwaVar6.s = (byte) 10;
                        jwaVar6.g0();
                        eVar2.presentFragment(jwaVar6);
                        break;
                    case 24:
                        jwa jwaVar7 = new jwa();
                        jwaVar7.s = (byte) 11;
                        jwaVar7.g0();
                        eVar2.presentFragment(jwaVar7);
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
                        tr8 tr8Var = new tr8(eVar2, 0, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        break;
                }
            }
        });
        fz8Var118.h = "tg://settings/appearance/stickers-and-emoji";
        final byte b76 = 26;
        fz8 fz8Var119 = new fz8(601, fg6.L0(2131743997), "suggestRow", fg6.L0(2131744456), R.drawable.msg2_sticker, new Runnable() { // from class: yy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b76;
                e eVar2 = eVar;
                switch (b92) {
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
                        to9.o(0, eVar2);
                        break;
                    case 2:
                        to9.o(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 14:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        jwa jwaVar = new jwa();
                        jwaVar.s = (byte) 6;
                        jwaVar.g0();
                        eVar2.presentFragment(jwaVar);
                        break;
                    case 18:
                        jwa jwaVar2 = new jwa();
                        jwaVar2.s = (byte) 2;
                        jwaVar2.g0();
                        eVar2.presentFragment(jwaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        jwa jwaVar3 = new jwa();
                        jwaVar3.s = (byte) 1;
                        jwaVar3.g0();
                        eVar2.presentFragment(jwaVar3);
                        break;
                    case 21:
                        jwa jwaVar4 = new jwa();
                        jwaVar4.s = (byte) 4;
                        jwaVar4.g0();
                        eVar2.presentFragment(jwaVar4);
                        break;
                    case 22:
                        jwa jwaVar5 = new jwa();
                        jwaVar5.s = (byte) 3;
                        jwaVar5.g0();
                        eVar2.presentFragment(jwaVar5);
                        break;
                    case 23:
                        jwa jwaVar6 = new jwa();
                        jwaVar6.s = (byte) 10;
                        jwaVar6.g0();
                        eVar2.presentFragment(jwaVar6);
                        break;
                    case 24:
                        jwa jwaVar7 = new jwa();
                        jwaVar7.s = (byte) 11;
                        jwaVar7.g0();
                        eVar2.presentFragment(jwaVar7);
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
                        tr8 tr8Var = new tr8(eVar2, 0, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        break;
                }
            }
        });
        final byte b77 = 27;
        fz8 fz8Var120 = new fz8(602, fg6.L0(2131750791), "featuredStickersHeaderRow", fg6.L0(2131744456), R.drawable.msg2_sticker, new Runnable() { // from class: yy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b77;
                e eVar2 = eVar;
                switch (b92) {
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
                        to9.o(0, eVar2);
                        break;
                    case 2:
                        to9.o(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 14:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        jwa jwaVar = new jwa();
                        jwaVar.s = (byte) 6;
                        jwaVar.g0();
                        eVar2.presentFragment(jwaVar);
                        break;
                    case 18:
                        jwa jwaVar2 = new jwa();
                        jwaVar2.s = (byte) 2;
                        jwaVar2.g0();
                        eVar2.presentFragment(jwaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        jwa jwaVar3 = new jwa();
                        jwaVar3.s = (byte) 1;
                        jwaVar3.g0();
                        eVar2.presentFragment(jwaVar3);
                        break;
                    case 21:
                        jwa jwaVar4 = new jwa();
                        jwaVar4.s = (byte) 4;
                        jwaVar4.g0();
                        eVar2.presentFragment(jwaVar4);
                        break;
                    case 22:
                        jwa jwaVar5 = new jwa();
                        jwaVar5.s = (byte) 3;
                        jwaVar5.g0();
                        eVar2.presentFragment(jwaVar5);
                        break;
                    case 23:
                        jwa jwaVar6 = new jwa();
                        jwaVar6.s = (byte) 10;
                        jwaVar6.g0();
                        eVar2.presentFragment(jwaVar6);
                        break;
                    case 24:
                        jwa jwaVar7 = new jwa();
                        jwaVar7.s = (byte) 11;
                        jwaVar7.g0();
                        eVar2.presentFragment(jwaVar7);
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
                        tr8 tr8Var = new tr8(eVar2, 0, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        break;
                }
            }
        });
        final byte b78 = 5;
        fz8 fz8Var121 = new fz8(603, fg6.L0(2131748423), null, fg6.L0(2131744456), R.drawable.msg2_sticker, new Runnable() { // from class: az8
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b78;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        tr8 tr8Var = new tr8(eVar2, 11, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        break;
                    case 1:
                        tr8 tr8Var2 = new tr8(eVar2, 1, false);
                        tr8Var2.A0();
                        eVar2.showDialog(tr8Var2);
                        break;
                    case 2:
                        tr8 tr8Var3 = new tr8(eVar2, 2, false);
                        tr8Var3.A0();
                        eVar2.showDialog(tr8Var3);
                        break;
                    case 3:
                        tr8 tr8Var4 = new tr8(eVar2, 8, false);
                        tr8Var4.A0();
                        eVar2.showDialog(tr8Var4);
                        break;
                    case 4:
                        tr8 tr8Var5 = new tr8(eVar2, 3, false);
                        tr8Var5.A0();
                        eVar2.showDialog(tr8Var5);
                        break;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 6:
                        tr8 tr8Var6 = new tr8(eVar2, 4, false);
                        tr8Var6.A0();
                        eVar2.showDialog(tr8Var6);
                        break;
                    case 7:
                        tr8 tr8Var7 = new tr8(eVar2, 5, false);
                        tr8Var7.A0();
                        eVar2.showDialog(tr8Var7);
                        break;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        tr8 tr8Var8 = new tr8(eVar2, 9, false);
                        tr8Var8.A0();
                        eVar2.showDialog(tr8Var8);
                        break;
                    case 10:
                        tr8 tr8Var9 = new tr8(eVar2, 6, false);
                        tr8Var9.A0();
                        eVar2.showDialog(tr8Var9);
                        break;
                    case 11:
                        tr8 tr8Var10 = new tr8(eVar2, 7, false);
                        tr8Var10.A0();
                        eVar2.showDialog(tr8Var10);
                        break;
                    case 12:
                        tr8 tr8Var11 = new tr8(eVar2, 10, false);
                        tr8Var11.A0();
                        eVar2.showDialog(tr8Var11);
                        break;
                    case 13:
                        tr8 tr8Var12 = new tr8(eVar2, 12, false);
                        tr8Var12.A0();
                        eVar2.showDialog(tr8Var12);
                        break;
                    case 14:
                        eVar2.presentFragment(new ed6());
                        break;
                    case 15:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.a0(3);
                        break;
                    case 16:
                        eVar2.presentFragment(new zs(0));
                        break;
                    case 17:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.b0(3);
                        ed6Var2.a0(1);
                        break;
                    case 18:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.b0(3);
                        ed6Var3.a0(2);
                        break;
                    case 19:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(28700);
                        break;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 21:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        ed6Var5.b0(28700);
                        ed6Var5.a0(16388);
                        break;
                    case 22:
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(28700);
                        ed6Var6.a0(8200);
                        break;
                    case 23:
                        ed6 ed6Var7 = new ed6();
                        eVar2.presentFragment(ed6Var7);
                        ed6Var7.b0(28700);
                        ed6Var7.a0(4112);
                        break;
                    case 24:
                        ed6 ed6Var8 = new ed6();
                        eVar2.presentFragment(ed6Var8);
                        ed6Var8.a0(360928);
                        break;
                    case 25:
                        ed6 ed6Var9 = new ed6();
                        eVar2.presentFragment(ed6Var9);
                        ed6Var9.b0(360928);
                        ed6Var9.a0(32);
                        break;
                    case 26:
                        ed6 ed6Var10 = new ed6();
                        eVar2.presentFragment(ed6Var10);
                        ed6Var10.b0(360928);
                        ed6Var10.a0(64);
                        break;
                    case 27:
                        eVar2.presentFragment(new zs(1));
                        break;
                    case 28:
                        ed6 ed6Var11 = new ed6();
                        eVar2.presentFragment(ed6Var11);
                        ed6Var11.b0(360928);
                        ed6Var11.a0(128);
                        break;
                    default:
                        ed6 ed6Var12 = new ed6();
                        eVar2.presentFragment(ed6Var12);
                        ed6Var12.b0(360928);
                        ed6Var12.a0(256);
                        break;
                }
            }
        });
        final byte b79 = 16;
        fz8 fz8Var122 = new fz8(604, fg6.L0(2131754113), null, fg6.L0(2131744456), R.drawable.msg2_sticker, new Runnable() { // from class: az8
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b79;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        tr8 tr8Var = new tr8(eVar2, 11, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        break;
                    case 1:
                        tr8 tr8Var2 = new tr8(eVar2, 1, false);
                        tr8Var2.A0();
                        eVar2.showDialog(tr8Var2);
                        break;
                    case 2:
                        tr8 tr8Var3 = new tr8(eVar2, 2, false);
                        tr8Var3.A0();
                        eVar2.showDialog(tr8Var3);
                        break;
                    case 3:
                        tr8 tr8Var4 = new tr8(eVar2, 8, false);
                        tr8Var4.A0();
                        eVar2.showDialog(tr8Var4);
                        break;
                    case 4:
                        tr8 tr8Var5 = new tr8(eVar2, 3, false);
                        tr8Var5.A0();
                        eVar2.showDialog(tr8Var5);
                        break;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 6:
                        tr8 tr8Var6 = new tr8(eVar2, 4, false);
                        tr8Var6.A0();
                        eVar2.showDialog(tr8Var6);
                        break;
                    case 7:
                        tr8 tr8Var7 = new tr8(eVar2, 5, false);
                        tr8Var7.A0();
                        eVar2.showDialog(tr8Var7);
                        break;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        tr8 tr8Var8 = new tr8(eVar2, 9, false);
                        tr8Var8.A0();
                        eVar2.showDialog(tr8Var8);
                        break;
                    case 10:
                        tr8 tr8Var9 = new tr8(eVar2, 6, false);
                        tr8Var9.A0();
                        eVar2.showDialog(tr8Var9);
                        break;
                    case 11:
                        tr8 tr8Var10 = new tr8(eVar2, 7, false);
                        tr8Var10.A0();
                        eVar2.showDialog(tr8Var10);
                        break;
                    case 12:
                        tr8 tr8Var11 = new tr8(eVar2, 10, false);
                        tr8Var11.A0();
                        eVar2.showDialog(tr8Var11);
                        break;
                    case 13:
                        tr8 tr8Var12 = new tr8(eVar2, 12, false);
                        tr8Var12.A0();
                        eVar2.showDialog(tr8Var12);
                        break;
                    case 14:
                        eVar2.presentFragment(new ed6());
                        break;
                    case 15:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.a0(3);
                        break;
                    case 16:
                        eVar2.presentFragment(new zs(0));
                        break;
                    case 17:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.b0(3);
                        ed6Var2.a0(1);
                        break;
                    case 18:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.b0(3);
                        ed6Var3.a0(2);
                        break;
                    case 19:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(28700);
                        break;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 21:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        ed6Var5.b0(28700);
                        ed6Var5.a0(16388);
                        break;
                    case 22:
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(28700);
                        ed6Var6.a0(8200);
                        break;
                    case 23:
                        ed6 ed6Var7 = new ed6();
                        eVar2.presentFragment(ed6Var7);
                        ed6Var7.b0(28700);
                        ed6Var7.a0(4112);
                        break;
                    case 24:
                        ed6 ed6Var8 = new ed6();
                        eVar2.presentFragment(ed6Var8);
                        ed6Var8.a0(360928);
                        break;
                    case 25:
                        ed6 ed6Var9 = new ed6();
                        eVar2.presentFragment(ed6Var9);
                        ed6Var9.b0(360928);
                        ed6Var9.a0(32);
                        break;
                    case 26:
                        ed6 ed6Var10 = new ed6();
                        eVar2.presentFragment(ed6Var10);
                        ed6Var10.b0(360928);
                        ed6Var10.a0(64);
                        break;
                    case 27:
                        eVar2.presentFragment(new zs(1));
                        break;
                    case 28:
                        ed6 ed6Var11 = new ed6();
                        eVar2.presentFragment(ed6Var11);
                        ed6Var11.b0(360928);
                        ed6Var11.a0(128);
                        break;
                    default:
                        ed6 ed6Var12 = new ed6();
                        eVar2.presentFragment(ed6Var12);
                        ed6Var12.b0(360928);
                        ed6Var12.a0(256);
                        break;
                }
            }
        });
        fz8Var122.h = "tg://settings/appearance/stickers-and-emoji/archived";
        final byte b80 = 27;
        fz8 fz8Var123 = new fz8(605, fg6.L0(2131754118), null, fg6.L0(2131744456), R.drawable.msg2_sticker, new Runnable() { // from class: az8
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b80;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        tr8 tr8Var = new tr8(eVar2, 11, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        break;
                    case 1:
                        tr8 tr8Var2 = new tr8(eVar2, 1, false);
                        tr8Var2.A0();
                        eVar2.showDialog(tr8Var2);
                        break;
                    case 2:
                        tr8 tr8Var3 = new tr8(eVar2, 2, false);
                        tr8Var3.A0();
                        eVar2.showDialog(tr8Var3);
                        break;
                    case 3:
                        tr8 tr8Var4 = new tr8(eVar2, 8, false);
                        tr8Var4.A0();
                        eVar2.showDialog(tr8Var4);
                        break;
                    case 4:
                        tr8 tr8Var5 = new tr8(eVar2, 3, false);
                        tr8Var5.A0();
                        eVar2.showDialog(tr8Var5);
                        break;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 6:
                        tr8 tr8Var6 = new tr8(eVar2, 4, false);
                        tr8Var6.A0();
                        eVar2.showDialog(tr8Var6);
                        break;
                    case 7:
                        tr8 tr8Var7 = new tr8(eVar2, 5, false);
                        tr8Var7.A0();
                        eVar2.showDialog(tr8Var7);
                        break;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        tr8 tr8Var8 = new tr8(eVar2, 9, false);
                        tr8Var8.A0();
                        eVar2.showDialog(tr8Var8);
                        break;
                    case 10:
                        tr8 tr8Var9 = new tr8(eVar2, 6, false);
                        tr8Var9.A0();
                        eVar2.showDialog(tr8Var9);
                        break;
                    case 11:
                        tr8 tr8Var10 = new tr8(eVar2, 7, false);
                        tr8Var10.A0();
                        eVar2.showDialog(tr8Var10);
                        break;
                    case 12:
                        tr8 tr8Var11 = new tr8(eVar2, 10, false);
                        tr8Var11.A0();
                        eVar2.showDialog(tr8Var11);
                        break;
                    case 13:
                        tr8 tr8Var12 = new tr8(eVar2, 12, false);
                        tr8Var12.A0();
                        eVar2.showDialog(tr8Var12);
                        break;
                    case 14:
                        eVar2.presentFragment(new ed6());
                        break;
                    case 15:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.a0(3);
                        break;
                    case 16:
                        eVar2.presentFragment(new zs(0));
                        break;
                    case 17:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.b0(3);
                        ed6Var2.a0(1);
                        break;
                    case 18:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.b0(3);
                        ed6Var3.a0(2);
                        break;
                    case 19:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(28700);
                        break;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 21:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        ed6Var5.b0(28700);
                        ed6Var5.a0(16388);
                        break;
                    case 22:
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(28700);
                        ed6Var6.a0(8200);
                        break;
                    case 23:
                        ed6 ed6Var7 = new ed6();
                        eVar2.presentFragment(ed6Var7);
                        ed6Var7.b0(28700);
                        ed6Var7.a0(4112);
                        break;
                    case 24:
                        ed6 ed6Var8 = new ed6();
                        eVar2.presentFragment(ed6Var8);
                        ed6Var8.a0(360928);
                        break;
                    case 25:
                        ed6 ed6Var9 = new ed6();
                        eVar2.presentFragment(ed6Var9);
                        ed6Var9.b0(360928);
                        ed6Var9.a0(32);
                        break;
                    case 26:
                        ed6 ed6Var10 = new ed6();
                        eVar2.presentFragment(ed6Var10);
                        ed6Var10.b0(360928);
                        ed6Var10.a0(64);
                        break;
                    case 27:
                        eVar2.presentFragment(new zs(1));
                        break;
                    case 28:
                        ed6 ed6Var11 = new ed6();
                        eVar2.presentFragment(ed6Var11);
                        ed6Var11.b0(360928);
                        ed6Var11.a0(128);
                        break;
                    default:
                        ed6 ed6Var12 = new ed6();
                        eVar2.presentFragment(ed6Var12);
                        ed6Var12.b0(360928);
                        ed6Var12.a0(256);
                        break;
                }
            }
        });
        final byte b81 = 8;
        fz8 fz8Var124 = new fz8(606, fg6.L0(2131748778), "largeEmojiRow", fg6.L0(2131744456), R.drawable.msg2_sticker, new Runnable() { // from class: bz8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b81;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.b0(360928);
                        ed6Var.a0(32768);
                        break;
                    case 1:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.a0(1024);
                        break;
                    case 4:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(2048);
                        break;
                    case 5:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        while (true) {
                            ArrayList arrayList = ed6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((yc6) arrayList.get(i)).f) {
                                ed6Var5.b.j1(new kh(ed6Var5, i, (byte) 11));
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
                        eVar2.showDialog(xj.R(eVar2, null));
                        break;
                    case 11:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131743835, null));
                        break;
                    case 12:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131746458, null));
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
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(3);
                        ed6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        su8 su8Var = new su8();
                        su8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(su8Var);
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
        fz8Var124.h = "tg://settings/appearance/stickers-and-emoji/emoji/large";
        final byte b82 = 18;
        fz8 fz8Var125 = new fz8(607, fg6.L0(2131748466), null, fg6.L0(2131746743), fg6.L0(2131748594), R.drawable.msg2_battery, new Runnable() { // from class: bz8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b82;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.b0(360928);
                        ed6Var.a0(32768);
                        break;
                    case 1:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.a0(1024);
                        break;
                    case 4:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(2048);
                        break;
                    case 5:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        while (true) {
                            ArrayList arrayList = ed6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((yc6) arrayList.get(i)).f) {
                                ed6Var5.b.j1(new kh(ed6Var5, i, (byte) 11));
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
                        eVar2.showDialog(xj.R(eVar2, null));
                        break;
                    case 11:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131743835, null));
                        break;
                    case 12:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131746458, null));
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
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(3);
                        ed6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        su8 su8Var = new su8();
                        su8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(su8Var);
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
        fz8 fz8Var126 = new fz8(608, fg6.L0(2131751154), null, fg6.L0(2131744456), R.drawable.input_smile, new Runnable() { // from class: bz8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b83;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.b0(360928);
                        ed6Var.a0(32768);
                        break;
                    case 1:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.a0(1024);
                        break;
                    case 4:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(2048);
                        break;
                    case 5:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        while (true) {
                            ArrayList arrayList = ed6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((yc6) arrayList.get(i)).f) {
                                ed6Var5.b.j1(new kh(ed6Var5, i, (byte) 11));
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
                        eVar2.showDialog(xj.R(eVar2, null));
                        break;
                    case 11:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131743835, null));
                        break;
                    case 12:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131746458, null));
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
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(3);
                        ed6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        su8 su8Var = new su8();
                        su8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(su8Var);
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
        fz8Var126.h = "tg://settings/appearance/stickers-and-emoji/emoji";
        final byte b84 = 9;
        fz8 fz8Var127 = new fz8(609, fg6.L0(2131744011), "suggestAnimatedEmojiRow", fg6.L0(2131744456), fg6.L0(2131751154), R.drawable.input_smile, new Runnable() { // from class: dz8
            @Override // java.lang.Runnable
            public final void run() {
                byte b622 = b84;
                int i = 0;
                e eVar2 = eVar;
                switch (b622) {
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
                        eVar2.presentFragment(new d81());
                        return;
                    case 19:
                        eVar2.presentFragment(new d81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new d81());
                        return;
                    case 22:
                        eVar2.presentFragment(new d81());
                        return;
                    case 23:
                        eVar2.presentFragment(new eb3());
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
                    } else if (uic.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new im6(i));
                }
            }
        });
        fz8Var127.h = "tg://settings/appearance/stickers-and-emoji/emoji/suggest";
        final byte b85 = 20;
        fz8 fz8Var128 = new fz8(610, fg6.L0(2131750793), "featuredStickersHeaderRow", fg6.L0(2131744456), fg6.L0(2131751154), R.drawable.input_smile, new Runnable() { // from class: dz8
            @Override // java.lang.Runnable
            public final void run() {
                byte b622 = b85;
                int i = 0;
                e eVar2 = eVar;
                switch (b622) {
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
                        eVar2.presentFragment(new d81());
                        return;
                    case 19:
                        eVar2.presentFragment(new d81());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new d81());
                        return;
                    case 22:
                        eVar2.presentFragment(new d81());
                        return;
                    case 23:
                        eVar2.presentFragment(new eb3());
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
                    } else if (uic.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new im6(i));
                }
            }
        });
        fz8 fz8Var129 = new fz8(611, fg6.L0(2131751308), null, fg6.L0(2131744456), R.drawable.msg2_sticker, new ez8(eVar, (byte) 1));
        fz8Var129.h = "tg://settings/appearance/stickers-and-emoji/emoji/quick-reaction";
        fz8 fz8Var130 = new fz8(700, fg6.L0(2131750649), null, R.drawable.msg2_folder, new fx1(eVar, (byte) 16));
        fz8Var130.h = "tg://settings/folders";
        final byte b86 = 8;
        fz8 fz8Var131 = new fz8(701, fg6.L0(2131751674), "createFilterRow", fg6.L0(2131750649), R.drawable.msg2_folder, new Runnable() { // from class: yy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b86;
                e eVar2 = eVar;
                switch (b92) {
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
                        to9.o(0, eVar2);
                        break;
                    case 2:
                        to9.o(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 14:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new jwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        jwa jwaVar = new jwa();
                        jwaVar.s = (byte) 6;
                        jwaVar.g0();
                        eVar2.presentFragment(jwaVar);
                        break;
                    case 18:
                        jwa jwaVar2 = new jwa();
                        jwaVar2.s = (byte) 2;
                        jwaVar2.g0();
                        eVar2.presentFragment(jwaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        jwa jwaVar3 = new jwa();
                        jwaVar3.s = (byte) 1;
                        jwaVar3.g0();
                        eVar2.presentFragment(jwaVar3);
                        break;
                    case 21:
                        jwa jwaVar4 = new jwa();
                        jwaVar4.s = (byte) 4;
                        jwaVar4.g0();
                        eVar2.presentFragment(jwaVar4);
                        break;
                    case 22:
                        jwa jwaVar5 = new jwa();
                        jwaVar5.s = (byte) 3;
                        jwaVar5.g0();
                        eVar2.presentFragment(jwaVar5);
                        break;
                    case 23:
                        jwa jwaVar6 = new jwa();
                        jwaVar6.s = (byte) 10;
                        jwaVar6.g0();
                        eVar2.presentFragment(jwaVar6);
                        break;
                    case 24:
                        jwa jwaVar7 = new jwa();
                        jwaVar7.s = (byte) 11;
                        jwaVar7.g0();
                        eVar2.presentFragment(jwaVar7);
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
                        tr8 tr8Var = new tr8(eVar2, 0, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        break;
                }
            }
        });
        fz8Var131.h = "tg://settings/folders/create";
        if (F(currentAccount, -1)) {
            fz8Var5 = fz8Var131;
            fz8Var6 = fz8Var122;
            fz8Var7 = fz8Var124;
            final byte b87 = 19;
            fz8Var8 = fz8Var126;
            fz8Var9 = new fz8(800, fg6.L0(2131743826), R.drawable.msg_settings_premium, new Runnable() { // from class: yy8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b92 = b87;
                    e eVar2 = eVar;
                    switch (b92) {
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
                            to9.o(0, eVar2);
                            break;
                        case 2:
                            to9.o(1, eVar2);
                            break;
                        case 4:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 8:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 13:
                            eVar2.presentFragment(new jwa());
                            break;
                        case 14:
                            eVar2.presentFragment(new jwa());
                            break;
                        case 15:
                            eVar2.presentFragment(new jwa());
                            break;
                        case 16:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 17:
                            jwa jwaVar = new jwa();
                            jwaVar.s = (byte) 6;
                            jwaVar.g0();
                            eVar2.presentFragment(jwaVar);
                            break;
                        case 18:
                            jwa jwaVar2 = new jwa();
                            jwaVar2.s = (byte) 2;
                            jwaVar2.g0();
                            eVar2.presentFragment(jwaVar2);
                            break;
                        case 19:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            break;
                        case 20:
                            jwa jwaVar3 = new jwa();
                            jwaVar3.s = (byte) 1;
                            jwaVar3.g0();
                            eVar2.presentFragment(jwaVar3);
                            break;
                        case 21:
                            jwa jwaVar4 = new jwa();
                            jwaVar4.s = (byte) 4;
                            jwaVar4.g0();
                            eVar2.presentFragment(jwaVar4);
                            break;
                        case 22:
                            jwa jwaVar5 = new jwa();
                            jwaVar5.s = (byte) 3;
                            jwaVar5.g0();
                            eVar2.presentFragment(jwaVar5);
                            break;
                        case 23:
                            jwa jwaVar6 = new jwa();
                            jwaVar6.s = (byte) 10;
                            jwaVar6.g0();
                            eVar2.presentFragment(jwaVar6);
                            break;
                        case 24:
                            jwa jwaVar7 = new jwa();
                            jwaVar7.s = (byte) 11;
                            jwaVar7.g0();
                            eVar2.presentFragment(jwaVar7);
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
                            tr8 tr8Var = new tr8(eVar2, 0, false);
                            tr8Var.A0();
                            eVar2.showDialog(tr8Var);
                            break;
                    }
                }
            });
        } else {
            fz8Var5 = fz8Var131;
            fz8Var6 = fz8Var122;
            fz8Var7 = fz8Var124;
            fz8Var8 = fz8Var126;
            fz8Var9 = null;
        }
        if (F(currentAccount, 0)) {
            final byte b88 = 29;
            fz8Var10 = new fz8(801, fg6.L0(2131746675), fg6.L0(2131743826), R.drawable.msg_settings_premium, new Runnable() { // from class: yy8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b92 = b88;
                    e eVar2 = eVar;
                    switch (b92) {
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
                            to9.o(0, eVar2);
                            break;
                        case 2:
                            to9.o(1, eVar2);
                            break;
                        case 4:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 8:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 13:
                            eVar2.presentFragment(new jwa());
                            break;
                        case 14:
                            eVar2.presentFragment(new jwa());
                            break;
                        case 15:
                            eVar2.presentFragment(new jwa());
                            break;
                        case 16:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 17:
                            jwa jwaVar = new jwa();
                            jwaVar.s = (byte) 6;
                            jwaVar.g0();
                            eVar2.presentFragment(jwaVar);
                            break;
                        case 18:
                            jwa jwaVar2 = new jwa();
                            jwaVar2.s = (byte) 2;
                            jwaVar2.g0();
                            eVar2.presentFragment(jwaVar2);
                            break;
                        case 19:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            break;
                        case 20:
                            jwa jwaVar3 = new jwa();
                            jwaVar3.s = (byte) 1;
                            jwaVar3.g0();
                            eVar2.presentFragment(jwaVar3);
                            break;
                        case 21:
                            jwa jwaVar4 = new jwa();
                            jwaVar4.s = (byte) 4;
                            jwaVar4.g0();
                            eVar2.presentFragment(jwaVar4);
                            break;
                        case 22:
                            jwa jwaVar5 = new jwa();
                            jwaVar5.s = (byte) 3;
                            jwaVar5.g0();
                            eVar2.presentFragment(jwaVar5);
                            break;
                        case 23:
                            jwa jwaVar6 = new jwa();
                            jwaVar6.s = (byte) 10;
                            jwaVar6.g0();
                            eVar2.presentFragment(jwaVar6);
                            break;
                        case 24:
                            jwa jwaVar7 = new jwa();
                            jwaVar7.s = (byte) 11;
                            jwaVar7.g0();
                            eVar2.presentFragment(jwaVar7);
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
                            tr8 tr8Var = new tr8(eVar2, 0, false);
                            tr8Var.A0();
                            eVar2.showDialog(tr8Var);
                            break;
                    }
                }
            });
        } else {
            fz8Var10 = null;
        }
        if (F(currentAccount, 11)) {
            final byte b89 = 0;
            fz8Var11 = new fz8(802, fg6.L0(2131746684), fg6.L0(2131743826), R.drawable.msg_settings_premium, new Runnable() { // from class: az8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b89;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            tr8 tr8Var = new tr8(eVar2, 11, false);
                            tr8Var.A0();
                            eVar2.showDialog(tr8Var);
                            break;
                        case 1:
                            tr8 tr8Var2 = new tr8(eVar2, 1, false);
                            tr8Var2.A0();
                            eVar2.showDialog(tr8Var2);
                            break;
                        case 2:
                            tr8 tr8Var3 = new tr8(eVar2, 2, false);
                            tr8Var3.A0();
                            eVar2.showDialog(tr8Var3);
                            break;
                        case 3:
                            tr8 tr8Var4 = new tr8(eVar2, 8, false);
                            tr8Var4.A0();
                            eVar2.showDialog(tr8Var4);
                            break;
                        case 4:
                            tr8 tr8Var5 = new tr8(eVar2, 3, false);
                            tr8Var5.A0();
                            eVar2.showDialog(tr8Var5);
                            break;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 6:
                            tr8 tr8Var6 = new tr8(eVar2, 4, false);
                            tr8Var6.A0();
                            eVar2.showDialog(tr8Var6);
                            break;
                        case 7:
                            tr8 tr8Var7 = new tr8(eVar2, 5, false);
                            tr8Var7.A0();
                            eVar2.showDialog(tr8Var7);
                            break;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 9:
                            tr8 tr8Var8 = new tr8(eVar2, 9, false);
                            tr8Var8.A0();
                            eVar2.showDialog(tr8Var8);
                            break;
                        case 10:
                            tr8 tr8Var9 = new tr8(eVar2, 6, false);
                            tr8Var9.A0();
                            eVar2.showDialog(tr8Var9);
                            break;
                        case 11:
                            tr8 tr8Var10 = new tr8(eVar2, 7, false);
                            tr8Var10.A0();
                            eVar2.showDialog(tr8Var10);
                            break;
                        case 12:
                            tr8 tr8Var11 = new tr8(eVar2, 10, false);
                            tr8Var11.A0();
                            eVar2.showDialog(tr8Var11);
                            break;
                        case 13:
                            tr8 tr8Var12 = new tr8(eVar2, 12, false);
                            tr8Var12.A0();
                            eVar2.showDialog(tr8Var12);
                            break;
                        case 14:
                            eVar2.presentFragment(new ed6());
                            break;
                        case 15:
                            ed6 ed6Var = new ed6();
                            eVar2.presentFragment(ed6Var);
                            ed6Var.a0(3);
                            break;
                        case 16:
                            eVar2.presentFragment(new zs(0));
                            break;
                        case 17:
                            ed6 ed6Var2 = new ed6();
                            eVar2.presentFragment(ed6Var2);
                            ed6Var2.b0(3);
                            ed6Var2.a0(1);
                            break;
                        case 18:
                            ed6 ed6Var3 = new ed6();
                            eVar2.presentFragment(ed6Var3);
                            ed6Var3.b0(3);
                            ed6Var3.a0(2);
                            break;
                        case 19:
                            ed6 ed6Var4 = new ed6();
                            eVar2.presentFragment(ed6Var4);
                            ed6Var4.a0(28700);
                            break;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 21:
                            ed6 ed6Var5 = new ed6();
                            eVar2.presentFragment(ed6Var5);
                            ed6Var5.b0(28700);
                            ed6Var5.a0(16388);
                            break;
                        case 22:
                            ed6 ed6Var6 = new ed6();
                            eVar2.presentFragment(ed6Var6);
                            ed6Var6.b0(28700);
                            ed6Var6.a0(8200);
                            break;
                        case 23:
                            ed6 ed6Var7 = new ed6();
                            eVar2.presentFragment(ed6Var7);
                            ed6Var7.b0(28700);
                            ed6Var7.a0(4112);
                            break;
                        case 24:
                            ed6 ed6Var8 = new ed6();
                            eVar2.presentFragment(ed6Var8);
                            ed6Var8.a0(360928);
                            break;
                        case 25:
                            ed6 ed6Var9 = new ed6();
                            eVar2.presentFragment(ed6Var9);
                            ed6Var9.b0(360928);
                            ed6Var9.a0(32);
                            break;
                        case 26:
                            ed6 ed6Var10 = new ed6();
                            eVar2.presentFragment(ed6Var10);
                            ed6Var10.b0(360928);
                            ed6Var10.a0(64);
                            break;
                        case 27:
                            eVar2.presentFragment(new zs(1));
                            break;
                        case 28:
                            ed6 ed6Var11 = new ed6();
                            eVar2.presentFragment(ed6Var11);
                            ed6Var11.b0(360928);
                            ed6Var11.a0(128);
                            break;
                        default:
                            ed6 ed6Var12 = new ed6();
                            eVar2.presentFragment(ed6Var12);
                            ed6Var12.b0(360928);
                            ed6Var12.a0(256);
                            break;
                    }
                }
            });
        } else {
            fz8Var11 = null;
        }
        final byte b90 = 1;
        fz8 fz8Var132 = F(currentAccount, 1) ? new fz8(803, fg6.L0(2131746641), fg6.L0(2131743826), R.drawable.msg_settings_premium, new Runnable() { // from class: az8
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b90;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        tr8 tr8Var = new tr8(eVar2, 11, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        break;
                    case 1:
                        tr8 tr8Var2 = new tr8(eVar2, 1, false);
                        tr8Var2.A0();
                        eVar2.showDialog(tr8Var2);
                        break;
                    case 2:
                        tr8 tr8Var3 = new tr8(eVar2, 2, false);
                        tr8Var3.A0();
                        eVar2.showDialog(tr8Var3);
                        break;
                    case 3:
                        tr8 tr8Var4 = new tr8(eVar2, 8, false);
                        tr8Var4.A0();
                        eVar2.showDialog(tr8Var4);
                        break;
                    case 4:
                        tr8 tr8Var5 = new tr8(eVar2, 3, false);
                        tr8Var5.A0();
                        eVar2.showDialog(tr8Var5);
                        break;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 6:
                        tr8 tr8Var6 = new tr8(eVar2, 4, false);
                        tr8Var6.A0();
                        eVar2.showDialog(tr8Var6);
                        break;
                    case 7:
                        tr8 tr8Var7 = new tr8(eVar2, 5, false);
                        tr8Var7.A0();
                        eVar2.showDialog(tr8Var7);
                        break;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        tr8 tr8Var8 = new tr8(eVar2, 9, false);
                        tr8Var8.A0();
                        eVar2.showDialog(tr8Var8);
                        break;
                    case 10:
                        tr8 tr8Var9 = new tr8(eVar2, 6, false);
                        tr8Var9.A0();
                        eVar2.showDialog(tr8Var9);
                        break;
                    case 11:
                        tr8 tr8Var10 = new tr8(eVar2, 7, false);
                        tr8Var10.A0();
                        eVar2.showDialog(tr8Var10);
                        break;
                    case 12:
                        tr8 tr8Var11 = new tr8(eVar2, 10, false);
                        tr8Var11.A0();
                        eVar2.showDialog(tr8Var11);
                        break;
                    case 13:
                        tr8 tr8Var12 = new tr8(eVar2, 12, false);
                        tr8Var12.A0();
                        eVar2.showDialog(tr8Var12);
                        break;
                    case 14:
                        eVar2.presentFragment(new ed6());
                        break;
                    case 15:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.a0(3);
                        break;
                    case 16:
                        eVar2.presentFragment(new zs(0));
                        break;
                    case 17:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.b0(3);
                        ed6Var2.a0(1);
                        break;
                    case 18:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.b0(3);
                        ed6Var3.a0(2);
                        break;
                    case 19:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(28700);
                        break;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 21:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        ed6Var5.b0(28700);
                        ed6Var5.a0(16388);
                        break;
                    case 22:
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(28700);
                        ed6Var6.a0(8200);
                        break;
                    case 23:
                        ed6 ed6Var7 = new ed6();
                        eVar2.presentFragment(ed6Var7);
                        ed6Var7.b0(28700);
                        ed6Var7.a0(4112);
                        break;
                    case 24:
                        ed6 ed6Var8 = new ed6();
                        eVar2.presentFragment(ed6Var8);
                        ed6Var8.a0(360928);
                        break;
                    case 25:
                        ed6 ed6Var9 = new ed6();
                        eVar2.presentFragment(ed6Var9);
                        ed6Var9.b0(360928);
                        ed6Var9.a0(32);
                        break;
                    case 26:
                        ed6 ed6Var10 = new ed6();
                        eVar2.presentFragment(ed6Var10);
                        ed6Var10.b0(360928);
                        ed6Var10.a0(64);
                        break;
                    case 27:
                        eVar2.presentFragment(new zs(1));
                        break;
                    case 28:
                        ed6 ed6Var11 = new ed6();
                        eVar2.presentFragment(ed6Var11);
                        ed6Var11.b0(360928);
                        ed6Var11.a0(128);
                        break;
                    default:
                        ed6 ed6Var12 = new ed6();
                        eVar2.presentFragment(ed6Var12);
                        ed6Var12.b0(360928);
                        ed6Var12.a0(256);
                        break;
                }
            }
        }) : null;
        final byte b91 = 2;
        fz8 fz8Var133 = F(currentAccount, 2) ? new fz8(804, fg6.L0(2131746689), fg6.L0(2131743826), R.drawable.msg_settings_premium, new Runnable() { // from class: az8
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b91;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        tr8 tr8Var = new tr8(eVar2, 11, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        break;
                    case 1:
                        tr8 tr8Var2 = new tr8(eVar2, 1, false);
                        tr8Var2.A0();
                        eVar2.showDialog(tr8Var2);
                        break;
                    case 2:
                        tr8 tr8Var3 = new tr8(eVar2, 2, false);
                        tr8Var3.A0();
                        eVar2.showDialog(tr8Var3);
                        break;
                    case 3:
                        tr8 tr8Var4 = new tr8(eVar2, 8, false);
                        tr8Var4.A0();
                        eVar2.showDialog(tr8Var4);
                        break;
                    case 4:
                        tr8 tr8Var5 = new tr8(eVar2, 3, false);
                        tr8Var5.A0();
                        eVar2.showDialog(tr8Var5);
                        break;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 6:
                        tr8 tr8Var6 = new tr8(eVar2, 4, false);
                        tr8Var6.A0();
                        eVar2.showDialog(tr8Var6);
                        break;
                    case 7:
                        tr8 tr8Var7 = new tr8(eVar2, 5, false);
                        tr8Var7.A0();
                        eVar2.showDialog(tr8Var7);
                        break;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        tr8 tr8Var8 = new tr8(eVar2, 9, false);
                        tr8Var8.A0();
                        eVar2.showDialog(tr8Var8);
                        break;
                    case 10:
                        tr8 tr8Var9 = new tr8(eVar2, 6, false);
                        tr8Var9.A0();
                        eVar2.showDialog(tr8Var9);
                        break;
                    case 11:
                        tr8 tr8Var10 = new tr8(eVar2, 7, false);
                        tr8Var10.A0();
                        eVar2.showDialog(tr8Var10);
                        break;
                    case 12:
                        tr8 tr8Var11 = new tr8(eVar2, 10, false);
                        tr8Var11.A0();
                        eVar2.showDialog(tr8Var11);
                        break;
                    case 13:
                        tr8 tr8Var12 = new tr8(eVar2, 12, false);
                        tr8Var12.A0();
                        eVar2.showDialog(tr8Var12);
                        break;
                    case 14:
                        eVar2.presentFragment(new ed6());
                        break;
                    case 15:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.a0(3);
                        break;
                    case 16:
                        eVar2.presentFragment(new zs(0));
                        break;
                    case 17:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.b0(3);
                        ed6Var2.a0(1);
                        break;
                    case 18:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.b0(3);
                        ed6Var3.a0(2);
                        break;
                    case 19:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(28700);
                        break;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 21:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        ed6Var5.b0(28700);
                        ed6Var5.a0(16388);
                        break;
                    case 22:
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(28700);
                        ed6Var6.a0(8200);
                        break;
                    case 23:
                        ed6 ed6Var7 = new ed6();
                        eVar2.presentFragment(ed6Var7);
                        ed6Var7.b0(28700);
                        ed6Var7.a0(4112);
                        break;
                    case 24:
                        ed6 ed6Var8 = new ed6();
                        eVar2.presentFragment(ed6Var8);
                        ed6Var8.a0(360928);
                        break;
                    case 25:
                        ed6 ed6Var9 = new ed6();
                        eVar2.presentFragment(ed6Var9);
                        ed6Var9.b0(360928);
                        ed6Var9.a0(32);
                        break;
                    case 26:
                        ed6 ed6Var10 = new ed6();
                        eVar2.presentFragment(ed6Var10);
                        ed6Var10.b0(360928);
                        ed6Var10.a0(64);
                        break;
                    case 27:
                        eVar2.presentFragment(new zs(1));
                        break;
                    case 28:
                        ed6 ed6Var11 = new ed6();
                        eVar2.presentFragment(ed6Var11);
                        ed6Var11.b0(360928);
                        ed6Var11.a0(128);
                        break;
                    default:
                        ed6 ed6Var12 = new ed6();
                        eVar2.presentFragment(ed6Var12);
                        ed6Var12.b0(360928);
                        ed6Var12.a0(256);
                        break;
                }
            }
        }) : null;
        if (F(currentAccount, 8)) {
            final byte b92 = 3;
            fz8Var12 = new fz8(805, fg6.L0(2131746639), fg6.L0(2131743826), R.drawable.msg_settings_premium, new Runnable() { // from class: az8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b92;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            tr8 tr8Var = new tr8(eVar2, 11, false);
                            tr8Var.A0();
                            eVar2.showDialog(tr8Var);
                            break;
                        case 1:
                            tr8 tr8Var2 = new tr8(eVar2, 1, false);
                            tr8Var2.A0();
                            eVar2.showDialog(tr8Var2);
                            break;
                        case 2:
                            tr8 tr8Var3 = new tr8(eVar2, 2, false);
                            tr8Var3.A0();
                            eVar2.showDialog(tr8Var3);
                            break;
                        case 3:
                            tr8 tr8Var4 = new tr8(eVar2, 8, false);
                            tr8Var4.A0();
                            eVar2.showDialog(tr8Var4);
                            break;
                        case 4:
                            tr8 tr8Var5 = new tr8(eVar2, 3, false);
                            tr8Var5.A0();
                            eVar2.showDialog(tr8Var5);
                            break;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 6:
                            tr8 tr8Var6 = new tr8(eVar2, 4, false);
                            tr8Var6.A0();
                            eVar2.showDialog(tr8Var6);
                            break;
                        case 7:
                            tr8 tr8Var7 = new tr8(eVar2, 5, false);
                            tr8Var7.A0();
                            eVar2.showDialog(tr8Var7);
                            break;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 9:
                            tr8 tr8Var8 = new tr8(eVar2, 9, false);
                            tr8Var8.A0();
                            eVar2.showDialog(tr8Var8);
                            break;
                        case 10:
                            tr8 tr8Var9 = new tr8(eVar2, 6, false);
                            tr8Var9.A0();
                            eVar2.showDialog(tr8Var9);
                            break;
                        case 11:
                            tr8 tr8Var10 = new tr8(eVar2, 7, false);
                            tr8Var10.A0();
                            eVar2.showDialog(tr8Var10);
                            break;
                        case 12:
                            tr8 tr8Var11 = new tr8(eVar2, 10, false);
                            tr8Var11.A0();
                            eVar2.showDialog(tr8Var11);
                            break;
                        case 13:
                            tr8 tr8Var12 = new tr8(eVar2, 12, false);
                            tr8Var12.A0();
                            eVar2.showDialog(tr8Var12);
                            break;
                        case 14:
                            eVar2.presentFragment(new ed6());
                            break;
                        case 15:
                            ed6 ed6Var = new ed6();
                            eVar2.presentFragment(ed6Var);
                            ed6Var.a0(3);
                            break;
                        case 16:
                            eVar2.presentFragment(new zs(0));
                            break;
                        case 17:
                            ed6 ed6Var2 = new ed6();
                            eVar2.presentFragment(ed6Var2);
                            ed6Var2.b0(3);
                            ed6Var2.a0(1);
                            break;
                        case 18:
                            ed6 ed6Var3 = new ed6();
                            eVar2.presentFragment(ed6Var3);
                            ed6Var3.b0(3);
                            ed6Var3.a0(2);
                            break;
                        case 19:
                            ed6 ed6Var4 = new ed6();
                            eVar2.presentFragment(ed6Var4);
                            ed6Var4.a0(28700);
                            break;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 21:
                            ed6 ed6Var5 = new ed6();
                            eVar2.presentFragment(ed6Var5);
                            ed6Var5.b0(28700);
                            ed6Var5.a0(16388);
                            break;
                        case 22:
                            ed6 ed6Var6 = new ed6();
                            eVar2.presentFragment(ed6Var6);
                            ed6Var6.b0(28700);
                            ed6Var6.a0(8200);
                            break;
                        case 23:
                            ed6 ed6Var7 = new ed6();
                            eVar2.presentFragment(ed6Var7);
                            ed6Var7.b0(28700);
                            ed6Var7.a0(4112);
                            break;
                        case 24:
                            ed6 ed6Var8 = new ed6();
                            eVar2.presentFragment(ed6Var8);
                            ed6Var8.a0(360928);
                            break;
                        case 25:
                            ed6 ed6Var9 = new ed6();
                            eVar2.presentFragment(ed6Var9);
                            ed6Var9.b0(360928);
                            ed6Var9.a0(32);
                            break;
                        case 26:
                            ed6 ed6Var10 = new ed6();
                            eVar2.presentFragment(ed6Var10);
                            ed6Var10.b0(360928);
                            ed6Var10.a0(64);
                            break;
                        case 27:
                            eVar2.presentFragment(new zs(1));
                            break;
                        case 28:
                            ed6 ed6Var11 = new ed6();
                            eVar2.presentFragment(ed6Var11);
                            ed6Var11.b0(360928);
                            ed6Var11.a0(128);
                            break;
                        default:
                            ed6 ed6Var12 = new ed6();
                            eVar2.presentFragment(ed6Var12);
                            ed6Var12.b0(360928);
                            ed6Var12.a0(256);
                            break;
                    }
                }
            });
        } else {
            fz8Var12 = null;
        }
        if (F(currentAccount, 3)) {
            b = 4;
            fz8Var13 = new fz8(806, fg6.L0(2131746669), fg6.L0(2131743826), R.drawable.msg_settings_premium, new Runnable() { // from class: az8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            tr8 tr8Var = new tr8(eVar2, 11, false);
                            tr8Var.A0();
                            eVar2.showDialog(tr8Var);
                            break;
                        case 1:
                            tr8 tr8Var2 = new tr8(eVar2, 1, false);
                            tr8Var2.A0();
                            eVar2.showDialog(tr8Var2);
                            break;
                        case 2:
                            tr8 tr8Var3 = new tr8(eVar2, 2, false);
                            tr8Var3.A0();
                            eVar2.showDialog(tr8Var3);
                            break;
                        case 3:
                            tr8 tr8Var4 = new tr8(eVar2, 8, false);
                            tr8Var4.A0();
                            eVar2.showDialog(tr8Var4);
                            break;
                        case 4:
                            tr8 tr8Var5 = new tr8(eVar2, 3, false);
                            tr8Var5.A0();
                            eVar2.showDialog(tr8Var5);
                            break;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 6:
                            tr8 tr8Var6 = new tr8(eVar2, 4, false);
                            tr8Var6.A0();
                            eVar2.showDialog(tr8Var6);
                            break;
                        case 7:
                            tr8 tr8Var7 = new tr8(eVar2, 5, false);
                            tr8Var7.A0();
                            eVar2.showDialog(tr8Var7);
                            break;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 9:
                            tr8 tr8Var8 = new tr8(eVar2, 9, false);
                            tr8Var8.A0();
                            eVar2.showDialog(tr8Var8);
                            break;
                        case 10:
                            tr8 tr8Var9 = new tr8(eVar2, 6, false);
                            tr8Var9.A0();
                            eVar2.showDialog(tr8Var9);
                            break;
                        case 11:
                            tr8 tr8Var10 = new tr8(eVar2, 7, false);
                            tr8Var10.A0();
                            eVar2.showDialog(tr8Var10);
                            break;
                        case 12:
                            tr8 tr8Var11 = new tr8(eVar2, 10, false);
                            tr8Var11.A0();
                            eVar2.showDialog(tr8Var11);
                            break;
                        case 13:
                            tr8 tr8Var12 = new tr8(eVar2, 12, false);
                            tr8Var12.A0();
                            eVar2.showDialog(tr8Var12);
                            break;
                        case 14:
                            eVar2.presentFragment(new ed6());
                            break;
                        case 15:
                            ed6 ed6Var = new ed6();
                            eVar2.presentFragment(ed6Var);
                            ed6Var.a0(3);
                            break;
                        case 16:
                            eVar2.presentFragment(new zs(0));
                            break;
                        case 17:
                            ed6 ed6Var2 = new ed6();
                            eVar2.presentFragment(ed6Var2);
                            ed6Var2.b0(3);
                            ed6Var2.a0(1);
                            break;
                        case 18:
                            ed6 ed6Var3 = new ed6();
                            eVar2.presentFragment(ed6Var3);
                            ed6Var3.b0(3);
                            ed6Var3.a0(2);
                            break;
                        case 19:
                            ed6 ed6Var4 = new ed6();
                            eVar2.presentFragment(ed6Var4);
                            ed6Var4.a0(28700);
                            break;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 21:
                            ed6 ed6Var5 = new ed6();
                            eVar2.presentFragment(ed6Var5);
                            ed6Var5.b0(28700);
                            ed6Var5.a0(16388);
                            break;
                        case 22:
                            ed6 ed6Var6 = new ed6();
                            eVar2.presentFragment(ed6Var6);
                            ed6Var6.b0(28700);
                            ed6Var6.a0(8200);
                            break;
                        case 23:
                            ed6 ed6Var7 = new ed6();
                            eVar2.presentFragment(ed6Var7);
                            ed6Var7.b0(28700);
                            ed6Var7.a0(4112);
                            break;
                        case 24:
                            ed6 ed6Var8 = new ed6();
                            eVar2.presentFragment(ed6Var8);
                            ed6Var8.a0(360928);
                            break;
                        case 25:
                            ed6 ed6Var9 = new ed6();
                            eVar2.presentFragment(ed6Var9);
                            ed6Var9.b0(360928);
                            ed6Var9.a0(32);
                            break;
                        case 26:
                            ed6 ed6Var10 = new ed6();
                            eVar2.presentFragment(ed6Var10);
                            ed6Var10.b0(360928);
                            ed6Var10.a0(64);
                            break;
                        case 27:
                            eVar2.presentFragment(new zs(1));
                            break;
                        case 28:
                            ed6 ed6Var11 = new ed6();
                            eVar2.presentFragment(ed6Var11);
                            ed6Var11.b0(360928);
                            ed6Var11.a0(128);
                            break;
                        default:
                            ed6 ed6Var12 = new ed6();
                            eVar2.presentFragment(ed6Var12);
                            ed6Var12.b0(360928);
                            ed6Var12.a0(256);
                            break;
                    }
                }
            });
        } else {
            b = 4;
            fz8Var13 = null;
        }
        if (F(currentAccount, b)) {
            final byte b93 = 6;
            fz8Var14 = new fz8(807, fg6.L0(2131746660), fg6.L0(2131743826), R.drawable.msg_settings_premium, new Runnable() { // from class: az8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b93;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            tr8 tr8Var = new tr8(eVar2, 11, false);
                            tr8Var.A0();
                            eVar2.showDialog(tr8Var);
                            break;
                        case 1:
                            tr8 tr8Var2 = new tr8(eVar2, 1, false);
                            tr8Var2.A0();
                            eVar2.showDialog(tr8Var2);
                            break;
                        case 2:
                            tr8 tr8Var3 = new tr8(eVar2, 2, false);
                            tr8Var3.A0();
                            eVar2.showDialog(tr8Var3);
                            break;
                        case 3:
                            tr8 tr8Var4 = new tr8(eVar2, 8, false);
                            tr8Var4.A0();
                            eVar2.showDialog(tr8Var4);
                            break;
                        case 4:
                            tr8 tr8Var5 = new tr8(eVar2, 3, false);
                            tr8Var5.A0();
                            eVar2.showDialog(tr8Var5);
                            break;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 6:
                            tr8 tr8Var6 = new tr8(eVar2, 4, false);
                            tr8Var6.A0();
                            eVar2.showDialog(tr8Var6);
                            break;
                        case 7:
                            tr8 tr8Var7 = new tr8(eVar2, 5, false);
                            tr8Var7.A0();
                            eVar2.showDialog(tr8Var7);
                            break;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 9:
                            tr8 tr8Var8 = new tr8(eVar2, 9, false);
                            tr8Var8.A0();
                            eVar2.showDialog(tr8Var8);
                            break;
                        case 10:
                            tr8 tr8Var9 = new tr8(eVar2, 6, false);
                            tr8Var9.A0();
                            eVar2.showDialog(tr8Var9);
                            break;
                        case 11:
                            tr8 tr8Var10 = new tr8(eVar2, 7, false);
                            tr8Var10.A0();
                            eVar2.showDialog(tr8Var10);
                            break;
                        case 12:
                            tr8 tr8Var11 = new tr8(eVar2, 10, false);
                            tr8Var11.A0();
                            eVar2.showDialog(tr8Var11);
                            break;
                        case 13:
                            tr8 tr8Var12 = new tr8(eVar2, 12, false);
                            tr8Var12.A0();
                            eVar2.showDialog(tr8Var12);
                            break;
                        case 14:
                            eVar2.presentFragment(new ed6());
                            break;
                        case 15:
                            ed6 ed6Var = new ed6();
                            eVar2.presentFragment(ed6Var);
                            ed6Var.a0(3);
                            break;
                        case 16:
                            eVar2.presentFragment(new zs(0));
                            break;
                        case 17:
                            ed6 ed6Var2 = new ed6();
                            eVar2.presentFragment(ed6Var2);
                            ed6Var2.b0(3);
                            ed6Var2.a0(1);
                            break;
                        case 18:
                            ed6 ed6Var3 = new ed6();
                            eVar2.presentFragment(ed6Var3);
                            ed6Var3.b0(3);
                            ed6Var3.a0(2);
                            break;
                        case 19:
                            ed6 ed6Var4 = new ed6();
                            eVar2.presentFragment(ed6Var4);
                            ed6Var4.a0(28700);
                            break;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 21:
                            ed6 ed6Var5 = new ed6();
                            eVar2.presentFragment(ed6Var5);
                            ed6Var5.b0(28700);
                            ed6Var5.a0(16388);
                            break;
                        case 22:
                            ed6 ed6Var6 = new ed6();
                            eVar2.presentFragment(ed6Var6);
                            ed6Var6.b0(28700);
                            ed6Var6.a0(8200);
                            break;
                        case 23:
                            ed6 ed6Var7 = new ed6();
                            eVar2.presentFragment(ed6Var7);
                            ed6Var7.b0(28700);
                            ed6Var7.a0(4112);
                            break;
                        case 24:
                            ed6 ed6Var8 = new ed6();
                            eVar2.presentFragment(ed6Var8);
                            ed6Var8.a0(360928);
                            break;
                        case 25:
                            ed6 ed6Var9 = new ed6();
                            eVar2.presentFragment(ed6Var9);
                            ed6Var9.b0(360928);
                            ed6Var9.a0(32);
                            break;
                        case 26:
                            ed6 ed6Var10 = new ed6();
                            eVar2.presentFragment(ed6Var10);
                            ed6Var10.b0(360928);
                            ed6Var10.a0(64);
                            break;
                        case 27:
                            eVar2.presentFragment(new zs(1));
                            break;
                        case 28:
                            ed6 ed6Var11 = new ed6();
                            eVar2.presentFragment(ed6Var11);
                            ed6Var11.b0(360928);
                            ed6Var11.a0(128);
                            break;
                        default:
                            ed6 ed6Var12 = new ed6();
                            eVar2.presentFragment(ed6Var12);
                            ed6Var12.b0(360928);
                            ed6Var12.a0(256);
                            break;
                    }
                }
            });
        } else {
            fz8Var14 = null;
        }
        if (F(currentAccount, 5)) {
            final byte b94 = 7;
            fz8Var15 = new fz8(808, fg6.L0(2131746653), fg6.L0(2131743826), R.drawable.msg_settings_premium, new Runnable() { // from class: az8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b94;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            tr8 tr8Var = new tr8(eVar2, 11, false);
                            tr8Var.A0();
                            eVar2.showDialog(tr8Var);
                            break;
                        case 1:
                            tr8 tr8Var2 = new tr8(eVar2, 1, false);
                            tr8Var2.A0();
                            eVar2.showDialog(tr8Var2);
                            break;
                        case 2:
                            tr8 tr8Var3 = new tr8(eVar2, 2, false);
                            tr8Var3.A0();
                            eVar2.showDialog(tr8Var3);
                            break;
                        case 3:
                            tr8 tr8Var4 = new tr8(eVar2, 8, false);
                            tr8Var4.A0();
                            eVar2.showDialog(tr8Var4);
                            break;
                        case 4:
                            tr8 tr8Var5 = new tr8(eVar2, 3, false);
                            tr8Var5.A0();
                            eVar2.showDialog(tr8Var5);
                            break;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 6:
                            tr8 tr8Var6 = new tr8(eVar2, 4, false);
                            tr8Var6.A0();
                            eVar2.showDialog(tr8Var6);
                            break;
                        case 7:
                            tr8 tr8Var7 = new tr8(eVar2, 5, false);
                            tr8Var7.A0();
                            eVar2.showDialog(tr8Var7);
                            break;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 9:
                            tr8 tr8Var8 = new tr8(eVar2, 9, false);
                            tr8Var8.A0();
                            eVar2.showDialog(tr8Var8);
                            break;
                        case 10:
                            tr8 tr8Var9 = new tr8(eVar2, 6, false);
                            tr8Var9.A0();
                            eVar2.showDialog(tr8Var9);
                            break;
                        case 11:
                            tr8 tr8Var10 = new tr8(eVar2, 7, false);
                            tr8Var10.A0();
                            eVar2.showDialog(tr8Var10);
                            break;
                        case 12:
                            tr8 tr8Var11 = new tr8(eVar2, 10, false);
                            tr8Var11.A0();
                            eVar2.showDialog(tr8Var11);
                            break;
                        case 13:
                            tr8 tr8Var12 = new tr8(eVar2, 12, false);
                            tr8Var12.A0();
                            eVar2.showDialog(tr8Var12);
                            break;
                        case 14:
                            eVar2.presentFragment(new ed6());
                            break;
                        case 15:
                            ed6 ed6Var = new ed6();
                            eVar2.presentFragment(ed6Var);
                            ed6Var.a0(3);
                            break;
                        case 16:
                            eVar2.presentFragment(new zs(0));
                            break;
                        case 17:
                            ed6 ed6Var2 = new ed6();
                            eVar2.presentFragment(ed6Var2);
                            ed6Var2.b0(3);
                            ed6Var2.a0(1);
                            break;
                        case 18:
                            ed6 ed6Var3 = new ed6();
                            eVar2.presentFragment(ed6Var3);
                            ed6Var3.b0(3);
                            ed6Var3.a0(2);
                            break;
                        case 19:
                            ed6 ed6Var4 = new ed6();
                            eVar2.presentFragment(ed6Var4);
                            ed6Var4.a0(28700);
                            break;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 21:
                            ed6 ed6Var5 = new ed6();
                            eVar2.presentFragment(ed6Var5);
                            ed6Var5.b0(28700);
                            ed6Var5.a0(16388);
                            break;
                        case 22:
                            ed6 ed6Var6 = new ed6();
                            eVar2.presentFragment(ed6Var6);
                            ed6Var6.b0(28700);
                            ed6Var6.a0(8200);
                            break;
                        case 23:
                            ed6 ed6Var7 = new ed6();
                            eVar2.presentFragment(ed6Var7);
                            ed6Var7.b0(28700);
                            ed6Var7.a0(4112);
                            break;
                        case 24:
                            ed6 ed6Var8 = new ed6();
                            eVar2.presentFragment(ed6Var8);
                            ed6Var8.a0(360928);
                            break;
                        case 25:
                            ed6 ed6Var9 = new ed6();
                            eVar2.presentFragment(ed6Var9);
                            ed6Var9.b0(360928);
                            ed6Var9.a0(32);
                            break;
                        case 26:
                            ed6 ed6Var10 = new ed6();
                            eVar2.presentFragment(ed6Var10);
                            ed6Var10.b0(360928);
                            ed6Var10.a0(64);
                            break;
                        case 27:
                            eVar2.presentFragment(new zs(1));
                            break;
                        case 28:
                            ed6 ed6Var11 = new ed6();
                            eVar2.presentFragment(ed6Var11);
                            ed6Var11.b0(360928);
                            ed6Var11.a0(128);
                            break;
                        default:
                            ed6 ed6Var12 = new ed6();
                            eVar2.presentFragment(ed6Var12);
                            ed6Var12.b0(360928);
                            ed6Var12.a0(256);
                            break;
                    }
                }
            });
        } else {
            fz8Var15 = null;
        }
        if (F(currentAccount, 9)) {
            final byte b95 = 9;
            fz8Var16 = new fz8(809, fg6.L0(2131746702), fg6.L0(2131743826), R.drawable.msg_settings_premium, new Runnable() { // from class: az8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b95;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            tr8 tr8Var = new tr8(eVar2, 11, false);
                            tr8Var.A0();
                            eVar2.showDialog(tr8Var);
                            break;
                        case 1:
                            tr8 tr8Var2 = new tr8(eVar2, 1, false);
                            tr8Var2.A0();
                            eVar2.showDialog(tr8Var2);
                            break;
                        case 2:
                            tr8 tr8Var3 = new tr8(eVar2, 2, false);
                            tr8Var3.A0();
                            eVar2.showDialog(tr8Var3);
                            break;
                        case 3:
                            tr8 tr8Var4 = new tr8(eVar2, 8, false);
                            tr8Var4.A0();
                            eVar2.showDialog(tr8Var4);
                            break;
                        case 4:
                            tr8 tr8Var5 = new tr8(eVar2, 3, false);
                            tr8Var5.A0();
                            eVar2.showDialog(tr8Var5);
                            break;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 6:
                            tr8 tr8Var6 = new tr8(eVar2, 4, false);
                            tr8Var6.A0();
                            eVar2.showDialog(tr8Var6);
                            break;
                        case 7:
                            tr8 tr8Var7 = new tr8(eVar2, 5, false);
                            tr8Var7.A0();
                            eVar2.showDialog(tr8Var7);
                            break;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 9:
                            tr8 tr8Var8 = new tr8(eVar2, 9, false);
                            tr8Var8.A0();
                            eVar2.showDialog(tr8Var8);
                            break;
                        case 10:
                            tr8 tr8Var9 = new tr8(eVar2, 6, false);
                            tr8Var9.A0();
                            eVar2.showDialog(tr8Var9);
                            break;
                        case 11:
                            tr8 tr8Var10 = new tr8(eVar2, 7, false);
                            tr8Var10.A0();
                            eVar2.showDialog(tr8Var10);
                            break;
                        case 12:
                            tr8 tr8Var11 = new tr8(eVar2, 10, false);
                            tr8Var11.A0();
                            eVar2.showDialog(tr8Var11);
                            break;
                        case 13:
                            tr8 tr8Var12 = new tr8(eVar2, 12, false);
                            tr8Var12.A0();
                            eVar2.showDialog(tr8Var12);
                            break;
                        case 14:
                            eVar2.presentFragment(new ed6());
                            break;
                        case 15:
                            ed6 ed6Var = new ed6();
                            eVar2.presentFragment(ed6Var);
                            ed6Var.a0(3);
                            break;
                        case 16:
                            eVar2.presentFragment(new zs(0));
                            break;
                        case 17:
                            ed6 ed6Var2 = new ed6();
                            eVar2.presentFragment(ed6Var2);
                            ed6Var2.b0(3);
                            ed6Var2.a0(1);
                            break;
                        case 18:
                            ed6 ed6Var3 = new ed6();
                            eVar2.presentFragment(ed6Var3);
                            ed6Var3.b0(3);
                            ed6Var3.a0(2);
                            break;
                        case 19:
                            ed6 ed6Var4 = new ed6();
                            eVar2.presentFragment(ed6Var4);
                            ed6Var4.a0(28700);
                            break;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 21:
                            ed6 ed6Var5 = new ed6();
                            eVar2.presentFragment(ed6Var5);
                            ed6Var5.b0(28700);
                            ed6Var5.a0(16388);
                            break;
                        case 22:
                            ed6 ed6Var6 = new ed6();
                            eVar2.presentFragment(ed6Var6);
                            ed6Var6.b0(28700);
                            ed6Var6.a0(8200);
                            break;
                        case 23:
                            ed6 ed6Var7 = new ed6();
                            eVar2.presentFragment(ed6Var7);
                            ed6Var7.b0(28700);
                            ed6Var7.a0(4112);
                            break;
                        case 24:
                            ed6 ed6Var8 = new ed6();
                            eVar2.presentFragment(ed6Var8);
                            ed6Var8.a0(360928);
                            break;
                        case 25:
                            ed6 ed6Var9 = new ed6();
                            eVar2.presentFragment(ed6Var9);
                            ed6Var9.b0(360928);
                            ed6Var9.a0(32);
                            break;
                        case 26:
                            ed6 ed6Var10 = new ed6();
                            eVar2.presentFragment(ed6Var10);
                            ed6Var10.b0(360928);
                            ed6Var10.a0(64);
                            break;
                        case 27:
                            eVar2.presentFragment(new zs(1));
                            break;
                        case 28:
                            ed6 ed6Var11 = new ed6();
                            eVar2.presentFragment(ed6Var11);
                            ed6Var11.b0(360928);
                            ed6Var11.a0(128);
                            break;
                        default:
                            ed6 ed6Var12 = new ed6();
                            eVar2.presentFragment(ed6Var12);
                            ed6Var12.b0(360928);
                            ed6Var12.a0(256);
                            break;
                    }
                }
            });
        } else {
            fz8Var16 = null;
        }
        if (F(currentAccount, 6)) {
            final byte b96 = 10;
            fz8Var17 = new fz8(810, fg6.L0(2131746664), fg6.L0(2131743826), R.drawable.msg_settings_premium, new Runnable() { // from class: az8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b96;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            tr8 tr8Var = new tr8(eVar2, 11, false);
                            tr8Var.A0();
                            eVar2.showDialog(tr8Var);
                            break;
                        case 1:
                            tr8 tr8Var2 = new tr8(eVar2, 1, false);
                            tr8Var2.A0();
                            eVar2.showDialog(tr8Var2);
                            break;
                        case 2:
                            tr8 tr8Var3 = new tr8(eVar2, 2, false);
                            tr8Var3.A0();
                            eVar2.showDialog(tr8Var3);
                            break;
                        case 3:
                            tr8 tr8Var4 = new tr8(eVar2, 8, false);
                            tr8Var4.A0();
                            eVar2.showDialog(tr8Var4);
                            break;
                        case 4:
                            tr8 tr8Var5 = new tr8(eVar2, 3, false);
                            tr8Var5.A0();
                            eVar2.showDialog(tr8Var5);
                            break;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 6:
                            tr8 tr8Var6 = new tr8(eVar2, 4, false);
                            tr8Var6.A0();
                            eVar2.showDialog(tr8Var6);
                            break;
                        case 7:
                            tr8 tr8Var7 = new tr8(eVar2, 5, false);
                            tr8Var7.A0();
                            eVar2.showDialog(tr8Var7);
                            break;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 9:
                            tr8 tr8Var8 = new tr8(eVar2, 9, false);
                            tr8Var8.A0();
                            eVar2.showDialog(tr8Var8);
                            break;
                        case 10:
                            tr8 tr8Var9 = new tr8(eVar2, 6, false);
                            tr8Var9.A0();
                            eVar2.showDialog(tr8Var9);
                            break;
                        case 11:
                            tr8 tr8Var10 = new tr8(eVar2, 7, false);
                            tr8Var10.A0();
                            eVar2.showDialog(tr8Var10);
                            break;
                        case 12:
                            tr8 tr8Var11 = new tr8(eVar2, 10, false);
                            tr8Var11.A0();
                            eVar2.showDialog(tr8Var11);
                            break;
                        case 13:
                            tr8 tr8Var12 = new tr8(eVar2, 12, false);
                            tr8Var12.A0();
                            eVar2.showDialog(tr8Var12);
                            break;
                        case 14:
                            eVar2.presentFragment(new ed6());
                            break;
                        case 15:
                            ed6 ed6Var = new ed6();
                            eVar2.presentFragment(ed6Var);
                            ed6Var.a0(3);
                            break;
                        case 16:
                            eVar2.presentFragment(new zs(0));
                            break;
                        case 17:
                            ed6 ed6Var2 = new ed6();
                            eVar2.presentFragment(ed6Var2);
                            ed6Var2.b0(3);
                            ed6Var2.a0(1);
                            break;
                        case 18:
                            ed6 ed6Var3 = new ed6();
                            eVar2.presentFragment(ed6Var3);
                            ed6Var3.b0(3);
                            ed6Var3.a0(2);
                            break;
                        case 19:
                            ed6 ed6Var4 = new ed6();
                            eVar2.presentFragment(ed6Var4);
                            ed6Var4.a0(28700);
                            break;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 21:
                            ed6 ed6Var5 = new ed6();
                            eVar2.presentFragment(ed6Var5);
                            ed6Var5.b0(28700);
                            ed6Var5.a0(16388);
                            break;
                        case 22:
                            ed6 ed6Var6 = new ed6();
                            eVar2.presentFragment(ed6Var6);
                            ed6Var6.b0(28700);
                            ed6Var6.a0(8200);
                            break;
                        case 23:
                            ed6 ed6Var7 = new ed6();
                            eVar2.presentFragment(ed6Var7);
                            ed6Var7.b0(28700);
                            ed6Var7.a0(4112);
                            break;
                        case 24:
                            ed6 ed6Var8 = new ed6();
                            eVar2.presentFragment(ed6Var8);
                            ed6Var8.a0(360928);
                            break;
                        case 25:
                            ed6 ed6Var9 = new ed6();
                            eVar2.presentFragment(ed6Var9);
                            ed6Var9.b0(360928);
                            ed6Var9.a0(32);
                            break;
                        case 26:
                            ed6 ed6Var10 = new ed6();
                            eVar2.presentFragment(ed6Var10);
                            ed6Var10.b0(360928);
                            ed6Var10.a0(64);
                            break;
                        case 27:
                            eVar2.presentFragment(new zs(1));
                            break;
                        case 28:
                            ed6 ed6Var11 = new ed6();
                            eVar2.presentFragment(ed6Var11);
                            ed6Var11.b0(360928);
                            ed6Var11.a0(128);
                            break;
                        default:
                            ed6 ed6Var12 = new ed6();
                            eVar2.presentFragment(ed6Var12);
                            ed6Var12.b0(360928);
                            ed6Var12.a0(256);
                            break;
                    }
                }
            });
        } else {
            fz8Var17 = null;
        }
        if (F(currentAccount, 7)) {
            final byte b97 = 11;
            fz8Var18 = new fz8(811, fg6.L0(2131746699), fg6.L0(2131743826), R.drawable.msg_settings_premium, new Runnable() { // from class: az8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b97;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            tr8 tr8Var = new tr8(eVar2, 11, false);
                            tr8Var.A0();
                            eVar2.showDialog(tr8Var);
                            break;
                        case 1:
                            tr8 tr8Var2 = new tr8(eVar2, 1, false);
                            tr8Var2.A0();
                            eVar2.showDialog(tr8Var2);
                            break;
                        case 2:
                            tr8 tr8Var3 = new tr8(eVar2, 2, false);
                            tr8Var3.A0();
                            eVar2.showDialog(tr8Var3);
                            break;
                        case 3:
                            tr8 tr8Var4 = new tr8(eVar2, 8, false);
                            tr8Var4.A0();
                            eVar2.showDialog(tr8Var4);
                            break;
                        case 4:
                            tr8 tr8Var5 = new tr8(eVar2, 3, false);
                            tr8Var5.A0();
                            eVar2.showDialog(tr8Var5);
                            break;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 6:
                            tr8 tr8Var6 = new tr8(eVar2, 4, false);
                            tr8Var6.A0();
                            eVar2.showDialog(tr8Var6);
                            break;
                        case 7:
                            tr8 tr8Var7 = new tr8(eVar2, 5, false);
                            tr8Var7.A0();
                            eVar2.showDialog(tr8Var7);
                            break;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 9:
                            tr8 tr8Var8 = new tr8(eVar2, 9, false);
                            tr8Var8.A0();
                            eVar2.showDialog(tr8Var8);
                            break;
                        case 10:
                            tr8 tr8Var9 = new tr8(eVar2, 6, false);
                            tr8Var9.A0();
                            eVar2.showDialog(tr8Var9);
                            break;
                        case 11:
                            tr8 tr8Var10 = new tr8(eVar2, 7, false);
                            tr8Var10.A0();
                            eVar2.showDialog(tr8Var10);
                            break;
                        case 12:
                            tr8 tr8Var11 = new tr8(eVar2, 10, false);
                            tr8Var11.A0();
                            eVar2.showDialog(tr8Var11);
                            break;
                        case 13:
                            tr8 tr8Var12 = new tr8(eVar2, 12, false);
                            tr8Var12.A0();
                            eVar2.showDialog(tr8Var12);
                            break;
                        case 14:
                            eVar2.presentFragment(new ed6());
                            break;
                        case 15:
                            ed6 ed6Var = new ed6();
                            eVar2.presentFragment(ed6Var);
                            ed6Var.a0(3);
                            break;
                        case 16:
                            eVar2.presentFragment(new zs(0));
                            break;
                        case 17:
                            ed6 ed6Var2 = new ed6();
                            eVar2.presentFragment(ed6Var2);
                            ed6Var2.b0(3);
                            ed6Var2.a0(1);
                            break;
                        case 18:
                            ed6 ed6Var3 = new ed6();
                            eVar2.presentFragment(ed6Var3);
                            ed6Var3.b0(3);
                            ed6Var3.a0(2);
                            break;
                        case 19:
                            ed6 ed6Var4 = new ed6();
                            eVar2.presentFragment(ed6Var4);
                            ed6Var4.a0(28700);
                            break;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 21:
                            ed6 ed6Var5 = new ed6();
                            eVar2.presentFragment(ed6Var5);
                            ed6Var5.b0(28700);
                            ed6Var5.a0(16388);
                            break;
                        case 22:
                            ed6 ed6Var6 = new ed6();
                            eVar2.presentFragment(ed6Var6);
                            ed6Var6.b0(28700);
                            ed6Var6.a0(8200);
                            break;
                        case 23:
                            ed6 ed6Var7 = new ed6();
                            eVar2.presentFragment(ed6Var7);
                            ed6Var7.b0(28700);
                            ed6Var7.a0(4112);
                            break;
                        case 24:
                            ed6 ed6Var8 = new ed6();
                            eVar2.presentFragment(ed6Var8);
                            ed6Var8.a0(360928);
                            break;
                        case 25:
                            ed6 ed6Var9 = new ed6();
                            eVar2.presentFragment(ed6Var9);
                            ed6Var9.b0(360928);
                            ed6Var9.a0(32);
                            break;
                        case 26:
                            ed6 ed6Var10 = new ed6();
                            eVar2.presentFragment(ed6Var10);
                            ed6Var10.b0(360928);
                            ed6Var10.a0(64);
                            break;
                        case 27:
                            eVar2.presentFragment(new zs(1));
                            break;
                        case 28:
                            ed6 ed6Var11 = new ed6();
                            eVar2.presentFragment(ed6Var11);
                            ed6Var11.b0(360928);
                            ed6Var11.a0(128);
                            break;
                        default:
                            ed6 ed6Var12 = new ed6();
                            eVar2.presentFragment(ed6Var12);
                            ed6Var12.b0(360928);
                            ed6Var12.a0(256);
                            break;
                    }
                }
            });
        } else {
            fz8Var18 = null;
        }
        if (F(currentAccount, 10)) {
            b2 = 12;
            fz8Var19 = new fz8(812, fg6.L0(2131746697), fg6.L0(2131743826), R.drawable.msg_settings_premium, new Runnable() { // from class: az8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b2;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            tr8 tr8Var = new tr8(eVar2, 11, false);
                            tr8Var.A0();
                            eVar2.showDialog(tr8Var);
                            break;
                        case 1:
                            tr8 tr8Var2 = new tr8(eVar2, 1, false);
                            tr8Var2.A0();
                            eVar2.showDialog(tr8Var2);
                            break;
                        case 2:
                            tr8 tr8Var3 = new tr8(eVar2, 2, false);
                            tr8Var3.A0();
                            eVar2.showDialog(tr8Var3);
                            break;
                        case 3:
                            tr8 tr8Var4 = new tr8(eVar2, 8, false);
                            tr8Var4.A0();
                            eVar2.showDialog(tr8Var4);
                            break;
                        case 4:
                            tr8 tr8Var5 = new tr8(eVar2, 3, false);
                            tr8Var5.A0();
                            eVar2.showDialog(tr8Var5);
                            break;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 6:
                            tr8 tr8Var6 = new tr8(eVar2, 4, false);
                            tr8Var6.A0();
                            eVar2.showDialog(tr8Var6);
                            break;
                        case 7:
                            tr8 tr8Var7 = new tr8(eVar2, 5, false);
                            tr8Var7.A0();
                            eVar2.showDialog(tr8Var7);
                            break;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 9:
                            tr8 tr8Var8 = new tr8(eVar2, 9, false);
                            tr8Var8.A0();
                            eVar2.showDialog(tr8Var8);
                            break;
                        case 10:
                            tr8 tr8Var9 = new tr8(eVar2, 6, false);
                            tr8Var9.A0();
                            eVar2.showDialog(tr8Var9);
                            break;
                        case 11:
                            tr8 tr8Var10 = new tr8(eVar2, 7, false);
                            tr8Var10.A0();
                            eVar2.showDialog(tr8Var10);
                            break;
                        case 12:
                            tr8 tr8Var11 = new tr8(eVar2, 10, false);
                            tr8Var11.A0();
                            eVar2.showDialog(tr8Var11);
                            break;
                        case 13:
                            tr8 tr8Var12 = new tr8(eVar2, 12, false);
                            tr8Var12.A0();
                            eVar2.showDialog(tr8Var12);
                            break;
                        case 14:
                            eVar2.presentFragment(new ed6());
                            break;
                        case 15:
                            ed6 ed6Var = new ed6();
                            eVar2.presentFragment(ed6Var);
                            ed6Var.a0(3);
                            break;
                        case 16:
                            eVar2.presentFragment(new zs(0));
                            break;
                        case 17:
                            ed6 ed6Var2 = new ed6();
                            eVar2.presentFragment(ed6Var2);
                            ed6Var2.b0(3);
                            ed6Var2.a0(1);
                            break;
                        case 18:
                            ed6 ed6Var3 = new ed6();
                            eVar2.presentFragment(ed6Var3);
                            ed6Var3.b0(3);
                            ed6Var3.a0(2);
                            break;
                        case 19:
                            ed6 ed6Var4 = new ed6();
                            eVar2.presentFragment(ed6Var4);
                            ed6Var4.a0(28700);
                            break;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 21:
                            ed6 ed6Var5 = new ed6();
                            eVar2.presentFragment(ed6Var5);
                            ed6Var5.b0(28700);
                            ed6Var5.a0(16388);
                            break;
                        case 22:
                            ed6 ed6Var6 = new ed6();
                            eVar2.presentFragment(ed6Var6);
                            ed6Var6.b0(28700);
                            ed6Var6.a0(8200);
                            break;
                        case 23:
                            ed6 ed6Var7 = new ed6();
                            eVar2.presentFragment(ed6Var7);
                            ed6Var7.b0(28700);
                            ed6Var7.a0(4112);
                            break;
                        case 24:
                            ed6 ed6Var8 = new ed6();
                            eVar2.presentFragment(ed6Var8);
                            ed6Var8.a0(360928);
                            break;
                        case 25:
                            ed6 ed6Var9 = new ed6();
                            eVar2.presentFragment(ed6Var9);
                            ed6Var9.b0(360928);
                            ed6Var9.a0(32);
                            break;
                        case 26:
                            ed6 ed6Var10 = new ed6();
                            eVar2.presentFragment(ed6Var10);
                            ed6Var10.b0(360928);
                            ed6Var10.a0(64);
                            break;
                        case 27:
                            eVar2.presentFragment(new zs(1));
                            break;
                        case 28:
                            ed6 ed6Var11 = new ed6();
                            eVar2.presentFragment(ed6Var11);
                            ed6Var11.b0(360928);
                            ed6Var11.a0(128);
                            break;
                        default:
                            ed6 ed6Var12 = new ed6();
                            eVar2.presentFragment(ed6Var12);
                            ed6Var12.b0(360928);
                            ed6Var12.a0(256);
                            break;
                    }
                }
            });
        } else {
            b2 = 12;
            fz8Var19 = null;
        }
        if (F(currentAccount, b2)) {
            final byte b98 = 13;
            fz8Var20 = new fz8(813, fg6.L0(2131746681), fg6.L0(2131743826), R.drawable.msg_settings_premium, new Runnable() { // from class: az8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b98;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            tr8 tr8Var = new tr8(eVar2, 11, false);
                            tr8Var.A0();
                            eVar2.showDialog(tr8Var);
                            break;
                        case 1:
                            tr8 tr8Var2 = new tr8(eVar2, 1, false);
                            tr8Var2.A0();
                            eVar2.showDialog(tr8Var2);
                            break;
                        case 2:
                            tr8 tr8Var3 = new tr8(eVar2, 2, false);
                            tr8Var3.A0();
                            eVar2.showDialog(tr8Var3);
                            break;
                        case 3:
                            tr8 tr8Var4 = new tr8(eVar2, 8, false);
                            tr8Var4.A0();
                            eVar2.showDialog(tr8Var4);
                            break;
                        case 4:
                            tr8 tr8Var5 = new tr8(eVar2, 3, false);
                            tr8Var5.A0();
                            eVar2.showDialog(tr8Var5);
                            break;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 6:
                            tr8 tr8Var6 = new tr8(eVar2, 4, false);
                            tr8Var6.A0();
                            eVar2.showDialog(tr8Var6);
                            break;
                        case 7:
                            tr8 tr8Var7 = new tr8(eVar2, 5, false);
                            tr8Var7.A0();
                            eVar2.showDialog(tr8Var7);
                            break;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 9:
                            tr8 tr8Var8 = new tr8(eVar2, 9, false);
                            tr8Var8.A0();
                            eVar2.showDialog(tr8Var8);
                            break;
                        case 10:
                            tr8 tr8Var9 = new tr8(eVar2, 6, false);
                            tr8Var9.A0();
                            eVar2.showDialog(tr8Var9);
                            break;
                        case 11:
                            tr8 tr8Var10 = new tr8(eVar2, 7, false);
                            tr8Var10.A0();
                            eVar2.showDialog(tr8Var10);
                            break;
                        case 12:
                            tr8 tr8Var11 = new tr8(eVar2, 10, false);
                            tr8Var11.A0();
                            eVar2.showDialog(tr8Var11);
                            break;
                        case 13:
                            tr8 tr8Var12 = new tr8(eVar2, 12, false);
                            tr8Var12.A0();
                            eVar2.showDialog(tr8Var12);
                            break;
                        case 14:
                            eVar2.presentFragment(new ed6());
                            break;
                        case 15:
                            ed6 ed6Var = new ed6();
                            eVar2.presentFragment(ed6Var);
                            ed6Var.a0(3);
                            break;
                        case 16:
                            eVar2.presentFragment(new zs(0));
                            break;
                        case 17:
                            ed6 ed6Var2 = new ed6();
                            eVar2.presentFragment(ed6Var2);
                            ed6Var2.b0(3);
                            ed6Var2.a0(1);
                            break;
                        case 18:
                            ed6 ed6Var3 = new ed6();
                            eVar2.presentFragment(ed6Var3);
                            ed6Var3.b0(3);
                            ed6Var3.a0(2);
                            break;
                        case 19:
                            ed6 ed6Var4 = new ed6();
                            eVar2.presentFragment(ed6Var4);
                            ed6Var4.a0(28700);
                            break;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 21:
                            ed6 ed6Var5 = new ed6();
                            eVar2.presentFragment(ed6Var5);
                            ed6Var5.b0(28700);
                            ed6Var5.a0(16388);
                            break;
                        case 22:
                            ed6 ed6Var6 = new ed6();
                            eVar2.presentFragment(ed6Var6);
                            ed6Var6.b0(28700);
                            ed6Var6.a0(8200);
                            break;
                        case 23:
                            ed6 ed6Var7 = new ed6();
                            eVar2.presentFragment(ed6Var7);
                            ed6Var7.b0(28700);
                            ed6Var7.a0(4112);
                            break;
                        case 24:
                            ed6 ed6Var8 = new ed6();
                            eVar2.presentFragment(ed6Var8);
                            ed6Var8.a0(360928);
                            break;
                        case 25:
                            ed6 ed6Var9 = new ed6();
                            eVar2.presentFragment(ed6Var9);
                            ed6Var9.b0(360928);
                            ed6Var9.a0(32);
                            break;
                        case 26:
                            ed6 ed6Var10 = new ed6();
                            eVar2.presentFragment(ed6Var10);
                            ed6Var10.b0(360928);
                            ed6Var10.a0(64);
                            break;
                        case 27:
                            eVar2.presentFragment(new zs(1));
                            break;
                        case 28:
                            ed6 ed6Var11 = new ed6();
                            eVar2.presentFragment(ed6Var11);
                            ed6Var11.b0(360928);
                            ed6Var11.a0(128);
                            break;
                        default:
                            ed6 ed6Var12 = new ed6();
                            eVar2.presentFragment(ed6Var12);
                            ed6Var12.b0(360928);
                            ed6Var12.a0(256);
                            break;
                    }
                }
            });
        } else {
            fz8Var20 = null;
        }
        final byte b99 = 14;
        fz8 fz8Var134 = new fz8(900, fg6.L0(2131746743), null, R.drawable.msg2_battery, new Runnable() { // from class: az8
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b99;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        tr8 tr8Var = new tr8(eVar2, 11, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        break;
                    case 1:
                        tr8 tr8Var2 = new tr8(eVar2, 1, false);
                        tr8Var2.A0();
                        eVar2.showDialog(tr8Var2);
                        break;
                    case 2:
                        tr8 tr8Var3 = new tr8(eVar2, 2, false);
                        tr8Var3.A0();
                        eVar2.showDialog(tr8Var3);
                        break;
                    case 3:
                        tr8 tr8Var4 = new tr8(eVar2, 8, false);
                        tr8Var4.A0();
                        eVar2.showDialog(tr8Var4);
                        break;
                    case 4:
                        tr8 tr8Var5 = new tr8(eVar2, 3, false);
                        tr8Var5.A0();
                        eVar2.showDialog(tr8Var5);
                        break;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 6:
                        tr8 tr8Var6 = new tr8(eVar2, 4, false);
                        tr8Var6.A0();
                        eVar2.showDialog(tr8Var6);
                        break;
                    case 7:
                        tr8 tr8Var7 = new tr8(eVar2, 5, false);
                        tr8Var7.A0();
                        eVar2.showDialog(tr8Var7);
                        break;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        tr8 tr8Var8 = new tr8(eVar2, 9, false);
                        tr8Var8.A0();
                        eVar2.showDialog(tr8Var8);
                        break;
                    case 10:
                        tr8 tr8Var9 = new tr8(eVar2, 6, false);
                        tr8Var9.A0();
                        eVar2.showDialog(tr8Var9);
                        break;
                    case 11:
                        tr8 tr8Var10 = new tr8(eVar2, 7, false);
                        tr8Var10.A0();
                        eVar2.showDialog(tr8Var10);
                        break;
                    case 12:
                        tr8 tr8Var11 = new tr8(eVar2, 10, false);
                        tr8Var11.A0();
                        eVar2.showDialog(tr8Var11);
                        break;
                    case 13:
                        tr8 tr8Var12 = new tr8(eVar2, 12, false);
                        tr8Var12.A0();
                        eVar2.showDialog(tr8Var12);
                        break;
                    case 14:
                        eVar2.presentFragment(new ed6());
                        break;
                    case 15:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.a0(3);
                        break;
                    case 16:
                        eVar2.presentFragment(new zs(0));
                        break;
                    case 17:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.b0(3);
                        ed6Var2.a0(1);
                        break;
                    case 18:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.b0(3);
                        ed6Var3.a0(2);
                        break;
                    case 19:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(28700);
                        break;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 21:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        ed6Var5.b0(28700);
                        ed6Var5.a0(16388);
                        break;
                    case 22:
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(28700);
                        ed6Var6.a0(8200);
                        break;
                    case 23:
                        ed6 ed6Var7 = new ed6();
                        eVar2.presentFragment(ed6Var7);
                        ed6Var7.b0(28700);
                        ed6Var7.a0(4112);
                        break;
                    case 24:
                        ed6 ed6Var8 = new ed6();
                        eVar2.presentFragment(ed6Var8);
                        ed6Var8.a0(360928);
                        break;
                    case 25:
                        ed6 ed6Var9 = new ed6();
                        eVar2.presentFragment(ed6Var9);
                        ed6Var9.b0(360928);
                        ed6Var9.a0(32);
                        break;
                    case 26:
                        ed6 ed6Var10 = new ed6();
                        eVar2.presentFragment(ed6Var10);
                        ed6Var10.b0(360928);
                        ed6Var10.a0(64);
                        break;
                    case 27:
                        eVar2.presentFragment(new zs(1));
                        break;
                    case 28:
                        ed6 ed6Var11 = new ed6();
                        eVar2.presentFragment(ed6Var11);
                        ed6Var11.b0(360928);
                        ed6Var11.a0(128);
                        break;
                    default:
                        ed6 ed6Var12 = new ed6();
                        eVar2.presentFragment(ed6Var12);
                        ed6Var12.b0(360928);
                        ed6Var12.a0(256);
                        break;
                }
            }
        });
        fz8Var134.h = "tg://settings/power-saving";
        final byte b100 = 15;
        fz8 fz8Var135 = new fz8(901, fg6.L0(2131748594), fg6.L0(2131746743), R.drawable.msg2_battery, new Runnable() { // from class: az8
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b100;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        tr8 tr8Var = new tr8(eVar2, 11, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        break;
                    case 1:
                        tr8 tr8Var2 = new tr8(eVar2, 1, false);
                        tr8Var2.A0();
                        eVar2.showDialog(tr8Var2);
                        break;
                    case 2:
                        tr8 tr8Var3 = new tr8(eVar2, 2, false);
                        tr8Var3.A0();
                        eVar2.showDialog(tr8Var3);
                        break;
                    case 3:
                        tr8 tr8Var4 = new tr8(eVar2, 8, false);
                        tr8Var4.A0();
                        eVar2.showDialog(tr8Var4);
                        break;
                    case 4:
                        tr8 tr8Var5 = new tr8(eVar2, 3, false);
                        tr8Var5.A0();
                        eVar2.showDialog(tr8Var5);
                        break;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 6:
                        tr8 tr8Var6 = new tr8(eVar2, 4, false);
                        tr8Var6.A0();
                        eVar2.showDialog(tr8Var6);
                        break;
                    case 7:
                        tr8 tr8Var7 = new tr8(eVar2, 5, false);
                        tr8Var7.A0();
                        eVar2.showDialog(tr8Var7);
                        break;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        tr8 tr8Var8 = new tr8(eVar2, 9, false);
                        tr8Var8.A0();
                        eVar2.showDialog(tr8Var8);
                        break;
                    case 10:
                        tr8 tr8Var9 = new tr8(eVar2, 6, false);
                        tr8Var9.A0();
                        eVar2.showDialog(tr8Var9);
                        break;
                    case 11:
                        tr8 tr8Var10 = new tr8(eVar2, 7, false);
                        tr8Var10.A0();
                        eVar2.showDialog(tr8Var10);
                        break;
                    case 12:
                        tr8 tr8Var11 = new tr8(eVar2, 10, false);
                        tr8Var11.A0();
                        eVar2.showDialog(tr8Var11);
                        break;
                    case 13:
                        tr8 tr8Var12 = new tr8(eVar2, 12, false);
                        tr8Var12.A0();
                        eVar2.showDialog(tr8Var12);
                        break;
                    case 14:
                        eVar2.presentFragment(new ed6());
                        break;
                    case 15:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.a0(3);
                        break;
                    case 16:
                        eVar2.presentFragment(new zs(0));
                        break;
                    case 17:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.b0(3);
                        ed6Var2.a0(1);
                        break;
                    case 18:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.b0(3);
                        ed6Var3.a0(2);
                        break;
                    case 19:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(28700);
                        break;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 21:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        ed6Var5.b0(28700);
                        ed6Var5.a0(16388);
                        break;
                    case 22:
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(28700);
                        ed6Var6.a0(8200);
                        break;
                    case 23:
                        ed6 ed6Var7 = new ed6();
                        eVar2.presentFragment(ed6Var7);
                        ed6Var7.b0(28700);
                        ed6Var7.a0(4112);
                        break;
                    case 24:
                        ed6 ed6Var8 = new ed6();
                        eVar2.presentFragment(ed6Var8);
                        ed6Var8.a0(360928);
                        break;
                    case 25:
                        ed6 ed6Var9 = new ed6();
                        eVar2.presentFragment(ed6Var9);
                        ed6Var9.b0(360928);
                        ed6Var9.a0(32);
                        break;
                    case 26:
                        ed6 ed6Var10 = new ed6();
                        eVar2.presentFragment(ed6Var10);
                        ed6Var10.b0(360928);
                        ed6Var10.a0(64);
                        break;
                    case 27:
                        eVar2.presentFragment(new zs(1));
                        break;
                    case 28:
                        ed6 ed6Var11 = new ed6();
                        eVar2.presentFragment(ed6Var11);
                        ed6Var11.b0(360928);
                        ed6Var11.a0(128);
                        break;
                    default:
                        ed6 ed6Var12 = new ed6();
                        eVar2.presentFragment(ed6Var12);
                        ed6Var12.b0(360928);
                        ed6Var12.a0(256);
                        break;
                }
            }
        });
        fz8Var135.h = "tg://settings/power-saving/stickers";
        final byte b101 = 17;
        fz8 fz8Var136 = new fz8(902, fg6.L0(2131748606), null, fg6.L0(2131746743), fg6.L0(2131748594), R.drawable.msg2_battery, new Runnable() { // from class: az8
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b101;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        tr8 tr8Var = new tr8(eVar2, 11, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        break;
                    case 1:
                        tr8 tr8Var2 = new tr8(eVar2, 1, false);
                        tr8Var2.A0();
                        eVar2.showDialog(tr8Var2);
                        break;
                    case 2:
                        tr8 tr8Var3 = new tr8(eVar2, 2, false);
                        tr8Var3.A0();
                        eVar2.showDialog(tr8Var3);
                        break;
                    case 3:
                        tr8 tr8Var4 = new tr8(eVar2, 8, false);
                        tr8Var4.A0();
                        eVar2.showDialog(tr8Var4);
                        break;
                    case 4:
                        tr8 tr8Var5 = new tr8(eVar2, 3, false);
                        tr8Var5.A0();
                        eVar2.showDialog(tr8Var5);
                        break;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 6:
                        tr8 tr8Var6 = new tr8(eVar2, 4, false);
                        tr8Var6.A0();
                        eVar2.showDialog(tr8Var6);
                        break;
                    case 7:
                        tr8 tr8Var7 = new tr8(eVar2, 5, false);
                        tr8Var7.A0();
                        eVar2.showDialog(tr8Var7);
                        break;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        tr8 tr8Var8 = new tr8(eVar2, 9, false);
                        tr8Var8.A0();
                        eVar2.showDialog(tr8Var8);
                        break;
                    case 10:
                        tr8 tr8Var9 = new tr8(eVar2, 6, false);
                        tr8Var9.A0();
                        eVar2.showDialog(tr8Var9);
                        break;
                    case 11:
                        tr8 tr8Var10 = new tr8(eVar2, 7, false);
                        tr8Var10.A0();
                        eVar2.showDialog(tr8Var10);
                        break;
                    case 12:
                        tr8 tr8Var11 = new tr8(eVar2, 10, false);
                        tr8Var11.A0();
                        eVar2.showDialog(tr8Var11);
                        break;
                    case 13:
                        tr8 tr8Var12 = new tr8(eVar2, 12, false);
                        tr8Var12.A0();
                        eVar2.showDialog(tr8Var12);
                        break;
                    case 14:
                        eVar2.presentFragment(new ed6());
                        break;
                    case 15:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.a0(3);
                        break;
                    case 16:
                        eVar2.presentFragment(new zs(0));
                        break;
                    case 17:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.b0(3);
                        ed6Var2.a0(1);
                        break;
                    case 18:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.b0(3);
                        ed6Var3.a0(2);
                        break;
                    case 19:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(28700);
                        break;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 21:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        ed6Var5.b0(28700);
                        ed6Var5.a0(16388);
                        break;
                    case 22:
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(28700);
                        ed6Var6.a0(8200);
                        break;
                    case 23:
                        ed6 ed6Var7 = new ed6();
                        eVar2.presentFragment(ed6Var7);
                        ed6Var7.b0(28700);
                        ed6Var7.a0(4112);
                        break;
                    case 24:
                        ed6 ed6Var8 = new ed6();
                        eVar2.presentFragment(ed6Var8);
                        ed6Var8.a0(360928);
                        break;
                    case 25:
                        ed6 ed6Var9 = new ed6();
                        eVar2.presentFragment(ed6Var9);
                        ed6Var9.b0(360928);
                        ed6Var9.a0(32);
                        break;
                    case 26:
                        ed6 ed6Var10 = new ed6();
                        eVar2.presentFragment(ed6Var10);
                        ed6Var10.b0(360928);
                        ed6Var10.a0(64);
                        break;
                    case 27:
                        eVar2.presentFragment(new zs(1));
                        break;
                    case 28:
                        ed6 ed6Var11 = new ed6();
                        eVar2.presentFragment(ed6Var11);
                        ed6Var11.b0(360928);
                        ed6Var11.a0(128);
                        break;
                    default:
                        ed6 ed6Var12 = new ed6();
                        eVar2.presentFragment(ed6Var12);
                        ed6Var12.b0(360928);
                        ed6Var12.a0(256);
                        break;
                }
            }
        });
        final byte b102 = 18;
        fz8 fz8Var137 = new fz8(903, fg6.L0(2131748608), null, fg6.L0(2131746743), fg6.L0(2131748594), R.drawable.msg2_battery, new Runnable() { // from class: az8
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b102;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        tr8 tr8Var = new tr8(eVar2, 11, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        break;
                    case 1:
                        tr8 tr8Var2 = new tr8(eVar2, 1, false);
                        tr8Var2.A0();
                        eVar2.showDialog(tr8Var2);
                        break;
                    case 2:
                        tr8 tr8Var3 = new tr8(eVar2, 2, false);
                        tr8Var3.A0();
                        eVar2.showDialog(tr8Var3);
                        break;
                    case 3:
                        tr8 tr8Var4 = new tr8(eVar2, 8, false);
                        tr8Var4.A0();
                        eVar2.showDialog(tr8Var4);
                        break;
                    case 4:
                        tr8 tr8Var5 = new tr8(eVar2, 3, false);
                        tr8Var5.A0();
                        eVar2.showDialog(tr8Var5);
                        break;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 6:
                        tr8 tr8Var6 = new tr8(eVar2, 4, false);
                        tr8Var6.A0();
                        eVar2.showDialog(tr8Var6);
                        break;
                    case 7:
                        tr8 tr8Var7 = new tr8(eVar2, 5, false);
                        tr8Var7.A0();
                        eVar2.showDialog(tr8Var7);
                        break;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        tr8 tr8Var8 = new tr8(eVar2, 9, false);
                        tr8Var8.A0();
                        eVar2.showDialog(tr8Var8);
                        break;
                    case 10:
                        tr8 tr8Var9 = new tr8(eVar2, 6, false);
                        tr8Var9.A0();
                        eVar2.showDialog(tr8Var9);
                        break;
                    case 11:
                        tr8 tr8Var10 = new tr8(eVar2, 7, false);
                        tr8Var10.A0();
                        eVar2.showDialog(tr8Var10);
                        break;
                    case 12:
                        tr8 tr8Var11 = new tr8(eVar2, 10, false);
                        tr8Var11.A0();
                        eVar2.showDialog(tr8Var11);
                        break;
                    case 13:
                        tr8 tr8Var12 = new tr8(eVar2, 12, false);
                        tr8Var12.A0();
                        eVar2.showDialog(tr8Var12);
                        break;
                    case 14:
                        eVar2.presentFragment(new ed6());
                        break;
                    case 15:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.a0(3);
                        break;
                    case 16:
                        eVar2.presentFragment(new zs(0));
                        break;
                    case 17:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.b0(3);
                        ed6Var2.a0(1);
                        break;
                    case 18:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.b0(3);
                        ed6Var3.a0(2);
                        break;
                    case 19:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(28700);
                        break;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 21:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        ed6Var5.b0(28700);
                        ed6Var5.a0(16388);
                        break;
                    case 22:
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(28700);
                        ed6Var6.a0(8200);
                        break;
                    case 23:
                        ed6 ed6Var7 = new ed6();
                        eVar2.presentFragment(ed6Var7);
                        ed6Var7.b0(28700);
                        ed6Var7.a0(4112);
                        break;
                    case 24:
                        ed6 ed6Var8 = new ed6();
                        eVar2.presentFragment(ed6Var8);
                        ed6Var8.a0(360928);
                        break;
                    case 25:
                        ed6 ed6Var9 = new ed6();
                        eVar2.presentFragment(ed6Var9);
                        ed6Var9.b0(360928);
                        ed6Var9.a0(32);
                        break;
                    case 26:
                        ed6 ed6Var10 = new ed6();
                        eVar2.presentFragment(ed6Var10);
                        ed6Var10.b0(360928);
                        ed6Var10.a0(64);
                        break;
                    case 27:
                        eVar2.presentFragment(new zs(1));
                        break;
                    case 28:
                        ed6 ed6Var11 = new ed6();
                        eVar2.presentFragment(ed6Var11);
                        ed6Var11.b0(360928);
                        ed6Var11.a0(128);
                        break;
                    default:
                        ed6 ed6Var12 = new ed6();
                        eVar2.presentFragment(ed6Var12);
                        ed6Var12.b0(360928);
                        ed6Var12.a0(256);
                        break;
                }
            }
        });
        final byte b103 = 19;
        fz8 fz8Var138 = new fz8(904, fg6.L0(2131748599), fg6.L0(2131746743), R.drawable.msg2_battery, new Runnable() { // from class: az8
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b103;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        tr8 tr8Var = new tr8(eVar2, 11, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        break;
                    case 1:
                        tr8 tr8Var2 = new tr8(eVar2, 1, false);
                        tr8Var2.A0();
                        eVar2.showDialog(tr8Var2);
                        break;
                    case 2:
                        tr8 tr8Var3 = new tr8(eVar2, 2, false);
                        tr8Var3.A0();
                        eVar2.showDialog(tr8Var3);
                        break;
                    case 3:
                        tr8 tr8Var4 = new tr8(eVar2, 8, false);
                        tr8Var4.A0();
                        eVar2.showDialog(tr8Var4);
                        break;
                    case 4:
                        tr8 tr8Var5 = new tr8(eVar2, 3, false);
                        tr8Var5.A0();
                        eVar2.showDialog(tr8Var5);
                        break;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 6:
                        tr8 tr8Var6 = new tr8(eVar2, 4, false);
                        tr8Var6.A0();
                        eVar2.showDialog(tr8Var6);
                        break;
                    case 7:
                        tr8 tr8Var7 = new tr8(eVar2, 5, false);
                        tr8Var7.A0();
                        eVar2.showDialog(tr8Var7);
                        break;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        tr8 tr8Var8 = new tr8(eVar2, 9, false);
                        tr8Var8.A0();
                        eVar2.showDialog(tr8Var8);
                        break;
                    case 10:
                        tr8 tr8Var9 = new tr8(eVar2, 6, false);
                        tr8Var9.A0();
                        eVar2.showDialog(tr8Var9);
                        break;
                    case 11:
                        tr8 tr8Var10 = new tr8(eVar2, 7, false);
                        tr8Var10.A0();
                        eVar2.showDialog(tr8Var10);
                        break;
                    case 12:
                        tr8 tr8Var11 = new tr8(eVar2, 10, false);
                        tr8Var11.A0();
                        eVar2.showDialog(tr8Var11);
                        break;
                    case 13:
                        tr8 tr8Var12 = new tr8(eVar2, 12, false);
                        tr8Var12.A0();
                        eVar2.showDialog(tr8Var12);
                        break;
                    case 14:
                        eVar2.presentFragment(new ed6());
                        break;
                    case 15:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.a0(3);
                        break;
                    case 16:
                        eVar2.presentFragment(new zs(0));
                        break;
                    case 17:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.b0(3);
                        ed6Var2.a0(1);
                        break;
                    case 18:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.b0(3);
                        ed6Var3.a0(2);
                        break;
                    case 19:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(28700);
                        break;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 21:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        ed6Var5.b0(28700);
                        ed6Var5.a0(16388);
                        break;
                    case 22:
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(28700);
                        ed6Var6.a0(8200);
                        break;
                    case 23:
                        ed6 ed6Var7 = new ed6();
                        eVar2.presentFragment(ed6Var7);
                        ed6Var7.b0(28700);
                        ed6Var7.a0(4112);
                        break;
                    case 24:
                        ed6 ed6Var8 = new ed6();
                        eVar2.presentFragment(ed6Var8);
                        ed6Var8.a0(360928);
                        break;
                    case 25:
                        ed6 ed6Var9 = new ed6();
                        eVar2.presentFragment(ed6Var9);
                        ed6Var9.b0(360928);
                        ed6Var9.a0(32);
                        break;
                    case 26:
                        ed6 ed6Var10 = new ed6();
                        eVar2.presentFragment(ed6Var10);
                        ed6Var10.b0(360928);
                        ed6Var10.a0(64);
                        break;
                    case 27:
                        eVar2.presentFragment(new zs(1));
                        break;
                    case 28:
                        ed6 ed6Var11 = new ed6();
                        eVar2.presentFragment(ed6Var11);
                        ed6Var11.b0(360928);
                        ed6Var11.a0(128);
                        break;
                    default:
                        ed6 ed6Var12 = new ed6();
                        eVar2.presentFragment(ed6Var12);
                        ed6Var12.b0(360928);
                        ed6Var12.a0(256);
                        break;
                }
            }
        });
        fz8Var138.h = "tg://settings/power-saving/emoji";
        final byte b104 = 21;
        fz8 fz8Var139 = new fz8(905, fg6.L0(2131748606), null, fg6.L0(2131746743), fg6.L0(2131748599), R.drawable.msg2_battery, new Runnable() { // from class: az8
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b104;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        tr8 tr8Var = new tr8(eVar2, 11, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        break;
                    case 1:
                        tr8 tr8Var2 = new tr8(eVar2, 1, false);
                        tr8Var2.A0();
                        eVar2.showDialog(tr8Var2);
                        break;
                    case 2:
                        tr8 tr8Var3 = new tr8(eVar2, 2, false);
                        tr8Var3.A0();
                        eVar2.showDialog(tr8Var3);
                        break;
                    case 3:
                        tr8 tr8Var4 = new tr8(eVar2, 8, false);
                        tr8Var4.A0();
                        eVar2.showDialog(tr8Var4);
                        break;
                    case 4:
                        tr8 tr8Var5 = new tr8(eVar2, 3, false);
                        tr8Var5.A0();
                        eVar2.showDialog(tr8Var5);
                        break;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 6:
                        tr8 tr8Var6 = new tr8(eVar2, 4, false);
                        tr8Var6.A0();
                        eVar2.showDialog(tr8Var6);
                        break;
                    case 7:
                        tr8 tr8Var7 = new tr8(eVar2, 5, false);
                        tr8Var7.A0();
                        eVar2.showDialog(tr8Var7);
                        break;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        tr8 tr8Var8 = new tr8(eVar2, 9, false);
                        tr8Var8.A0();
                        eVar2.showDialog(tr8Var8);
                        break;
                    case 10:
                        tr8 tr8Var9 = new tr8(eVar2, 6, false);
                        tr8Var9.A0();
                        eVar2.showDialog(tr8Var9);
                        break;
                    case 11:
                        tr8 tr8Var10 = new tr8(eVar2, 7, false);
                        tr8Var10.A0();
                        eVar2.showDialog(tr8Var10);
                        break;
                    case 12:
                        tr8 tr8Var11 = new tr8(eVar2, 10, false);
                        tr8Var11.A0();
                        eVar2.showDialog(tr8Var11);
                        break;
                    case 13:
                        tr8 tr8Var12 = new tr8(eVar2, 12, false);
                        tr8Var12.A0();
                        eVar2.showDialog(tr8Var12);
                        break;
                    case 14:
                        eVar2.presentFragment(new ed6());
                        break;
                    case 15:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.a0(3);
                        break;
                    case 16:
                        eVar2.presentFragment(new zs(0));
                        break;
                    case 17:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.b0(3);
                        ed6Var2.a0(1);
                        break;
                    case 18:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.b0(3);
                        ed6Var3.a0(2);
                        break;
                    case 19:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(28700);
                        break;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 21:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        ed6Var5.b0(28700);
                        ed6Var5.a0(16388);
                        break;
                    case 22:
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(28700);
                        ed6Var6.a0(8200);
                        break;
                    case 23:
                        ed6 ed6Var7 = new ed6();
                        eVar2.presentFragment(ed6Var7);
                        ed6Var7.b0(28700);
                        ed6Var7.a0(4112);
                        break;
                    case 24:
                        ed6 ed6Var8 = new ed6();
                        eVar2.presentFragment(ed6Var8);
                        ed6Var8.a0(360928);
                        break;
                    case 25:
                        ed6 ed6Var9 = new ed6();
                        eVar2.presentFragment(ed6Var9);
                        ed6Var9.b0(360928);
                        ed6Var9.a0(32);
                        break;
                    case 26:
                        ed6 ed6Var10 = new ed6();
                        eVar2.presentFragment(ed6Var10);
                        ed6Var10.b0(360928);
                        ed6Var10.a0(64);
                        break;
                    case 27:
                        eVar2.presentFragment(new zs(1));
                        break;
                    case 28:
                        ed6 ed6Var11 = new ed6();
                        eVar2.presentFragment(ed6Var11);
                        ed6Var11.b0(360928);
                        ed6Var11.a0(128);
                        break;
                    default:
                        ed6 ed6Var12 = new ed6();
                        eVar2.presentFragment(ed6Var12);
                        ed6Var12.b0(360928);
                        ed6Var12.a0(256);
                        break;
                }
            }
        });
        final byte b105 = 22;
        fz8 fz8Var140 = new fz8(906, fg6.L0(2131748605), null, fg6.L0(2131746743), fg6.L0(2131748599), R.drawable.msg2_battery, new Runnable() { // from class: az8
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b105;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        tr8 tr8Var = new tr8(eVar2, 11, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        break;
                    case 1:
                        tr8 tr8Var2 = new tr8(eVar2, 1, false);
                        tr8Var2.A0();
                        eVar2.showDialog(tr8Var2);
                        break;
                    case 2:
                        tr8 tr8Var3 = new tr8(eVar2, 2, false);
                        tr8Var3.A0();
                        eVar2.showDialog(tr8Var3);
                        break;
                    case 3:
                        tr8 tr8Var4 = new tr8(eVar2, 8, false);
                        tr8Var4.A0();
                        eVar2.showDialog(tr8Var4);
                        break;
                    case 4:
                        tr8 tr8Var5 = new tr8(eVar2, 3, false);
                        tr8Var5.A0();
                        eVar2.showDialog(tr8Var5);
                        break;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 6:
                        tr8 tr8Var6 = new tr8(eVar2, 4, false);
                        tr8Var6.A0();
                        eVar2.showDialog(tr8Var6);
                        break;
                    case 7:
                        tr8 tr8Var7 = new tr8(eVar2, 5, false);
                        tr8Var7.A0();
                        eVar2.showDialog(tr8Var7);
                        break;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        tr8 tr8Var8 = new tr8(eVar2, 9, false);
                        tr8Var8.A0();
                        eVar2.showDialog(tr8Var8);
                        break;
                    case 10:
                        tr8 tr8Var9 = new tr8(eVar2, 6, false);
                        tr8Var9.A0();
                        eVar2.showDialog(tr8Var9);
                        break;
                    case 11:
                        tr8 tr8Var10 = new tr8(eVar2, 7, false);
                        tr8Var10.A0();
                        eVar2.showDialog(tr8Var10);
                        break;
                    case 12:
                        tr8 tr8Var11 = new tr8(eVar2, 10, false);
                        tr8Var11.A0();
                        eVar2.showDialog(tr8Var11);
                        break;
                    case 13:
                        tr8 tr8Var12 = new tr8(eVar2, 12, false);
                        tr8Var12.A0();
                        eVar2.showDialog(tr8Var12);
                        break;
                    case 14:
                        eVar2.presentFragment(new ed6());
                        break;
                    case 15:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.a0(3);
                        break;
                    case 16:
                        eVar2.presentFragment(new zs(0));
                        break;
                    case 17:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.b0(3);
                        ed6Var2.a0(1);
                        break;
                    case 18:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.b0(3);
                        ed6Var3.a0(2);
                        break;
                    case 19:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(28700);
                        break;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 21:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        ed6Var5.b0(28700);
                        ed6Var5.a0(16388);
                        break;
                    case 22:
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(28700);
                        ed6Var6.a0(8200);
                        break;
                    case 23:
                        ed6 ed6Var7 = new ed6();
                        eVar2.presentFragment(ed6Var7);
                        ed6Var7.b0(28700);
                        ed6Var7.a0(4112);
                        break;
                    case 24:
                        ed6 ed6Var8 = new ed6();
                        eVar2.presentFragment(ed6Var8);
                        ed6Var8.a0(360928);
                        break;
                    case 25:
                        ed6 ed6Var9 = new ed6();
                        eVar2.presentFragment(ed6Var9);
                        ed6Var9.b0(360928);
                        ed6Var9.a0(32);
                        break;
                    case 26:
                        ed6 ed6Var10 = new ed6();
                        eVar2.presentFragment(ed6Var10);
                        ed6Var10.b0(360928);
                        ed6Var10.a0(64);
                        break;
                    case 27:
                        eVar2.presentFragment(new zs(1));
                        break;
                    case 28:
                        ed6 ed6Var11 = new ed6();
                        eVar2.presentFragment(ed6Var11);
                        ed6Var11.b0(360928);
                        ed6Var11.a0(128);
                        break;
                    default:
                        ed6 ed6Var12 = new ed6();
                        eVar2.presentFragment(ed6Var12);
                        ed6Var12.b0(360928);
                        ed6Var12.a0(256);
                        break;
                }
            }
        });
        final byte b106 = 23;
        fz8 fz8Var141 = new fz8(907, fg6.L0(2131748608), null, fg6.L0(2131746743), fg6.L0(2131748599), R.drawable.msg2_battery, new Runnable() { // from class: az8
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b106;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        tr8 tr8Var = new tr8(eVar2, 11, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        break;
                    case 1:
                        tr8 tr8Var2 = new tr8(eVar2, 1, false);
                        tr8Var2.A0();
                        eVar2.showDialog(tr8Var2);
                        break;
                    case 2:
                        tr8 tr8Var3 = new tr8(eVar2, 2, false);
                        tr8Var3.A0();
                        eVar2.showDialog(tr8Var3);
                        break;
                    case 3:
                        tr8 tr8Var4 = new tr8(eVar2, 8, false);
                        tr8Var4.A0();
                        eVar2.showDialog(tr8Var4);
                        break;
                    case 4:
                        tr8 tr8Var5 = new tr8(eVar2, 3, false);
                        tr8Var5.A0();
                        eVar2.showDialog(tr8Var5);
                        break;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 6:
                        tr8 tr8Var6 = new tr8(eVar2, 4, false);
                        tr8Var6.A0();
                        eVar2.showDialog(tr8Var6);
                        break;
                    case 7:
                        tr8 tr8Var7 = new tr8(eVar2, 5, false);
                        tr8Var7.A0();
                        eVar2.showDialog(tr8Var7);
                        break;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        tr8 tr8Var8 = new tr8(eVar2, 9, false);
                        tr8Var8.A0();
                        eVar2.showDialog(tr8Var8);
                        break;
                    case 10:
                        tr8 tr8Var9 = new tr8(eVar2, 6, false);
                        tr8Var9.A0();
                        eVar2.showDialog(tr8Var9);
                        break;
                    case 11:
                        tr8 tr8Var10 = new tr8(eVar2, 7, false);
                        tr8Var10.A0();
                        eVar2.showDialog(tr8Var10);
                        break;
                    case 12:
                        tr8 tr8Var11 = new tr8(eVar2, 10, false);
                        tr8Var11.A0();
                        eVar2.showDialog(tr8Var11);
                        break;
                    case 13:
                        tr8 tr8Var12 = new tr8(eVar2, 12, false);
                        tr8Var12.A0();
                        eVar2.showDialog(tr8Var12);
                        break;
                    case 14:
                        eVar2.presentFragment(new ed6());
                        break;
                    case 15:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.a0(3);
                        break;
                    case 16:
                        eVar2.presentFragment(new zs(0));
                        break;
                    case 17:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.b0(3);
                        ed6Var2.a0(1);
                        break;
                    case 18:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.b0(3);
                        ed6Var3.a0(2);
                        break;
                    case 19:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(28700);
                        break;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 21:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        ed6Var5.b0(28700);
                        ed6Var5.a0(16388);
                        break;
                    case 22:
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(28700);
                        ed6Var6.a0(8200);
                        break;
                    case 23:
                        ed6 ed6Var7 = new ed6();
                        eVar2.presentFragment(ed6Var7);
                        ed6Var7.b0(28700);
                        ed6Var7.a0(4112);
                        break;
                    case 24:
                        ed6 ed6Var8 = new ed6();
                        eVar2.presentFragment(ed6Var8);
                        ed6Var8.a0(360928);
                        break;
                    case 25:
                        ed6 ed6Var9 = new ed6();
                        eVar2.presentFragment(ed6Var9);
                        ed6Var9.b0(360928);
                        ed6Var9.a0(32);
                        break;
                    case 26:
                        ed6 ed6Var10 = new ed6();
                        eVar2.presentFragment(ed6Var10);
                        ed6Var10.b0(360928);
                        ed6Var10.a0(64);
                        break;
                    case 27:
                        eVar2.presentFragment(new zs(1));
                        break;
                    case 28:
                        ed6 ed6Var11 = new ed6();
                        eVar2.presentFragment(ed6Var11);
                        ed6Var11.b0(360928);
                        ed6Var11.a0(128);
                        break;
                    default:
                        ed6 ed6Var12 = new ed6();
                        eVar2.presentFragment(ed6Var12);
                        ed6Var12.b0(360928);
                        ed6Var12.a0(256);
                        break;
                }
            }
        });
        final byte b107 = 24;
        fz8 fz8Var142 = new fz8(908, fg6.L0(2131748600), fg6.L0(2131746743), R.drawable.msg2_battery, new Runnable() { // from class: az8
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b107;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        tr8 tr8Var = new tr8(eVar2, 11, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        break;
                    case 1:
                        tr8 tr8Var2 = new tr8(eVar2, 1, false);
                        tr8Var2.A0();
                        eVar2.showDialog(tr8Var2);
                        break;
                    case 2:
                        tr8 tr8Var3 = new tr8(eVar2, 2, false);
                        tr8Var3.A0();
                        eVar2.showDialog(tr8Var3);
                        break;
                    case 3:
                        tr8 tr8Var4 = new tr8(eVar2, 8, false);
                        tr8Var4.A0();
                        eVar2.showDialog(tr8Var4);
                        break;
                    case 4:
                        tr8 tr8Var5 = new tr8(eVar2, 3, false);
                        tr8Var5.A0();
                        eVar2.showDialog(tr8Var5);
                        break;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 6:
                        tr8 tr8Var6 = new tr8(eVar2, 4, false);
                        tr8Var6.A0();
                        eVar2.showDialog(tr8Var6);
                        break;
                    case 7:
                        tr8 tr8Var7 = new tr8(eVar2, 5, false);
                        tr8Var7.A0();
                        eVar2.showDialog(tr8Var7);
                        break;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        tr8 tr8Var8 = new tr8(eVar2, 9, false);
                        tr8Var8.A0();
                        eVar2.showDialog(tr8Var8);
                        break;
                    case 10:
                        tr8 tr8Var9 = new tr8(eVar2, 6, false);
                        tr8Var9.A0();
                        eVar2.showDialog(tr8Var9);
                        break;
                    case 11:
                        tr8 tr8Var10 = new tr8(eVar2, 7, false);
                        tr8Var10.A0();
                        eVar2.showDialog(tr8Var10);
                        break;
                    case 12:
                        tr8 tr8Var11 = new tr8(eVar2, 10, false);
                        tr8Var11.A0();
                        eVar2.showDialog(tr8Var11);
                        break;
                    case 13:
                        tr8 tr8Var12 = new tr8(eVar2, 12, false);
                        tr8Var12.A0();
                        eVar2.showDialog(tr8Var12);
                        break;
                    case 14:
                        eVar2.presentFragment(new ed6());
                        break;
                    case 15:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.a0(3);
                        break;
                    case 16:
                        eVar2.presentFragment(new zs(0));
                        break;
                    case 17:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.b0(3);
                        ed6Var2.a0(1);
                        break;
                    case 18:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.b0(3);
                        ed6Var3.a0(2);
                        break;
                    case 19:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(28700);
                        break;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 21:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        ed6Var5.b0(28700);
                        ed6Var5.a0(16388);
                        break;
                    case 22:
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(28700);
                        ed6Var6.a0(8200);
                        break;
                    case 23:
                        ed6 ed6Var7 = new ed6();
                        eVar2.presentFragment(ed6Var7);
                        ed6Var7.b0(28700);
                        ed6Var7.a0(4112);
                        break;
                    case 24:
                        ed6 ed6Var8 = new ed6();
                        eVar2.presentFragment(ed6Var8);
                        ed6Var8.a0(360928);
                        break;
                    case 25:
                        ed6 ed6Var9 = new ed6();
                        eVar2.presentFragment(ed6Var9);
                        ed6Var9.b0(360928);
                        ed6Var9.a0(32);
                        break;
                    case 26:
                        ed6 ed6Var10 = new ed6();
                        eVar2.presentFragment(ed6Var10);
                        ed6Var10.b0(360928);
                        ed6Var10.a0(64);
                        break;
                    case 27:
                        eVar2.presentFragment(new zs(1));
                        break;
                    case 28:
                        ed6 ed6Var11 = new ed6();
                        eVar2.presentFragment(ed6Var11);
                        ed6Var11.b0(360928);
                        ed6Var11.a0(128);
                        break;
                    default:
                        ed6 ed6Var12 = new ed6();
                        eVar2.presentFragment(ed6Var12);
                        ed6Var12.b0(360928);
                        ed6Var12.a0(256);
                        break;
                }
            }
        });
        fz8Var142.h = "tg://settings/power-saving/effects";
        final byte b108 = 25;
        fz8 fz8Var143 = new fz8(909, fg6.L0(2131748603), null, fg6.L0(2131746743), fg6.L0(2131748600), R.drawable.msg2_battery, new Runnable() { // from class: az8
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b108;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        tr8 tr8Var = new tr8(eVar2, 11, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        break;
                    case 1:
                        tr8 tr8Var2 = new tr8(eVar2, 1, false);
                        tr8Var2.A0();
                        eVar2.showDialog(tr8Var2);
                        break;
                    case 2:
                        tr8 tr8Var3 = new tr8(eVar2, 2, false);
                        tr8Var3.A0();
                        eVar2.showDialog(tr8Var3);
                        break;
                    case 3:
                        tr8 tr8Var4 = new tr8(eVar2, 8, false);
                        tr8Var4.A0();
                        eVar2.showDialog(tr8Var4);
                        break;
                    case 4:
                        tr8 tr8Var5 = new tr8(eVar2, 3, false);
                        tr8Var5.A0();
                        eVar2.showDialog(tr8Var5);
                        break;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 6:
                        tr8 tr8Var6 = new tr8(eVar2, 4, false);
                        tr8Var6.A0();
                        eVar2.showDialog(tr8Var6);
                        break;
                    case 7:
                        tr8 tr8Var7 = new tr8(eVar2, 5, false);
                        tr8Var7.A0();
                        eVar2.showDialog(tr8Var7);
                        break;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        tr8 tr8Var8 = new tr8(eVar2, 9, false);
                        tr8Var8.A0();
                        eVar2.showDialog(tr8Var8);
                        break;
                    case 10:
                        tr8 tr8Var9 = new tr8(eVar2, 6, false);
                        tr8Var9.A0();
                        eVar2.showDialog(tr8Var9);
                        break;
                    case 11:
                        tr8 tr8Var10 = new tr8(eVar2, 7, false);
                        tr8Var10.A0();
                        eVar2.showDialog(tr8Var10);
                        break;
                    case 12:
                        tr8 tr8Var11 = new tr8(eVar2, 10, false);
                        tr8Var11.A0();
                        eVar2.showDialog(tr8Var11);
                        break;
                    case 13:
                        tr8 tr8Var12 = new tr8(eVar2, 12, false);
                        tr8Var12.A0();
                        eVar2.showDialog(tr8Var12);
                        break;
                    case 14:
                        eVar2.presentFragment(new ed6());
                        break;
                    case 15:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.a0(3);
                        break;
                    case 16:
                        eVar2.presentFragment(new zs(0));
                        break;
                    case 17:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.b0(3);
                        ed6Var2.a0(1);
                        break;
                    case 18:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.b0(3);
                        ed6Var3.a0(2);
                        break;
                    case 19:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(28700);
                        break;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 21:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        ed6Var5.b0(28700);
                        ed6Var5.a0(16388);
                        break;
                    case 22:
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(28700);
                        ed6Var6.a0(8200);
                        break;
                    case 23:
                        ed6 ed6Var7 = new ed6();
                        eVar2.presentFragment(ed6Var7);
                        ed6Var7.b0(28700);
                        ed6Var7.a0(4112);
                        break;
                    case 24:
                        ed6 ed6Var8 = new ed6();
                        eVar2.presentFragment(ed6Var8);
                        ed6Var8.a0(360928);
                        break;
                    case 25:
                        ed6 ed6Var9 = new ed6();
                        eVar2.presentFragment(ed6Var9);
                        ed6Var9.b0(360928);
                        ed6Var9.a0(32);
                        break;
                    case 26:
                        ed6 ed6Var10 = new ed6();
                        eVar2.presentFragment(ed6Var10);
                        ed6Var10.b0(360928);
                        ed6Var10.a0(64);
                        break;
                    case 27:
                        eVar2.presentFragment(new zs(1));
                        break;
                    case 28:
                        ed6 ed6Var11 = new ed6();
                        eVar2.presentFragment(ed6Var11);
                        ed6Var11.b0(360928);
                        ed6Var11.a0(128);
                        break;
                    default:
                        ed6 ed6Var12 = new ed6();
                        eVar2.presentFragment(ed6Var12);
                        ed6Var12.b0(360928);
                        ed6Var12.a0(256);
                        break;
                }
            }
        });
        fz8Var143.h = "tg://settings/power-saving/background";
        final byte b109 = 26;
        fz8 fz8Var144 = new fz8(910, fg6.L0(2131748591), null, fg6.L0(2131746743), fg6.L0(2131748600), R.drawable.msg2_battery, new Runnable() { // from class: az8
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b109;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        tr8 tr8Var = new tr8(eVar2, 11, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        break;
                    case 1:
                        tr8 tr8Var2 = new tr8(eVar2, 1, false);
                        tr8Var2.A0();
                        eVar2.showDialog(tr8Var2);
                        break;
                    case 2:
                        tr8 tr8Var3 = new tr8(eVar2, 2, false);
                        tr8Var3.A0();
                        eVar2.showDialog(tr8Var3);
                        break;
                    case 3:
                        tr8 tr8Var4 = new tr8(eVar2, 8, false);
                        tr8Var4.A0();
                        eVar2.showDialog(tr8Var4);
                        break;
                    case 4:
                        tr8 tr8Var5 = new tr8(eVar2, 3, false);
                        tr8Var5.A0();
                        eVar2.showDialog(tr8Var5);
                        break;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 6:
                        tr8 tr8Var6 = new tr8(eVar2, 4, false);
                        tr8Var6.A0();
                        eVar2.showDialog(tr8Var6);
                        break;
                    case 7:
                        tr8 tr8Var7 = new tr8(eVar2, 5, false);
                        tr8Var7.A0();
                        eVar2.showDialog(tr8Var7);
                        break;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        tr8 tr8Var8 = new tr8(eVar2, 9, false);
                        tr8Var8.A0();
                        eVar2.showDialog(tr8Var8);
                        break;
                    case 10:
                        tr8 tr8Var9 = new tr8(eVar2, 6, false);
                        tr8Var9.A0();
                        eVar2.showDialog(tr8Var9);
                        break;
                    case 11:
                        tr8 tr8Var10 = new tr8(eVar2, 7, false);
                        tr8Var10.A0();
                        eVar2.showDialog(tr8Var10);
                        break;
                    case 12:
                        tr8 tr8Var11 = new tr8(eVar2, 10, false);
                        tr8Var11.A0();
                        eVar2.showDialog(tr8Var11);
                        break;
                    case 13:
                        tr8 tr8Var12 = new tr8(eVar2, 12, false);
                        tr8Var12.A0();
                        eVar2.showDialog(tr8Var12);
                        break;
                    case 14:
                        eVar2.presentFragment(new ed6());
                        break;
                    case 15:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.a0(3);
                        break;
                    case 16:
                        eVar2.presentFragment(new zs(0));
                        break;
                    case 17:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.b0(3);
                        ed6Var2.a0(1);
                        break;
                    case 18:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.b0(3);
                        ed6Var3.a0(2);
                        break;
                    case 19:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(28700);
                        break;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 21:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        ed6Var5.b0(28700);
                        ed6Var5.a0(16388);
                        break;
                    case 22:
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(28700);
                        ed6Var6.a0(8200);
                        break;
                    case 23:
                        ed6 ed6Var7 = new ed6();
                        eVar2.presentFragment(ed6Var7);
                        ed6Var7.b0(28700);
                        ed6Var7.a0(4112);
                        break;
                    case 24:
                        ed6 ed6Var8 = new ed6();
                        eVar2.presentFragment(ed6Var8);
                        ed6Var8.a0(360928);
                        break;
                    case 25:
                        ed6 ed6Var9 = new ed6();
                        eVar2.presentFragment(ed6Var9);
                        ed6Var9.b0(360928);
                        ed6Var9.a0(32);
                        break;
                    case 26:
                        ed6 ed6Var10 = new ed6();
                        eVar2.presentFragment(ed6Var10);
                        ed6Var10.b0(360928);
                        ed6Var10.a0(64);
                        break;
                    case 27:
                        eVar2.presentFragment(new zs(1));
                        break;
                    case 28:
                        ed6 ed6Var11 = new ed6();
                        eVar2.presentFragment(ed6Var11);
                        ed6Var11.b0(360928);
                        ed6Var11.a0(128);
                        break;
                    default:
                        ed6 ed6Var12 = new ed6();
                        eVar2.presentFragment(ed6Var12);
                        ed6Var12.b0(360928);
                        ed6Var12.a0(256);
                        break;
                }
            }
        });
        final byte b110 = 28;
        fz8 fz8Var145 = new fz8(911, fg6.L0(2131748595), null, fg6.L0(2131746743), fg6.L0(2131748600), R.drawable.msg2_battery, new Runnable() { // from class: az8
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b110;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        tr8 tr8Var = new tr8(eVar2, 11, false);
                        tr8Var.A0();
                        eVar2.showDialog(tr8Var);
                        break;
                    case 1:
                        tr8 tr8Var2 = new tr8(eVar2, 1, false);
                        tr8Var2.A0();
                        eVar2.showDialog(tr8Var2);
                        break;
                    case 2:
                        tr8 tr8Var3 = new tr8(eVar2, 2, false);
                        tr8Var3.A0();
                        eVar2.showDialog(tr8Var3);
                        break;
                    case 3:
                        tr8 tr8Var4 = new tr8(eVar2, 8, false);
                        tr8Var4.A0();
                        eVar2.showDialog(tr8Var4);
                        break;
                    case 4:
                        tr8 tr8Var5 = new tr8(eVar2, 3, false);
                        tr8Var5.A0();
                        eVar2.showDialog(tr8Var5);
                        break;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 6:
                        tr8 tr8Var6 = new tr8(eVar2, 4, false);
                        tr8Var6.A0();
                        eVar2.showDialog(tr8Var6);
                        break;
                    case 7:
                        tr8 tr8Var7 = new tr8(eVar2, 5, false);
                        tr8Var7.A0();
                        eVar2.showDialog(tr8Var7);
                        break;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        tr8 tr8Var8 = new tr8(eVar2, 9, false);
                        tr8Var8.A0();
                        eVar2.showDialog(tr8Var8);
                        break;
                    case 10:
                        tr8 tr8Var9 = new tr8(eVar2, 6, false);
                        tr8Var9.A0();
                        eVar2.showDialog(tr8Var9);
                        break;
                    case 11:
                        tr8 tr8Var10 = new tr8(eVar2, 7, false);
                        tr8Var10.A0();
                        eVar2.showDialog(tr8Var10);
                        break;
                    case 12:
                        tr8 tr8Var11 = new tr8(eVar2, 10, false);
                        tr8Var11.A0();
                        eVar2.showDialog(tr8Var11);
                        break;
                    case 13:
                        tr8 tr8Var12 = new tr8(eVar2, 12, false);
                        tr8Var12.A0();
                        eVar2.showDialog(tr8Var12);
                        break;
                    case 14:
                        eVar2.presentFragment(new ed6());
                        break;
                    case 15:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.a0(3);
                        break;
                    case 16:
                        eVar2.presentFragment(new zs(0));
                        break;
                    case 17:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.b0(3);
                        ed6Var2.a0(1);
                        break;
                    case 18:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.b0(3);
                        ed6Var3.a0(2);
                        break;
                    case 19:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(28700);
                        break;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 21:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        ed6Var5.b0(28700);
                        ed6Var5.a0(16388);
                        break;
                    case 22:
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(28700);
                        ed6Var6.a0(8200);
                        break;
                    case 23:
                        ed6 ed6Var7 = new ed6();
                        eVar2.presentFragment(ed6Var7);
                        ed6Var7.b0(28700);
                        ed6Var7.a0(4112);
                        break;
                    case 24:
                        ed6 ed6Var8 = new ed6();
                        eVar2.presentFragment(ed6Var8);
                        ed6Var8.a0(360928);
                        break;
                    case 25:
                        ed6 ed6Var9 = new ed6();
                        eVar2.presentFragment(ed6Var9);
                        ed6Var9.b0(360928);
                        ed6Var9.a0(32);
                        break;
                    case 26:
                        ed6 ed6Var10 = new ed6();
                        eVar2.presentFragment(ed6Var10);
                        ed6Var10.b0(360928);
                        ed6Var10.a0(64);
                        break;
                    case 27:
                        eVar2.presentFragment(new zs(1));
                        break;
                    case 28:
                        ed6 ed6Var11 = new ed6();
                        eVar2.presentFragment(ed6Var11);
                        ed6Var11.b0(360928);
                        ed6Var11.a0(128);
                        break;
                    default:
                        ed6 ed6Var12 = new ed6();
                        eVar2.presentFragment(ed6Var12);
                        ed6Var12.b0(360928);
                        ed6Var12.a0(256);
                        break;
                }
            }
        });
        if (fma.e()) {
            final byte b111 = 29;
            fz8Var21 = new fz8(yt7.w5, fg6.L0(2131748602), null, fg6.L0(2131746743), fg6.L0(2131748600), R.drawable.msg2_battery, new Runnable() { // from class: az8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b111;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            tr8 tr8Var = new tr8(eVar2, 11, false);
                            tr8Var.A0();
                            eVar2.showDialog(tr8Var);
                            break;
                        case 1:
                            tr8 tr8Var2 = new tr8(eVar2, 1, false);
                            tr8Var2.A0();
                            eVar2.showDialog(tr8Var2);
                            break;
                        case 2:
                            tr8 tr8Var3 = new tr8(eVar2, 2, false);
                            tr8Var3.A0();
                            eVar2.showDialog(tr8Var3);
                            break;
                        case 3:
                            tr8 tr8Var4 = new tr8(eVar2, 8, false);
                            tr8Var4.A0();
                            eVar2.showDialog(tr8Var4);
                            break;
                        case 4:
                            tr8 tr8Var5 = new tr8(eVar2, 3, false);
                            tr8Var5.A0();
                            eVar2.showDialog(tr8Var5);
                            break;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 6:
                            tr8 tr8Var6 = new tr8(eVar2, 4, false);
                            tr8Var6.A0();
                            eVar2.showDialog(tr8Var6);
                            break;
                        case 7:
                            tr8 tr8Var7 = new tr8(eVar2, 5, false);
                            tr8Var7.A0();
                            eVar2.showDialog(tr8Var7);
                            break;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 9:
                            tr8 tr8Var8 = new tr8(eVar2, 9, false);
                            tr8Var8.A0();
                            eVar2.showDialog(tr8Var8);
                            break;
                        case 10:
                            tr8 tr8Var9 = new tr8(eVar2, 6, false);
                            tr8Var9.A0();
                            eVar2.showDialog(tr8Var9);
                            break;
                        case 11:
                            tr8 tr8Var10 = new tr8(eVar2, 7, false);
                            tr8Var10.A0();
                            eVar2.showDialog(tr8Var10);
                            break;
                        case 12:
                            tr8 tr8Var11 = new tr8(eVar2, 10, false);
                            tr8Var11.A0();
                            eVar2.showDialog(tr8Var11);
                            break;
                        case 13:
                            tr8 tr8Var12 = new tr8(eVar2, 12, false);
                            tr8Var12.A0();
                            eVar2.showDialog(tr8Var12);
                            break;
                        case 14:
                            eVar2.presentFragment(new ed6());
                            break;
                        case 15:
                            ed6 ed6Var = new ed6();
                            eVar2.presentFragment(ed6Var);
                            ed6Var.a0(3);
                            break;
                        case 16:
                            eVar2.presentFragment(new zs(0));
                            break;
                        case 17:
                            ed6 ed6Var2 = new ed6();
                            eVar2.presentFragment(ed6Var2);
                            ed6Var2.b0(3);
                            ed6Var2.a0(1);
                            break;
                        case 18:
                            ed6 ed6Var3 = new ed6();
                            eVar2.presentFragment(ed6Var3);
                            ed6Var3.b0(3);
                            ed6Var3.a0(2);
                            break;
                        case 19:
                            ed6 ed6Var4 = new ed6();
                            eVar2.presentFragment(ed6Var4);
                            ed6Var4.a0(28700);
                            break;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 21:
                            ed6 ed6Var5 = new ed6();
                            eVar2.presentFragment(ed6Var5);
                            ed6Var5.b0(28700);
                            ed6Var5.a0(16388);
                            break;
                        case 22:
                            ed6 ed6Var6 = new ed6();
                            eVar2.presentFragment(ed6Var6);
                            ed6Var6.b0(28700);
                            ed6Var6.a0(8200);
                            break;
                        case 23:
                            ed6 ed6Var7 = new ed6();
                            eVar2.presentFragment(ed6Var7);
                            ed6Var7.b0(28700);
                            ed6Var7.a0(4112);
                            break;
                        case 24:
                            ed6 ed6Var8 = new ed6();
                            eVar2.presentFragment(ed6Var8);
                            ed6Var8.a0(360928);
                            break;
                        case 25:
                            ed6 ed6Var9 = new ed6();
                            eVar2.presentFragment(ed6Var9);
                            ed6Var9.b0(360928);
                            ed6Var9.a0(32);
                            break;
                        case 26:
                            ed6 ed6Var10 = new ed6();
                            eVar2.presentFragment(ed6Var10);
                            ed6Var10.b0(360928);
                            ed6Var10.a0(64);
                            break;
                        case 27:
                            eVar2.presentFragment(new zs(1));
                            break;
                        case 28:
                            ed6 ed6Var11 = new ed6();
                            eVar2.presentFragment(ed6Var11);
                            ed6Var11.b0(360928);
                            ed6Var11.a0(128);
                            break;
                        default:
                            ed6 ed6Var12 = new ed6();
                            eVar2.presentFragment(ed6Var12);
                            ed6Var12.b0(360928);
                            ed6Var12.a0(256);
                            break;
                    }
                }
            });
        } else {
            fz8Var21 = null;
        }
        final byte b112 = 0;
        fz8 fz8Var146 = new fz8(912, fg6.L0(2131748596), null, fg6.L0(2131746743), fg6.L0(2131748600), R.drawable.msg2_battery, new Runnable() { // from class: bz8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b112;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.b0(360928);
                        ed6Var.a0(32768);
                        break;
                    case 1:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.a0(1024);
                        break;
                    case 4:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(2048);
                        break;
                    case 5:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        while (true) {
                            ArrayList arrayList = ed6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((yc6) arrayList.get(i)).f) {
                                ed6Var5.b.j1(new kh(ed6Var5, i, (byte) 11));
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
                        eVar2.showDialog(xj.R(eVar2, null));
                        break;
                    case 11:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131743835, null));
                        break;
                    case 12:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131746458, null));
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
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(3);
                        ed6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        su8 su8Var = new su8();
                        su8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(su8Var);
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
        fz8 fz8Var147 = new fz8(913, fg6.L0(2131748601), fg6.L0(2131746743), R.drawable.msg2_battery, new Runnable() { // from class: bz8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b113;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.b0(360928);
                        ed6Var.a0(32768);
                        break;
                    case 1:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.a0(1024);
                        break;
                    case 4:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(2048);
                        break;
                    case 5:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        while (true) {
                            ArrayList arrayList = ed6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((yc6) arrayList.get(i)).f) {
                                ed6Var5.b.j1(new kh(ed6Var5, i, (byte) 11));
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
                        eVar2.showDialog(xj.R(eVar2, null));
                        break;
                    case 11:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131743835, null));
                        break;
                    case 12:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131746458, null));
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
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(3);
                        ed6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        su8 su8Var = new su8();
                        su8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(su8Var);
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
        fz8Var147.h = "tg://settings/power-saving/call-animations";
        final byte b114 = 3;
        fz8 fz8Var148 = new fz8(yt7.q3, fg6.L0(2131748604), fg6.L0(2131746743), R.drawable.msg2_battery, new Runnable() { // from class: bz8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b114;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.b0(360928);
                        ed6Var.a0(32768);
                        break;
                    case 1:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.a0(1024);
                        break;
                    case 4:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(2048);
                        break;
                    case 5:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        while (true) {
                            ArrayList arrayList = ed6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((yc6) arrayList.get(i)).f) {
                                ed6Var5.b.j1(new kh(ed6Var5, i, (byte) 11));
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
                        eVar2.showDialog(xj.R(eVar2, null));
                        break;
                    case 11:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131743835, null));
                        break;
                    case 12:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131746458, null));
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
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(3);
                        ed6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        su8 su8Var = new su8();
                        su8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(su8Var);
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
        fz8Var148.h = "tg://settings/power-saving/videos";
        final byte b115 = 4;
        fz8 fz8Var149 = new fz8(yt7.p3, fg6.L0(2131748607), fg6.L0(2131746743), R.drawable.msg2_battery, new Runnable() { // from class: bz8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b115;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.b0(360928);
                        ed6Var.a0(32768);
                        break;
                    case 1:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.a0(1024);
                        break;
                    case 4:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(2048);
                        break;
                    case 5:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        while (true) {
                            ArrayList arrayList = ed6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((yc6) arrayList.get(i)).f) {
                                ed6Var5.b.j1(new kh(ed6Var5, i, (byte) 11));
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
                        eVar2.showDialog(xj.R(eVar2, null));
                        break;
                    case 11:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131743835, null));
                        break;
                    case 12:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131746458, null));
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
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(3);
                        ed6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        su8 su8Var = new su8();
                        su8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(su8Var);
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
        fz8Var149.h = "tg://settings/power-saving/gifs";
        final byte b116 = 5;
        fz8 fz8Var150 = new fz8(914, fg6.L0(2131748590), fg6.L0(2131746743), R.drawable.msg2_battery, new Runnable() { // from class: bz8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b116;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.b0(360928);
                        ed6Var.a0(32768);
                        break;
                    case 1:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.a0(1024);
                        break;
                    case 4:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(2048);
                        break;
                    case 5:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        while (true) {
                            ArrayList arrayList = ed6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((yc6) arrayList.get(i)).f) {
                                ed6Var5.b.j1(new kh(ed6Var5, i, (byte) 11));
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
                        eVar2.showDialog(xj.R(eVar2, null));
                        break;
                    case 11:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131743835, null));
                        break;
                    case 12:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131746458, null));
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
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(3);
                        ed6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        su8 su8Var = new su8();
                        su8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(su8Var);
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
        fz8Var150.h = "tg://settings/power-saving/transitions";
        final byte b117 = 6;
        fz8 fz8Var151 = new fz8(400, fg6.L0(2131748801), R.drawable.msg2_language, new Runnable() { // from class: bz8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b117;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.b0(360928);
                        ed6Var.a0(32768);
                        break;
                    case 1:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.a0(1024);
                        break;
                    case 4:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(2048);
                        break;
                    case 5:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        while (true) {
                            ArrayList arrayList = ed6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((yc6) arrayList.get(i)).f) {
                                ed6Var5.b.j1(new kh(ed6Var5, i, (byte) 11));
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
                        eVar2.showDialog(xj.R(eVar2, null));
                        break;
                    case 11:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131743835, null));
                        break;
                    case 12:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131746458, null));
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
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(3);
                        ed6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        su8 su8Var = new su8();
                        su8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(su8Var);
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
        fz8Var151.h = "tg://settings/language";
        final byte b118 = 7;
        fz8 fz8Var152 = new fz8(405, fg6.L0(2131745000), fg6.L0(2131748801), R.drawable.msg2_language, new Runnable() { // from class: bz8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b118;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.b0(360928);
                        ed6Var.a0(32768);
                        break;
                    case 1:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.a0(1024);
                        break;
                    case 4:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(2048);
                        break;
                    case 5:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        while (true) {
                            ArrayList arrayList = ed6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((yc6) arrayList.get(i)).f) {
                                ed6Var5.b.j1(new kh(ed6Var5, i, (byte) 11));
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
                        eVar2.showDialog(xj.R(eVar2, null));
                        break;
                    case 11:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131743835, null));
                        break;
                    case 12:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131746458, null));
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
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(3);
                        ed6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        su8 su8Var = new su8();
                        su8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(su8Var);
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
        fz8Var152.h = "tg://settings/language/show-button";
        if (qh7.s1(currentAccount).l4.s()) {
            final byte b119 = 9;
            fz8 fz8Var153 = new fz8(406, fg6.L0(2131751316), fg6.L0(2131748801), R.drawable.msg2_language, new Runnable() { // from class: bz8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b522 = b119;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b522) {
                        case 0:
                            ed6 ed6Var = new ed6();
                            eVar2.presentFragment(ed6Var);
                            ed6Var.b0(360928);
                            ed6Var.a0(32768);
                            break;
                        case 1:
                            ed6 ed6Var2 = new ed6();
                            eVar2.presentFragment(ed6Var2);
                            ed6Var2.a0(512);
                            break;
                        case 2:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 3:
                            ed6 ed6Var3 = new ed6();
                            eVar2.presentFragment(ed6Var3);
                            ed6Var3.a0(1024);
                            break;
                        case 4:
                            ed6 ed6Var4 = new ed6();
                            eVar2.presentFragment(ed6Var4);
                            ed6Var4.a0(2048);
                            break;
                        case 5:
                            ed6 ed6Var5 = new ed6();
                            eVar2.presentFragment(ed6Var5);
                            while (true) {
                                ArrayList arrayList = ed6Var5.s;
                                if (i >= arrayList.size()) {
                                    break;
                                } else if (((yc6) arrayList.get(i)).f) {
                                    ed6Var5.b.j1(new kh(ed6Var5, i, (byte) 11));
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
                            eVar2.showDialog(xj.R(eVar2, null));
                            break;
                        case 11:
                            q11.u(eVar2.getParentActivity(), fg6.M0(2131743835, null));
                            break;
                        case 12:
                            q11.u(eVar2.getParentActivity(), fg6.M0(2131746458, null));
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
                            ed6 ed6Var6 = new ed6();
                            eVar2.presentFragment(ed6Var6);
                            ed6Var6.b0(3);
                            ed6Var6.a0(2);
                            break;
                        case 19:
                            eVar2.presentFragment(new w8(3));
                            break;
                        case 20:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            break;
                        case 21:
                            su8 su8Var = new su8();
                            su8Var.getMessagesController().F0(true);
                            eVar2.presentFragment(su8Var);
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
            fz8Var153.h = "tg://settings/language/do-not-translate";
            fz8Var42 = fz8Var153;
        }
        final byte b120 = 10;
        fz8 fz8Var154 = new fz8(402, fg6.L0(2131753971), fg6.L0(2131745152), R.drawable.msg2_help, new Runnable() { // from class: bz8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b120;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.b0(360928);
                        ed6Var.a0(32768);
                        break;
                    case 1:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.a0(1024);
                        break;
                    case 4:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(2048);
                        break;
                    case 5:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        while (true) {
                            ArrayList arrayList = ed6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((yc6) arrayList.get(i)).f) {
                                ed6Var5.b.j1(new kh(ed6Var5, i, (byte) 11));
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
                        eVar2.showDialog(xj.R(eVar2, null));
                        break;
                    case 11:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131743835, null));
                        break;
                    case 12:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131746458, null));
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
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(3);
                        ed6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        su8 su8Var = new su8();
                        su8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(su8Var);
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
        fz8Var154.h = "tg://settings/ask-question";
        final byte b121 = 11;
        fz8 fz8Var155 = new fz8(403, fg6.L0(2131743837), fg6.L0(2131745152), R.drawable.msg2_help, new Runnable() { // from class: bz8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b121;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.b0(360928);
                        ed6Var.a0(32768);
                        break;
                    case 1:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.a0(1024);
                        break;
                    case 4:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(2048);
                        break;
                    case 5:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        while (true) {
                            ArrayList arrayList = ed6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((yc6) arrayList.get(i)).f) {
                                ed6Var5.b.j1(new kh(ed6Var5, i, (byte) 11));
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
                        eVar2.showDialog(xj.R(eVar2, null));
                        break;
                    case 11:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131743835, null));
                        break;
                    case 12:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131746458, null));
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
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(3);
                        ed6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        su8 su8Var = new su8();
                        su8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(su8Var);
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
        fz8Var155.h = "tg://settings/faq";
        final byte b122 = 12;
        fz8 fz8Var156 = new fz8(404, fg6.L0(2131746460), fg6.L0(2131745152), R.drawable.msg2_help, new Runnable() { // from class: bz8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b122;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        ed6 ed6Var = new ed6();
                        eVar2.presentFragment(ed6Var);
                        ed6Var.b0(360928);
                        ed6Var.a0(32768);
                        break;
                    case 1:
                        ed6 ed6Var2 = new ed6();
                        eVar2.presentFragment(ed6Var2);
                        ed6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        ed6 ed6Var3 = new ed6();
                        eVar2.presentFragment(ed6Var3);
                        ed6Var3.a0(1024);
                        break;
                    case 4:
                        ed6 ed6Var4 = new ed6();
                        eVar2.presentFragment(ed6Var4);
                        ed6Var4.a0(2048);
                        break;
                    case 5:
                        ed6 ed6Var5 = new ed6();
                        eVar2.presentFragment(ed6Var5);
                        while (true) {
                            ArrayList arrayList = ed6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((yc6) arrayList.get(i)).f) {
                                ed6Var5.b.j1(new kh(ed6Var5, i, (byte) 11));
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
                        eVar2.showDialog(xj.R(eVar2, null));
                        break;
                    case 11:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131743835, null));
                        break;
                    case 12:
                        q11.u(eVar2.getParentActivity(), fg6.M0(2131746458, null));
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
                        ed6 ed6Var6 = new ed6();
                        eVar2.presentFragment(ed6Var6);
                        ed6Var6.b0(3);
                        ed6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new w8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        su8 su8Var = new su8();
                        su8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(su8Var);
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
        fz8Var156.h = "tg://settings/privacy-policy";
        return new fz8[]{fz8Var22, fz8Var23, fz8Var24, fz8Var25, fz8Var26, fz8Var27, fz8Var28, fz8Var29, fz8Var30, fz8Var31, fz8Var32, fz8Var33, fz8Var34, fz8Var35, fz8Var36, fz8Var37, fz8Var38, fz8Var, fz8Var40, fz8Var41, fz8Var2, fz8Var43, fz8Var44, fz8Var45, fz8Var46, fz8Var47, fz8Var48, fz8Var49, fz8Var50, fz8Var51, fz8Var3, fz8Var4, fz8Var53, fz8Var54, fz8Var55, fz8Var56, fz8Var57, fz8Var58, fz8Var59, fz8Var60, fz8Var61, fz8Var62, fz8Var63, fz8Var64, fz8Var65, fz8Var66, fz8Var67, fz8Var68, fz8Var69, fz8Var70, fz8Var71, fz8Var72, fz8Var73, fz8Var74, fz8Var75, fz8Var76, fz8Var77, fz8Var78, fz8Var79, fz8Var80, fz8Var81, fz8Var82, fz8Var83, fz8Var84, fz8Var85, fz8Var86, fz8Var87, fz8Var88, fz8Var89, fz8Var90, fz8Var91, fz8Var92, fz8Var93, fz8Var94, fz8Var95, fz8Var96, fz8Var97, fz8Var98, fz8Var99, fz8Var100, fz8Var101, fz8Var102, fz8Var103, fz8Var104, fz8Var105, fz8Var106, fz8Var107, fz8Var108, fz8Var109, fz8Var110, fz8Var111, fz8Var112, fz8Var113, fz8Var114, fz8Var115, fz8Var116, fz8Var117, fz8Var118, fz8Var119, fz8Var120, fz8Var121, fz8Var6, fz8Var123, fz8Var7, fz8Var125, fz8Var8, fz8Var127, fz8Var128, fz8Var129, fz8Var130, fz8Var5, fz8Var9, fz8Var10, fz8Var11, fz8Var132, fz8Var133, fz8Var12, fz8Var13, fz8Var14, fz8Var15, fz8Var16, fz8Var17, fz8Var18, fz8Var19, fz8Var20, fz8Var134, fz8Var135, fz8Var136, fz8Var137, fz8Var138, fz8Var139, fz8Var140, fz8Var141, fz8Var142, fz8Var143, fz8Var144, fz8Var145, fz8Var21, fz8Var146, fz8Var147, fz8Var148, fz8Var149, fz8Var150, fz8Var151, fz8Var152, fz8Var42, fz8Var154, fz8Var155, fz8Var156};
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        return ef9Var.f == 0;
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
            xg4.v(1, arrayList);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Object obj2 = arrayList.get(i);
            if (obj2 instanceof fz8) {
                ((fz8) obj2).g = i;
            } else if (obj2 instanceof dh7) {
                ((dh7) obj2).d = i;
            }
            linkedHashSet.add(obj2.toString());
        }
        qh7.e1().edit().putStringSet("settingsSearchRecent2", linkedHashSet).commit();
    }

    public final void H() {
        int i = this.f;
        TLRPC.WebPage webPage = qh7.s1(i).l2;
        this.F = webPage;
        if (webPage != null) {
            this.d.addAll(qh7.s1(i).k2);
        }
        if (this.F != null || this.G) {
            return;
        }
        this.G = true;
        TLRPC.TL_messages_getWebPage tL_messages_getWebPage = new TLRPC.TL_messages_getWebPage();
        tL_messages_getWebPage.url = fg6.M0(2131743835, null);
        tL_messages_getWebPage.hash = 0;
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_getWebPage, new v55(this, (byte) 23));
    }

    public final void J(String str) {
        this.E = str;
        if (this.y != null) {
            Utilities.g.a(this.y);
            this.y = null;
        }
        byte b = 0;
        if (!TextUtils.isEmpty(str)) {
            ar3 ar3Var = Utilities.g;
            zy8 zy8Var = new zy8(this, str, b);
            this.y = zy8Var;
            ar3Var.c(zy8Var, 300L);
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
                ((ProfileActivity) this.e).P.d.setText(fg6.M0(2131745150, null));
            } catch (Exception e) {
                if4.g(e, true);
            }
        }
        f();
    }

    public final void K() {
        String[] strArr;
        fz8 fz8Var;
        HashMap hashMap = new HashMap();
        int i = 0;
        while (true) {
            fz8[] fz8VarArr = this.c;
            if (i >= fz8VarArr.length) {
                break;
            }
            fz8 fz8Var2 = fz8VarArr[i];
            if (fz8Var2 != null) {
                hashMap.put(Integer.valueOf(fz8Var2.f), this.c[i]);
            }
            i++;
        }
        Set<String> stringSet = qh7.e1().getStringSet("settingsSearchRecent2", null);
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
                        dh7 dh7Var = new dh7(readString, strArr, serializedData.readString(false));
                        dh7Var.d = readInt32;
                        arrayList.add(dh7Var);
                    } else if (readInt322 == 1 && (fz8Var = (fz8) hashMap.get(Integer.valueOf(serializedData.readInt32(false)))) != null && G(this.f, fz8Var.f)) {
                        fz8Var.g = readInt32;
                        arrayList.add(fz8Var);
                    }
                } catch (Exception unused) {
                }
            }
        }
        Collections.sort(arrayList, new ir7(this, (byte) 10));
    }

    @Override // ie9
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

    @Override // ie9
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

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        int i2 = ef9Var.f;
        View view = ef9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                ((w95) view).setText(fg6.M0(2131745155, null));
                return;
            } else {
                if (i2 == 2) {
                    ((vj5) view).setText(fg6.M0(2131745142, null));
                    return;
                }
                return;
            }
        }
        jja jjaVar = (jja) view;
        if (this.x) {
            int size = this.r.size();
            ArrayList arrayList = this.r;
            if (i >= size) {
                int j = gu2.j(1, i, arrayList);
                jjaVar.a((CharSequence) this.n.get(this.r.size() + j), ((dh7) this.s.get(j)).b, true, j < this.r.size() - 1);
                return;
            } else {
                fz8 fz8Var = (fz8) arrayList.get(i);
                fz8 fz8Var2 = i > 0 ? (fz8) this.r.get(i - 1) : null;
                jjaVar.b((CharSequence) this.n.get(i), fz8Var.d, (fz8Var2 == null || fz8Var2.e != fz8Var.e) ? fz8Var.e : 0, i < this.r.size() - 1);
                return;
            }
        }
        ArrayList arrayList2 = this.w;
        if (!arrayList2.isEmpty()) {
            i--;
        }
        if (i >= arrayList2.size()) {
            int j2 = gu2.j(1, i, arrayList2);
            dh7 dh7Var = (dh7) this.d.get(j2);
            jjaVar.a(dh7Var.a, dh7Var.b, true, j2 < arrayList2.size() - 1);
            return;
        }
        Object obj = arrayList2.get(i);
        if (obj instanceof fz8) {
            fz8 fz8Var3 = (fz8) obj;
            jjaVar.a(fz8Var3.a, fz8Var3.d, false, i < arrayList2.size() - 1);
        } else if (obj instanceof dh7) {
            dh7 dh7Var2 = (dh7) obj;
            jjaVar.a(dh7Var2.a, dh7Var2.b, true, i < arrayList2.size() - 1);
        }
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        Context context = this.h;
        View vj5Var = i != 0 ? i != 1 ? new vj5(context, 16) : new w95(context, null) : new jja(context);
        vj5Var.setLayoutParams(new qe9(-1, -2));
        return new md9(vj5Var);
    }
}
