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
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.StickersActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public class ox8 extends kc9 {
    public String E;
    public TLRPC.WebPage F;
    public boolean G;
    public nx8[] c;
    public final e e;
    public final int f;
    public final Context h;
    public boolean x;
    public ms8 y;
    public final ArrayList d = new ArrayList();
    public ArrayList n = new ArrayList();
    public ArrayList r = new ArrayList();
    public ArrayList s = new ArrayList();
    public final ArrayList w = new ArrayList();

    public ox8(e eVar, Context context) {
        this.e = eVar;
        this.f = eVar.getCurrentAccount();
        this.h = context;
        this.c = H(eVar);
        J();
    }

    public static boolean F(int i, int i2) {
        if (!yg7.s1(i).L3() || xgc.h(i).p()) {
            return i2 == -1 || yg7.s1(i).E0.get(i2, -1) != -1;
        }
        return false;
    }

    public static nx8[] H(final e eVar) {
        nx8 nx8Var;
        nx8 nx8Var2;
        nx8 nx8Var3;
        nx8 nx8Var4;
        nx8 nx8Var5;
        nx8 nx8Var6;
        nx8 nx8Var7;
        nx8 nx8Var8;
        nx8 nx8Var9;
        nx8 nx8Var10;
        nx8 nx8Var11;
        nx8 nx8Var12;
        nx8 nx8Var13;
        nx8 nx8Var14;
        nx8 nx8Var15;
        nx8 nx8Var16;
        nx8 nx8Var17;
        nx8 nx8Var18;
        nx8 nx8Var19;
        nx8 nx8Var20;
        final int currentAccount = eVar.getCurrentAccount();
        nx8 nx8Var21 = new nx8(500, of6.L0(2131751221), 0, new ms8(eVar, eVar.getResourceProvider(), (byte) 18));
        final byte b = 28;
        nx8 nx8Var22 = new nx8(501, of6.L0(2131752510), 0, new Runnable() { // from class: jx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                int i = 0;
                e eVar2 = eVar;
                switch (b2) {
                    case 0:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(28700);
                        nc6Var.a0(8200);
                        break;
                    case 1:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.b0(28700);
                        nc6Var2.a0(4112);
                        break;
                    case 2:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.a0(360928);
                        break;
                    case 3:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(360928);
                        nc6Var4.a0(32);
                        break;
                    case 4:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.b0(360928);
                        nc6Var5.a0(64);
                        break;
                    case 5:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(360928);
                        nc6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        nc6 nc6Var7 = new nc6();
                        eVar2.presentFragment(nc6Var7);
                        nc6Var7.b0(360928);
                        nc6Var7.a0(256);
                        break;
                    case 8:
                        nc6 nc6Var8 = new nc6();
                        eVar2.presentFragment(nc6Var8);
                        nc6Var8.b0(360928);
                        nc6Var8.a0(32768);
                        break;
                    case 9:
                        nc6 nc6Var9 = new nc6();
                        eVar2.presentFragment(nc6Var9);
                        nc6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        nc6 nc6Var10 = new nc6();
                        eVar2.presentFragment(nc6Var10);
                        nc6Var10.a0(1024);
                        break;
                    case 12:
                        nc6 nc6Var11 = new nc6();
                        eVar2.presentFragment(nc6Var11);
                        nc6Var11.a0(2048);
                        break;
                    case 13:
                        nc6 nc6Var12 = new nc6();
                        eVar2.presentFragment(nc6Var12);
                        while (true) {
                            ArrayList arrayList = nc6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((hc6) arrayList.get(i)).f) {
                                nc6Var12.b.j1(new dh(nc6Var12, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 17:
                        cq8 cq8Var = new cq8(eVar2, 0, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        break;
                    case 18:
                        eVar2.showDialog(qj.R(eVar2, null));
                        break;
                    case 19:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131743879, null));
                        break;
                    case 20:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131746497, null));
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 27:
                        cq8 cq8Var2 = new cq8(eVar2, 11, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        break;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        break;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                }
            }
        });
        nx8Var22.h = "tg://settings/edit/change-number";
        final byte b2 = 10;
        nx8 nx8Var23 = new nx8(502, of6.L0(2131754461), 0, new Runnable() { // from class: lx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                int i = 0;
                e eVar2 = eVar;
                switch (b3) {
                    case 0:
                        ct8 ct8Var = new ct8();
                        ct8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ct8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 1, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 2, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new x71());
                        return;
                    case 28:
                        eVar2.presentFragment(new x71());
                        return;
                    default:
                        cq8 cq8Var3 = new cq8(eVar2, 8, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (xgc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rl6(i));
                }
            }
        });
        nx8Var23.h = "tg://settings/edit/add-account";
        final byte b3 = 21;
        nx8 nx8Var24 = new nx8(1, of6.L0(2131747636), R.drawable.msg_notifications, new Runnable() { // from class: lx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b3;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        ct8 ct8Var = new ct8();
                        ct8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ct8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 1, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 2, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new x71());
                        return;
                    case 28:
                        eVar2.presentFragment(new x71());
                        return;
                    default:
                        cq8 cq8Var3 = new cq8(eVar2, 8, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (xgc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rl6(i));
                }
            }
        });
        nx8Var24.h = "tg://settings/notifications";
        nx8 nx8Var25 = new nx8(2, of6.L0(2131747592), of6.L0(2131747636), R.drawable.msg_notifications, new mx8(eVar, (byte) 3));
        nx8Var25.h = "tg://settings/notifications/private-chats";
        nx8 nx8Var26 = new nx8(3, of6.L0(2131747621), of6.L0(2131747636), R.drawable.msg_notifications, new mx8(eVar, (byte) 15));
        nx8Var26.h = "tg://settings/notifications/groups";
        nx8 nx8Var27 = new nx8(4, of6.L0(2131747635), of6.L0(2131747636), R.drawable.msg_notifications, new ax1(eVar, (byte) 11));
        nx8Var27.h = "tg://settings/notifications/channels";
        nx8 nx8Var28 = new nx8(5, of6.L0(2131742917), "callsSectionRow", of6.L0(2131747636), R.drawable.msg_notifications, new ax1(eVar, (byte) 23));
        final byte b4 = 5;
        nx8 nx8Var29 = new nx8(6, of6.L0(2131753718), "badgeNumberSection", of6.L0(2131747636), R.drawable.msg_notifications, new Runnable() { // from class: ix8
            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b4;
                e eVar2 = eVar;
                switch (b5) {
                    case 0:
                    case 1:
                        cn9.o(0, eVar2);
                        break;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        eVar2.presentFragment(new ts(0));
                        break;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 9, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new ts(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(3);
                        nc6Var.a0(2);
                        break;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 15:
                        eVar2.presentFragment(new v99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 6, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        break;
                    case 19:
                        cq8 cq8Var3 = new cq8(eVar2, 7, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        break;
                    case 20:
                        cq8 cq8Var4 = new cq8(eVar2, 10, false);
                        cq8Var4.A0();
                        eVar2.showDialog(cq8Var4);
                        break;
                    case 21:
                        cq8 cq8Var5 = new cq8(eVar2, 12, false);
                        cq8Var5.A0();
                        eVar2.showDialog(cq8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new nc6());
                        break;
                    case 23:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.a0(3);
                        break;
                    case 24:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.b0(3);
                        nc6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(3);
                        nc6Var4.a0(2);
                        break;
                    case 27:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(28700);
                        nc6Var6.a0(16388);
                        break;
                }
            }
        });
        final byte b5 = 17;
        nx8 nx8Var30 = new nx8(7, of6.L0(2131748965), "inappSectionRow", of6.L0(2131747636), R.drawable.msg_notifications, new Runnable() { // from class: ix8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b5;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                    case 1:
                        cn9.o(0, eVar2);
                        break;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        eVar2.presentFragment(new ts(0));
                        break;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 9, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new ts(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(3);
                        nc6Var.a0(2);
                        break;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 15:
                        eVar2.presentFragment(new v99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 6, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        break;
                    case 19:
                        cq8 cq8Var3 = new cq8(eVar2, 7, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        break;
                    case 20:
                        cq8 cq8Var4 = new cq8(eVar2, 10, false);
                        cq8Var4.A0();
                        eVar2.showDialog(cq8Var4);
                        break;
                    case 21:
                        cq8 cq8Var5 = new cq8(eVar2, 12, false);
                        cq8Var5.A0();
                        eVar2.showDialog(cq8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new nc6());
                        break;
                    case 23:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.a0(3);
                        break;
                    case 24:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.b0(3);
                        nc6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(3);
                        nc6Var4.a0(2);
                        break;
                    case 27:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(28700);
                        nc6Var6.a0(16388);
                        break;
                }
            }
        });
        nx8 nx8Var31 = new nx8(8, of6.L0(2131751747), "contactJoinedRow", of6.L0(2131747636), R.drawable.msg_notifications, new ax1(eVar, (byte) 27));
        nx8Var31.h = "tg://settings/notifications/new-contacts";
        final byte b6 = 28;
        nx8 nx8Var32 = new nx8(9, of6.L0(2131746942), "pinnedMessageRow", of6.L0(2131747636), R.drawable.msg_notifications, new Runnable() { // from class: ix8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b6;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                    case 1:
                        cn9.o(0, eVar2);
                        break;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        eVar2.presentFragment(new ts(0));
                        break;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 9, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new ts(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(3);
                        nc6Var.a0(2);
                        break;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 15:
                        eVar2.presentFragment(new v99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 6, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        break;
                    case 19:
                        cq8 cq8Var3 = new cq8(eVar2, 7, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        break;
                    case 20:
                        cq8 cq8Var4 = new cq8(eVar2, 10, false);
                        cq8Var4.A0();
                        eVar2.showDialog(cq8Var4);
                        break;
                    case 21:
                        cq8 cq8Var5 = new cq8(eVar2, 12, false);
                        cq8Var5.A0();
                        eVar2.showDialog(cq8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new nc6());
                        break;
                    case 23:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.a0(3);
                        break;
                    case 24:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.b0(3);
                        nc6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(3);
                        nc6Var4.a0(2);
                        break;
                    case 27:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(28700);
                        nc6Var6.a0(16388);
                        break;
                }
            }
        });
        nx8Var32.h = "tg://settings/notifications/pinned-messages";
        nx8 nx8Var33 = new nx8(10, of6.L0(2131745826), "resetNotificationsRow", of6.L0(2131747636), R.drawable.msg_notifications, new Runnable() { // from class: jx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                int i = 0;
                e eVar2 = eVar;
                switch (b22) {
                    case 0:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(28700);
                        nc6Var.a0(8200);
                        break;
                    case 1:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.b0(28700);
                        nc6Var2.a0(4112);
                        break;
                    case 2:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.a0(360928);
                        break;
                    case 3:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(360928);
                        nc6Var4.a0(32);
                        break;
                    case 4:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.b0(360928);
                        nc6Var5.a0(64);
                        break;
                    case 5:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(360928);
                        nc6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        nc6 nc6Var7 = new nc6();
                        eVar2.presentFragment(nc6Var7);
                        nc6Var7.b0(360928);
                        nc6Var7.a0(256);
                        break;
                    case 8:
                        nc6 nc6Var8 = new nc6();
                        eVar2.presentFragment(nc6Var8);
                        nc6Var8.b0(360928);
                        nc6Var8.a0(32768);
                        break;
                    case 9:
                        nc6 nc6Var9 = new nc6();
                        eVar2.presentFragment(nc6Var9);
                        nc6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        nc6 nc6Var10 = new nc6();
                        eVar2.presentFragment(nc6Var10);
                        nc6Var10.a0(1024);
                        break;
                    case 12:
                        nc6 nc6Var11 = new nc6();
                        eVar2.presentFragment(nc6Var11);
                        nc6Var11.a0(2048);
                        break;
                    case 13:
                        nc6 nc6Var12 = new nc6();
                        eVar2.presentFragment(nc6Var12);
                        while (true) {
                            ArrayList arrayList = nc6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((hc6) arrayList.get(i)).f) {
                                nc6Var12.b.j1(new dh(nc6Var12, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 17:
                        cq8 cq8Var = new cq8(eVar2, 0, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        break;
                    case 18:
                        eVar2.showDialog(qj.R(eVar2, null));
                        break;
                    case 19:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131743879, null));
                        break;
                    case 20:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131746497, null));
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 27:
                        cq8 cq8Var2 = new cq8(eVar2, 11, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        break;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        break;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                }
            }
        });
        nx8Var33.h = "tg://settings/notifications/reset";
        nx8 nx8Var34 = new nx8(11, of6.L0(2131747590), "notificationsServiceRow", of6.L0(2131747636), R.drawable.msg_notifications, new Runnable() { // from class: jx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                int i = 0;
                e eVar2 = eVar;
                switch (b22) {
                    case 0:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(28700);
                        nc6Var.a0(8200);
                        break;
                    case 1:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.b0(28700);
                        nc6Var2.a0(4112);
                        break;
                    case 2:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.a0(360928);
                        break;
                    case 3:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(360928);
                        nc6Var4.a0(32);
                        break;
                    case 4:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.b0(360928);
                        nc6Var5.a0(64);
                        break;
                    case 5:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(360928);
                        nc6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        nc6 nc6Var7 = new nc6();
                        eVar2.presentFragment(nc6Var7);
                        nc6Var7.b0(360928);
                        nc6Var7.a0(256);
                        break;
                    case 8:
                        nc6 nc6Var8 = new nc6();
                        eVar2.presentFragment(nc6Var8);
                        nc6Var8.b0(360928);
                        nc6Var8.a0(32768);
                        break;
                    case 9:
                        nc6 nc6Var9 = new nc6();
                        eVar2.presentFragment(nc6Var9);
                        nc6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        nc6 nc6Var10 = new nc6();
                        eVar2.presentFragment(nc6Var10);
                        nc6Var10.a0(1024);
                        break;
                    case 12:
                        nc6 nc6Var11 = new nc6();
                        eVar2.presentFragment(nc6Var11);
                        nc6Var11.a0(2048);
                        break;
                    case 13:
                        nc6 nc6Var12 = new nc6();
                        eVar2.presentFragment(nc6Var12);
                        while (true) {
                            ArrayList arrayList = nc6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((hc6) arrayList.get(i)).f) {
                                nc6Var12.b.j1(new dh(nc6Var12, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 17:
                        cq8 cq8Var = new cq8(eVar2, 0, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        break;
                    case 18:
                        eVar2.showDialog(qj.R(eVar2, null));
                        break;
                    case 19:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131743879, null));
                        break;
                    case 20:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131746497, null));
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 27:
                        cq8 cq8Var2 = new cq8(eVar2, 11, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        break;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        break;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                }
            }
        });
        final byte b7 = 22;
        nx8 nx8Var35 = new nx8(12, of6.L0(2131747589), "notificationsServiceConnectionRow", of6.L0(2131747636), R.drawable.msg_notifications, new Runnable() { // from class: jx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b7;
                int i = 0;
                e eVar2 = eVar;
                switch (b22) {
                    case 0:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(28700);
                        nc6Var.a0(8200);
                        break;
                    case 1:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.b0(28700);
                        nc6Var2.a0(4112);
                        break;
                    case 2:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.a0(360928);
                        break;
                    case 3:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(360928);
                        nc6Var4.a0(32);
                        break;
                    case 4:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.b0(360928);
                        nc6Var5.a0(64);
                        break;
                    case 5:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(360928);
                        nc6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        nc6 nc6Var7 = new nc6();
                        eVar2.presentFragment(nc6Var7);
                        nc6Var7.b0(360928);
                        nc6Var7.a0(256);
                        break;
                    case 8:
                        nc6 nc6Var8 = new nc6();
                        eVar2.presentFragment(nc6Var8);
                        nc6Var8.b0(360928);
                        nc6Var8.a0(32768);
                        break;
                    case 9:
                        nc6 nc6Var9 = new nc6();
                        eVar2.presentFragment(nc6Var9);
                        nc6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        nc6 nc6Var10 = new nc6();
                        eVar2.presentFragment(nc6Var10);
                        nc6Var10.a0(1024);
                        break;
                    case 12:
                        nc6 nc6Var11 = new nc6();
                        eVar2.presentFragment(nc6Var11);
                        nc6Var11.a0(2048);
                        break;
                    case 13:
                        nc6 nc6Var12 = new nc6();
                        eVar2.presentFragment(nc6Var12);
                        while (true) {
                            ArrayList arrayList = nc6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((hc6) arrayList.get(i)).f) {
                                nc6Var12.b.j1(new dh(nc6Var12, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 17:
                        cq8 cq8Var = new cq8(eVar2, 0, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        break;
                    case 18:
                        eVar2.showDialog(qj.R(eVar2, null));
                        break;
                    case 19:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131743879, null));
                        break;
                    case 20:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131746497, null));
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 27:
                        cq8 cq8Var2 = new cq8(eVar2, 11, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        break;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        break;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                }
            }
        });
        final byte b8 = 23;
        nx8 nx8Var36 = new nx8(13, of6.L0(2131745989), "repeatRow", of6.L0(2131747636), R.drawable.msg_notifications, new Runnable() { // from class: jx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b8;
                int i = 0;
                e eVar2 = eVar;
                switch (b22) {
                    case 0:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(28700);
                        nc6Var.a0(8200);
                        break;
                    case 1:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.b0(28700);
                        nc6Var2.a0(4112);
                        break;
                    case 2:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.a0(360928);
                        break;
                    case 3:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(360928);
                        nc6Var4.a0(32);
                        break;
                    case 4:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.b0(360928);
                        nc6Var5.a0(64);
                        break;
                    case 5:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(360928);
                        nc6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        nc6 nc6Var7 = new nc6();
                        eVar2.presentFragment(nc6Var7);
                        nc6Var7.b0(360928);
                        nc6Var7.a0(256);
                        break;
                    case 8:
                        nc6 nc6Var8 = new nc6();
                        eVar2.presentFragment(nc6Var8);
                        nc6Var8.b0(360928);
                        nc6Var8.a0(32768);
                        break;
                    case 9:
                        nc6 nc6Var9 = new nc6();
                        eVar2.presentFragment(nc6Var9);
                        nc6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        nc6 nc6Var10 = new nc6();
                        eVar2.presentFragment(nc6Var10);
                        nc6Var10.a0(1024);
                        break;
                    case 12:
                        nc6 nc6Var11 = new nc6();
                        eVar2.presentFragment(nc6Var11);
                        nc6Var11.a0(2048);
                        break;
                    case 13:
                        nc6 nc6Var12 = new nc6();
                        eVar2.presentFragment(nc6Var12);
                        while (true) {
                            ArrayList arrayList = nc6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((hc6) arrayList.get(i)).f) {
                                nc6Var12.b.j1(new dh(nc6Var12, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 17:
                        cq8 cq8Var = new cq8(eVar2, 0, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        break;
                    case 18:
                        eVar2.showDialog(qj.R(eVar2, null));
                        break;
                    case 19:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131743879, null));
                        break;
                    case 20:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131746497, null));
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 27:
                        cq8 cq8Var2 = new cq8(eVar2, 11, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        break;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        break;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                }
            }
        });
        final byte b9 = 24;
        nx8 nx8Var37 = new nx8(100, of6.L0(2131746487), R.drawable.msg_secret, new Runnable() { // from class: jx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b9;
                int i = 0;
                e eVar2 = eVar;
                switch (b22) {
                    case 0:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(28700);
                        nc6Var.a0(8200);
                        break;
                    case 1:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.b0(28700);
                        nc6Var2.a0(4112);
                        break;
                    case 2:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.a0(360928);
                        break;
                    case 3:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(360928);
                        nc6Var4.a0(32);
                        break;
                    case 4:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.b0(360928);
                        nc6Var5.a0(64);
                        break;
                    case 5:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(360928);
                        nc6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        nc6 nc6Var7 = new nc6();
                        eVar2.presentFragment(nc6Var7);
                        nc6Var7.b0(360928);
                        nc6Var7.a0(256);
                        break;
                    case 8:
                        nc6 nc6Var8 = new nc6();
                        eVar2.presentFragment(nc6Var8);
                        nc6Var8.b0(360928);
                        nc6Var8.a0(32768);
                        break;
                    case 9:
                        nc6 nc6Var9 = new nc6();
                        eVar2.presentFragment(nc6Var9);
                        nc6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        nc6 nc6Var10 = new nc6();
                        eVar2.presentFragment(nc6Var10);
                        nc6Var10.a0(1024);
                        break;
                    case 12:
                        nc6 nc6Var11 = new nc6();
                        eVar2.presentFragment(nc6Var11);
                        nc6Var11.a0(2048);
                        break;
                    case 13:
                        nc6 nc6Var12 = new nc6();
                        eVar2.presentFragment(nc6Var12);
                        while (true) {
                            ArrayList arrayList = nc6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((hc6) arrayList.get(i)).f) {
                                nc6Var12.b.j1(new dh(nc6Var12, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 17:
                        cq8 cq8Var = new cq8(eVar2, 0, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        break;
                    case 18:
                        eVar2.showDialog(qj.R(eVar2, null));
                        break;
                    case 19:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131743879, null));
                        break;
                    case 20:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131746497, null));
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 27:
                        cq8 cq8Var2 = new cq8(eVar2, 11, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        break;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        break;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                }
            }
        });
        nx8Var37.h = "tg://settings/privacy";
        final byte b10 = 25;
        nx8 nx8Var38 = new nx8(ds7.t1, of6.L0(2131743579), of6.L0(2131746487), R.drawable.msg2_secret, new Runnable() { // from class: jx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b10;
                int i = 0;
                e eVar2 = eVar;
                switch (b22) {
                    case 0:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(28700);
                        nc6Var.a0(8200);
                        break;
                    case 1:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.b0(28700);
                        nc6Var2.a0(4112);
                        break;
                    case 2:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.a0(360928);
                        break;
                    case 3:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(360928);
                        nc6Var4.a0(32);
                        break;
                    case 4:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.b0(360928);
                        nc6Var5.a0(64);
                        break;
                    case 5:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(360928);
                        nc6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        nc6 nc6Var7 = new nc6();
                        eVar2.presentFragment(nc6Var7);
                        nc6Var7.b0(360928);
                        nc6Var7.a0(256);
                        break;
                    case 8:
                        nc6 nc6Var8 = new nc6();
                        eVar2.presentFragment(nc6Var8);
                        nc6Var8.b0(360928);
                        nc6Var8.a0(32768);
                        break;
                    case 9:
                        nc6 nc6Var9 = new nc6();
                        eVar2.presentFragment(nc6Var9);
                        nc6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        nc6 nc6Var10 = new nc6();
                        eVar2.presentFragment(nc6Var10);
                        nc6Var10.a0(1024);
                        break;
                    case 12:
                        nc6 nc6Var11 = new nc6();
                        eVar2.presentFragment(nc6Var11);
                        nc6Var11.a0(2048);
                        break;
                    case 13:
                        nc6 nc6Var12 = new nc6();
                        eVar2.presentFragment(nc6Var12);
                        while (true) {
                            ArrayList arrayList = nc6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((hc6) arrayList.get(i)).f) {
                                nc6Var12.b.j1(new dh(nc6Var12, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 17:
                        cq8 cq8Var = new cq8(eVar2, 0, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        break;
                    case 18:
                        eVar2.showDialog(qj.R(eVar2, null));
                        break;
                    case 19:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131743879, null));
                        break;
                    case 20:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131746497, null));
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 27:
                        cq8 cq8Var2 = new cq8(eVar2, 11, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        break;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        break;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                }
            }
        });
        nx8Var38.h = "tg://settings/privacy/2sv";
        final byte b11 = 0;
        nx8 nx8Var39 = new nx8(ds7.H1, of6.L0(2131753835), of6.L0(2131746487), R.drawable.msg2_secret, new Runnable() { // from class: kx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b12 = b11;
                e eVar2 = eVar;
                int i = currentAccount;
                switch (b12) {
                    case 0:
                        if (xgc.h(i).q0 >= 0) {
                            eVar2.presentFragment(new t70());
                            break;
                        }
                        break;
                    default:
                        if (!xgc.h(i).p()) {
                            b41 b0 = b41.b0(eVar2);
                            b0.getClass();
                            a31 a31Var = new a31(b0.X(), null);
                            byte b13 = 0;
                            a31Var.h(R.raw.voip_muted, new String[0]);
                            String M0 = of6.M0(2131746471, null);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                            int indexOf = M0.indexOf(42);
                            int lastIndexOf = M0.lastIndexOf(42);
                            if (indexOf >= 0) {
                                spannableStringBuilder.replace(indexOf, lastIndexOf + 1, (CharSequence) M0.substring(indexOf + 1, lastIndexOf));
                                spannableStringBuilder.setSpan(new y31(b0, b13), indexOf, lastIndexOf - 1, 33);
                            }
                            a31Var.b.setText(spannableStringBuilder);
                            a31Var.b.setSingleLine(false);
                            a31Var.b.setMaxLines(2);
                            b0.b(a31Var, 2750).j();
                            break;
                        } else {
                            eVar2.presentFragment(new PrivacyControlActivity(8, true));
                            break;
                        }
                }
            }
        });
        nx8Var39.h = "tg://settings/privacy/auto-delete";
        final byte b12 = 26;
        nx8 nx8Var40 = new nx8(ds7.s1, of6.L0(2131747371), of6.L0(2131746487), R.drawable.msg2_secret, new Runnable() { // from class: jx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b12;
                int i = 0;
                e eVar2 = eVar;
                switch (b22) {
                    case 0:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(28700);
                        nc6Var.a0(8200);
                        break;
                    case 1:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.b0(28700);
                        nc6Var2.a0(4112);
                        break;
                    case 2:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.a0(360928);
                        break;
                    case 3:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(360928);
                        nc6Var4.a0(32);
                        break;
                    case 4:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.b0(360928);
                        nc6Var5.a0(64);
                        break;
                    case 5:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(360928);
                        nc6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        nc6 nc6Var7 = new nc6();
                        eVar2.presentFragment(nc6Var7);
                        nc6Var7.b0(360928);
                        nc6Var7.a0(256);
                        break;
                    case 8:
                        nc6 nc6Var8 = new nc6();
                        eVar2.presentFragment(nc6Var8);
                        nc6Var8.b0(360928);
                        nc6Var8.a0(32768);
                        break;
                    case 9:
                        nc6 nc6Var9 = new nc6();
                        eVar2.presentFragment(nc6Var9);
                        nc6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        nc6 nc6Var10 = new nc6();
                        eVar2.presentFragment(nc6Var10);
                        nc6Var10.a0(1024);
                        break;
                    case 12:
                        nc6 nc6Var11 = new nc6();
                        eVar2.presentFragment(nc6Var11);
                        nc6Var11.a0(2048);
                        break;
                    case 13:
                        nc6 nc6Var12 = new nc6();
                        eVar2.presentFragment(nc6Var12);
                        while (true) {
                            ArrayList arrayList = nc6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((hc6) arrayList.get(i)).f) {
                                nc6Var12.b.j1(new dh(nc6Var12, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 17:
                        cq8 cq8Var = new cq8(eVar2, 0, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        break;
                    case 18:
                        eVar2.showDialog(qj.R(eVar2, null));
                        break;
                    case 19:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131743879, null));
                        break;
                    case 20:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131746497, null));
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 27:
                        cq8 cq8Var2 = new cq8(eVar2, 11, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        break;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        break;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                }
            }
        });
        nx8Var40.h = "tg://settings/privacy/passcode";
        nx8 nx8Var41 = null;
        if (lka.h1) {
            nx8Var = nx8Var38;
            final byte b13 = 29;
            nx8Var2 = new nx8(ds7.I1, of6.L0(2131751159), "emailLoginRow", of6.L0(2131746487), R.drawable.msg2_secret, new Runnable() { // from class: jx8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b13;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b22) {
                        case 0:
                            nc6 nc6Var = new nc6();
                            eVar2.presentFragment(nc6Var);
                            nc6Var.b0(28700);
                            nc6Var.a0(8200);
                            break;
                        case 1:
                            nc6 nc6Var2 = new nc6();
                            eVar2.presentFragment(nc6Var2);
                            nc6Var2.b0(28700);
                            nc6Var2.a0(4112);
                            break;
                        case 2:
                            nc6 nc6Var3 = new nc6();
                            eVar2.presentFragment(nc6Var3);
                            nc6Var3.a0(360928);
                            break;
                        case 3:
                            nc6 nc6Var4 = new nc6();
                            eVar2.presentFragment(nc6Var4);
                            nc6Var4.b0(360928);
                            nc6Var4.a0(32);
                            break;
                        case 4:
                            nc6 nc6Var5 = new nc6();
                            eVar2.presentFragment(nc6Var5);
                            nc6Var5.b0(360928);
                            nc6Var5.a0(64);
                            break;
                        case 5:
                            nc6 nc6Var6 = new nc6();
                            eVar2.presentFragment(nc6Var6);
                            nc6Var6.b0(360928);
                            nc6Var6.a0(128);
                            break;
                        case 6:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            break;
                        case 7:
                            nc6 nc6Var7 = new nc6();
                            eVar2.presentFragment(nc6Var7);
                            nc6Var7.b0(360928);
                            nc6Var7.a0(256);
                            break;
                        case 8:
                            nc6 nc6Var8 = new nc6();
                            eVar2.presentFragment(nc6Var8);
                            nc6Var8.b0(360928);
                            nc6Var8.a0(32768);
                            break;
                        case 9:
                            nc6 nc6Var9 = new nc6();
                            eVar2.presentFragment(nc6Var9);
                            nc6Var9.a0(512);
                            break;
                        case 10:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 11:
                            nc6 nc6Var10 = new nc6();
                            eVar2.presentFragment(nc6Var10);
                            nc6Var10.a0(1024);
                            break;
                        case 12:
                            nc6 nc6Var11 = new nc6();
                            eVar2.presentFragment(nc6Var11);
                            nc6Var11.a0(2048);
                            break;
                        case 13:
                            nc6 nc6Var12 = new nc6();
                            eVar2.presentFragment(nc6Var12);
                            while (true) {
                                ArrayList arrayList = nc6Var12.s;
                                if (i >= arrayList.size()) {
                                    break;
                                } else if (((hc6) arrayList.get(i)).f) {
                                    nc6Var12.b.j1(new dh(nc6Var12, i, (byte) 11));
                                    break;
                                } else {
                                    i++;
                                }
                            }
                        case 14:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            break;
                        case 15:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            break;
                        case 16:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            break;
                        case 17:
                            cq8 cq8Var = new cq8(eVar2, 0, false);
                            cq8Var.A0();
                            eVar2.showDialog(cq8Var);
                            break;
                        case 18:
                            eVar2.showDialog(qj.R(eVar2, null));
                            break;
                        case 19:
                            k11.u(eVar2.getParentActivity(), of6.M0(2131743879, null));
                            break;
                        case 20:
                            k11.u(eVar2.getParentActivity(), of6.M0(2131746497, null));
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 23:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 24:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            break;
                        case 25:
                            eVar2.presentFragment(new TwoStepVerificationActivity());
                            break;
                        case 26:
                            eVar2.presentFragment(PasscodeActivity.n0());
                            break;
                        case 27:
                            cq8 cq8Var2 = new cq8(eVar2, 11, false);
                            cq8Var2.A0();
                            eVar2.showDialog(cq8Var2);
                            break;
                        case 28:
                            eVar2.presentFragment(new u8(3));
                            break;
                        default:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            break;
                    }
                }
            });
            nx8Var2.h = "tg://settings/privacy/login-email";
        } else {
            nx8Var = nx8Var38;
            nx8Var2 = null;
        }
        final byte b14 = 0;
        nx8 nx8Var42 = new nx8(101, of6.L0(2131753666), of6.L0(2131746487), R.drawable.msg_secret, new Runnable() { // from class: lx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b14;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        ct8 ct8Var = new ct8();
                        ct8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ct8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 1, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 2, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new x71());
                        return;
                    case 28:
                        eVar2.presentFragment(new x71());
                        return;
                    default:
                        cq8 cq8Var3 = new cq8(eVar2, 8, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (xgc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rl6(i));
                }
            }
        });
        nx8Var42.h = "tg://settings/privacy/blocked";
        final byte b15 = 1;
        nx8 nx8Var43 = new nx8(ds7.u1, of6.L0(2131745266), R.drawable.msg2_secret, new Runnable() { // from class: lx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b15;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        ct8 ct8Var = new ct8();
                        ct8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ct8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 1, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 2, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new x71());
                        return;
                    case 28:
                        eVar2.presentFragment(new x71());
                        return;
                    default:
                        cq8 cq8Var3 = new cq8(eVar2, 8, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (xgc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rl6(i));
                }
            }
        });
        nx8Var43.h = "tg://settings/devices";
        final byte b16 = 2;
        nx8 nx8Var44 = new nx8(ds7.p1, of6.L0(2131746506), of6.L0(2131746487), R.drawable.msg_secret, new Runnable() { // from class: lx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b16;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        ct8 ct8Var = new ct8();
                        ct8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ct8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 1, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 2, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new x71());
                        return;
                    case 28:
                        eVar2.presentFragment(new x71());
                        return;
                    default:
                        cq8 cq8Var3 = new cq8(eVar2, 8, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (xgc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rl6(i));
                }
            }
        });
        nx8Var44.h = "tg://settings/privacy/phone-number/";
        final byte b17 = 3;
        nx8 nx8Var45 = new nx8(ds7.m1, of6.L0(2131746531), of6.L0(2131746487), R.drawable.msg_secret, new Runnable() { // from class: lx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b17;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        ct8 ct8Var = new ct8();
                        ct8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ct8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 1, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 2, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new x71());
                        return;
                    case 28:
                        eVar2.presentFragment(new x71());
                        return;
                    default:
                        cq8 cq8Var3 = new cq8(eVar2, 8, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (xgc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rl6(i));
                }
            }
        });
        nx8Var45.h = "tg://settings/privacy/last-seen";
        final byte b18 = 4;
        nx8 nx8Var46 = new nx8(ds7.n1, of6.L0(2131746493), of6.L0(2131746487), R.drawable.msg_secret, new Runnable() { // from class: lx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b18;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        ct8 ct8Var = new ct8();
                        ct8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ct8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 1, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 2, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new x71());
                        return;
                    case 28:
                        eVar2.presentFragment(new x71());
                        return;
                    default:
                        cq8 cq8Var3 = new cq8(eVar2, 8, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (xgc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rl6(i));
                }
            }
        });
        nx8Var46.h = "tg://settings/privacy/profile-photos";
        final byte b19 = 5;
        nx8 nx8Var47 = new nx8(ds7.o1, of6.L0(2131746553), of6.L0(2131746487), R.drawable.msg_secret, new Runnable() { // from class: lx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b19;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        ct8 ct8Var = new ct8();
                        ct8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ct8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 1, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 2, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new x71());
                        return;
                    case 28:
                        eVar2.presentFragment(new x71());
                        return;
                    default:
                        cq8 cq8Var3 = new cq8(eVar2, 8, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (xgc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rl6(i));
                }
            }
        });
        nx8Var47.h = "tg://settings/privacy/forwards";
        final byte b20 = 6;
        nx8 nx8Var48 = new nx8(ds7.F1, of6.L0(2131746516), of6.L0(2131746487), R.drawable.msg_secret, new Runnable() { // from class: lx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b20;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        ct8 ct8Var = new ct8();
                        ct8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ct8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 1, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 2, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new x71());
                        return;
                    case 28:
                        eVar2.presentFragment(new x71());
                        return;
                    default:
                        cq8 cq8Var3 = new cq8(eVar2, 8, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (xgc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rl6(i));
                }
            }
        });
        nx8Var48.h = "tg://settings/privacy/calls/p2p";
        final byte b21 = 7;
        nx8 nx8Var49 = new nx8(ds7.q1, of6.L0(2131752569), of6.L0(2131746487), R.drawable.msg_secret, new Runnable() { // from class: lx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b21;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        ct8 ct8Var = new ct8();
                        ct8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ct8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 1, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 2, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new x71());
                        return;
                    case 28:
                        eVar2.presentFragment(new x71());
                        return;
                    default:
                        cq8 cq8Var3 = new cq8(eVar2, 8, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (xgc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rl6(i));
                }
            }
        });
        nx8Var49.h = "tg://settings/privacy/calls";
        final byte b22 = 9;
        nx8 nx8Var50 = new nx8(ds7.r1, of6.L0(2131746533), of6.L0(2131746487), R.drawable.msg_secret, new Runnable() { // from class: lx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b22;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        ct8 ct8Var = new ct8();
                        ct8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ct8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 1, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 2, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new x71());
                        return;
                    case 28:
                        eVar2.presentFragment(new x71());
                        return;
                    default:
                        cq8 cq8Var3 = new cq8(eVar2, 8, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (xgc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rl6(i));
                }
            }
        });
        nx8Var50.h = "tg://settings/privacy/invites";
        final byte b23 = 1;
        nx8 nx8Var51 = new nx8(ds7.G1, of6.L0(2131746474), of6.L0(2131746487), R.drawable.msg_secret, new Runnable() { // from class: kx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b23;
                e eVar2 = eVar;
                int i = currentAccount;
                switch (b122) {
                    case 0:
                        if (xgc.h(i).q0 >= 0) {
                            eVar2.presentFragment(new t70());
                            break;
                        }
                        break;
                    default:
                        if (!xgc.h(i).p()) {
                            b41 b0 = b41.b0(eVar2);
                            b0.getClass();
                            a31 a31Var = new a31(b0.X(), null);
                            byte b132 = 0;
                            a31Var.h(R.raw.voip_muted, new String[0]);
                            String M0 = of6.M0(2131746471, null);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                            int indexOf = M0.indexOf(42);
                            int lastIndexOf = M0.lastIndexOf(42);
                            if (indexOf >= 0) {
                                spannableStringBuilder.replace(indexOf, lastIndexOf + 1, (CharSequence) M0.substring(indexOf + 1, lastIndexOf));
                                spannableStringBuilder.setSpan(new y31(b0, b132), indexOf, lastIndexOf - 1, 33);
                            }
                            a31Var.b.setText(spannableStringBuilder);
                            a31Var.b.setSingleLine(false);
                            a31Var.b.setMaxLines(2);
                            b0.b(a31Var, 2750).j();
                            break;
                        } else {
                            eVar2.presentFragment(new PrivacyControlActivity(8, true));
                            break;
                        }
                }
            }
        });
        nx8Var51.h = "tg://settings/privacy/voice";
        if (yg7.s1(currentAccount).l4.V0.f()) {
            nx8Var3 = nx8Var51;
            final byte b24 = 11;
            nx8Var4 = new nx8(121, of6.L0(2131754156), "newChatsRow", of6.L0(2131746487), R.drawable.msg2_secret, new Runnable() { // from class: lx8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b32 = b24;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b32) {
                        case 0:
                            ct8 ct8Var = new ct8();
                            ct8Var.getMessagesController().F0(true);
                            eVar2.presentFragment(ct8Var);
                            return;
                        case 1:
                            eVar2.presentFragment(new SessionsActivity(0));
                            return;
                        case 2:
                            eVar2.presentFragment(new PrivacyControlActivity(6, true));
                            return;
                        case 3:
                            eVar2.presentFragment(new PrivacyControlActivity(0, true));
                            return;
                        case 4:
                            eVar2.presentFragment(new PrivacyControlActivity(4, true));
                            return;
                        case 5:
                            eVar2.presentFragment(new PrivacyControlActivity(5, true));
                            return;
                        case 6:
                            eVar2.presentFragment(new PrivacyControlActivity(3, true));
                            return;
                        case 7:
                            eVar2.presentFragment(new PrivacyControlActivity(2, true));
                            return;
                        case 8:
                            cq8 cq8Var = new cq8(eVar2, 1, false);
                            cq8Var.A0();
                            eVar2.showDialog(cq8Var);
                            return;
                        case 9:
                            eVar2.presentFragment(new PrivacyControlActivity(1, true));
                            return;
                        case 10:
                            break;
                        case 11:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 12:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 13:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 14:
                            eVar2.presentFragment(new SessionsActivity(1));
                            return;
                        case 15:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 16:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 17:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 18:
                            cq8 cq8Var2 = new cq8(eVar2, 2, false);
                            cq8Var2.A0();
                            eVar2.showDialog(cq8Var2);
                            return;
                        case 19:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 20:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            eVar2.presentFragment(new SessionsActivity(0));
                            return;
                        case 23:
                            eVar2.presentFragment(new SessionsActivity(0));
                            return;
                        case 24:
                            SessionsActivity sessionsActivity = new SessionsActivity(0);
                            sessionsActivity.W = true;
                            eVar2.presentFragment(sessionsActivity);
                            return;
                        case 25:
                            eVar2.presentFragment(new DataSettingsActivity());
                            return;
                        case 26:
                            eVar2.presentFragment(new DataSettingsActivity());
                            return;
                        case 27:
                            eVar2.presentFragment(new x71());
                            return;
                        case 28:
                            eVar2.presentFragment(new x71());
                            return;
                        default:
                            cq8 cq8Var3 = new cq8(eVar2, 8, false);
                            cq8Var3.A0();
                            eVar2.showDialog(cq8Var3);
                            return;
                    }
                    while (true) {
                        if (i >= 4) {
                            i = -1;
                        } else if (xgc.h(i).o()) {
                            i++;
                        }
                    }
                    if (i >= 0) {
                        eVar2.presentFragment(new rl6(i));
                    }
                }
            });
            nx8Var4.h = "tg://settings/privacy/archive-and-mute";
        } else {
            nx8Var3 = nx8Var51;
            nx8Var4 = null;
        }
        final byte b25 = 12;
        nx8 nx8Var52 = new nx8(ds7.w1, of6.L0(2131751553), "deleteAccountRow", of6.L0(2131746487), R.drawable.msg2_secret, new Runnable() { // from class: lx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b25;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        ct8 ct8Var = new ct8();
                        ct8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ct8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 1, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 2, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new x71());
                        return;
                    case 28:
                        eVar2.presentFragment(new x71());
                        return;
                    default:
                        cq8 cq8Var3 = new cq8(eVar2, 8, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (xgc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rl6(i));
                }
            }
        });
        nx8Var52.h = "tg://settings/privacy/self-destruct";
        final byte b26 = 13;
        nx8 nx8Var53 = new nx8(ds7.x1, of6.L0(2131746513), "paymentsClearRow", of6.L0(2131746487), R.drawable.msg2_secret, new Runnable() { // from class: lx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b26;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        ct8 ct8Var = new ct8();
                        ct8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ct8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 1, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 2, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new x71());
                        return;
                    case 28:
                        eVar2.presentFragment(new x71());
                        return;
                    default:
                        cq8 cq8Var3 = new cq8(eVar2, 8, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (xgc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rl6(i));
                }
            }
        });
        nx8Var53.h = "tg://settings/privacy/data-settings/clear-payment-info";
        final byte b27 = 14;
        nx8 nx8Var54 = new nx8(ds7.y1, of6.L0(2131742455), of6.L0(2131746487), R.drawable.msg2_secret, new Runnable() { // from class: lx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b27;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        ct8 ct8Var = new ct8();
                        ct8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ct8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 1, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 2, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new x71());
                        return;
                    case 28:
                        eVar2.presentFragment(new x71());
                        return;
                    default:
                        cq8 cq8Var3 = new cq8(eVar2, 8, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (xgc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rl6(i));
                }
            }
        });
        nx8Var54.h = "tg://settings/privacy/active-websites";
        final byte b28 = 15;
        nx8 nx8Var55 = new nx8(ds7.z1, of6.L0(2131743935), "contactsDeleteRow", of6.L0(2131746487), R.drawable.msg2_secret, new Runnable() { // from class: lx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b28;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        ct8 ct8Var = new ct8();
                        ct8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ct8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 1, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 2, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new x71());
                        return;
                    case 28:
                        eVar2.presentFragment(new x71());
                        return;
                    default:
                        cq8 cq8Var3 = new cq8(eVar2, 8, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (xgc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rl6(i));
                }
            }
        });
        nx8Var55.h = "tg://settings/privacy/data-settings/delete-synced";
        final byte b29 = 16;
        nx8 nx8Var56 = new nx8(ds7.A1, of6.L0(2131743937), "contactsSyncRow", of6.L0(2131746487), R.drawable.msg2_secret, new Runnable() { // from class: lx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b29;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        ct8 ct8Var = new ct8();
                        ct8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ct8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 1, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 2, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new x71());
                        return;
                    case 28:
                        eVar2.presentFragment(new x71());
                        return;
                    default:
                        cq8 cq8Var3 = new cq8(eVar2, 8, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (xgc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rl6(i));
                }
            }
        });
        nx8Var56.h = "tg://settings/privacy/data-settings/sync-contacts";
        final byte b30 = 17;
        nx8 nx8Var57 = new nx8(ds7.B1, of6.L0(2131744051), "contactsSuggestRow", of6.L0(2131746487), R.drawable.msg2_secret, new Runnable() { // from class: lx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b30;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        ct8 ct8Var = new ct8();
                        ct8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ct8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 1, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 2, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new x71());
                        return;
                    case 28:
                        eVar2.presentFragment(new x71());
                        return;
                    default:
                        cq8 cq8Var3 = new cq8(eVar2, 8, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (xgc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rl6(i));
                }
            }
        });
        nx8Var57.h = "tg://settings/privacy/data-settings/suggest-contacts";
        final byte b31 = 19;
        nx8 nx8Var58 = new nx8(ds7.C1, of6.L0(2131748432), "secretMapRow", of6.L0(2131746487), R.drawable.msg2_secret, new Runnable() { // from class: lx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b31;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        ct8 ct8Var = new ct8();
                        ct8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ct8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 1, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 2, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new x71());
                        return;
                    case 28:
                        eVar2.presentFragment(new x71());
                        return;
                    default:
                        cq8 cq8Var3 = new cq8(eVar2, 8, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (xgc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rl6(i));
                }
            }
        });
        nx8Var58.h = "tg://settings/privacy/data-settings/map-provider";
        final byte b32 = 20;
        nx8 nx8Var59 = new nx8(ds7.D1, of6.L0(2131745399), "secretWebpageRow", of6.L0(2131746487), R.drawable.msg2_secret, new Runnable() { // from class: lx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b322 = b32;
                int i = 0;
                e eVar2 = eVar;
                switch (b322) {
                    case 0:
                        ct8 ct8Var = new ct8();
                        ct8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ct8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 1, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 2, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new x71());
                        return;
                    case 28:
                        eVar2.presentFragment(new x71());
                        return;
                    default:
                        cq8 cq8Var3 = new cq8(eVar2, 8, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (xgc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rl6(i));
                }
            }
        });
        nx8Var59.h = "tg://settings/privacy/data-settings/link-previews";
        final byte b33 = 22;
        nx8 nx8Var60 = new nx8(ds7.E1, of6.L0(2131751412), R.drawable.msg2_devices, new Runnable() { // from class: lx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b322 = b33;
                int i = 0;
                e eVar2 = eVar;
                switch (b322) {
                    case 0:
                        ct8 ct8Var = new ct8();
                        ct8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ct8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 1, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 2, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new x71());
                        return;
                    case 28:
                        eVar2.presentFragment(new x71());
                        return;
                    default:
                        cq8 cq8Var3 = new cq8(eVar2, 8, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (xgc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rl6(i));
                }
            }
        });
        nx8Var60.h = "tg://settings/devices";
        final byte b34 = 23;
        nx8 nx8Var61 = new nx8(121, of6.L0(2131743847), "terminateAllSessionsRow", of6.L0(2131751412), R.drawable.msg2_devices, new Runnable() { // from class: lx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b322 = b34;
                int i = 0;
                e eVar2 = eVar;
                switch (b322) {
                    case 0:
                        ct8 ct8Var = new ct8();
                        ct8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ct8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 1, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 2, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new x71());
                        return;
                    case 28:
                        eVar2.presentFragment(new x71());
                        return;
                    default:
                        cq8 cq8Var3 = new cq8(eVar2, 8, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (xgc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rl6(i));
                }
            }
        });
        nx8Var61.h = "tg://settings/devices/terminate-sessions";
        final byte b35 = 24;
        nx8 nx8Var62 = new nx8(ds7.F1, of6.L0(2131748660), of6.L0(2131751412), R.drawable.msg2_devices, new Runnable() { // from class: lx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b322 = b35;
                int i = 0;
                e eVar2 = eVar;
                switch (b322) {
                    case 0:
                        ct8 ct8Var = new ct8();
                        ct8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ct8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 1, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 2, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new x71());
                        return;
                    case 28:
                        eVar2.presentFragment(new x71());
                        return;
                    default:
                        cq8 cq8Var3 = new cq8(eVar2, 8, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (xgc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rl6(i));
                }
            }
        });
        nx8Var62.h = "tg://settings/devices/link-desktop";
        final byte b36 = 25;
        nx8 nx8Var63 = new nx8(ds7.d3, of6.L0(2131751634), R.drawable.msg2_data, new Runnable() { // from class: lx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b322 = b36;
                int i = 0;
                e eVar2 = eVar;
                switch (b322) {
                    case 0:
                        ct8 ct8Var = new ct8();
                        ct8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ct8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 1, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 2, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new x71());
                        return;
                    case 28:
                        eVar2.presentFragment(new x71());
                        return;
                    default:
                        cq8 cq8Var3 = new cq8(eVar2, 8, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (xgc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rl6(i));
                }
            }
        });
        nx8Var63.h = "tg://settings/privacy/data-settings";
        final byte b37 = 26;
        nx8 nx8Var64 = new nx8(ds7.e3, of6.L0(2131751633), "usageSectionRow", of6.L0(2131751634), R.drawable.msg2_data, new Runnable() { // from class: lx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b322 = b37;
                int i = 0;
                e eVar2 = eVar;
                switch (b322) {
                    case 0:
                        ct8 ct8Var = new ct8();
                        ct8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ct8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 1, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 2, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new x71());
                        return;
                    case 28:
                        eVar2.presentFragment(new x71());
                        return;
                    default:
                        cq8 cq8Var3 = new cq8(eVar2, 8, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (xgc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rl6(i));
                }
            }
        });
        final byte b38 = 27;
        nx8 nx8Var65 = new nx8(ds7.f3, of6.L0(2131744459), of6.L0(2131751634), R.drawable.msg2_data, new Runnable() { // from class: lx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b322 = b38;
                int i = 0;
                e eVar2 = eVar;
                switch (b322) {
                    case 0:
                        ct8 ct8Var = new ct8();
                        ct8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ct8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 1, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 2, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new x71());
                        return;
                    case 28:
                        eVar2.presentFragment(new x71());
                        return;
                    default:
                        cq8 cq8Var3 = new cq8(eVar2, 8, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (xgc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rl6(i));
                }
            }
        });
        nx8Var65.h = "tg://settings/data/storage";
        final byte b39 = 28;
        nx8 nx8Var66 = new nx8(203, of6.L0(2131748806), "keepMediaRow", of6.L0(2131751634), of6.L0(2131744459), R.drawable.msg2_data, new Runnable() { // from class: lx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b322 = b39;
                int i = 0;
                e eVar2 = eVar;
                switch (b322) {
                    case 0:
                        ct8 ct8Var = new ct8();
                        ct8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ct8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 1, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 2, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new x71());
                        return;
                    case 28:
                        eVar2.presentFragment(new x71());
                        return;
                    default:
                        cq8 cq8Var3 = new cq8(eVar2, 8, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (xgc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new rl6(i));
                }
            }
        });
        nx8 nx8Var67 = new nx8(ds7.h3, of6.L0(2131752032), "cacheRow", of6.L0(2131751634), of6.L0(2131744459), R.drawable.msg2_data, new mx8(eVar, (byte) 0));
        nx8 nx8Var68 = new nx8(ds7.i3, of6.L0(2131748517), "databaseRow", of6.L0(2131751634), of6.L0(2131744459), R.drawable.msg2_data, new mx8(eVar, (byte) 1));
        nx8 nx8Var69 = new nx8(ds7.j3, of6.L0(2131748041), of6.L0(2131751634), R.drawable.msg2_data, new mx8(eVar, (byte) 2));
        nx8Var69.h = "tg://settings/data/usage";
        nx8 nx8Var70 = new nx8(ds7.k3, of6.L0(2131753752), "mediaDownloadSectionRow", of6.L0(2131751634), R.drawable.msg2_data, new mx8(eVar, (byte) 4));
        nx8 nx8Var71 = new nx8(ds7.l3, of6.L0(2131742428), of6.L0(2131751634), R.drawable.msg2_data, new mx8(eVar, (byte) 5));
        nx8 nx8Var72 = new nx8(ds7.m3, of6.L0(2131742430), of6.L0(2131751634), R.drawable.msg2_data, new mx8(eVar, (byte) 6));
        nx8 nx8Var73 = new nx8(210, of6.L0(2131742429), of6.L0(2131751634), R.drawable.msg2_data, new mx8(eVar, (byte) 7));
        nx8 nx8Var74 = new nx8(ds7.n3, of6.L0(2131745825), "resetDownloadRow", of6.L0(2131751634), R.drawable.msg2_data, new mx8(eVar, (byte) 8));
        nx8Var74.h = "tg://settings/data/auto-download/reset";
        nx8 nx8Var75 = new nx8(ds7.r3, of6.L0(2131744077), "streamSectionRow", of6.L0(2131751634), R.drawable.msg2_data, new mx8(eVar, (byte) 9));
        nx8 nx8Var76 = new nx8(ds7.s3, of6.L0(2131751101), "enableStreamRow", of6.L0(2131751634), R.drawable.msg2_data, new mx8(eVar, (byte) 11));
        nx8 nx8Var77 = new nx8(ds7.t3, of6.L0(2131752569), "callsSectionRow", of6.L0(2131751634), R.drawable.msg2_data, new mx8(eVar, (byte) 12));
        nx8 nx8Var78 = new nx8(ds7.u3, of6.L0(2131742867), "useLessDataForCallsRow", of6.L0(2131751634), R.drawable.msg2_data, new mx8(eVar, (byte) 13));
        nx8Var78.h = "tg://settings/data/use-less-data";
        nx8 nx8Var79 = new nx8(ds7.v3, of6.L0(2131742896), "quickRepliesRow", of6.L0(2131751634), R.drawable.msg2_data, new mx8(eVar, (byte) 14));
        nx8 nx8Var80 = new nx8(ds7.w3, of6.L0(2131746315), of6.L0(2131751634), R.drawable.msg2_data, new mx8(eVar, (byte) 16));
        nx8Var80.h = "tg://settings/data/proxy";
        nx8 nx8Var81 = new nx8(ds7.v1, of6.L0(2131746557), "clearDraftsRow", of6.L0(2131751634), R.drawable.msg2_data, new mx8(eVar, (byte) 17));
        nx8Var81.h = "tg://settings/privacy/data-settings/delete-cloud-drafts";
        nx8 nx8Var82 = new nx8(ds7.y3, of6.L0(2131745644), "saveToGallerySectionRow", of6.L0(2131751634), R.drawable.msg2_data, new mx8(eVar, (byte) 18));
        nx8 nx8Var83 = new nx8(ds7.z3, of6.L0(2131745634), "saveToGalleryPeerRow", of6.L0(2131751634), of6.L0(2131745644), R.drawable.msg2_data, new mx8(eVar, (byte) 19));
        nx8Var83.h = "tg://settings/data/save-to-photos/chats";
        nx8 nx8Var84 = new nx8(ds7.A3, of6.L0(2131745641), "saveToGalleryGroupsRow", of6.L0(2131751634), of6.L0(2131745644), R.drawable.msg2_data, new mx8(eVar, (byte) 20));
        nx8Var84.h = "tg://settings/data/save-to-photos/groups";
        nx8 nx8Var85 = new nx8(ds7.B3, of6.L0(2131745643), "saveToGalleryChannelsRow", of6.L0(2131751634), of6.L0(2131745644), R.drawable.msg2_data, new ax1(eVar, (byte) 6));
        nx8Var85.h = "tg://settings/data/save-to-photos/channels";
        nx8 nx8Var86 = new nx8(ds7.W4, of6.L0(2131752167), R.drawable.msg2_discussion, new ax1(eVar, (byte) 7));
        nx8Var86.h = "tg://settings/appearance/themes";
        nx8 nx8Var87 = new nx8(ds7.X4, of6.L0(2131743830), "textSizeHeaderRow", of6.L0(2131752167), R.drawable.msg2_discussion, new ax1(eVar, (byte) 8));
        nx8Var87.h = "tg://settings/appearance/text-size";
        nx8 nx8Var88 = new nx8(ds7.Y4, of6.L0(2131752523), of6.L0(2131752167), R.drawable.msg2_discussion, new ax1(eVar, (byte) 9));
        nx8Var88.h = "tg://settings/appearance/wallpapers";
        nx8 nx8Var89 = new nx8(ds7.Z4, of6.L0(2131745253), null, of6.L0(2131752167), of6.L0(2131752201), R.drawable.msg2_discussion, new ax1(eVar, (byte) 10));
        nx8 nx8Var90 = new nx8(ds7.a5, of6.L0(2131745822), "resetRow", of6.L0(2131752167), of6.L0(2131752201), R.drawable.msg2_discussion, new ax1(eVar, (byte) 12));
        nx8 nx8Var91 = new nx8(ds7.c5, of6.L0(2131751968), "themeHeaderRow", of6.L0(2131752167), R.drawable.msg2_discussion, new ax1(eVar, (byte) 13));
        nx8 nx8Var92 = new nx8(ds7.p5, of6.L0(2131752851), null, of6.L0(2131752167), R.drawable.msg2_discussion, new ax1(eVar, (byte) 14));
        nx8 nx8Var93 = new nx8(ds7.q5, of6.L0(2131751669), "createNewThemeRow", of6.L0(2131752167), of6.L0(2131752851), R.drawable.msg2_discussion, new ax1(eVar, (byte) 15));
        nx8Var93.h = "tg://settings/appearance/themes/create";
        nx8 nx8Var94 = new nx8(ds7.r5, of6.L0(2131752813), "bubbleRadiusHeaderRow", of6.L0(2131752167), R.drawable.msg2_discussion, new ax1(eVar, (byte) 17));
        nx8Var94.h = "tg://settings/appearance/message-corners";
        nx8 nx8Var95 = new nx8(ds7.s5, of6.L0(2131752182), "chatListHeaderRow", of6.L0(2131752167), R.drawable.msg2_discussion, new ax1(eVar, (byte) 18));
        nx8 nx8Var96 = new nx8(ds7.t5, of6.L0(2131752179), "swipeGestureHeaderRow", of6.L0(2131752167), R.drawable.msg2_discussion, new ax1(eVar, (byte) 19));
        nx8 nx8Var97 = new nx8(ds7.u5, of6.L0(2131754225), "appIconHeaderRow", of6.L0(2131752167), R.drawable.msg2_discussion, new ax1(eVar, (byte) 20));
        nx8Var97.h = "tg://settings/appearance/app-icon";
        nx8 nx8Var98 = new nx8(ds7.b5, of6.L0(2131753769), of6.L0(2131752167), R.drawable.msg2_discussion, new ax1(eVar, (byte) 21));
        nx8 nx8Var99 = new nx8(ds7.y5, of6.L0(2131747967), "nextMediaTapRow", of6.L0(2131752167), R.drawable.msg2_discussion, new ax1(eVar, (byte) 22));
        nx8Var99.h = "tg://settings/appearance/tap-for-next-media";
        nx8 nx8Var100 = new nx8(ds7.x5, of6.L0(2131746141), "raiseToListenRow", of6.L0(2131752167), R.drawable.msg2_discussion, new ax1(eVar, (byte) 24));
        nx8Var100.h = "tg://settings/data/raise-to-listen";
        nx8 nx8Var101 = new nx8(ds7.g5, of6.L0(2131746139), "raiseToSpeakRow", of6.L0(2131752167), R.drawable.msg2_discussion, new ax1(eVar, (byte) 25));
        nx8Var101.h = "tg://settings/data/raise-to-speak";
        nx8 nx8Var102 = new nx8(ds7.w5, of6.L0(2131747146), "pauseOnMediaRow", of6.L0(2131752167), R.drawable.msg2_discussion, new ax1(eVar, (byte) 26));
        nx8Var102.h = "tg://settings/data/pause-music";
        nx8 nx8Var103 = new nx8(ds7.v5, of6.L0(2131748182), "bluetoothScoRow", of6.L0(2131752167), R.drawable.msg2_discussion, new ax1(eVar, (byte) 28));
        nx8 nx8Var104 = new nx8(ds7.e5, of6.L0(2131751395), "directShareRow", of6.L0(2131752167), R.drawable.msg2_discussion, new ax1(eVar, (byte) 29));
        final byte b40 = 0;
        nx8 nx8Var105 = new nx8(ds7.h5, of6.L0(2131745347), "sendByEnterRow", of6.L0(2131752167), R.drawable.msg2_discussion, new Runnable() { // from class: ix8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b40;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                    case 1:
                        cn9.o(0, eVar2);
                        break;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        eVar2.presentFragment(new ts(0));
                        break;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 9, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new ts(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(3);
                        nc6Var.a0(2);
                        break;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 15:
                        eVar2.presentFragment(new v99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 6, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        break;
                    case 19:
                        cq8 cq8Var3 = new cq8(eVar2, 7, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        break;
                    case 20:
                        cq8 cq8Var4 = new cq8(eVar2, 10, false);
                        cq8Var4.A0();
                        eVar2.showDialog(cq8Var4);
                        break;
                    case 21:
                        cq8 cq8Var5 = new cq8(eVar2, 12, false);
                        cq8Var5.A0();
                        eVar2.showDialog(cq8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new nc6());
                        break;
                    case 23:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.a0(3);
                        break;
                    case 24:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.b0(3);
                        nc6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(3);
                        nc6Var4.a0(2);
                        break;
                    case 27:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(28700);
                        nc6Var6.a0(16388);
                        break;
                }
            }
        });
        final byte b41 = 1;
        nx8 nx8Var106 = new nx8(ds7.o5, of6.L0(2131751324), "distanceRow", of6.L0(2131752167), R.drawable.msg2_discussion, new Runnable() { // from class: ix8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b41;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                    case 1:
                        cn9.o(0, eVar2);
                        break;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        eVar2.presentFragment(new ts(0));
                        break;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 9, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new ts(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(3);
                        nc6Var.a0(2);
                        break;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 15:
                        eVar2.presentFragment(new v99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 6, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        break;
                    case 19:
                        cq8 cq8Var3 = new cq8(eVar2, 7, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        break;
                    case 20:
                        cq8 cq8Var4 = new cq8(eVar2, 10, false);
                        cq8Var4.A0();
                        eVar2.showDialog(cq8Var4);
                        break;
                    case 21:
                        cq8 cq8Var5 = new cq8(eVar2, 12, false);
                        cq8Var5.A0();
                        eVar2.showDialog(cq8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new nc6());
                        break;
                    case 23:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.a0(3);
                        break;
                    case 24:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.b0(3);
                        nc6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(3);
                        nc6Var4.a0(2);
                        break;
                    case 27:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(28700);
                        nc6Var6.a0(16388);
                        break;
                }
            }
        });
        final byte b42 = 2;
        nx8 nx8Var107 = new nx8(600, of6.L0(2131744500), R.drawable.msg2_sticker, new Runnable() { // from class: ix8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b42;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                    case 1:
                        cn9.o(0, eVar2);
                        break;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        eVar2.presentFragment(new ts(0));
                        break;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 9, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new ts(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(3);
                        nc6Var.a0(2);
                        break;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 15:
                        eVar2.presentFragment(new v99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 6, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        break;
                    case 19:
                        cq8 cq8Var3 = new cq8(eVar2, 7, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        break;
                    case 20:
                        cq8 cq8Var4 = new cq8(eVar2, 10, false);
                        cq8Var4.A0();
                        eVar2.showDialog(cq8Var4);
                        break;
                    case 21:
                        cq8 cq8Var5 = new cq8(eVar2, 12, false);
                        cq8Var5.A0();
                        eVar2.showDialog(cq8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new nc6());
                        break;
                    case 23:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.a0(3);
                        break;
                    case 24:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.b0(3);
                        nc6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(3);
                        nc6Var4.a0(2);
                        break;
                    case 27:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(28700);
                        nc6Var6.a0(16388);
                        break;
                }
            }
        });
        nx8Var107.h = "tg://settings/appearance/stickers-and-emoji";
        final byte b43 = 3;
        nx8 nx8Var108 = new nx8(601, of6.L0(2131744041), "suggestRow", of6.L0(2131744500), R.drawable.msg2_sticker, new Runnable() { // from class: ix8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b43;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                    case 1:
                        cn9.o(0, eVar2);
                        break;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        eVar2.presentFragment(new ts(0));
                        break;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 9, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new ts(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(3);
                        nc6Var.a0(2);
                        break;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 15:
                        eVar2.presentFragment(new v99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 6, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        break;
                    case 19:
                        cq8 cq8Var3 = new cq8(eVar2, 7, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        break;
                    case 20:
                        cq8 cq8Var4 = new cq8(eVar2, 10, false);
                        cq8Var4.A0();
                        eVar2.showDialog(cq8Var4);
                        break;
                    case 21:
                        cq8 cq8Var5 = new cq8(eVar2, 12, false);
                        cq8Var5.A0();
                        eVar2.showDialog(cq8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new nc6());
                        break;
                    case 23:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.a0(3);
                        break;
                    case 24:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.b0(3);
                        nc6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(3);
                        nc6Var4.a0(2);
                        break;
                    case 27:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(28700);
                        nc6Var6.a0(16388);
                        break;
                }
            }
        });
        final byte b44 = 4;
        nx8 nx8Var109 = new nx8(602, of6.L0(2131750790), "featuredStickersHeaderRow", of6.L0(2131744500), R.drawable.msg2_sticker, new Runnable() { // from class: ix8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b44;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                    case 1:
                        cn9.o(0, eVar2);
                        break;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        eVar2.presentFragment(new ts(0));
                        break;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 9, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new ts(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(3);
                        nc6Var.a0(2);
                        break;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 15:
                        eVar2.presentFragment(new v99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 6, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        break;
                    case 19:
                        cq8 cq8Var3 = new cq8(eVar2, 7, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        break;
                    case 20:
                        cq8 cq8Var4 = new cq8(eVar2, 10, false);
                        cq8Var4.A0();
                        eVar2.showDialog(cq8Var4);
                        break;
                    case 21:
                        cq8 cq8Var5 = new cq8(eVar2, 12, false);
                        cq8Var5.A0();
                        eVar2.showDialog(cq8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new nc6());
                        break;
                    case 23:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.a0(3);
                        break;
                    case 24:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.b0(3);
                        nc6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(3);
                        nc6Var4.a0(2);
                        break;
                    case 27:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(28700);
                        nc6Var6.a0(16388);
                        break;
                }
            }
        });
        final byte b45 = 6;
        nx8 nx8Var110 = new nx8(603, of6.L0(2131748422), null, of6.L0(2131744500), R.drawable.msg2_sticker, new Runnable() { // from class: ix8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b45;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                    case 1:
                        cn9.o(0, eVar2);
                        break;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        eVar2.presentFragment(new ts(0));
                        break;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 9, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new ts(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(3);
                        nc6Var.a0(2);
                        break;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 15:
                        eVar2.presentFragment(new v99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 6, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        break;
                    case 19:
                        cq8 cq8Var3 = new cq8(eVar2, 7, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        break;
                    case 20:
                        cq8 cq8Var4 = new cq8(eVar2, 10, false);
                        cq8Var4.A0();
                        eVar2.showDialog(cq8Var4);
                        break;
                    case 21:
                        cq8 cq8Var5 = new cq8(eVar2, 12, false);
                        cq8Var5.A0();
                        eVar2.showDialog(cq8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new nc6());
                        break;
                    case 23:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.a0(3);
                        break;
                    case 24:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.b0(3);
                        nc6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(3);
                        nc6Var4.a0(2);
                        break;
                    case 27:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(28700);
                        nc6Var6.a0(16388);
                        break;
                }
            }
        });
        final byte b46 = 7;
        nx8 nx8Var111 = new nx8(604, of6.L0(2131754113), null, of6.L0(2131744500), R.drawable.msg2_sticker, new Runnable() { // from class: ix8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b46;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                    case 1:
                        cn9.o(0, eVar2);
                        break;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        eVar2.presentFragment(new ts(0));
                        break;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 9, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new ts(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(3);
                        nc6Var.a0(2);
                        break;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 15:
                        eVar2.presentFragment(new v99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 6, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        break;
                    case 19:
                        cq8 cq8Var3 = new cq8(eVar2, 7, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        break;
                    case 20:
                        cq8 cq8Var4 = new cq8(eVar2, 10, false);
                        cq8Var4.A0();
                        eVar2.showDialog(cq8Var4);
                        break;
                    case 21:
                        cq8 cq8Var5 = new cq8(eVar2, 12, false);
                        cq8Var5.A0();
                        eVar2.showDialog(cq8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new nc6());
                        break;
                    case 23:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.a0(3);
                        break;
                    case 24:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.b0(3);
                        nc6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(3);
                        nc6Var4.a0(2);
                        break;
                    case 27:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(28700);
                        nc6Var6.a0(16388);
                        break;
                }
            }
        });
        nx8Var111.h = "tg://settings/appearance/stickers-and-emoji/archived";
        final byte b47 = 9;
        nx8 nx8Var112 = new nx8(605, of6.L0(2131754118), null, of6.L0(2131744500), R.drawable.msg2_sticker, new Runnable() { // from class: ix8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b47;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                    case 1:
                        cn9.o(0, eVar2);
                        break;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        eVar2.presentFragment(new ts(0));
                        break;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 9, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new ts(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(3);
                        nc6Var.a0(2);
                        break;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 15:
                        eVar2.presentFragment(new v99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 6, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        break;
                    case 19:
                        cq8 cq8Var3 = new cq8(eVar2, 7, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        break;
                    case 20:
                        cq8 cq8Var4 = new cq8(eVar2, 10, false);
                        cq8Var4.A0();
                        eVar2.showDialog(cq8Var4);
                        break;
                    case 21:
                        cq8 cq8Var5 = new cq8(eVar2, 12, false);
                        cq8Var5.A0();
                        eVar2.showDialog(cq8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new nc6());
                        break;
                    case 23:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.a0(3);
                        break;
                    case 24:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.b0(3);
                        nc6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(3);
                        nc6Var4.a0(2);
                        break;
                    case 27:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(28700);
                        nc6Var6.a0(16388);
                        break;
                }
            }
        });
        final byte b48 = 10;
        nx8 nx8Var113 = new nx8(606, of6.L0(2131748777), "largeEmojiRow", of6.L0(2131744500), R.drawable.msg2_sticker, new Runnable() { // from class: ix8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b48;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                    case 1:
                        cn9.o(0, eVar2);
                        break;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        eVar2.presentFragment(new ts(0));
                        break;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 9, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new ts(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(3);
                        nc6Var.a0(2);
                        break;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 15:
                        eVar2.presentFragment(new v99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 6, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        break;
                    case 19:
                        cq8 cq8Var3 = new cq8(eVar2, 7, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        break;
                    case 20:
                        cq8 cq8Var4 = new cq8(eVar2, 10, false);
                        cq8Var4.A0();
                        eVar2.showDialog(cq8Var4);
                        break;
                    case 21:
                        cq8 cq8Var5 = new cq8(eVar2, 12, false);
                        cq8Var5.A0();
                        eVar2.showDialog(cq8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new nc6());
                        break;
                    case 23:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.a0(3);
                        break;
                    case 24:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.b0(3);
                        nc6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(3);
                        nc6Var4.a0(2);
                        break;
                    case 27:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(28700);
                        nc6Var6.a0(16388);
                        break;
                }
            }
        });
        nx8Var113.h = "tg://settings/appearance/stickers-and-emoji/emoji/large";
        final byte b49 = 11;
        nx8 nx8Var114 = new nx8(607, of6.L0(2131748465), null, of6.L0(2131746782), of6.L0(2131748593), R.drawable.msg2_battery, new Runnable() { // from class: ix8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b49;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                    case 1:
                        cn9.o(0, eVar2);
                        break;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        eVar2.presentFragment(new ts(0));
                        break;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 9, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new ts(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(3);
                        nc6Var.a0(2);
                        break;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 15:
                        eVar2.presentFragment(new v99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 6, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        break;
                    case 19:
                        cq8 cq8Var3 = new cq8(eVar2, 7, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        break;
                    case 20:
                        cq8 cq8Var4 = new cq8(eVar2, 10, false);
                        cq8Var4.A0();
                        eVar2.showDialog(cq8Var4);
                        break;
                    case 21:
                        cq8 cq8Var5 = new cq8(eVar2, 12, false);
                        cq8Var5.A0();
                        eVar2.showDialog(cq8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new nc6());
                        break;
                    case 23:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.a0(3);
                        break;
                    case 24:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.b0(3);
                        nc6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(3);
                        nc6Var4.a0(2);
                        break;
                    case 27:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(28700);
                        nc6Var6.a0(16388);
                        break;
                }
            }
        });
        final byte b50 = 12;
        nx8 nx8Var115 = new nx8(608, of6.L0(2131751153), null, of6.L0(2131744500), R.drawable.input_smile, new Runnable() { // from class: ix8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b50;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                    case 1:
                        cn9.o(0, eVar2);
                        break;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        eVar2.presentFragment(new ts(0));
                        break;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 9, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new ts(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(3);
                        nc6Var.a0(2);
                        break;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 15:
                        eVar2.presentFragment(new v99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 6, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        break;
                    case 19:
                        cq8 cq8Var3 = new cq8(eVar2, 7, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        break;
                    case 20:
                        cq8 cq8Var4 = new cq8(eVar2, 10, false);
                        cq8Var4.A0();
                        eVar2.showDialog(cq8Var4);
                        break;
                    case 21:
                        cq8 cq8Var5 = new cq8(eVar2, 12, false);
                        cq8Var5.A0();
                        eVar2.showDialog(cq8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new nc6());
                        break;
                    case 23:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.a0(3);
                        break;
                    case 24:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.b0(3);
                        nc6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(3);
                        nc6Var4.a0(2);
                        break;
                    case 27:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(28700);
                        nc6Var6.a0(16388);
                        break;
                }
            }
        });
        nx8Var115.h = "tg://settings/appearance/stickers-and-emoji/emoji";
        final byte b51 = 13;
        nx8 nx8Var116 = new nx8(609, of6.L0(2131744055), "suggestAnimatedEmojiRow", of6.L0(2131744500), of6.L0(2131751153), R.drawable.input_smile, new Runnable() { // from class: ix8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b51;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                    case 1:
                        cn9.o(0, eVar2);
                        break;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        eVar2.presentFragment(new ts(0));
                        break;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 9, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new ts(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(3);
                        nc6Var.a0(2);
                        break;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 15:
                        eVar2.presentFragment(new v99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 6, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        break;
                    case 19:
                        cq8 cq8Var3 = new cq8(eVar2, 7, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        break;
                    case 20:
                        cq8 cq8Var4 = new cq8(eVar2, 10, false);
                        cq8Var4.A0();
                        eVar2.showDialog(cq8Var4);
                        break;
                    case 21:
                        cq8 cq8Var5 = new cq8(eVar2, 12, false);
                        cq8Var5.A0();
                        eVar2.showDialog(cq8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new nc6());
                        break;
                    case 23:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.a0(3);
                        break;
                    case 24:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.b0(3);
                        nc6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(3);
                        nc6Var4.a0(2);
                        break;
                    case 27:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(28700);
                        nc6Var6.a0(16388);
                        break;
                }
            }
        });
        nx8Var116.h = "tg://settings/appearance/stickers-and-emoji/emoji/suggest";
        final byte b52 = 14;
        nx8 nx8Var117 = new nx8(610, of6.L0(2131750792), "featuredStickersHeaderRow", of6.L0(2131744500), of6.L0(2131751153), R.drawable.input_smile, new Runnable() { // from class: ix8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b52;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                    case 1:
                        cn9.o(0, eVar2);
                        break;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        eVar2.presentFragment(new ts(0));
                        break;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 9, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new ts(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(3);
                        nc6Var.a0(2);
                        break;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 15:
                        eVar2.presentFragment(new v99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 6, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        break;
                    case 19:
                        cq8 cq8Var3 = new cq8(eVar2, 7, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        break;
                    case 20:
                        cq8 cq8Var4 = new cq8(eVar2, 10, false);
                        cq8Var4.A0();
                        eVar2.showDialog(cq8Var4);
                        break;
                    case 21:
                        cq8 cq8Var5 = new cq8(eVar2, 12, false);
                        cq8Var5.A0();
                        eVar2.showDialog(cq8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new nc6());
                        break;
                    case 23:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.a0(3);
                        break;
                    case 24:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.b0(3);
                        nc6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(3);
                        nc6Var4.a0(2);
                        break;
                    case 27:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(28700);
                        nc6Var6.a0(16388);
                        break;
                }
            }
        });
        final byte b53 = 15;
        nx8 nx8Var118 = new nx8(611, of6.L0(2131751307), null, of6.L0(2131744500), R.drawable.msg2_sticker, new Runnable() { // from class: ix8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b53;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                    case 1:
                        cn9.o(0, eVar2);
                        break;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        eVar2.presentFragment(new ts(0));
                        break;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 9, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new ts(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(3);
                        nc6Var.a0(2);
                        break;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 15:
                        eVar2.presentFragment(new v99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 6, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        break;
                    case 19:
                        cq8 cq8Var3 = new cq8(eVar2, 7, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        break;
                    case 20:
                        cq8 cq8Var4 = new cq8(eVar2, 10, false);
                        cq8Var4.A0();
                        eVar2.showDialog(cq8Var4);
                        break;
                    case 21:
                        cq8 cq8Var5 = new cq8(eVar2, 12, false);
                        cq8Var5.A0();
                        eVar2.showDialog(cq8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new nc6());
                        break;
                    case 23:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.a0(3);
                        break;
                    case 24:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.b0(3);
                        nc6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(3);
                        nc6Var4.a0(2);
                        break;
                    case 27:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(28700);
                        nc6Var6.a0(16388);
                        break;
                }
            }
        });
        nx8Var118.h = "tg://settings/appearance/stickers-and-emoji/emoji/quick-reaction";
        final byte b54 = 16;
        nx8 nx8Var119 = new nx8(700, of6.L0(2131750648), null, R.drawable.msg2_folder, new Runnable() { // from class: ix8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b54;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                    case 1:
                        cn9.o(0, eVar2);
                        break;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        eVar2.presentFragment(new ts(0));
                        break;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 9, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new ts(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(3);
                        nc6Var.a0(2);
                        break;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 15:
                        eVar2.presentFragment(new v99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 6, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        break;
                    case 19:
                        cq8 cq8Var3 = new cq8(eVar2, 7, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        break;
                    case 20:
                        cq8 cq8Var4 = new cq8(eVar2, 10, false);
                        cq8Var4.A0();
                        eVar2.showDialog(cq8Var4);
                        break;
                    case 21:
                        cq8 cq8Var5 = new cq8(eVar2, 12, false);
                        cq8Var5.A0();
                        eVar2.showDialog(cq8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new nc6());
                        break;
                    case 23:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.a0(3);
                        break;
                    case 24:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.b0(3);
                        nc6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(3);
                        nc6Var4.a0(2);
                        break;
                    case 27:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(28700);
                        nc6Var6.a0(16388);
                        break;
                }
            }
        });
        nx8Var119.h = "tg://settings/folders";
        final byte b55 = 25;
        nx8 nx8Var120 = new nx8(701, of6.L0(2131751673), "createFilterRow", of6.L0(2131750648), R.drawable.msg2_folder, new Runnable() { // from class: ix8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b55;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                    case 1:
                        cn9.o(0, eVar2);
                        break;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        eVar2.presentFragment(new ts(0));
                        break;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 9, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new ts(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(3);
                        nc6Var.a0(2);
                        break;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 15:
                        eVar2.presentFragment(new v99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 6, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        break;
                    case 19:
                        cq8 cq8Var3 = new cq8(eVar2, 7, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        break;
                    case 20:
                        cq8 cq8Var4 = new cq8(eVar2, 10, false);
                        cq8Var4.A0();
                        eVar2.showDialog(cq8Var4);
                        break;
                    case 21:
                        cq8 cq8Var5 = new cq8(eVar2, 12, false);
                        cq8Var5.A0();
                        eVar2.showDialog(cq8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new nc6());
                        break;
                    case 23:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.a0(3);
                        break;
                    case 24:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.b0(3);
                        nc6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(3);
                        nc6Var4.a0(2);
                        break;
                    case 27:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(28700);
                        nc6Var6.a0(16388);
                        break;
                }
            }
        });
        nx8Var120.h = "tg://settings/folders/create";
        if (F(currentAccount, -1)) {
            nx8Var5 = nx8Var120;
            nx8Var6 = nx8Var111;
            nx8Var7 = nx8Var113;
            final byte b56 = 6;
            nx8Var8 = nx8Var115;
            nx8Var9 = new nx8(800, of6.L0(2131743870), R.drawable.msg_settings_premium, new Runnable() { // from class: jx8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b222 = b56;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b222) {
                        case 0:
                            nc6 nc6Var = new nc6();
                            eVar2.presentFragment(nc6Var);
                            nc6Var.b0(28700);
                            nc6Var.a0(8200);
                            break;
                        case 1:
                            nc6 nc6Var2 = new nc6();
                            eVar2.presentFragment(nc6Var2);
                            nc6Var2.b0(28700);
                            nc6Var2.a0(4112);
                            break;
                        case 2:
                            nc6 nc6Var3 = new nc6();
                            eVar2.presentFragment(nc6Var3);
                            nc6Var3.a0(360928);
                            break;
                        case 3:
                            nc6 nc6Var4 = new nc6();
                            eVar2.presentFragment(nc6Var4);
                            nc6Var4.b0(360928);
                            nc6Var4.a0(32);
                            break;
                        case 4:
                            nc6 nc6Var5 = new nc6();
                            eVar2.presentFragment(nc6Var5);
                            nc6Var5.b0(360928);
                            nc6Var5.a0(64);
                            break;
                        case 5:
                            nc6 nc6Var6 = new nc6();
                            eVar2.presentFragment(nc6Var6);
                            nc6Var6.b0(360928);
                            nc6Var6.a0(128);
                            break;
                        case 6:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            break;
                        case 7:
                            nc6 nc6Var7 = new nc6();
                            eVar2.presentFragment(nc6Var7);
                            nc6Var7.b0(360928);
                            nc6Var7.a0(256);
                            break;
                        case 8:
                            nc6 nc6Var8 = new nc6();
                            eVar2.presentFragment(nc6Var8);
                            nc6Var8.b0(360928);
                            nc6Var8.a0(32768);
                            break;
                        case 9:
                            nc6 nc6Var9 = new nc6();
                            eVar2.presentFragment(nc6Var9);
                            nc6Var9.a0(512);
                            break;
                        case 10:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 11:
                            nc6 nc6Var10 = new nc6();
                            eVar2.presentFragment(nc6Var10);
                            nc6Var10.a0(1024);
                            break;
                        case 12:
                            nc6 nc6Var11 = new nc6();
                            eVar2.presentFragment(nc6Var11);
                            nc6Var11.a0(2048);
                            break;
                        case 13:
                            nc6 nc6Var12 = new nc6();
                            eVar2.presentFragment(nc6Var12);
                            while (true) {
                                ArrayList arrayList = nc6Var12.s;
                                if (i >= arrayList.size()) {
                                    break;
                                } else if (((hc6) arrayList.get(i)).f) {
                                    nc6Var12.b.j1(new dh(nc6Var12, i, (byte) 11));
                                    break;
                                } else {
                                    i++;
                                }
                            }
                        case 14:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            break;
                        case 15:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            break;
                        case 16:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            break;
                        case 17:
                            cq8 cq8Var = new cq8(eVar2, 0, false);
                            cq8Var.A0();
                            eVar2.showDialog(cq8Var);
                            break;
                        case 18:
                            eVar2.showDialog(qj.R(eVar2, null));
                            break;
                        case 19:
                            k11.u(eVar2.getParentActivity(), of6.M0(2131743879, null));
                            break;
                        case 20:
                            k11.u(eVar2.getParentActivity(), of6.M0(2131746497, null));
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 23:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 24:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            break;
                        case 25:
                            eVar2.presentFragment(new TwoStepVerificationActivity());
                            break;
                        case 26:
                            eVar2.presentFragment(PasscodeActivity.n0());
                            break;
                        case 27:
                            cq8 cq8Var2 = new cq8(eVar2, 11, false);
                            cq8Var2.A0();
                            eVar2.showDialog(cq8Var2);
                            break;
                        case 28:
                            eVar2.presentFragment(new u8(3));
                            break;
                        default:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            break;
                    }
                }
            });
        } else {
            nx8Var5 = nx8Var120;
            nx8Var6 = nx8Var111;
            nx8Var7 = nx8Var113;
            nx8Var8 = nx8Var115;
            nx8Var9 = null;
        }
        if (F(currentAccount, 0)) {
            final byte b57 = 17;
            nx8Var10 = new nx8(801, of6.L0(2131746714), of6.L0(2131743870), R.drawable.msg_settings_premium, new Runnable() { // from class: jx8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b222 = b57;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b222) {
                        case 0:
                            nc6 nc6Var = new nc6();
                            eVar2.presentFragment(nc6Var);
                            nc6Var.b0(28700);
                            nc6Var.a0(8200);
                            break;
                        case 1:
                            nc6 nc6Var2 = new nc6();
                            eVar2.presentFragment(nc6Var2);
                            nc6Var2.b0(28700);
                            nc6Var2.a0(4112);
                            break;
                        case 2:
                            nc6 nc6Var3 = new nc6();
                            eVar2.presentFragment(nc6Var3);
                            nc6Var3.a0(360928);
                            break;
                        case 3:
                            nc6 nc6Var4 = new nc6();
                            eVar2.presentFragment(nc6Var4);
                            nc6Var4.b0(360928);
                            nc6Var4.a0(32);
                            break;
                        case 4:
                            nc6 nc6Var5 = new nc6();
                            eVar2.presentFragment(nc6Var5);
                            nc6Var5.b0(360928);
                            nc6Var5.a0(64);
                            break;
                        case 5:
                            nc6 nc6Var6 = new nc6();
                            eVar2.presentFragment(nc6Var6);
                            nc6Var6.b0(360928);
                            nc6Var6.a0(128);
                            break;
                        case 6:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            break;
                        case 7:
                            nc6 nc6Var7 = new nc6();
                            eVar2.presentFragment(nc6Var7);
                            nc6Var7.b0(360928);
                            nc6Var7.a0(256);
                            break;
                        case 8:
                            nc6 nc6Var8 = new nc6();
                            eVar2.presentFragment(nc6Var8);
                            nc6Var8.b0(360928);
                            nc6Var8.a0(32768);
                            break;
                        case 9:
                            nc6 nc6Var9 = new nc6();
                            eVar2.presentFragment(nc6Var9);
                            nc6Var9.a0(512);
                            break;
                        case 10:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 11:
                            nc6 nc6Var10 = new nc6();
                            eVar2.presentFragment(nc6Var10);
                            nc6Var10.a0(1024);
                            break;
                        case 12:
                            nc6 nc6Var11 = new nc6();
                            eVar2.presentFragment(nc6Var11);
                            nc6Var11.a0(2048);
                            break;
                        case 13:
                            nc6 nc6Var12 = new nc6();
                            eVar2.presentFragment(nc6Var12);
                            while (true) {
                                ArrayList arrayList = nc6Var12.s;
                                if (i >= arrayList.size()) {
                                    break;
                                } else if (((hc6) arrayList.get(i)).f) {
                                    nc6Var12.b.j1(new dh(nc6Var12, i, (byte) 11));
                                    break;
                                } else {
                                    i++;
                                }
                            }
                        case 14:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            break;
                        case 15:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            break;
                        case 16:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            break;
                        case 17:
                            cq8 cq8Var = new cq8(eVar2, 0, false);
                            cq8Var.A0();
                            eVar2.showDialog(cq8Var);
                            break;
                        case 18:
                            eVar2.showDialog(qj.R(eVar2, null));
                            break;
                        case 19:
                            k11.u(eVar2.getParentActivity(), of6.M0(2131743879, null));
                            break;
                        case 20:
                            k11.u(eVar2.getParentActivity(), of6.M0(2131746497, null));
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 23:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 24:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            break;
                        case 25:
                            eVar2.presentFragment(new TwoStepVerificationActivity());
                            break;
                        case 26:
                            eVar2.presentFragment(PasscodeActivity.n0());
                            break;
                        case 27:
                            cq8 cq8Var2 = new cq8(eVar2, 11, false);
                            cq8Var2.A0();
                            eVar2.showDialog(cq8Var2);
                            break;
                        case 28:
                            eVar2.presentFragment(new u8(3));
                            break;
                        default:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            break;
                    }
                }
            });
        } else {
            nx8Var10 = null;
        }
        if (F(currentAccount, 11)) {
            final byte b58 = 27;
            nx8Var11 = new nx8(802, of6.L0(2131746723), of6.L0(2131743870), R.drawable.msg_settings_premium, new Runnable() { // from class: jx8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b222 = b58;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b222) {
                        case 0:
                            nc6 nc6Var = new nc6();
                            eVar2.presentFragment(nc6Var);
                            nc6Var.b0(28700);
                            nc6Var.a0(8200);
                            break;
                        case 1:
                            nc6 nc6Var2 = new nc6();
                            eVar2.presentFragment(nc6Var2);
                            nc6Var2.b0(28700);
                            nc6Var2.a0(4112);
                            break;
                        case 2:
                            nc6 nc6Var3 = new nc6();
                            eVar2.presentFragment(nc6Var3);
                            nc6Var3.a0(360928);
                            break;
                        case 3:
                            nc6 nc6Var4 = new nc6();
                            eVar2.presentFragment(nc6Var4);
                            nc6Var4.b0(360928);
                            nc6Var4.a0(32);
                            break;
                        case 4:
                            nc6 nc6Var5 = new nc6();
                            eVar2.presentFragment(nc6Var5);
                            nc6Var5.b0(360928);
                            nc6Var5.a0(64);
                            break;
                        case 5:
                            nc6 nc6Var6 = new nc6();
                            eVar2.presentFragment(nc6Var6);
                            nc6Var6.b0(360928);
                            nc6Var6.a0(128);
                            break;
                        case 6:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            break;
                        case 7:
                            nc6 nc6Var7 = new nc6();
                            eVar2.presentFragment(nc6Var7);
                            nc6Var7.b0(360928);
                            nc6Var7.a0(256);
                            break;
                        case 8:
                            nc6 nc6Var8 = new nc6();
                            eVar2.presentFragment(nc6Var8);
                            nc6Var8.b0(360928);
                            nc6Var8.a0(32768);
                            break;
                        case 9:
                            nc6 nc6Var9 = new nc6();
                            eVar2.presentFragment(nc6Var9);
                            nc6Var9.a0(512);
                            break;
                        case 10:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 11:
                            nc6 nc6Var10 = new nc6();
                            eVar2.presentFragment(nc6Var10);
                            nc6Var10.a0(1024);
                            break;
                        case 12:
                            nc6 nc6Var11 = new nc6();
                            eVar2.presentFragment(nc6Var11);
                            nc6Var11.a0(2048);
                            break;
                        case 13:
                            nc6 nc6Var12 = new nc6();
                            eVar2.presentFragment(nc6Var12);
                            while (true) {
                                ArrayList arrayList = nc6Var12.s;
                                if (i >= arrayList.size()) {
                                    break;
                                } else if (((hc6) arrayList.get(i)).f) {
                                    nc6Var12.b.j1(new dh(nc6Var12, i, (byte) 11));
                                    break;
                                } else {
                                    i++;
                                }
                            }
                        case 14:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            break;
                        case 15:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            break;
                        case 16:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            break;
                        case 17:
                            cq8 cq8Var = new cq8(eVar2, 0, false);
                            cq8Var.A0();
                            eVar2.showDialog(cq8Var);
                            break;
                        case 18:
                            eVar2.showDialog(qj.R(eVar2, null));
                            break;
                        case 19:
                            k11.u(eVar2.getParentActivity(), of6.M0(2131743879, null));
                            break;
                        case 20:
                            k11.u(eVar2.getParentActivity(), of6.M0(2131746497, null));
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 23:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 24:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            break;
                        case 25:
                            eVar2.presentFragment(new TwoStepVerificationActivity());
                            break;
                        case 26:
                            eVar2.presentFragment(PasscodeActivity.n0());
                            break;
                        case 27:
                            cq8 cq8Var2 = new cq8(eVar2, 11, false);
                            cq8Var2.A0();
                            eVar2.showDialog(cq8Var2);
                            break;
                        case 28:
                            eVar2.presentFragment(new u8(3));
                            break;
                        default:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            break;
                    }
                }
            });
        } else {
            nx8Var11 = null;
        }
        if (F(currentAccount, 1)) {
            final byte b59 = 8;
            nx8Var12 = new nx8(803, of6.L0(2131746680), of6.L0(2131743870), R.drawable.msg_settings_premium, new Runnable() { // from class: lx8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b322 = b59;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b322) {
                        case 0:
                            ct8 ct8Var = new ct8();
                            ct8Var.getMessagesController().F0(true);
                            eVar2.presentFragment(ct8Var);
                            return;
                        case 1:
                            eVar2.presentFragment(new SessionsActivity(0));
                            return;
                        case 2:
                            eVar2.presentFragment(new PrivacyControlActivity(6, true));
                            return;
                        case 3:
                            eVar2.presentFragment(new PrivacyControlActivity(0, true));
                            return;
                        case 4:
                            eVar2.presentFragment(new PrivacyControlActivity(4, true));
                            return;
                        case 5:
                            eVar2.presentFragment(new PrivacyControlActivity(5, true));
                            return;
                        case 6:
                            eVar2.presentFragment(new PrivacyControlActivity(3, true));
                            return;
                        case 7:
                            eVar2.presentFragment(new PrivacyControlActivity(2, true));
                            return;
                        case 8:
                            cq8 cq8Var = new cq8(eVar2, 1, false);
                            cq8Var.A0();
                            eVar2.showDialog(cq8Var);
                            return;
                        case 9:
                            eVar2.presentFragment(new PrivacyControlActivity(1, true));
                            return;
                        case 10:
                            break;
                        case 11:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 12:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 13:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 14:
                            eVar2.presentFragment(new SessionsActivity(1));
                            return;
                        case 15:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 16:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 17:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 18:
                            cq8 cq8Var2 = new cq8(eVar2, 2, false);
                            cq8Var2.A0();
                            eVar2.showDialog(cq8Var2);
                            return;
                        case 19:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 20:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            eVar2.presentFragment(new SessionsActivity(0));
                            return;
                        case 23:
                            eVar2.presentFragment(new SessionsActivity(0));
                            return;
                        case 24:
                            SessionsActivity sessionsActivity = new SessionsActivity(0);
                            sessionsActivity.W = true;
                            eVar2.presentFragment(sessionsActivity);
                            return;
                        case 25:
                            eVar2.presentFragment(new DataSettingsActivity());
                            return;
                        case 26:
                            eVar2.presentFragment(new DataSettingsActivity());
                            return;
                        case 27:
                            eVar2.presentFragment(new x71());
                            return;
                        case 28:
                            eVar2.presentFragment(new x71());
                            return;
                        default:
                            cq8 cq8Var3 = new cq8(eVar2, 8, false);
                            cq8Var3.A0();
                            eVar2.showDialog(cq8Var3);
                            return;
                    }
                    while (true) {
                        if (i >= 4) {
                            i = -1;
                        } else if (xgc.h(i).o()) {
                            i++;
                        }
                    }
                    if (i >= 0) {
                        eVar2.presentFragment(new rl6(i));
                    }
                }
            });
        } else {
            nx8Var12 = null;
        }
        if (F(currentAccount, 2)) {
            final byte b60 = 18;
            nx8Var13 = new nx8(804, of6.L0(2131746728), of6.L0(2131743870), R.drawable.msg_settings_premium, new Runnable() { // from class: lx8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b322 = b60;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b322) {
                        case 0:
                            ct8 ct8Var = new ct8();
                            ct8Var.getMessagesController().F0(true);
                            eVar2.presentFragment(ct8Var);
                            return;
                        case 1:
                            eVar2.presentFragment(new SessionsActivity(0));
                            return;
                        case 2:
                            eVar2.presentFragment(new PrivacyControlActivity(6, true));
                            return;
                        case 3:
                            eVar2.presentFragment(new PrivacyControlActivity(0, true));
                            return;
                        case 4:
                            eVar2.presentFragment(new PrivacyControlActivity(4, true));
                            return;
                        case 5:
                            eVar2.presentFragment(new PrivacyControlActivity(5, true));
                            return;
                        case 6:
                            eVar2.presentFragment(new PrivacyControlActivity(3, true));
                            return;
                        case 7:
                            eVar2.presentFragment(new PrivacyControlActivity(2, true));
                            return;
                        case 8:
                            cq8 cq8Var = new cq8(eVar2, 1, false);
                            cq8Var.A0();
                            eVar2.showDialog(cq8Var);
                            return;
                        case 9:
                            eVar2.presentFragment(new PrivacyControlActivity(1, true));
                            return;
                        case 10:
                            break;
                        case 11:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 12:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 13:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 14:
                            eVar2.presentFragment(new SessionsActivity(1));
                            return;
                        case 15:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 16:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 17:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 18:
                            cq8 cq8Var2 = new cq8(eVar2, 2, false);
                            cq8Var2.A0();
                            eVar2.showDialog(cq8Var2);
                            return;
                        case 19:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 20:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            eVar2.presentFragment(new SessionsActivity(0));
                            return;
                        case 23:
                            eVar2.presentFragment(new SessionsActivity(0));
                            return;
                        case 24:
                            SessionsActivity sessionsActivity = new SessionsActivity(0);
                            sessionsActivity.W = true;
                            eVar2.presentFragment(sessionsActivity);
                            return;
                        case 25:
                            eVar2.presentFragment(new DataSettingsActivity());
                            return;
                        case 26:
                            eVar2.presentFragment(new DataSettingsActivity());
                            return;
                        case 27:
                            eVar2.presentFragment(new x71());
                            return;
                        case 28:
                            eVar2.presentFragment(new x71());
                            return;
                        default:
                            cq8 cq8Var3 = new cq8(eVar2, 8, false);
                            cq8Var3.A0();
                            eVar2.showDialog(cq8Var3);
                            return;
                    }
                    while (true) {
                        if (i >= 4) {
                            i = -1;
                        } else if (xgc.h(i).o()) {
                            i++;
                        }
                    }
                    if (i >= 0) {
                        eVar2.presentFragment(new rl6(i));
                    }
                }
            });
        } else {
            nx8Var13 = null;
        }
        if (F(currentAccount, 8)) {
            final byte b61 = 29;
            nx8Var14 = new nx8(805, of6.L0(2131746678), of6.L0(2131743870), R.drawable.msg_settings_premium, new Runnable() { // from class: lx8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b322 = b61;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b322) {
                        case 0:
                            ct8 ct8Var = new ct8();
                            ct8Var.getMessagesController().F0(true);
                            eVar2.presentFragment(ct8Var);
                            return;
                        case 1:
                            eVar2.presentFragment(new SessionsActivity(0));
                            return;
                        case 2:
                            eVar2.presentFragment(new PrivacyControlActivity(6, true));
                            return;
                        case 3:
                            eVar2.presentFragment(new PrivacyControlActivity(0, true));
                            return;
                        case 4:
                            eVar2.presentFragment(new PrivacyControlActivity(4, true));
                            return;
                        case 5:
                            eVar2.presentFragment(new PrivacyControlActivity(5, true));
                            return;
                        case 6:
                            eVar2.presentFragment(new PrivacyControlActivity(3, true));
                            return;
                        case 7:
                            eVar2.presentFragment(new PrivacyControlActivity(2, true));
                            return;
                        case 8:
                            cq8 cq8Var = new cq8(eVar2, 1, false);
                            cq8Var.A0();
                            eVar2.showDialog(cq8Var);
                            return;
                        case 9:
                            eVar2.presentFragment(new PrivacyControlActivity(1, true));
                            return;
                        case 10:
                            break;
                        case 11:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 12:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 13:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 14:
                            eVar2.presentFragment(new SessionsActivity(1));
                            return;
                        case 15:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 16:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 17:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 18:
                            cq8 cq8Var2 = new cq8(eVar2, 2, false);
                            cq8Var2.A0();
                            eVar2.showDialog(cq8Var2);
                            return;
                        case 19:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 20:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            eVar2.presentFragment(new SessionsActivity(0));
                            return;
                        case 23:
                            eVar2.presentFragment(new SessionsActivity(0));
                            return;
                        case 24:
                            SessionsActivity sessionsActivity = new SessionsActivity(0);
                            sessionsActivity.W = true;
                            eVar2.presentFragment(sessionsActivity);
                            return;
                        case 25:
                            eVar2.presentFragment(new DataSettingsActivity());
                            return;
                        case 26:
                            eVar2.presentFragment(new DataSettingsActivity());
                            return;
                        case 27:
                            eVar2.presentFragment(new x71());
                            return;
                        case 28:
                            eVar2.presentFragment(new x71());
                            return;
                        default:
                            cq8 cq8Var3 = new cq8(eVar2, 8, false);
                            cq8Var3.A0();
                            eVar2.showDialog(cq8Var3);
                            return;
                    }
                    while (true) {
                        if (i >= 4) {
                            i = -1;
                        } else if (xgc.h(i).o()) {
                            i++;
                        }
                    }
                    if (i >= 0) {
                        eVar2.presentFragment(new rl6(i));
                    }
                }
            });
        } else {
            nx8Var14 = null;
        }
        nx8 nx8Var121 = F(currentAccount, 3) ? new nx8(806, of6.L0(2131746708), of6.L0(2131743870), R.drawable.msg_settings_premium, new mx8(eVar, (byte) 10)) : null;
        nx8 nx8Var122 = F(currentAccount, 4) ? new nx8(807, of6.L0(2131746699), of6.L0(2131743870), R.drawable.msg_settings_premium, new mx8(eVar, (byte) 21)) : null;
        nx8 nx8Var123 = F(currentAccount, 5) ? new nx8(808, of6.L0(2131746692), of6.L0(2131743870), R.drawable.msg_settings_premium, new ax1(eVar, (byte) 16)) : null;
        if (F(currentAccount, 9)) {
            final byte b62 = 8;
            nx8Var15 = new nx8(809, of6.L0(2131746741), of6.L0(2131743870), R.drawable.msg_settings_premium, new Runnable() { // from class: ix8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b522 = b62;
                    e eVar2 = eVar;
                    switch (b522) {
                        case 0:
                        case 1:
                            cn9.o(0, eVar2);
                            break;
                        case 2:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 3:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 4:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 5:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            eVar2.presentFragment(new ts(0));
                            break;
                        case 8:
                            cq8 cq8Var = new cq8(eVar2, 9, false);
                            cq8Var.A0();
                            eVar2.showDialog(cq8Var);
                            break;
                        case 9:
                            eVar2.presentFragment(new ts(1));
                            break;
                        case 10:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 11:
                            nc6 nc6Var = new nc6();
                            eVar2.presentFragment(nc6Var);
                            nc6Var.b0(3);
                            nc6Var.a0(2);
                            break;
                        case 12:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            break;
                        case 13:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            break;
                        case 14:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            break;
                        case 15:
                            eVar2.presentFragment(new v99());
                            break;
                        case 16:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 17:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 18:
                            cq8 cq8Var2 = new cq8(eVar2, 6, false);
                            cq8Var2.A0();
                            eVar2.showDialog(cq8Var2);
                            break;
                        case 19:
                            cq8 cq8Var3 = new cq8(eVar2, 7, false);
                            cq8Var3.A0();
                            eVar2.showDialog(cq8Var3);
                            break;
                        case 20:
                            cq8 cq8Var4 = new cq8(eVar2, 10, false);
                            cq8Var4.A0();
                            eVar2.showDialog(cq8Var4);
                            break;
                        case 21:
                            cq8 cq8Var5 = new cq8(eVar2, 12, false);
                            cq8Var5.A0();
                            eVar2.showDialog(cq8Var5);
                            break;
                        case 22:
                            eVar2.presentFragment(new nc6());
                            break;
                        case 23:
                            nc6 nc6Var2 = new nc6();
                            eVar2.presentFragment(nc6Var2);
                            nc6Var2.a0(3);
                            break;
                        case 24:
                            nc6 nc6Var3 = new nc6();
                            eVar2.presentFragment(nc6Var3);
                            nc6Var3.b0(3);
                            nc6Var3.a0(1);
                            break;
                        case 25:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 26:
                            nc6 nc6Var4 = new nc6();
                            eVar2.presentFragment(nc6Var4);
                            nc6Var4.b0(3);
                            nc6Var4.a0(2);
                            break;
                        case 27:
                            nc6 nc6Var5 = new nc6();
                            eVar2.presentFragment(nc6Var5);
                            nc6Var5.a0(28700);
                            break;
                        case 28:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        default:
                            nc6 nc6Var6 = new nc6();
                            eVar2.presentFragment(nc6Var6);
                            nc6Var6.b0(28700);
                            nc6Var6.a0(16388);
                            break;
                    }
                }
            });
        } else {
            nx8Var15 = null;
        }
        if (F(currentAccount, 6)) {
            final byte b63 = 18;
            nx8Var16 = new nx8(810, of6.L0(2131746703), of6.L0(2131743870), R.drawable.msg_settings_premium, new Runnable() { // from class: ix8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b522 = b63;
                    e eVar2 = eVar;
                    switch (b522) {
                        case 0:
                        case 1:
                            cn9.o(0, eVar2);
                            break;
                        case 2:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 3:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 4:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 5:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            eVar2.presentFragment(new ts(0));
                            break;
                        case 8:
                            cq8 cq8Var = new cq8(eVar2, 9, false);
                            cq8Var.A0();
                            eVar2.showDialog(cq8Var);
                            break;
                        case 9:
                            eVar2.presentFragment(new ts(1));
                            break;
                        case 10:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 11:
                            nc6 nc6Var = new nc6();
                            eVar2.presentFragment(nc6Var);
                            nc6Var.b0(3);
                            nc6Var.a0(2);
                            break;
                        case 12:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            break;
                        case 13:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            break;
                        case 14:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            break;
                        case 15:
                            eVar2.presentFragment(new v99());
                            break;
                        case 16:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 17:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 18:
                            cq8 cq8Var2 = new cq8(eVar2, 6, false);
                            cq8Var2.A0();
                            eVar2.showDialog(cq8Var2);
                            break;
                        case 19:
                            cq8 cq8Var3 = new cq8(eVar2, 7, false);
                            cq8Var3.A0();
                            eVar2.showDialog(cq8Var3);
                            break;
                        case 20:
                            cq8 cq8Var4 = new cq8(eVar2, 10, false);
                            cq8Var4.A0();
                            eVar2.showDialog(cq8Var4);
                            break;
                        case 21:
                            cq8 cq8Var5 = new cq8(eVar2, 12, false);
                            cq8Var5.A0();
                            eVar2.showDialog(cq8Var5);
                            break;
                        case 22:
                            eVar2.presentFragment(new nc6());
                            break;
                        case 23:
                            nc6 nc6Var2 = new nc6();
                            eVar2.presentFragment(nc6Var2);
                            nc6Var2.a0(3);
                            break;
                        case 24:
                            nc6 nc6Var3 = new nc6();
                            eVar2.presentFragment(nc6Var3);
                            nc6Var3.b0(3);
                            nc6Var3.a0(1);
                            break;
                        case 25:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 26:
                            nc6 nc6Var4 = new nc6();
                            eVar2.presentFragment(nc6Var4);
                            nc6Var4.b0(3);
                            nc6Var4.a0(2);
                            break;
                        case 27:
                            nc6 nc6Var5 = new nc6();
                            eVar2.presentFragment(nc6Var5);
                            nc6Var5.a0(28700);
                            break;
                        case 28:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        default:
                            nc6 nc6Var6 = new nc6();
                            eVar2.presentFragment(nc6Var6);
                            nc6Var6.b0(28700);
                            nc6Var6.a0(16388);
                            break;
                    }
                }
            });
        } else {
            nx8Var16 = null;
        }
        if (F(currentAccount, 7)) {
            final byte b64 = 19;
            nx8Var17 = new nx8(811, of6.L0(2131746738), of6.L0(2131743870), R.drawable.msg_settings_premium, new Runnable() { // from class: ix8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b522 = b64;
                    e eVar2 = eVar;
                    switch (b522) {
                        case 0:
                        case 1:
                            cn9.o(0, eVar2);
                            break;
                        case 2:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 3:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 4:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 5:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            eVar2.presentFragment(new ts(0));
                            break;
                        case 8:
                            cq8 cq8Var = new cq8(eVar2, 9, false);
                            cq8Var.A0();
                            eVar2.showDialog(cq8Var);
                            break;
                        case 9:
                            eVar2.presentFragment(new ts(1));
                            break;
                        case 10:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 11:
                            nc6 nc6Var = new nc6();
                            eVar2.presentFragment(nc6Var);
                            nc6Var.b0(3);
                            nc6Var.a0(2);
                            break;
                        case 12:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            break;
                        case 13:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            break;
                        case 14:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            break;
                        case 15:
                            eVar2.presentFragment(new v99());
                            break;
                        case 16:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 17:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 18:
                            cq8 cq8Var2 = new cq8(eVar2, 6, false);
                            cq8Var2.A0();
                            eVar2.showDialog(cq8Var2);
                            break;
                        case 19:
                            cq8 cq8Var3 = new cq8(eVar2, 7, false);
                            cq8Var3.A0();
                            eVar2.showDialog(cq8Var3);
                            break;
                        case 20:
                            cq8 cq8Var4 = new cq8(eVar2, 10, false);
                            cq8Var4.A0();
                            eVar2.showDialog(cq8Var4);
                            break;
                        case 21:
                            cq8 cq8Var5 = new cq8(eVar2, 12, false);
                            cq8Var5.A0();
                            eVar2.showDialog(cq8Var5);
                            break;
                        case 22:
                            eVar2.presentFragment(new nc6());
                            break;
                        case 23:
                            nc6 nc6Var2 = new nc6();
                            eVar2.presentFragment(nc6Var2);
                            nc6Var2.a0(3);
                            break;
                        case 24:
                            nc6 nc6Var3 = new nc6();
                            eVar2.presentFragment(nc6Var3);
                            nc6Var3.b0(3);
                            nc6Var3.a0(1);
                            break;
                        case 25:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 26:
                            nc6 nc6Var4 = new nc6();
                            eVar2.presentFragment(nc6Var4);
                            nc6Var4.b0(3);
                            nc6Var4.a0(2);
                            break;
                        case 27:
                            nc6 nc6Var5 = new nc6();
                            eVar2.presentFragment(nc6Var5);
                            nc6Var5.a0(28700);
                            break;
                        case 28:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        default:
                            nc6 nc6Var6 = new nc6();
                            eVar2.presentFragment(nc6Var6);
                            nc6Var6.b0(28700);
                            nc6Var6.a0(16388);
                            break;
                    }
                }
            });
        } else {
            nx8Var17 = null;
        }
        if (F(currentAccount, 10)) {
            final byte b65 = 20;
            nx8Var18 = new nx8(812, of6.L0(2131746736), of6.L0(2131743870), R.drawable.msg_settings_premium, new Runnable() { // from class: ix8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b522 = b65;
                    e eVar2 = eVar;
                    switch (b522) {
                        case 0:
                        case 1:
                            cn9.o(0, eVar2);
                            break;
                        case 2:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 3:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 4:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 5:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            eVar2.presentFragment(new ts(0));
                            break;
                        case 8:
                            cq8 cq8Var = new cq8(eVar2, 9, false);
                            cq8Var.A0();
                            eVar2.showDialog(cq8Var);
                            break;
                        case 9:
                            eVar2.presentFragment(new ts(1));
                            break;
                        case 10:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 11:
                            nc6 nc6Var = new nc6();
                            eVar2.presentFragment(nc6Var);
                            nc6Var.b0(3);
                            nc6Var.a0(2);
                            break;
                        case 12:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            break;
                        case 13:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            break;
                        case 14:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            break;
                        case 15:
                            eVar2.presentFragment(new v99());
                            break;
                        case 16:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 17:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 18:
                            cq8 cq8Var2 = new cq8(eVar2, 6, false);
                            cq8Var2.A0();
                            eVar2.showDialog(cq8Var2);
                            break;
                        case 19:
                            cq8 cq8Var3 = new cq8(eVar2, 7, false);
                            cq8Var3.A0();
                            eVar2.showDialog(cq8Var3);
                            break;
                        case 20:
                            cq8 cq8Var4 = new cq8(eVar2, 10, false);
                            cq8Var4.A0();
                            eVar2.showDialog(cq8Var4);
                            break;
                        case 21:
                            cq8 cq8Var5 = new cq8(eVar2, 12, false);
                            cq8Var5.A0();
                            eVar2.showDialog(cq8Var5);
                            break;
                        case 22:
                            eVar2.presentFragment(new nc6());
                            break;
                        case 23:
                            nc6 nc6Var2 = new nc6();
                            eVar2.presentFragment(nc6Var2);
                            nc6Var2.a0(3);
                            break;
                        case 24:
                            nc6 nc6Var3 = new nc6();
                            eVar2.presentFragment(nc6Var3);
                            nc6Var3.b0(3);
                            nc6Var3.a0(1);
                            break;
                        case 25:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 26:
                            nc6 nc6Var4 = new nc6();
                            eVar2.presentFragment(nc6Var4);
                            nc6Var4.b0(3);
                            nc6Var4.a0(2);
                            break;
                        case 27:
                            nc6 nc6Var5 = new nc6();
                            eVar2.presentFragment(nc6Var5);
                            nc6Var5.a0(28700);
                            break;
                        case 28:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        default:
                            nc6 nc6Var6 = new nc6();
                            eVar2.presentFragment(nc6Var6);
                            nc6Var6.b0(28700);
                            nc6Var6.a0(16388);
                            break;
                    }
                }
            });
        } else {
            nx8Var18 = null;
        }
        if (F(currentAccount, 12)) {
            final byte b66 = 21;
            nx8Var19 = new nx8(813, of6.L0(2131746720), of6.L0(2131743870), R.drawable.msg_settings_premium, new Runnable() { // from class: ix8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b522 = b66;
                    e eVar2 = eVar;
                    switch (b522) {
                        case 0:
                        case 1:
                            cn9.o(0, eVar2);
                            break;
                        case 2:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 3:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 4:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 5:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            eVar2.presentFragment(new ts(0));
                            break;
                        case 8:
                            cq8 cq8Var = new cq8(eVar2, 9, false);
                            cq8Var.A0();
                            eVar2.showDialog(cq8Var);
                            break;
                        case 9:
                            eVar2.presentFragment(new ts(1));
                            break;
                        case 10:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 11:
                            nc6 nc6Var = new nc6();
                            eVar2.presentFragment(nc6Var);
                            nc6Var.b0(3);
                            nc6Var.a0(2);
                            break;
                        case 12:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            break;
                        case 13:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            break;
                        case 14:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            break;
                        case 15:
                            eVar2.presentFragment(new v99());
                            break;
                        case 16:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 17:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 18:
                            cq8 cq8Var2 = new cq8(eVar2, 6, false);
                            cq8Var2.A0();
                            eVar2.showDialog(cq8Var2);
                            break;
                        case 19:
                            cq8 cq8Var3 = new cq8(eVar2, 7, false);
                            cq8Var3.A0();
                            eVar2.showDialog(cq8Var3);
                            break;
                        case 20:
                            cq8 cq8Var4 = new cq8(eVar2, 10, false);
                            cq8Var4.A0();
                            eVar2.showDialog(cq8Var4);
                            break;
                        case 21:
                            cq8 cq8Var5 = new cq8(eVar2, 12, false);
                            cq8Var5.A0();
                            eVar2.showDialog(cq8Var5);
                            break;
                        case 22:
                            eVar2.presentFragment(new nc6());
                            break;
                        case 23:
                            nc6 nc6Var2 = new nc6();
                            eVar2.presentFragment(nc6Var2);
                            nc6Var2.a0(3);
                            break;
                        case 24:
                            nc6 nc6Var3 = new nc6();
                            eVar2.presentFragment(nc6Var3);
                            nc6Var3.b0(3);
                            nc6Var3.a0(1);
                            break;
                        case 25:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 26:
                            nc6 nc6Var4 = new nc6();
                            eVar2.presentFragment(nc6Var4);
                            nc6Var4.b0(3);
                            nc6Var4.a0(2);
                            break;
                        case 27:
                            nc6 nc6Var5 = new nc6();
                            eVar2.presentFragment(nc6Var5);
                            nc6Var5.a0(28700);
                            break;
                        case 28:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        default:
                            nc6 nc6Var6 = new nc6();
                            eVar2.presentFragment(nc6Var6);
                            nc6Var6.b0(28700);
                            nc6Var6.a0(16388);
                            break;
                    }
                }
            });
        } else {
            nx8Var19 = null;
        }
        final byte b67 = 22;
        nx8 nx8Var124 = new nx8(900, of6.L0(2131746782), null, R.drawable.msg2_battery, new Runnable() { // from class: ix8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b67;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                    case 1:
                        cn9.o(0, eVar2);
                        break;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        eVar2.presentFragment(new ts(0));
                        break;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 9, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new ts(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(3);
                        nc6Var.a0(2);
                        break;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 15:
                        eVar2.presentFragment(new v99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 6, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        break;
                    case 19:
                        cq8 cq8Var3 = new cq8(eVar2, 7, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        break;
                    case 20:
                        cq8 cq8Var4 = new cq8(eVar2, 10, false);
                        cq8Var4.A0();
                        eVar2.showDialog(cq8Var4);
                        break;
                    case 21:
                        cq8 cq8Var5 = new cq8(eVar2, 12, false);
                        cq8Var5.A0();
                        eVar2.showDialog(cq8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new nc6());
                        break;
                    case 23:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.a0(3);
                        break;
                    case 24:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.b0(3);
                        nc6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(3);
                        nc6Var4.a0(2);
                        break;
                    case 27:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(28700);
                        nc6Var6.a0(16388);
                        break;
                }
            }
        });
        nx8Var124.h = "tg://settings/power-saving";
        final byte b68 = 23;
        nx8 nx8Var125 = new nx8(901, of6.L0(2131748593), of6.L0(2131746782), R.drawable.msg2_battery, new Runnable() { // from class: ix8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b68;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                    case 1:
                        cn9.o(0, eVar2);
                        break;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        eVar2.presentFragment(new ts(0));
                        break;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 9, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new ts(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(3);
                        nc6Var.a0(2);
                        break;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 15:
                        eVar2.presentFragment(new v99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 6, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        break;
                    case 19:
                        cq8 cq8Var3 = new cq8(eVar2, 7, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        break;
                    case 20:
                        cq8 cq8Var4 = new cq8(eVar2, 10, false);
                        cq8Var4.A0();
                        eVar2.showDialog(cq8Var4);
                        break;
                    case 21:
                        cq8 cq8Var5 = new cq8(eVar2, 12, false);
                        cq8Var5.A0();
                        eVar2.showDialog(cq8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new nc6());
                        break;
                    case 23:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.a0(3);
                        break;
                    case 24:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.b0(3);
                        nc6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(3);
                        nc6Var4.a0(2);
                        break;
                    case 27:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(28700);
                        nc6Var6.a0(16388);
                        break;
                }
            }
        });
        nx8Var125.h = "tg://settings/power-saving/stickers";
        final byte b69 = 24;
        nx8 nx8Var126 = new nx8(902, of6.L0(2131748605), null, of6.L0(2131746782), of6.L0(2131748593), R.drawable.msg2_battery, new Runnable() { // from class: ix8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b69;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                    case 1:
                        cn9.o(0, eVar2);
                        break;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        eVar2.presentFragment(new ts(0));
                        break;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 9, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new ts(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(3);
                        nc6Var.a0(2);
                        break;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 15:
                        eVar2.presentFragment(new v99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 6, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        break;
                    case 19:
                        cq8 cq8Var3 = new cq8(eVar2, 7, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        break;
                    case 20:
                        cq8 cq8Var4 = new cq8(eVar2, 10, false);
                        cq8Var4.A0();
                        eVar2.showDialog(cq8Var4);
                        break;
                    case 21:
                        cq8 cq8Var5 = new cq8(eVar2, 12, false);
                        cq8Var5.A0();
                        eVar2.showDialog(cq8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new nc6());
                        break;
                    case 23:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.a0(3);
                        break;
                    case 24:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.b0(3);
                        nc6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(3);
                        nc6Var4.a0(2);
                        break;
                    case 27:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(28700);
                        nc6Var6.a0(16388);
                        break;
                }
            }
        });
        final byte b70 = 26;
        nx8 nx8Var127 = new nx8(903, of6.L0(2131748607), null, of6.L0(2131746782), of6.L0(2131748593), R.drawable.msg2_battery, new Runnable() { // from class: ix8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b70;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                    case 1:
                        cn9.o(0, eVar2);
                        break;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        eVar2.presentFragment(new ts(0));
                        break;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 9, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new ts(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(3);
                        nc6Var.a0(2);
                        break;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 15:
                        eVar2.presentFragment(new v99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 6, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        break;
                    case 19:
                        cq8 cq8Var3 = new cq8(eVar2, 7, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        break;
                    case 20:
                        cq8 cq8Var4 = new cq8(eVar2, 10, false);
                        cq8Var4.A0();
                        eVar2.showDialog(cq8Var4);
                        break;
                    case 21:
                        cq8 cq8Var5 = new cq8(eVar2, 12, false);
                        cq8Var5.A0();
                        eVar2.showDialog(cq8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new nc6());
                        break;
                    case 23:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.a0(3);
                        break;
                    case 24:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.b0(3);
                        nc6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(3);
                        nc6Var4.a0(2);
                        break;
                    case 27:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(28700);
                        nc6Var6.a0(16388);
                        break;
                }
            }
        });
        final byte b71 = 27;
        nx8 nx8Var128 = new nx8(904, of6.L0(2131748598), of6.L0(2131746782), R.drawable.msg2_battery, new Runnable() { // from class: ix8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b71;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                    case 1:
                        cn9.o(0, eVar2);
                        break;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        eVar2.presentFragment(new ts(0));
                        break;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 9, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new ts(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(3);
                        nc6Var.a0(2);
                        break;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 15:
                        eVar2.presentFragment(new v99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 6, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        break;
                    case 19:
                        cq8 cq8Var3 = new cq8(eVar2, 7, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        break;
                    case 20:
                        cq8 cq8Var4 = new cq8(eVar2, 10, false);
                        cq8Var4.A0();
                        eVar2.showDialog(cq8Var4);
                        break;
                    case 21:
                        cq8 cq8Var5 = new cq8(eVar2, 12, false);
                        cq8Var5.A0();
                        eVar2.showDialog(cq8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new nc6());
                        break;
                    case 23:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.a0(3);
                        break;
                    case 24:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.b0(3);
                        nc6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(3);
                        nc6Var4.a0(2);
                        break;
                    case 27:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(28700);
                        nc6Var6.a0(16388);
                        break;
                }
            }
        });
        nx8Var128.h = "tg://settings/power-saving/emoji";
        final byte b72 = 29;
        nx8 nx8Var129 = new nx8(905, of6.L0(2131748605), null, of6.L0(2131746782), of6.L0(2131748598), R.drawable.msg2_battery, new Runnable() { // from class: ix8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b72;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                    case 1:
                        cn9.o(0, eVar2);
                        break;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        eVar2.presentFragment(new ts(0));
                        break;
                    case 8:
                        cq8 cq8Var = new cq8(eVar2, 9, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new ts(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(3);
                        nc6Var.a0(2);
                        break;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 15:
                        eVar2.presentFragment(new v99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        cq8 cq8Var2 = new cq8(eVar2, 6, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        break;
                    case 19:
                        cq8 cq8Var3 = new cq8(eVar2, 7, false);
                        cq8Var3.A0();
                        eVar2.showDialog(cq8Var3);
                        break;
                    case 20:
                        cq8 cq8Var4 = new cq8(eVar2, 10, false);
                        cq8Var4.A0();
                        eVar2.showDialog(cq8Var4);
                        break;
                    case 21:
                        cq8 cq8Var5 = new cq8(eVar2, 12, false);
                        cq8Var5.A0();
                        eVar2.showDialog(cq8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new nc6());
                        break;
                    case 23:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.a0(3);
                        break;
                    case 24:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.b0(3);
                        nc6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(3);
                        nc6Var4.a0(2);
                        break;
                    case 27:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(28700);
                        nc6Var6.a0(16388);
                        break;
                }
            }
        });
        final byte b73 = 0;
        nx8 nx8Var130 = new nx8(906, of6.L0(2131748604), null, of6.L0(2131746782), of6.L0(2131748598), R.drawable.msg2_battery, new Runnable() { // from class: jx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b222 = b73;
                int i = 0;
                e eVar2 = eVar;
                switch (b222) {
                    case 0:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(28700);
                        nc6Var.a0(8200);
                        break;
                    case 1:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.b0(28700);
                        nc6Var2.a0(4112);
                        break;
                    case 2:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.a0(360928);
                        break;
                    case 3:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(360928);
                        nc6Var4.a0(32);
                        break;
                    case 4:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.b0(360928);
                        nc6Var5.a0(64);
                        break;
                    case 5:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(360928);
                        nc6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        nc6 nc6Var7 = new nc6();
                        eVar2.presentFragment(nc6Var7);
                        nc6Var7.b0(360928);
                        nc6Var7.a0(256);
                        break;
                    case 8:
                        nc6 nc6Var8 = new nc6();
                        eVar2.presentFragment(nc6Var8);
                        nc6Var8.b0(360928);
                        nc6Var8.a0(32768);
                        break;
                    case 9:
                        nc6 nc6Var9 = new nc6();
                        eVar2.presentFragment(nc6Var9);
                        nc6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        nc6 nc6Var10 = new nc6();
                        eVar2.presentFragment(nc6Var10);
                        nc6Var10.a0(1024);
                        break;
                    case 12:
                        nc6 nc6Var11 = new nc6();
                        eVar2.presentFragment(nc6Var11);
                        nc6Var11.a0(2048);
                        break;
                    case 13:
                        nc6 nc6Var12 = new nc6();
                        eVar2.presentFragment(nc6Var12);
                        while (true) {
                            ArrayList arrayList = nc6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((hc6) arrayList.get(i)).f) {
                                nc6Var12.b.j1(new dh(nc6Var12, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 17:
                        cq8 cq8Var = new cq8(eVar2, 0, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        break;
                    case 18:
                        eVar2.showDialog(qj.R(eVar2, null));
                        break;
                    case 19:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131743879, null));
                        break;
                    case 20:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131746497, null));
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 27:
                        cq8 cq8Var2 = new cq8(eVar2, 11, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        break;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        break;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                }
            }
        });
        final byte b74 = 1;
        nx8 nx8Var131 = new nx8(907, of6.L0(2131748607), null, of6.L0(2131746782), of6.L0(2131748598), R.drawable.msg2_battery, new Runnable() { // from class: jx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b222 = b74;
                int i = 0;
                e eVar2 = eVar;
                switch (b222) {
                    case 0:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(28700);
                        nc6Var.a0(8200);
                        break;
                    case 1:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.b0(28700);
                        nc6Var2.a0(4112);
                        break;
                    case 2:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.a0(360928);
                        break;
                    case 3:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(360928);
                        nc6Var4.a0(32);
                        break;
                    case 4:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.b0(360928);
                        nc6Var5.a0(64);
                        break;
                    case 5:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(360928);
                        nc6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        nc6 nc6Var7 = new nc6();
                        eVar2.presentFragment(nc6Var7);
                        nc6Var7.b0(360928);
                        nc6Var7.a0(256);
                        break;
                    case 8:
                        nc6 nc6Var8 = new nc6();
                        eVar2.presentFragment(nc6Var8);
                        nc6Var8.b0(360928);
                        nc6Var8.a0(32768);
                        break;
                    case 9:
                        nc6 nc6Var9 = new nc6();
                        eVar2.presentFragment(nc6Var9);
                        nc6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        nc6 nc6Var10 = new nc6();
                        eVar2.presentFragment(nc6Var10);
                        nc6Var10.a0(1024);
                        break;
                    case 12:
                        nc6 nc6Var11 = new nc6();
                        eVar2.presentFragment(nc6Var11);
                        nc6Var11.a0(2048);
                        break;
                    case 13:
                        nc6 nc6Var12 = new nc6();
                        eVar2.presentFragment(nc6Var12);
                        while (true) {
                            ArrayList arrayList = nc6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((hc6) arrayList.get(i)).f) {
                                nc6Var12.b.j1(new dh(nc6Var12, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 17:
                        cq8 cq8Var = new cq8(eVar2, 0, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        break;
                    case 18:
                        eVar2.showDialog(qj.R(eVar2, null));
                        break;
                    case 19:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131743879, null));
                        break;
                    case 20:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131746497, null));
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 27:
                        cq8 cq8Var2 = new cq8(eVar2, 11, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        break;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        break;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                }
            }
        });
        final byte b75 = 2;
        nx8 nx8Var132 = new nx8(908, of6.L0(2131748599), of6.L0(2131746782), R.drawable.msg2_battery, new Runnable() { // from class: jx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b222 = b75;
                int i = 0;
                e eVar2 = eVar;
                switch (b222) {
                    case 0:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(28700);
                        nc6Var.a0(8200);
                        break;
                    case 1:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.b0(28700);
                        nc6Var2.a0(4112);
                        break;
                    case 2:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.a0(360928);
                        break;
                    case 3:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(360928);
                        nc6Var4.a0(32);
                        break;
                    case 4:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.b0(360928);
                        nc6Var5.a0(64);
                        break;
                    case 5:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(360928);
                        nc6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        nc6 nc6Var7 = new nc6();
                        eVar2.presentFragment(nc6Var7);
                        nc6Var7.b0(360928);
                        nc6Var7.a0(256);
                        break;
                    case 8:
                        nc6 nc6Var8 = new nc6();
                        eVar2.presentFragment(nc6Var8);
                        nc6Var8.b0(360928);
                        nc6Var8.a0(32768);
                        break;
                    case 9:
                        nc6 nc6Var9 = new nc6();
                        eVar2.presentFragment(nc6Var9);
                        nc6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        nc6 nc6Var10 = new nc6();
                        eVar2.presentFragment(nc6Var10);
                        nc6Var10.a0(1024);
                        break;
                    case 12:
                        nc6 nc6Var11 = new nc6();
                        eVar2.presentFragment(nc6Var11);
                        nc6Var11.a0(2048);
                        break;
                    case 13:
                        nc6 nc6Var12 = new nc6();
                        eVar2.presentFragment(nc6Var12);
                        while (true) {
                            ArrayList arrayList = nc6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((hc6) arrayList.get(i)).f) {
                                nc6Var12.b.j1(new dh(nc6Var12, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 17:
                        cq8 cq8Var = new cq8(eVar2, 0, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        break;
                    case 18:
                        eVar2.showDialog(qj.R(eVar2, null));
                        break;
                    case 19:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131743879, null));
                        break;
                    case 20:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131746497, null));
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 27:
                        cq8 cq8Var2 = new cq8(eVar2, 11, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        break;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        break;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                }
            }
        });
        nx8Var132.h = "tg://settings/power-saving/effects";
        final byte b76 = 3;
        nx8 nx8Var133 = new nx8(909, of6.L0(2131748602), null, of6.L0(2131746782), of6.L0(2131748599), R.drawable.msg2_battery, new Runnable() { // from class: jx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b222 = b76;
                int i = 0;
                e eVar2 = eVar;
                switch (b222) {
                    case 0:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(28700);
                        nc6Var.a0(8200);
                        break;
                    case 1:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.b0(28700);
                        nc6Var2.a0(4112);
                        break;
                    case 2:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.a0(360928);
                        break;
                    case 3:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(360928);
                        nc6Var4.a0(32);
                        break;
                    case 4:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.b0(360928);
                        nc6Var5.a0(64);
                        break;
                    case 5:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(360928);
                        nc6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        nc6 nc6Var7 = new nc6();
                        eVar2.presentFragment(nc6Var7);
                        nc6Var7.b0(360928);
                        nc6Var7.a0(256);
                        break;
                    case 8:
                        nc6 nc6Var8 = new nc6();
                        eVar2.presentFragment(nc6Var8);
                        nc6Var8.b0(360928);
                        nc6Var8.a0(32768);
                        break;
                    case 9:
                        nc6 nc6Var9 = new nc6();
                        eVar2.presentFragment(nc6Var9);
                        nc6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        nc6 nc6Var10 = new nc6();
                        eVar2.presentFragment(nc6Var10);
                        nc6Var10.a0(1024);
                        break;
                    case 12:
                        nc6 nc6Var11 = new nc6();
                        eVar2.presentFragment(nc6Var11);
                        nc6Var11.a0(2048);
                        break;
                    case 13:
                        nc6 nc6Var12 = new nc6();
                        eVar2.presentFragment(nc6Var12);
                        while (true) {
                            ArrayList arrayList = nc6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((hc6) arrayList.get(i)).f) {
                                nc6Var12.b.j1(new dh(nc6Var12, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 17:
                        cq8 cq8Var = new cq8(eVar2, 0, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        break;
                    case 18:
                        eVar2.showDialog(qj.R(eVar2, null));
                        break;
                    case 19:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131743879, null));
                        break;
                    case 20:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131746497, null));
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 27:
                        cq8 cq8Var2 = new cq8(eVar2, 11, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        break;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        break;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                }
            }
        });
        nx8Var133.h = "tg://settings/power-saving/background";
        final byte b77 = 4;
        nx8 nx8Var134 = new nx8(910, of6.L0(2131748590), null, of6.L0(2131746782), of6.L0(2131748599), R.drawable.msg2_battery, new Runnable() { // from class: jx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b222 = b77;
                int i = 0;
                e eVar2 = eVar;
                switch (b222) {
                    case 0:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(28700);
                        nc6Var.a0(8200);
                        break;
                    case 1:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.b0(28700);
                        nc6Var2.a0(4112);
                        break;
                    case 2:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.a0(360928);
                        break;
                    case 3:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(360928);
                        nc6Var4.a0(32);
                        break;
                    case 4:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.b0(360928);
                        nc6Var5.a0(64);
                        break;
                    case 5:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(360928);
                        nc6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        nc6 nc6Var7 = new nc6();
                        eVar2.presentFragment(nc6Var7);
                        nc6Var7.b0(360928);
                        nc6Var7.a0(256);
                        break;
                    case 8:
                        nc6 nc6Var8 = new nc6();
                        eVar2.presentFragment(nc6Var8);
                        nc6Var8.b0(360928);
                        nc6Var8.a0(32768);
                        break;
                    case 9:
                        nc6 nc6Var9 = new nc6();
                        eVar2.presentFragment(nc6Var9);
                        nc6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        nc6 nc6Var10 = new nc6();
                        eVar2.presentFragment(nc6Var10);
                        nc6Var10.a0(1024);
                        break;
                    case 12:
                        nc6 nc6Var11 = new nc6();
                        eVar2.presentFragment(nc6Var11);
                        nc6Var11.a0(2048);
                        break;
                    case 13:
                        nc6 nc6Var12 = new nc6();
                        eVar2.presentFragment(nc6Var12);
                        while (true) {
                            ArrayList arrayList = nc6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((hc6) arrayList.get(i)).f) {
                                nc6Var12.b.j1(new dh(nc6Var12, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 17:
                        cq8 cq8Var = new cq8(eVar2, 0, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        break;
                    case 18:
                        eVar2.showDialog(qj.R(eVar2, null));
                        break;
                    case 19:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131743879, null));
                        break;
                    case 20:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131746497, null));
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 27:
                        cq8 cq8Var2 = new cq8(eVar2, 11, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        break;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        break;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                }
            }
        });
        final byte b78 = 5;
        nx8 nx8Var135 = new nx8(911, of6.L0(2131748594), null, of6.L0(2131746782), of6.L0(2131748599), R.drawable.msg2_battery, new Runnable() { // from class: jx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b222 = b78;
                int i = 0;
                e eVar2 = eVar;
                switch (b222) {
                    case 0:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(28700);
                        nc6Var.a0(8200);
                        break;
                    case 1:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.b0(28700);
                        nc6Var2.a0(4112);
                        break;
                    case 2:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.a0(360928);
                        break;
                    case 3:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(360928);
                        nc6Var4.a0(32);
                        break;
                    case 4:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.b0(360928);
                        nc6Var5.a0(64);
                        break;
                    case 5:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(360928);
                        nc6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        nc6 nc6Var7 = new nc6();
                        eVar2.presentFragment(nc6Var7);
                        nc6Var7.b0(360928);
                        nc6Var7.a0(256);
                        break;
                    case 8:
                        nc6 nc6Var8 = new nc6();
                        eVar2.presentFragment(nc6Var8);
                        nc6Var8.b0(360928);
                        nc6Var8.a0(32768);
                        break;
                    case 9:
                        nc6 nc6Var9 = new nc6();
                        eVar2.presentFragment(nc6Var9);
                        nc6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        nc6 nc6Var10 = new nc6();
                        eVar2.presentFragment(nc6Var10);
                        nc6Var10.a0(1024);
                        break;
                    case 12:
                        nc6 nc6Var11 = new nc6();
                        eVar2.presentFragment(nc6Var11);
                        nc6Var11.a0(2048);
                        break;
                    case 13:
                        nc6 nc6Var12 = new nc6();
                        eVar2.presentFragment(nc6Var12);
                        while (true) {
                            ArrayList arrayList = nc6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((hc6) arrayList.get(i)).f) {
                                nc6Var12.b.j1(new dh(nc6Var12, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 17:
                        cq8 cq8Var = new cq8(eVar2, 0, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        break;
                    case 18:
                        eVar2.showDialog(qj.R(eVar2, null));
                        break;
                    case 19:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131743879, null));
                        break;
                    case 20:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131746497, null));
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 27:
                        cq8 cq8Var2 = new cq8(eVar2, 11, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        break;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        break;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                }
            }
        });
        if (lka.o() >= 1) {
            final byte b79 = 7;
            nx8Var20 = new nx8(ds7.w5, of6.L0(2131748601), null, of6.L0(2131746782), of6.L0(2131748599), R.drawable.msg2_battery, new Runnable() { // from class: jx8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b222 = b79;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b222) {
                        case 0:
                            nc6 nc6Var = new nc6();
                            eVar2.presentFragment(nc6Var);
                            nc6Var.b0(28700);
                            nc6Var.a0(8200);
                            break;
                        case 1:
                            nc6 nc6Var2 = new nc6();
                            eVar2.presentFragment(nc6Var2);
                            nc6Var2.b0(28700);
                            nc6Var2.a0(4112);
                            break;
                        case 2:
                            nc6 nc6Var3 = new nc6();
                            eVar2.presentFragment(nc6Var3);
                            nc6Var3.a0(360928);
                            break;
                        case 3:
                            nc6 nc6Var4 = new nc6();
                            eVar2.presentFragment(nc6Var4);
                            nc6Var4.b0(360928);
                            nc6Var4.a0(32);
                            break;
                        case 4:
                            nc6 nc6Var5 = new nc6();
                            eVar2.presentFragment(nc6Var5);
                            nc6Var5.b0(360928);
                            nc6Var5.a0(64);
                            break;
                        case 5:
                            nc6 nc6Var6 = new nc6();
                            eVar2.presentFragment(nc6Var6);
                            nc6Var6.b0(360928);
                            nc6Var6.a0(128);
                            break;
                        case 6:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            break;
                        case 7:
                            nc6 nc6Var7 = new nc6();
                            eVar2.presentFragment(nc6Var7);
                            nc6Var7.b0(360928);
                            nc6Var7.a0(256);
                            break;
                        case 8:
                            nc6 nc6Var8 = new nc6();
                            eVar2.presentFragment(nc6Var8);
                            nc6Var8.b0(360928);
                            nc6Var8.a0(32768);
                            break;
                        case 9:
                            nc6 nc6Var9 = new nc6();
                            eVar2.presentFragment(nc6Var9);
                            nc6Var9.a0(512);
                            break;
                        case 10:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 11:
                            nc6 nc6Var10 = new nc6();
                            eVar2.presentFragment(nc6Var10);
                            nc6Var10.a0(1024);
                            break;
                        case 12:
                            nc6 nc6Var11 = new nc6();
                            eVar2.presentFragment(nc6Var11);
                            nc6Var11.a0(2048);
                            break;
                        case 13:
                            nc6 nc6Var12 = new nc6();
                            eVar2.presentFragment(nc6Var12);
                            while (true) {
                                ArrayList arrayList = nc6Var12.s;
                                if (i >= arrayList.size()) {
                                    break;
                                } else if (((hc6) arrayList.get(i)).f) {
                                    nc6Var12.b.j1(new dh(nc6Var12, i, (byte) 11));
                                    break;
                                } else {
                                    i++;
                                }
                            }
                        case 14:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            break;
                        case 15:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            break;
                        case 16:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            break;
                        case 17:
                            cq8 cq8Var = new cq8(eVar2, 0, false);
                            cq8Var.A0();
                            eVar2.showDialog(cq8Var);
                            break;
                        case 18:
                            eVar2.showDialog(qj.R(eVar2, null));
                            break;
                        case 19:
                            k11.u(eVar2.getParentActivity(), of6.M0(2131743879, null));
                            break;
                        case 20:
                            k11.u(eVar2.getParentActivity(), of6.M0(2131746497, null));
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 23:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 24:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            break;
                        case 25:
                            eVar2.presentFragment(new TwoStepVerificationActivity());
                            break;
                        case 26:
                            eVar2.presentFragment(PasscodeActivity.n0());
                            break;
                        case 27:
                            cq8 cq8Var2 = new cq8(eVar2, 11, false);
                            cq8Var2.A0();
                            eVar2.showDialog(cq8Var2);
                            break;
                        case 28:
                            eVar2.presentFragment(new u8(3));
                            break;
                        default:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            break;
                    }
                }
            });
        } else {
            nx8Var20 = null;
        }
        final byte b80 = 8;
        nx8 nx8Var136 = new nx8(912, of6.L0(2131748595), null, of6.L0(2131746782), of6.L0(2131748599), R.drawable.msg2_battery, new Runnable() { // from class: jx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b222 = b80;
                int i = 0;
                e eVar2 = eVar;
                switch (b222) {
                    case 0:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(28700);
                        nc6Var.a0(8200);
                        break;
                    case 1:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.b0(28700);
                        nc6Var2.a0(4112);
                        break;
                    case 2:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.a0(360928);
                        break;
                    case 3:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(360928);
                        nc6Var4.a0(32);
                        break;
                    case 4:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.b0(360928);
                        nc6Var5.a0(64);
                        break;
                    case 5:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(360928);
                        nc6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        nc6 nc6Var7 = new nc6();
                        eVar2.presentFragment(nc6Var7);
                        nc6Var7.b0(360928);
                        nc6Var7.a0(256);
                        break;
                    case 8:
                        nc6 nc6Var8 = new nc6();
                        eVar2.presentFragment(nc6Var8);
                        nc6Var8.b0(360928);
                        nc6Var8.a0(32768);
                        break;
                    case 9:
                        nc6 nc6Var9 = new nc6();
                        eVar2.presentFragment(nc6Var9);
                        nc6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        nc6 nc6Var10 = new nc6();
                        eVar2.presentFragment(nc6Var10);
                        nc6Var10.a0(1024);
                        break;
                    case 12:
                        nc6 nc6Var11 = new nc6();
                        eVar2.presentFragment(nc6Var11);
                        nc6Var11.a0(2048);
                        break;
                    case 13:
                        nc6 nc6Var12 = new nc6();
                        eVar2.presentFragment(nc6Var12);
                        while (true) {
                            ArrayList arrayList = nc6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((hc6) arrayList.get(i)).f) {
                                nc6Var12.b.j1(new dh(nc6Var12, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 17:
                        cq8 cq8Var = new cq8(eVar2, 0, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        break;
                    case 18:
                        eVar2.showDialog(qj.R(eVar2, null));
                        break;
                    case 19:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131743879, null));
                        break;
                    case 20:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131746497, null));
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 27:
                        cq8 cq8Var2 = new cq8(eVar2, 11, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        break;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        break;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                }
            }
        });
        final byte b81 = 9;
        nx8 nx8Var137 = new nx8(913, of6.L0(2131748600), of6.L0(2131746782), R.drawable.msg2_battery, new Runnable() { // from class: jx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b222 = b81;
                int i = 0;
                e eVar2 = eVar;
                switch (b222) {
                    case 0:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(28700);
                        nc6Var.a0(8200);
                        break;
                    case 1:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.b0(28700);
                        nc6Var2.a0(4112);
                        break;
                    case 2:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.a0(360928);
                        break;
                    case 3:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(360928);
                        nc6Var4.a0(32);
                        break;
                    case 4:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.b0(360928);
                        nc6Var5.a0(64);
                        break;
                    case 5:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(360928);
                        nc6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        nc6 nc6Var7 = new nc6();
                        eVar2.presentFragment(nc6Var7);
                        nc6Var7.b0(360928);
                        nc6Var7.a0(256);
                        break;
                    case 8:
                        nc6 nc6Var8 = new nc6();
                        eVar2.presentFragment(nc6Var8);
                        nc6Var8.b0(360928);
                        nc6Var8.a0(32768);
                        break;
                    case 9:
                        nc6 nc6Var9 = new nc6();
                        eVar2.presentFragment(nc6Var9);
                        nc6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        nc6 nc6Var10 = new nc6();
                        eVar2.presentFragment(nc6Var10);
                        nc6Var10.a0(1024);
                        break;
                    case 12:
                        nc6 nc6Var11 = new nc6();
                        eVar2.presentFragment(nc6Var11);
                        nc6Var11.a0(2048);
                        break;
                    case 13:
                        nc6 nc6Var12 = new nc6();
                        eVar2.presentFragment(nc6Var12);
                        while (true) {
                            ArrayList arrayList = nc6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((hc6) arrayList.get(i)).f) {
                                nc6Var12.b.j1(new dh(nc6Var12, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 17:
                        cq8 cq8Var = new cq8(eVar2, 0, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        break;
                    case 18:
                        eVar2.showDialog(qj.R(eVar2, null));
                        break;
                    case 19:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131743879, null));
                        break;
                    case 20:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131746497, null));
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 27:
                        cq8 cq8Var2 = new cq8(eVar2, 11, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        break;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        break;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                }
            }
        });
        nx8Var137.h = "tg://settings/power-saving/call-animations";
        final byte b82 = 11;
        nx8 nx8Var138 = new nx8(ds7.q3, of6.L0(2131748603), of6.L0(2131746782), R.drawable.msg2_battery, new Runnable() { // from class: jx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b222 = b82;
                int i = 0;
                e eVar2 = eVar;
                switch (b222) {
                    case 0:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(28700);
                        nc6Var.a0(8200);
                        break;
                    case 1:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.b0(28700);
                        nc6Var2.a0(4112);
                        break;
                    case 2:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.a0(360928);
                        break;
                    case 3:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(360928);
                        nc6Var4.a0(32);
                        break;
                    case 4:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.b0(360928);
                        nc6Var5.a0(64);
                        break;
                    case 5:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(360928);
                        nc6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        nc6 nc6Var7 = new nc6();
                        eVar2.presentFragment(nc6Var7);
                        nc6Var7.b0(360928);
                        nc6Var7.a0(256);
                        break;
                    case 8:
                        nc6 nc6Var8 = new nc6();
                        eVar2.presentFragment(nc6Var8);
                        nc6Var8.b0(360928);
                        nc6Var8.a0(32768);
                        break;
                    case 9:
                        nc6 nc6Var9 = new nc6();
                        eVar2.presentFragment(nc6Var9);
                        nc6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        nc6 nc6Var10 = new nc6();
                        eVar2.presentFragment(nc6Var10);
                        nc6Var10.a0(1024);
                        break;
                    case 12:
                        nc6 nc6Var11 = new nc6();
                        eVar2.presentFragment(nc6Var11);
                        nc6Var11.a0(2048);
                        break;
                    case 13:
                        nc6 nc6Var12 = new nc6();
                        eVar2.presentFragment(nc6Var12);
                        while (true) {
                            ArrayList arrayList = nc6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((hc6) arrayList.get(i)).f) {
                                nc6Var12.b.j1(new dh(nc6Var12, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 17:
                        cq8 cq8Var = new cq8(eVar2, 0, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        break;
                    case 18:
                        eVar2.showDialog(qj.R(eVar2, null));
                        break;
                    case 19:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131743879, null));
                        break;
                    case 20:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131746497, null));
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 27:
                        cq8 cq8Var2 = new cq8(eVar2, 11, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        break;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        break;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                }
            }
        });
        nx8Var138.h = "tg://settings/power-saving/videos";
        final byte b83 = 12;
        nx8 nx8Var139 = new nx8(ds7.p3, of6.L0(2131748606), of6.L0(2131746782), R.drawable.msg2_battery, new Runnable() { // from class: jx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b222 = b83;
                int i = 0;
                e eVar2 = eVar;
                switch (b222) {
                    case 0:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(28700);
                        nc6Var.a0(8200);
                        break;
                    case 1:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.b0(28700);
                        nc6Var2.a0(4112);
                        break;
                    case 2:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.a0(360928);
                        break;
                    case 3:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(360928);
                        nc6Var4.a0(32);
                        break;
                    case 4:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.b0(360928);
                        nc6Var5.a0(64);
                        break;
                    case 5:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(360928);
                        nc6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        nc6 nc6Var7 = new nc6();
                        eVar2.presentFragment(nc6Var7);
                        nc6Var7.b0(360928);
                        nc6Var7.a0(256);
                        break;
                    case 8:
                        nc6 nc6Var8 = new nc6();
                        eVar2.presentFragment(nc6Var8);
                        nc6Var8.b0(360928);
                        nc6Var8.a0(32768);
                        break;
                    case 9:
                        nc6 nc6Var9 = new nc6();
                        eVar2.presentFragment(nc6Var9);
                        nc6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        nc6 nc6Var10 = new nc6();
                        eVar2.presentFragment(nc6Var10);
                        nc6Var10.a0(1024);
                        break;
                    case 12:
                        nc6 nc6Var11 = new nc6();
                        eVar2.presentFragment(nc6Var11);
                        nc6Var11.a0(2048);
                        break;
                    case 13:
                        nc6 nc6Var12 = new nc6();
                        eVar2.presentFragment(nc6Var12);
                        while (true) {
                            ArrayList arrayList = nc6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((hc6) arrayList.get(i)).f) {
                                nc6Var12.b.j1(new dh(nc6Var12, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 17:
                        cq8 cq8Var = new cq8(eVar2, 0, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        break;
                    case 18:
                        eVar2.showDialog(qj.R(eVar2, null));
                        break;
                    case 19:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131743879, null));
                        break;
                    case 20:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131746497, null));
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 27:
                        cq8 cq8Var2 = new cq8(eVar2, 11, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        break;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        break;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                }
            }
        });
        nx8Var139.h = "tg://settings/power-saving/gifs";
        final byte b84 = 13;
        nx8 nx8Var140 = new nx8(914, of6.L0(2131748589), of6.L0(2131746782), R.drawable.msg2_battery, new Runnable() { // from class: jx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b222 = b84;
                int i = 0;
                e eVar2 = eVar;
                switch (b222) {
                    case 0:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(28700);
                        nc6Var.a0(8200);
                        break;
                    case 1:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.b0(28700);
                        nc6Var2.a0(4112);
                        break;
                    case 2:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.a0(360928);
                        break;
                    case 3:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(360928);
                        nc6Var4.a0(32);
                        break;
                    case 4:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.b0(360928);
                        nc6Var5.a0(64);
                        break;
                    case 5:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(360928);
                        nc6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        nc6 nc6Var7 = new nc6();
                        eVar2.presentFragment(nc6Var7);
                        nc6Var7.b0(360928);
                        nc6Var7.a0(256);
                        break;
                    case 8:
                        nc6 nc6Var8 = new nc6();
                        eVar2.presentFragment(nc6Var8);
                        nc6Var8.b0(360928);
                        nc6Var8.a0(32768);
                        break;
                    case 9:
                        nc6 nc6Var9 = new nc6();
                        eVar2.presentFragment(nc6Var9);
                        nc6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        nc6 nc6Var10 = new nc6();
                        eVar2.presentFragment(nc6Var10);
                        nc6Var10.a0(1024);
                        break;
                    case 12:
                        nc6 nc6Var11 = new nc6();
                        eVar2.presentFragment(nc6Var11);
                        nc6Var11.a0(2048);
                        break;
                    case 13:
                        nc6 nc6Var12 = new nc6();
                        eVar2.presentFragment(nc6Var12);
                        while (true) {
                            ArrayList arrayList = nc6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((hc6) arrayList.get(i)).f) {
                                nc6Var12.b.j1(new dh(nc6Var12, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 17:
                        cq8 cq8Var = new cq8(eVar2, 0, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        break;
                    case 18:
                        eVar2.showDialog(qj.R(eVar2, null));
                        break;
                    case 19:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131743879, null));
                        break;
                    case 20:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131746497, null));
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 27:
                        cq8 cq8Var2 = new cq8(eVar2, 11, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        break;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        break;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                }
            }
        });
        nx8Var140.h = "tg://settings/power-saving/transitions";
        final byte b85 = 14;
        nx8 nx8Var141 = new nx8(400, of6.L0(2131748800), R.drawable.msg2_language, new Runnable() { // from class: jx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b222 = b85;
                int i = 0;
                e eVar2 = eVar;
                switch (b222) {
                    case 0:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(28700);
                        nc6Var.a0(8200);
                        break;
                    case 1:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.b0(28700);
                        nc6Var2.a0(4112);
                        break;
                    case 2:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.a0(360928);
                        break;
                    case 3:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(360928);
                        nc6Var4.a0(32);
                        break;
                    case 4:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.b0(360928);
                        nc6Var5.a0(64);
                        break;
                    case 5:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(360928);
                        nc6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        nc6 nc6Var7 = new nc6();
                        eVar2.presentFragment(nc6Var7);
                        nc6Var7.b0(360928);
                        nc6Var7.a0(256);
                        break;
                    case 8:
                        nc6 nc6Var8 = new nc6();
                        eVar2.presentFragment(nc6Var8);
                        nc6Var8.b0(360928);
                        nc6Var8.a0(32768);
                        break;
                    case 9:
                        nc6 nc6Var9 = new nc6();
                        eVar2.presentFragment(nc6Var9);
                        nc6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        nc6 nc6Var10 = new nc6();
                        eVar2.presentFragment(nc6Var10);
                        nc6Var10.a0(1024);
                        break;
                    case 12:
                        nc6 nc6Var11 = new nc6();
                        eVar2.presentFragment(nc6Var11);
                        nc6Var11.a0(2048);
                        break;
                    case 13:
                        nc6 nc6Var12 = new nc6();
                        eVar2.presentFragment(nc6Var12);
                        while (true) {
                            ArrayList arrayList = nc6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((hc6) arrayList.get(i)).f) {
                                nc6Var12.b.j1(new dh(nc6Var12, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 17:
                        cq8 cq8Var = new cq8(eVar2, 0, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        break;
                    case 18:
                        eVar2.showDialog(qj.R(eVar2, null));
                        break;
                    case 19:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131743879, null));
                        break;
                    case 20:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131746497, null));
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 27:
                        cq8 cq8Var2 = new cq8(eVar2, 11, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        break;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        break;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                }
            }
        });
        nx8Var141.h = "tg://settings/language";
        final byte b86 = 15;
        nx8 nx8Var142 = new nx8(405, of6.L0(2131745042), of6.L0(2131748800), R.drawable.msg2_language, new Runnable() { // from class: jx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b222 = b86;
                int i = 0;
                e eVar2 = eVar;
                switch (b222) {
                    case 0:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(28700);
                        nc6Var.a0(8200);
                        break;
                    case 1:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.b0(28700);
                        nc6Var2.a0(4112);
                        break;
                    case 2:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.a0(360928);
                        break;
                    case 3:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(360928);
                        nc6Var4.a0(32);
                        break;
                    case 4:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.b0(360928);
                        nc6Var5.a0(64);
                        break;
                    case 5:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(360928);
                        nc6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        nc6 nc6Var7 = new nc6();
                        eVar2.presentFragment(nc6Var7);
                        nc6Var7.b0(360928);
                        nc6Var7.a0(256);
                        break;
                    case 8:
                        nc6 nc6Var8 = new nc6();
                        eVar2.presentFragment(nc6Var8);
                        nc6Var8.b0(360928);
                        nc6Var8.a0(32768);
                        break;
                    case 9:
                        nc6 nc6Var9 = new nc6();
                        eVar2.presentFragment(nc6Var9);
                        nc6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        nc6 nc6Var10 = new nc6();
                        eVar2.presentFragment(nc6Var10);
                        nc6Var10.a0(1024);
                        break;
                    case 12:
                        nc6 nc6Var11 = new nc6();
                        eVar2.presentFragment(nc6Var11);
                        nc6Var11.a0(2048);
                        break;
                    case 13:
                        nc6 nc6Var12 = new nc6();
                        eVar2.presentFragment(nc6Var12);
                        while (true) {
                            ArrayList arrayList = nc6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((hc6) arrayList.get(i)).f) {
                                nc6Var12.b.j1(new dh(nc6Var12, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 17:
                        cq8 cq8Var = new cq8(eVar2, 0, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        break;
                    case 18:
                        eVar2.showDialog(qj.R(eVar2, null));
                        break;
                    case 19:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131743879, null));
                        break;
                    case 20:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131746497, null));
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 27:
                        cq8 cq8Var2 = new cq8(eVar2, 11, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        break;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        break;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                }
            }
        });
        nx8Var142.h = "tg://settings/language/show-button";
        if (yg7.s1(currentAccount).j4.r()) {
            final byte b87 = 16;
            nx8 nx8Var143 = new nx8(406, of6.L0(2131751315), of6.L0(2131748800), R.drawable.msg2_language, new Runnable() { // from class: jx8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b222 = b87;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b222) {
                        case 0:
                            nc6 nc6Var = new nc6();
                            eVar2.presentFragment(nc6Var);
                            nc6Var.b0(28700);
                            nc6Var.a0(8200);
                            break;
                        case 1:
                            nc6 nc6Var2 = new nc6();
                            eVar2.presentFragment(nc6Var2);
                            nc6Var2.b0(28700);
                            nc6Var2.a0(4112);
                            break;
                        case 2:
                            nc6 nc6Var3 = new nc6();
                            eVar2.presentFragment(nc6Var3);
                            nc6Var3.a0(360928);
                            break;
                        case 3:
                            nc6 nc6Var4 = new nc6();
                            eVar2.presentFragment(nc6Var4);
                            nc6Var4.b0(360928);
                            nc6Var4.a0(32);
                            break;
                        case 4:
                            nc6 nc6Var5 = new nc6();
                            eVar2.presentFragment(nc6Var5);
                            nc6Var5.b0(360928);
                            nc6Var5.a0(64);
                            break;
                        case 5:
                            nc6 nc6Var6 = new nc6();
                            eVar2.presentFragment(nc6Var6);
                            nc6Var6.b0(360928);
                            nc6Var6.a0(128);
                            break;
                        case 6:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            break;
                        case 7:
                            nc6 nc6Var7 = new nc6();
                            eVar2.presentFragment(nc6Var7);
                            nc6Var7.b0(360928);
                            nc6Var7.a0(256);
                            break;
                        case 8:
                            nc6 nc6Var8 = new nc6();
                            eVar2.presentFragment(nc6Var8);
                            nc6Var8.b0(360928);
                            nc6Var8.a0(32768);
                            break;
                        case 9:
                            nc6 nc6Var9 = new nc6();
                            eVar2.presentFragment(nc6Var9);
                            nc6Var9.a0(512);
                            break;
                        case 10:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 11:
                            nc6 nc6Var10 = new nc6();
                            eVar2.presentFragment(nc6Var10);
                            nc6Var10.a0(1024);
                            break;
                        case 12:
                            nc6 nc6Var11 = new nc6();
                            eVar2.presentFragment(nc6Var11);
                            nc6Var11.a0(2048);
                            break;
                        case 13:
                            nc6 nc6Var12 = new nc6();
                            eVar2.presentFragment(nc6Var12);
                            while (true) {
                                ArrayList arrayList = nc6Var12.s;
                                if (i >= arrayList.size()) {
                                    break;
                                } else if (((hc6) arrayList.get(i)).f) {
                                    nc6Var12.b.j1(new dh(nc6Var12, i, (byte) 11));
                                    break;
                                } else {
                                    i++;
                                }
                            }
                        case 14:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            break;
                        case 15:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            break;
                        case 16:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            break;
                        case 17:
                            cq8 cq8Var = new cq8(eVar2, 0, false);
                            cq8Var.A0();
                            eVar2.showDialog(cq8Var);
                            break;
                        case 18:
                            eVar2.showDialog(qj.R(eVar2, null));
                            break;
                        case 19:
                            k11.u(eVar2.getParentActivity(), of6.M0(2131743879, null));
                            break;
                        case 20:
                            k11.u(eVar2.getParentActivity(), of6.M0(2131746497, null));
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 23:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 24:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            break;
                        case 25:
                            eVar2.presentFragment(new TwoStepVerificationActivity());
                            break;
                        case 26:
                            eVar2.presentFragment(PasscodeActivity.n0());
                            break;
                        case 27:
                            cq8 cq8Var2 = new cq8(eVar2, 11, false);
                            cq8Var2.A0();
                            eVar2.showDialog(cq8Var2);
                            break;
                        case 28:
                            eVar2.presentFragment(new u8(3));
                            break;
                        default:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            break;
                    }
                }
            });
            nx8Var143.h = "tg://settings/language/do-not-translate";
            nx8Var41 = nx8Var143;
        }
        final byte b88 = 18;
        nx8 nx8Var144 = new nx8(402, of6.L0(2131753971), of6.L0(2131745194), R.drawable.msg2_help, new Runnable() { // from class: jx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b222 = b88;
                int i = 0;
                e eVar2 = eVar;
                switch (b222) {
                    case 0:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(28700);
                        nc6Var.a0(8200);
                        break;
                    case 1:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.b0(28700);
                        nc6Var2.a0(4112);
                        break;
                    case 2:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.a0(360928);
                        break;
                    case 3:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(360928);
                        nc6Var4.a0(32);
                        break;
                    case 4:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.b0(360928);
                        nc6Var5.a0(64);
                        break;
                    case 5:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(360928);
                        nc6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        nc6 nc6Var7 = new nc6();
                        eVar2.presentFragment(nc6Var7);
                        nc6Var7.b0(360928);
                        nc6Var7.a0(256);
                        break;
                    case 8:
                        nc6 nc6Var8 = new nc6();
                        eVar2.presentFragment(nc6Var8);
                        nc6Var8.b0(360928);
                        nc6Var8.a0(32768);
                        break;
                    case 9:
                        nc6 nc6Var9 = new nc6();
                        eVar2.presentFragment(nc6Var9);
                        nc6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        nc6 nc6Var10 = new nc6();
                        eVar2.presentFragment(nc6Var10);
                        nc6Var10.a0(1024);
                        break;
                    case 12:
                        nc6 nc6Var11 = new nc6();
                        eVar2.presentFragment(nc6Var11);
                        nc6Var11.a0(2048);
                        break;
                    case 13:
                        nc6 nc6Var12 = new nc6();
                        eVar2.presentFragment(nc6Var12);
                        while (true) {
                            ArrayList arrayList = nc6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((hc6) arrayList.get(i)).f) {
                                nc6Var12.b.j1(new dh(nc6Var12, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 17:
                        cq8 cq8Var = new cq8(eVar2, 0, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        break;
                    case 18:
                        eVar2.showDialog(qj.R(eVar2, null));
                        break;
                    case 19:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131743879, null));
                        break;
                    case 20:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131746497, null));
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 27:
                        cq8 cq8Var2 = new cq8(eVar2, 11, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        break;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        break;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                }
            }
        });
        nx8Var144.h = "tg://settings/ask-question";
        final byte b89 = 19;
        nx8 nx8Var145 = new nx8(403, of6.L0(2131743881), of6.L0(2131745194), R.drawable.msg2_help, new Runnable() { // from class: jx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b222 = b89;
                int i = 0;
                e eVar2 = eVar;
                switch (b222) {
                    case 0:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(28700);
                        nc6Var.a0(8200);
                        break;
                    case 1:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.b0(28700);
                        nc6Var2.a0(4112);
                        break;
                    case 2:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.a0(360928);
                        break;
                    case 3:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(360928);
                        nc6Var4.a0(32);
                        break;
                    case 4:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.b0(360928);
                        nc6Var5.a0(64);
                        break;
                    case 5:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(360928);
                        nc6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        nc6 nc6Var7 = new nc6();
                        eVar2.presentFragment(nc6Var7);
                        nc6Var7.b0(360928);
                        nc6Var7.a0(256);
                        break;
                    case 8:
                        nc6 nc6Var8 = new nc6();
                        eVar2.presentFragment(nc6Var8);
                        nc6Var8.b0(360928);
                        nc6Var8.a0(32768);
                        break;
                    case 9:
                        nc6 nc6Var9 = new nc6();
                        eVar2.presentFragment(nc6Var9);
                        nc6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        nc6 nc6Var10 = new nc6();
                        eVar2.presentFragment(nc6Var10);
                        nc6Var10.a0(1024);
                        break;
                    case 12:
                        nc6 nc6Var11 = new nc6();
                        eVar2.presentFragment(nc6Var11);
                        nc6Var11.a0(2048);
                        break;
                    case 13:
                        nc6 nc6Var12 = new nc6();
                        eVar2.presentFragment(nc6Var12);
                        while (true) {
                            ArrayList arrayList = nc6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((hc6) arrayList.get(i)).f) {
                                nc6Var12.b.j1(new dh(nc6Var12, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 17:
                        cq8 cq8Var = new cq8(eVar2, 0, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        break;
                    case 18:
                        eVar2.showDialog(qj.R(eVar2, null));
                        break;
                    case 19:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131743879, null));
                        break;
                    case 20:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131746497, null));
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 27:
                        cq8 cq8Var2 = new cq8(eVar2, 11, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        break;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        break;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                }
            }
        });
        nx8Var145.h = "tg://settings/faq";
        final byte b90 = 20;
        nx8 nx8Var146 = new nx8(404, of6.L0(2131746499), of6.L0(2131745194), R.drawable.msg2_help, new Runnable() { // from class: jx8
            @Override // java.lang.Runnable
            public final void run() {
                byte b222 = b90;
                int i = 0;
                e eVar2 = eVar;
                switch (b222) {
                    case 0:
                        nc6 nc6Var = new nc6();
                        eVar2.presentFragment(nc6Var);
                        nc6Var.b0(28700);
                        nc6Var.a0(8200);
                        break;
                    case 1:
                        nc6 nc6Var2 = new nc6();
                        eVar2.presentFragment(nc6Var2);
                        nc6Var2.b0(28700);
                        nc6Var2.a0(4112);
                        break;
                    case 2:
                        nc6 nc6Var3 = new nc6();
                        eVar2.presentFragment(nc6Var3);
                        nc6Var3.a0(360928);
                        break;
                    case 3:
                        nc6 nc6Var4 = new nc6();
                        eVar2.presentFragment(nc6Var4);
                        nc6Var4.b0(360928);
                        nc6Var4.a0(32);
                        break;
                    case 4:
                        nc6 nc6Var5 = new nc6();
                        eVar2.presentFragment(nc6Var5);
                        nc6Var5.b0(360928);
                        nc6Var5.a0(64);
                        break;
                    case 5:
                        nc6 nc6Var6 = new nc6();
                        eVar2.presentFragment(nc6Var6);
                        nc6Var6.b0(360928);
                        nc6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        nc6 nc6Var7 = new nc6();
                        eVar2.presentFragment(nc6Var7);
                        nc6Var7.b0(360928);
                        nc6Var7.a0(256);
                        break;
                    case 8:
                        nc6 nc6Var8 = new nc6();
                        eVar2.presentFragment(nc6Var8);
                        nc6Var8.b0(360928);
                        nc6Var8.a0(32768);
                        break;
                    case 9:
                        nc6 nc6Var9 = new nc6();
                        eVar2.presentFragment(nc6Var9);
                        nc6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        nc6 nc6Var10 = new nc6();
                        eVar2.presentFragment(nc6Var10);
                        nc6Var10.a0(1024);
                        break;
                    case 12:
                        nc6 nc6Var11 = new nc6();
                        eVar2.presentFragment(nc6Var11);
                        nc6Var11.a0(2048);
                        break;
                    case 13:
                        nc6 nc6Var12 = new nc6();
                        eVar2.presentFragment(nc6Var12);
                        while (true) {
                            ArrayList arrayList = nc6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((hc6) arrayList.get(i)).f) {
                                nc6Var12.b.j1(new dh(nc6Var12, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 17:
                        cq8 cq8Var = new cq8(eVar2, 0, false);
                        cq8Var.A0();
                        eVar2.showDialog(cq8Var);
                        break;
                    case 18:
                        eVar2.showDialog(qj.R(eVar2, null));
                        break;
                    case 19:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131743879, null));
                        break;
                    case 20:
                        k11.u(eVar2.getParentActivity(), of6.M0(2131746497, null));
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 27:
                        cq8 cq8Var2 = new cq8(eVar2, 11, false);
                        cq8Var2.A0();
                        eVar2.showDialog(cq8Var2);
                        break;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        break;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                }
            }
        });
        nx8Var146.h = "tg://settings/privacy-policy";
        return new nx8[]{nx8Var21, nx8Var22, nx8Var23, nx8Var24, nx8Var25, nx8Var26, nx8Var27, nx8Var28, nx8Var29, nx8Var30, nx8Var31, nx8Var32, nx8Var33, nx8Var34, nx8Var35, nx8Var36, nx8Var37, nx8Var, nx8Var39, nx8Var40, nx8Var2, nx8Var42, nx8Var43, nx8Var44, nx8Var45, nx8Var46, nx8Var47, nx8Var48, nx8Var49, nx8Var50, nx8Var3, nx8Var4, nx8Var52, nx8Var53, nx8Var54, nx8Var55, nx8Var56, nx8Var57, nx8Var58, nx8Var59, nx8Var60, nx8Var61, nx8Var62, nx8Var63, nx8Var64, nx8Var65, nx8Var66, nx8Var67, nx8Var68, nx8Var69, nx8Var70, nx8Var71, nx8Var72, nx8Var73, nx8Var74, nx8Var75, nx8Var76, nx8Var77, nx8Var78, nx8Var79, nx8Var80, nx8Var81, nx8Var82, nx8Var83, nx8Var84, nx8Var85, nx8Var86, nx8Var87, nx8Var88, nx8Var89, nx8Var90, nx8Var91, nx8Var92, nx8Var93, nx8Var94, nx8Var95, nx8Var96, nx8Var97, nx8Var98, nx8Var99, nx8Var100, nx8Var101, nx8Var102, nx8Var103, nx8Var104, nx8Var105, nx8Var106, nx8Var107, nx8Var108, nx8Var109, nx8Var110, nx8Var6, nx8Var112, nx8Var7, nx8Var114, nx8Var8, nx8Var116, nx8Var117, nx8Var118, nx8Var119, nx8Var5, nx8Var9, nx8Var10, nx8Var11, nx8Var12, nx8Var13, nx8Var14, nx8Var121, nx8Var122, nx8Var123, nx8Var15, nx8Var16, nx8Var17, nx8Var18, nx8Var19, nx8Var124, nx8Var125, nx8Var126, nx8Var127, nx8Var128, nx8Var129, nx8Var130, nx8Var131, nx8Var132, nx8Var133, nx8Var134, nx8Var135, nx8Var20, nx8Var136, nx8Var137, nx8Var138, nx8Var139, nx8Var140, nx8Var141, nx8Var142, nx8Var41, nx8Var144, nx8Var145, nx8Var146};
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        return od9Var.f == 0;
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
            ig4.v(1, arrayList);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Object obj2 = arrayList.get(i);
            if (obj2 instanceof nx8) {
                ((nx8) obj2).g = i;
            } else if (obj2 instanceof lg7) {
                ((lg7) obj2).d = i;
            }
            linkedHashSet.add(obj2.toString());
        }
        yg7.e1().edit().putStringSet("settingsSearchRecent2", linkedHashSet).commit();
    }

    public final void G() {
        int i = this.f;
        TLRPC.WebPage webPage = yg7.s1(i).j2;
        this.F = webPage;
        if (webPage != null) {
            this.d.addAll(yg7.s1(i).i2);
        }
        if (this.F != null || this.G) {
            return;
        }
        this.G = true;
        TLRPC.TL_messages_getWebPage tL_messages_getWebPage = new TLRPC.TL_messages_getWebPage();
        tL_messages_getWebPage.url = of6.M0(2131743879, null);
        tL_messages_getWebPage.hash = 0;
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_getWebPage, new f55(this, (byte) 22));
    }

    public final void I(String str) {
        this.E = str;
        if (this.y != null) {
            Utilities.g.a(this.y);
            this.y = null;
        }
        if (!TextUtils.isEmpty(str)) {
            uq3 uq3Var = Utilities.g;
            ms8 ms8Var = new ms8(this, str, (byte) 20);
            this.y = ms8Var;
            uq3Var.d(ms8Var, 300L);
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
                ((ProfileActivity) this.e).P.d.setText(of6.M0(2131745192, null));
            } catch (Exception e) {
                ue4.g(e, true);
            }
        }
        f();
    }

    public final void J() {
        String[] strArr;
        nx8 nx8Var;
        HashMap hashMap = new HashMap();
        int i = 0;
        while (true) {
            nx8[] nx8VarArr = this.c;
            if (i >= nx8VarArr.length) {
                break;
            }
            nx8 nx8Var2 = nx8VarArr[i];
            if (nx8Var2 != null) {
                hashMap.put(Integer.valueOf(nx8Var2.f), this.c[i]);
            }
            i++;
        }
        Set<String> stringSet = yg7.e1().getStringSet("settingsSearchRecent2", null);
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
                        lg7 lg7Var = new lg7(readString, strArr, serializedData.readString(false));
                        lg7Var.d = readInt32;
                        arrayList.add(lg7Var);
                    } else if (readInt322 == 1 && (nx8Var = (nx8) hashMap.get(Integer.valueOf(serializedData.readInt32(false)))) != null) {
                        nx8Var.g = readInt32;
                        arrayList.add(nx8Var);
                    }
                } catch (Exception unused) {
                }
            }
        }
        Collections.sort(arrayList, new oq7(this, (byte) 10));
    }

    @Override // rc9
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

    @Override // rc9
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

    @Override // rc9
    public final void t(od9 od9Var, int i) {
        int i2 = od9Var.f;
        View view = od9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                ((g95) view).setText(of6.M0(2131745197, null));
                return;
            } else {
                if (i2 == 2) {
                    ((fj5) view).setText(of6.M0(2131745184, null));
                    return;
                }
                return;
            }
        }
        qha qhaVar = (qha) view;
        if (this.x) {
            int size = this.r.size();
            ArrayList arrayList = this.r;
            if (i >= size) {
                int k = wt2.k(1, i, arrayList);
                qhaVar.a((CharSequence) this.n.get(this.r.size() + k), ((lg7) this.s.get(k)).b, true, k < this.r.size() - 1);
                return;
            } else {
                nx8 nx8Var = (nx8) arrayList.get(i);
                nx8 nx8Var2 = i > 0 ? (nx8) this.r.get(i - 1) : null;
                qhaVar.b((CharSequence) this.n.get(i), nx8Var.d, (nx8Var2 == null || nx8Var2.e != nx8Var.e) ? nx8Var.e : 0, i < this.r.size() - 1);
                return;
            }
        }
        ArrayList arrayList2 = this.w;
        if (!arrayList2.isEmpty()) {
            i--;
        }
        if (i >= arrayList2.size()) {
            int k2 = wt2.k(1, i, arrayList2);
            lg7 lg7Var = (lg7) this.d.get(k2);
            qhaVar.a(lg7Var.a, lg7Var.b, true, k2 < arrayList2.size() - 1);
            return;
        }
        Object obj = arrayList2.get(i);
        if (obj instanceof nx8) {
            nx8 nx8Var3 = (nx8) obj;
            qhaVar.a(nx8Var3.a, nx8Var3.d, false, i < arrayList2.size() - 1);
        } else if (obj instanceof lg7) {
            lg7 lg7Var2 = (lg7) obj;
            qhaVar.a(lg7Var2.a, lg7Var2.b, true, i < arrayList2.size() - 1);
        }
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        Context context = this.h;
        View fj5Var = i != 0 ? i != 1 ? new fj5(context, 16) : new g95(context, null) : new qha(context);
        fj5Var.setLayoutParams(new ad9(-1, -2));
        return new vb9(fj5Var);
    }
}
